export interface UserProfile {
    id: number;
    name: string;
    email: string;
    avatar?: string;
    completed: boolean;
}

export const useAuth = () => {
    const token = useCookie<string | null>('auth_token', {
        sameSite: 'lax'
    })

    const user = useState<UserProfile | null>('auth_user', () => null)

    const isAuthenticated = computed(() => !!token.value && !!user.value)

    const fetchUserProfile = async (): Promise<UserProfile> => {
        if (!token.value) {
            throw new Error('No token, user is not authorized');
        }

        const profile = await $fetch<UserProfile>('http://localhost:8080/api/v1/auth/me', {
            headers: {
                Authorization: `Bearer ${token.value}`
            }
        })

        user.value = profile
        return profile
    }

    const login = async (payload: { email?: string; name?: string; password: string }): Promise<UserProfile> => {
        const jwt = await $fetch<string>('http://localhost:8080/api/v1/auth/signin', {
            method: 'POST',
            body: payload
        });

        token.value = jwt;

        const profile = await fetchUserProfile();
        return profile;
    }

    const signup = async (payload: { name: string; email: string; password: string; avatar?: string }): Promise<UserProfile> => {
        await $fetch('http://localhost:8080/api/v1/auth/signup', {
            method: 'POST',
            body: payload
        });

        return await login({ email: payload.email, password: payload.password })
    }

    const signout = () => {
        token.value = null
        user.value = null
        navigateTo('/login')
    }

    if (token.value && !user.value) {
        fetchUserProfile()
            .then((profile) => (user.value = profile))
            .catch(() => (user.value = null))
    }

    return {
        token,
        user,
        isAuthenticated,
        login,
        signup,
        signout,
        fetchUserProfile
    }
}
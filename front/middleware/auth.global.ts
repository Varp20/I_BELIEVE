import {useAuth} from "~/composables/useAuth";

export default defineNuxtRouteMiddleware(async () => {
    const {token,user, fetchUserProfile} = useAuth()

    if (token.value && !user.value) {
        try {
            await fetchUserProfile()
        } catch (e) {
            token.value=null
            user.value=null
        }
    }
})
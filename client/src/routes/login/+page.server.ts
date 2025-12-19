import { fail, redirect } from '@sveltejs/kit';
import type { Actions } from './$types';

export const actions: Actions = {
    default: async ({ cookies, request }) => {
        const data = await request.formData();
        const username = data.get('username');
        const password = data.get('password');

        if (!username || !password) {
            return fail(400, { username, missing: true });
        }

        // Simple mock auth logic
        if (username === 'admin' && password === 'admin') {
            cookies.set('session', 'mock-jwt-token-for-admin', {
                path: '/',
                httpOnly: true,
                sameSite: 'strict',
                secure: process.env.NODE_ENV === 'production',
                maxAge: 60 * 60 * 24 * 7 // 1 week
            });

            throw redirect(303, '/');
        }

        return fail(401, { username, incorrect: true });
    }
};

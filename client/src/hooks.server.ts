import type { Handle } from '@sveltejs/kit';

export const handle: Handle = async ({ event, resolve }) => {
    const session = event.cookies.get('session');

    if (!session) {
        event.locals.user = null;
    } else {
        // In a real app, you would verify the JWT here
        if (session === 'mock-jwt-token-for-admin') {
            event.locals.user = {
                name: 'Admin',
                role: 'admin'
            };
        } else {
            event.locals.user = null;
        }
    }

    // Protected routes logic
    if (event.url.pathname.startsWith('/partners') || event.url.pathname.startsWith('/roles')) {
        if (!event.locals.user) {
            return new Response(null, {
                status: 303,
                headers: { location: '/login' }
            });
        }
    }

    const response = await resolve(event);
    return response;
};

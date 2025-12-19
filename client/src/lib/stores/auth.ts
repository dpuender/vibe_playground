import { writable } from 'svelte/store';

export interface User {
    name: string;
    role: string;
}

export const auth = writable<User | null>(null);

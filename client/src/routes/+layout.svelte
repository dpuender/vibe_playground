<script lang="ts">
	import './layout.css';
	import favicon from '$lib/assets/favicon.svg';
	import { auth } from '$lib/stores/auth';
	import { QueryClient, QueryClientProvider } from '@tanstack/svelte-query';
	import { 
		LayoutDashboard, 
		Users, 
		ShieldCheck, 
		LogOut, 
		Menu, 
		X,
		ChevronRight
	} from 'lucide-svelte';

	let { children, data } = $props();

	const queryClient = new QueryClient({
		defaultOptions: {
			queries: {
				enabled: typeof window !== 'undefined',
				retry: 1,
				staleTime: 1000 * 60 * 5, // 5 minutes
			}
		}
	});

	let isSidebarOpen = $state(true);

	// Sync store with server data
	$effect(() => {
		auth.set(data.user);
	});

	function toggleSidebar() {
		isSidebarOpen = !isSidebarOpen;
	}
</script>

<svelte:head>
	<link rel="icon" href={favicon} />
	<title>Partner Management</title>
</svelte:head>

<QueryClientProvider client={queryClient}>
	<div class="flex h-screen bg-gray-50 text-gray-900 overflow-hidden font-sans">
		<!-- Sidebar -->
		<aside 
			class="bg-white border-r border-gray-200 transition-all duration-300 ease-in-out flex flex-col z-30"
			class:w-64={isSidebarOpen}
			class:w-20={!isSidebarOpen}
		>
			<div class="h-16 flex items-center px-6 border-b border-gray-100 shrink-0">
				<div class="w-8 h-8 bg-indigo-600 rounded-lg flex items-center justify-center shrink-0">
					<ShieldCheck class="text-white w-5 h-5" />
				</div>
				{#if isSidebarOpen}
					<span class="ml-3 font-bold text-lg tracking-tight whitespace-nowrap overflow-hidden">Vibe Manager</span>
				{/if}
			</div>

			<nav class="flex-1 py-6 px-3 space-y-2 overflow-y-auto">
				<a 
					href="/" 
					class="flex items-center px-3 py-2.5 rounded-xl transition-colors hover:bg-gray-100 group"
					title="Dashboard"
				>
					<LayoutDashboard class="w-5 h-5 text-gray-500 group-hover:text-indigo-600 transition-colors" />
					{#if isSidebarOpen}
						<span class="ml-3 font-medium text-gray-700">Dashboard</span>
					{/if}
				</a>

				<a 
					href="/partners" 
					class="flex items-center px-3 py-2.5 rounded-xl transition-colors hover:bg-gray-100 group"
					title="Partner"
				>
					<Users class="w-5 h-5 text-gray-500 group-hover:text-indigo-600 transition-colors" />
					{#if isSidebarOpen}
						<span class="ml-3 font-medium text-gray-700">Partner</span>
						<ChevronRight class="ml-auto w-4 h-4 text-gray-400 opacity-0 group-hover:opacity-100 transition-opacity" />
					{/if}
				</a>

				<a 
					href="/roles" 
					class="flex items-center px-3 py-2.5 rounded-xl transition-colors hover:bg-gray-100 group"
					title="Rollen"
				>
					<ShieldCheck class="w-5 h-5 text-gray-500 group-hover:text-indigo-600 transition-colors" />
					{#if isSidebarOpen}
						<span class="ml-3 font-medium text-gray-700">Rollen</span>
						<ChevronRight class="ml-auto w-4 h-4 text-gray-400 opacity-0 group-hover:opacity-100 transition-opacity" />
					{/if}
				</a>
			</nav>

			<div class="p-4 border-t border-gray-100">
				{#if data.user}
					<div class="flex items-center p-2 rounded-xl bg-gray-50">
						<div class="w-10 h-10 rounded-full bg-indigo-100 flex items-center justify-center text-indigo-700 font-bold shrink-0">
							{data.user.name.charAt(0)}
						</div>
						{#if isSidebarOpen}
							<div class="ml-3 overflow-hidden">
								<p class="text-sm font-semibold truncate">{data.user.name}</p>
								<p class="text-xs text-gray-500 truncate capitalize">{data.user.role}</p>
							</div>
						{/if}
					</div>
					<a 
						href="/logout" 
						class="mt-4 flex items-center px-3 py-2.5 rounded-xl text-red-600 hover:bg-red-50 transition-colors group"
						title="Abmelden"
					>
						<LogOut class="w-5 h-5 shrink-0" />
						{#if isSidebarOpen}
							<span class="ml-3 font-medium">Abmelden</span>
						{/if}
					</a>
				{:else}
					<a 
						href="/login" 
						class="flex items-center px-3 py-2.5 rounded-xl text-indigo-600 hover:bg-indigo-50 transition-colors group"
						title="Anmelden"
					>
						<LogOut class="w-5 h-5 rotate-180 shrink-0" />
						{#if isSidebarOpen}
							<span class="ml-3 font-medium text-gray-700">Anmelden</span>
						{/if}
					</a>
				{/if}
			</div>
		</aside>

		<!-- Main Content Area -->
		<div class="flex-1 flex flex-col overflow-hidden relative">
			<!-- Top Header -->
			<header class="h-16 bg-white border-b border-gray-200 flex items-center px-8 justify-between sticky top-0 z-20">
				<button 
					onclick={toggleSidebar}
					class="p-2 rounded-lg hover:bg-gray-100 transition-colors text-gray-500"
					aria-label="Toggle Sidebar"
				>
					{#if isSidebarOpen}
						<X class="w-5 h-5" />
					{:else}
						<Menu class="w-5 h-5" />
					{/if}
				</button>
				
				<div class="flex items-center space-x-4">
					<!-- Future items: Notifications, Search, etc. -->
					<div class="text-sm text-gray-500 font-medium">
						{new Intl.DateTimeFormat('de-DE', { weekday: 'long', day: 'numeric', month: 'long' }).format(new Date())}
					</div>
				</div>
			</header>

			<!-- Page Content -->
			<main class="flex-1 overflow-y-auto p-8 relative">
				<div class="max-w-6xl mx-auto">
					{@render children()}
				</div>
			</main>
		</div>
	</div>
</QueryClientProvider>

<style>
	:global(body) {
		margin: 0;
		font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
	}
</style>

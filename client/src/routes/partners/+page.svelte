<script lang="ts">
	import { createQuery, createMutation, useQueryClient } from '@tanstack/svelte-query';
	import { DefaultService as PartnerService } from '$lib/api';
	import PartnerTable from '$lib/components/partners/PartnerTable.svelte';
	import { 
		Plus, 
		RefreshCw, 
		AlertCircle, 
		Search,
		Filter
	} from 'lucide-svelte';
	import { goto } from '$app/navigation';

	const queryClient = useQueryClient();

	const partnersQuery = createQuery(() => ({
		queryKey: ['partners'],
		queryFn: () => PartnerService.listPartners()
	}));

	const deleteMutation = createMutation(() => ({
		mutationFn: (id: string) => PartnerService.deletePartner(id),
		onSuccess: () => {
			queryClient.invalidateQueries({ queryKey: ['partners'] });
		},
		onError: (err: any) => {
			alert('Fehler beim Löschen: ' + err.message);
		}
	}));

	function handleEdit(id: string) {
		goto(`/partners/${id}/edit`);
	}

	function handleDelete(id: string) {
		if (confirm('Möchten Sie diesen Partner wirklich löschen?')) {
			deleteMutation.mutate(id);
		}
	}
</script>

<div class="space-y-8">
	<!-- Header Section -->
	<div class="flex flex-col md:flex-row md:items-center justify-between gap-4">
		<div>
			<h1 class="text-3xl font-bold text-gray-900 tracking-tight">Partner</h1>
			<p class="text-gray-500 mt-1 font-medium">Verwalten Sie Ihre Geschäftspartner und deren Profile.</p>
		</div>
		
		<div class="flex items-center space-x-3">
			<button 
				onclick={() => queryClient.invalidateQueries({ queryKey: ['partners'] })}
				class="p-2.5 rounded-xl border border-gray-200 text-gray-500 hover:bg-white hover:shadow-sm transition-all"
				title="Aktualisieren"
			>
				<RefreshCw class="w-5 h-5 {partnersQuery.isFetching ? 'animate-spin' : ''}" />
			</button>
			<a 
				href="/partners/new"
				class="flex items-center space-x-2 bg-indigo-600 hover:bg-indigo-700 text-white px-5 py-2.5 rounded-xl font-semibold shadow-md shadow-indigo-100 transition-all active:scale-95"
			>
				<Plus class="w-5 h-5" />
				<span>Partner anlegen</span>
			</a>
		</div>
	</div>

	<!-- Stats / Search Bar -->
	<div class="grid grid-cols-1 md:grid-cols-3 gap-6">
		<div class="bg-indigo-50 border border-indigo-100 rounded-2xl p-6">
			<div class="text-indigo-600 text-sm font-bold uppercase tracking-wider">Gesamt</div>
			<div class="text-4xl font-extrabold text-indigo-900 mt-1">{partnersQuery.data?.length || 0}</div>
		</div>
		
		<div class="md:col-span-2 bg-white border border-gray-100 rounded-2xl p-4 flex items-center shadow-sm">
			<Search class="w-5 h-5 text-gray-400 ml-2" />
			<input 
				type="text" 
				placeholder="Partner suchen..." 
				class="flex-1 border-none bg-transparent focus:ring-0 text-gray-900 placeholder:text-gray-400 font-medium px-4"
			/>
			<div class="h-8 w-px bg-gray-100 mx-2"></div>
			<button class="flex items-center space-x-2 px-3 py-1.5 rounded-lg hover:bg-gray-50 text-gray-600 transition-colors">
				<Filter class="w-4 h-4" />
				<span class="text-sm font-semibold">Filter</span>
			</button>
		</div>
	</div>

	<!-- Content Section -->
	{#if partnersQuery.isLoading}
		<div class="flex flex-col items-center justify-center py-32 space-y-4">
			<div class="w-12 h-12 border-4 border-indigo-100 border-t-indigo-600 rounded-full animate-spin"></div>
			<p class="text-gray-500 font-medium animate-pulse">Partner werden geladen...</p>
		</div>
	{:else if partnersQuery.isError}
		<div class="bg-red-50 border border-red-100 rounded-2xl p-12 flex flex-col items-center text-center">
			<div class="w-16 h-16 bg-red-100 text-red-600 rounded-full flex items-center justify-center mb-4">
				<AlertCircle class="w-8 h-8" />
			</div>
			<h3 class="text-xl font-bold text-red-900">Fehler beim Laden</h3>
			<p class="text-red-600 mt-2 max-w-md font-medium">{partnersQuery.error?.message}</p>
			<button 
				onclick={() => partnersQuery.refetch()}
				class="mt-6 px-6 py-2 bg-red-600 text-white rounded-xl font-bold hover:bg-red-700 transition-colors"
			>
				Erneut versuchen
			</button>
		</div>
	{:else if partnersQuery.data}
		<PartnerTable 
			partners={partnersQuery.data} 
			onEdit={handleEdit} 
			onDelete={handleDelete} 
		/>
	{/if}
</div>

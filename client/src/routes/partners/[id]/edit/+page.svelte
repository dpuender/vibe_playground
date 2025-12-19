<script lang="ts">
	import { createQuery, createMutation, useQueryClient } from '@tanstack/svelte-query';
	import { DefaultService as PartnerService } from '$lib/api';
	import PartnerForm from '$lib/components/partners/PartnerForm.svelte';
	import type { Partner } from '$lib/api/generated';
	import { goto } from '$app/navigation';
	import { page } from '$app/state';
	import { ChevronLeft, AlertCircle } from 'lucide-svelte';

	const id = page.params.id;
	const queryClient = useQueryClient();

	const partnerQuery = createQuery(() => ({
		queryKey: ['partner', id],
		queryFn: () => PartnerService.getPartner(id)
	}));

	const mutation = createMutation(() => ({
		mutationFn: (updatedPartner: Partner) => PartnerService.updatePartner(id, updatedPartner),
		onSuccess: () => {
			queryClient.invalidateQueries({ queryKey: ['partners'] });
			queryClient.invalidateQueries({ queryKey: ['partner', id] });
			goto('/partners');
		}
	}));

	function handleSave(partner: Partner) {
		mutation.mutate(partner);
	}

	function handleCancel() {
		goto('/partners');
	}
</script>

<div class="max-w-3xl mx-auto space-y-8">
	<div>
		<a 
			href="/partners" 
			class="inline-flex items-center text-sm font-semibold text-gray-500 hover:text-indigo-600 transition-colors mb-4 group"
		>
			<ChevronLeft class="w-4 h-4 mr-1 transition-transform group-hover:-translate-x-1" />
			Zurück zur Übersicht
		</a>
		<h1 class="text-3xl font-bold text-gray-900 tracking-tight">Partner bearbeiten</h1>
		<p class="text-gray-500 mt-1 font-medium">Aktualisieren Sie die Informationen des Partners.</p>
	</div>

	{#if partnerQuery.isLoading}
		<div class="flex flex-col items-center justify-center py-20 space-y-4">
			<div class="w-10 h-10 border-4 border-indigo-100 border-t-indigo-600 rounded-full animate-spin"></div>
			<p class="text-gray-500 font-medium">Partnerdaten werden geladen...</p>
		</div>
	{:else if partnerQuery.isError}
		<div class="bg-red-50 border border-red-100 rounded-2xl p-8 flex flex-col items-center text-center">
			<AlertCircle class="w-10 h-10 text-red-600 mb-2" />
			<h3 class="text-lg font-bold text-red-900">Partner nicht gefunden</h3>
			<p class="text-red-600 mt-2 font-medium">{partnerQuery.error?.message}</p>
			<button 
				onclick={() => goto('/partners')}
				class="mt-4 text-indigo-600 font-bold hover:underline"
			>
				Zurück zur Liste
			</button>
		</div>
	{:else if partnerQuery.data}
		<PartnerForm 
			partner={partnerQuery.data}
			onSave={handleSave} 
			onCancel={handleCancel} 
			isLoading={mutation.isPending}
			error={mutation.error?.message}
		/>
	{/if}
</div>

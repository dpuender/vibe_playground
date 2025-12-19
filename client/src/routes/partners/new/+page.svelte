<script lang="ts">
	import { createMutation, useQueryClient } from '@tanstack/svelte-query';
	import { DefaultService as PartnerService } from '$lib/api';
	import PartnerForm from '$lib/components/partners/PartnerForm.svelte';
	import type { Partner } from '$lib/api/generated';
	import { goto } from '$app/navigation';
	import { ChevronLeft } from 'lucide-svelte';

	const queryClient = useQueryClient();

	const mutation = createMutation(() => ({
		mutationFn: (newPartner: Partner) => PartnerService.createPartner(newPartner),
		onSuccess: () => {
			queryClient.invalidateQueries({ queryKey: ['partners'] });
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
		<h1 class="text-3xl font-bold text-gray-900 tracking-tight">Neuen Partner anlegen</h1>
		<p class="text-gray-500 mt-1 font-medium">Geben Sie die Basisdaten für den neuen Partner ein.</p>
	</div>

	<PartnerForm 
		onSave={handleSave} 
		onCancel={handleCancel} 
		isLoading={mutation.isPending}
		error={mutation.error?.message}
	/>
</div>

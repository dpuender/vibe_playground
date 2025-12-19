<script lang="ts">
	import { 
		Edit, 
		Trash2, 
		MoreVertical, 
		ExternalLink,
		User
	} from 'lucide-svelte';
	import type { Partner } from '$lib/api/generated';

	let { partners, onEdit, onDelete } = $props<{
		partners: Partner[];
		onEdit: (id: string) => void;
		onDelete: (id: string) => void;
	}>();

	let openMenuId = $state<string | null>(null);

	function toggleMenu(id: string) {
		openMenuId = openMenuId === id ? null : id;
	}

	function closeMenu() {
		openMenuId = null;
	}
</script>

<div class="bg-white rounded-2xl shadow-sm border border-gray-100 overflow-hidden">
	<div class="overflow-x-auto">
		<table class="w-full text-left border-collapse">
			<thead>
				<tr class="bg-gray-50/50 border-b border-gray-100">
					<th class="px-6 py-4 text-xs font-semibold text-gray-500 uppercase tracking-wider">Partner</th>
					<th class="px-6 py-4 text-xs font-semibold text-gray-500 uppercase tracking-wider">Kontakt</th>
					<th class="px-6 py-4 text-xs font-semibold text-gray-500 uppercase tracking-wider">Status</th>
					<th class="px-6 py-4 text-xs font-semibold text-gray-500 uppercase tracking-wider text-right">Aktionen</th>
				</tr>
			</thead>
			<tbody class="divide-y divide-gray-100">
				{#each partners as partner (partner.id)}
					<tr class="hover:bg-gray-50/50 transition-colors group">
						<td class="px-6 py-4">
							<div class="flex items-center">
								<div class="w-10 h-10 rounded-full bg-indigo-50 flex items-center justify-center text-indigo-600 mr-3 shrink-0 group-hover:bg-indigo-100 transition-colors">
									<User class="w-5 h-5" />
								</div>
								<div>
									<div class="font-semibold text-gray-900">{partner.name}</div>
									<div class="text-xs text-gray-500">ID: {partner.id}</div>
								</div>
							</div>
						</td>
						<td class="px-6 py-4 text-sm text-gray-600">
							<!-- Metadata might not be in the direct DTO but we keep it clean -->
							Verfügbar
						</td>
						<td class="px-6 py-4">
							<span class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-green-100 text-green-800">
								Aktiv
							</span>
						</td>
						<td class="px-6 py-4 text-right relative">
							<div class="flex items-center justify-end space-x-2">
								<button 
									onclick={() => onEdit(partner.id!)}
									class="p-2 text-gray-400 hover:text-indigo-600 hover:bg-indigo-50 rounded-lg transition-all"
									title="Bearbeiten"
								>
									<Edit class="w-4.5 h-4.5" />
								</button>
								<button 
									onclick={() => onDelete(partner.id!)}
									class="p-2 text-gray-400 hover:text-red-600 hover:bg-red-50 rounded-lg transition-all"
									title="Löschen"
								>
									<Trash2 class="w-4.5 h-4.5" />
								</button>
							</div>
						</td>
					</tr>
				{/each}
				{#if partners.length === 0}
					<tr>
						<td colspan="4" class="px-6 py-12 text-center text-gray-400 italic">
							Keine Partner gefunden. Legen Sie einen neuen Partner an.
						</td>
					</tr>
				{/if}
			</tbody>
		</table>
	</div>
</div>

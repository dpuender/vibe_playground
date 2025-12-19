<script lang="ts">
	import { 
		Save, 
		X, 
		Loader2,
		AlertCircle
	} from 'lucide-svelte';
	import type { Partner } from '$lib/api/generated';

	let { partner = { name: '' }, onSave, onCancel, isLoading = false, error = null } = $props<{
		partner?: Partial<Partner>;
		onSave: (partner: Partner) => void;
		onCancel: () => void;
		isLoading?: boolean;
		error?: string | null;
	}>();

	let formData = $state({
		name: '',
		email: '',
		phone: '',
		address: ''
	});

	$effect(() => {
		if (partner.name && !formData.name) formData.name = partner.name || '';
		if (partner.email && !formData.email) formData.email = partner.email || '';
		if (partner.phone && !formData.phone) formData.phone = partner.phone || '';
		if (partner.address && !formData.address) formData.address = partner.address || '';
	});

	let errors = $state({
		name: '',
		email: '',
		phone: '',
		address: ''
	});

	function validate() {
		let isValid = true;
		
		if (!formData.name.trim()) {
			errors.name = 'Der Name ist erforderlich';
			isValid = false;
		} else {
			errors.name = '';
		}

		if (!formData.email.trim()) {
			errors.email = 'Die E-Mail ist erforderlich';
			isValid = false;
		} else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(formData.email)) {
			errors.email = 'Ungültiges E-Mail-Format';
			isValid = false;
		} else {
			errors.email = '';
		}

		return isValid;
	}

	function handleSubmit(e: SubmitEvent) {
		e.preventDefault();
		if (validate()) {
			onSave({
				...partner,
				name: formData.name,
				email: formData.email,
				phone: formData.phone,
				address: formData.address
			} as Partner);
		}
	}
</script>

<div class="bg-white rounded-2xl shadow-sm border border-gray-100 p-8 max-w-2xl mx-auto">
	<form onsubmit={handleSubmit} class="space-y-6">
		{#if error}
			<div class="p-4 bg-red-50 border border-red-100 rounded-xl flex items-start space-x-3 text-red-600">
				<AlertCircle class="w-5 h-5 shrink-0 mt-0.5" />
				<div class="text-sm font-medium">{error}</div>
			</div>
		{/if}

		<div class="grid grid-cols-1 md:grid-cols-2 gap-6">
			<div class="space-y-2">
				<label for="name" class="block text-sm font-semibold text-gray-700 ml-1">
					Name des Partners
				</label>
				<input
					type="text"
					id="name"
					bind:value={formData.name}
					placeholder="z.B. Schmidt & Co."
					class="w-full px-4 py-3 rounded-xl border border-gray-200 focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500 outline-none transition-all placeholder:text-gray-400"
					class:border-red-300={errors.name}
					class:bg-red-50={errors.name}
					disabled={isLoading}
				/>
				{#if errors.name}
					<p class="text-xs text-red-500 font-medium ml-1">{errors.name}</p>
				{/if}
			</div>

			<div class="space-y-2">
				<label for="email" class="block text-sm font-semibold text-gray-700 ml-1">
					E-Mail Adresse
				</label>
				<input
					type="email"
					id="email"
					bind:value={formData.email}
					placeholder="partner@beispiel.de"
					class="w-full px-4 py-3 rounded-xl border border-gray-200 focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500 outline-none transition-all placeholder:text-gray-400"
					class:border-red-300={errors.email}
					class:bg-red-50={errors.email}
					disabled={isLoading}
				/>
				{#if errors.email}
					<p class="text-xs text-red-500 font-medium ml-1">{errors.email}</p>
				{/if}
			</div>

			<div class="space-y-2">
				<label for="phone" class="block text-sm font-semibold text-gray-700 ml-1">
					Telefonnummer
				</label>
				<input
					type="tel"
					id="phone"
					bind:value={formData.phone}
					placeholder="+49 123 456789"
					class="w-full px-4 py-3 rounded-xl border border-gray-200 focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500 outline-none transition-all placeholder:text-gray-400"
					disabled={isLoading}
				/>
			</div>

			<div class="space-y-2">
				<label for="address" class="block text-sm font-semibold text-gray-700 ml-1">
					Anschrift
				</label>
				<input
					type="text"
					id="address"
					bind:value={formData.address}
					placeholder="Musterstraße 1, 12345 Stadt"
					class="w-full px-4 py-3 rounded-xl border border-gray-200 focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500 outline-none transition-all placeholder:text-gray-400"
					disabled={isLoading}
				/>
			</div>
		</div>

		<div class="pt-4 flex items-center justify-end space-x-3">
			<button
				type="button"
				onclick={onCancel}
				class="px-6 py-2.5 rounded-xl border border-gray-200 text-gray-600 font-semibold hover:bg-gray-50 transition-colors"
				disabled={isLoading}
			>
				Abbrechen
			</button>
			<button
				type="submit"
				class="px-6 py-2.5 rounded-xl bg-indigo-600 text-white font-semibold hover:bg-indigo-700 focus:ring-4 focus:ring-indigo-100 transition-all flex items-center justify-center space-x-2 min-w-[120px]"
				disabled={isLoading}
			>
				{#if isLoading}
					<Loader2 class="w-4 h-4 animate-spin" />
				{:else}
					<Save class="w-4 h-4" />
				{/if}
				<span>Speichern</span>
			</button>
		</div>
	</form>
</div>

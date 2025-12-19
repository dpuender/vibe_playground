<script lang="ts">
	import { enhance } from '$app/forms';
	let { form } = $props();
</script>

<div class="flex items-center justify-center bg-gray-50 px-4 py-12 sm:px-6 lg:px-8">
	<div class="w-full max-w-md space-y-8 rounded-2xl bg-white p-8 shadow-xl">
		<div>
			<h2 class="mt-6 text-center text-3xl font-bold tracking-tight text-gray-900">
				Anmelden
			</h2>
			<p class="mt-2 text-center text-sm text-gray-600">
				Partner Management System
			</p>
		</div>
		<form class="mt-8 space-y-6" method="POST" use:enhance>
			<input type="hidden" name="remember" value="true" />
			<div class="-space-y-px rounded-md">
				<div class="mb-4">
					<label for="username" class="block text-sm font-medium text-gray-700">Benutzername</label>
					<input
						id="username"
						name="username"
						type="text"
						required
						class="mt-1 block w-full rounded-md border-gray-300 px-3 py-2 shadow-sm focus:border-indigo-500 focus:outline-none focus:ring-indigo-500 sm:text-sm"
						placeholder="admin"
					/>
				</div>
				<div>
					<label for="password" class="block text-sm font-medium text-gray-700">Passwort</label>
					<input
						id="password"
						name="password"
						type="password"
						required
						class="mt-1 block w-full rounded-md border-gray-300 px-3 py-2 shadow-sm focus:border-indigo-500 focus:outline-none focus:ring-indigo-500 sm:text-sm"
						placeholder="••••••••"
					/>
				</div>
			</div>

			{#if form?.missing}
				<p class="text-sm text-red-600">Bitte Benutzername und Passwort eingeben.</p>
			{/if}
			{#if form?.incorrect}
				<p class="text-sm text-red-600">Ungültiger Benutzername oder Passwort.</p>
			{/if}

			<div>
				<button
					type="submit"
					class="group relative flex w-full justify-center rounded-md border border-transparent bg-indigo-600 px-4 py-2 text-sm font-medium text-white hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:ring-offset-2"
				>
					Anmelden
				</button>
			</div>
		</form>
	</div>
</div>

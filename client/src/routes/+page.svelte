<script lang="ts">
	import { 
		Users, 
		ShieldCheck, 
		ArrowRight, 
		Zap,
		Shield,
		Layout
	} from 'lucide-svelte';
	import { auth } from '$lib/stores/auth';
</script>

<div class="space-y-12">
	<!-- Hero Section -->
	<section class="relative overflow-hidden rounded-3xl bg-indigo-600 p-8 md:p-12 text-white shadow-xl shadow-indigo-100">
		<div class="relative z-10 max-w-2xl">
			<h1 class="text-4xl md:text-5xl font-extrabold tracking-tight mb-4">
				Willkommen beim <span class="text-indigo-200">Vibe Manager</span>
			</h1>
			<p class="text-lg md:text-xl text-indigo-100 font-medium leading-relaxed">
				Effizientes Partnermanagement und Rollenverwaltung in einer modernen, intuitiven Oberfläche.
			</p>
			
			<div class="mt-8 flex flex-wrap gap-4">
				<a 
					href="/partners" 
					class="inline-flex items-center px-6 py-3 bg-white text-indigo-600 font-bold rounded-xl hover:bg-indigo-50 transition-colors shadow-lg"
				>
					Partner verwalten
					<ArrowRight class="ml-2 w-5 h-5" />
				</a>
				{#if !$auth}
					<a 
						href="/login" 
						class="inline-flex items-center px-6 py-3 bg-indigo-500 text-white font-bold rounded-xl hover:bg-indigo-400 transition-colors border border-indigo-400"
					>
						Jetzt anmelden
					</a>
				{/if}
			</div>
		</div>

		<!-- Decorative elements -->
		<div class="absolute top-0 right-0 -mr-16 -mt-16 w-64 h-64 bg-indigo-500 rounded-full opacity-20 blur-3xl"></div>
		<div class="absolute bottom-0 right-0 mr-12 mb-12 w-32 h-32 bg-indigo-400 rounded-full opacity-20 blur-2xl"></div>
	</section>

	<!-- Features Grid -->
	<div class="grid grid-cols-1 md:grid-cols-3 gap-8">
		<div class="bg-white p-8 rounded-2xl border border-gray-100 shadow-sm hover:shadow-md transition-shadow group">
			<div class="w-12 h-12 bg-blue-50 text-blue-600 rounded-xl flex items-center justify-center mb-6 group-hover:scale-110 transition-transform">
				<Users class="w-6 h-6" />
			</div>
			<h3 class="text-xl font-bold text-gray-900 mb-2">Partner CRM</h3>
			<p class="text-gray-500 leading-relaxed font-medium">
				Zentrale Verwaltung aller Partnerdaten mit Such- und Filterfunktionen für maximale Übersicht.
			</p>
		</div>

		<div class="bg-white p-8 rounded-2xl border border-gray-100 shadow-sm hover:shadow-md transition-shadow group">
			<div class="w-12 h-12 bg-purple-50 text-purple-600 rounded-xl flex items-center justify-center mb-6 group-hover:scale-110 transition-transform">
				<ShieldCheck class="w-6 h-6" />
			</div>
			<h3 class="text-xl font-bold text-gray-900 mb-2">RBAC System</h3>
			<p class="text-gray-500 leading-relaxed font-medium">
				Flexible Rollenzuweisung und Berechtigungsmanagement für Ihre gesamte Organisation.
			</p>
		</div>

		<div class="bg-white p-8 rounded-2xl border border-gray-100 shadow-sm hover:shadow-md transition-shadow group">
			<div class="w-12 h-12 bg-amber-50 text-amber-600 rounded-xl flex items-center justify-center mb-6 group-hover:scale-110 transition-transform">
				<Zap class="w-6 h-6" />
			</div>
			<h3 class="text-xl font-bold text-gray-900 mb-2">Echtzeit API</h3>
			<p class="text-gray-500 leading-relaxed font-medium">
				Nahtlose Integration mit der Backend-API für sofortige Datenaktualität und hohe Performance.
			</p>
		</div>
	</div>

	<!-- Info Section -->
	<div class="bg-gray-900 rounded-3xl p-8 md:p-12 text-white flex flex-col md:flex-row items-center gap-12 overflow-hidden relative">
		<div class="flex-1 space-y-6 relative z-10">
			<div class="inline-flex items-center px-3 py-1 bg-gray-800 rounded-full text-xs font-bold uppercase tracking-wider text-indigo-400 border border-gray-700">
				Sicherheit an erster Stelle
			</div>
			<h2 class="text-3xl font-bold tracking-tight">Geschützte Daten & Transparenz</h2>
			<ul class="space-y-4">
				<li class="flex items-center space-x-3">
					<div class="w-6 h-6 bg-green-500/10 text-green-500 rounded-full flex items-center justify-center shrink-0">
						<Shield class="w-3.5 h-3.5" />
					</div>
					<span class="text-gray-300 font-medium">End-to-End validierte API Anfragen</span>
				</li>
				<li class="flex items-center space-x-3">
					<div class="w-6 h-6 bg-green-500/10 text-green-500 rounded-full flex items-center justify-center shrink-0">
						<Layout class="w-3.5 h-3.5" />
					</div>
					<span class="text-gray-300 font-medium">Responsive Design für Desktop & Tablet</span>
				</li>
			</ul>
		</div>
		<div class="flex-1 relative">
			<div class="relative z-10 bg-gray-800 border border-gray-700 rounded-2xl p-6 shadow-2xl skew-y-3 -rotate-2">
				<div class="flex items-center space-x-2 mb-4">
					<div class="w-3 h-3 rounded-full bg-red-500"></div>
					<div class="w-3 h-3 rounded-full bg-yellow-500"></div>
					<div class="w-3 h-3 rounded-full bg-green-500"></div>
				</div>
				<div class="space-y-3">
					<div class="h-4 bg-gray-700 rounded-full w-3/4"></div>
					<div class="h-4 bg-gray-700 rounded-full w-1/2"></div>
					<div class="h-20 bg-gray-700/50 rounded-xl w-full"></div>
				</div>
			</div>
			<!-- Glowing background -->
			<div class="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-full h-full bg-indigo-500/20 blur-[100px]"></div>
		</div>
	</div>
</div>

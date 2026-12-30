/**
 * Construction React vers /react/ et relais de /api en développement.
 *
 * <p>Fichier : songo-react/vite.config.js<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 *
 * Configuration Vite.
 * Fonctionnalités détaillées :
 * - Construit l'interface React sous /react/ et relaie l'API en développement
 */
import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

export default defineConfig({
    base: '/react/',
    plugins: [react()],
    build: { outDir: 'target/classes/static/react', emptyOutDir: true },
    server: { proxy: { '/api': 'http://127.0.0.1:8080' } },
});

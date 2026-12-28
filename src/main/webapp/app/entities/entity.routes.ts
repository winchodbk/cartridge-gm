import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'ciudad',
    data: { pageTitle: 'cartridgeGmApp.ciudad.home.title' },
    loadChildren: () => import('./ciudad/ciudad.routes'),
  },
  {
    path: 'apodo-equipo',
    data: { pageTitle: 'cartridgeGmApp.apodoEquipo.home.title' },
    loadChildren: () => import('./apodo-equipo/apodo-equipo.routes'),
  },
  {
    path: 'nombre',
    data: { pageTitle: 'cartridgeGmApp.nombre.home.title' },
    loadChildren: () => import('./nombre/nombre.routes'),
  },
  {
    path: 'apellido',
    data: { pageTitle: 'cartridgeGmApp.apellido.home.title' },
    loadChildren: () => import('./apellido/apellido.routes'),
  },
  {
    path: 'arquetipo-jugador',
    data: { pageTitle: 'cartridgeGmApp.arquetipoJugador.home.title' },
    loadChildren: () => import('./arquetipo-jugador/arquetipo-jugador.routes'),
  },
  {
    path: 'preset-liga',
    data: { pageTitle: 'cartridgeGmApp.presetLiga.home.title' },
    loadChildren: () => import('./preset-liga/preset-liga.routes'),
  },
  {
    path: 'lesion',
    data: { pageTitle: 'cartridgeGmApp.lesion.home.title' },
    loadChildren: () => import('./lesion/lesion.routes'),
  },
  {
    path: 'estilo-juego',
    data: { pageTitle: 'cartridgeGmApp.estiloJuego.home.title' },
    loadChildren: () => import('./estilo-juego/estilo-juego.routes'),
  },
  /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
];

export default routes;

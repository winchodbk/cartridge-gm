import { IconProp } from '@fortawesome/fontawesome-svg-core';

export interface Maestro {
  /** Clave de la entidad en las traducciones */
  clave: string;
  ruta: string;
  api: string;
  icono: IconProp;
}

export interface GrupoMaestros {
  clave: 'liga' | 'jugadores' | 'partido';
  maestros: Maestro[];
}

/** Al generar una entidad nueva con JHipster, añádela aquí para que salga en el panel. */
export const GRUPOS_MAESTROS: GrupoMaestros[] = [
  {
    clave: 'liga',
    maestros: [
      { clave: 'presetLiga', ruta: '/preset-liga', api: 'api/preset-ligas', icono: 'trophy' },
      { clave: 'ciudad', ruta: '/ciudad', api: 'api/ciudads', icono: 'city' },
      { clave: 'apodoEquipo', ruta: '/apodo-equipo', api: 'api/apodo-equipos', icono: 'flag' },
    ],
  },
  {
    clave: 'jugadores',
    maestros: [
      { clave: 'arquetipoJugador', ruta: '/arquetipo-jugador', api: 'api/arquetipo-jugadors', icono: 'users' },
      { clave: 'nombre', ruta: '/nombre', api: 'api/nombres', icono: 'user' },
      { clave: 'apellido', ruta: '/apellido', api: 'api/apellidos', icono: 'id-card' },
    ],
  },
  {
    clave: 'partido',
    maestros: [
      { clave: 'estiloJuego', ruta: '/estilo-juego', api: 'api/estilo-juegos', icono: 'basketball-ball' },
      { clave: 'lesion', ruta: '/lesion', api: 'api/lesions', icono: 'first-aid' },
    ],
  },
];

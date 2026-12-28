import { IPresetLiga, NewPresetLiga } from './preset-liga.model';

export const sampleWithRequiredData: IPresetLiga = {
  id: 130,
  codigo: 'amidst',
  nombreEs: 'blare',
  nombreEn: 'yahoo however',
  numEquipos: 12,
  tamanoPlantilla: 13,
  limiteEstrellas: 217,
  rondasDraft: 8,
};

export const sampleWithPartialData: IPresetLiga = {
  id: 17405,
  codigo: 'component accomplishment plus',
  nombreEs: 'spout',
  nombreEn: 'zowie',
  numEquipos: 18,
  tamanoPlantilla: 10,
  limiteEstrellas: 208,
  rondasDraft: 3,
  rookiesExtra: 33,
  nombreCopaEn: 'desire cupboard yawningly',
  plazasPlayoffs: 2,
  mejorDePlayoffs: 7,
  ajusteNivelJugadores: -9,
  mediaPorEstrella: 3,
  edadInicioDeclive: 42,
  exponenteAnotacion: 5.82,
};

export const sampleWithFullData: IPresetLiga = {
  id: 29367,
  codigo: 'particle with legal',
  nombreEs: 'placebo provided',
  nombreEn: 'beggar because',
  numEquipos: 20,
  tamanoPlantilla: 13,
  limiteEstrellas: 483,
  rondasDraft: 8,
  rookiesExtra: 57,
  minJugadoresPlantilla: 16,
  maxAnosContrato: 6,
  diasMercado: 15,
  nombreCopaEs: 'whoa boss',
  nombreCopaEn: 'lasting upbeat decision-making',
  plazasCopa: 5,
  plazasPlayoffs: 5,
  mejorDePlayoffs: 1,
  ajusteNivelJugadores: -5,
  ajusteNivelRookies: 0,
  mediaPrimeraEstrella: 68,
  mediaPorEstrella: 12,
  edadFinProgresion: 20,
  edadInicioDeclive: 33,
  edadMinRetiro: 42,
  factorRetiro: 4.78,
  exponenteAnotacion: 5.17,
  esDefecto: true,
};

export const sampleWithNewData: NewPresetLiga = {
  codigo: 'yahoo barring',
  nombreEs: 'meanwhile per',
  nombreEn: 'midst advanced',
  numEquipos: 32,
  tamanoPlantilla: 11,
  limiteEstrellas: 391,
  rondasDraft: 5,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

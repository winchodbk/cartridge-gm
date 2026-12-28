export interface IPresetLiga {
  id: number;
  codigo?: string | null;
  nombreEs?: string | null;
  nombreEn?: string | null;
  numEquipos?: number | null;
  tamanoPlantilla?: number | null;
  limiteEstrellas?: number | null;
  rondasDraft?: number | null;
  rookiesExtra?: number | null;
  minJugadoresPlantilla?: number | null;
  maxAnosContrato?: number | null;
  diasMercado?: number | null;
  nombreCopaEs?: string | null;
  nombreCopaEn?: string | null;
  plazasCopa?: number | null;
  plazasPlayoffs?: number | null;
  mejorDePlayoffs?: number | null;
  ajusteNivelJugadores?: number | null;
  ajusteNivelRookies?: number | null;
  mediaPrimeraEstrella?: number | null;
  mediaPorEstrella?: number | null;
  edadFinProgresion?: number | null;
  edadInicioDeclive?: number | null;
  edadMinRetiro?: number | null;
  factorRetiro?: number | null;
  exponenteAnotacion?: number | null;
  esDefecto?: boolean | null;
}

export type NewPresetLiga = Omit<IPresetLiga, 'id'> & { id: null };

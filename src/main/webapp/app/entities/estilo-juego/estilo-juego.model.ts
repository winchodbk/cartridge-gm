export interface IEstiloJuego {
  id: number;
  codigo?: string | null;
  nombreEs?: string | null;
  nombreEn?: string | null;
  descripcionEs?: string | null;
  descripcionEn?: string | null;
  ritmo?: number | null;
  multiplicadorDefensa?: number | null;
  pesoAtaqueTiroExt?: number | null;
  pesoAtaqueTiroInt?: number | null;
  pesoAtaquePase?: number | null;
  pesoAtaqueRebote?: number | null;
  pesoPuntosTiroExt?: number | null;
  pesoPuntosTiroInt?: number | null;
  activo?: boolean | null;
}

export type NewEstiloJuego = Omit<IEstiloJuego, 'id'> & { id: null };

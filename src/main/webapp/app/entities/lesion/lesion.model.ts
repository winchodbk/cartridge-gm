export interface ILesion {
  id: number;
  codigo?: string | null;
  nombreEs?: string | null;
  nombreEn?: string | null;
  probabilidad?: number | null;
  duracionMinJornadas?: number | null;
  duracionMaxJornadas?: number | null;
  penalizacionRating?: number | null;
  activo?: boolean | null;
}

export type NewLesion = Omit<ILesion, 'id'> & { id: null };

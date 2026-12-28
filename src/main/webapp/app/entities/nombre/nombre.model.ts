export interface INombre {
  id: number;
  valor?: string | null;
  activo?: boolean | null;
}

export type NewNombre = Omit<INombre, 'id'> & { id: null };

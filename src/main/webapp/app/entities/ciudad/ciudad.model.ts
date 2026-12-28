import { Conferencia } from 'app/entities/enumerations/conferencia.model';

export interface ICiudad {
  id: number;
  nombre?: string | null;
  abreviatura?: string | null;
  conferencia?: keyof typeof Conferencia | null;
  activa?: boolean | null;
}

export type NewCiudad = Omit<ICiudad, 'id'> & { id: null };

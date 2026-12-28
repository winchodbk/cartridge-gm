import { IApodoEquipo, NewApodoEquipo } from './apodo-equipo.model';

export const sampleWithRequiredData: IApodoEquipo = {
  id: 42,
  nombre: 'usefully calculating reproachfully',
};

export const sampleWithPartialData: IApodoEquipo = {
  id: 19300,
  nombre: 'given',
  activo: true,
};

export const sampleWithFullData: IApodoEquipo = {
  id: 8329,
  nombre: 'where gullible incidentally',
  activo: false,
};

export const sampleWithNewData: NewApodoEquipo = {
  nombre: 'of',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

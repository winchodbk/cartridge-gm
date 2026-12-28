import { INombre, NewNombre } from './nombre.model';

export const sampleWithRequiredData: INombre = {
  id: 26319,
  valor: 'fine whether save',
};

export const sampleWithPartialData: INombre = {
  id: 13267,
  valor: 'inasmuch whoa',
  activo: true,
};

export const sampleWithFullData: INombre = {
  id: 30188,
  valor: 'coolly um midst',
  activo: false,
};

export const sampleWithNewData: NewNombre = {
  valor: 'pig',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

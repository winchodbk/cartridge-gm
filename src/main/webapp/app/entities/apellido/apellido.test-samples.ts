import { IApellido, NewApellido } from './apellido.model';

export const sampleWithRequiredData: IApellido = {
  id: 8664,
  valor: 'uh-huh',
};

export const sampleWithPartialData: IApellido = {
  id: 30730,
  valor: 'footnote on outback',
};

export const sampleWithFullData: IApellido = {
  id: 25433,
  valor: 'famously aggressive victoriously',
  activo: true,
};

export const sampleWithNewData: NewApellido = {
  valor: 'consequently scholarly amongst',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

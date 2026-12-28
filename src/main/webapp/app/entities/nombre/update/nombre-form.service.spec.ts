import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../nombre.test-samples';

import { NombreFormService } from './nombre-form.service';

describe('Nombre Form Service', () => {
  let service: NombreFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(NombreFormService);
  });

  describe('Service methods', () => {
    describe('createNombreFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createNombreFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            valor: expect.any(Object),
            activo: expect.any(Object),
          }),
        );
      });

      it('passing INombre should create a new form with FormGroup', () => {
        const formGroup = service.createNombreFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            valor: expect.any(Object),
            activo: expect.any(Object),
          }),
        );
      });
    });

    describe('getNombre', () => {
      it('should return NewNombre for default Nombre initial value', () => {
        const formGroup = service.createNombreFormGroup(sampleWithNewData);

        const nombre = service.getNombre(formGroup) as any;

        expect(nombre).toMatchObject(sampleWithNewData);
      });

      it('should return NewNombre for empty Nombre initial value', () => {
        const formGroup = service.createNombreFormGroup();

        const nombre = service.getNombre(formGroup) as any;

        expect(nombre).toMatchObject({});
      });

      it('should return INombre', () => {
        const formGroup = service.createNombreFormGroup(sampleWithRequiredData);

        const nombre = service.getNombre(formGroup) as any;

        expect(nombre).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing INombre should not enable id FormControl', () => {
        const formGroup = service.createNombreFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewNombre should disable id FormControl', () => {
        const formGroup = service.createNombreFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

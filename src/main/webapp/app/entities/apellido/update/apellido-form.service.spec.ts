import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../apellido.test-samples';

import { ApellidoFormService } from './apellido-form.service';

describe('Apellido Form Service', () => {
  let service: ApellidoFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ApellidoFormService);
  });

  describe('Service methods', () => {
    describe('createApellidoFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createApellidoFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            valor: expect.any(Object),
            activo: expect.any(Object),
          }),
        );
      });

      it('passing IApellido should create a new form with FormGroup', () => {
        const formGroup = service.createApellidoFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            valor: expect.any(Object),
            activo: expect.any(Object),
          }),
        );
      });
    });

    describe('getApellido', () => {
      it('should return NewApellido for default Apellido initial value', () => {
        const formGroup = service.createApellidoFormGroup(sampleWithNewData);

        const apellido = service.getApellido(formGroup) as any;

        expect(apellido).toMatchObject(sampleWithNewData);
      });

      it('should return NewApellido for empty Apellido initial value', () => {
        const formGroup = service.createApellidoFormGroup();

        const apellido = service.getApellido(formGroup) as any;

        expect(apellido).toMatchObject({});
      });

      it('should return IApellido', () => {
        const formGroup = service.createApellidoFormGroup(sampleWithRequiredData);

        const apellido = service.getApellido(formGroup) as any;

        expect(apellido).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IApellido should not enable id FormControl', () => {
        const formGroup = service.createApellidoFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewApellido should disable id FormControl', () => {
        const formGroup = service.createApellidoFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

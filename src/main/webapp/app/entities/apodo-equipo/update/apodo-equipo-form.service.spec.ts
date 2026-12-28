import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../apodo-equipo.test-samples';

import { ApodoEquipoFormService } from './apodo-equipo-form.service';

describe('ApodoEquipo Form Service', () => {
  let service: ApodoEquipoFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ApodoEquipoFormService);
  });

  describe('Service methods', () => {
    describe('createApodoEquipoFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createApodoEquipoFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nombre: expect.any(Object),
            activo: expect.any(Object),
          }),
        );
      });

      it('passing IApodoEquipo should create a new form with FormGroup', () => {
        const formGroup = service.createApodoEquipoFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nombre: expect.any(Object),
            activo: expect.any(Object),
          }),
        );
      });
    });

    describe('getApodoEquipo', () => {
      it('should return NewApodoEquipo for default ApodoEquipo initial value', () => {
        const formGroup = service.createApodoEquipoFormGroup(sampleWithNewData);

        const apodoEquipo = service.getApodoEquipo(formGroup) as any;

        expect(apodoEquipo).toMatchObject(sampleWithNewData);
      });

      it('should return NewApodoEquipo for empty ApodoEquipo initial value', () => {
        const formGroup = service.createApodoEquipoFormGroup();

        const apodoEquipo = service.getApodoEquipo(formGroup) as any;

        expect(apodoEquipo).toMatchObject({});
      });

      it('should return IApodoEquipo', () => {
        const formGroup = service.createApodoEquipoFormGroup(sampleWithRequiredData);

        const apodoEquipo = service.getApodoEquipo(formGroup) as any;

        expect(apodoEquipo).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IApodoEquipo should not enable id FormControl', () => {
        const formGroup = service.createApodoEquipoFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewApodoEquipo should disable id FormControl', () => {
        const formGroup = service.createApodoEquipoFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

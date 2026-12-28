import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../lesion.test-samples';

import { LesionFormService } from './lesion-form.service';

describe('Lesion Form Service', () => {
  let service: LesionFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(LesionFormService);
  });

  describe('Service methods', () => {
    describe('createLesionFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createLesionFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigo: expect.any(Object),
            nombreEs: expect.any(Object),
            nombreEn: expect.any(Object),
            probabilidad: expect.any(Object),
            duracionMinJornadas: expect.any(Object),
            duracionMaxJornadas: expect.any(Object),
            penalizacionRating: expect.any(Object),
            activo: expect.any(Object),
          }),
        );
      });

      it('passing ILesion should create a new form with FormGroup', () => {
        const formGroup = service.createLesionFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigo: expect.any(Object),
            nombreEs: expect.any(Object),
            nombreEn: expect.any(Object),
            probabilidad: expect.any(Object),
            duracionMinJornadas: expect.any(Object),
            duracionMaxJornadas: expect.any(Object),
            penalizacionRating: expect.any(Object),
            activo: expect.any(Object),
          }),
        );
      });
    });

    describe('getLesion', () => {
      it('should return NewLesion for default Lesion initial value', () => {
        const formGroup = service.createLesionFormGroup(sampleWithNewData);

        const lesion = service.getLesion(formGroup) as any;

        expect(lesion).toMatchObject(sampleWithNewData);
      });

      it('should return NewLesion for empty Lesion initial value', () => {
        const formGroup = service.createLesionFormGroup();

        const lesion = service.getLesion(formGroup) as any;

        expect(lesion).toMatchObject({});
      });

      it('should return ILesion', () => {
        const formGroup = service.createLesionFormGroup(sampleWithRequiredData);

        const lesion = service.getLesion(formGroup) as any;

        expect(lesion).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ILesion should not enable id FormControl', () => {
        const formGroup = service.createLesionFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewLesion should disable id FormControl', () => {
        const formGroup = service.createLesionFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

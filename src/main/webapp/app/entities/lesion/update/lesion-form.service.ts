import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import { ILesion, NewLesion } from '../lesion.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ILesion for edit and NewLesionFormGroupInput for create.
 */
type LesionFormGroupInput = ILesion | PartialWithRequiredKeyOf<NewLesion>;

type LesionFormDefaults = Pick<NewLesion, 'id' | 'activo'>;

type LesionFormGroupContent = {
  id: FormControl<ILesion['id'] | NewLesion['id']>;
  codigo: FormControl<ILesion['codigo']>;
  nombreEs: FormControl<ILesion['nombreEs']>;
  nombreEn: FormControl<ILesion['nombreEn']>;
  probabilidad: FormControl<ILesion['probabilidad']>;
  duracionMinJornadas: FormControl<ILesion['duracionMinJornadas']>;
  duracionMaxJornadas: FormControl<ILesion['duracionMaxJornadas']>;
  penalizacionRating: FormControl<ILesion['penalizacionRating']>;
  activo: FormControl<ILesion['activo']>;
};

export type LesionFormGroup = FormGroup<LesionFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class LesionFormService {
  createLesionFormGroup(lesion: LesionFormGroupInput = { id: null }): LesionFormGroup {
    const lesionRawValue = {
      ...this.getFormDefaults(),
      ...lesion,
    };
    return new FormGroup<LesionFormGroupContent>({
      id: new FormControl(
        { value: lesionRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      codigo: new FormControl(lesionRawValue.codigo, {
        validators: [Validators.required],
      }),
      nombreEs: new FormControl(lesionRawValue.nombreEs, {
        validators: [Validators.required],
      }),
      nombreEn: new FormControl(lesionRawValue.nombreEn, {
        validators: [Validators.required],
      }),
      probabilidad: new FormControl(lesionRawValue.probabilidad, {
        validators: [Validators.required, Validators.min(0), Validators.max(1)],
      }),
      duracionMinJornadas: new FormControl(lesionRawValue.duracionMinJornadas, {
        validators: [Validators.required, Validators.min(1), Validators.max(60)],
      }),
      duracionMaxJornadas: new FormControl(lesionRawValue.duracionMaxJornadas, {
        validators: [Validators.required, Validators.min(1), Validators.max(60)],
      }),
      penalizacionRating: new FormControl(lesionRawValue.penalizacionRating, {
        validators: [Validators.required, Validators.min(0), Validators.max(30)],
      }),
      activo: new FormControl(lesionRawValue.activo),
    });
  }

  getLesion(form: LesionFormGroup): ILesion | NewLesion {
    return form.getRawValue() as ILesion | NewLesion;
  }

  resetForm(form: LesionFormGroup, lesion: LesionFormGroupInput): void {
    const lesionRawValue = { ...this.getFormDefaults(), ...lesion };
    form.reset(
      {
        ...lesionRawValue,
        id: { value: lesionRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): LesionFormDefaults {
    return {
      id: null,
      activo: false,
    };
  }
}

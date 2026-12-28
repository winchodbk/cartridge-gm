import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import { IApodoEquipo, NewApodoEquipo } from '../apodo-equipo.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IApodoEquipo for edit and NewApodoEquipoFormGroupInput for create.
 */
type ApodoEquipoFormGroupInput = IApodoEquipo | PartialWithRequiredKeyOf<NewApodoEquipo>;

type ApodoEquipoFormDefaults = Pick<NewApodoEquipo, 'id' | 'activo'>;

type ApodoEquipoFormGroupContent = {
  id: FormControl<IApodoEquipo['id'] | NewApodoEquipo['id']>;
  nombre: FormControl<IApodoEquipo['nombre']>;
  activo: FormControl<IApodoEquipo['activo']>;
};

export type ApodoEquipoFormGroup = FormGroup<ApodoEquipoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ApodoEquipoFormService {
  createApodoEquipoFormGroup(apodoEquipo: ApodoEquipoFormGroupInput = { id: null }): ApodoEquipoFormGroup {
    const apodoEquipoRawValue = {
      ...this.getFormDefaults(),
      ...apodoEquipo,
    };
    return new FormGroup<ApodoEquipoFormGroupContent>({
      id: new FormControl(
        { value: apodoEquipoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nombre: new FormControl(apodoEquipoRawValue.nombre, {
        validators: [Validators.required],
      }),
      activo: new FormControl(apodoEquipoRawValue.activo),
    });
  }

  getApodoEquipo(form: ApodoEquipoFormGroup): IApodoEquipo | NewApodoEquipo {
    return form.getRawValue() as IApodoEquipo | NewApodoEquipo;
  }

  resetForm(form: ApodoEquipoFormGroup, apodoEquipo: ApodoEquipoFormGroupInput): void {
    const apodoEquipoRawValue = { ...this.getFormDefaults(), ...apodoEquipo };
    form.reset(
      {
        ...apodoEquipoRawValue,
        id: { value: apodoEquipoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ApodoEquipoFormDefaults {
    return {
      id: null,
      activo: false,
    };
  }
}

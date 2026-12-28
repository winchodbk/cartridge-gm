import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import { INombre, NewNombre } from '../nombre.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts INombre for edit and NewNombreFormGroupInput for create.
 */
type NombreFormGroupInput = INombre | PartialWithRequiredKeyOf<NewNombre>;

type NombreFormDefaults = Pick<NewNombre, 'id' | 'activo'>;

type NombreFormGroupContent = {
  id: FormControl<INombre['id'] | NewNombre['id']>;
  valor: FormControl<INombre['valor']>;
  activo: FormControl<INombre['activo']>;
};

export type NombreFormGroup = FormGroup<NombreFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class NombreFormService {
  createNombreFormGroup(nombre: NombreFormGroupInput = { id: null }): NombreFormGroup {
    const nombreRawValue = {
      ...this.getFormDefaults(),
      ...nombre,
    };
    return new FormGroup<NombreFormGroupContent>({
      id: new FormControl(
        { value: nombreRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      valor: new FormControl(nombreRawValue.valor, {
        validators: [Validators.required],
      }),
      activo: new FormControl(nombreRawValue.activo),
    });
  }

  getNombre(form: NombreFormGroup): INombre | NewNombre {
    return form.getRawValue() as INombre | NewNombre;
  }

  resetForm(form: NombreFormGroup, nombre: NombreFormGroupInput): void {
    const nombreRawValue = { ...this.getFormDefaults(), ...nombre };
    form.reset(
      {
        ...nombreRawValue,
        id: { value: nombreRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): NombreFormDefaults {
    return {
      id: null,
      activo: false,
    };
  }
}

import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import { IApellido, NewApellido } from '../apellido.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IApellido for edit and NewApellidoFormGroupInput for create.
 */
type ApellidoFormGroupInput = IApellido | PartialWithRequiredKeyOf<NewApellido>;

type ApellidoFormDefaults = Pick<NewApellido, 'id' | 'activo'>;

type ApellidoFormGroupContent = {
  id: FormControl<IApellido['id'] | NewApellido['id']>;
  valor: FormControl<IApellido['valor']>;
  activo: FormControl<IApellido['activo']>;
};

export type ApellidoFormGroup = FormGroup<ApellidoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ApellidoFormService {
  createApellidoFormGroup(apellido: ApellidoFormGroupInput = { id: null }): ApellidoFormGroup {
    const apellidoRawValue = {
      ...this.getFormDefaults(),
      ...apellido,
    };
    return new FormGroup<ApellidoFormGroupContent>({
      id: new FormControl(
        { value: apellidoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      valor: new FormControl(apellidoRawValue.valor, {
        validators: [Validators.required],
      }),
      activo: new FormControl(apellidoRawValue.activo),
    });
  }

  getApellido(form: ApellidoFormGroup): IApellido | NewApellido {
    return form.getRawValue() as IApellido | NewApellido;
  }

  resetForm(form: ApellidoFormGroup, apellido: ApellidoFormGroupInput): void {
    const apellidoRawValue = { ...this.getFormDefaults(), ...apellido };
    form.reset(
      {
        ...apellidoRawValue,
        id: { value: apellidoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ApellidoFormDefaults {
    return {
      id: null,
      activo: false,
    };
  }
}

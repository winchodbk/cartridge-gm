import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { INombre } from '../nombre.model';
import { NombreService } from '../service/nombre.service';
import { NombreFormService, NombreFormGroup } from './nombre-form.service';

@Component({
  standalone: true,
  selector: 'jhi-nombre-update',
  templateUrl: './nombre-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class NombreUpdateComponent implements OnInit {
  isSaving = false;
  nombre: INombre | null = null;

  editForm: NombreFormGroup = this.nombreFormService.createNombreFormGroup();

  constructor(
    protected nombreService: NombreService,
    protected nombreFormService: NombreFormService,
    protected activatedRoute: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ nombre }) => {
      this.nombre = nombre;
      if (nombre) {
        this.updateForm(nombre);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const nombre = this.nombreFormService.getNombre(this.editForm);
    if (nombre.id !== null) {
      this.subscribeToSaveResponse(this.nombreService.update(nombre));
    } else {
      this.subscribeToSaveResponse(this.nombreService.create(nombre));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<INombre>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(nombre: INombre): void {
    this.nombre = nombre;
    this.nombreFormService.resetForm(this.editForm, nombre);
  }
}

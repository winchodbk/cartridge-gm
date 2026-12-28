import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { Posicion } from 'app/entities/enumerations/posicion.model';
import { IArquetipoJugador } from '../arquetipo-jugador.model';
import { ArquetipoJugadorService } from '../service/arquetipo-jugador.service';
import { ArquetipoJugadorFormService, ArquetipoJugadorFormGroup } from './arquetipo-jugador-form.service';

@Component({
  standalone: true,
  selector: 'jhi-arquetipo-jugador-update',
  templateUrl: './arquetipo-jugador-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ArquetipoJugadorUpdateComponent implements OnInit {
  isSaving = false;
  arquetipoJugador: IArquetipoJugador | null = null;
  posicionValues = Object.keys(Posicion);

  editForm: ArquetipoJugadorFormGroup = this.arquetipoJugadorFormService.createArquetipoJugadorFormGroup();

  constructor(
    protected arquetipoJugadorService: ArquetipoJugadorService,
    protected arquetipoJugadorFormService: ArquetipoJugadorFormService,
    protected activatedRoute: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ arquetipoJugador }) => {
      this.arquetipoJugador = arquetipoJugador;
      if (arquetipoJugador) {
        this.updateForm(arquetipoJugador);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const arquetipoJugador = this.arquetipoJugadorFormService.getArquetipoJugador(this.editForm);
    if (arquetipoJugador.id !== null) {
      this.subscribeToSaveResponse(this.arquetipoJugadorService.update(arquetipoJugador));
    } else {
      this.subscribeToSaveResponse(this.arquetipoJugadorService.create(arquetipoJugador));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IArquetipoJugador>>): void {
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

  protected updateForm(arquetipoJugador: IArquetipoJugador): void {
    this.arquetipoJugador = arquetipoJugador;
    this.arquetipoJugadorFormService.resetForm(this.editForm, arquetipoJugador);
  }
}

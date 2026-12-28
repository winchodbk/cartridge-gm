import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IPresetLiga } from '../preset-liga.model';
import { PresetLigaService } from '../service/preset-liga.service';
import { PresetLigaFormService, PresetLigaFormGroup } from './preset-liga-form.service';

@Component({
  standalone: true,
  selector: 'jhi-preset-liga-update',
  templateUrl: './preset-liga-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class PresetLigaUpdateComponent implements OnInit {
  isSaving = false;
  presetLiga: IPresetLiga | null = null;

  editForm: PresetLigaFormGroup = this.presetLigaFormService.createPresetLigaFormGroup();

  constructor(
    protected presetLigaService: PresetLigaService,
    protected presetLigaFormService: PresetLigaFormService,
    protected activatedRoute: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ presetLiga }) => {
      this.presetLiga = presetLiga;
      if (presetLiga) {
        this.updateForm(presetLiga);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const presetLiga = this.presetLigaFormService.getPresetLiga(this.editForm);
    if (presetLiga.id !== null) {
      this.subscribeToSaveResponse(this.presetLigaService.update(presetLiga));
    } else {
      this.subscribeToSaveResponse(this.presetLigaService.create(presetLiga));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IPresetLiga>>): void {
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

  protected updateForm(presetLiga: IPresetLiga): void {
    this.presetLiga = presetLiga;
    this.presetLigaFormService.resetForm(this.editForm, presetLiga);
  }
}

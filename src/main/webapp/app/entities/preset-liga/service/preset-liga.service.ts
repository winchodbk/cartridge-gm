import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IPresetLiga, NewPresetLiga } from '../preset-liga.model';

export type PartialUpdatePresetLiga = Partial<IPresetLiga> & Pick<IPresetLiga, 'id'>;

export type EntityResponseType = HttpResponse<IPresetLiga>;
export type EntityArrayResponseType = HttpResponse<IPresetLiga[]>;

@Injectable({ providedIn: 'root' })
export class PresetLigaService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/preset-ligas');

  constructor(
    protected http: HttpClient,
    protected applicationConfigService: ApplicationConfigService,
  ) {}

  create(presetLiga: NewPresetLiga): Observable<EntityResponseType> {
    return this.http.post<IPresetLiga>(this.resourceUrl, presetLiga, { observe: 'response' });
  }

  update(presetLiga: IPresetLiga): Observable<EntityResponseType> {
    return this.http.put<IPresetLiga>(`${this.resourceUrl}/${this.getPresetLigaIdentifier(presetLiga)}`, presetLiga, {
      observe: 'response',
    });
  }

  partialUpdate(presetLiga: PartialUpdatePresetLiga): Observable<EntityResponseType> {
    return this.http.patch<IPresetLiga>(`${this.resourceUrl}/${this.getPresetLigaIdentifier(presetLiga)}`, presetLiga, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IPresetLiga>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IPresetLiga[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getPresetLigaIdentifier(presetLiga: Pick<IPresetLiga, 'id'>): number {
    return presetLiga.id;
  }

  comparePresetLiga(o1: Pick<IPresetLiga, 'id'> | null, o2: Pick<IPresetLiga, 'id'> | null): boolean {
    return o1 && o2 ? this.getPresetLigaIdentifier(o1) === this.getPresetLigaIdentifier(o2) : o1 === o2;
  }

  addPresetLigaToCollectionIfMissing<Type extends Pick<IPresetLiga, 'id'>>(
    presetLigaCollection: Type[],
    ...presetLigasToCheck: (Type | null | undefined)[]
  ): Type[] {
    const presetLigas: Type[] = presetLigasToCheck.filter(isPresent);
    if (presetLigas.length > 0) {
      const presetLigaCollectionIdentifiers = presetLigaCollection.map(presetLigaItem => this.getPresetLigaIdentifier(presetLigaItem)!);
      const presetLigasToAdd = presetLigas.filter(presetLigaItem => {
        const presetLigaIdentifier = this.getPresetLigaIdentifier(presetLigaItem);
        if (presetLigaCollectionIdentifiers.includes(presetLigaIdentifier)) {
          return false;
        }
        presetLigaCollectionIdentifiers.push(presetLigaIdentifier);
        return true;
      });
      return [...presetLigasToAdd, ...presetLigaCollection];
    }
    return presetLigaCollection;
  }
}

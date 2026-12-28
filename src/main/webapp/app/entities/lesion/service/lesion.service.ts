import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { ILesion, NewLesion } from '../lesion.model';

export type PartialUpdateLesion = Partial<ILesion> & Pick<ILesion, 'id'>;

export type EntityResponseType = HttpResponse<ILesion>;
export type EntityArrayResponseType = HttpResponse<ILesion[]>;

@Injectable({ providedIn: 'root' })
export class LesionService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/lesions');

  constructor(
    protected http: HttpClient,
    protected applicationConfigService: ApplicationConfigService,
  ) {}

  create(lesion: NewLesion): Observable<EntityResponseType> {
    return this.http.post<ILesion>(this.resourceUrl, lesion, { observe: 'response' });
  }

  update(lesion: ILesion): Observable<EntityResponseType> {
    return this.http.put<ILesion>(`${this.resourceUrl}/${this.getLesionIdentifier(lesion)}`, lesion, { observe: 'response' });
  }

  partialUpdate(lesion: PartialUpdateLesion): Observable<EntityResponseType> {
    return this.http.patch<ILesion>(`${this.resourceUrl}/${this.getLesionIdentifier(lesion)}`, lesion, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<ILesion>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<ILesion[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getLesionIdentifier(lesion: Pick<ILesion, 'id'>): number {
    return lesion.id;
  }

  compareLesion(o1: Pick<ILesion, 'id'> | null, o2: Pick<ILesion, 'id'> | null): boolean {
    return o1 && o2 ? this.getLesionIdentifier(o1) === this.getLesionIdentifier(o2) : o1 === o2;
  }

  addLesionToCollectionIfMissing<Type extends Pick<ILesion, 'id'>>(
    lesionCollection: Type[],
    ...lesionsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const lesions: Type[] = lesionsToCheck.filter(isPresent);
    if (lesions.length > 0) {
      const lesionCollectionIdentifiers = lesionCollection.map(lesionItem => this.getLesionIdentifier(lesionItem)!);
      const lesionsToAdd = lesions.filter(lesionItem => {
        const lesionIdentifier = this.getLesionIdentifier(lesionItem);
        if (lesionCollectionIdentifiers.includes(lesionIdentifier)) {
          return false;
        }
        lesionCollectionIdentifiers.push(lesionIdentifier);
        return true;
      });
      return [...lesionsToAdd, ...lesionCollection];
    }
    return lesionCollection;
  }
}

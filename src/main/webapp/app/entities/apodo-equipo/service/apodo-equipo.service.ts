import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IApodoEquipo, NewApodoEquipo } from '../apodo-equipo.model';

export type PartialUpdateApodoEquipo = Partial<IApodoEquipo> & Pick<IApodoEquipo, 'id'>;

export type EntityResponseType = HttpResponse<IApodoEquipo>;
export type EntityArrayResponseType = HttpResponse<IApodoEquipo[]>;

@Injectable({ providedIn: 'root' })
export class ApodoEquipoService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/apodo-equipos');

  constructor(
    protected http: HttpClient,
    protected applicationConfigService: ApplicationConfigService,
  ) {}

  create(apodoEquipo: NewApodoEquipo): Observable<EntityResponseType> {
    return this.http.post<IApodoEquipo>(this.resourceUrl, apodoEquipo, { observe: 'response' });
  }

  update(apodoEquipo: IApodoEquipo): Observable<EntityResponseType> {
    return this.http.put<IApodoEquipo>(`${this.resourceUrl}/${this.getApodoEquipoIdentifier(apodoEquipo)}`, apodoEquipo, {
      observe: 'response',
    });
  }

  partialUpdate(apodoEquipo: PartialUpdateApodoEquipo): Observable<EntityResponseType> {
    return this.http.patch<IApodoEquipo>(`${this.resourceUrl}/${this.getApodoEquipoIdentifier(apodoEquipo)}`, apodoEquipo, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IApodoEquipo>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IApodoEquipo[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getApodoEquipoIdentifier(apodoEquipo: Pick<IApodoEquipo, 'id'>): number {
    return apodoEquipo.id;
  }

  compareApodoEquipo(o1: Pick<IApodoEquipo, 'id'> | null, o2: Pick<IApodoEquipo, 'id'> | null): boolean {
    return o1 && o2 ? this.getApodoEquipoIdentifier(o1) === this.getApodoEquipoIdentifier(o2) : o1 === o2;
  }

  addApodoEquipoToCollectionIfMissing<Type extends Pick<IApodoEquipo, 'id'>>(
    apodoEquipoCollection: Type[],
    ...apodoEquiposToCheck: (Type | null | undefined)[]
  ): Type[] {
    const apodoEquipos: Type[] = apodoEquiposToCheck.filter(isPresent);
    if (apodoEquipos.length > 0) {
      const apodoEquipoCollectionIdentifiers = apodoEquipoCollection.map(
        apodoEquipoItem => this.getApodoEquipoIdentifier(apodoEquipoItem)!,
      );
      const apodoEquiposToAdd = apodoEquipos.filter(apodoEquipoItem => {
        const apodoEquipoIdentifier = this.getApodoEquipoIdentifier(apodoEquipoItem);
        if (apodoEquipoCollectionIdentifiers.includes(apodoEquipoIdentifier)) {
          return false;
        }
        apodoEquipoCollectionIdentifiers.push(apodoEquipoIdentifier);
        return true;
      });
      return [...apodoEquiposToAdd, ...apodoEquipoCollection];
    }
    return apodoEquipoCollection;
  }
}

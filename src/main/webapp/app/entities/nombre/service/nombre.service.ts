import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { INombre, NewNombre } from '../nombre.model';

export type PartialUpdateNombre = Partial<INombre> & Pick<INombre, 'id'>;

export type EntityResponseType = HttpResponse<INombre>;
export type EntityArrayResponseType = HttpResponse<INombre[]>;

@Injectable({ providedIn: 'root' })
export class NombreService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/nombres');

  constructor(
    protected http: HttpClient,
    protected applicationConfigService: ApplicationConfigService,
  ) {}

  create(nombre: NewNombre): Observable<EntityResponseType> {
    return this.http.post<INombre>(this.resourceUrl, nombre, { observe: 'response' });
  }

  update(nombre: INombre): Observable<EntityResponseType> {
    return this.http.put<INombre>(`${this.resourceUrl}/${this.getNombreIdentifier(nombre)}`, nombre, { observe: 'response' });
  }

  partialUpdate(nombre: PartialUpdateNombre): Observable<EntityResponseType> {
    return this.http.patch<INombre>(`${this.resourceUrl}/${this.getNombreIdentifier(nombre)}`, nombre, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<INombre>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<INombre[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getNombreIdentifier(nombre: Pick<INombre, 'id'>): number {
    return nombre.id;
  }

  compareNombre(o1: Pick<INombre, 'id'> | null, o2: Pick<INombre, 'id'> | null): boolean {
    return o1 && o2 ? this.getNombreIdentifier(o1) === this.getNombreIdentifier(o2) : o1 === o2;
  }

  addNombreToCollectionIfMissing<Type extends Pick<INombre, 'id'>>(
    nombreCollection: Type[],
    ...nombresToCheck: (Type | null | undefined)[]
  ): Type[] {
    const nombres: Type[] = nombresToCheck.filter(isPresent);
    if (nombres.length > 0) {
      const nombreCollectionIdentifiers = nombreCollection.map(nombreItem => this.getNombreIdentifier(nombreItem)!);
      const nombresToAdd = nombres.filter(nombreItem => {
        const nombreIdentifier = this.getNombreIdentifier(nombreItem);
        if (nombreCollectionIdentifiers.includes(nombreIdentifier)) {
          return false;
        }
        nombreCollectionIdentifiers.push(nombreIdentifier);
        return true;
      });
      return [...nombresToAdd, ...nombreCollection];
    }
    return nombreCollection;
  }
}

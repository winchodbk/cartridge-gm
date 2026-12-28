import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IArquetipoJugador, NewArquetipoJugador } from '../arquetipo-jugador.model';

export type PartialUpdateArquetipoJugador = Partial<IArquetipoJugador> & Pick<IArquetipoJugador, 'id'>;

export type EntityResponseType = HttpResponse<IArquetipoJugador>;
export type EntityArrayResponseType = HttpResponse<IArquetipoJugador[]>;

@Injectable({ providedIn: 'root' })
export class ArquetipoJugadorService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/arquetipo-jugadors');

  constructor(
    protected http: HttpClient,
    protected applicationConfigService: ApplicationConfigService,
  ) {}

  create(arquetipoJugador: NewArquetipoJugador): Observable<EntityResponseType> {
    return this.http.post<IArquetipoJugador>(this.resourceUrl, arquetipoJugador, { observe: 'response' });
  }

  update(arquetipoJugador: IArquetipoJugador): Observable<EntityResponseType> {
    return this.http.put<IArquetipoJugador>(
      `${this.resourceUrl}/${this.getArquetipoJugadorIdentifier(arquetipoJugador)}`,
      arquetipoJugador,
      { observe: 'response' },
    );
  }

  partialUpdate(arquetipoJugador: PartialUpdateArquetipoJugador): Observable<EntityResponseType> {
    return this.http.patch<IArquetipoJugador>(
      `${this.resourceUrl}/${this.getArquetipoJugadorIdentifier(arquetipoJugador)}`,
      arquetipoJugador,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IArquetipoJugador>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IArquetipoJugador[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getArquetipoJugadorIdentifier(arquetipoJugador: Pick<IArquetipoJugador, 'id'>): number {
    return arquetipoJugador.id;
  }

  compareArquetipoJugador(o1: Pick<IArquetipoJugador, 'id'> | null, o2: Pick<IArquetipoJugador, 'id'> | null): boolean {
    return o1 && o2 ? this.getArquetipoJugadorIdentifier(o1) === this.getArquetipoJugadorIdentifier(o2) : o1 === o2;
  }

  addArquetipoJugadorToCollectionIfMissing<Type extends Pick<IArquetipoJugador, 'id'>>(
    arquetipoJugadorCollection: Type[],
    ...arquetipoJugadorsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const arquetipoJugadors: Type[] = arquetipoJugadorsToCheck.filter(isPresent);
    if (arquetipoJugadors.length > 0) {
      const arquetipoJugadorCollectionIdentifiers = arquetipoJugadorCollection.map(
        arquetipoJugadorItem => this.getArquetipoJugadorIdentifier(arquetipoJugadorItem)!,
      );
      const arquetipoJugadorsToAdd = arquetipoJugadors.filter(arquetipoJugadorItem => {
        const arquetipoJugadorIdentifier = this.getArquetipoJugadorIdentifier(arquetipoJugadorItem);
        if (arquetipoJugadorCollectionIdentifiers.includes(arquetipoJugadorIdentifier)) {
          return false;
        }
        arquetipoJugadorCollectionIdentifiers.push(arquetipoJugadorIdentifier);
        return true;
      });
      return [...arquetipoJugadorsToAdd, ...arquetipoJugadorCollection];
    }
    return arquetipoJugadorCollection;
  }
}

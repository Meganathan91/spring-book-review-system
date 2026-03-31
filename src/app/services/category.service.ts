import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { BaseService } from './base.service';
import { Category } from '@app/models/category.model';


@Injectable({
  providedIn: 'root'
})

export class CategoryService extends BaseService<Category> {

    private endpoint = 'categories';

    constructor(protected override http: HttpClient) {
        super(http);
    }

    getCategories(): Observable<Category[]> {
        return this.getAll(this.endpoint);
    }
}

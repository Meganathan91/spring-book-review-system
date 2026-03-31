import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Book } from '@app/models/book.model';
import { BaseService } from './base.service';


@Injectable({
    providedIn: 'root'
})
export class BookService extends BaseService<Book> {

    private endpoint = 'books';

    constructor(protected override http: HttpClient) {
      super(http);
    }

    saveBook(book: Book): Observable<Book> {
        return this.create(this.endpoint, book);
    }

    getBooks(): Observable<Book[]> {
        return this.getAll(this.endpoint);
    }

}

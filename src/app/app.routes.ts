
import { Routes } from '@angular/router';

export const routes: Routes = [
    { path: '', redirectTo: 'add-book', pathMatch: 'full' },

    {
        path: 'books',
        loadComponent: () =>
            import('./features/book/book-list/book-list.component')
              .then(m => m.BookListComponent)
    },

    {
        path: 'add-book',
        loadComponent: () =>
            import('./features/book/book-form/book-form.component')
              .then(m => m.BookFormComponent)
    }
];

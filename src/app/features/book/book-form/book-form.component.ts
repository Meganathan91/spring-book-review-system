import{Component, HostListener, OnInit}from '@angular/core';
import {CommonModule}from '@angular/common';
import {ReactiveFormsModule, FormArray, FormBuilder, FormGroup, Validators}from '@angular/forms';
import {BookService}from '@app/services/book.service';
import { CategoryService } from '@app/services/category.service';

// Redirection to page.
import { Router } from '@angular/router';

// Angular Material imports
import {MatFormFieldModule}from '@angular/material/form-field';
import {MatInputModule}from '@angular/material/input';
import {MatButtonModule}from '@angular/material/button';
import {MatSelectModule}from '@angular/material/select';
import {MatCardModule}from '@angular/material/card';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatSnackBarModule } from '@angular/material/snack-bar';
import { MatSnackBar } from '@angular/material/snack-bar';
import { HttpErrorResponse } from '@angular/common/http';
import { Book } from '@app/models/book.model';

@Component({
    selector: 'app-book-form',
    standalone: true,
    imports: [
        CommonModule,
        ReactiveFormsModule,
        MatCardModule,
        MatFormFieldModule,
        MatInputModule,
        MatButtonModule,
        MatSelectModule,
        MatDatepickerModule,
        MatNativeDateModule,
        MatSnackBarModule
    ],
    templateUrl: './book-form.component.html',
    styleUrls: ['./book-form.component.scss']
})

export class BookFormComponent implements OnInit {

    genre = ['FICTION','NONFICTION','SCIENCE','PHILOSOPHY'];

    categories: any[] = [];

    bookForm: FormGroup;

    constructor(
        private fb: FormBuilder,
        private bookService: BookService,
        private categoryService: CategoryService,
        private router: Router,
        private snackBar: MatSnackBar
    ) {
        this.bookForm = this.fb.group({
            title: ['', [Validators.required, Validators.maxLength(100)]],
            author: ['', Validators.required],
            publishedDate: [''],
            genre: ['', Validators.required],
            categories: [[], Validators.required],
            bookDetail: this.fb.group({
                isbn: [''],
                pageCount: [''],
                publisher: ['']
            }),
            review: this.fb.array([])
        });
    }

    ngOnInit(): void {
        this.categoryService.getCategories().subscribe({
            next: (data) => {
                this.categories = data;
            },
            error: (err) => console.error(err)
        });
    }

    get review(): FormArray {
        return this.bookForm.get('review') as FormArray;
    }

    addReview() {
        this.review.push(
            this.fb.group({
                reviewerName: [''],
                rating: [''],
                comment: ['']
            })
        );
    }

    submit() {
        if (this.bookForm.invalid) {
            this.bookForm.markAllAsTouched();
            return;
        }

        this.saveBook();
    }

    saveBook() {
        this.bookService.saveBook(this.bookForm.value).subscribe({
            next: () => {
                this.showSuccess('Book saved successfully');
                this.router.navigate(['/books']);
                this.bookForm.reset();
            },
            error: (err: HttpErrorResponse) => {
                this.showError(err.error?.message || 'Something went wrong');
            }
        });
    }

    showSuccess(message: string) {
        this.snackBar.open(message, 'Close', {
            duration: 3000
        });
    }

    showError(message: string) {
        this.snackBar.open(message, 'Close', {
            duration: 3000
        });
    }
}

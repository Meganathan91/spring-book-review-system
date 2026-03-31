
import { Component, OnInit, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

// Angular Material Modules (for standalone component imports array)
import { MatTableModule, MatTableDataSource } from '@angular/material/table';
import { MatPaginatorModule, MatPaginator, MatPaginatorIntl } from '@angular/material/paginator';
import { MatSortModule, MatSort } from '@angular/material/sort';
import { MatInputModule } from '@angular/material/input';
import { LoaderComponent } from '@app/shared/loader/loader.component';

// Custom paginator
import { BookService } from '@app/services/book.service';
import { Book } from '@app/models/book.model';
import { CustomPaginator } from '@app/core/services/custom-paginator.service';
import { PageEvent } from '@angular/material/paginator';

@Component({
    selector: 'app-book-list',
    standalone: true,
    imports: [
        CommonModule,
        FormsModule,
        MatTableModule,
        MatPaginatorModule,
        MatSortModule,
        MatInputModule,
        LoaderComponent
    ],
    providers: [
        { provide: MatPaginatorIntl,
            useClass: CustomPaginator
        }
    ],
    templateUrl: './book-list.component.html',
    styleUrls: ['./book-list.component.scss']
})

export class BookListComponent implements OnInit {

    displayedColumns: string[] = ['title', 'author', 'publishedDate'];
    dataSource = new MatTableDataSource<Book>();

    pageSize = 10;
    pageSizeOptions: number[] = [5, 10, 25, 75, 100];
    totalRecords = 0;

    isLoading = false;


    @ViewChild(MatPaginator) paginator!: MatPaginator;
    @ViewChild(MatSort) sort!: MatSort;

    constructor(private bookService: BookService) {}

    ngOnInit(): void {
        this.loadBooks();
    }

    onPageChange(event: PageEvent) {
        if (event.pageSize === -1) {
            this.dataSource.paginator!.pageSize = this.totalRecords;
        }
    }

    loadBooks() {
        this.isLoading = true;
        this.bookService.getBooks().subscribe({
            next: (data: Book[]) => {
                this.dataSource.data = data;
                this.isLoading = false;

                this.totalRecords = data.length;
                this.pageSizeOptions = [5, 10, 25, 75, 100, this.totalRecords];
                this.dataSource.paginator = this.paginator;
                this.dataSource.sort = this.sort;
            },
            error: () => {
                this.isLoading = false;
            }
        });
    }

    applyFilter(event: Event) {
        const filterValue = (event.target as HTMLInputElement).value;
        this.dataSource.filter = filterValue.trim().toLowerCase();
    }
}

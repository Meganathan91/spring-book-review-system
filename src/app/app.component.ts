import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { CommonModule } from '@angular/common';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { HeaderComponent } from './shared/header/header.component';
import { FooterComponent } from './shared/footer/footer.component';
import { BookFormComponent } from './features/book/book-form/book-form.component';
import { LoaderComponent } from './shared/loader/loader.component';
import { LoadingService } from './core/services/loading.service';

@Component({
    selector: 'app-root',
    standalone: true,
    imports: [
        CommonModule,
        RouterOutlet,
        MatProgressSpinnerModule,
        LoaderComponent,
        HeaderComponent,
        FooterComponent,
        BookFormComponent
    ],
    templateUrl: './app.component.html',
})

export class AppComponent {
    loading$ = this.loadingService.loading$;

    constructor(private loadingService: LoadingService) {}

    title = 'angularCURD';
}

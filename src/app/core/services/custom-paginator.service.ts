import { Injectable } from '@angular/core';
import { MatPaginatorIntl } from '@angular/material/paginator';

@Injectable({
  providedIn: 'root'
})

export class CustomPaginator extends MatPaginatorIntl {

    override itemsPerPageLabel = 'Items per page:';

    override getRangeLabel = (page: number, pageSize: number, length: number) => {
        if (pageSize === length) {
            return `All ${length}`;
        }

        const start = page * pageSize + 1;
        const end = Math.min((page + 1) * pageSize, length);
        return `${start} - ${end} of ${length}`;
    };

}

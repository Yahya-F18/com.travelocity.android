package com.expedia.productsearchforms.dagger;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.dagger.LineOfBusinessKey;
import com.expedia.keyComponents.KeyComponentsProvider;
import com.expedia.productsearchforms.keyComponents.CarsSearchFormsKeyComponents;
import com.expedia.productsearchforms.keyComponents.SearchFormLoBKeyComponents;
import com.expedia.productsearchforms.keyComponents.SearchFormsKeyComponentsProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormsKeyComponentsModule.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productsearchforms/dagger/SearchFormsKeyComponentsModule;", "", "<init>", "()V", "bindCarsSearchFormsKeyComponents", "Lcom/expedia/productsearchforms/keyComponents/SearchFormLoBKeyComponents;", "carSearchFormsKeyComponents", "Lcom/expedia/productsearchforms/keyComponents/CarsSearchFormsKeyComponents;", "bindSearchFormsKeyComponentsProvider", "Lcom/expedia/keyComponents/KeyComponentsProvider;", "searchFormsKeyComponentsProvider", "Lcom/expedia/productsearchforms/keyComponents/SearchFormsKeyComponentsProvider;", "product-search-forms_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class SearchFormsKeyComponentsModule {
    public static final int $stable = 0;

    @LineOfBusinessKey(LineOfBusiness.CARS)
    @NotNull
    public abstract SearchFormLoBKeyComponents bindCarsSearchFormsKeyComponents(@NotNull CarsSearchFormsKeyComponents carSearchFormsKeyComponents);

    @NotNull
    public abstract KeyComponentsProvider bindSearchFormsKeyComponentsProvider(@NotNull SearchFormsKeyComponentsProvider searchFormsKeyComponentsProvider);
}

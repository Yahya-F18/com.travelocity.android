package com.expedia.productsearchforms.presentation;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.data.lodging.PdpNTTIComponentListTypes;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.cars.utils.CarConstants;
import com.expedia.keyComponents.KeyComponentsProvider;
import com.expedia.keyComponents.ScreenData;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.productsearchforms.presentation.ProductSearchFormAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUnload;

/* compiled from: ProductSearchFormViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/productsearchforms/presentation/ProductSearchFormViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/keyComponents/KeyComponentsProvider;", "searchFormKeyComponentsProvider", "Ltj0/c0;", "rumTrackerProvider", "<init>", "(Lcom/expedia/keyComponents/KeyComponentsProvider;Ltj0/c0;)V", "", "trackScreenStart", "()V", "Lcom/expedia/productsearchforms/presentation/ProductSearchFormAction;", "action", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/expedia/navigation/ShoppingNavAction;", "onProductSearchFormAction", "(Lcom/expedia/productsearchforms/presentation/ProductSearchFormAction;Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Lcom/expedia/navigation/ShoppingNavAction;", "onCleared", "Lcom/expedia/keyComponents/KeyComponentsProvider;", "Ltj0/c0;", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "product-search-forms_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductSearchFormViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;
    private LineOfBusiness lineOfBusiness;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final KeyComponentsProvider searchFormKeyComponentsProvider;

    public ProductSearchFormViewModel(@NotNull KeyComponentsProvider searchFormKeyComponentsProvider, @NotNull InterfaceC72640c0 rumTrackerProvider) {
        Intrinsics.checkNotNullParameter(searchFormKeyComponentsProvider, "searchFormKeyComponentsProvider");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        this.searchFormKeyComponentsProvider = searchFormKeyComponentsProvider;
        this.rumTrackerProvider = rumTrackerProvider;
    }

    private final void trackScreenStart() {
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        ScreenData screenDataProvideKeyComponents = lineOfBusiness != null ? this.searchFormKeyComponentsProvider.provideKeyComponents(lineOfBusiness, PdpNTTIComponentListTypes.NTTI_LEGACY) : null;
        if (screenDataProvideKeyComponents != null) {
            this.rumTrackerProvider.trackEvent(new ViewInit(screenDataProvideKeyComponents.getScreenId().getId(), screenDataProvideKeyComponents.getScreenId().getId(), screenDataProvideKeyComponents.getKeyComponentIds(), null, 8, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        Map map = null;
        Object[] objArr = 0;
        ScreenData screenDataProvideKeyComponents = lineOfBusiness != null ? this.searchFormKeyComponentsProvider.provideKeyComponents(lineOfBusiness, PdpNTTIComponentListTypes.NTTI_LEGACY) : null;
        if (screenDataProvideKeyComponents != null) {
            this.rumTrackerProvider.trackEvent(new ViewUnload(screenDataProvideKeyComponents.getScreenId().getId(), map, 2, objArr == true ? 1 : 0));
        }
    }

    @NotNull
    public final ShoppingNavAction onProductSearchFormAction(@NotNull ProductSearchFormAction action, @NotNull LineOfBusiness lineOfBusiness) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        ShoppingNavAction.NavigateNoAction navigateNoAction = ShoppingNavAction.NavigateNoAction.INSTANCE;
        this.lineOfBusiness = lineOfBusiness;
        if (action instanceof ProductSearchFormAction.NavigateToProductSearch) {
            return new ShoppingNavAction.NavigateToProductSearchResults(((ProductSearchFormAction.NavigateToProductSearch) action).getSearchParams());
        }
        if (action instanceof ProductSearchFormAction.NavigateBack) {
            return ShoppingNavAction.NavigateBack.INSTANCE;
        }
        if (!(action instanceof ProductSearchFormAction.TrackScreenStart)) {
            throw new NoWhenBranchMatchedException();
        }
        trackScreenStart();
        return navigateNoAction;
    }
}

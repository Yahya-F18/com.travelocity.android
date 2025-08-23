package com.expedia.bookings.androidcommon.filters.viewmodel;

import br2.InterfaceC6925j;
import com.expedia.bookings.androidcommon.navigation.NavigationSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import tz2.InterfaceC74591w;
import vt3.C78332b;

/* compiled from: SortAndFilterSharedUIViewModel.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H&¢\u0006\u0004\b\u0018\u0010\u0014J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u001c\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "", "Lcom/expedia/bookings/androidcommon/navigation/NavigationSource;", "navigationSource", "", "setNavigationSource", "(Lcom/expedia/bookings/androidcommon/navigation/NavigationSource;)V", "Lmd0/ge3;", "newSearchCriteria", "filtersApplied", "(Lmd0/ge3;)V", "Lzj/cb;", "getSortAndFilters", "()Lzj/cb;", "getSearchCriteria", "()Lmd0/ge3;", "Lbr2/j;", "getDynamicFooterProvider", "()Lbr2/j;", "trackFilterPageLoad", "()V", "", "isSortAndFilterSharedUIEnabled", "()Z", "navigateBack", "Lmd0/w23;", "getPropertySearchCriteriaInput", "()Lmd0/w23;", "Lmd0/ty2;", "getProductShoppingSearchCriteriaInput", "()Lmd0/ty2;", "Ltz2/w;", "getTrackingProvider", "()Ltz2/w;", "trackingProvider", "Lvt3/b;", "getNavigationBackPressed", "()Lvt3/b;", "navigationBackPressed", "getDoneClicked", "doneClicked", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface SortAndFilterSharedUIViewModel {

    /* compiled from: SortAndFilterSharedUIViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static InterfaceC6925j getDynamicFooterProvider(@NotNull SortAndFilterSharedUIViewModel sortAndFilterSharedUIViewModel) {
            return null;
        }

        public static ProductShoppingCriteriaInput getProductShoppingSearchCriteriaInput(@NotNull SortAndFilterSharedUIViewModel sortAndFilterSharedUIViewModel) {
            return null;
        }

        public static PropertySearchCriteriaInput getPropertySearchCriteriaInput(@NotNull SortAndFilterSharedUIViewModel sortAndFilterSharedUIViewModel) {
            return null;
        }

        public static void setNavigationSource(@NotNull SortAndFilterSharedUIViewModel sortAndFilterSharedUIViewModel, @NotNull NavigationSource navigationSource) {
            Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        }
    }

    void filtersApplied(ShoppingSearchCriteriaInput newSearchCriteria);

    C78332b<Unit> getDoneClicked();

    InterfaceC6925j getDynamicFooterProvider();

    @NotNull
    C78332b<Unit> getNavigationBackPressed();

    ProductShoppingCriteriaInput getProductShoppingSearchCriteriaInput();

    PropertySearchCriteriaInput getPropertySearchCriteriaInput();

    @NotNull
    ShoppingSearchCriteriaInput getSearchCriteria();

    ShoppingSortAndFilters getSortAndFilters();

    @NotNull
    InterfaceC74591w getTrackingProvider();

    boolean isSortAndFilterSharedUIEnabled();

    void navigateBack();

    void setNavigationSource(@NotNull NavigationSource navigationSource);

    void trackFilterPageLoad();
}

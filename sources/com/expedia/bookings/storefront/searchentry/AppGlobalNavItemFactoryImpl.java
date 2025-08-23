package com.expedia.bookings.storefront.searchentry;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.action.NavigateToCarsSearchFormAction;
import com.expedia.bookings.androidcommon.action.NavigateToCruiseSearchFormAction;
import com.expedia.bookings.androidcommon.action.NavigateToFlightsSearchFormAction;
import com.expedia.bookings.androidcommon.action.NavigateToLXSearchFormAction;
import com.expedia.bookings.androidcommon.action.NavigateToLodgingSearchFormAction;
import com.expedia.bookings.androidcommon.action.NavigateToPackagesSearchFormAction;
import com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItem;
import com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItemFactory;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expediagroup.egds.tokens.C18515R;
import dq2.ProductSelectorGridItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.s73;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import pc3.EnumC59868b;

/* compiled from: AppGlobalNavItemFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/searchentry/AppGlobalNavItemFactoryImpl;", "Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "lob", "Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItem;", "globalNavItem", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItem;", "Ldq2/e;", "productSelector", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Ldq2/e;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AppGlobalNavItemFactoryImpl implements AppGlobalNavItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringProvider;

    /* compiled from: AppGlobalNavItemFactoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.FLIGHTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LineOfBusiness.CARS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LineOfBusiness.f48938LX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LineOfBusiness.PACKAGES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LineOfBusiness.CRUISE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LineOfBusiness.SIMPLIFIED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AppGlobalNavItemFactoryImpl(@NotNull StringSource stringProvider) {
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        this.stringProvider = stringProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItemFactory
    @NotNull
    public AppGlobalNavItem globalNavItem(@NotNull LineOfBusiness lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        LocalDate localDate = null;
        Object[] objArr = 0;
        switch (WhenMappings.$EnumSwitchMapping$0[lob.ordinal()]) {
            case 1:
                return new AppGlobalNavItem(C18515R.drawable.icon__lob_flights, this.stringProvider.fetch(C9869R.string.flights_title), new NavigateToFlightsSearchFormAction(null, null, 3, null), s73.f199653k);
            case 2:
                return new AppGlobalNavItem(C18515R.drawable.icon__lob_hotels, this.stringProvider.fetch(C9869R.string.nav_stays), new NavigateToLodgingSearchFormAction(null, null, null, 7, null), s73.f199654l);
            case 3:
                return new AppGlobalNavItem(C18515R.drawable.icon__lob_cars, this.stringProvider.fetch(C9869R.string.nav_car_rentals), new NavigateToCarsSearchFormAction(localDate, 1, objArr == true ? 1 : 0), s73.f199650h);
            case 4:
                return new AppGlobalNavItem(C18515R.drawable.icon__lob_activities, this.stringProvider.fetch(C9869R.string.nav_things_to_do), NavigateToLXSearchFormAction.INSTANCE, s73.f199649g);
            case 5:
                return new AppGlobalNavItem(C18515R.drawable.icon__lob_packages, this.stringProvider.fetch(C9869R.string.nav_packages), new NavigateToPackagesSearchFormAction(null, null, null, 7, null), s73.f199655m);
            case 6:
                return new AppGlobalNavItem(C18515R.drawable.icon__lob_cruise, this.stringProvider.fetch(C9869R.string.nav_cruise), NavigateToCruiseSearchFormAction.INSTANCE, s73.f199651i);
            case 7:
                return new AppGlobalNavItem(C18515R.drawable.icon__search, this.stringProvider.fetch(C9869R.string.simplified_search_entry_title), new NavigateToLodgingSearchFormAction(null, null, null, 7, null), s73.f199656n);
            default:
                throw new IllegalArgumentException("LOB not supported for Global Nav Item");
        }
    }

    @Override // com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItemFactory
    @NotNull
    public ProductSelectorGridItem productSelector(@NotNull LineOfBusiness lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        switch (WhenMappings.$EnumSwitchMapping$0[lob.ordinal()]) {
            case 1:
                return new ProductSelectorGridItem("icon__lob_flights", this.stringProvider.fetch(C9869R.string.flights_title), EnumC59868b.f237987i, s73.f199653k, false, null, 48, null);
            case 2:
                return new ProductSelectorGridItem("icon__lob_hotels", this.stringProvider.fetch(C9869R.string.nav_stays), EnumC59868b.f237987i, s73.f199654l, false, null, 48, null);
            case 3:
                return new ProductSelectorGridItem("icon__lob_cars", this.stringProvider.fetch(C9869R.string.nav_car_rentals), EnumC59868b.f237987i, s73.f199650h, false, null, 48, null);
            case 4:
                return new ProductSelectorGridItem("icon__lob_activities", this.stringProvider.fetch(C9869R.string.nav_things_to_do), EnumC59868b.f237987i, s73.f199649g, false, null, 48, null);
            case 5:
                return new ProductSelectorGridItem("icon__lob_packages", this.stringProvider.fetch(C9869R.string.nav_packages), EnumC59868b.f237987i, s73.f199655m, false, null, 48, null);
            case 6:
                return new ProductSelectorGridItem("icon__lob_cruise", this.stringProvider.fetch(C9869R.string.nav_cruise), EnumC59868b.f237987i, s73.f199651i, false, null, 48, null);
            case 7:
                return new ProductSelectorGridItem("icon__search", this.stringProvider.fetch(C9869R.string.simplified_search_entry_title), EnumC59868b.f237987i, s73.f199656n, false, null, 48, null);
            default:
                throw new IllegalArgumentException("LOB not supported for Global Nav Item");
        }
    }
}

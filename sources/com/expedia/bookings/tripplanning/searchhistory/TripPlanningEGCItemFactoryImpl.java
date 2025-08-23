package com.expedia.bookings.tripplanning.searchhistory;

import b53.EnumC6044a;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.sdui.SearchedTrip;
import com.expedia.bookings.sdui.TripsSpacingViewModel;
import com.expedia.bookings.sdui.factory.TripPlanningEGCItemFactory;
import com.expedia.bookings.sdui.factory.TripPlanningFullBleedImageCardFactory;
import com.expediagroup.egds.tokens.C18515R;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningEGCItemFactoryImpl.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/searchhistory/TripPlanningEGCItemFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripPlanningEGCItemFactory;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/sdui/factory/TripPlanningFullBleedImageCardFactory;", "fullBleedCardFactory", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "typographyFactory", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/sdui/factory/TripPlanningFullBleedImageCardFactory;Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;)V", "", "Lcom/expedia/bookings/sdui/SearchedTrip;", "searchedTrips", "", "includeTopNav", "Lj23/d;", "create", "(Ljava/util/List;Z)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/sdui/factory/TripPlanningFullBleedImageCardFactory;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripPlanningEGCItemFactoryImpl implements TripPlanningEGCItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripPlanningFullBleedImageCardFactory fullBleedCardFactory;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final EGCTypographyItemFactory typographyFactory;

    public TripPlanningEGCItemFactoryImpl(@NotNull StringSource stringSource, @NotNull TripPlanningFullBleedImageCardFactory fullBleedCardFactory, @NotNull EGCTypographyItemFactory typographyFactory) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(fullBleedCardFactory, "fullBleedCardFactory");
        Intrinsics.checkNotNullParameter(typographyFactory, "typographyFactory");
        this.stringSource = stringSource;
        this.fullBleedCardFactory = fullBleedCardFactory;
        this.typographyFactory = typographyFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripPlanningEGCItemFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull List<SearchedTrip> searchedTrips, boolean includeTopNav) {
        Intrinsics.checkNotNullParameter(searchedTrips, "searchedTrips");
        if (searchedTrips.isEmpty()) {
            return C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        String strFetch = this.stringSource.fetch(C9869R.string.planning_header_recent_searches);
        if (includeTopNav) {
            arrayList.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, strFetch, EnumC6044a.f31670e, null, null, null, null, null, 124, null));
            arrayList.add(new AbstractC36062d.Spacing(new TripsSpacingViewModel(C18515R.dimen.spacing__12x)));
        } else {
            arrayList.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, strFetch, EnumC6044a.f31670e, null, null, null, null, null, 124, null));
        }
        List<SearchedTrip> list = searchedTrips;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList2.add(this.fullBleedCardFactory.create((SearchedTrip) obj, i14));
            i14 = i15;
        }
        C41068k.m123544E(arrayList, arrayList2);
        return arrayList;
    }
}

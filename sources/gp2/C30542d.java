package gp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CoordinatesInput;
import md0.SearchLocationCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationCriteriaInputInternal.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lgp2/c;", "Lmd0/g83;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lgp2/c;)Lmd0/g83;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gp2.d */
/* loaded from: classes2.dex */
public final class C30542d {
    @NotNull
    /* renamed from: a */
    public static final SearchLocationCriteriaInput m91123a(@NotNull SearchLocationCriteriaInputInternal searchLocationCriteriaInputInternal) {
        Intrinsics.checkNotNullParameter(searchLocationCriteriaInputInternal, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new SearchLocationCriteriaInput(companion.m146519c(searchLocationCriteriaInputInternal.getIsDestination()), companion.m146519c(searchLocationCriteriaInputInternal.getIsGroundTransfersAirport()), companion.m146518b(searchLocationCriteriaInputInternal.getLastSearchLatLong() == null ? null : new CoordinatesInput(searchLocationCriteriaInputInternal.getLastSearchLatLong().getLatitude(), searchLocationCriteriaInputInternal.getLastSearchLatLong().getLongitude())), searchLocationCriteriaInputInternal.getLineOfBusiness(), companion.m146518b(searchLocationCriteriaInputInternal.getPageLocation()), companion.m146519c(searchLocationCriteriaInputInternal.getSearchTerm()));
    }
}

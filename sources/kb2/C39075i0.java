package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.TripItemInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItem.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lkb2/h0;", "Lmd0/ir3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkb2/h0;)Lmd0/ir3;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.i0 */
/* loaded from: classes19.dex */
public final class C39075i0 {
    @NotNull
    /* renamed from: a */
    public static final TripItemInput m116692a(@NotNull TripItem tripItem) {
        Intrinsics.checkNotNullParameter(tripItem, "<this>");
        return new TripItemInput(AbstractC46506w0.INSTANCE.m146519c(tripItem.getFilter()), null, null, tripItem.getTripItemId(), tripItem.getTripViewId(), null, 38, null);
    }
}

package za2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.DateRangeInput;
import org.jetbrains.annotations.NotNull;
import s30.DateRange;

/* compiled from: DateRangeData.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ls30/o;", "Lza2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/o;)Lza2/h;", "Lmd0/lc0;", "b", "(Lza2/h;)Lmd0/lc0;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: za2.i */
/* loaded from: classes19.dex */
public final class C86989i {
    @NotNull
    /* renamed from: a */
    public static final DateRangeData m272995a(@NotNull DateRange dateRange) {
        Intrinsics.checkNotNullParameter(dateRange, "<this>");
        return new DateRangeData(C86987g.m272991a(dateRange.getEnd().getDate()), C86987g.m272991a(dateRange.getStart().getDate()));
    }

    @NotNull
    /* renamed from: b */
    public static final DateRangeInput m272996b(@NotNull DateRangeData dateRangeData) {
        Intrinsics.checkNotNullParameter(dateRangeData, "<this>");
        return new DateRangeInput(C86987g.m272992b(dateRangeData.getEnd()), C86987g.m272992b(dateRangeData.getStart()));
    }
}

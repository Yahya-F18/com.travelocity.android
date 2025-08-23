package qo2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightSearchCriteriaInput;
import md0.PrimaryFlightCriteriaInput;
import md0.ud1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchFormUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lqo2/e1;", "", "<init>", "()V", "Lmd0/ud1;", "flightType", "Lmd0/uy0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/ud1;)Lmd0/uy0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qo2.e1 */
/* loaded from: classes2.dex */
public final class C62789e1 {

    /* renamed from: a */
    @NotNull
    public static final C62789e1 f250476a = new C62789e1();

    @NotNull
    /* renamed from: a */
    public final FlightSearchCriteriaInput m195683a(@NotNull ud1 flightType) {
        Intrinsics.checkNotNullParameter(flightType, "flightType");
        return new FlightSearchCriteriaInput(new PrimaryFlightCriteriaInput(C41063f.m123527n(), null, C41063f.m123527n(), flightType, 2, null), null, 2, null);
    }
}

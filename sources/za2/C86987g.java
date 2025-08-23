package za2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.DateInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateData.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lke/z;", "Lza2/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/z;)Lza2/f;", "Lmd0/fc0;", "b", "(Lza2/f;)Lmd0/fc0;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: za2.g */
/* loaded from: classes19.dex */
public final class C86987g {
    @NotNull
    /* renamed from: a */
    public static final DateData m272991a(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return new DateData(date.getDay(), date.getMonth(), date.getYear());
    }

    @NotNull
    /* renamed from: b */
    public static final DateInput m272992b(@NotNull DateData dateData) {
        Intrinsics.checkNotNullParameter(dateData, "<this>");
        return new DateInput(dateData.getDay(), dateData.getMonth(), dateData.getYear());
    }
}

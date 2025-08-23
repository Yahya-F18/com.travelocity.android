package c32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l62.OneClickFareUpgradeToastData;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsToastData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ll62/g1;", "Lc32/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll62/g1;)Lc32/d;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c32.e */
/* loaded from: classes19.dex */
public final class C7470e {
    @NotNull
    /* renamed from: a */
    public static final FlightsToastData m31345a(@NotNull OneClickFareUpgradeToastData oneClickFareUpgradeToastData) {
        Intrinsics.checkNotNullParameter(oneClickFareUpgradeToastData, "<this>");
        return new FlightsToastData(oneClickFareUpgradeToastData.getText(), oneClickFareUpgradeToastData.getEgdsElementId(), oneClickFareUpgradeToastData.getButton(), oneClickFareUpgradeToastData.getToastId());
    }
}

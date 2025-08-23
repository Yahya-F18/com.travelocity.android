package k42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightDetailsStepInputData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lk42/a;", "", "", "raaoFareUpgradeEnabled", "isFlightDetailsSheetEnabled", "Lkotlin/Function0;", "shouldForceRefreshUi", "shouldForceRefreshRAAOUi", "<init>", "(ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k42.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightDetailsStepFlags {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean raaoFareUpgradeEnabled;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isFlightDetailsSheetEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Boolean> shouldForceRefreshUi;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Boolean> shouldForceRefreshRAAOUi;

    public FlightDetailsStepFlags(boolean z14, boolean z15, @NotNull Function0<Boolean> shouldForceRefreshUi, @NotNull Function0<Boolean> shouldForceRefreshRAAOUi) {
        Intrinsics.checkNotNullParameter(shouldForceRefreshUi, "shouldForceRefreshUi");
        Intrinsics.checkNotNullParameter(shouldForceRefreshRAAOUi, "shouldForceRefreshRAAOUi");
        this.raaoFareUpgradeEnabled = z14;
        this.isFlightDetailsSheetEnabled = z15;
        this.shouldForceRefreshUi = shouldForceRefreshUi;
        this.shouldForceRefreshRAAOUi = shouldForceRefreshRAAOUi;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getRaaoFareUpgradeEnabled() {
        return this.raaoFareUpgradeEnabled;
    }

    @NotNull
    /* renamed from: b */
    public final Function0<Boolean> m115653b() {
        return this.shouldForceRefreshRAAOUi;
    }

    @NotNull
    /* renamed from: c */
    public final Function0<Boolean> m115654c() {
        return this.shouldForceRefreshUi;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsFlightDetailsSheetEnabled() {
        return this.isFlightDetailsSheetEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDetailsStepFlags)) {
            return false;
        }
        FlightDetailsStepFlags flightDetailsStepFlags = (FlightDetailsStepFlags) other;
        return this.raaoFareUpgradeEnabled == flightDetailsStepFlags.raaoFareUpgradeEnabled && this.isFlightDetailsSheetEnabled == flightDetailsStepFlags.isFlightDetailsSheetEnabled && Intrinsics.m123810e(this.shouldForceRefreshUi, flightDetailsStepFlags.shouldForceRefreshUi) && Intrinsics.m123810e(this.shouldForceRefreshRAAOUi, flightDetailsStepFlags.shouldForceRefreshRAAOUi);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.raaoFareUpgradeEnabled) * 31) + Boolean.hashCode(this.isFlightDetailsSheetEnabled)) * 31) + this.shouldForceRefreshUi.hashCode()) * 31) + this.shouldForceRefreshRAAOUi.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightDetailsStepFlags(raaoFareUpgradeEnabled=" + this.raaoFareUpgradeEnabled + ", isFlightDetailsSheetEnabled=" + this.isFlightDetailsSheetEnabled + ", shouldForceRefreshUi=" + this.shouldForceRefreshUi + ", shouldForceRefreshRAAOUi=" + this.shouldForceRefreshRAAOUi + ")";
    }
}

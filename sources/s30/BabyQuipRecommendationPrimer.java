package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.zr3;
import org.jetbrains.annotations.NotNull;

/* compiled from: BabyQuipRecommendationPrimer.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ls30/a;", "Lma/m0;", "", "bqTripItemId", "bqTripViewId", "Lmd0/zr3;", "bqTripScreen", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/zr3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lmd0/zr3;", "b", "()Lmd0/zr3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class BabyQuipRecommendationPrimer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String bqTripItemId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String bqTripViewId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final zr3 bqTripScreen;

    public BabyQuipRecommendationPrimer(String str, String str2, @NotNull zr3 bqTripScreen) {
        Intrinsics.checkNotNullParameter(bqTripScreen, "bqTripScreen");
        this.bqTripItemId = str;
        this.bqTripViewId = str2;
        this.bqTripScreen = bqTripScreen;
    }

    /* renamed from: a, reason: from getter */
    public final String getBqTripItemId() {
        return this.bqTripItemId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final zr3 getBqTripScreen() {
        return this.bqTripScreen;
    }

    /* renamed from: c, reason: from getter */
    public final String getBqTripViewId() {
        return this.bqTripViewId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BabyQuipRecommendationPrimer)) {
            return false;
        }
        BabyQuipRecommendationPrimer babyQuipRecommendationPrimer = (BabyQuipRecommendationPrimer) other;
        return Intrinsics.m123810e(this.bqTripItemId, babyQuipRecommendationPrimer.bqTripItemId) && Intrinsics.m123810e(this.bqTripViewId, babyQuipRecommendationPrimer.bqTripViewId) && this.bqTripScreen == babyQuipRecommendationPrimer.bqTripScreen;
    }

    public int hashCode() {
        String str = this.bqTripItemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bqTripViewId;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.bqTripScreen.hashCode();
    }

    @NotNull
    public String toString() {
        return "BabyQuipRecommendationPrimer(bqTripItemId=" + this.bqTripItemId + ", bqTripViewId=" + this.bqTripViewId + ", bqTripScreen=" + this.bqTripScreen + ")";
    }
}

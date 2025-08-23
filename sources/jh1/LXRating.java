package jh1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityDisclaimerDialogObject;

/* compiled from: LXCarouselDataModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ljh1/m;", "", "", "primary", "secondaries", "Lwk/v0;", "disclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lwk/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwk/v0;", "()Lwk/v0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh1.m, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXRating {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String secondaries;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActivityDisclaimerDialogObject disclaimer;

    public LXRating(String str, String str2, ActivityDisclaimerDialogObject activityDisclaimerDialogObject) {
        this.primary = str;
        this.secondaries = str2;
        this.disclaimer = activityDisclaimerDialogObject;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityDisclaimerDialogObject getDisclaimer() {
        return this.disclaimer;
    }

    /* renamed from: b, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: c, reason: from getter */
    public final String getSecondaries() {
        return this.secondaries;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXRating)) {
            return false;
        }
        LXRating lXRating = (LXRating) other;
        return Intrinsics.m123810e(this.primary, lXRating.primary) && Intrinsics.m123810e(this.secondaries, lXRating.secondaries) && Intrinsics.m123810e(this.disclaimer, lXRating.disclaimer);
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secondaries;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject = this.disclaimer;
        return iHashCode2 + (activityDisclaimerDialogObject != null ? activityDisclaimerDialogObject.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXRating(primary=" + this.primary + ", secondaries=" + this.secondaries + ", disclaimer=" + this.disclaimer + ")";
    }
}

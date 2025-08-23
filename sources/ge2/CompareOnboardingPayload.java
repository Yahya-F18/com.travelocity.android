package ge2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyCompareSignals.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lge2/a;", "", "", "enableOnboarding", "enablePeek", "<init>", "(ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CompareOnboardingPayload {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean enableOnboarding;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean enablePeek;

    public CompareOnboardingPayload(boolean z14, boolean z15) {
        this.enableOnboarding = z14;
        this.enablePeek = z15;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getEnableOnboarding() {
        return this.enableOnboarding;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getEnablePeek() {
        return this.enablePeek;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompareOnboardingPayload)) {
            return false;
        }
        CompareOnboardingPayload compareOnboardingPayload = (CompareOnboardingPayload) other;
        return this.enableOnboarding == compareOnboardingPayload.enableOnboarding && this.enablePeek == compareOnboardingPayload.enablePeek;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.enableOnboarding) * 31) + Boolean.hashCode(this.enablePeek);
    }

    @NotNull
    public String toString() {
        return "CompareOnboardingPayload(enableOnboarding=" + this.enableOnboarding + ", enablePeek=" + this.enablePeek + ")";
    }
}

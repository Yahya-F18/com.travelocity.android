package jm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ljm1/a;", "", "", "shouldShowErrorBanner", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AbandonBookingPayload {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean shouldShowErrorBanner;

    public AbandonBookingPayload() {
        this(false, 1, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getShouldShowErrorBanner() {
        return this.shouldShowErrorBanner;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AbandonBookingPayload) && this.shouldShowErrorBanner == ((AbandonBookingPayload) other).shouldShowErrorBanner;
    }

    public int hashCode() {
        return Boolean.hashCode(this.shouldShowErrorBanner);
    }

    @NotNull
    public String toString() {
        return "AbandonBookingPayload(shouldShowErrorBanner=" + this.shouldShowErrorBanner + ")";
    }

    public AbandonBookingPayload(boolean z14) {
        this.shouldShowErrorBanner = z14;
    }

    public /* synthetic */ AbandonBookingPayload(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14);
    }
}

package jl2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightItem.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Ljl2/e;", "Ljava/io/Serializable;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "priceValue", "subscriptionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "getAccessibility", "e", "getPriceValue", PhoneLaunchActivity.TAG, "getSubscriptionId", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LivePriceSeenAction implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String priceValue;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subscriptionId;

    public LivePriceSeenAction(@NotNull String accessibility, @NotNull String priceValue, @NotNull String subscriptionId) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(priceValue, "priceValue");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        this.accessibility = accessibility;
        this.priceValue = priceValue;
        this.subscriptionId = subscriptionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LivePriceSeenAction)) {
            return false;
        }
        LivePriceSeenAction livePriceSeenAction = (LivePriceSeenAction) other;
        return Intrinsics.m123810e(this.accessibility, livePriceSeenAction.accessibility) && Intrinsics.m123810e(this.priceValue, livePriceSeenAction.priceValue) && Intrinsics.m123810e(this.subscriptionId, livePriceSeenAction.subscriptionId);
    }

    public int hashCode() {
        return (((this.accessibility.hashCode() * 31) + this.priceValue.hashCode()) * 31) + this.subscriptionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "LivePriceSeenAction(accessibility=" + this.accessibility + ", priceValue=" + this.priceValue + ", subscriptionId=" + this.subscriptionId + ")";
    }
}

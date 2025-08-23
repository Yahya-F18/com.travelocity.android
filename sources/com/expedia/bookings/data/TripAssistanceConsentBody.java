package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripAssistanceConsentBody.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/data/TripAssistanceConsentBody;", "", "shareToSupplierConsent", "Lcom/expedia/bookings/data/ShareConsent;", "<init>", "(Lcom/expedia/bookings/data/ShareConsent;)V", "getShareToSupplierConsent", "()Lcom/expedia/bookings/data/ShareConsent;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripAssistanceConsentBody {

    @NotNull
    private final ShareConsent shareToSupplierConsent;

    public TripAssistanceConsentBody(@NotNull ShareConsent shareToSupplierConsent) {
        Intrinsics.checkNotNullParameter(shareToSupplierConsent, "shareToSupplierConsent");
        this.shareToSupplierConsent = shareToSupplierConsent;
    }

    public static /* synthetic */ TripAssistanceConsentBody copy$default(TripAssistanceConsentBody tripAssistanceConsentBody, ShareConsent shareConsent, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            shareConsent = tripAssistanceConsentBody.shareToSupplierConsent;
        }
        return tripAssistanceConsentBody.copy(shareConsent);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ShareConsent getShareToSupplierConsent() {
        return this.shareToSupplierConsent;
    }

    @NotNull
    public final TripAssistanceConsentBody copy(@NotNull ShareConsent shareToSupplierConsent) {
        Intrinsics.checkNotNullParameter(shareToSupplierConsent, "shareToSupplierConsent");
        return new TripAssistanceConsentBody(shareToSupplierConsent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripAssistanceConsentBody) && this.shareToSupplierConsent == ((TripAssistanceConsentBody) other).shareToSupplierConsent;
    }

    @NotNull
    public final ShareConsent getShareToSupplierConsent() {
        return this.shareToSupplierConsent;
    }

    public int hashCode() {
        return this.shareToSupplierConsent.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripAssistanceConsentBody(shareToSupplierConsent=" + this.shareToSupplierConsent + ")";
    }
}

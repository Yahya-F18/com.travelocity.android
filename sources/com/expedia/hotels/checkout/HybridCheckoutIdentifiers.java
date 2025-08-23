package com.expedia.hotels.checkout;

import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HybridCheckoutIdentifiers.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/hotels/checkout/HybridCheckoutIdentifiers;", "", "sessionId", "", "checkoutToken", "tripId", "legacyUrl", "checkoutErrorToken", PackagesConstants.PACKAGES_CHECKOUT_URL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getCheckoutToken", "getTripId", "getLegacyUrl", "getCheckoutErrorToken", "getCheckoutUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class HybridCheckoutIdentifiers {
    public static final int $stable = 0;
    private final String checkoutErrorToken;

    @NotNull
    private final String checkoutToken;
    private final String checkoutUrl;
    private final String legacyUrl;

    @NotNull
    private final String sessionId;

    @NotNull
    private final String tripId;

    public HybridCheckoutIdentifiers(@NotNull String sessionId, @NotNull String checkoutToken, @NotNull String tripId, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(checkoutToken, "checkoutToken");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.sessionId = sessionId;
        this.checkoutToken = checkoutToken;
        this.tripId = tripId;
        this.legacyUrl = str;
        this.checkoutErrorToken = str2;
        this.checkoutUrl = str3;
    }

    public static /* synthetic */ HybridCheckoutIdentifiers copy$default(HybridCheckoutIdentifiers hybridCheckoutIdentifiers, String str, String str2, String str3, String str4, String str5, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = hybridCheckoutIdentifiers.sessionId;
        }
        if ((i14 & 2) != 0) {
            str2 = hybridCheckoutIdentifiers.checkoutToken;
        }
        if ((i14 & 4) != 0) {
            str3 = hybridCheckoutIdentifiers.tripId;
        }
        if ((i14 & 8) != 0) {
            str4 = hybridCheckoutIdentifiers.legacyUrl;
        }
        if ((i14 & 16) != 0) {
            str5 = hybridCheckoutIdentifiers.checkoutErrorToken;
        }
        if ((i14 & 32) != 0) {
            str6 = hybridCheckoutIdentifiers.checkoutUrl;
        }
        String str7 = str5;
        String str8 = str6;
        return hybridCheckoutIdentifiers.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCheckoutToken() {
        return this.checkoutToken;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLegacyUrl() {
        return this.legacyUrl;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCheckoutErrorToken() {
        return this.checkoutErrorToken;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCheckoutUrl() {
        return this.checkoutUrl;
    }

    @NotNull
    public final HybridCheckoutIdentifiers copy(@NotNull String sessionId, @NotNull String checkoutToken, @NotNull String tripId, String legacyUrl, String checkoutErrorToken, String checkoutUrl) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(checkoutToken, "checkoutToken");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        return new HybridCheckoutIdentifiers(sessionId, checkoutToken, tripId, legacyUrl, checkoutErrorToken, checkoutUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HybridCheckoutIdentifiers)) {
            return false;
        }
        HybridCheckoutIdentifiers hybridCheckoutIdentifiers = (HybridCheckoutIdentifiers) other;
        return Intrinsics.m123810e(this.sessionId, hybridCheckoutIdentifiers.sessionId) && Intrinsics.m123810e(this.checkoutToken, hybridCheckoutIdentifiers.checkoutToken) && Intrinsics.m123810e(this.tripId, hybridCheckoutIdentifiers.tripId) && Intrinsics.m123810e(this.legacyUrl, hybridCheckoutIdentifiers.legacyUrl) && Intrinsics.m123810e(this.checkoutErrorToken, hybridCheckoutIdentifiers.checkoutErrorToken) && Intrinsics.m123810e(this.checkoutUrl, hybridCheckoutIdentifiers.checkoutUrl);
    }

    public final String getCheckoutErrorToken() {
        return this.checkoutErrorToken;
    }

    @NotNull
    public final String getCheckoutToken() {
        return this.checkoutToken;
    }

    public final String getCheckoutUrl() {
        return this.checkoutUrl;
    }

    public final String getLegacyUrl() {
        return this.legacyUrl;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final String getTripId() {
        return this.tripId;
    }

    public int hashCode() {
        int iHashCode = ((((this.sessionId.hashCode() * 31) + this.checkoutToken.hashCode()) * 31) + this.tripId.hashCode()) * 31;
        String str = this.legacyUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.checkoutErrorToken;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.checkoutUrl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HybridCheckoutIdentifiers(sessionId=" + this.sessionId + ", checkoutToken=" + this.checkoutToken + ", tripId=" + this.tripId + ", legacyUrl=" + this.legacyUrl + ", checkoutErrorToken=" + this.checkoutErrorToken + ", checkoutUrl=" + this.checkoutUrl + ")";
    }

    public /* synthetic */ HybridCheckoutIdentifiers(String str, String str2, String str3, String str4, String str5, String str6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? "" : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6);
    }
}

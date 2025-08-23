package kk0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutSessionIdentifier.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lkk0/a;", "", "", "checkoutSessionId", "checkoutSessionToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kk0.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CheckoutSessionIdentifier {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkoutSessionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String checkoutSessionToken;

    public CheckoutSessionIdentifier(@NotNull String checkoutSessionId, String str) {
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        this.checkoutSessionId = checkoutSessionId;
        this.checkoutSessionToken = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    /* renamed from: b, reason: from getter */
    public final String getCheckoutSessionToken() {
        return this.checkoutSessionToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutSessionIdentifier)) {
            return false;
        }
        CheckoutSessionIdentifier checkoutSessionIdentifier = (CheckoutSessionIdentifier) other;
        return Intrinsics.m123810e(this.checkoutSessionId, checkoutSessionIdentifier.checkoutSessionId) && Intrinsics.m123810e(this.checkoutSessionToken, checkoutSessionIdentifier.checkoutSessionToken);
    }

    public int hashCode() {
        int iHashCode = this.checkoutSessionId.hashCode() * 31;
        String str = this.checkoutSessionToken;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "CheckoutSessionIdentifier(checkoutSessionId=" + this.checkoutSessionId + ", checkoutSessionToken=" + this.checkoutSessionToken + ")";
    }

    public /* synthetic */ CheckoutSessionIdentifier(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2);
    }
}

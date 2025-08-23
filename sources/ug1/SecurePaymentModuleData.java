package ug1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yd0.ContextInput;
import yd0.EnumC85269p0;

/* compiled from: SecurePaymentModuleData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u0010R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b$\u0010\u0010¨\u0006%"}, m122960d2 = {"Lug1/b;", "", "Lyd0/h;", "contextInput", "", "checkoutSessionId", "checkoutToken", "fopId", "Lyd0/p0;", "paymentMethod", "fopState", "accessToken", "tokenizerUrl", "<init>", "(Lyd0/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lyd0/p0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyd0/h;", "d", "()Lyd0/h;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lyd0/p0;", "g", "()Lyd0/p0;", PhoneLaunchActivity.TAG, "h", "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ug1.b, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class SecurePaymentModuleData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ContextInput contextInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkoutSessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkoutToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String fopId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EnumC85269p0 paymentMethod;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String fopState;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessToken;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tokenizerUrl;

    public SecurePaymentModuleData(ContextInput contextInput, @NotNull String checkoutSessionId, @NotNull String checkoutToken, String str, EnumC85269p0 enumC85269p0, String str2, @NotNull String accessToken, @NotNull String tokenizerUrl) {
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(checkoutToken, "checkoutToken");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(tokenizerUrl, "tokenizerUrl");
        this.contextInput = contextInput;
        this.checkoutSessionId = checkoutSessionId;
        this.checkoutToken = checkoutToken;
        this.fopId = str;
        this.paymentMethod = enumC85269p0;
        this.fopState = str2;
        this.accessToken = accessToken;
        this.tokenizerUrl = tokenizerUrl;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getCheckoutToken() {
        return this.checkoutToken;
    }

    /* renamed from: d, reason: from getter */
    public final ContextInput getContextInput() {
        return this.contextInput;
    }

    /* renamed from: e, reason: from getter */
    public final String getFopId() {
        return this.fopId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecurePaymentModuleData)) {
            return false;
        }
        SecurePaymentModuleData securePaymentModuleData = (SecurePaymentModuleData) other;
        return Intrinsics.m123810e(this.contextInput, securePaymentModuleData.contextInput) && Intrinsics.m123810e(this.checkoutSessionId, securePaymentModuleData.checkoutSessionId) && Intrinsics.m123810e(this.checkoutToken, securePaymentModuleData.checkoutToken) && Intrinsics.m123810e(this.fopId, securePaymentModuleData.fopId) && this.paymentMethod == securePaymentModuleData.paymentMethod && Intrinsics.m123810e(this.fopState, securePaymentModuleData.fopState) && Intrinsics.m123810e(this.accessToken, securePaymentModuleData.accessToken) && Intrinsics.m123810e(this.tokenizerUrl, securePaymentModuleData.tokenizerUrl);
    }

    /* renamed from: f, reason: from getter */
    public final String getFopState() {
        return this.fopState;
    }

    /* renamed from: g, reason: from getter */
    public final EnumC85269p0 getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getTokenizerUrl() {
        return this.tokenizerUrl;
    }

    public int hashCode() {
        ContextInput contextInput = this.contextInput;
        int iHashCode = (((((contextInput == null ? 0 : contextInput.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31) + this.checkoutToken.hashCode()) * 31;
        String str = this.fopId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        EnumC85269p0 enumC85269p0 = this.paymentMethod;
        int iHashCode3 = (iHashCode2 + (enumC85269p0 == null ? 0 : enumC85269p0.hashCode())) * 31;
        String str2 = this.fopState;
        return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.accessToken.hashCode()) * 31) + this.tokenizerUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "SecurePaymentModuleData(contextInput=" + this.contextInput + ", checkoutSessionId=" + this.checkoutSessionId + ", checkoutToken=" + this.checkoutToken + ", fopId=" + this.fopId + ", paymentMethod=" + this.paymentMethod + ", fopState=" + this.fopState + ", accessToken=" + this.accessToken + ", tokenizerUrl=" + this.tokenizerUrl + ")";
    }
}

package t82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.hk1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001c\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001b\u0010\u0010¨\u0006\u001e"}, m122960d2 = {"Lt82/o;", "", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "state", "loginType", "error", "errorDescription", "source", "", "resultCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "I", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t82.o, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class WebViewResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String code;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String state;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String loginType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String error;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String errorDescription;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String source;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int resultCode;

    public WebViewResult() {
        this(null, null, null, null, null, null, 0, 127, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: b, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* renamed from: c, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    /* renamed from: d, reason: from getter */
    public final String getLoginType() {
        return this.loginType;
    }

    /* renamed from: e, reason: from getter */
    public final int getResultCode() {
        return this.resultCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebViewResult)) {
            return false;
        }
        WebViewResult webViewResult = (WebViewResult) other;
        return Intrinsics.m123810e(this.code, webViewResult.code) && Intrinsics.m123810e(this.state, webViewResult.state) && Intrinsics.m123810e(this.loginType, webViewResult.loginType) && Intrinsics.m123810e(this.error, webViewResult.error) && Intrinsics.m123810e(this.errorDescription, webViewResult.errorDescription) && Intrinsics.m123810e(this.source, webViewResult.source) && this.resultCode == webViewResult.resultCode;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: g, reason: from getter */
    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.state;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.loginType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.error;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.errorDescription;
        return ((((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.source.hashCode()) * 31) + Integer.hashCode(this.resultCode);
    }

    @NotNull
    public String toString() {
        return "WebViewResult(code=" + this.code + ", state=" + this.state + ", loginType=" + this.loginType + ", error=" + this.error + ", errorDescription=" + this.errorDescription + ", source=" + this.source + ", resultCode=" + this.resultCode + ")";
    }

    public WebViewResult(String str, String str2, String str3, String str4, String str5, @NotNull String source, int i14) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.code = str;
        this.state = str2;
        this.loginType = str3;
        this.error = str4;
        this.errorDescription = str5;
        this.source = source;
        this.resultCode = i14;
    }

    public /* synthetic */ WebViewResult(String str, String str2, String str3, String str4, String str5, String str6, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? null : str, (i15 & 2) != 0 ? null : str2, (i15 & 4) != 0 ? hk1.f192324j.getRawValue() : str3, (i15 & 8) != 0 ? null : str4, (i15 & 16) != 0 ? null : str5, (i15 & 32) != 0 ? "naver_identifier" : str6, (i15 & 64) != 0 ? -1 : i14);
    }
}

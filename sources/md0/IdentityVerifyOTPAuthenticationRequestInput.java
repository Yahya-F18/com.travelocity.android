package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityVerifyOTPAuthenticationRequestInput.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b$\u0010#R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b%\u0010#R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b&\u0010#R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b'\u0010#R\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010\u0017R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b*\u0010#R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b+\u0010#R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b,\u0010#R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b-\u0010\"\u001a\u0004\b-\u0010#¨\u0006."}, m122960d2 = {"Lmd0/nm1;", "", "", "Lmd0/yh1;", "atoInputs", "Lma/w0;", "", "emailInput", "", "emailMarketingConsent", "Lmd0/d73;", "flowScenario", "Lmd0/ol1;", "identitySocialType", "loginReferenceId", "oneTimePasscode", "referenceId", "referrerURL", "rememberMe", "verifyOTPContext", "<init>", "(Ljava/util/List;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "Ljava/lang/String;", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.nm1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class IdentityVerifyOTPAuthenticationRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<IdentityAccountTakeOverInput> atoInputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> emailInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> emailMarketingConsent;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<d73> flowScenario;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ol1> identitySocialType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> loginReferenceId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String oneTimePasscode;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> referenceId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> referrerURL;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> rememberMe;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> verifyOTPContext;

    /* JADX WARN: Multi-variable type inference failed */
    public IdentityVerifyOTPAuthenticationRequestInput(@NotNull List<IdentityAccountTakeOverInput> atoInputs, @NotNull AbstractC46506w0<String> emailInput, @NotNull AbstractC46506w0<Boolean> emailMarketingConsent, @NotNull AbstractC46506w0<? extends d73> flowScenario, @NotNull AbstractC46506w0<? extends ol1> identitySocialType, @NotNull AbstractC46506w0<String> loginReferenceId, @NotNull String oneTimePasscode, @NotNull AbstractC46506w0<String> referenceId, @NotNull AbstractC46506w0<String> referrerURL, @NotNull AbstractC46506w0<Boolean> rememberMe, @NotNull AbstractC46506w0<String> verifyOTPContext) {
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        Intrinsics.checkNotNullParameter(emailInput, "emailInput");
        Intrinsics.checkNotNullParameter(emailMarketingConsent, "emailMarketingConsent");
        Intrinsics.checkNotNullParameter(flowScenario, "flowScenario");
        Intrinsics.checkNotNullParameter(identitySocialType, "identitySocialType");
        Intrinsics.checkNotNullParameter(loginReferenceId, "loginReferenceId");
        Intrinsics.checkNotNullParameter(oneTimePasscode, "oneTimePasscode");
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        Intrinsics.checkNotNullParameter(referrerURL, "referrerURL");
        Intrinsics.checkNotNullParameter(rememberMe, "rememberMe");
        Intrinsics.checkNotNullParameter(verifyOTPContext, "verifyOTPContext");
        this.atoInputs = atoInputs;
        this.emailInput = emailInput;
        this.emailMarketingConsent = emailMarketingConsent;
        this.flowScenario = flowScenario;
        this.identitySocialType = identitySocialType;
        this.loginReferenceId = loginReferenceId;
        this.oneTimePasscode = oneTimePasscode;
        this.referenceId = referenceId;
        this.referrerURL = referrerURL;
        this.rememberMe = rememberMe;
        this.verifyOTPContext = verifyOTPContext;
    }

    @NotNull
    /* renamed from: a */
    public final List<IdentityAccountTakeOverInput> m154480a() {
        return this.atoInputs;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m154481b() {
        return this.emailInput;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m154482c() {
        return this.emailMarketingConsent;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<d73> m154483d() {
        return this.flowScenario;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<ol1> m154484e() {
        return this.identitySocialType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityVerifyOTPAuthenticationRequestInput)) {
            return false;
        }
        IdentityVerifyOTPAuthenticationRequestInput identityVerifyOTPAuthenticationRequestInput = (IdentityVerifyOTPAuthenticationRequestInput) other;
        return Intrinsics.m123810e(this.atoInputs, identityVerifyOTPAuthenticationRequestInput.atoInputs) && Intrinsics.m123810e(this.emailInput, identityVerifyOTPAuthenticationRequestInput.emailInput) && Intrinsics.m123810e(this.emailMarketingConsent, identityVerifyOTPAuthenticationRequestInput.emailMarketingConsent) && Intrinsics.m123810e(this.flowScenario, identityVerifyOTPAuthenticationRequestInput.flowScenario) && Intrinsics.m123810e(this.identitySocialType, identityVerifyOTPAuthenticationRequestInput.identitySocialType) && Intrinsics.m123810e(this.loginReferenceId, identityVerifyOTPAuthenticationRequestInput.loginReferenceId) && Intrinsics.m123810e(this.oneTimePasscode, identityVerifyOTPAuthenticationRequestInput.oneTimePasscode) && Intrinsics.m123810e(this.referenceId, identityVerifyOTPAuthenticationRequestInput.referenceId) && Intrinsics.m123810e(this.referrerURL, identityVerifyOTPAuthenticationRequestInput.referrerURL) && Intrinsics.m123810e(this.rememberMe, identityVerifyOTPAuthenticationRequestInput.rememberMe) && Intrinsics.m123810e(this.verifyOTPContext, identityVerifyOTPAuthenticationRequestInput.verifyOTPContext);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m154485f() {
        return this.loginReferenceId;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getOneTimePasscode() {
        return this.oneTimePasscode;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<String> m154487h() {
        return this.referenceId;
    }

    public int hashCode() {
        return (((((((((((((((((((this.atoInputs.hashCode() * 31) + this.emailInput.hashCode()) * 31) + this.emailMarketingConsent.hashCode()) * 31) + this.flowScenario.hashCode()) * 31) + this.identitySocialType.hashCode()) * 31) + this.loginReferenceId.hashCode()) * 31) + this.oneTimePasscode.hashCode()) * 31) + this.referenceId.hashCode()) * 31) + this.referrerURL.hashCode()) * 31) + this.rememberMe.hashCode()) * 31) + this.verifyOTPContext.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<String> m154488i() {
        return this.referrerURL;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<Boolean> m154489j() {
        return this.rememberMe;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<String> m154490k() {
        return this.verifyOTPContext;
    }

    @NotNull
    public String toString() {
        return "IdentityVerifyOTPAuthenticationRequestInput(atoInputs=" + this.atoInputs + ", emailInput=" + this.emailInput + ", emailMarketingConsent=" + this.emailMarketingConsent + ", flowScenario=" + this.flowScenario + ", identitySocialType=" + this.identitySocialType + ", loginReferenceId=" + this.loginReferenceId + ", oneTimePasscode=" + this.oneTimePasscode + ", referenceId=" + this.referenceId + ", referrerURL=" + this.referrerURL + ", rememberMe=" + this.rememberMe + ", verifyOTPContext=" + this.verifyOTPContext + ")";
    }

    public /* synthetic */ IdentityVerifyOTPAuthenticationRequestInput(List list, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, String str, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, str, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09);
    }
}

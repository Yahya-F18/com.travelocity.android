package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityResendOTPAuthenticationRequestInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010\u001c¨\u0006 "}, m122960d2 = {"Lmd0/wk1;", "", "", "Lmd0/yh1;", "atoInputs", "Lma/w0;", "", "emailInput", "Lmd0/ol1;", "identitySocialType", "loginReferenceId", "resendOTPContext", "<init>", "(Ljava/util/List;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.wk1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class IdentityResendOTPAuthenticationRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<IdentityAccountTakeOverInput> atoInputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> emailInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ol1> identitySocialType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> loginReferenceId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> resendOTPContext;

    /* JADX WARN: Multi-variable type inference failed */
    public IdentityResendOTPAuthenticationRequestInput(@NotNull List<IdentityAccountTakeOverInput> atoInputs, @NotNull AbstractC46506w0<String> emailInput, @NotNull AbstractC46506w0<? extends ol1> identitySocialType, @NotNull AbstractC46506w0<String> loginReferenceId, @NotNull AbstractC46506w0<String> resendOTPContext) {
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        Intrinsics.checkNotNullParameter(emailInput, "emailInput");
        Intrinsics.checkNotNullParameter(identitySocialType, "identitySocialType");
        Intrinsics.checkNotNullParameter(loginReferenceId, "loginReferenceId");
        Intrinsics.checkNotNullParameter(resendOTPContext, "resendOTPContext");
        this.atoInputs = atoInputs;
        this.emailInput = emailInput;
        this.identitySocialType = identitySocialType;
        this.loginReferenceId = loginReferenceId;
        this.resendOTPContext = resendOTPContext;
    }

    @NotNull
    /* renamed from: a */
    public final List<IdentityAccountTakeOverInput> m161776a() {
        return this.atoInputs;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m161777b() {
        return this.emailInput;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<ol1> m161778c() {
        return this.identitySocialType;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m161779d() {
        return this.loginReferenceId;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m161780e() {
        return this.resendOTPContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityResendOTPAuthenticationRequestInput)) {
            return false;
        }
        IdentityResendOTPAuthenticationRequestInput identityResendOTPAuthenticationRequestInput = (IdentityResendOTPAuthenticationRequestInput) other;
        return Intrinsics.m123810e(this.atoInputs, identityResendOTPAuthenticationRequestInput.atoInputs) && Intrinsics.m123810e(this.emailInput, identityResendOTPAuthenticationRequestInput.emailInput) && Intrinsics.m123810e(this.identitySocialType, identityResendOTPAuthenticationRequestInput.identitySocialType) && Intrinsics.m123810e(this.loginReferenceId, identityResendOTPAuthenticationRequestInput.loginReferenceId) && Intrinsics.m123810e(this.resendOTPContext, identityResendOTPAuthenticationRequestInput.resendOTPContext);
    }

    public int hashCode() {
        return (((((((this.atoInputs.hashCode() * 31) + this.emailInput.hashCode()) * 31) + this.identitySocialType.hashCode()) * 31) + this.loginReferenceId.hashCode()) * 31) + this.resendOTPContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityResendOTPAuthenticationRequestInput(atoInputs=" + this.atoInputs + ", emailInput=" + this.emailInput + ", identitySocialType=" + this.identitySocialType + ", loginReferenceId=" + this.loginReferenceId + ", resendOTPContext=" + this.resendOTPContext + ")";
    }

    public /* synthetic */ IdentityResendOTPAuthenticationRequestInput(List list, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}

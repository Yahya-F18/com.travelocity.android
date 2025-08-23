package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityVerifyPasswordPAuthenticationRequestInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u0012R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\"\u0010\u001eR\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001eR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b$\u0010\u001e¨\u0006%"}, m122960d2 = {"Lmd0/um1;", "", "", "Lmd0/yh1;", "atoInputs", "Lma/w0;", "", "emailInput", "Lmd0/d73;", "flowScenario", "password", "referrerURL", "", "rememberMe", "verifyPasswordContext", "<init>", "(Ljava/util/List;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.um1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class IdentityVerifyPasswordPAuthenticationRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<IdentityAccountTakeOverInput> atoInputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> emailInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<d73> flowScenario;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String password;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> referrerURL;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> rememberMe;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> verifyPasswordContext;

    /* JADX WARN: Multi-variable type inference failed */
    public IdentityVerifyPasswordPAuthenticationRequestInput(@NotNull List<IdentityAccountTakeOverInput> atoInputs, @NotNull AbstractC46506w0<String> emailInput, @NotNull AbstractC46506w0<? extends d73> flowScenario, @NotNull String password, @NotNull AbstractC46506w0<String> referrerURL, @NotNull AbstractC46506w0<Boolean> rememberMe, @NotNull AbstractC46506w0<String> verifyPasswordContext) {
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        Intrinsics.checkNotNullParameter(emailInput, "emailInput");
        Intrinsics.checkNotNullParameter(flowScenario, "flowScenario");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(referrerURL, "referrerURL");
        Intrinsics.checkNotNullParameter(rememberMe, "rememberMe");
        Intrinsics.checkNotNullParameter(verifyPasswordContext, "verifyPasswordContext");
        this.atoInputs = atoInputs;
        this.emailInput = emailInput;
        this.flowScenario = flowScenario;
        this.password = password;
        this.referrerURL = referrerURL;
        this.rememberMe = rememberMe;
        this.verifyPasswordContext = verifyPasswordContext;
    }

    @NotNull
    /* renamed from: a */
    public final List<IdentityAccountTakeOverInput> m159225a() {
        return this.atoInputs;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m159226b() {
        return this.emailInput;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<d73> m159227c() {
        return this.flowScenario;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m159229e() {
        return this.referrerURL;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityVerifyPasswordPAuthenticationRequestInput)) {
            return false;
        }
        IdentityVerifyPasswordPAuthenticationRequestInput identityVerifyPasswordPAuthenticationRequestInput = (IdentityVerifyPasswordPAuthenticationRequestInput) other;
        return Intrinsics.m123810e(this.atoInputs, identityVerifyPasswordPAuthenticationRequestInput.atoInputs) && Intrinsics.m123810e(this.emailInput, identityVerifyPasswordPAuthenticationRequestInput.emailInput) && Intrinsics.m123810e(this.flowScenario, identityVerifyPasswordPAuthenticationRequestInput.flowScenario) && Intrinsics.m123810e(this.password, identityVerifyPasswordPAuthenticationRequestInput.password) && Intrinsics.m123810e(this.referrerURL, identityVerifyPasswordPAuthenticationRequestInput.referrerURL) && Intrinsics.m123810e(this.rememberMe, identityVerifyPasswordPAuthenticationRequestInput.rememberMe) && Intrinsics.m123810e(this.verifyPasswordContext, identityVerifyPasswordPAuthenticationRequestInput.verifyPasswordContext);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<Boolean> m159230f() {
        return this.rememberMe;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<String> m159231g() {
        return this.verifyPasswordContext;
    }

    public int hashCode() {
        return (((((((((((this.atoInputs.hashCode() * 31) + this.emailInput.hashCode()) * 31) + this.flowScenario.hashCode()) * 31) + this.password.hashCode()) * 31) + this.referrerURL.hashCode()) * 31) + this.rememberMe.hashCode()) * 31) + this.verifyPasswordContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityVerifyPasswordPAuthenticationRequestInput(atoInputs=" + this.atoInputs + ", emailInput=" + this.emailInput + ", flowScenario=" + this.flowScenario + ", password=" + this.password + ", referrerURL=" + this.referrerURL + ", rememberMe=" + this.rememberMe + ", verifyPasswordContext=" + this.verifyPasswordContext + ")";
    }

    public /* synthetic */ IdentityVerifyPasswordPAuthenticationRequestInput(List list, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, String str, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, str, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05);
    }
}

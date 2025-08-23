package p251fw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC47821fm;
import md0.d73;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityRedirectionContext.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0016\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\u001a\u0010\r¨\u0006#"}, m122960d2 = {"Lfw/w4;", "Lma/m0;", "Lmd0/fm;", "authStepIdentifier", "", "authStepVariant", "cmsToken", "Lmd0/d73;", "flowScenario", "redirectURL", "<init>", "(Lmd0/fm;Ljava/lang/String;Ljava/lang/String;Lmd0/d73;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/fm;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/fm;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lmd0/d73;", "()Lmd0/d73;", "h", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw.w4, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityRedirectionContext implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EnumC47821fm authStepIdentifier;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String authStepVariant;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String cmsToken;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final d73 flowScenario;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String redirectURL;

    public IdentityRedirectionContext(EnumC47821fm enumC47821fm, String str, String str2, d73 d73Var, String str3) {
        this.authStepIdentifier = enumC47821fm;
        this.authStepVariant = str;
        this.cmsToken = str2;
        this.flowScenario = d73Var;
        this.redirectURL = str3;
    }

    /* renamed from: a, reason: from getter */
    public final EnumC47821fm getAuthStepIdentifier() {
        return this.authStepIdentifier;
    }

    /* renamed from: b, reason: from getter */
    public final String getAuthStepVariant() {
        return this.authStepVariant;
    }

    /* renamed from: c, reason: from getter */
    public final String getCmsToken() {
        return this.cmsToken;
    }

    /* renamed from: d, reason: from getter */
    public final d73 getFlowScenario() {
        return this.flowScenario;
    }

    /* renamed from: e, reason: from getter */
    public final String getRedirectURL() {
        return this.redirectURL;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityRedirectionContext)) {
            return false;
        }
        IdentityRedirectionContext identityRedirectionContext = (IdentityRedirectionContext) other;
        return this.authStepIdentifier == identityRedirectionContext.authStepIdentifier && Intrinsics.m123810e(this.authStepVariant, identityRedirectionContext.authStepVariant) && Intrinsics.m123810e(this.cmsToken, identityRedirectionContext.cmsToken) && this.flowScenario == identityRedirectionContext.flowScenario && Intrinsics.m123810e(this.redirectURL, identityRedirectionContext.redirectURL);
    }

    public int hashCode() {
        EnumC47821fm enumC47821fm = this.authStepIdentifier;
        int iHashCode = (enumC47821fm == null ? 0 : enumC47821fm.hashCode()) * 31;
        String str = this.authStepVariant;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cmsToken;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        d73 d73Var = this.flowScenario;
        int iHashCode4 = (iHashCode3 + (d73Var == null ? 0 : d73Var.hashCode())) * 31;
        String str3 = this.redirectURL;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityRedirectionContext(authStepIdentifier=" + this.authStepIdentifier + ", authStepVariant=" + this.authStepVariant + ", cmsToken=" + this.cmsToken + ", flowScenario=" + this.flowScenario + ", redirectURL=" + this.redirectURL + ")";
    }
}

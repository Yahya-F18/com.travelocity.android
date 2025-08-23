package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityAddPhoneVerifyOTPSubmitRequestInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmd0/ui1;", "", "", "Lmd0/yh1;", "atoInputs", "", "oneTimePasscode", "Lma/w0;", "verifyOTPContext", "<init>", "(Ljava/util/List;Ljava/lang/String;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ui1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class IdentityAddPhoneVerifyOTPSubmitRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<IdentityAccountTakeOverInput> atoInputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String oneTimePasscode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> verifyOTPContext;

    public IdentityAddPhoneVerifyOTPSubmitRequestInput(@NotNull List<IdentityAccountTakeOverInput> atoInputs, @NotNull String oneTimePasscode, @NotNull AbstractC46506w0<String> verifyOTPContext) {
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        Intrinsics.checkNotNullParameter(oneTimePasscode, "oneTimePasscode");
        Intrinsics.checkNotNullParameter(verifyOTPContext, "verifyOTPContext");
        this.atoInputs = atoInputs;
        this.oneTimePasscode = oneTimePasscode;
        this.verifyOTPContext = verifyOTPContext;
    }

    @NotNull
    /* renamed from: a */
    public final List<IdentityAccountTakeOverInput> m159168a() {
        return this.atoInputs;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getOneTimePasscode() {
        return this.oneTimePasscode;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m159170c() {
        return this.verifyOTPContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAddPhoneVerifyOTPSubmitRequestInput)) {
            return false;
        }
        IdentityAddPhoneVerifyOTPSubmitRequestInput identityAddPhoneVerifyOTPSubmitRequestInput = (IdentityAddPhoneVerifyOTPSubmitRequestInput) other;
        return Intrinsics.m123810e(this.atoInputs, identityAddPhoneVerifyOTPSubmitRequestInput.atoInputs) && Intrinsics.m123810e(this.oneTimePasscode, identityAddPhoneVerifyOTPSubmitRequestInput.oneTimePasscode) && Intrinsics.m123810e(this.verifyOTPContext, identityAddPhoneVerifyOTPSubmitRequestInput.verifyOTPContext);
    }

    public int hashCode() {
        return (((this.atoInputs.hashCode() * 31) + this.oneTimePasscode.hashCode()) * 31) + this.verifyOTPContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityAddPhoneVerifyOTPSubmitRequestInput(atoInputs=" + this.atoInputs + ", oneTimePasscode=" + this.oneTimePasscode + ", verifyOTPContext=" + this.verifyOTPContext + ")";
    }
}

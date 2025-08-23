package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityAddPhoneResendOTPSubmitRequestInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lmd0/li1;", "", "", "Lmd0/yh1;", "atoInputs", "Lma/w0;", "", "resendOTPContext", "<init>", "(Ljava/util/List;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lma/w0;", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.li1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class IdentityAddPhoneResendOTPSubmitRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<IdentityAccountTakeOverInput> atoInputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> resendOTPContext;

    public IdentityAddPhoneResendOTPSubmitRequestInput(@NotNull List<IdentityAccountTakeOverInput> atoInputs, @NotNull AbstractC46506w0<String> resendOTPContext) {
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        Intrinsics.checkNotNullParameter(resendOTPContext, "resendOTPContext");
        this.atoInputs = atoInputs;
        this.resendOTPContext = resendOTPContext;
    }

    @NotNull
    /* renamed from: a */
    public final List<IdentityAccountTakeOverInput> m153286a() {
        return this.atoInputs;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m153287b() {
        return this.resendOTPContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAddPhoneResendOTPSubmitRequestInput)) {
            return false;
        }
        IdentityAddPhoneResendOTPSubmitRequestInput identityAddPhoneResendOTPSubmitRequestInput = (IdentityAddPhoneResendOTPSubmitRequestInput) other;
        return Intrinsics.m123810e(this.atoInputs, identityAddPhoneResendOTPSubmitRequestInput.atoInputs) && Intrinsics.m123810e(this.resendOTPContext, identityAddPhoneResendOTPSubmitRequestInput.resendOTPContext);
    }

    public int hashCode() {
        return (this.atoInputs.hashCode() * 31) + this.resendOTPContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityAddPhoneResendOTPSubmitRequestInput(atoInputs=" + this.atoInputs + ", resendOTPContext=" + this.resendOTPContext + ")";
    }
}

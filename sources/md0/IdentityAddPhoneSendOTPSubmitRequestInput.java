package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityAddPhoneSendOTPSubmitRequestInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmd0/pi1;", "", "", "Lmd0/yh1;", "atoInputs", "", "phoneNumber", "Lma/w0;", "sendOTPContext", "<init>", "(Ljava/util/List;Ljava/lang/String;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.pi1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class IdentityAddPhoneSendOTPSubmitRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<IdentityAccountTakeOverInput> atoInputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String phoneNumber;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> sendOTPContext;

    public IdentityAddPhoneSendOTPSubmitRequestInput(@NotNull List<IdentityAccountTakeOverInput> atoInputs, @NotNull String phoneNumber, @NotNull AbstractC46506w0<String> sendOTPContext) {
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(sendOTPContext, "sendOTPContext");
        this.atoInputs = atoInputs;
        this.phoneNumber = phoneNumber;
        this.sendOTPContext = sendOTPContext;
    }

    @NotNull
    /* renamed from: a */
    public final List<IdentityAccountTakeOverInput> m155658a() {
        return this.atoInputs;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m155660c() {
        return this.sendOTPContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAddPhoneSendOTPSubmitRequestInput)) {
            return false;
        }
        IdentityAddPhoneSendOTPSubmitRequestInput identityAddPhoneSendOTPSubmitRequestInput = (IdentityAddPhoneSendOTPSubmitRequestInput) other;
        return Intrinsics.m123810e(this.atoInputs, identityAddPhoneSendOTPSubmitRequestInput.atoInputs) && Intrinsics.m123810e(this.phoneNumber, identityAddPhoneSendOTPSubmitRequestInput.phoneNumber) && Intrinsics.m123810e(this.sendOTPContext, identityAddPhoneSendOTPSubmitRequestInput.sendOTPContext);
    }

    public int hashCode() {
        return (((this.atoInputs.hashCode() * 31) + this.phoneNumber.hashCode()) * 31) + this.sendOTPContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityAddPhoneSendOTPSubmitRequestInput(atoInputs=" + this.atoInputs + ", phoneNumber=" + this.phoneNumber + ", sendOTPContext=" + this.sendOTPContext + ")";
    }
}

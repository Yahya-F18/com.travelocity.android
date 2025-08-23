package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnDevicePasswordStorageRequestInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\f¨\u0006\u001a"}, m122960d2 = {"Lmd0/nh2;", "", "Lma/w0;", "", "Lmd0/yh1;", "atoInputs", "", "emailInput", "password", "<init>", "(Lma/w0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.nh2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class OnDevicePasswordStorageRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<IdentityAccountTakeOverInput>> atoInputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String emailInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String password;

    /* JADX WARN: Multi-variable type inference failed */
    public OnDevicePasswordStorageRequestInput(@NotNull AbstractC46506w0<? extends List<IdentityAccountTakeOverInput>> atoInputs, @NotNull String emailInput, @NotNull String password) {
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        Intrinsics.checkNotNullParameter(emailInput, "emailInput");
        Intrinsics.checkNotNullParameter(password, "password");
        this.atoInputs = atoInputs;
        this.emailInput = emailInput;
        this.password = password;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<IdentityAccountTakeOverInput>> m154418a() {
        return this.atoInputs;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEmailInput() {
        return this.emailInput;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnDevicePasswordStorageRequestInput)) {
            return false;
        }
        OnDevicePasswordStorageRequestInput onDevicePasswordStorageRequestInput = (OnDevicePasswordStorageRequestInput) other;
        return Intrinsics.m123810e(this.atoInputs, onDevicePasswordStorageRequestInput.atoInputs) && Intrinsics.m123810e(this.emailInput, onDevicePasswordStorageRequestInput.emailInput) && Intrinsics.m123810e(this.password, onDevicePasswordStorageRequestInput.password);
    }

    public int hashCode() {
        return (((this.atoInputs.hashCode() * 31) + this.emailInput.hashCode()) * 31) + this.password.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnDevicePasswordStorageRequestInput(atoInputs=" + this.atoInputs + ", emailInput=" + this.emailInput + ", password=" + this.password + ")";
    }
}

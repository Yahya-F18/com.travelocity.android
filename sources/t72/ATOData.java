package t72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.identity.atos.ATOError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.IdentityAccountTakeOverInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ATOData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lt72/b;", "", "Lmd0/yh1;", "atoInput", "Lcom/eg/shareduicomponents/identity/atos/ATOError;", "error", "<init>", "(Lmd0/yh1;Lcom/eg/shareduicomponents/identity/atos/ATOError;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/yh1;", "()Lmd0/yh1;", "b", "Lcom/eg/shareduicomponents/identity/atos/ATOError;", "()Lcom/eg/shareduicomponents/identity/atos/ATOError;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t72.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ATOData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final IdentityAccountTakeOverInput atoInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ATOError error;

    /* JADX WARN: Multi-variable type inference failed */
    public ATOData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final IdentityAccountTakeOverInput getAtoInput() {
        return this.atoInput;
    }

    /* renamed from: b, reason: from getter */
    public final ATOError getError() {
        return this.error;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ATOData)) {
            return false;
        }
        ATOData aTOData = (ATOData) other;
        return Intrinsics.m123810e(this.atoInput, aTOData.atoInput) && Intrinsics.m123810e(this.error, aTOData.error);
    }

    public int hashCode() {
        IdentityAccountTakeOverInput identityAccountTakeOverInput = this.atoInput;
        int iHashCode = (identityAccountTakeOverInput == null ? 0 : identityAccountTakeOverInput.hashCode()) * 31;
        ATOError aTOError = this.error;
        return iHashCode + (aTOError != null ? aTOError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ATOData(atoInput=" + this.atoInput + ", error=" + this.error + ")";
    }

    public ATOData(IdentityAccountTakeOverInput identityAccountTakeOverInput, ATOError aTOError) {
        this.atoInput = identityAccountTakeOverInput;
        this.error = aTOError;
    }

    public /* synthetic */ ATOData(IdentityAccountTakeOverInput identityAccountTakeOverInput, ATOError aTOError, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : identityAccountTakeOverInput, (i14 & 2) != 0 ? null : aTOError);
    }
}

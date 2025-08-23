package gt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.aa0;
import org.jetbrains.annotations.NotNull;

/* compiled from: RemoteValidationData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lgt1/a;", "", "", "inputFieldId", "Lmd0/aa0;", "remoteValidationType", "value", "<init>", "(Ljava/lang/String;Lmd0/aa0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/aa0;", "()Lmd0/aa0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gt1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class RemoteValidationData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String inputFieldId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final aa0 remoteValidationType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    public RemoteValidationData(@NotNull String inputFieldId, aa0 aa0Var, @NotNull String value) {
        Intrinsics.checkNotNullParameter(inputFieldId, "inputFieldId");
        Intrinsics.checkNotNullParameter(value, "value");
        this.inputFieldId = inputFieldId;
        this.remoteValidationType = aa0Var;
        this.value = value;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getInputFieldId() {
        return this.inputFieldId;
    }

    /* renamed from: b, reason: from getter */
    public final aa0 getRemoteValidationType() {
        return this.remoteValidationType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteValidationData)) {
            return false;
        }
        RemoteValidationData remoteValidationData = (RemoteValidationData) other;
        return Intrinsics.m123810e(this.inputFieldId, remoteValidationData.inputFieldId) && this.remoteValidationType == remoteValidationData.remoteValidationType && Intrinsics.m123810e(this.value, remoteValidationData.value);
    }

    public int hashCode() {
        int iHashCode = this.inputFieldId.hashCode() * 31;
        aa0 aa0Var = this.remoteValidationType;
        return ((iHashCode + (aa0Var == null ? 0 : aa0Var.hashCode())) * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "RemoteValidationData(inputFieldId=" + this.inputFieldId + ", remoteValidationType=" + this.remoteValidationType + ", value=" + this.value + ")";
    }
}

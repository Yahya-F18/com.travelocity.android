package qc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.nr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingTravelerValidationData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lqc2/b;", "", "", "showValidationError", "", "errorMessage", "Lmd0/nr0;", "validationType", "<init>", "(ZLjava/lang/String;Lmd0/nr0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/nr0;", "()Lmd0/nr0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qc2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingTravelerValidationData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean showValidationError;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final nr0 validationType;

    public LodgingTravelerValidationData() {
        this(false, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getShowValidationError() {
        return this.showValidationError;
    }

    /* renamed from: c, reason: from getter */
    public final nr0 getValidationType() {
        return this.validationType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingTravelerValidationData)) {
            return false;
        }
        LodgingTravelerValidationData lodgingTravelerValidationData = (LodgingTravelerValidationData) other;
        return this.showValidationError == lodgingTravelerValidationData.showValidationError && Intrinsics.m123810e(this.errorMessage, lodgingTravelerValidationData.errorMessage) && this.validationType == lodgingTravelerValidationData.validationType;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.showValidationError) * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        nr0 nr0Var = this.validationType;
        return iHashCode2 + (nr0Var != null ? nr0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingTravelerValidationData(showValidationError=" + this.showValidationError + ", errorMessage=" + this.errorMessage + ", validationType=" + this.validationType + ")";
    }

    public LodgingTravelerValidationData(boolean z14, String str, nr0 nr0Var) {
        this.showValidationError = z14;
        this.errorMessage = str;
        this.validationType = nr0Var;
    }

    public /* synthetic */ LodgingTravelerValidationData(boolean z14, String str, nr0 nr0Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? "" : str, (i14 & 4) != 0 ? null : nr0Var);
    }
}

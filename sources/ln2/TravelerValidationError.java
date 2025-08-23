package ln2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.nr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerValidationError.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0019\u0010\u001aR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lln2/c;", "", "", "showValidationError", "", "errorMessage", "Lmd0/nr0;", "validationType", "<init>", "(ZLjava/lang/String;Lmd0/nr0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "setShowValidationError", "(Z)V", "Ljava/lang/String;", "setErrorMessage", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/nr0;", "getValidationType", "()Lmd0/nr0;", "setValidationType", "(Lmd0/nr0;)V", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ln2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TravelerValidationError {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public boolean showValidationError;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public String errorMessage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public nr0 validationType;

    public TravelerValidationError() {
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

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerValidationError)) {
            return false;
        }
        TravelerValidationError travelerValidationError = (TravelerValidationError) other;
        return this.showValidationError == travelerValidationError.showValidationError && Intrinsics.m123810e(this.errorMessage, travelerValidationError.errorMessage) && this.validationType == travelerValidationError.validationType;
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
        return "TravelerValidationError(showValidationError=" + this.showValidationError + ", errorMessage=" + this.errorMessage + ", validationType=" + this.validationType + ")";
    }

    public TravelerValidationError(boolean z14, String str, nr0 nr0Var) {
        this.showValidationError = z14;
        this.errorMessage = str;
        this.validationType = nr0Var;
    }

    public /* synthetic */ TravelerValidationError(boolean z14, String str, nr0 nr0Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? "" : str, (i14 & 4) != 0 ? null : nr0Var);
    }
}

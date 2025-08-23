package b82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: GenericErrorProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\f¨\u0006\u0015"}, m122960d2 = {"Lb82/q;", "", "", "isGenericError", "", "retryCount", "<init>", "(ZI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "I", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.q, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class GenericError {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isGenericError;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int retryCount;

    /* JADX WARN: Multi-variable type inference failed */
    public GenericError() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getRetryCount() {
        return this.retryCount;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsGenericError() {
        return this.isGenericError;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenericError)) {
            return false;
        }
        GenericError genericError = (GenericError) other;
        return this.isGenericError == genericError.isGenericError && this.retryCount == genericError.retryCount;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isGenericError) * 31) + Integer.hashCode(this.retryCount);
    }

    @NotNull
    public String toString() {
        return "GenericError(isGenericError=" + this.isGenericError + ", retryCount=" + this.retryCount + ")";
    }

    public GenericError(boolean z14, int i14) {
        this.isGenericError = z14;
        this.retryCount = i14;
    }

    public /* synthetic */ GenericError(boolean z14, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? false : z14, (i15 & 2) != 0 ? 0 : i14);
    }
}

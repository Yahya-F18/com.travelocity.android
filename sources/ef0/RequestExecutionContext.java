package ef0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RequestExecutionContext.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lef0/b;", "", "", "attemptNumber", "previousResponseCode", "<init>", "(ILjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ef0.b, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class RequestExecutionContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int attemptNumber;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer previousResponseCode;

    /* JADX WARN: Multi-variable type inference failed */
    public RequestExecutionContext() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final int getAttemptNumber() {
        return this.attemptNumber;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getPreviousResponseCode() {
        return this.previousResponseCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestExecutionContext)) {
            return false;
        }
        RequestExecutionContext requestExecutionContext = (RequestExecutionContext) other;
        return this.attemptNumber == requestExecutionContext.attemptNumber && Intrinsics.m123810e(this.previousResponseCode, requestExecutionContext.previousResponseCode);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.attemptNumber) * 31;
        Integer num = this.previousResponseCode;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "RequestExecutionContext(attemptNumber=" + this.attemptNumber + ", previousResponseCode=" + this.previousResponseCode + ")";
    }

    public RequestExecutionContext(int i14, Integer num) {
        this.attemptNumber = i14;
        this.previousResponseCode = num;
    }

    public /* synthetic */ RequestExecutionContext(int i14, Integer num, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14, (i15 & 2) != 0 ? null : num);
    }
}

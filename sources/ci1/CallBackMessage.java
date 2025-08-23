package ci1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXOfferComponentResult.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lci1/d;", "", "", "failure", "success", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CallBackMessage {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String failure;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String success;

    public CallBackMessage(String str, String str2) {
        this.failure = str;
        this.success = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getFailure() {
        return this.failure;
    }

    /* renamed from: b, reason: from getter */
    public final String getSuccess() {
        return this.success;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallBackMessage)) {
            return false;
        }
        CallBackMessage callBackMessage = (CallBackMessage) other;
        return Intrinsics.m123810e(this.failure, callBackMessage.failure) && Intrinsics.m123810e(this.success, callBackMessage.success);
    }

    public int hashCode() {
        String str = this.failure;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.success;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CallBackMessage(failure=" + this.failure + ", success=" + this.success + ")";
    }
}

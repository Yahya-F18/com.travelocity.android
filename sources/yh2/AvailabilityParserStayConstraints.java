package yh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: AvailabilityParserTypes.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lyh2/e;", "", "", "minStay", "maxStay", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "d", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh2.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AvailabilityParserStayConstraints {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int minStay;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int maxStay;

    /* JADX WARN: Illegal instructions before constructor call */
    public AvailabilityParserStayConstraints() {
        int i14 = 0;
        this(i14, i14, 3, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getMaxStay() {
        return this.maxStay;
    }

    /* renamed from: b, reason: from getter */
    public final int getMinStay() {
        return this.minStay;
    }

    /* renamed from: c */
    public final void m268466c(int i14) {
        this.maxStay = i14;
    }

    /* renamed from: d */
    public final void m268467d(int i14) {
        this.minStay = i14;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityParserStayConstraints)) {
            return false;
        }
        AvailabilityParserStayConstraints availabilityParserStayConstraints = (AvailabilityParserStayConstraints) other;
        return this.minStay == availabilityParserStayConstraints.minStay && this.maxStay == availabilityParserStayConstraints.maxStay;
    }

    public int hashCode() {
        return (Integer.hashCode(this.minStay) * 31) + Integer.hashCode(this.maxStay);
    }

    @NotNull
    public String toString() {
        return "AvailabilityParserStayConstraints(minStay=" + this.minStay + ", maxStay=" + this.maxStay + ")";
    }

    public AvailabilityParserStayConstraints(int i14, int i15) {
        this.minStay = i14;
        this.maxStay = i15;
    }

    public /* synthetic */ AvailabilityParserStayConstraints(int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 0 : i14, (i16 & 2) != 0 ? 0 : i15);
    }
}

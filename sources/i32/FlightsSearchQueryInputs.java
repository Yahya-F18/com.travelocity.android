package i32;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchQueryInputs.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li32/d;", "", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "testCount", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "setTestCount", "(I)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i32.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsSearchQueryInputs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int legNumber;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int testCount;

    /* JADX WARN: Illegal instructions before constructor call */
    public FlightsSearchQueryInputs() {
        int i14 = 0;
        this(i14, i14, 3, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getLegNumber() {
        return this.legNumber;
    }

    /* renamed from: b, reason: from getter */
    public final int getTestCount() {
        return this.testCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSearchQueryInputs)) {
            return false;
        }
        FlightsSearchQueryInputs flightsSearchQueryInputs = (FlightsSearchQueryInputs) other;
        return this.legNumber == flightsSearchQueryInputs.legNumber && this.testCount == flightsSearchQueryInputs.testCount;
    }

    public int hashCode() {
        return (Integer.hashCode(this.legNumber) * 31) + Integer.hashCode(this.testCount);
    }

    @NotNull
    public String toString() {
        return "FlightsSearchQueryInputs(legNumber=" + this.legNumber + ", testCount=" + this.testCount + ")";
    }

    public FlightsSearchQueryInputs(int i14, int i15) {
        this.legNumber = i14;
        this.testCount = i15;
    }

    public /* synthetic */ FlightsSearchQueryInputs(int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 0 : i14, (i16 & 2) != 0 ? 0 : i15);
    }
}

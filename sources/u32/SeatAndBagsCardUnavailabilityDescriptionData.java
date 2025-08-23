package u32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatAndBagsUnavailabilityCardData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lu32/a;", "", "", "heading", "headingAccessibility", "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getHeadingAccessibility", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u32.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatAndBagsCardUnavailabilityDescriptionData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String headingAccessibility;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> description;

    public SeatAndBagsCardUnavailabilityDescriptionData(String str, String str2, @NotNull List<String> description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.heading = str;
        this.headingAccessibility = str2;
        this.description = description;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m235023a() {
        return this.description;
    }

    /* renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatAndBagsCardUnavailabilityDescriptionData)) {
            return false;
        }
        SeatAndBagsCardUnavailabilityDescriptionData seatAndBagsCardUnavailabilityDescriptionData = (SeatAndBagsCardUnavailabilityDescriptionData) other;
        return Intrinsics.m123810e(this.heading, seatAndBagsCardUnavailabilityDescriptionData.heading) && Intrinsics.m123810e(this.headingAccessibility, seatAndBagsCardUnavailabilityDescriptionData.headingAccessibility) && Intrinsics.m123810e(this.description, seatAndBagsCardUnavailabilityDescriptionData.description);
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headingAccessibility;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.description.hashCode();
    }

    @NotNull
    public String toString() {
        return "SeatAndBagsCardUnavailabilityDescriptionData(heading=" + this.heading + ", headingAccessibility=" + this.headingAccessibility + ", description=" + this.description + ")";
    }
}

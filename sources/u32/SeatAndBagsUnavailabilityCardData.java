package u32;

import a42.FlightsBagSizeAndWeightLimitSheetData;
import a42.FlightsBagsSizeAndWeightInfoLink;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatAndBagsUnavailabilityCardData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010#¨\u0006$"}, m122960d2 = {"Lu32/b;", "", "", "heading", "headingAccessibility", "", "Lu32/a;", "flightsCategorizedList", "La42/b;", "sizeAndWeightLimitLink", "La42/a;", "sizeAndWeightLimitSheetData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;La42/b;La42/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getHeadingAccessibility", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "La42/b;", "()La42/b;", "e", "La42/a;", "()La42/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u32.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatAndBagsUnavailabilityCardData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String headingAccessibility;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SeatAndBagsCardUnavailabilityDescriptionData> flightsCategorizedList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsBagsSizeAndWeightInfoLink sizeAndWeightLimitLink;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsBagSizeAndWeightLimitSheetData sizeAndWeightLimitSheetData;

    public SeatAndBagsUnavailabilityCardData(@NotNull String heading, @NotNull String headingAccessibility, @NotNull List<SeatAndBagsCardUnavailabilityDescriptionData> flightsCategorizedList, FlightsBagsSizeAndWeightInfoLink flightsBagsSizeAndWeightInfoLink, FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(headingAccessibility, "headingAccessibility");
        Intrinsics.checkNotNullParameter(flightsCategorizedList, "flightsCategorizedList");
        this.heading = heading;
        this.headingAccessibility = headingAccessibility;
        this.flightsCategorizedList = flightsCategorizedList;
        this.sizeAndWeightLimitLink = flightsBagsSizeAndWeightInfoLink;
        this.sizeAndWeightLimitSheetData = flightsBagSizeAndWeightLimitSheetData;
    }

    @NotNull
    /* renamed from: a */
    public final List<SeatAndBagsCardUnavailabilityDescriptionData> m235025a() {
        return this.flightsCategorizedList;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsBagsSizeAndWeightInfoLink getSizeAndWeightLimitLink() {
        return this.sizeAndWeightLimitLink;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsBagSizeAndWeightLimitSheetData getSizeAndWeightLimitSheetData() {
        return this.sizeAndWeightLimitSheetData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatAndBagsUnavailabilityCardData)) {
            return false;
        }
        SeatAndBagsUnavailabilityCardData seatAndBagsUnavailabilityCardData = (SeatAndBagsUnavailabilityCardData) other;
        return Intrinsics.m123810e(this.heading, seatAndBagsUnavailabilityCardData.heading) && Intrinsics.m123810e(this.headingAccessibility, seatAndBagsUnavailabilityCardData.headingAccessibility) && Intrinsics.m123810e(this.flightsCategorizedList, seatAndBagsUnavailabilityCardData.flightsCategorizedList) && Intrinsics.m123810e(this.sizeAndWeightLimitLink, seatAndBagsUnavailabilityCardData.sizeAndWeightLimitLink) && Intrinsics.m123810e(this.sizeAndWeightLimitSheetData, seatAndBagsUnavailabilityCardData.sizeAndWeightLimitSheetData);
    }

    public int hashCode() {
        int iHashCode = ((((this.heading.hashCode() * 31) + this.headingAccessibility.hashCode()) * 31) + this.flightsCategorizedList.hashCode()) * 31;
        FlightsBagsSizeAndWeightInfoLink flightsBagsSizeAndWeightInfoLink = this.sizeAndWeightLimitLink;
        int iHashCode2 = (iHashCode + (flightsBagsSizeAndWeightInfoLink == null ? 0 : flightsBagsSizeAndWeightInfoLink.hashCode())) * 31;
        FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData = this.sizeAndWeightLimitSheetData;
        return iHashCode2 + (flightsBagSizeAndWeightLimitSheetData != null ? flightsBagSizeAndWeightLimitSheetData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SeatAndBagsUnavailabilityCardData(heading=" + this.heading + ", headingAccessibility=" + this.headingAccessibility + ", flightsCategorizedList=" + this.flightsCategorizedList + ", sizeAndWeightLimitLink=" + this.sizeAndWeightLimitLink + ", sizeAndWeightLimitSheetData=" + this.sizeAndWeightLimitSheetData + ")";
    }
}

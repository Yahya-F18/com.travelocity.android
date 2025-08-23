package cd2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vl3;
import org.jetbrains.annotations.NotNull;
import z20.SponsoredContentPlacement;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b\u001d\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b\u001a\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006&"}, m122960d2 = {"Lcd2/c;", "", "", "adults", "", "destination", "kids", "Lz20/w2$b;", "dateStart", "Lz20/w2$a;", "dateEnd", "Lmd0/vl3;", "locationResolver", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lz20/w2$b;Lz20/w2$a;Lmd0/vl3;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lz20/w2$b;", "()Lz20/w2$b;", "Lz20/w2$a;", "()Lz20/w2$a;", PhoneLaunchActivity.TAG, "Lmd0/vl3;", "()Lmd0/vl3;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class BrandResultListingLodgingAdTarget {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Integer adults;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String destination;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer kids;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SponsoredContentPlacement.DateStart dateStart;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SponsoredContentPlacement.DateEnd dateEnd;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final vl3 locationResolver;

    public BrandResultListingLodgingAdTarget(Integer num, String str, Integer num2, SponsoredContentPlacement.DateStart dateStart, SponsoredContentPlacement.DateEnd dateEnd, vl3 vl3Var) {
        this.adults = num;
        this.destination = str;
        this.kids = num2;
        this.dateStart = dateStart;
        this.dateEnd = dateEnd;
        this.locationResolver = vl3Var;
    }

    /* renamed from: a, reason: from getter */
    public final Integer getAdults() {
        return this.adults;
    }

    /* renamed from: b, reason: from getter */
    public final SponsoredContentPlacement.DateEnd getDateEnd() {
        return this.dateEnd;
    }

    /* renamed from: c, reason: from getter */
    public final SponsoredContentPlacement.DateStart getDateStart() {
        return this.dateStart;
    }

    /* renamed from: d, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    /* renamed from: e, reason: from getter */
    public final Integer getKids() {
        return this.kids;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrandResultListingLodgingAdTarget)) {
            return false;
        }
        BrandResultListingLodgingAdTarget brandResultListingLodgingAdTarget = (BrandResultListingLodgingAdTarget) other;
        return Intrinsics.m123810e(this.adults, brandResultListingLodgingAdTarget.adults) && Intrinsics.m123810e(this.destination, brandResultListingLodgingAdTarget.destination) && Intrinsics.m123810e(this.kids, brandResultListingLodgingAdTarget.kids) && Intrinsics.m123810e(this.dateStart, brandResultListingLodgingAdTarget.dateStart) && Intrinsics.m123810e(this.dateEnd, brandResultListingLodgingAdTarget.dateEnd) && this.locationResolver == brandResultListingLodgingAdTarget.locationResolver;
    }

    /* renamed from: f, reason: from getter */
    public final vl3 getLocationResolver() {
        return this.locationResolver;
    }

    public int hashCode() {
        Integer num = this.adults;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.destination;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.kids;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        SponsoredContentPlacement.DateStart dateStart = this.dateStart;
        int iHashCode4 = (iHashCode3 + (dateStart == null ? 0 : dateStart.hashCode())) * 31;
        SponsoredContentPlacement.DateEnd dateEnd = this.dateEnd;
        int iHashCode5 = (iHashCode4 + (dateEnd == null ? 0 : dateEnd.hashCode())) * 31;
        vl3 vl3Var = this.locationResolver;
        return iHashCode5 + (vl3Var != null ? vl3Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BrandResultListingLodgingAdTarget(adults=" + this.adults + ", destination=" + this.destination + ", kids=" + this.kids + ", dateStart=" + this.dateStart + ", dateEnd=" + this.dateEnd + ", locationResolver=" + this.locationResolver + ")";
    }
}

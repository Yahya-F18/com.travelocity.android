package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationCriteriaInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010\u0010R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a¨\u0006 "}, m122960d2 = {"Lmd0/g83;", "", "Lma/w0;", "", "isDestination", "isGroundTransfersAirport", "Lmd0/m50;", "lastSearchLatLong", "", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/zl2;", "pageLocation", "searchTerm", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "e", "()Lma/w0;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.g83, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class SearchLocationCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isDestination;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isGroundTransfersAirport;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CoordinatesInput> lastSearchLatLong;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lineOfBusiness;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<zl2> pageLocation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> searchTerm;

    /* JADX WARN: Multi-variable type inference failed */
    public SearchLocationCriteriaInput(@NotNull AbstractC46506w0<Boolean> isDestination, @NotNull AbstractC46506w0<Boolean> isGroundTransfersAirport, @NotNull AbstractC46506w0<CoordinatesInput> lastSearchLatLong, @NotNull String lineOfBusiness, @NotNull AbstractC46506w0<? extends zl2> pageLocation, @NotNull AbstractC46506w0<String> searchTerm) {
        Intrinsics.checkNotNullParameter(isDestination, "isDestination");
        Intrinsics.checkNotNullParameter(isGroundTransfersAirport, "isGroundTransfersAirport");
        Intrinsics.checkNotNullParameter(lastSearchLatLong, "lastSearchLatLong");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        this.isDestination = isDestination;
        this.isGroundTransfersAirport = isGroundTransfersAirport;
        this.lastSearchLatLong = lastSearchLatLong;
        this.lineOfBusiness = lineOfBusiness;
        this.pageLocation = pageLocation;
        this.searchTerm = searchTerm;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<CoordinatesInput> m150393a() {
        return this.lastSearchLatLong;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<zl2> m150395c() {
        return this.pageLocation;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m150396d() {
        return this.searchTerm;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<Boolean> m150397e() {
        return this.isDestination;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationCriteriaInput)) {
            return false;
        }
        SearchLocationCriteriaInput searchLocationCriteriaInput = (SearchLocationCriteriaInput) other;
        return Intrinsics.m123810e(this.isDestination, searchLocationCriteriaInput.isDestination) && Intrinsics.m123810e(this.isGroundTransfersAirport, searchLocationCriteriaInput.isGroundTransfersAirport) && Intrinsics.m123810e(this.lastSearchLatLong, searchLocationCriteriaInput.lastSearchLatLong) && Intrinsics.m123810e(this.lineOfBusiness, searchLocationCriteriaInput.lineOfBusiness) && Intrinsics.m123810e(this.pageLocation, searchLocationCriteriaInput.pageLocation) && Intrinsics.m123810e(this.searchTerm, searchLocationCriteriaInput.searchTerm);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<Boolean> m150398f() {
        return this.isGroundTransfersAirport;
    }

    public int hashCode() {
        return (((((((((this.isDestination.hashCode() * 31) + this.isGroundTransfersAirport.hashCode()) * 31) + this.lastSearchLatLong.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + this.pageLocation.hashCode()) * 31) + this.searchTerm.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchLocationCriteriaInput(isDestination=" + this.isDestination + ", isGroundTransfersAirport=" + this.isGroundTransfersAirport + ", lastSearchLatLong=" + this.lastSearchLatLong + ", lineOfBusiness=" + this.lineOfBusiness + ", pageLocation=" + this.pageLocation + ", searchTerm=" + this.searchTerm + ")";
    }
}

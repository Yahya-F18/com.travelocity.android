package mk2;

import c52.FlightDetailsLinkData;
import c52.FlightDetailsSheetData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsCardData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmk2/b;", "Ljava/io/Serializable;", "Lc52/a;", "link", "Lc52/b;", "flightDetailsSheetData", "<init>", "(Lc52/a;Lc52/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lc52/a;", "b", "()Lc52/a;", "e", "Lc52/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lc52/b;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FlightDetailsSectionData implements Serializable {

    /* renamed from: f */
    public static final int f209828f = FlightDetailsSheetData.f38806d | FlightDetailsLinkData.f38803c;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightDetailsLinkData link;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightDetailsSheetData flightDetailsSheetData;

    public FlightDetailsSectionData(@NotNull FlightDetailsLinkData link, FlightDetailsSheetData flightDetailsSheetData) {
        Intrinsics.checkNotNullParameter(link, "link");
        this.link = link;
        this.flightDetailsSheetData = flightDetailsSheetData;
    }

    /* renamed from: a, reason: from getter */
    public final FlightDetailsSheetData getFlightDetailsSheetData() {
        return this.flightDetailsSheetData;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightDetailsLinkData getLink() {
        return this.link;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDetailsSectionData)) {
            return false;
        }
        FlightDetailsSectionData flightDetailsSectionData = (FlightDetailsSectionData) other;
        return Intrinsics.m123810e(this.link, flightDetailsSectionData.link) && Intrinsics.m123810e(this.flightDetailsSheetData, flightDetailsSectionData.flightDetailsSheetData);
    }

    public int hashCode() {
        int iHashCode = this.link.hashCode() * 31;
        FlightDetailsSheetData flightDetailsSheetData = this.flightDetailsSheetData;
        return iHashCode + (flightDetailsSheetData == null ? 0 : flightDetailsSheetData.hashCode());
    }

    @NotNull
    public String toString() {
        return "FlightDetailsSectionData(link=" + this.link + ", flightDetailsSheetData=" + this.flightDetailsSheetData + ")";
    }
}

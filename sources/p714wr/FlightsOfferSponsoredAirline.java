package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsOfferSponsoredAirline.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0003 \u001d(BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b\u001e\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0019\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lwr/gb;", "Lma/m0;", "", "__typename", "airlineName", "Lwr/gb$b;", "airlineImage", "sponsoredHeader", "sponsoredText", "Lwr/gb$c;", "sponsoredBeacons", "Lwr/gb$a;", "adTransparencyTrigger", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lwr/gb$b;Ljava/lang/String;Ljava/lang/String;Lwr/gb$c;Lwr/gb$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lwr/gb$b;", "b", "()Lwr/gb$b;", "h", "i", "Lwr/gb$c;", "()Lwr/gb$c;", "j", "Lwr/gb$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/gb$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.gb, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsOfferSponsoredAirline implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String airlineName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AirlineImage airlineImage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String sponsoredHeader;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String sponsoredText;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final SponsoredBeacons sponsoredBeacons;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final AdTransparencyTrigger adTransparencyTrigger;

    /* compiled from: FlightsOfferSponsoredAirline.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/gb$a;", "", "", "__typename", "Lz20/d;", "adTransparencyTrigger", "<init>", "(Ljava/lang/String;Lz20/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz20/d;", "()Lz20/d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.gb$a, reason: from toString */
    public static final /* data */ class AdTransparencyTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final z20.AdTransparencyTrigger adTransparencyTrigger;

        public AdTransparencyTrigger(@NotNull String __typename, @NotNull z20.AdTransparencyTrigger adTransparencyTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(adTransparencyTrigger, "adTransparencyTrigger");
            this.__typename = __typename;
            this.adTransparencyTrigger = adTransparencyTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final z20.AdTransparencyTrigger getAdTransparencyTrigger() {
            return this.adTransparencyTrigger;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdTransparencyTrigger)) {
                return false;
            }
            AdTransparencyTrigger adTransparencyTrigger = (AdTransparencyTrigger) other;
            return Intrinsics.m123810e(this.__typename, adTransparencyTrigger.__typename) && Intrinsics.m123810e(this.adTransparencyTrigger, adTransparencyTrigger.adTransparencyTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.adTransparencyTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdTransparencyTrigger(__typename=" + this.__typename + ", adTransparencyTrigger=" + this.adTransparencyTrigger + ")";
        }
    }

    /* compiled from: FlightsOfferSponsoredAirline.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwr/gb$b;", "", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.gb$b, reason: from toString */
    public static final /* data */ class AirlineImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        public AirlineImage(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AirlineImage) && Intrinsics.m123810e(this.url, ((AirlineImage) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "AirlineImage(url=" + this.url + ")";
        }
    }

    /* compiled from: FlightsOfferSponsoredAirline.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lwr/gb$c;", "", "", "", "clickBeacons", "renderBeacons", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.gb$c, reason: from toString */
    public static final /* data */ class SponsoredBeacons {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<String> clickBeacons;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> renderBeacons;

        public SponsoredBeacons(List<String> list, List<String> list2) {
            this.clickBeacons = list;
            this.renderBeacons = list2;
        }

        /* renamed from: a */
        public final List<String> m254232a() {
            return this.clickBeacons;
        }

        /* renamed from: b */
        public final List<String> m254233b() {
            return this.renderBeacons;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SponsoredBeacons)) {
                return false;
            }
            SponsoredBeacons sponsoredBeacons = (SponsoredBeacons) other;
            return Intrinsics.m123810e(this.clickBeacons, sponsoredBeacons.clickBeacons) && Intrinsics.m123810e(this.renderBeacons, sponsoredBeacons.renderBeacons);
        }

        public int hashCode() {
            List<String> list = this.clickBeacons;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<String> list2 = this.renderBeacons;
            return iHashCode + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SponsoredBeacons(clickBeacons=" + this.clickBeacons + ", renderBeacons=" + this.renderBeacons + ")";
        }
    }

    public FlightsOfferSponsoredAirline(@NotNull String __typename, String str, AirlineImage airlineImage, String str2, String str3, SponsoredBeacons sponsoredBeacons, AdTransparencyTrigger adTransparencyTrigger) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.airlineName = str;
        this.airlineImage = airlineImage;
        this.sponsoredHeader = str2;
        this.sponsoredText = str3;
        this.sponsoredBeacons = sponsoredBeacons;
        this.adTransparencyTrigger = adTransparencyTrigger;
    }

    /* renamed from: a, reason: from getter */
    public final AdTransparencyTrigger getAdTransparencyTrigger() {
        return this.adTransparencyTrigger;
    }

    /* renamed from: b, reason: from getter */
    public final AirlineImage getAirlineImage() {
        return this.airlineImage;
    }

    /* renamed from: c, reason: from getter */
    public final String getAirlineName() {
        return this.airlineName;
    }

    /* renamed from: d, reason: from getter */
    public final SponsoredBeacons getSponsoredBeacons() {
        return this.sponsoredBeacons;
    }

    /* renamed from: e, reason: from getter */
    public final String getSponsoredHeader() {
        return this.sponsoredHeader;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOfferSponsoredAirline)) {
            return false;
        }
        FlightsOfferSponsoredAirline flightsOfferSponsoredAirline = (FlightsOfferSponsoredAirline) other;
        return Intrinsics.m123810e(this.__typename, flightsOfferSponsoredAirline.__typename) && Intrinsics.m123810e(this.airlineName, flightsOfferSponsoredAirline.airlineName) && Intrinsics.m123810e(this.airlineImage, flightsOfferSponsoredAirline.airlineImage) && Intrinsics.m123810e(this.sponsoredHeader, flightsOfferSponsoredAirline.sponsoredHeader) && Intrinsics.m123810e(this.sponsoredText, flightsOfferSponsoredAirline.sponsoredText) && Intrinsics.m123810e(this.sponsoredBeacons, flightsOfferSponsoredAirline.sponsoredBeacons) && Intrinsics.m123810e(this.adTransparencyTrigger, flightsOfferSponsoredAirline.adTransparencyTrigger);
    }

    /* renamed from: f, reason: from getter */
    public final String getSponsoredText() {
        return this.sponsoredText;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.airlineName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AirlineImage airlineImage = this.airlineImage;
        int iHashCode3 = (iHashCode2 + (airlineImage == null ? 0 : airlineImage.hashCode())) * 31;
        String str2 = this.sponsoredHeader;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sponsoredText;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        SponsoredBeacons sponsoredBeacons = this.sponsoredBeacons;
        int iHashCode6 = (iHashCode5 + (sponsoredBeacons == null ? 0 : sponsoredBeacons.hashCode())) * 31;
        AdTransparencyTrigger adTransparencyTrigger = this.adTransparencyTrigger;
        return iHashCode6 + (adTransparencyTrigger != null ? adTransparencyTrigger.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsOfferSponsoredAirline(__typename=" + this.__typename + ", airlineName=" + this.airlineName + ", airlineImage=" + this.airlineImage + ", sponsoredHeader=" + this.sponsoredHeader + ", sponsoredText=" + this.sponsoredText + ", sponsoredBeacons=" + this.sponsoredBeacons + ", adTransparencyTrigger=" + this.adTransparencyTrigger + ")";
    }
}

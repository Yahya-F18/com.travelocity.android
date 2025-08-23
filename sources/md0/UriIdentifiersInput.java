package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: UriIdentifiersInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b(\u0010'R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b)\u0010'R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b*\u0010'R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b+\u0010'R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b,\u0010'R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b-\u0010'R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b.\u0010'R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b/\u0010'R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b0\u0010'R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b1\u0010'R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b2\u0010'R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b3\u0010&\u001a\u0004\b3\u0010'R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b4\u0010'R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b5\u0010&\u001a\u0004\b5\u0010'R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b6\u0010&\u001a\u0004\b6\u0010'R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b7\u0010&\u001a\u0004\b7\u0010'R\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b8\u0010&\u001a\u0004\b8\u0010'R\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b9\u0010&\u001a\u0004\b9\u0010'R\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b:\u0010&\u001a\u0004\b:\u0010'R\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b;\u0010&\u001a\u0004\b;\u0010'R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b<\u0010&\u001a\u0004\b<\u0010'¨\u0006="}, m122960d2 = {"Lmd0/jz4;", "", "Lma/w0;", "", "accommodationType", PlaceTypes.AIRPORT, "brand", "carClass", "carSupplierLocation", "carrierCode", "company", "cruiseLine", "destination", "discriminator", "feature", "flightRoute", CarConstants.KEY_FUNNEL_LOCATION, Constants.PRODUCT_HOTEL, "id", CarConstants.KEY_LINE_OF_BUSINESS, "lodgingType", "origin", "ship", "starRating", "theme", "url", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.jz4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UriIdentifiersInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> accommodationType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> airport;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> brand;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> carClass;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> carSupplierLocation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> carrierCode;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> company;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> cruiseLine;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> destination;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> discriminator;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> feature;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> flightRoute;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> funnelLocation;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> hotel;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> id;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> lineOfBusiness;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> lodgingType;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> origin;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> ship;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> starRating;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> theme;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> url;

    public UriIdentifiersInput() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m152427a() {
        return this.accommodationType;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m152428b() {
        return this.airport;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m152429c() {
        return this.brand;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m152430d() {
        return this.carClass;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m152431e() {
        return this.carSupplierLocation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UriIdentifiersInput)) {
            return false;
        }
        UriIdentifiersInput uriIdentifiersInput = (UriIdentifiersInput) other;
        return Intrinsics.m123810e(this.accommodationType, uriIdentifiersInput.accommodationType) && Intrinsics.m123810e(this.airport, uriIdentifiersInput.airport) && Intrinsics.m123810e(this.brand, uriIdentifiersInput.brand) && Intrinsics.m123810e(this.carClass, uriIdentifiersInput.carClass) && Intrinsics.m123810e(this.carSupplierLocation, uriIdentifiersInput.carSupplierLocation) && Intrinsics.m123810e(this.carrierCode, uriIdentifiersInput.carrierCode) && Intrinsics.m123810e(this.company, uriIdentifiersInput.company) && Intrinsics.m123810e(this.cruiseLine, uriIdentifiersInput.cruiseLine) && Intrinsics.m123810e(this.destination, uriIdentifiersInput.destination) && Intrinsics.m123810e(this.discriminator, uriIdentifiersInput.discriminator) && Intrinsics.m123810e(this.feature, uriIdentifiersInput.feature) && Intrinsics.m123810e(this.flightRoute, uriIdentifiersInput.flightRoute) && Intrinsics.m123810e(this.funnelLocation, uriIdentifiersInput.funnelLocation) && Intrinsics.m123810e(this.hotel, uriIdentifiersInput.hotel) && Intrinsics.m123810e(this.id, uriIdentifiersInput.id) && Intrinsics.m123810e(this.lineOfBusiness, uriIdentifiersInput.lineOfBusiness) && Intrinsics.m123810e(this.lodgingType, uriIdentifiersInput.lodgingType) && Intrinsics.m123810e(this.origin, uriIdentifiersInput.origin) && Intrinsics.m123810e(this.ship, uriIdentifiersInput.ship) && Intrinsics.m123810e(this.starRating, uriIdentifiersInput.starRating) && Intrinsics.m123810e(this.theme, uriIdentifiersInput.theme) && Intrinsics.m123810e(this.url, uriIdentifiersInput.url);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m152432f() {
        return this.carrierCode;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<String> m152433g() {
        return this.company;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<String> m152434h() {
        return this.cruiseLine;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((this.accommodationType.hashCode() * 31) + this.airport.hashCode()) * 31) + this.brand.hashCode()) * 31) + this.carClass.hashCode()) * 31) + this.carSupplierLocation.hashCode()) * 31) + this.carrierCode.hashCode()) * 31) + this.company.hashCode()) * 31) + this.cruiseLine.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.discriminator.hashCode()) * 31) + this.feature.hashCode()) * 31) + this.flightRoute.hashCode()) * 31) + this.funnelLocation.hashCode()) * 31) + this.hotel.hashCode()) * 31) + this.id.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + this.lodgingType.hashCode()) * 31) + this.origin.hashCode()) * 31) + this.ship.hashCode()) * 31) + this.starRating.hashCode()) * 31) + this.theme.hashCode()) * 31) + this.url.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<String> m152435i() {
        return this.destination;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<String> m152436j() {
        return this.discriminator;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<String> m152437k() {
        return this.feature;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<String> m152438l() {
        return this.flightRoute;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<String> m152439m() {
        return this.funnelLocation;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<String> m152440n() {
        return this.hotel;
    }

    @NotNull
    /* renamed from: o */
    public final AbstractC46506w0<String> m152441o() {
        return this.id;
    }

    @NotNull
    /* renamed from: p */
    public final AbstractC46506w0<String> m152442p() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: q */
    public final AbstractC46506w0<String> m152443q() {
        return this.lodgingType;
    }

    @NotNull
    /* renamed from: r */
    public final AbstractC46506w0<String> m152444r() {
        return this.origin;
    }

    @NotNull
    /* renamed from: s */
    public final AbstractC46506w0<String> m152445s() {
        return this.ship;
    }

    @NotNull
    /* renamed from: t */
    public final AbstractC46506w0<String> m152446t() {
        return this.starRating;
    }

    @NotNull
    public String toString() {
        return "UriIdentifiersInput(accommodationType=" + this.accommodationType + ", airport=" + this.airport + ", brand=" + this.brand + ", carClass=" + this.carClass + ", carSupplierLocation=" + this.carSupplierLocation + ", carrierCode=" + this.carrierCode + ", company=" + this.company + ", cruiseLine=" + this.cruiseLine + ", destination=" + this.destination + ", discriminator=" + this.discriminator + ", feature=" + this.feature + ", flightRoute=" + this.flightRoute + ", funnelLocation=" + this.funnelLocation + ", hotel=" + this.hotel + ", id=" + this.id + ", lineOfBusiness=" + this.lineOfBusiness + ", lodgingType=" + this.lodgingType + ", origin=" + this.origin + ", ship=" + this.ship + ", starRating=" + this.starRating + ", theme=" + this.theme + ", url=" + this.url + ")";
    }

    @NotNull
    /* renamed from: u */
    public final AbstractC46506w0<String> m152447u() {
        return this.theme;
    }

    @NotNull
    /* renamed from: v */
    public final AbstractC46506w0<String> m152448v() {
        return this.url;
    }

    public UriIdentifiersInput(@NotNull AbstractC46506w0<String> accommodationType, @NotNull AbstractC46506w0<String> airport, @NotNull AbstractC46506w0<String> brand, @NotNull AbstractC46506w0<String> carClass, @NotNull AbstractC46506w0<String> carSupplierLocation, @NotNull AbstractC46506w0<String> carrierCode, @NotNull AbstractC46506w0<String> company, @NotNull AbstractC46506w0<String> cruiseLine, @NotNull AbstractC46506w0<String> destination, @NotNull AbstractC46506w0<String> discriminator, @NotNull AbstractC46506w0<String> feature, @NotNull AbstractC46506w0<String> flightRoute, @NotNull AbstractC46506w0<String> funnelLocation, @NotNull AbstractC46506w0<String> hotel, @NotNull AbstractC46506w0<String> id4, @NotNull AbstractC46506w0<String> lineOfBusiness, @NotNull AbstractC46506w0<String> lodgingType, @NotNull AbstractC46506w0<String> origin, @NotNull AbstractC46506w0<String> ship, @NotNull AbstractC46506w0<String> starRating, @NotNull AbstractC46506w0<String> theme, @NotNull AbstractC46506w0<String> url) {
        Intrinsics.checkNotNullParameter(accommodationType, "accommodationType");
        Intrinsics.checkNotNullParameter(airport, "airport");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(carClass, "carClass");
        Intrinsics.checkNotNullParameter(carSupplierLocation, "carSupplierLocation");
        Intrinsics.checkNotNullParameter(carrierCode, "carrierCode");
        Intrinsics.checkNotNullParameter(company, "company");
        Intrinsics.checkNotNullParameter(cruiseLine, "cruiseLine");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(discriminator, "discriminator");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(flightRoute, "flightRoute");
        Intrinsics.checkNotNullParameter(funnelLocation, "funnelLocation");
        Intrinsics.checkNotNullParameter(hotel, "hotel");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(lodgingType, "lodgingType");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(ship, "ship");
        Intrinsics.checkNotNullParameter(starRating, "starRating");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(url, "url");
        this.accommodationType = accommodationType;
        this.airport = airport;
        this.brand = brand;
        this.carClass = carClass;
        this.carSupplierLocation = carSupplierLocation;
        this.carrierCode = carrierCode;
        this.company = company;
        this.cruiseLine = cruiseLine;
        this.destination = destination;
        this.discriminator = discriminator;
        this.feature = feature;
        this.flightRoute = flightRoute;
        this.funnelLocation = funnelLocation;
        this.hotel = hotel;
        this.id = id4;
        this.lineOfBusiness = lineOfBusiness;
        this.lodgingType = lodgingType;
        this.origin = origin;
        this.ship = ship;
        this.starRating = starRating;
        this.theme = theme;
        this.url = url;
    }

    public /* synthetic */ UriIdentifiersInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, AbstractC46506w0 abstractC46506w014, AbstractC46506w0 abstractC46506w015, AbstractC46506w0 abstractC46506w016, AbstractC46506w0 abstractC46506w017, AbstractC46506w0 abstractC46506w018, AbstractC46506w0 abstractC46506w019, AbstractC46506w0 abstractC46506w020, AbstractC46506w0 abstractC46506w021, AbstractC46506w0 abstractC46506w022, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w010, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w011, (i14 & 2048) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w012, (i14 & 4096) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w013, (i14 & Segment.SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w014, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w015, (i14 & 32768) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w016, (i14 & 65536) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w017, (i14 & 131072) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w018, (i14 & 262144) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w019, (i14 & 524288) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w020, (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w021, (i14 & 2097152) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w022);
    }
}

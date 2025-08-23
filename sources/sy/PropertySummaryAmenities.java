package sy;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p497oy.AmenitiesLinkFragment;
import p497oy.LodgingAdaptExAnalyticsEvent;
import p497oy.PropertyInfoContent;

/* compiled from: PropertySummaryAmenities.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u0011\u0013\u0015\u0016\u0017B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, m122960d2 = {"Lsy/go;", "Lma/m0;", "Lsy/go$d;", OTUXParamsKeys.OT_UX_SUMMARY, "<init>", "(Lsy/go$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsy/go$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/go$d;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.go, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertySummaryAmenities implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Summary summary;

    /* compiled from: PropertySummaryAmenities.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b\u0018\u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b\u001b\u0010%¨\u0006&"}, m122960d2 = {"Lsy/go$a;", "", "", "__typename", "Lsy/go$e;", "topAmenities", "Lsy/go$c;", "propertyContentPreferences", "", "Lsy/go$b;", "amenitiesAdaptExSuccessEvents", "Loy/k;", "amenitiesLinkFragment", "<init>", "(Ljava/lang/String;Lsy/go$e;Lsy/go$c;Ljava/util/List;Loy/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lsy/go$e;", "d", "()Lsy/go$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsy/go$c;", "()Lsy/go$c;", "Ljava/util/List;", "()Ljava/util/List;", "Loy/k;", "()Loy/k;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.go$a, reason: from toString */
    public static final /* data */ class Amenities {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TopAmenities topAmenities;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PropertyContentPreferences propertyContentPreferences;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<AmenitiesAdaptExSuccessEvent> amenitiesAdaptExSuccessEvents;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final AmenitiesLinkFragment amenitiesLinkFragment;

        public Amenities(@NotNull String __typename, TopAmenities topAmenities, PropertyContentPreferences propertyContentPreferences, List<AmenitiesAdaptExSuccessEvent> list, @NotNull AmenitiesLinkFragment amenitiesLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(amenitiesLinkFragment, "amenitiesLinkFragment");
            this.__typename = __typename;
            this.topAmenities = topAmenities;
            this.propertyContentPreferences = propertyContentPreferences;
            this.amenitiesAdaptExSuccessEvents = list;
            this.amenitiesLinkFragment = amenitiesLinkFragment;
        }

        /* renamed from: a */
        public final List<AmenitiesAdaptExSuccessEvent> m219990a() {
            return this.amenitiesAdaptExSuccessEvents;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final AmenitiesLinkFragment getAmenitiesLinkFragment() {
            return this.amenitiesLinkFragment;
        }

        /* renamed from: c, reason: from getter */
        public final PropertyContentPreferences getPropertyContentPreferences() {
            return this.propertyContentPreferences;
        }

        /* renamed from: d, reason: from getter */
        public final TopAmenities getTopAmenities() {
            return this.topAmenities;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Amenities)) {
                return false;
            }
            Amenities amenities = (Amenities) other;
            return Intrinsics.m123810e(this.__typename, amenities.__typename) && Intrinsics.m123810e(this.topAmenities, amenities.topAmenities) && Intrinsics.m123810e(this.propertyContentPreferences, amenities.propertyContentPreferences) && Intrinsics.m123810e(this.amenitiesAdaptExSuccessEvents, amenities.amenitiesAdaptExSuccessEvents) && Intrinsics.m123810e(this.amenitiesLinkFragment, amenities.amenitiesLinkFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TopAmenities topAmenities = this.topAmenities;
            int iHashCode2 = (iHashCode + (topAmenities == null ? 0 : topAmenities.hashCode())) * 31;
            PropertyContentPreferences propertyContentPreferences = this.propertyContentPreferences;
            int iHashCode3 = (iHashCode2 + (propertyContentPreferences == null ? 0 : propertyContentPreferences.hashCode())) * 31;
            List<AmenitiesAdaptExSuccessEvent> list = this.amenitiesAdaptExSuccessEvents;
            return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.amenitiesLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Amenities(__typename=" + this.__typename + ", topAmenities=" + this.topAmenities + ", propertyContentPreferences=" + this.propertyContentPreferences + ", amenitiesAdaptExSuccessEvents=" + this.amenitiesAdaptExSuccessEvents + ", amenitiesLinkFragment=" + this.amenitiesLinkFragment + ")";
        }
    }

    /* compiled from: PropertySummaryAmenities.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/go$b;", "", "", "__typename", "Loy/t0;", "lodgingAdaptExAnalyticsEvent", "<init>", "(Ljava/lang/String;Loy/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/t0;", "()Loy/t0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.go$b, reason: from toString */
    public static final /* data */ class AmenitiesAdaptExSuccessEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent;

        public AmenitiesAdaptExSuccessEvent(@NotNull String __typename, @NotNull LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingAdaptExAnalyticsEvent, "lodgingAdaptExAnalyticsEvent");
            this.__typename = __typename;
            this.lodgingAdaptExAnalyticsEvent = lodgingAdaptExAnalyticsEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingAdaptExAnalyticsEvent getLodgingAdaptExAnalyticsEvent() {
            return this.lodgingAdaptExAnalyticsEvent;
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
            if (!(other instanceof AmenitiesAdaptExSuccessEvent)) {
                return false;
            }
            AmenitiesAdaptExSuccessEvent amenitiesAdaptExSuccessEvent = (AmenitiesAdaptExSuccessEvent) other;
            return Intrinsics.m123810e(this.__typename, amenitiesAdaptExSuccessEvent.__typename) && Intrinsics.m123810e(this.lodgingAdaptExAnalyticsEvent, amenitiesAdaptExSuccessEvent.lodgingAdaptExAnalyticsEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingAdaptExAnalyticsEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "AmenitiesAdaptExSuccessEvent(__typename=" + this.__typename + ", lodgingAdaptExAnalyticsEvent=" + this.lodgingAdaptExAnalyticsEvent + ")";
        }
    }

    /* compiled from: PropertySummaryAmenities.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/go$c;", "", "", "__typename", "Lsy/te;", "propertyContent", "<init>", "(Ljava/lang/String;Lsy/te;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/te;", "()Lsy/te;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.go$c, reason: from toString */
    public static final /* data */ class PropertyContentPreferences {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyContent propertyContent;

        public PropertyContentPreferences(@NotNull String __typename, @NotNull PropertyContent propertyContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyContent, "propertyContent");
            this.__typename = __typename;
            this.propertyContent = propertyContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyContent getPropertyContent() {
            return this.propertyContent;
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
            if (!(other instanceof PropertyContentPreferences)) {
                return false;
            }
            PropertyContentPreferences propertyContentPreferences = (PropertyContentPreferences) other;
            return Intrinsics.m123810e(this.__typename, propertyContentPreferences.__typename) && Intrinsics.m123810e(this.propertyContent, propertyContentPreferences.propertyContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyContentPreferences(__typename=" + this.__typename + ", propertyContent=" + this.propertyContent + ")";
        }
    }

    /* compiled from: PropertySummaryAmenities.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/go$d;", "", "Lsy/go$a;", Constants.HOTEL_FILTER_AMENITIES_KEY, "<init>", "(Lsy/go$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/go$a;", "()Lsy/go$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.go$d, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Amenities amenities;

        public Summary(Amenities amenities) {
            this.amenities = amenities;
        }

        /* renamed from: a, reason: from getter */
        public final Amenities getAmenities() {
            return this.amenities;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Summary) && Intrinsics.m123810e(this.amenities, ((Summary) other).amenities);
        }

        public int hashCode() {
            Amenities amenities = this.amenities;
            if (amenities == null) {
                return 0;
            }
            return amenities.hashCode();
        }

        @NotNull
        public String toString() {
            return "Summary(amenities=" + this.amenities + ")";
        }
    }

    /* compiled from: PropertySummaryAmenities.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/go$e;", "", "", "__typename", "Loy/yb;", "propertyInfoContent", "<init>", "(Ljava/lang/String;Loy/yb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/yb;", "()Loy/yb;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.go$e, reason: from toString */
    public static final /* data */ class TopAmenities {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyInfoContent propertyInfoContent;

        public TopAmenities(@NotNull String __typename, @NotNull PropertyInfoContent propertyInfoContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyInfoContent, "propertyInfoContent");
            this.__typename = __typename;
            this.propertyInfoContent = propertyInfoContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyInfoContent getPropertyInfoContent() {
            return this.propertyInfoContent;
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
            if (!(other instanceof TopAmenities)) {
                return false;
            }
            TopAmenities topAmenities = (TopAmenities) other;
            return Intrinsics.m123810e(this.__typename, topAmenities.__typename) && Intrinsics.m123810e(this.propertyInfoContent, topAmenities.propertyInfoContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyInfoContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "TopAmenities(__typename=" + this.__typename + ", propertyInfoContent=" + this.propertyInfoContent + ")";
        }
    }

    public PropertySummaryAmenities(Summary summary) {
        this.summary = summary;
    }

    /* renamed from: a, reason: from getter */
    public final Summary getSummary() {
        return this.summary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PropertySummaryAmenities) && Intrinsics.m123810e(this.summary, ((PropertySummaryAmenities) other).summary);
    }

    public int hashCode() {
        Summary summary = this.summary;
        if (summary == null) {
            return 0;
        }
        return summary.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertySummaryAmenities(summary=" + this.summary + ")";
    }
}

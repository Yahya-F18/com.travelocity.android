package com.expedia.bookings.apollographql.Property.fragment;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.apollographql.Property.fragment.MessagingActionDataImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.Property.fragment.PropertyData;
import com.expedia.bookings.apollographql.Property.fragment.PropertyEnrichedMessageImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.Property.fragment.PropertyImageInfoImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.Property.fragment.PropertyOfferBadgeImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.Property.fragment.PropertyPriceOptionDataImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.type.DistanceUnit;
import com.expedia.bookings.apollographql.type.FeeType;
import com.expedia.bookings.apollographql.type.Theme;
import com.expedia.bookings.apollographql.type.adapter.DistanceUnit_ResponseAdapter;
import com.expedia.bookings.apollographql.type.adapter.FeeType_ResponseAdapter;
import com.expedia.bookings.apollographql.type.adapter.Theme_ResponseAdapter;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyDataImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0018\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter;", "", "<init>", "()V", "PropertyData", "FeaturedMessage", "Availability", "PropertyImage", "DestinationInfo", "DistanceFromDestination", "LegalDisclaimer", "ListingFooter", "MapMarker", "LatLong", "Neighborhood", "OfferBadge", "OfferSummary", "Message", "PinnedDetails", "Price", "Option", "PriceMessaging", "PriceAfterLoyaltyPointsApplied", "Option1", "PropertyFee", "Reviews", "SponsoredListing", "TrackingInfo", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PropertyDataImpl_ResponseAdapter {

    @NotNull
    public static final PropertyDataImpl_ResponseAdapter INSTANCE = new PropertyDataImpl_ResponseAdapter();

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$Availability;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Availability;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Availability;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Availability;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Availability implements InterfaceC46460a<PropertyData.Availability> {

        @NotNull
        public static final Availability INSTANCE = new Availability();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("available", "minRoomsLeft");

        private Availability() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.Availability fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Boolean boolFromJson = null;
            Integer numFromJson = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                }
            }
            if (boolFromJson != null) {
                return new PropertyData.Availability(boolFromJson.booleanValue(), numFromJson);
            }
            C46471f.m146418a(reader, "available");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.Availability value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("available");
            C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getAvailable()));
            writer.mo193593r0("minRoomsLeft");
            C46463b.f186417k.toJson(writer, customScalarAdapters, value.getMinRoomsLeft());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$DestinationInfo;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DestinationInfo;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DestinationInfo;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DestinationInfo;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DestinationInfo implements InterfaceC46460a<PropertyData.DestinationInfo> {

        @NotNull
        public static final DestinationInfo INSTANCE = new DestinationInfo();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("distanceFromDestination", "distanceFromMessaging", "regionId");

        private DestinationInfo() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.DestinationInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            PropertyData.DistanceFromDestination distanceFromDestination = null;
            String strFromJson = null;
            String strFromJson2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    distanceFromDestination = (PropertyData.DistanceFromDestination) C46463b.m146338b(C46463b.m146340d(DistanceFromDestination.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 2) {
                        break;
                    }
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson2 != null) {
                return new PropertyData.DestinationInfo(distanceFromDestination, strFromJson, strFromJson2);
            }
            C46471f.m146418a(reader, "regionId");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.DestinationInfo value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("distanceFromDestination");
            C46463b.m146338b(C46463b.m146340d(DistanceFromDestination.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getDistanceFromDestination());
            writer.mo193593r0("distanceFromMessaging");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getDistanceFromMessaging());
            writer.mo193593r0("regionId");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getRegionId());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$DistanceFromDestination;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DistanceFromDestination;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DistanceFromDestination;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DistanceFromDestination;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DistanceFromDestination implements InterfaceC46460a<PropertyData.DistanceFromDestination> {

        @NotNull
        public static final DistanceFromDestination INSTANCE = new DistanceFromDestination();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("unit", "value");

        private DistanceFromDestination() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.DistanceFromDestination fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            DistanceUnit distanceUnitFromJson = null;
            Double dFromJson = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    distanceUnitFromJson = DistanceUnit_ResponseAdapter.INSTANCE.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    dFromJson = C46463b.f186409c.fromJson(reader, customScalarAdapters);
                }
            }
            if (distanceUnitFromJson == null) {
                C46471f.m146418a(reader, "unit");
                throw new KotlinNothingValueException();
            }
            if (dFromJson != null) {
                return new PropertyData.DistanceFromDestination(distanceUnitFromJson, dFromJson.doubleValue());
            }
            C46471f.m146418a(reader, "value");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.DistanceFromDestination value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("unit");
            DistanceUnit_ResponseAdapter.INSTANCE.toJson(writer, customScalarAdapters, value.getUnit());
            writer.mo193593r0("value");
            C46463b.f186409c.toJson(writer, customScalarAdapters, Double.valueOf(value.getValue()));
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$FeaturedMessage;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$FeaturedMessage;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$FeaturedMessage;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$FeaturedMessage;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FeaturedMessage implements InterfaceC46460a<PropertyData.FeaturedMessage> {

        @NotNull
        public static final FeaturedMessage INSTANCE = new FeaturedMessage();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private FeaturedMessage() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.FeaturedMessage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            PropertyEnrichedMessage propertyEnrichedMessageFromJson = PropertyEnrichedMessageImpl_ResponseAdapter.PropertyEnrichedMessage.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new PropertyData.FeaturedMessage(strFromJson, propertyEnrichedMessageFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.FeaturedMessage value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            PropertyEnrichedMessageImpl_ResponseAdapter.PropertyEnrichedMessage.INSTANCE.toJson(writer, customScalarAdapters, value.getPropertyEnrichedMessage());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$LatLong;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LatLong;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LatLong;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LatLong;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LatLong implements InterfaceC46460a<PropertyData.LatLong> {

        @NotNull
        public static final LatLong INSTANCE = new LatLong();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q(C20311h.a.f69492b, C20311h.a.f69493c);

        private LatLong() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.LatLong fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Double dFromJson = null;
            Double dFromJson2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    dFromJson = C46463b.f186409c.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    dFromJson2 = C46463b.f186409c.fromJson(reader, customScalarAdapters);
                }
            }
            if (dFromJson == null) {
                C46471f.m146418a(reader, C20311h.a.f69492b);
                throw new KotlinNothingValueException();
            }
            double dDoubleValue = dFromJson.doubleValue();
            if (dFromJson2 != null) {
                return new PropertyData.LatLong(dDoubleValue, dFromJson2.doubleValue());
            }
            C46471f.m146418a(reader, C20311h.a.f69493c);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.LatLong value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(C20311h.a.f69492b);
            InterfaceC46460a<Double> interfaceC46460a = C46463b.f186409c;
            interfaceC46460a.toJson(writer, customScalarAdapters, Double.valueOf(value.getLatitude()));
            writer.mo193593r0(C20311h.a.f69493c);
            interfaceC46460a.toJson(writer, customScalarAdapters, Double.valueOf(value.getLongitude()));
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$LegalDisclaimer;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LegalDisclaimer;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LegalDisclaimer;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LegalDisclaimer;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LegalDisclaimer implements InterfaceC46460a<PropertyData.LegalDisclaimer> {

        @NotNull
        public static final LegalDisclaimer INSTANCE = new LegalDisclaimer();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "disclaimerContents");

        private LegalDisclaimer() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.LegalDisclaimer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            List list = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        return new PropertyData.LegalDisclaimer(strFromJson, list);
                    }
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.LegalDisclaimer value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("title");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getTitle());
            writer.mo193593r0("disclaimerContents");
            C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).toJson(writer, customScalarAdapters, value.getDisclaimerContents());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$ListingFooter;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$ListingFooter;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$ListingFooter;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$ListingFooter;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ListingFooter implements InterfaceC46460a<PropertyData.ListingFooter> {

        @NotNull
        public static final ListingFooter INSTANCE = new ListingFooter();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private ListingFooter() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.ListingFooter fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            MessagingActionData messagingActionDataFromJson = MessagingActionDataImpl_ResponseAdapter.MessagingActionData.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new PropertyData.ListingFooter(strFromJson, messagingActionDataFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.ListingFooter value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            MessagingActionDataImpl_ResponseAdapter.MessagingActionData.INSTANCE.toJson(writer, customScalarAdapters, value.getMessagingActionData());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$MapMarker;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$MapMarker;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$MapMarker;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$MapMarker;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class MapMarker implements InterfaceC46460a<PropertyData.MapMarker> {

        @NotNull
        public static final MapMarker INSTANCE = new MapMarker();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q(PillElement.JSON_PROPERTY_LABEL, ShoppingDeeplinkValues.PARAMS_COORDINATES);

        private MapMarker() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.MapMarker fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            PropertyData.LatLong latLong = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    latLong = (PropertyData.LatLong) C46463b.m146340d(LatLong.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                throw new KotlinNothingValueException();
            }
            if (latLong != null) {
                return new PropertyData.MapMarker(strFromJson, latLong);
            }
            C46471f.m146418a(reader, ShoppingDeeplinkValues.PARAMS_COORDINATES);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.MapMarker value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getLabel());
            writer.mo193593r0(ShoppingDeeplinkValues.PARAMS_COORDINATES);
            C46463b.m146340d(LatLong.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getLatLong());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$Message;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Message;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Message;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Message;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Message implements InterfaceC46460a<PropertyData.Message> {

        @NotNull
        public static final Message INSTANCE = new Message();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q(GrowthMobileProviderImpl.MESSAGE, "theme");

        private Message() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.Message fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            Theme theme = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        return new PropertyData.Message(strFromJson, theme);
                    }
                    theme = (Theme) C46463b.m146338b(Theme_ResponseAdapter.INSTANCE).fromJson(reader, customScalarAdapters);
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.Message value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getMessage());
            writer.mo193593r0("theme");
            C46463b.m146338b(Theme_ResponseAdapter.INSTANCE).toJson(writer, customScalarAdapters, value.getTheme());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$Neighborhood;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Neighborhood;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Neighborhood;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Neighborhood;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Neighborhood implements InterfaceC46460a<PropertyData.Neighborhood> {

        @NotNull
        public static final Neighborhood INSTANCE = new Neighborhood();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("name");

        private Neighborhood() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.Neighborhood fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new PropertyData.Neighborhood(strFromJson);
            }
            C46471f.m146418a(reader, "name");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.Neighborhood value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("name");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getName());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$OfferBadge;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferBadge;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferBadge;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferBadge;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OfferBadge implements InterfaceC46460a<PropertyData.OfferBadge> {

        @NotNull
        public static final OfferBadge INSTANCE = new OfferBadge();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private OfferBadge() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.OfferBadge fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            PropertyOfferBadge propertyOfferBadgeFromJson = PropertyOfferBadgeImpl_ResponseAdapter.PropertyOfferBadge.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new PropertyData.OfferBadge(strFromJson, propertyOfferBadgeFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.OfferBadge value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            PropertyOfferBadgeImpl_ResponseAdapter.PropertyOfferBadge.INSTANCE.toJson(writer, customScalarAdapters, value.getPropertyOfferBadge());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$OfferSummary;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferSummary;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferSummary;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferSummary;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OfferSummary implements InterfaceC46460a<PropertyData.OfferSummary> {

        @NotNull
        public static final OfferSummary INSTANCE = new OfferSummary();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e(C20312i.f69494e);

        private OfferSummary() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.OfferSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            List list = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(Message.INSTANCE, false, 1, null))).fromJson(reader, customScalarAdapters);
            }
            return new PropertyData.OfferSummary(list);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.OfferSummary value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(C20312i.f69494e);
            C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(Message.INSTANCE, false, 1, null))).toJson(writer, customScalarAdapters, value.getMessages());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$Option;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Option;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Option;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Option;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Option implements InterfaceC46460a<PropertyData.Option> {

        @NotNull
        public static final Option INSTANCE = new Option();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Option() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.Option fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            PropertyPriceOptionData propertyPriceOptionDataFromJson = PropertyPriceOptionDataImpl_ResponseAdapter.PropertyPriceOptionData.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new PropertyData.Option(strFromJson, propertyPriceOptionDataFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.Option value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            PropertyPriceOptionDataImpl_ResponseAdapter.PropertyPriceOptionData.INSTANCE.toJson(writer, customScalarAdapters, value.getPropertyPriceOptionData());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$Option1;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Option1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Option1;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Option1;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Option1 implements InterfaceC46460a<PropertyData.Option1> {

        @NotNull
        public static final Option1 INSTANCE = new Option1();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Option1() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.Option1 fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            PropertyPriceOptionData propertyPriceOptionDataFromJson = PropertyPriceOptionDataImpl_ResponseAdapter.PropertyPriceOptionData.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new PropertyData.Option1(strFromJson, propertyPriceOptionDataFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.Option1 value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            PropertyPriceOptionDataImpl_ResponseAdapter.PropertyPriceOptionData.INSTANCE.toJson(writer, customScalarAdapters, value.getPropertyPriceOptionData());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$PinnedDetails;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PinnedDetails;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PinnedDetails;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PinnedDetails;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PinnedDetails implements InterfaceC46460a<PropertyData.PinnedDetails> {

        @NotNull
        public static final PinnedDetails INSTANCE = new PinnedDetails();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("heading");

        private PinnedDetails() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.PinnedDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new PropertyData.PinnedDetails(strFromJson);
            }
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.PinnedDetails value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("heading");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getHeading());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$Price;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Price;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Price;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Price;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Price implements InterfaceC46460a<PropertyData.Price> {

        @NotNull
        public static final Price INSTANCE = new Price();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q(UrlParamsAndKeys.optionsParam, "priceMessaging");

        private Price() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.Price fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            List list = null;
            List list2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(Option.INSTANCE, true))).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        return new PropertyData.Price(list, list2);
                    }
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(PriceMessaging.INSTANCE, false, 1, null))).fromJson(reader, customScalarAdapters);
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.Price value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(UrlParamsAndKeys.optionsParam);
            C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(Option.INSTANCE, true))).toJson(writer, customScalarAdapters, value.getOptions());
            writer.mo193593r0("priceMessaging");
            C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(PriceMessaging.INSTANCE, false, 1, null))).toJson(writer, customScalarAdapters, value.getPriceMessaging());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$PriceAfterLoyaltyPointsApplied;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceAfterLoyaltyPointsApplied;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceAfterLoyaltyPointsApplied;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceAfterLoyaltyPointsApplied;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PriceAfterLoyaltyPointsApplied implements InterfaceC46460a<PropertyData.PriceAfterLoyaltyPointsApplied> {

        @NotNull
        public static final PriceAfterLoyaltyPointsApplied INSTANCE = new PriceAfterLoyaltyPointsApplied();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e(UrlParamsAndKeys.optionsParam);

        private PriceAfterLoyaltyPointsApplied() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.PriceAfterLoyaltyPointsApplied fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            List list = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(Option1.INSTANCE, true))).fromJson(reader, customScalarAdapters);
            }
            return new PropertyData.PriceAfterLoyaltyPointsApplied(list);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.PriceAfterLoyaltyPointsApplied value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(UrlParamsAndKeys.optionsParam);
            C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(Option1.INSTANCE, true))).toJson(writer, customScalarAdapters, value.getOptions());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$PriceMessaging;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceMessaging;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceMessaging;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceMessaging;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PriceMessaging implements InterfaceC46460a<PropertyData.PriceMessaging> {

        @NotNull
        public static final PriceMessaging INSTANCE = new PriceMessaging();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("value");

        private PriceMessaging() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.PriceMessaging fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new PropertyData.PriceMessaging(strFromJson);
            }
            C46471f.m146418a(reader, "value");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.PriceMessaging value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("value");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getValue());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$PropertyData;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PropertyData implements InterfaceC46460a<com.expedia.bookings.apollographql.Property.fragment.PropertyData> {

        @NotNull
        public static final PropertyData INSTANCE = new PropertyData();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "featuredMessages", "name", "availability", "propertyImage", "destinationInfo", "legalDisclaimer", "listingFooter", "mapMarker", PlaceTypes.NEIGHBORHOOD, "offerBadge", "offerSummary", "pinnedDetails", AppsFlyerConstants.PRICE, "priceAfterLoyaltyPointsApplied", "propertyFees", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "sponsoredListing", Constants.HOTEL_FILTER_RATING_KEY, "supportingMessages");

        private PropertyData() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0031. Please report as an issue. */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.Property.fragment.PropertyData fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            List list;
            String str;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            List list2 = null;
            String strFromJson2 = null;
            PropertyData.Availability availability = null;
            PropertyData.PropertyImage propertyImage = null;
            PropertyData.DestinationInfo destinationInfo = null;
            PropertyData.LegalDisclaimer legalDisclaimer = null;
            PropertyData.ListingFooter listingFooter = null;
            PropertyData.MapMarker mapMarker = null;
            PropertyData.Neighborhood neighborhood = null;
            PropertyData.OfferBadge offerBadge = null;
            PropertyData.OfferSummary offerSummary = null;
            PropertyData.PinnedDetails pinnedDetails = null;
            PropertyData.Price price = null;
            PropertyData.PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied = null;
            List list3 = null;
            PropertyData.Reviews reviews = null;
            PropertyData.SponsoredListing sponsoredListing = null;
            Double dFromJson = null;
            List list4 = null;
            while (true) {
                switch (reader.selectName(RESPONSE_NAMES)) {
                    case 0:
                        list = list2;
                        strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                        list2 = list;
                    case 1:
                        list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(FeaturedMessage.INSTANCE, true))).fromJson(reader, customScalarAdapters);
                    case 2:
                        list = list2;
                        strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                        list2 = list;
                    case 3:
                        str = strFromJson;
                        list = list2;
                        availability = (PropertyData.Availability) C46463b.m146340d(Availability.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                        strFromJson = str;
                        list2 = list;
                    case 4:
                        list = list2;
                        propertyImage = (PropertyData.PropertyImage) C46463b.m146338b(C46463b.m146339c(PropertyImage.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                        list2 = list;
                    case 5:
                        str = strFromJson;
                        list = list2;
                        destinationInfo = (PropertyData.DestinationInfo) C46463b.m146340d(DestinationInfo.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                        strFromJson = str;
                        list2 = list;
                    case 6:
                        str = strFromJson;
                        list = list2;
                        legalDisclaimer = (PropertyData.LegalDisclaimer) C46463b.m146338b(C46463b.m146340d(LegalDisclaimer.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        strFromJson = str;
                        list2 = list;
                    case 7:
                        listingFooter = (PropertyData.ListingFooter) C46463b.m146338b(C46463b.m146339c(ListingFooter.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                    case 8:
                        str = strFromJson;
                        list = list2;
                        mapMarker = (PropertyData.MapMarker) C46463b.m146338b(C46463b.m146340d(MapMarker.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        strFromJson = str;
                        list2 = list;
                    case 9:
                        str = strFromJson;
                        list = list2;
                        neighborhood = (PropertyData.Neighborhood) C46463b.m146338b(C46463b.m146340d(Neighborhood.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        strFromJson = str;
                        list2 = list;
                    case 10:
                        list = list2;
                        offerBadge = (PropertyData.OfferBadge) C46463b.m146338b(C46463b.m146339c(OfferBadge.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                        list2 = list;
                    case 11:
                        str = strFromJson;
                        list = list2;
                        offerSummary = (PropertyData.OfferSummary) C46463b.m146340d(OfferSummary.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                        strFromJson = str;
                        list2 = list;
                    case 12:
                        str = strFromJson;
                        list = list2;
                        pinnedDetails = (PropertyData.PinnedDetails) C46463b.m146338b(C46463b.m146340d(PinnedDetails.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        strFromJson = str;
                        list2 = list;
                    case 13:
                        str = strFromJson;
                        list = list2;
                        price = (PropertyData.Price) C46463b.m146338b(C46463b.m146340d(Price.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        strFromJson = str;
                        list2 = list;
                    case 14:
                        str = strFromJson;
                        list = list2;
                        priceAfterLoyaltyPointsApplied = (PropertyData.PriceAfterLoyaltyPointsApplied) C46463b.m146338b(C46463b.m146340d(PriceAfterLoyaltyPointsApplied.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        strFromJson = str;
                        list2 = list;
                    case 15:
                        str = strFromJson;
                        list = list2;
                        list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(PropertyFee.INSTANCE, false, 1, null))).fromJson(reader, customScalarAdapters);
                        strFromJson = str;
                        list2 = list;
                    case 16:
                        str = strFromJson;
                        list = list2;
                        reviews = (PropertyData.Reviews) C46463b.m146340d(Reviews.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                        strFromJson = str;
                        list2 = list;
                    case 17:
                        str = strFromJson;
                        list = list2;
                        sponsoredListing = (PropertyData.SponsoredListing) C46463b.m146338b(C46463b.m146340d(SponsoredListing.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        strFromJson = str;
                        list2 = list;
                    case 18:
                        dFromJson = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    case 19:
                        list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                }
                if (strFromJson == null) {
                    C46471f.m146418a(reader, "id");
                    throw new KotlinNothingValueException();
                }
                if (strFromJson2 == null) {
                    C46471f.m146418a(reader, "name");
                    throw new KotlinNothingValueException();
                }
                if (availability == null) {
                    C46471f.m146418a(reader, "availability");
                    throw new KotlinNothingValueException();
                }
                if (destinationInfo == null) {
                    C46471f.m146418a(reader, "destinationInfo");
                    throw new KotlinNothingValueException();
                }
                if (offerSummary == null) {
                    C46471f.m146418a(reader, "offerSummary");
                    throw new KotlinNothingValueException();
                }
                if (reviews != null) {
                    return new com.expedia.bookings.apollographql.Property.fragment.PropertyData(strFromJson, list2, strFromJson2, availability, propertyImage, destinationInfo, legalDisclaimer, listingFooter, mapMarker, neighborhood, offerBadge, offerSummary, pinnedDetails, price, priceAfterLoyaltyPointsApplied, list3, reviews, sponsoredListing, dFromJson, list4);
                }
                C46471f.m146418a(reader, ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID);
                throw new KotlinNothingValueException();
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.Property.fragment.PropertyData value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("id");
            InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
            writer.mo193593r0("featuredMessages");
            C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(FeaturedMessage.INSTANCE, true))).toJson(writer, customScalarAdapters, value.getFeaturedMessages());
            writer.mo193593r0("name");
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
            writer.mo193593r0("availability");
            C46463b.m146340d(Availability.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getAvailability());
            writer.mo193593r0("propertyImage");
            C46463b.m146338b(C46463b.m146339c(PropertyImage.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getPropertyImage());
            writer.mo193593r0("destinationInfo");
            C46463b.m146340d(DestinationInfo.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getDestinationInfo());
            writer.mo193593r0("legalDisclaimer");
            C46463b.m146338b(C46463b.m146340d(LegalDisclaimer.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getLegalDisclaimer());
            writer.mo193593r0("listingFooter");
            C46463b.m146338b(C46463b.m146339c(ListingFooter.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getListingFooter());
            writer.mo193593r0("mapMarker");
            C46463b.m146338b(C46463b.m146340d(MapMarker.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getMapMarker());
            writer.mo193593r0(PlaceTypes.NEIGHBORHOOD);
            C46463b.m146338b(C46463b.m146340d(Neighborhood.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getNeighborhood());
            writer.mo193593r0("offerBadge");
            C46463b.m146338b(C46463b.m146339c(OfferBadge.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getOfferBadge());
            writer.mo193593r0("offerSummary");
            C46463b.m146340d(OfferSummary.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getOfferSummary());
            writer.mo193593r0("pinnedDetails");
            C46463b.m146338b(C46463b.m146340d(PinnedDetails.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getPinnedDetails());
            writer.mo193593r0(AppsFlyerConstants.PRICE);
            C46463b.m146338b(C46463b.m146340d(Price.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getPrice());
            writer.mo193593r0("priceAfterLoyaltyPointsApplied");
            C46463b.m146338b(C46463b.m146340d(PriceAfterLoyaltyPointsApplied.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getPriceAfterLoyaltyPointsApplied());
            writer.mo193593r0("propertyFees");
            C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(PropertyFee.INSTANCE, false, 1, null))).toJson(writer, customScalarAdapters, value.getPropertyFees());
            writer.mo193593r0(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID);
            C46463b.m146340d(Reviews.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getReviews());
            writer.mo193593r0("sponsoredListing");
            C46463b.m146338b(C46463b.m146340d(SponsoredListing.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getSponsoredListing());
            writer.mo193593r0(Constants.HOTEL_FILTER_RATING_KEY);
            C46463b.f186416j.toJson(writer, customScalarAdapters, value.getStar());
            writer.mo193593r0("supportingMessages");
            C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.getSupportingMessages());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$PropertyFee;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyFee;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyFee;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyFee;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PropertyFee implements InterfaceC46460a<PropertyData.PropertyFee> {

        @NotNull
        public static final PropertyFee INSTANCE = new PropertyFee();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("type");

        private PropertyFee() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.PropertyFee fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            FeeType feeType = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                feeType = (FeeType) C46463b.m146338b(FeeType_ResponseAdapter.INSTANCE).fromJson(reader, customScalarAdapters);
            }
            return new PropertyData.PropertyFee(feeType);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.PropertyFee value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("type");
            C46463b.m146338b(FeeType_ResponseAdapter.INSTANCE).toJson(writer, customScalarAdapters, value.getType());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$PropertyImage;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyImage;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyImage;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyImage;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PropertyImage implements InterfaceC46460a<PropertyData.PropertyImage> {

        @NotNull
        public static final PropertyImage INSTANCE = new PropertyImage();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private PropertyImage() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.PropertyImage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            PropertyImageInfo propertyImageInfoFromJson = PropertyImageInfoImpl_ResponseAdapter.PropertyImageInfo.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new PropertyData.PropertyImage(strFromJson, propertyImageInfoFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.PropertyImage value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            PropertyImageInfoImpl_ResponseAdapter.PropertyImageInfo.INSTANCE.toJson(writer, customScalarAdapters, value.getPropertyImageInfo());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$Reviews;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Reviews;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Reviews;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Reviews;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Reviews implements InterfaceC46460a<PropertyData.Reviews> {

        @NotNull
        public static final Reviews INSTANCE = new Reviews();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("score", "total");

        private Reviews() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.Reviews fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Double dFromJson = null;
            Integer numFromJson = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    dFromJson = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        return new PropertyData.Reviews(dFromJson, numFromJson);
                    }
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.Reviews value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("score");
            C46463b.f186416j.toJson(writer, customScalarAdapters, value.getScore());
            writer.mo193593r0("total");
            C46463b.f186417k.toJson(writer, customScalarAdapters, value.getTotal());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$SponsoredListing;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$SponsoredListing;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$SponsoredListing;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$SponsoredListing;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SponsoredListing implements InterfaceC46460a<PropertyData.SponsoredListing> {

        @NotNull
        public static final SponsoredListing INSTANCE = new SponsoredListing();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("impressionTrackingUrl", "hotelImage", Constants.TRACKING_INFO);

        private SponsoredListing() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.SponsoredListing fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String str = null;
            String strFromJson = null;
            PropertyData.TrackingInfo trackingInfo = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 2) {
                        break;
                    }
                    trackingInfo = (PropertyData.TrackingInfo) C46463b.m146340d(TrackingInfo.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                }
            }
            if (trackingInfo != null) {
                return new PropertyData.SponsoredListing(str, strFromJson, trackingInfo);
            }
            C46471f.m146418a(reader, Constants.TRACKING_INFO);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.SponsoredListing value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("impressionTrackingUrl");
            C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getImpressionTrackingUrl());
            writer.mo193593r0("hotelImage");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHotelImage());
            writer.mo193593r0(Constants.TRACKING_INFO);
            C46463b.m146340d(TrackingInfo.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getTrackingInfo());
        }
    }

    /* compiled from: PropertyDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDataImpl_ResponseAdapter$TrackingInfo;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$TrackingInfo;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$TrackingInfo;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$TrackingInfo;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TrackingInfo implements InterfaceC46460a<PropertyData.TrackingInfo> {

        @NotNull
        public static final TrackingInfo INSTANCE = new TrackingInfo();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("beaconIssued", "candidateHmGuid", "position", "rank", "slots", "testVersionOverride", "trackingData");

        private TrackingInfo() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyData.TrackingInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            String strFromJson2 = null;
            String strFromJson3 = null;
            String strFromJson4 = null;
            String strFromJson5 = null;
            String strFromJson6 = null;
            String strFromJson7 = null;
            while (true) {
                switch (reader.selectName(RESPONSE_NAMES)) {
                    case 0:
                        strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 1:
                        strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 2:
                        strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 3:
                        strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 4:
                        strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 5:
                        strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 6:
                        strFromJson7 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                        break;
                    default:
                        if (strFromJson7 != null) {
                            return new PropertyData.TrackingInfo(strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6, strFromJson7);
                        }
                        C46471f.m146418a(reader, "trackingData");
                        throw new KotlinNothingValueException();
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyData.TrackingInfo value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("beaconIssued");
            C46496r0<String> c46496r0 = C46463b.f186415i;
            c46496r0.toJson(writer, customScalarAdapters, value.getBeaconIssued());
            writer.mo193593r0("candidateHmGuid");
            c46496r0.toJson(writer, customScalarAdapters, value.getCandidateHmGuid());
            writer.mo193593r0("position");
            c46496r0.toJson(writer, customScalarAdapters, value.getPosition());
            writer.mo193593r0("rank");
            c46496r0.toJson(writer, customScalarAdapters, value.getRank());
            writer.mo193593r0("slots");
            c46496r0.toJson(writer, customScalarAdapters, value.getSlots());
            writer.mo193593r0("testVersionOverride");
            c46496r0.toJson(writer, customScalarAdapters, value.getTestVersionOverride());
            writer.mo193593r0("trackingData");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTrackingData());
        }
    }

    private PropertyDataImpl_ResponseAdapter() {
    }
}

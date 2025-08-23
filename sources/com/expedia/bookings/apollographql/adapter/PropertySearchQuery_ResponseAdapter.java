package com.expedia.bookings.apollographql.adapter;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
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
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertySearchQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter;", "", "<init>", "()V", "Data", "PropertySearch", "PropertySearchListing", "OnProperty", "DestinationInfo", "LatLong", "Reviews", "PropertyImage", "Image", "SponsoredListing", "Summary", "Region", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PropertySearchQuery_ResponseAdapter {

    @NotNull
    public static final PropertySearchQuery_ResponseAdapter INSTANCE = new PropertySearchQuery_ResponseAdapter();

    /* compiled from: PropertySearchQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter$Data;", "Lma/a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$Data;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$Data;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/PropertySearchQuery$Data;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Data implements InterfaceC46460a<PropertySearchQuery.Data> {

        @NotNull
        public static final Data INSTANCE = new Data();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e(PropertySearchQuery.OPERATION_NAME);

        private Data() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertySearchQuery.Data fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            PropertySearchQuery.PropertySearch propertySearch = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                propertySearch = (PropertySearchQuery.PropertySearch) C46463b.m146340d(PropertySearch.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
            }
            if (propertySearch != null) {
                return new PropertySearchQuery.Data(propertySearch);
            }
            C46471f.m146418a(reader, PropertySearchQuery.OPERATION_NAME);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.Data value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(PropertySearchQuery.OPERATION_NAME);
            C46463b.m146340d(PropertySearch.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getPropertySearch());
        }
    }

    /* compiled from: PropertySearchQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter$DestinationInfo;", "Lma/a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$DestinationInfo;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$DestinationInfo;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/PropertySearchQuery$DestinationInfo;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DestinationInfo implements InterfaceC46460a<PropertySearchQuery.DestinationInfo> {

        @NotNull
        public static final DestinationInfo INSTANCE = new DestinationInfo();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e(ShoppingDeeplinkValues.PARAMS_COORDINATES);

        private DestinationInfo() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertySearchQuery.DestinationInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            PropertySearchQuery.LatLong latLong = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                latLong = (PropertySearchQuery.LatLong) C46463b.m146338b(C46463b.m146340d(LatLong.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            return new PropertySearchQuery.DestinationInfo(latLong);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.DestinationInfo value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(ShoppingDeeplinkValues.PARAMS_COORDINATES);
            C46463b.m146338b(C46463b.m146340d(LatLong.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getLatLong());
        }
    }

    /* compiled from: PropertySearchQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter$Image;", "Lma/a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$Image;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$Image;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/PropertySearchQuery$Image;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Image implements InterfaceC46460a<PropertySearchQuery.Image> {

        @NotNull
        public static final Image INSTANCE = new Image();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("url");

        private Image() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertySearchQuery.Image fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new PropertySearchQuery.Image(strFromJson);
            }
            C46471f.m146418a(reader, "url");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.Image value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("url");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getUrl());
        }
    }

    /* compiled from: PropertySearchQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter$LatLong;", "Lma/a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$LatLong;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$LatLong;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/PropertySearchQuery$LatLong;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LatLong implements InterfaceC46460a<PropertySearchQuery.LatLong> {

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
        public PropertySearchQuery.LatLong fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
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
                return new PropertySearchQuery.LatLong(dDoubleValue, dFromJson2.doubleValue());
            }
            C46471f.m146418a(reader, C20311h.a.f69493c);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.LatLong value) throws IOException {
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

    /* compiled from: PropertySearchQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter$OnProperty;", "Lma/a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$OnProperty;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$OnProperty;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/PropertySearchQuery$OnProperty;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnProperty implements InterfaceC46460a<PropertySearchQuery.OnProperty> {

        @NotNull
        public static final OnProperty INSTANCE = new OnProperty();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("destinationInfo", "id", "name", "regionId", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "propertyImage", "sponsoredListing");

        private OnProperty() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertySearchQuery.OnProperty fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            PropertySearchQuery.DestinationInfo destinationInfo = null;
            String strFromJson = null;
            String strFromJson2 = null;
            String strFromJson3 = null;
            PropertySearchQuery.Reviews reviews = null;
            PropertySearchQuery.PropertyImage propertyImage = null;
            PropertySearchQuery.SponsoredListing sponsoredListing = null;
            while (true) {
                switch (reader.selectName(RESPONSE_NAMES)) {
                    case 0:
                        destinationInfo = (PropertySearchQuery.DestinationInfo) C46463b.m146340d(DestinationInfo.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                        break;
                    case 1:
                        strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                        break;
                    case 2:
                        strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                        break;
                    case 3:
                        strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                        break;
                    case 4:
                        reviews = (PropertySearchQuery.Reviews) C46463b.m146340d(Reviews.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                        break;
                    case 5:
                        propertyImage = (PropertySearchQuery.PropertyImage) C46463b.m146338b(C46463b.m146340d(PropertyImage.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        break;
                    case 6:
                        sponsoredListing = (PropertySearchQuery.SponsoredListing) C46463b.m146338b(C46463b.m146340d(SponsoredListing.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        break;
                    default:
                        if (destinationInfo == null) {
                            C46471f.m146418a(reader, "destinationInfo");
                            throw new KotlinNothingValueException();
                        }
                        if (strFromJson == null) {
                            C46471f.m146418a(reader, "id");
                            throw new KotlinNothingValueException();
                        }
                        if (strFromJson2 == null) {
                            C46471f.m146418a(reader, "name");
                            throw new KotlinNothingValueException();
                        }
                        if (strFromJson3 == null) {
                            C46471f.m146418a(reader, "regionId");
                            throw new KotlinNothingValueException();
                        }
                        if (reviews != null) {
                            return new PropertySearchQuery.OnProperty(destinationInfo, strFromJson, strFromJson2, strFromJson3, reviews, propertyImage, sponsoredListing);
                        }
                        C46471f.m146418a(reader, ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID);
                        throw new KotlinNothingValueException();
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.OnProperty value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("destinationInfo");
            C46463b.m146340d(DestinationInfo.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getDestinationInfo());
            writer.mo193593r0("id");
            InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
            writer.mo193593r0("name");
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
            writer.mo193593r0("regionId");
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getRegionId());
            writer.mo193593r0(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID);
            C46463b.m146340d(Reviews.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getReviews());
            writer.mo193593r0("propertyImage");
            C46463b.m146338b(C46463b.m146340d(PropertyImage.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getPropertyImage());
            writer.mo193593r0("sponsoredListing");
            C46463b.m146338b(C46463b.m146340d(SponsoredListing.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getSponsoredListing());
        }
    }

    /* compiled from: PropertySearchQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter$PropertyImage;", "Lma/a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertyImage;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertyImage;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertyImage;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PropertyImage implements InterfaceC46460a<PropertySearchQuery.PropertyImage> {

        @NotNull
        public static final PropertyImage INSTANCE = new PropertyImage();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);

        private PropertyImage() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertySearchQuery.PropertyImage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            PropertySearchQuery.Image image = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                image = (PropertySearchQuery.Image) C46463b.m146340d(Image.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
            }
            if (image != null) {
                return new PropertySearchQuery.PropertyImage(image);
            }
            C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.PropertyImage value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
            C46463b.m146340d(Image.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getImage());
        }
    }

    /* compiled from: PropertySearchQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter$PropertySearch;", "Lma/a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearch;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearch;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearch;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PropertySearch implements InterfaceC46460a<PropertySearchQuery.PropertySearch> {

        @NotNull
        public static final PropertySearch INSTANCE = new PropertySearch();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("propertySearchListings", OTUXParamsKeys.OT_UX_SUMMARY);

        private PropertySearch() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertySearchQuery.PropertySearch fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            List listFromJson = null;
            PropertySearchQuery.Summary summary = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    listFromJson = C46463b.m146337a(C46463b.m146339c(PropertySearchListing.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    summary = (PropertySearchQuery.Summary) C46463b.m146340d(Summary.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                }
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "propertySearchListings");
                throw new KotlinNothingValueException();
            }
            if (summary != null) {
                return new PropertySearchQuery.PropertySearch(listFromJson, summary);
            }
            C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_SUMMARY);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.PropertySearch value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("propertySearchListings");
            C46463b.m146337a(C46463b.m146339c(PropertySearchListing.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getPropertySearchListings());
            writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
            C46463b.m146340d(Summary.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getSummary());
        }
    }

    /* compiled from: PropertySearchQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter$PropertySearchListing;", "Lma/a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearchListing;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearchListing;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearchListing;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PropertySearchListing implements InterfaceC46460a<PropertySearchQuery.PropertySearchListing> {

        @NotNull
        public static final PropertySearchListing INSTANCE = new PropertySearchListing();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private PropertySearchListing() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertySearchQuery.PropertySearchListing fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            PropertySearchQuery.OnProperty onPropertyFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            if (C46487n.m146445c(C46487n.m146453k("Property"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                onPropertyFromJson = OnProperty.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new PropertySearchQuery.PropertySearchListing(strFromJson, onPropertyFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.PropertySearchListing value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getOnProperty() != null) {
                OnProperty.INSTANCE.toJson(writer, customScalarAdapters, value.getOnProperty());
            }
        }
    }

    /* compiled from: PropertySearchQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter$Region;", "Lma/a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$Region;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$Region;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/PropertySearchQuery$Region;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Region implements InterfaceC46460a<PropertySearchQuery.Region> {

        @NotNull
        public static final Region INSTANCE = new Region();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("name", "shortName");

        private Region() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertySearchQuery.Region fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            String strFromJson2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "name");
                throw new KotlinNothingValueException();
            }
            if (strFromJson2 != null) {
                return new PropertySearchQuery.Region(strFromJson, strFromJson2);
            }
            C46471f.m146418a(reader, "shortName");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.Region value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("name");
            InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
            writer.mo193593r0("shortName");
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getShortName());
        }
    }

    /* compiled from: PropertySearchQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter$Reviews;", "Lma/a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$Reviews;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$Reviews;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/PropertySearchQuery$Reviews;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Reviews implements InterfaceC46460a<PropertySearchQuery.Reviews> {

        @NotNull
        public static final Reviews INSTANCE = new Reviews();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("score", "localizedScore", "total", "scoreDenominator");

        private Reviews() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertySearchQuery.Reviews fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Double dFromJson = null;
            String strFromJson = null;
            Integer numFromJson = null;
            Integer numFromJson2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    dFromJson = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 2) {
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 3) {
                        break;
                    }
                    numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                }
            }
            if (numFromJson2 != null) {
                return new PropertySearchQuery.Reviews(dFromJson, strFromJson, numFromJson, numFromJson2.intValue());
            }
            C46471f.m146418a(reader, "scoreDenominator");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.Reviews value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("score");
            C46463b.f186416j.toJson(writer, customScalarAdapters, value.getScore());
            writer.mo193593r0("localizedScore");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getLocalizedScore());
            writer.mo193593r0("total");
            C46463b.f186417k.toJson(writer, customScalarAdapters, value.getTotal());
            writer.mo193593r0("scoreDenominator");
            C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getScoreDenominator()));
        }
    }

    /* compiled from: PropertySearchQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter$SponsoredListing;", "Lma/a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$SponsoredListing;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$SponsoredListing;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/PropertySearchQuery$SponsoredListing;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SponsoredListing implements InterfaceC46460a<PropertySearchQuery.SponsoredListing> {

        @NotNull
        public static final SponsoredListing INSTANCE = new SponsoredListing();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("id");

        private SponsoredListing() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertySearchQuery.SponsoredListing fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
            return new PropertySearchQuery.SponsoredListing(strFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.SponsoredListing value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("id");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getId());
        }
    }

    /* compiled from: PropertySearchQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_ResponseAdapter$Summary;", "Lma/a;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$Summary;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/PropertySearchQuery$Summary;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/PropertySearchQuery$Summary;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Summary implements InterfaceC46460a<PropertySearchQuery.Summary> {

        @NotNull
        public static final Summary INSTANCE = new Summary();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("region");

        private Summary() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertySearchQuery.Summary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            PropertySearchQuery.Region region = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                region = (PropertySearchQuery.Region) C46463b.m146338b(C46463b.m146340d(Region.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            return new PropertySearchQuery.Summary(region);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.Summary value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("region");
            C46463b.m146338b(C46463b.m146340d(Region.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getRegion());
        }
    }

    private PropertySearchQuery_ResponseAdapter() {
    }
}

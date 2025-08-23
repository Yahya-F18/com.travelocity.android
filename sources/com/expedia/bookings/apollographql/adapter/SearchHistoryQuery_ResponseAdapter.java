package com.expedia.bookings.apollographql.adapter;

import com.expedia.bookings.apollographql.SearchHistoryQuery;
import com.expedia.bookings.apollographql.fragment.Region;
import com.expedia.bookings.apollographql.fragment.RegionImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.UrlImage;
import com.expedia.bookings.apollographql.fragment.UrlImageImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.type.HistoryType;
import com.expedia.bookings.apollographql.type.adapter.HistoryType_ResponseAdapter;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b!\bÆ\u0002\u0018\u00002\u00020\u0001:\u001e\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter;", "", "<init>", "()V", "Data", "Customer", "SearchHistory", "Item", "StartDate", "EndDate", "LastViewedDate", "ProductInfo", "OnHistoryPropertyDetail", "CheckinDate", "CheckoutDate", "Summary", "RegionDetail", "Gallery", "Featured", "ReviewInfo", "Summary1", "AverageOverallRating", "TotalCount", "RoomOccupant", "OnHistoryActivityDetail", "ImageUrl", "RegionDetail1", "OnHistoryCarDetail", "CarImage", "PeriodPrice", "PickUpRegionDetail", "DropOffRegionDetail", "OnHistoryFlightDetail", "FlightPassengers", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SearchHistoryQuery_ResponseAdapter {

    @NotNull
    public static final SearchHistoryQuery_ResponseAdapter INSTANCE = new SearchHistoryQuery_ResponseAdapter();

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$AverageOverallRating;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$AverageOverallRating;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$AverageOverallRating;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$AverageOverallRating;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class AverageOverallRating implements InterfaceC46460a<SearchHistoryQuery.AverageOverallRating> {

        @NotNull
        public static final AverageOverallRating INSTANCE = new AverageOverallRating();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("formatted", "raw");

        private AverageOverallRating() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.AverageOverallRating fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            Double dFromJson = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    dFromJson = C46463b.f186409c.fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "formatted");
                throw new KotlinNothingValueException();
            }
            if (dFromJson != null) {
                return new SearchHistoryQuery.AverageOverallRating(strFromJson, dFromJson.doubleValue());
            }
            C46471f.m146418a(reader, "raw");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.AverageOverallRating value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("formatted");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getFormatted());
            writer.mo193593r0("raw");
            C46463b.f186409c.toJson(writer, customScalarAdapters, Double.valueOf(value.getRaw()));
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$CarImage;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$CarImage;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$CarImage;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$CarImage;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CarImage implements InterfaceC46460a<SearchHistoryQuery.CarImage> {

        @NotNull
        public static final CarImage INSTANCE = new CarImage();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private CarImage() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.CarImage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            UrlImage urlImageFromJson = UrlImageImpl_ResponseAdapter.UrlImage.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new SearchHistoryQuery.CarImage(strFromJson, urlImageFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.CarImage value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            UrlImageImpl_ResponseAdapter.UrlImage.INSTANCE.toJson(writer, customScalarAdapters, value.getUrlImage());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$CheckinDate;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$CheckinDate;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$CheckinDate;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$CheckinDate;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CheckinDate implements InterfaceC46460a<SearchHistoryQuery.CheckinDate> {

        @NotNull
        public static final CheckinDate INSTANCE = new CheckinDate();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("epochSeconds");

        private CheckinDate() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.CheckinDate fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new SearchHistoryQuery.CheckinDate(strFromJson);
            }
            C46471f.m146418a(reader, "epochSeconds");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.CheckinDate value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("epochSeconds");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getEpochSeconds());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$CheckoutDate;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$CheckoutDate;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$CheckoutDate;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$CheckoutDate;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CheckoutDate implements InterfaceC46460a<SearchHistoryQuery.CheckoutDate> {

        @NotNull
        public static final CheckoutDate INSTANCE = new CheckoutDate();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("epochSeconds");

        private CheckoutDate() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.CheckoutDate fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new SearchHistoryQuery.CheckoutDate(strFromJson);
            }
            C46471f.m146418a(reader, "epochSeconds");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.CheckoutDate value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("epochSeconds");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getEpochSeconds());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$Customer;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Customer;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Customer;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Customer;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Customer implements InterfaceC46460a<SearchHistoryQuery.Customer> {

        @NotNull
        public static final Customer INSTANCE = new Customer();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e(SearchHistoryQuery.OPERATION_NAME);

        private Customer() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.Customer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            List list = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(SearchHistory.INSTANCE, false, 1, null))).fromJson(reader, customScalarAdapters);
            }
            return new SearchHistoryQuery.Customer(list);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.Customer value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(SearchHistoryQuery.OPERATION_NAME);
            C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(SearchHistory.INSTANCE, false, 1, null))).toJson(writer, customScalarAdapters, value.getSearchHistory());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$Data;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Data;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Data;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Data;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Data implements InterfaceC46460a<SearchHistoryQuery.Data> {

        @NotNull
        public static final Data INSTANCE = new Data();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("customer");

        private Data() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.Data fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            SearchHistoryQuery.Customer customer = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                customer = (SearchHistoryQuery.Customer) C46463b.m146340d(Customer.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
            }
            if (customer != null) {
                return new SearchHistoryQuery.Data(customer);
            }
            C46471f.m146418a(reader, "customer");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.Data value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("customer");
            C46463b.m146340d(Customer.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getCustomer());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$DropOffRegionDetail;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$DropOffRegionDetail;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$DropOffRegionDetail;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$DropOffRegionDetail;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DropOffRegionDetail implements InterfaceC46460a<SearchHistoryQuery.DropOffRegionDetail> {

        @NotNull
        public static final DropOffRegionDetail INSTANCE = new DropOffRegionDetail();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("fullName");

        private DropOffRegionDetail() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.DropOffRegionDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new SearchHistoryQuery.DropOffRegionDetail(strFromJson);
            }
            C46471f.m146418a(reader, "fullName");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.DropOffRegionDetail value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("fullName");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getFullName());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$EndDate;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$EndDate;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$EndDate;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$EndDate;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class EndDate implements InterfaceC46460a<SearchHistoryQuery.EndDate> {

        @NotNull
        public static final EndDate INSTANCE = new EndDate();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("epochSeconds");

        private EndDate() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.EndDate fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new SearchHistoryQuery.EndDate(strFromJson);
            }
            C46471f.m146418a(reader, "epochSeconds");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.EndDate value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("epochSeconds");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getEpochSeconds());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$Featured;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Featured;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Featured;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Featured;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Featured implements InterfaceC46460a<SearchHistoryQuery.Featured> {

        @NotNull
        public static final Featured INSTANCE = new Featured();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Featured() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.Featured fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            UrlImage urlImageFromJson = UrlImageImpl_ResponseAdapter.UrlImage.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new SearchHistoryQuery.Featured(strFromJson, urlImageFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.Featured value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            UrlImageImpl_ResponseAdapter.UrlImage.INSTANCE.toJson(writer, customScalarAdapters, value.getUrlImage());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$FlightPassengers;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$FlightPassengers;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$FlightPassengers;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$FlightPassengers;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FlightPassengers implements InterfaceC46460a<SearchHistoryQuery.FlightPassengers> {

        @NotNull
        public static final FlightPassengers INSTANCE = new FlightPassengers();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("adults", "agesOfChildren");

        private FlightPassengers() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.FlightPassengers fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Integer numFromJson = null;
            List list = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        return new SearchHistoryQuery.FlightPassengers(numFromJson, list);
                    }
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186408b)).fromJson(reader, customScalarAdapters);
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.FlightPassengers value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("adults");
            C46463b.f186417k.toJson(writer, customScalarAdapters, value.getAdults());
            writer.mo193593r0("agesOfChildren");
            C46463b.m146338b(C46463b.m146337a(C46463b.f186408b)).toJson(writer, customScalarAdapters, value.getAgesOfChildren());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$Gallery;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Gallery;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Gallery;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Gallery;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Gallery implements InterfaceC46460a<SearchHistoryQuery.Gallery> {

        @NotNull
        public static final Gallery INSTANCE = new Gallery();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("featured");

        private Gallery() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.Gallery fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            SearchHistoryQuery.Featured featured = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                featured = (SearchHistoryQuery.Featured) C46463b.m146338b(C46463b.m146339c(Featured.INSTANCE, true)).fromJson(reader, customScalarAdapters);
            }
            return new SearchHistoryQuery.Gallery(featured);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.Gallery value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("featured");
            C46463b.m146338b(C46463b.m146339c(Featured.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getFeatured());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$ImageUrl;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$ImageUrl;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$ImageUrl;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$ImageUrl;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ImageUrl implements InterfaceC46460a<SearchHistoryQuery.ImageUrl> {

        @NotNull
        public static final ImageUrl INSTANCE = new ImageUrl();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private ImageUrl() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.ImageUrl fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            UrlImage urlImageFromJson = UrlImageImpl_ResponseAdapter.UrlImage.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new SearchHistoryQuery.ImageUrl(strFromJson, urlImageFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.ImageUrl value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            UrlImageImpl_ResponseAdapter.UrlImage.INSTANCE.toJson(writer, customScalarAdapters, value.getUrlImage());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$Item;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Item;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Item;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Item;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Item implements InterfaceC46460a<SearchHistoryQuery.Item> {

        @NotNull
        public static final Item INSTANCE = new Item();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "startDate", "endDate", "lastViewedDate", "productInfo");

        private Item() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.Item fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            SearchHistoryQuery.StartDate startDate = null;
            SearchHistoryQuery.EndDate endDate = null;
            SearchHistoryQuery.LastViewedDate lastViewedDate = null;
            SearchHistoryQuery.ProductInfo productInfo = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    startDate = (SearchHistoryQuery.StartDate) C46463b.m146340d(StartDate.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 2) {
                    endDate = (SearchHistoryQuery.EndDate) C46463b.m146340d(EndDate.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 3) {
                    lastViewedDate = (SearchHistoryQuery.LastViewedDate) C46463b.m146340d(LastViewedDate.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 4) {
                        break;
                    }
                    productInfo = (SearchHistoryQuery.ProductInfo) C46463b.m146338b(C46463b.m146339c(ProductInfo.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                }
            }
            if (startDate == null) {
                C46471f.m146418a(reader, "startDate");
                throw new KotlinNothingValueException();
            }
            if (endDate == null) {
                C46471f.m146418a(reader, "endDate");
                throw new KotlinNothingValueException();
            }
            if (lastViewedDate != null) {
                return new SearchHistoryQuery.Item(strFromJson, startDate, endDate, lastViewedDate, productInfo);
            }
            C46471f.m146418a(reader, "lastViewedDate");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.Item value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("id");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getId());
            writer.mo193593r0("startDate");
            C46463b.m146340d(StartDate.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getStartDate());
            writer.mo193593r0("endDate");
            C46463b.m146340d(EndDate.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getEndDate());
            writer.mo193593r0("lastViewedDate");
            C46463b.m146340d(LastViewedDate.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getLastViewedDate());
            writer.mo193593r0("productInfo");
            C46463b.m146338b(C46463b.m146339c(ProductInfo.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getProductInfo());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$LastViewedDate;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$LastViewedDate;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$LastViewedDate;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$LastViewedDate;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LastViewedDate implements InterfaceC46460a<SearchHistoryQuery.LastViewedDate> {

        @NotNull
        public static final LastViewedDate INSTANCE = new LastViewedDate();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("epochSeconds");

        private LastViewedDate() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.LastViewedDate fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new SearchHistoryQuery.LastViewedDate(strFromJson);
            }
            C46471f.m146418a(reader, "epochSeconds");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.LastViewedDate value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("epochSeconds");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getEpochSeconds());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$OnHistoryActivityDetail;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$OnHistoryActivityDetail;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$OnHistoryActivityDetail;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$OnHistoryActivityDetail;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnHistoryActivityDetail implements InterfaceC46460a<SearchHistoryQuery.OnHistoryActivityDetail> {

        @NotNull
        public static final OnHistoryActivityDetail INSTANCE = new OnHistoryActivityDetail();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "imageUrl", "name", "regionDetail");

        private OnHistoryActivityDetail() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.OnHistoryActivityDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Integer numFromJson = null;
            SearchHistoryQuery.ImageUrl imageUrl = null;
            String strFromJson = null;
            SearchHistoryQuery.RegionDetail1 regionDetail1 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    imageUrl = (SearchHistoryQuery.ImageUrl) C46463b.m146338b(C46463b.m146339c(ImageUrl.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 2) {
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 3) {
                        return new SearchHistoryQuery.OnHistoryActivityDetail(numFromJson, imageUrl, strFromJson, regionDetail1);
                    }
                    regionDetail1 = (SearchHistoryQuery.RegionDetail1) C46463b.m146338b(C46463b.m146339c(RegionDetail1.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.OnHistoryActivityDetail value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("id");
            C46463b.f186417k.toJson(writer, customScalarAdapters, value.getId());
            writer.mo193593r0("imageUrl");
            C46463b.m146338b(C46463b.m146339c(ImageUrl.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getImageUrl());
            writer.mo193593r0("name");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getName());
            writer.mo193593r0("regionDetail");
            C46463b.m146338b(C46463b.m146339c(RegionDetail1.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getRegionDetail());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$OnHistoryCarDetail;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$OnHistoryCarDetail;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$OnHistoryCarDetail;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$OnHistoryCarDetail;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnHistoryCarDetail implements InterfaceC46460a<SearchHistoryQuery.OnHistoryCarDetail> {

        @NotNull
        public static final OnHistoryCarDetail INSTANCE = new OnHistoryCarDetail();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("carCategory", "carType", "carVendor", "dropOffRegionId", "carImage", "periodPrice", "piid", "searchKey", "pickUpRegionDetail", "dropOffRegionDetail");

        private OnHistoryCarDetail() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.OnHistoryCarDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            String strFromJson2 = null;
            String strFromJson3 = null;
            String strFromJson4 = null;
            SearchHistoryQuery.CarImage carImage = null;
            SearchHistoryQuery.PeriodPrice periodPrice = null;
            String strFromJson5 = null;
            String strFromJson6 = null;
            SearchHistoryQuery.PickUpRegionDetail pickUpRegionDetail = null;
            SearchHistoryQuery.DropOffRegionDetail dropOffRegionDetail = null;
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
                        carImage = (SearchHistoryQuery.CarImage) C46463b.m146338b(C46463b.m146339c(CarImage.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                        break;
                    case 5:
                        periodPrice = (SearchHistoryQuery.PeriodPrice) C46463b.m146338b(C46463b.m146340d(PeriodPrice.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        break;
                    case 6:
                        strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 7:
                        strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 8:
                        pickUpRegionDetail = (SearchHistoryQuery.PickUpRegionDetail) C46463b.m146338b(C46463b.m146340d(PickUpRegionDetail.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        break;
                    case 9:
                        dropOffRegionDetail = (SearchHistoryQuery.DropOffRegionDetail) C46463b.m146338b(C46463b.m146340d(DropOffRegionDetail.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        break;
                    default:
                        return new SearchHistoryQuery.OnHistoryCarDetail(strFromJson, strFromJson2, strFromJson3, strFromJson4, carImage, periodPrice, strFromJson5, strFromJson6, pickUpRegionDetail, dropOffRegionDetail);
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.OnHistoryCarDetail value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("carCategory");
            C46496r0<String> c46496r0 = C46463b.f186415i;
            c46496r0.toJson(writer, customScalarAdapters, value.getCarCategory());
            writer.mo193593r0("carType");
            c46496r0.toJson(writer, customScalarAdapters, value.getCarType());
            writer.mo193593r0("carVendor");
            c46496r0.toJson(writer, customScalarAdapters, value.getCarVendor());
            writer.mo193593r0("dropOffRegionId");
            c46496r0.toJson(writer, customScalarAdapters, value.getDropOffRegionId());
            writer.mo193593r0("carImage");
            C46463b.m146338b(C46463b.m146339c(CarImage.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getCarImage());
            writer.mo193593r0("periodPrice");
            C46463b.m146338b(C46463b.m146340d(PeriodPrice.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getPeriodPrice());
            writer.mo193593r0("piid");
            c46496r0.toJson(writer, customScalarAdapters, value.getPiid());
            writer.mo193593r0("searchKey");
            c46496r0.toJson(writer, customScalarAdapters, value.getSearchKey());
            writer.mo193593r0("pickUpRegionDetail");
            C46463b.m146338b(C46463b.m146340d(PickUpRegionDetail.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getPickUpRegionDetail());
            writer.mo193593r0("dropOffRegionDetail");
            C46463b.m146338b(C46463b.m146340d(DropOffRegionDetail.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getDropOffRegionDetail());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$OnHistoryFlightDetail;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$OnHistoryFlightDetail;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$OnHistoryFlightDetail;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$OnHistoryFlightDetail;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnHistoryFlightDetail implements InterfaceC46460a<SearchHistoryQuery.OnHistoryFlightDetail> {

        @NotNull
        public static final OnHistoryFlightDetail INSTANCE = new OnHistoryFlightDetail();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("destinationAirportCode", "flightPassengers", "originAirportCode", "routeType");

        private OnHistoryFlightDetail() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.OnHistoryFlightDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            SearchHistoryQuery.FlightPassengers flightPassengers = null;
            String strFromJson2 = null;
            String strFromJson3 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    flightPassengers = (SearchHistoryQuery.FlightPassengers) C46463b.m146338b(C46463b.m146340d(FlightPassengers.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 2) {
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 3) {
                        return new SearchHistoryQuery.OnHistoryFlightDetail(strFromJson, flightPassengers, strFromJson2, strFromJson3);
                    }
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.OnHistoryFlightDetail value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("destinationAirportCode");
            C46496r0<String> c46496r0 = C46463b.f186415i;
            c46496r0.toJson(writer, customScalarAdapters, value.getDestinationAirportCode());
            writer.mo193593r0("flightPassengers");
            C46463b.m146338b(C46463b.m146340d(FlightPassengers.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getFlightPassengers());
            writer.mo193593r0("originAirportCode");
            c46496r0.toJson(writer, customScalarAdapters, value.getOriginAirportCode());
            writer.mo193593r0("routeType");
            c46496r0.toJson(writer, customScalarAdapters, value.getRouteType());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$OnHistoryPropertyDetail;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$OnHistoryPropertyDetail;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$OnHistoryPropertyDetail;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$OnHistoryPropertyDetail;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnHistoryPropertyDetail implements InterfaceC46460a<SearchHistoryQuery.OnHistoryPropertyDetail> {

        @NotNull
        public static final OnHistoryPropertyDetail INSTANCE = new OnHistoryPropertyDetail();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("propertyId", "checkinDate", "checkoutDate", OTUXParamsKeys.OT_UX_SUMMARY, "regionDetail", "gallery", "reviewInfo", "roomOccupants");

        private OnHistoryPropertyDetail() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.OnHistoryPropertyDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            SearchHistoryQuery.CheckinDate checkinDate = null;
            SearchHistoryQuery.CheckoutDate checkoutDate = null;
            SearchHistoryQuery.Summary summary = null;
            SearchHistoryQuery.RegionDetail regionDetail = null;
            SearchHistoryQuery.Gallery gallery = null;
            SearchHistoryQuery.ReviewInfo reviewInfo = null;
            List list = null;
            while (true) {
                switch (reader.selectName(RESPONSE_NAMES)) {
                    case 0:
                        strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 1:
                        checkinDate = (SearchHistoryQuery.CheckinDate) C46463b.m146340d(CheckinDate.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                        break;
                    case 2:
                        checkoutDate = (SearchHistoryQuery.CheckoutDate) C46463b.m146340d(CheckoutDate.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                        break;
                    case 3:
                        summary = (SearchHistoryQuery.Summary) C46463b.m146338b(C46463b.m146340d(Summary.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        break;
                    case 4:
                        regionDetail = (SearchHistoryQuery.RegionDetail) C46463b.m146338b(C46463b.m146339c(RegionDetail.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                        break;
                    case 5:
                        gallery = (SearchHistoryQuery.Gallery) C46463b.m146338b(C46463b.m146340d(Gallery.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        break;
                    case 6:
                        reviewInfo = (SearchHistoryQuery.ReviewInfo) C46463b.m146338b(C46463b.m146340d(ReviewInfo.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        break;
                    case 7:
                        list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(RoomOccupant.INSTANCE, false, 1, null))).fromJson(reader, customScalarAdapters);
                        break;
                    default:
                        if (checkinDate == null) {
                            C46471f.m146418a(reader, "checkinDate");
                            throw new KotlinNothingValueException();
                        }
                        if (checkoutDate != null) {
                            return new SearchHistoryQuery.OnHistoryPropertyDetail(strFromJson, checkinDate, checkoutDate, summary, regionDetail, gallery, reviewInfo, list);
                        }
                        C46471f.m146418a(reader, "checkoutDate");
                        throw new KotlinNothingValueException();
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.OnHistoryPropertyDetail value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("propertyId");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getPropertyId());
            writer.mo193593r0("checkinDate");
            C46463b.m146340d(CheckinDate.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getCheckinDate());
            writer.mo193593r0("checkoutDate");
            C46463b.m146340d(CheckoutDate.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getCheckoutDate());
            writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
            C46463b.m146338b(C46463b.m146340d(Summary.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getSummary());
            writer.mo193593r0("regionDetail");
            C46463b.m146338b(C46463b.m146339c(RegionDetail.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getRegionDetail());
            writer.mo193593r0("gallery");
            C46463b.m146338b(C46463b.m146340d(Gallery.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getGallery());
            writer.mo193593r0("reviewInfo");
            C46463b.m146338b(C46463b.m146340d(ReviewInfo.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewInfo());
            writer.mo193593r0("roomOccupants");
            C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(RoomOccupant.INSTANCE, false, 1, null))).toJson(writer, customScalarAdapters, value.getRoomOccupants());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$PeriodPrice;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$PeriodPrice;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$PeriodPrice;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$PeriodPrice;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PeriodPrice implements InterfaceC46460a<SearchHistoryQuery.PeriodPrice> {

        @NotNull
        public static final PeriodPrice INSTANCE = new PeriodPrice();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("formatted");

        private PeriodPrice() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.PeriodPrice fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new SearchHistoryQuery.PeriodPrice(strFromJson);
            }
            C46471f.m146418a(reader, "formatted");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.PeriodPrice value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("formatted");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getFormatted());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$PickUpRegionDetail;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$PickUpRegionDetail;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$PickUpRegionDetail;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$PickUpRegionDetail;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PickUpRegionDetail implements InterfaceC46460a<SearchHistoryQuery.PickUpRegionDetail> {

        @NotNull
        public static final PickUpRegionDetail INSTANCE = new PickUpRegionDetail();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("fullName");

        private PickUpRegionDetail() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.PickUpRegionDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new SearchHistoryQuery.PickUpRegionDetail(strFromJson);
            }
            C46471f.m146418a(reader, "fullName");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.PickUpRegionDetail value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("fullName");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getFullName());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$ProductInfo;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$ProductInfo;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$ProductInfo;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$ProductInfo;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ProductInfo implements InterfaceC46460a<SearchHistoryQuery.ProductInfo> {

        @NotNull
        public static final ProductInfo INSTANCE = new ProductInfo();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "regionId");

        private ProductInfo() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.ProductInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            SearchHistoryQuery.OnHistoryPropertyDetail onHistoryPropertyDetailFromJson;
            SearchHistoryQuery.OnHistoryActivityDetail onHistoryActivityDetailFromJson;
            SearchHistoryQuery.OnHistoryCarDetail onHistoryCarDetailFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            SearchHistoryQuery.OnHistoryFlightDetail onHistoryFlightDetailFromJson = null;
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
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            if (C46487n.m146445c(C46487n.m146453k("HistoryPropertyDetail"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                onHistoryPropertyDetailFromJson = OnHistoryPropertyDetail.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                onHistoryPropertyDetailFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("HistoryActivityDetail"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                onHistoryActivityDetailFromJson = OnHistoryActivityDetail.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                onHistoryActivityDetailFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("HistoryCarDetail"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                onHistoryCarDetailFromJson = OnHistoryCarDetail.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                onHistoryCarDetailFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("HistoryFlightDetail"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                onHistoryFlightDetailFromJson = OnHistoryFlightDetail.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new SearchHistoryQuery.ProductInfo(strFromJson, strFromJson2, onHistoryPropertyDetailFromJson, onHistoryActivityDetailFromJson, onHistoryCarDetailFromJson, onHistoryFlightDetailFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.ProductInfo value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            writer.mo193593r0("regionId");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getRegionId());
            if (value.getOnHistoryPropertyDetail() != null) {
                OnHistoryPropertyDetail.INSTANCE.toJson(writer, customScalarAdapters, value.getOnHistoryPropertyDetail());
            }
            if (value.getOnHistoryActivityDetail() != null) {
                OnHistoryActivityDetail.INSTANCE.toJson(writer, customScalarAdapters, value.getOnHistoryActivityDetail());
            }
            if (value.getOnHistoryCarDetail() != null) {
                OnHistoryCarDetail.INSTANCE.toJson(writer, customScalarAdapters, value.getOnHistoryCarDetail());
            }
            if (value.getOnHistoryFlightDetail() != null) {
                OnHistoryFlightDetail.INSTANCE.toJson(writer, customScalarAdapters, value.getOnHistoryFlightDetail());
            }
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$RegionDetail;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$RegionDetail;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$RegionDetail;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$RegionDetail;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RegionDetail implements InterfaceC46460a<SearchHistoryQuery.RegionDetail> {

        @NotNull
        public static final RegionDetail INSTANCE = new RegionDetail();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private RegionDetail() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.RegionDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            Region regionFromJson = RegionImpl_ResponseAdapter.Region.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new SearchHistoryQuery.RegionDetail(strFromJson, regionFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.RegionDetail value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            RegionImpl_ResponseAdapter.Region.INSTANCE.toJson(writer, customScalarAdapters, value.getRegion());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$RegionDetail1;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$RegionDetail1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$RegionDetail1;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$RegionDetail1;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RegionDetail1 implements InterfaceC46460a<SearchHistoryQuery.RegionDetail1> {

        @NotNull
        public static final RegionDetail1 INSTANCE = new RegionDetail1();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private RegionDetail1() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.RegionDetail1 fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            Region regionFromJson = RegionImpl_ResponseAdapter.Region.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new SearchHistoryQuery.RegionDetail1(strFromJson, regionFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.RegionDetail1 value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            RegionImpl_ResponseAdapter.Region.INSTANCE.toJson(writer, customScalarAdapters, value.getRegion());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$ReviewInfo;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$ReviewInfo;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$ReviewInfo;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$ReviewInfo;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ReviewInfo implements InterfaceC46460a<SearchHistoryQuery.ReviewInfo> {

        @NotNull
        public static final ReviewInfo INSTANCE = new ReviewInfo();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e(OTUXParamsKeys.OT_UX_SUMMARY);

        private ReviewInfo() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.ReviewInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            SearchHistoryQuery.Summary1 summary1 = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                summary1 = (SearchHistoryQuery.Summary1) C46463b.m146340d(Summary1.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
            }
            if (summary1 != null) {
                return new SearchHistoryQuery.ReviewInfo(summary1);
            }
            C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_SUMMARY);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.ReviewInfo value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
            C46463b.m146340d(Summary1.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getSummary());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$RoomOccupant;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$RoomOccupant;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$RoomOccupant;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$RoomOccupant;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RoomOccupant implements InterfaceC46460a<SearchHistoryQuery.RoomOccupant> {

        @NotNull
        public static final RoomOccupant INSTANCE = new RoomOccupant();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("adults", "agesOfChildren", "totalOccupants");

        private RoomOccupant() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.RoomOccupant fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Integer numFromJson = null;
            List list = null;
            Integer numFromJson2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186408b)).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 2) {
                        return new SearchHistoryQuery.RoomOccupant(numFromJson, list, numFromJson2);
                    }
                    numFromJson2 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.RoomOccupant value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("adults");
            C46496r0<Integer> c46496r0 = C46463b.f186417k;
            c46496r0.toJson(writer, customScalarAdapters, value.getAdults());
            writer.mo193593r0("agesOfChildren");
            C46463b.m146338b(C46463b.m146337a(C46463b.f186408b)).toJson(writer, customScalarAdapters, value.getAgesOfChildren());
            writer.mo193593r0("totalOccupants");
            c46496r0.toJson(writer, customScalarAdapters, value.getTotalOccupants());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$SearchHistory;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$SearchHistory;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$SearchHistory;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$SearchHistory;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SearchHistory implements InterfaceC46460a<SearchHistoryQuery.SearchHistory> {

        @NotNull
        public static final SearchHistory INSTANCE = new SearchHistory();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("type", "items");

        private SearchHistory() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.SearchHistory fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            HistoryType historyType = null;
            List list = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    historyType = (HistoryType) C46463b.m146338b(HistoryType_ResponseAdapter.INSTANCE).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        return new SearchHistoryQuery.SearchHistory(historyType, list);
                    }
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146338b(C46463b.m146340d(Item.INSTANCE, false, 1, null)))).fromJson(reader, customScalarAdapters);
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.SearchHistory value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("type");
            C46463b.m146338b(HistoryType_ResponseAdapter.INSTANCE).toJson(writer, customScalarAdapters, value.getType());
            writer.mo193593r0("items");
            C46463b.m146338b(C46463b.m146337a(C46463b.m146338b(C46463b.m146340d(Item.INSTANCE, false, 1, null)))).toJson(writer, customScalarAdapters, value.getItems());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$StartDate;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$StartDate;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$StartDate;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$StartDate;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class StartDate implements InterfaceC46460a<SearchHistoryQuery.StartDate> {

        @NotNull
        public static final StartDate INSTANCE = new StartDate();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("epochSeconds");

        private StartDate() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.StartDate fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new SearchHistoryQuery.StartDate(strFromJson);
            }
            C46471f.m146418a(reader, "epochSeconds");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.StartDate value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("epochSeconds");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getEpochSeconds());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$Summary;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Summary;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Summary;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Summary;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Summary implements InterfaceC46460a<SearchHistoryQuery.Summary> {

        @NotNull
        public static final Summary INSTANCE = new Summary();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "name");

        private Summary() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.Summary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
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
                C46471f.m146418a(reader, "id");
                throw new KotlinNothingValueException();
            }
            if (strFromJson2 != null) {
                return new SearchHistoryQuery.Summary(strFromJson, strFromJson2);
            }
            C46471f.m146418a(reader, "name");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.Summary value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("id");
            InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
            writer.mo193593r0("name");
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$Summary1;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Summary1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Summary1;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$Summary1;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Summary1 implements InterfaceC46460a<SearchHistoryQuery.Summary1> {

        @NotNull
        public static final Summary1 INSTANCE = new Summary1();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("averageOverallRating", "totalCount");

        private Summary1() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.Summary1 fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            SearchHistoryQuery.AverageOverallRating averageOverallRating = null;
            SearchHistoryQuery.TotalCount totalCount = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    averageOverallRating = (SearchHistoryQuery.AverageOverallRating) C46463b.m146340d(AverageOverallRating.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    totalCount = (SearchHistoryQuery.TotalCount) C46463b.m146340d(TotalCount.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                }
            }
            if (averageOverallRating == null) {
                C46471f.m146418a(reader, "averageOverallRating");
                throw new KotlinNothingValueException();
            }
            if (totalCount != null) {
                return new SearchHistoryQuery.Summary1(averageOverallRating, totalCount);
            }
            C46471f.m146418a(reader, "totalCount");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.Summary1 value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("averageOverallRating");
            C46463b.m146340d(AverageOverallRating.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getAverageOverallRating());
            writer.mo193593r0("totalCount");
            C46463b.m146340d(TotalCount.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getTotalCount());
        }
    }

    /* compiled from: SearchHistoryQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SearchHistoryQuery_ResponseAdapter$TotalCount;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$TotalCount;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SearchHistoryQuery$TotalCount;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SearchHistoryQuery$TotalCount;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TotalCount implements InterfaceC46460a<SearchHistoryQuery.TotalCount> {

        @NotNull
        public static final TotalCount INSTANCE = new TotalCount();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("raw");

        private TotalCount() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SearchHistoryQuery.TotalCount fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Double dFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                dFromJson = C46463b.f186409c.fromJson(reader, customScalarAdapters);
            }
            if (dFromJson != null) {
                return new SearchHistoryQuery.TotalCount(dFromJson.doubleValue());
            }
            C46471f.m146418a(reader, "raw");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchHistoryQuery.TotalCount value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("raw");
            C46463b.f186409c.toJson(writer, customScalarAdapters, Double.valueOf(value.getRaw()));
        }
    }

    private SearchHistoryQuery_ResponseAdapter() {
    }
}

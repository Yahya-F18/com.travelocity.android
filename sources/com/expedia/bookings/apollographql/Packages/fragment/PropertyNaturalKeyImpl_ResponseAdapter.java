package com.expedia.bookings.apollographql.Packages.fragment;

import com.expedia.bookings.apollographql.Packages.fragment.PropertyNaturalKey;
import com.expedia.bookings.apollographql.fragment.DateFields;
import com.expedia.bookings.apollographql.fragment.DateFieldsImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.type.InventoryType;
import com.expedia.bookings.apollographql.type.ShoppingPathType;
import com.expedia.bookings.apollographql.type.adapter.InventoryType_ResponseAdapter;
import com.expedia.bookings.apollographql.type.adapter.ShoppingPathType_ResponseAdapter;
import com.expedia.bookings.growth.utils.ShareLogConstants;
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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyNaturalKeyImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKeyImpl_ResponseAdapter;", "", "<init>", "()V", "PropertyNaturalKey", "CheckIn", "CheckOut", "Room", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PropertyNaturalKeyImpl_ResponseAdapter {

    @NotNull
    public static final PropertyNaturalKeyImpl_ResponseAdapter INSTANCE = new PropertyNaturalKeyImpl_ResponseAdapter();

    /* compiled from: PropertyNaturalKeyImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKeyImpl_ResponseAdapter$CheckIn;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckIn;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckIn;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckIn;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CheckIn implements InterfaceC46460a<PropertyNaturalKey.CheckIn> {

        @NotNull
        public static final CheckIn INSTANCE = new CheckIn();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private CheckIn() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyNaturalKey.CheckIn fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            DateFields dateFieldsFromJson = DateFieldsImpl_ResponseAdapter.DateFields.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new PropertyNaturalKey.CheckIn(strFromJson, dateFieldsFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyNaturalKey.CheckIn value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            DateFieldsImpl_ResponseAdapter.DateFields.INSTANCE.toJson(writer, customScalarAdapters, value.getDateFields());
        }
    }

    /* compiled from: PropertyNaturalKeyImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKeyImpl_ResponseAdapter$CheckOut;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckOut;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckOut;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckOut;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CheckOut implements InterfaceC46460a<PropertyNaturalKey.CheckOut> {

        @NotNull
        public static final CheckOut INSTANCE = new CheckOut();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private CheckOut() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyNaturalKey.CheckOut fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            DateFields dateFieldsFromJson = DateFieldsImpl_ResponseAdapter.DateFields.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new PropertyNaturalKey.CheckOut(strFromJson, dateFieldsFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyNaturalKey.CheckOut value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            DateFieldsImpl_ResponseAdapter.DateFields.INSTANCE.toJson(writer, customScalarAdapters, value.getDateFields());
        }
    }

    /* compiled from: PropertyNaturalKeyImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKeyImpl_ResponseAdapter$PropertyNaturalKey;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PropertyNaturalKey implements InterfaceC46460a<com.expedia.bookings.apollographql.Packages.fragment.PropertyNaturalKey> {

        @NotNull
        public static final PropertyNaturalKey INSTANCE = new PropertyNaturalKey();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("checkIn", "checkOut", "id", "inventoryType", "noCreditCard", "ratePlanId", "ratePlanType", "roomTypeId", ShareLogConstants.ROOMS, "shoppingPath");

        private PropertyNaturalKey() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.Packages.fragment.PropertyNaturalKey fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            PropertyNaturalKey.CheckIn checkIn = null;
            PropertyNaturalKey.CheckOut checkOut = null;
            String strFromJson = null;
            InventoryType inventoryTypeFromJson = null;
            Boolean boolFromJson = null;
            String strFromJson2 = null;
            String strFromJson3 = null;
            String strFromJson4 = null;
            List listFromJson = null;
            ShoppingPathType shoppingPathType = null;
            while (true) {
                switch (reader.selectName(RESPONSE_NAMES)) {
                    case 0:
                        checkIn = (PropertyNaturalKey.CheckIn) C46463b.m146339c(CheckIn.INSTANCE, true).fromJson(reader, customScalarAdapters);
                        break;
                    case 1:
                        checkOut = (PropertyNaturalKey.CheckOut) C46463b.m146339c(CheckOut.INSTANCE, true).fromJson(reader, customScalarAdapters);
                        break;
                    case 2:
                        strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                        break;
                    case 3:
                        inventoryTypeFromJson = InventoryType_ResponseAdapter.INSTANCE.fromJson(reader, customScalarAdapters);
                        break;
                    case 4:
                        boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                        break;
                    case 5:
                        strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                        break;
                    case 6:
                        strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 7:
                        strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                        break;
                    case 8:
                        listFromJson = C46463b.m146337a(C46463b.m146340d(Room.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        break;
                    case 9:
                        shoppingPathType = (ShoppingPathType) C46463b.m146338b(ShoppingPathType_ResponseAdapter.INSTANCE).fromJson(reader, customScalarAdapters);
                        break;
                    default:
                        if (checkIn == null) {
                            C46471f.m146418a(reader, "checkIn");
                            throw new KotlinNothingValueException();
                        }
                        if (checkOut == null) {
                            C46471f.m146418a(reader, "checkOut");
                            throw new KotlinNothingValueException();
                        }
                        if (strFromJson == null) {
                            C46471f.m146418a(reader, "id");
                            throw new KotlinNothingValueException();
                        }
                        if (inventoryTypeFromJson == null) {
                            C46471f.m146418a(reader, "inventoryType");
                            throw new KotlinNothingValueException();
                        }
                        if (strFromJson2 == null) {
                            C46471f.m146418a(reader, "ratePlanId");
                            throw new KotlinNothingValueException();
                        }
                        if (strFromJson4 == null) {
                            C46471f.m146418a(reader, "roomTypeId");
                            throw new KotlinNothingValueException();
                        }
                        if (listFromJson != null) {
                            return new com.expedia.bookings.apollographql.Packages.fragment.PropertyNaturalKey(checkIn, checkOut, strFromJson, inventoryTypeFromJson, boolFromJson, strFromJson2, strFromJson3, strFromJson4, listFromJson, shoppingPathType);
                        }
                        C46471f.m146418a(reader, ShareLogConstants.ROOMS);
                        throw new KotlinNothingValueException();
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.Packages.fragment.PropertyNaturalKey value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("checkIn");
            C46463b.m146339c(CheckIn.INSTANCE, true).toJson(writer, customScalarAdapters, value.getCheckIn());
            writer.mo193593r0("checkOut");
            C46463b.m146339c(CheckOut.INSTANCE, true).toJson(writer, customScalarAdapters, value.getCheckOut());
            writer.mo193593r0("id");
            InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
            writer.mo193593r0("inventoryType");
            InventoryType_ResponseAdapter.INSTANCE.toJson(writer, customScalarAdapters, value.getInventoryType());
            writer.mo193593r0("noCreditCard");
            C46463b.f186418l.toJson(writer, customScalarAdapters, value.getNoCreditCard());
            writer.mo193593r0("ratePlanId");
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getRatePlanId());
            writer.mo193593r0("ratePlanType");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getRatePlanType());
            writer.mo193593r0("roomTypeId");
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getRoomTypeId());
            writer.mo193593r0(ShareLogConstants.ROOMS);
            C46463b.m146337a(C46463b.m146340d(Room.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getRooms());
            writer.mo193593r0("shoppingPath");
            C46463b.m146338b(ShoppingPathType_ResponseAdapter.INSTANCE).toJson(writer, customScalarAdapters, value.getShoppingPath());
        }
    }

    /* compiled from: PropertyNaturalKeyImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKeyImpl_ResponseAdapter$Room;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$Room;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$Room;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$Room;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Room implements InterfaceC46460a<PropertyNaturalKey.Room> {

        @NotNull
        public static final Room INSTANCE = new Room();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("childAges", "numberOfAdults");

        private Room() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PropertyNaturalKey.Room fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            List listFromJson = null;
            Integer numFromJson = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    listFromJson = C46463b.m146337a(C46463b.f186408b).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                }
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "childAges");
                throw new KotlinNothingValueException();
            }
            if (numFromJson != null) {
                return new PropertyNaturalKey.Room(listFromJson, numFromJson.intValue());
            }
            C46471f.m146418a(reader, "numberOfAdults");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyNaturalKey.Room value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("childAges");
            InterfaceC46460a<Integer> interfaceC46460a = C46463b.f186408b;
            C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.getChildAges());
            writer.mo193593r0("numberOfAdults");
            interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getNumberOfAdults()));
        }
    }

    private PropertyNaturalKeyImpl_ResponseAdapter() {
    }
}

package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.BasicSelect;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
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

/* compiled from: BasicSelectImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/BasicSelectImpl_ResponseAdapter;", "", "<init>", "()V", "BasicSelect", "Option", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BasicSelectImpl_ResponseAdapter {

    @NotNull
    public static final BasicSelectImpl_ResponseAdapter INSTANCE = new BasicSelectImpl_ResponseAdapter();

    /* compiled from: BasicSelectImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/BasicSelectImpl_ResponseAdapter$BasicSelect;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/BasicSelect;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/BasicSelect;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/BasicSelect;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class BasicSelect implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.BasicSelect> {

        @NotNull
        public static final BasicSelect INSTANCE = new BasicSelect();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q(UrlParamsAndKeys.optionsParam, "required", "readOnly", "disabled", "errorMessage", PillElement.JSON_PROPERTY_LABEL, "egdsElementId");

        private BasicSelect() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.BasicSelect fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Boolean bool;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Boolean boolFromJson = null;
            List listFromJson = null;
            Boolean boolFromJson2 = null;
            Boolean boolFromJson3 = null;
            String strFromJson = null;
            String strFromJson2 = null;
            String strFromJson3 = null;
            while (true) {
                switch (reader.selectName(RESPONSE_NAMES)) {
                    case 0:
                        listFromJson = C46463b.m146337a(C46463b.m146340d(Option.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                        boolFromJson = boolFromJson;
                        boolFromJson3 = boolFromJson3;
                        continue;
                    case 1:
                        bool = boolFromJson;
                        boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                        break;
                    case 2:
                        boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                        continue;
                    case 3:
                        bool = boolFromJson;
                        boolFromJson3 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                        break;
                    case 4:
                        bool = boolFromJson;
                        strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 5:
                        bool = boolFromJson;
                        strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                        break;
                    case 6:
                        bool = boolFromJson;
                        strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    default:
                        Boolean bool2 = boolFromJson;
                        if (listFromJson == null) {
                            C46471f.m146418a(reader, UrlParamsAndKeys.optionsParam);
                            throw new KotlinNothingValueException();
                        }
                        if (bool2 == null) {
                            C46471f.m146418a(reader, "readOnly");
                            throw new KotlinNothingValueException();
                        }
                        Boolean bool3 = boolFromJson3;
                        boolean zBooleanValue = bool2.booleanValue();
                        if (bool3 == null) {
                            C46471f.m146418a(reader, "disabled");
                            throw new KotlinNothingValueException();
                        }
                        boolean zBooleanValue2 = bool3.booleanValue();
                        if (strFromJson2 != null) {
                            return new com.expedia.bookings.apollographql.fragment.BasicSelect(listFromJson, boolFromJson2, zBooleanValue, zBooleanValue2, strFromJson, strFromJson2, strFromJson3);
                        }
                        C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                        throw new KotlinNothingValueException();
                }
                boolFromJson = bool;
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.BasicSelect value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(UrlParamsAndKeys.optionsParam);
            C46463b.m146337a(C46463b.m146340d(Option.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getOptions());
            writer.mo193593r0("required");
            C46463b.f186418l.toJson(writer, customScalarAdapters, value.getRequired());
            writer.mo193593r0("readOnly");
            InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
            interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getReadOnly()));
            writer.mo193593r0("disabled");
            interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getDisabled()));
            writer.mo193593r0("errorMessage");
            C46496r0<String> c46496r0 = C46463b.f186415i;
            c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
            writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getLabel());
            writer.mo193593r0("egdsElementId");
            c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        }
    }

    /* compiled from: BasicSelectImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/BasicSelectImpl_ResponseAdapter$Option;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/BasicSelect$Option;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/BasicSelect$Option;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/BasicSelect$Option;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Option implements InterfaceC46460a<BasicSelect.Option> {

        @NotNull
        public static final Option INSTANCE = new Option();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q(PillElement.JSON_PROPERTY_LABEL, "value", "selected");

        private Option() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public BasicSelect.Option fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            String strFromJson2 = null;
            Boolean boolFromJson = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 2) {
                        break;
                    }
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                throw new KotlinNothingValueException();
            }
            if (strFromJson2 != null) {
                return new BasicSelect.Option(strFromJson, strFromJson2, boolFromJson);
            }
            C46471f.m146418a(reader, "value");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BasicSelect.Option value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
            InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getLabel());
            writer.mo193593r0("value");
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getValue());
            writer.mo193593r0("selected");
            C46463b.f186418l.toJson(writer, customScalarAdapters, value.getSelected());
        }
    }

    private BasicSelectImpl_ResponseAdapter() {
    }
}

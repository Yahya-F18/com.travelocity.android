package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.ClientAnalyticsImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.EgdsBasicCheckBoxAPI;
import com.expedia.bookings.apollographql.type.EGDSCheckBoxState;
import com.expedia.bookings.apollographql.type.adapter.EGDSCheckBoxState_ResponseAdapter;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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

/* compiled from: EgdsBasicCheckBoxAPIImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPIImpl_ResponseAdapter;", "", "<init>", "()V", "EgdsBasicCheckBoxAPI", "CheckBoxLabel", "CheckedAnalytics", "UncheckedAnalytics", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class EgdsBasicCheckBoxAPIImpl_ResponseAdapter {

    @NotNull
    public static final EgdsBasicCheckBoxAPIImpl_ResponseAdapter INSTANCE = new EgdsBasicCheckBoxAPIImpl_ResponseAdapter();

    /* compiled from: EgdsBasicCheckBoxAPIImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPIImpl_ResponseAdapter$CheckBoxLabel;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckBoxLabel;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckBoxLabel;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckBoxLabel;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CheckBoxLabel implements InterfaceC46460a<EgdsBasicCheckBoxAPI.CheckBoxLabel> {

        @NotNull
        public static final CheckBoxLabel INSTANCE = new CheckBoxLabel();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e(TextNodeElement.JSON_PROPERTY_TEXT);

        private CheckBoxLabel() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public EgdsBasicCheckBoxAPI.CheckBoxLabel fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson != null) {
                return new EgdsBasicCheckBoxAPI.CheckBoxLabel(strFromJson);
            }
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsBasicCheckBoxAPI.CheckBoxLabel value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
        }
    }

    /* compiled from: EgdsBasicCheckBoxAPIImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPIImpl_ResponseAdapter$CheckedAnalytics;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckedAnalytics;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckedAnalytics;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$CheckedAnalytics;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CheckedAnalytics implements InterfaceC46460a<EgdsBasicCheckBoxAPI.CheckedAnalytics> {

        @NotNull
        public static final CheckedAnalytics INSTANCE = new CheckedAnalytics();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private CheckedAnalytics() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public EgdsBasicCheckBoxAPI.CheckedAnalytics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            ClientAnalytics clientAnalyticsFromJson = ClientAnalyticsImpl_ResponseAdapter.ClientAnalytics.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new EgdsBasicCheckBoxAPI.CheckedAnalytics(strFromJson, clientAnalyticsFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsBasicCheckBoxAPI.CheckedAnalytics value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            ClientAnalyticsImpl_ResponseAdapter.ClientAnalytics.INSTANCE.toJson(writer, customScalarAdapters, value.getClientAnalytics());
        }
    }

    /* compiled from: EgdsBasicCheckBoxAPIImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPIImpl_ResponseAdapter$EgdsBasicCheckBoxAPI;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class EgdsBasicCheckBoxAPI implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.EgdsBasicCheckBoxAPI> {

        @NotNull
        public static final EgdsBasicCheckBoxAPI INSTANCE = new EgdsBasicCheckBoxAPI();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("checkBoxDescription", "egdsElementId", "enabled", "errorMessage", "checkBoxLabel", "name", "isRequired", "state", "checkedAnalytics", "uncheckedAnalytics");

        private EgdsBasicCheckBoxAPI() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.EgdsBasicCheckBoxAPI fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Boolean bool;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Boolean boolFromJson = null;
            String strFromJson = null;
            String strFromJson2 = null;
            Boolean boolFromJson2 = null;
            String strFromJson3 = null;
            EgdsBasicCheckBoxAPI.CheckBoxLabel checkBoxLabel = null;
            String strFromJson4 = null;
            EGDSCheckBoxState eGDSCheckBoxStateFromJson = null;
            EgdsBasicCheckBoxAPI.CheckedAnalytics checkedAnalytics = null;
            EgdsBasicCheckBoxAPI.UncheckedAnalytics uncheckedAnalytics = null;
            while (true) {
                switch (reader.selectName(RESPONSE_NAMES)) {
                    case 0:
                        bool = boolFromJson;
                        strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 1:
                        bool = boolFromJson;
                        strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 2:
                        boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                        continue;
                    case 3:
                        bool = boolFromJson;
                        strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 4:
                        checkBoxLabel = (EgdsBasicCheckBoxAPI.CheckBoxLabel) C46463b.m146340d(CheckBoxLabel.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                        boolFromJson = boolFromJson;
                        boolFromJson2 = boolFromJson2;
                        continue;
                    case 5:
                        bool = boolFromJson;
                        strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                        break;
                    case 6:
                        bool = boolFromJson;
                        boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                        break;
                    case 7:
                        bool = boolFromJson;
                        eGDSCheckBoxStateFromJson = EGDSCheckBoxState_ResponseAdapter.INSTANCE.fromJson(reader, customScalarAdapters);
                        break;
                    case 8:
                        bool = boolFromJson;
                        checkedAnalytics = (EgdsBasicCheckBoxAPI.CheckedAnalytics) C46463b.m146338b(C46463b.m146339c(CheckedAnalytics.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                        break;
                    case 9:
                        bool = boolFromJson;
                        uncheckedAnalytics = (EgdsBasicCheckBoxAPI.UncheckedAnalytics) C46463b.m146338b(C46463b.m146339c(UncheckedAnalytics.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                        break;
                    default:
                        Boolean bool2 = boolFromJson;
                        if (bool2 == null) {
                            C46471f.m146418a(reader, "enabled");
                            throw new KotlinNothingValueException();
                        }
                        Boolean bool3 = boolFromJson2;
                        boolean zBooleanValue = bool2.booleanValue();
                        if (checkBoxLabel == null) {
                            C46471f.m146418a(reader, "checkBoxLabel");
                            throw new KotlinNothingValueException();
                        }
                        if (bool3 == null) {
                            C46471f.m146418a(reader, "isRequired");
                            throw new KotlinNothingValueException();
                        }
                        boolean zBooleanValue2 = bool3.booleanValue();
                        if (eGDSCheckBoxStateFromJson != null) {
                            return new com.expedia.bookings.apollographql.fragment.EgdsBasicCheckBoxAPI(strFromJson, strFromJson2, zBooleanValue, strFromJson3, checkBoxLabel, strFromJson4, zBooleanValue2, eGDSCheckBoxStateFromJson, checkedAnalytics, uncheckedAnalytics);
                        }
                        C46471f.m146418a(reader, "state");
                        throw new KotlinNothingValueException();
                }
                boolFromJson = bool;
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.EgdsBasicCheckBoxAPI value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("checkBoxDescription");
            C46496r0<String> c46496r0 = C46463b.f186415i;
            c46496r0.toJson(writer, customScalarAdapters, value.getCheckBoxDescription());
            writer.mo193593r0("egdsElementId");
            c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
            writer.mo193593r0("enabled");
            InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
            interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getEnabled()));
            writer.mo193593r0("errorMessage");
            c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
            writer.mo193593r0("checkBoxLabel");
            C46463b.m146340d(CheckBoxLabel.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getCheckBoxLabel());
            writer.mo193593r0("name");
            c46496r0.toJson(writer, customScalarAdapters, value.getName());
            writer.mo193593r0("isRequired");
            interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.isRequired()));
            writer.mo193593r0("state");
            EGDSCheckBoxState_ResponseAdapter.INSTANCE.toJson(writer, customScalarAdapters, value.getState());
            writer.mo193593r0("checkedAnalytics");
            C46463b.m146338b(C46463b.m146339c(CheckedAnalytics.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getCheckedAnalytics());
            writer.mo193593r0("uncheckedAnalytics");
            C46463b.m146338b(C46463b.m146339c(UncheckedAnalytics.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getUncheckedAnalytics());
        }
    }

    /* compiled from: EgdsBasicCheckBoxAPIImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPIImpl_ResponseAdapter$UncheckedAnalytics;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$UncheckedAnalytics;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$UncheckedAnalytics;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/EgdsBasicCheckBoxAPI$UncheckedAnalytics;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class UncheckedAnalytics implements InterfaceC46460a<EgdsBasicCheckBoxAPI.UncheckedAnalytics> {

        @NotNull
        public static final UncheckedAnalytics INSTANCE = new UncheckedAnalytics();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private UncheckedAnalytics() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public EgdsBasicCheckBoxAPI.UncheckedAnalytics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            ClientAnalytics clientAnalyticsFromJson = ClientAnalyticsImpl_ResponseAdapter.ClientAnalytics.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new EgdsBasicCheckBoxAPI.UncheckedAnalytics(strFromJson, clientAnalyticsFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsBasicCheckBoxAPI.UncheckedAnalytics value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            ClientAnalyticsImpl_ResponseAdapter.ClientAnalytics.INSTANCE.toJson(writer, customScalarAdapters, value.getClientAnalytics());
        }
    }

    private EgdsBasicCheckBoxAPIImpl_ResponseAdapter() {
    }
}

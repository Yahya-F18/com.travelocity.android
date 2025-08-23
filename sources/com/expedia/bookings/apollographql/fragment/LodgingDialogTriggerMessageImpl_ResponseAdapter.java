package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.ApiLodgingIconImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ClientSideAnalyticsImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.LodgingDialogTriggerMessage;
import com.expedia.bookings.apollographql.type.LodgingMessageTheme;
import com.expedia.bookings.apollographql.type.adapter.LodgingMessageTheme_ResponseAdapter;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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

/* compiled from: LodgingDialogTriggerMessageImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessageImpl_ResponseAdapter;", "", "<init>", "()V", "LodgingDialogTriggerMessage", "ClientSideAnalytics", "Icon", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LodgingDialogTriggerMessageImpl_ResponseAdapter {

    @NotNull
    public static final LodgingDialogTriggerMessageImpl_ResponseAdapter INSTANCE = new LodgingDialogTriggerMessageImpl_ResponseAdapter();

    /* compiled from: LodgingDialogTriggerMessageImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessageImpl_ResponseAdapter$ClientSideAnalytics;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessage$ClientSideAnalytics;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessage$ClientSideAnalytics;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessage$ClientSideAnalytics;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ClientSideAnalytics implements InterfaceC46460a<LodgingDialogTriggerMessage.ClientSideAnalytics> {

        @NotNull
        public static final ClientSideAnalytics INSTANCE = new ClientSideAnalytics();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private ClientSideAnalytics() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public LodgingDialogTriggerMessage.ClientSideAnalytics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            com.expedia.bookings.apollographql.fragment.ClientSideAnalytics clientSideAnalyticsFromJson = ClientSideAnalyticsImpl_ResponseAdapter.ClientSideAnalytics.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new LodgingDialogTriggerMessage.ClientSideAnalytics(strFromJson, clientSideAnalyticsFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingDialogTriggerMessage.ClientSideAnalytics value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            ClientSideAnalyticsImpl_ResponseAdapter.ClientSideAnalytics.INSTANCE.toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        }
    }

    /* compiled from: LodgingDialogTriggerMessageImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessageImpl_ResponseAdapter$Icon;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessage$Icon;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessage$Icon;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessage$Icon;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Icon implements InterfaceC46460a<LodgingDialogTriggerMessage.Icon> {

        @NotNull
        public static final Icon INSTANCE = new Icon();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Icon() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public LodgingDialogTriggerMessage.Icon fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            ApiLodgingIcon apiLodgingIconFromJson = ApiLodgingIconImpl_ResponseAdapter.ApiLodgingIcon.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new LodgingDialogTriggerMessage.Icon(strFromJson, apiLodgingIconFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingDialogTriggerMessage.Icon value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            ApiLodgingIconImpl_ResponseAdapter.ApiLodgingIcon.INSTANCE.toJson(writer, customScalarAdapters, value.getApiLodgingIcon());
        }
    }

    /* compiled from: LodgingDialogTriggerMessageImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessageImpl_ResponseAdapter$LodgingDialogTriggerMessage;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessage;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessage;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/LodgingDialogTriggerMessage;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LodgingDialogTriggerMessage implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.LodgingDialogTriggerMessage> {

        @NotNull
        public static final LodgingDialogTriggerMessage INSTANCE = new LodgingDialogTriggerMessage();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("clientSideAnalytics", IconElement.JSON_PROPERTY_ICON, "theme", "value", "secondaryValue");

        private LodgingDialogTriggerMessage() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.LodgingDialogTriggerMessage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            LodgingDialogTriggerMessage.ClientSideAnalytics clientSideAnalytics = null;
            LodgingDialogTriggerMessage.Icon icon = null;
            LodgingMessageTheme lodgingMessageTheme = null;
            String strFromJson = null;
            String strFromJson2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    clientSideAnalytics = (LodgingDialogTriggerMessage.ClientSideAnalytics) C46463b.m146338b(C46463b.m146339c(ClientSideAnalytics.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    icon = (LodgingDialogTriggerMessage.Icon) C46463b.m146338b(C46463b.m146339c(Icon.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 2) {
                    lodgingMessageTheme = (LodgingMessageTheme) C46463b.m146338b(LodgingMessageTheme_ResponseAdapter.INSTANCE).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 3) {
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 4) {
                        break;
                    }
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson != null) {
                return new com.expedia.bookings.apollographql.fragment.LodgingDialogTriggerMessage(clientSideAnalytics, icon, lodgingMessageTheme, strFromJson, strFromJson2);
            }
            C46471f.m146418a(reader, "value");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.LodgingDialogTriggerMessage value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("clientSideAnalytics");
            C46463b.m146338b(C46463b.m146339c(ClientSideAnalytics.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
            writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
            C46463b.m146338b(C46463b.m146339c(Icon.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getIcon());
            writer.mo193593r0("theme");
            C46463b.m146338b(LodgingMessageTheme_ResponseAdapter.INSTANCE).toJson(writer, customScalarAdapters, value.getTheme());
            writer.mo193593r0("value");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getValue());
            writer.mo193593r0("secondaryValue");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSecondaryValue());
        }
    }

    private LodgingDialogTriggerMessageImpl_ResponseAdapter() {
    }
}

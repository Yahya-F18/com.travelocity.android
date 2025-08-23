package com.expedia.bookings.apollographql.Property.fragment;

import com.expedia.bookings.apollographql.Property.fragment.MessagingActionData;
import com.expedia.bookings.apollographql.type.ActionDetailsType;
import com.expedia.bookings.apollographql.type.adapter.ActionDetailsType_ResponseAdapter;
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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: MessagingActionDataImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionDataImpl_ResponseAdapter;", "", "<init>", "()V", "MessagingActionData", "ActionDetails", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MessagingActionDataImpl_ResponseAdapter {

    @NotNull
    public static final MessagingActionDataImpl_ResponseAdapter INSTANCE = new MessagingActionDataImpl_ResponseAdapter();

    /* compiled from: MessagingActionDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionDataImpl_ResponseAdapter$ActionDetails;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData$ActionDetails;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData$ActionDetails;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData$ActionDetails;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ActionDetails implements InterfaceC46460a<MessagingActionData.ActionDetails> {

        @NotNull
        public static final ActionDetails INSTANCE = new ActionDetails();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("name");

        private ActionDetails() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public MessagingActionData.ActionDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            ActionDetailsType actionDetailsTypeFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                actionDetailsTypeFromJson = ActionDetailsType_ResponseAdapter.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            if (actionDetailsTypeFromJson != null) {
                return new MessagingActionData.ActionDetails(actionDetailsTypeFromJson);
            }
            C46471f.m146418a(reader, "name");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MessagingActionData.ActionDetails value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("name");
            ActionDetailsType_ResponseAdapter.INSTANCE.toJson(writer, customScalarAdapters, value.getName());
        }
    }

    /* compiled from: MessagingActionDataImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionDataImpl_ResponseAdapter$MessagingActionData;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class MessagingActionData implements InterfaceC46460a<com.expedia.bookings.apollographql.Property.fragment.MessagingActionData> {

        @NotNull
        public static final MessagingActionData INSTANCE = new MessagingActionData();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("linkUrl", TextNodeElement.JSON_PROPERTY_TEXT, "actionDetails");

        private MessagingActionData() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.Property.fragment.MessagingActionData fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            String strFromJson2 = null;
            MessagingActionData.ActionDetails actionDetails = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 2) {
                        break;
                    }
                    actionDetails = (MessagingActionData.ActionDetails) C46463b.m146338b(C46463b.m146340d(ActionDetails.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson != null) {
                return new com.expedia.bookings.apollographql.Property.fragment.MessagingActionData(strFromJson, strFromJson2, actionDetails);
            }
            C46471f.m146418a(reader, "linkUrl");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.Property.fragment.MessagingActionData value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("linkUrl");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getLinkUrl());
            writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getText());
            writer.mo193593r0("actionDetails");
            C46463b.m146338b(C46463b.m146340d(ActionDetails.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getActionDetails());
        }
    }

    private MessagingActionDataImpl_ResponseAdapter() {
    }
}

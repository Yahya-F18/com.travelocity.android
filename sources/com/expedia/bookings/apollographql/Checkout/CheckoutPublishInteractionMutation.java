package com.expedia.bookings.apollographql.Checkout;

import com.expedia.bookings.apollographql.Checkout.adapter.CheckoutPublishInteractionMutation_ResponseAdapter;
import com.expedia.bookings.apollographql.Checkout.adapter.CheckoutPublishInteractionMutation_VariablesAdapter;
import com.expedia.bookings.apollographql.Checkout.selections.CheckoutPublishInteractionMutationSelections;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.InteractionEventName;
import com.expedia.bookings.apollographql.type.Mutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: CheckoutPublishInteractionMutation.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004>?@=B_\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0003¢\u0006\u0004\b'\u0010$J\u0018\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0003¢\u0006\u0004\b(\u0010$J\u0018\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0003¢\u0006\u0004\b)\u0010$Jl\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b,\u0010\u000fJ\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00102\u001a\u00020\u00162\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00104\u001a\u0004\b5\u0010\"R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\b9\u0010&R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b:\u0010$R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u00106\u001a\u0004\b;\u0010$R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b<\u0010$¨\u0006A"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation;", "Lma/q0;", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$Data;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "context", "Lma/w0;", "", "errorToken", "Lcom/expedia/bookings/apollographql/type/InteractionEventName;", "eventName", "id", "sessionId", "tripId", "<init>", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lma/w0;Lcom/expedia/bookings/apollographql/type/InteractionEventName;Lma/w0;Lma/w0;Lma/w0;)V", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "component2", "()Lma/w0;", "component3", "()Lcom/expedia/bookings/apollographql/type/InteractionEventName;", "component4", "component5", "component6", "copy", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lma/w0;Lcom/expedia/bookings/apollographql/type/InteractionEventName;Lma/w0;Lma/w0;Lma/w0;)Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContext", "Lma/w0;", "getErrorToken", "Lcom/expedia/bookings/apollographql/type/InteractionEventName;", "getEventName", "getId", "getSessionId", "getTripId", "Companion", "Data", "PublishInteractionEvent", "FeedbackMessage", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CheckoutPublishInteractionMutation implements InterfaceC46494q0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "3064dd0c43cbd39f9543231e241c6c8bbadb6b0eeb992439f7557ae8c50fea61";

    @NotNull
    public static final String OPERATION_NAME = "CheckoutPublishInteraction";

    @NotNull
    private final ContextInput context;

    @NotNull
    private final AbstractC46506w0<String> errorToken;

    @NotNull
    private final InteractionEventName eventName;

    @NotNull
    private final AbstractC46506w0<String> id;

    @NotNull
    private final AbstractC46506w0<String> sessionId;

    @NotNull
    private final AbstractC46506w0<String> tripId;

    /* compiled from: CheckoutPublishInteractionMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "mutation CheckoutPublishInteraction($context: ContextInput!, $errorToken: String, $eventName: InteractionEventName!, $id: String, $sessionId: UUID, $tripId: String) { publishInteractionEvent(context: $context, errorToken: $errorToken, eventName: $eventName, id: $id, sessionId: $sessionId, tripId: $tripId) { feedbackMessage { text } uisPrimeMicroMessage } }";
        }

        private Companion() {
        }
    }

    /* compiled from: CheckoutPublishInteractionMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$Data;", "Lma/q0$a;", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$PublishInteractionEvent;", "publishInteractionEvent", "<init>", "(Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$PublishInteractionEvent;)V", "component1", "()Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$PublishInteractionEvent;", "copy", "(Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$PublishInteractionEvent;)Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$PublishInteractionEvent;", "getPublishInteractionEvent", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        @NotNull
        private final PublishInteractionEvent publishInteractionEvent;

        public Data(@NotNull PublishInteractionEvent publishInteractionEvent) {
            Intrinsics.checkNotNullParameter(publishInteractionEvent, "publishInteractionEvent");
            this.publishInteractionEvent = publishInteractionEvent;
        }

        public static /* synthetic */ Data copy$default(Data data, PublishInteractionEvent publishInteractionEvent, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                publishInteractionEvent = data.publishInteractionEvent;
            }
            return data.copy(publishInteractionEvent);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final PublishInteractionEvent getPublishInteractionEvent() {
            return this.publishInteractionEvent;
        }

        @NotNull
        public final Data copy(@NotNull PublishInteractionEvent publishInteractionEvent) {
            Intrinsics.checkNotNullParameter(publishInteractionEvent, "publishInteractionEvent");
            return new Data(publishInteractionEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.publishInteractionEvent, ((Data) other).publishInteractionEvent);
        }

        @NotNull
        public final PublishInteractionEvent getPublishInteractionEvent() {
            return this.publishInteractionEvent;
        }

        public int hashCode() {
            return this.publishInteractionEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(publishInteractionEvent=" + this.publishInteractionEvent + ")";
        }
    }

    /* compiled from: CheckoutPublishInteractionMutation.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$FeedbackMessage;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FeedbackMessage {

        @NotNull
        private final String text;

        public FeedbackMessage(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public static /* synthetic */ FeedbackMessage copy$default(FeedbackMessage feedbackMessage, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = feedbackMessage.text;
            }
            return feedbackMessage.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final FeedbackMessage copy(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new FeedbackMessage(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FeedbackMessage) && Intrinsics.m123810e(this.text, ((FeedbackMessage) other).text);
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "FeedbackMessage(text=" + this.text + ")";
        }
    }

    /* compiled from: CheckoutPublishInteractionMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$PublishInteractionEvent;", "", "feedbackMessage", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$FeedbackMessage;", "uisPrimeMicroMessage", "", "<init>", "(Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$FeedbackMessage;Ljava/lang/String;)V", "getFeedbackMessage", "()Lcom/expedia/bookings/apollographql/Checkout/CheckoutPublishInteractionMutation$FeedbackMessage;", "getUisPrimeMicroMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PublishInteractionEvent {
        private final FeedbackMessage feedbackMessage;
        private final String uisPrimeMicroMessage;

        public PublishInteractionEvent(FeedbackMessage feedbackMessage, String str) {
            this.feedbackMessage = feedbackMessage;
            this.uisPrimeMicroMessage = str;
        }

        public static /* synthetic */ PublishInteractionEvent copy$default(PublishInteractionEvent publishInteractionEvent, FeedbackMessage feedbackMessage, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                feedbackMessage = publishInteractionEvent.feedbackMessage;
            }
            if ((i14 & 2) != 0) {
                str = publishInteractionEvent.uisPrimeMicroMessage;
            }
            return publishInteractionEvent.copy(feedbackMessage, str);
        }

        /* renamed from: component1, reason: from getter */
        public final FeedbackMessage getFeedbackMessage() {
            return this.feedbackMessage;
        }

        /* renamed from: component2, reason: from getter */
        public final String getUisPrimeMicroMessage() {
            return this.uisPrimeMicroMessage;
        }

        @NotNull
        public final PublishInteractionEvent copy(FeedbackMessage feedbackMessage, String uisPrimeMicroMessage) {
            return new PublishInteractionEvent(feedbackMessage, uisPrimeMicroMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PublishInteractionEvent)) {
                return false;
            }
            PublishInteractionEvent publishInteractionEvent = (PublishInteractionEvent) other;
            return Intrinsics.m123810e(this.feedbackMessage, publishInteractionEvent.feedbackMessage) && Intrinsics.m123810e(this.uisPrimeMicroMessage, publishInteractionEvent.uisPrimeMicroMessage);
        }

        public final FeedbackMessage getFeedbackMessage() {
            return this.feedbackMessage;
        }

        public final String getUisPrimeMicroMessage() {
            return this.uisPrimeMicroMessage;
        }

        public int hashCode() {
            FeedbackMessage feedbackMessage = this.feedbackMessage;
            int iHashCode = (feedbackMessage == null ? 0 : feedbackMessage.hashCode()) * 31;
            String str = this.uisPrimeMicroMessage;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PublishInteractionEvent(feedbackMessage=" + this.feedbackMessage + ", uisPrimeMicroMessage=" + this.uisPrimeMicroMessage + ")";
        }
    }

    public CheckoutPublishInteractionMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> errorToken, @NotNull InteractionEventName eventName, @NotNull AbstractC46506w0<String> id4, @NotNull AbstractC46506w0<String> sessionId, @NotNull AbstractC46506w0<String> tripId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorToken, "errorToken");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.context = context;
        this.errorToken = errorToken;
        this.eventName = eventName;
        this.id = id4;
        this.sessionId = sessionId;
        this.tripId = tripId;
    }

    public static /* synthetic */ CheckoutPublishInteractionMutation copy$default(CheckoutPublishInteractionMutation checkoutPublishInteractionMutation, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, InteractionEventName interactionEventName, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = checkoutPublishInteractionMutation.context;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = checkoutPublishInteractionMutation.errorToken;
        }
        if ((i14 & 4) != 0) {
            interactionEventName = checkoutPublishInteractionMutation.eventName;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w02 = checkoutPublishInteractionMutation.id;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w03 = checkoutPublishInteractionMutation.sessionId;
        }
        if ((i14 & 32) != 0) {
            abstractC46506w04 = checkoutPublishInteractionMutation.tripId;
        }
        AbstractC46506w0 abstractC46506w05 = abstractC46506w03;
        AbstractC46506w0 abstractC46506w06 = abstractC46506w04;
        return checkoutPublishInteractionMutation.copy(contextInput, abstractC46506w0, interactionEventName, abstractC46506w02, abstractC46506w05, abstractC46506w06);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(CheckoutPublishInteractionMutation_ResponseAdapter.Data.INSTANCE, false, 1, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<String> component2() {
        return this.errorToken;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final InteractionEventName getEventName() {
        return this.eventName;
    }

    @NotNull
    public final AbstractC46506w0<String> component4() {
        return this.id;
    }

    @NotNull
    public final AbstractC46506w0<String> component5() {
        return this.sessionId;
    }

    @NotNull
    public final AbstractC46506w0<String> component6() {
        return this.tripId;
    }

    @NotNull
    public final CheckoutPublishInteractionMutation copy(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> errorToken, @NotNull InteractionEventName eventName, @NotNull AbstractC46506w0<String> id4, @NotNull AbstractC46506w0<String> sessionId, @NotNull AbstractC46506w0<String> tripId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorToken, "errorToken");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        return new CheckoutPublishInteractionMutation(context, errorToken, eventName, id4, sessionId, tripId);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.getOPERATION_DOCUMENT();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutPublishInteractionMutation)) {
            return false;
        }
        CheckoutPublishInteractionMutation checkoutPublishInteractionMutation = (CheckoutPublishInteractionMutation) other;
        return Intrinsics.m123810e(this.context, checkoutPublishInteractionMutation.context) && Intrinsics.m123810e(this.errorToken, checkoutPublishInteractionMutation.errorToken) && this.eventName == checkoutPublishInteractionMutation.eventName && Intrinsics.m123810e(this.id, checkoutPublishInteractionMutation.id) && Intrinsics.m123810e(this.sessionId, checkoutPublishInteractionMutation.sessionId) && Intrinsics.m123810e(this.tripId, checkoutPublishInteractionMutation.tripId);
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<String> getErrorToken() {
        return this.errorToken;
    }

    @NotNull
    public final InteractionEventName getEventName() {
        return this.eventName;
    }

    @NotNull
    public final AbstractC46506w0<String> getId() {
        return this.id;
    }

    @NotNull
    public final AbstractC46506w0<String> getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final AbstractC46506w0<String> getTripId() {
        return this.tripId;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.errorToken.hashCode()) * 31) + this.eventName.hashCode()) * 31) + this.id.hashCode()) * 31) + this.sessionId.hashCode()) * 31) + this.tripId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return OPERATION_ID;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return OPERATION_NAME;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", Mutation.INSTANCE.getType()).m146486e(CheckoutPublishInteractionMutationSelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CheckoutPublishInteractionMutation_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CheckoutPublishInteractionMutation(context=" + this.context + ", errorToken=" + this.errorToken + ", eventName=" + this.eventName + ", id=" + this.id + ", sessionId=" + this.sessionId + ", tripId=" + this.tripId + ")";
    }

    public /* synthetic */ CheckoutPublishInteractionMutation(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, InteractionEventName interactionEventName, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, interactionEventName, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}

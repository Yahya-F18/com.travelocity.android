package com.expedia.bookings.apollographql.Checkout;

import com.expedia.bookings.apollographql.Checkout.adapter.AbandonBookingMutation_ResponseAdapter;
import com.expedia.bookings.apollographql.Checkout.adapter.AbandonBookingMutation_VariablesAdapter;
import com.expedia.bookings.apollographql.Checkout.fragment.CheckoutUISignal;
import com.expedia.bookings.apollographql.Checkout.fragment.UISignalSharedType;
import com.expedia.bookings.apollographql.Checkout.selections.AbandonBookingMutationSelections;
import com.expedia.bookings.apollographql.type.CheckoutSessionInfoInput;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.Mutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: AbandonBookingMutation.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00050123/B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J$\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b#\u0010\u000bJ\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b,\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010 ¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation;", "Lma/q0;", "Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$Data;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "context", "Lcom/expedia/bookings/apollographql/type/CheckoutSessionInfoInput;", "checkoutSessionInfo", "<init>", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lcom/expedia/bookings/apollographql/type/CheckoutSessionInfoInput;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "component2", "()Lcom/expedia/bookings/apollographql/type/CheckoutSessionInfoInput;", "copy", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lcom/expedia/bookings/apollographql/type/CheckoutSessionInfoInput;)Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContext", "Lcom/expedia/bookings/apollographql/type/CheckoutSessionInfoInput;", "getCheckoutSessionInfo", "Companion", "Data", "AbandonBooking", "Signal", "ServerSignal", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AbandonBookingMutation implements InterfaceC46494q0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "563c9c86d31d63156df39244802ff74cdd89bf3e49ebf5943d5d07557df81e61";

    @NotNull
    public static final String OPERATION_NAME = "abandonBooking";

    @NotNull
    private final CheckoutSessionInfoInput checkoutSessionInfo;

    @NotNull
    private final ContextInput context;

    /* compiled from: AbandonBookingMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "mutation abandonBooking($context: ContextInput!, $checkoutSessionInfo: CheckoutSessionInfoInput!) { abandonBooking(context: $context, checkoutSessionInfo: $checkoutSessionInfo) { checkoutSessionToken signals { __typename ...checkoutUISignal } serverSignals { __typename ...uISignalSharedType } } }  fragment checkoutDomainInfo on CheckoutDomainInfo { name refId }  fragment signalDetail on SignalDetail { detailedDescription summary reasonUrn }  fragment checkoutUISignal on CheckoutUISignal { signal domainInfoList { __typename ...checkoutDomainInfo } payload { __typename ...signalDetail } }  fragment uISignalSummary on UISignalSummary { description reasonUrn summary }  fragment uISignalPayloadSharedType on UISignalPayloadSharedType { publisherModule signalDetails { __typename ...uISignalSummary } signalUrn }  fragment uISignalSharedType on UISignalSharedType { topic payload { __typename ...uISignalPayloadSharedType } }";
        }

        private Companion() {
        }
    }

    /* compiled from: AbandonBookingMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$Data;", "Lma/q0$a;", "Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$AbandonBooking;", AbandonBookingMutation.OPERATION_NAME, "<init>", "(Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$AbandonBooking;)V", "component1", "()Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$AbandonBooking;", "copy", "(Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$AbandonBooking;)Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$AbandonBooking;", "getAbandonBooking", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        @NotNull
        private final AbandonBooking abandonBooking;

        public Data(@NotNull AbandonBooking abandonBooking) {
            Intrinsics.checkNotNullParameter(abandonBooking, "abandonBooking");
            this.abandonBooking = abandonBooking;
        }

        public static /* synthetic */ Data copy$default(Data data, AbandonBooking abandonBooking, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                abandonBooking = data.abandonBooking;
            }
            return data.copy(abandonBooking);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final AbandonBooking getAbandonBooking() {
            return this.abandonBooking;
        }

        @NotNull
        public final Data copy(@NotNull AbandonBooking abandonBooking) {
            Intrinsics.checkNotNullParameter(abandonBooking, "abandonBooking");
            return new Data(abandonBooking);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.abandonBooking, ((Data) other).abandonBooking);
        }

        @NotNull
        public final AbandonBooking getAbandonBooking() {
            return this.abandonBooking;
        }

        public int hashCode() {
            return this.abandonBooking.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(abandonBooking=" + this.abandonBooking + ")";
        }
    }

    /* compiled from: AbandonBookingMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$ServerSignal;", "", "__typename", "", "uISignalSharedType", "Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType;)V", "get__typename", "()Ljava/lang/String;", "getUISignalSharedType", "()Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ServerSignal {

        @NotNull
        private final String __typename;

        @NotNull
        private final UISignalSharedType uISignalSharedType;

        public ServerSignal(@NotNull String __typename, @NotNull UISignalSharedType uISignalSharedType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uISignalSharedType, "uISignalSharedType");
            this.__typename = __typename;
            this.uISignalSharedType = uISignalSharedType;
        }

        public static /* synthetic */ ServerSignal copy$default(ServerSignal serverSignal, String str, UISignalSharedType uISignalSharedType, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = serverSignal.__typename;
            }
            if ((i14 & 2) != 0) {
                uISignalSharedType = serverSignal.uISignalSharedType;
            }
            return serverSignal.copy(str, uISignalSharedType);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UISignalSharedType getUISignalSharedType() {
            return this.uISignalSharedType;
        }

        @NotNull
        public final ServerSignal copy(@NotNull String __typename, @NotNull UISignalSharedType uISignalSharedType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uISignalSharedType, "uISignalSharedType");
            return new ServerSignal(__typename, uISignalSharedType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServerSignal)) {
                return false;
            }
            ServerSignal serverSignal = (ServerSignal) other;
            return Intrinsics.m123810e(this.__typename, serverSignal.__typename) && Intrinsics.m123810e(this.uISignalSharedType, serverSignal.uISignalSharedType);
        }

        @NotNull
        public final UISignalSharedType getUISignalSharedType() {
            return this.uISignalSharedType;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uISignalSharedType.hashCode();
        }

        @NotNull
        public String toString() {
            return "ServerSignal(__typename=" + this.__typename + ", uISignalSharedType=" + this.uISignalSharedType + ")";
        }
    }

    /* compiled from: AbandonBookingMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$Signal;", "", "__typename", "", "checkoutUISignal", "Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;)V", "get__typename", "()Ljava/lang/String;", "getCheckoutUISignal", "()Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Signal {

        @NotNull
        private final String __typename;

        @NotNull
        private final CheckoutUISignal checkoutUISignal;

        public Signal(@NotNull String __typename, @NotNull CheckoutUISignal checkoutUISignal) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(checkoutUISignal, "checkoutUISignal");
            this.__typename = __typename;
            this.checkoutUISignal = checkoutUISignal;
        }

        public static /* synthetic */ Signal copy$default(Signal signal, String str, CheckoutUISignal checkoutUISignal, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = signal.__typename;
            }
            if ((i14 & 2) != 0) {
                checkoutUISignal = signal.checkoutUISignal;
            }
            return signal.copy(str, checkoutUISignal);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final CheckoutUISignal getCheckoutUISignal() {
            return this.checkoutUISignal;
        }

        @NotNull
        public final Signal copy(@NotNull String __typename, @NotNull CheckoutUISignal checkoutUISignal) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(checkoutUISignal, "checkoutUISignal");
            return new Signal(__typename, checkoutUISignal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Signal)) {
                return false;
            }
            Signal signal = (Signal) other;
            return Intrinsics.m123810e(this.__typename, signal.__typename) && Intrinsics.m123810e(this.checkoutUISignal, signal.checkoutUISignal);
        }

        @NotNull
        public final CheckoutUISignal getCheckoutUISignal() {
            return this.checkoutUISignal;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.checkoutUISignal.hashCode();
        }

        @NotNull
        public String toString() {
            return "Signal(__typename=" + this.__typename + ", checkoutUISignal=" + this.checkoutUISignal + ")";
        }
    }

    public AbandonBookingMutation(@NotNull ContextInput context, @NotNull CheckoutSessionInfoInput checkoutSessionInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkoutSessionInfo, "checkoutSessionInfo");
        this.context = context;
        this.checkoutSessionInfo = checkoutSessionInfo;
    }

    public static /* synthetic */ AbandonBookingMutation copy$default(AbandonBookingMutation abandonBookingMutation, ContextInput contextInput, CheckoutSessionInfoInput checkoutSessionInfoInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = abandonBookingMutation.context;
        }
        if ((i14 & 2) != 0) {
            checkoutSessionInfoInput = abandonBookingMutation.checkoutSessionInfo;
        }
        return abandonBookingMutation.copy(contextInput, checkoutSessionInfoInput);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(AbandonBookingMutation_ResponseAdapter.Data.INSTANCE, false, 1, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CheckoutSessionInfoInput getCheckoutSessionInfo() {
        return this.checkoutSessionInfo;
    }

    @NotNull
    public final AbandonBookingMutation copy(@NotNull ContextInput context, @NotNull CheckoutSessionInfoInput checkoutSessionInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkoutSessionInfo, "checkoutSessionInfo");
        return new AbandonBookingMutation(context, checkoutSessionInfo);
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
        if (!(other instanceof AbandonBookingMutation)) {
            return false;
        }
        AbandonBookingMutation abandonBookingMutation = (AbandonBookingMutation) other;
        return Intrinsics.m123810e(this.context, abandonBookingMutation.context) && Intrinsics.m123810e(this.checkoutSessionInfo, abandonBookingMutation.checkoutSessionInfo);
    }

    @NotNull
    public final CheckoutSessionInfoInput getCheckoutSessionInfo() {
        return this.checkoutSessionInfo;
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.checkoutSessionInfo.hashCode();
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
        return new C46499t.a("data", Mutation.INSTANCE.getType()).m146486e(AbandonBookingMutationSelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AbandonBookingMutation_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AbandonBookingMutation(context=" + this.context + ", checkoutSessionInfo=" + this.checkoutSessionInfo + ")";
    }

    /* compiled from: AbandonBookingMutation.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$AbandonBooking;", "", "checkoutSessionToken", "", "signals", "", "Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$Signal;", "serverSignals", "Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$ServerSignal;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getCheckoutSessionToken", "()Ljava/lang/String;", "getSignals$annotations", "()V", "getSignals", "()Ljava/util/List;", "getServerSignals", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class AbandonBooking {

        @NotNull
        private final String checkoutSessionToken;

        @NotNull
        private final List<ServerSignal> serverSignals;

        @NotNull
        private final List<Signal> signals;

        public AbandonBooking(@NotNull String checkoutSessionToken, @NotNull List<Signal> signals, @NotNull List<ServerSignal> serverSignals) {
            Intrinsics.checkNotNullParameter(checkoutSessionToken, "checkoutSessionToken");
            Intrinsics.checkNotNullParameter(signals, "signals");
            Intrinsics.checkNotNullParameter(serverSignals, "serverSignals");
            this.checkoutSessionToken = checkoutSessionToken;
            this.signals = signals;
            this.serverSignals = serverSignals;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AbandonBooking copy$default(AbandonBooking abandonBooking, String str, List list, List list2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = abandonBooking.checkoutSessionToken;
            }
            if ((i14 & 2) != 0) {
                list = abandonBooking.signals;
            }
            if ((i14 & 4) != 0) {
                list2 = abandonBooking.serverSignals;
            }
            return abandonBooking.copy(str, list, list2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCheckoutSessionToken() {
            return this.checkoutSessionToken;
        }

        @NotNull
        public final List<Signal> component2() {
            return this.signals;
        }

        @NotNull
        public final List<ServerSignal> component3() {
            return this.serverSignals;
        }

        @NotNull
        public final AbandonBooking copy(@NotNull String checkoutSessionToken, @NotNull List<Signal> signals, @NotNull List<ServerSignal> serverSignals) {
            Intrinsics.checkNotNullParameter(checkoutSessionToken, "checkoutSessionToken");
            Intrinsics.checkNotNullParameter(signals, "signals");
            Intrinsics.checkNotNullParameter(serverSignals, "serverSignals");
            return new AbandonBooking(checkoutSessionToken, signals, serverSignals);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AbandonBooking)) {
                return false;
            }
            AbandonBooking abandonBooking = (AbandonBooking) other;
            return Intrinsics.m123810e(this.checkoutSessionToken, abandonBooking.checkoutSessionToken) && Intrinsics.m123810e(this.signals, abandonBooking.signals) && Intrinsics.m123810e(this.serverSignals, abandonBooking.serverSignals);
        }

        @NotNull
        public final String getCheckoutSessionToken() {
            return this.checkoutSessionToken;
        }

        @NotNull
        public final List<ServerSignal> getServerSignals() {
            return this.serverSignals;
        }

        @NotNull
        public final List<Signal> getSignals() {
            return this.signals;
        }

        public int hashCode() {
            return (((this.checkoutSessionToken.hashCode() * 31) + this.signals.hashCode()) * 31) + this.serverSignals.hashCode();
        }

        @NotNull
        public String toString() {
            return "AbandonBooking(checkoutSessionToken=" + this.checkoutSessionToken + ", signals=" + this.signals + ", serverSignals=" + this.serverSignals + ")";
        }

        @Deprecated
        public static /* synthetic */ void getSignals$annotations() {
        }
    }
}

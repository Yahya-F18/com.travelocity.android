package com.expedia.bookings.apollographql.Checkout;

import com.expedia.bookings.apollographql.Checkout.adapter.GetSessionInfoQuery_ResponseAdapter;
import com.expedia.bookings.apollographql.Checkout.adapter.GetSessionInfoQuery_VariablesAdapter;
import com.expedia.bookings.apollographql.Checkout.fragment.CheckoutUISignal;
import com.expedia.bookings.apollographql.Checkout.selections.GetSessionInfoQuerySelections;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.Query;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: GetSessionInfoQuery.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000534562B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b \u0010\rJ\u0018\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007HÆ\u0003¢\u0006\u0004\b!\u0010\"J6\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b%\u0010\rJ\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b.\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\rR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b\t\u0010\"¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery;", "Lma/y0;", "Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Data;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "context", "", "sessionID", "Lma/w0;", "", "isValidate", "<init>", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Ljava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "component2", "component3", "()Lma/w0;", "copy", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Ljava/lang/String;Lma/w0;)Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContext", "Ljava/lang/String;", "getSessionID", "Lma/w0;", "Companion", "Data", "Checkout", "GetSession", "Signal", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GetSessionInfoQuery implements InterfaceC46510y0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "223cc800206be8c3681ae90ee3f3190d0501d0ddcd8b74b9df9a0af025679faa";

    @NotNull
    public static final String OPERATION_NAME = "GetSessionInfo";

    @NotNull
    private final ContextInput context;

    @NotNull
    private final AbstractC46506w0<Boolean> isValidate;

    @NotNull
    private final String sessionID;

    /* compiled from: GetSessionInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Checkout;", "", "getSession", "Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$GetSession;", "<init>", "(Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$GetSession;)V", "getGetSession", "()Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$GetSession;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Checkout {

        @NotNull
        private final GetSession getSession;

        public Checkout(@NotNull GetSession getSession) {
            Intrinsics.checkNotNullParameter(getSession, "getSession");
            this.getSession = getSession;
        }

        public static /* synthetic */ Checkout copy$default(Checkout checkout, GetSession getSession, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                getSession = checkout.getSession;
            }
            return checkout.copy(getSession);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final GetSession getGetSession() {
            return this.getSession;
        }

        @NotNull
        public final Checkout copy(@NotNull GetSession getSession) {
            Intrinsics.checkNotNullParameter(getSession, "getSession");
            return new Checkout(getSession);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Checkout) && Intrinsics.m123810e(this.getSession, ((Checkout) other).getSession);
        }

        @NotNull
        public final GetSession getGetSession() {
            return this.getSession;
        }

        public int hashCode() {
            return this.getSession.hashCode();
        }

        @NotNull
        public String toString() {
            return "Checkout(getSession=" + this.getSession + ")";
        }
    }

    /* compiled from: GetSessionInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "query GetSessionInfo($context: ContextInput!, $sessionID: UUID!, $isValidate: Boolean) { checkout(context: $context) { getSession(sessionID: $sessionID, isValidate: $isValidate) { token signals { __typename ...checkoutUISignal } } } }  fragment checkoutDomainInfo on CheckoutDomainInfo { name refId }  fragment signalDetail on SignalDetail { detailedDescription summary reasonUrn }  fragment checkoutUISignal on CheckoutUISignal { signal domainInfoList { __typename ...checkoutDomainInfo } payload { __typename ...signalDetail } }";
        }

        private Companion() {
        }
    }

    /* compiled from: GetSessionInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Data;", "Lma/y0$a;", "Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Checkout;", "checkout", "<init>", "(Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Checkout;)V", "component1", "()Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Checkout;", "copy", "(Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Checkout;)Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Checkout;", "getCheckout", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        @NotNull
        private final Checkout checkout;

        public Data(@NotNull Checkout checkout) {
            Intrinsics.checkNotNullParameter(checkout, "checkout");
            this.checkout = checkout;
        }

        public static /* synthetic */ Data copy$default(Data data, Checkout checkout, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                checkout = data.checkout;
            }
            return data.copy(checkout);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Checkout getCheckout() {
            return this.checkout;
        }

        @NotNull
        public final Data copy(@NotNull Checkout checkout) {
            Intrinsics.checkNotNullParameter(checkout, "checkout");
            return new Data(checkout);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.checkout, ((Data) other).checkout);
        }

        @NotNull
        public final Checkout getCheckout() {
            return this.checkout;
        }

        public int hashCode() {
            return this.checkout.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(checkout=" + this.checkout + ")";
        }
    }

    /* compiled from: GetSessionInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Signal;", "", "__typename", "", "checkoutUISignal", "Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;)V", "get__typename", "()Ljava/lang/String;", "getCheckoutUISignal", "()Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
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

    public GetSessionInfoQuery(@NotNull ContextInput context, @NotNull String sessionID, @NotNull AbstractC46506w0<Boolean> isValidate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Intrinsics.checkNotNullParameter(isValidate, "isValidate");
        this.context = context;
        this.sessionID = sessionID;
        this.isValidate = isValidate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetSessionInfoQuery copy$default(GetSessionInfoQuery getSessionInfoQuery, ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = getSessionInfoQuery.context;
        }
        if ((i14 & 2) != 0) {
            str = getSessionInfoQuery.sessionID;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w0 = getSessionInfoQuery.isValidate;
        }
        return getSessionInfoQuery.copy(contextInput, str, abstractC46506w0);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(GetSessionInfoQuery_ResponseAdapter.Data.INSTANCE, false, 1, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSessionID() {
        return this.sessionID;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> component3() {
        return this.isValidate;
    }

    @NotNull
    public final GetSessionInfoQuery copy(@NotNull ContextInput context, @NotNull String sessionID, @NotNull AbstractC46506w0<Boolean> isValidate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Intrinsics.checkNotNullParameter(isValidate, "isValidate");
        return new GetSessionInfoQuery(context, sessionID, isValidate);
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
        if (!(other instanceof GetSessionInfoQuery)) {
            return false;
        }
        GetSessionInfoQuery getSessionInfoQuery = (GetSessionInfoQuery) other;
        return Intrinsics.m123810e(this.context, getSessionInfoQuery.context) && Intrinsics.m123810e(this.sessionID, getSessionInfoQuery.sessionID) && Intrinsics.m123810e(this.isValidate, getSessionInfoQuery.isValidate);
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final String getSessionID() {
        return this.sessionID;
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.sessionID.hashCode()) * 31) + this.isValidate.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return OPERATION_ID;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> isValidate() {
        return this.isValidate;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return OPERATION_NAME;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", Query.INSTANCE.getType()).m146486e(GetSessionInfoQuerySelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        GetSessionInfoQuery_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "GetSessionInfoQuery(context=" + this.context + ", sessionID=" + this.sessionID + ", isValidate=" + this.isValidate + ")";
    }

    public /* synthetic */ GetSessionInfoQuery(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, str, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }

    /* compiled from: GetSessionInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$GetSession;", "", "token", "", "signals", "", "Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Signal;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getToken", "()Ljava/lang/String;", "getSignals$annotations", "()V", "getSignals", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class GetSession {

        @NotNull
        private final List<Signal> signals;
        private final String token;

        public GetSession(String str, @NotNull List<Signal> signals) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            this.token = str;
            this.signals = signals;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GetSession copy$default(GetSession getSession, String str, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = getSession.token;
            }
            if ((i14 & 2) != 0) {
                list = getSession.signals;
            }
            return getSession.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        @NotNull
        public final List<Signal> component2() {
            return this.signals;
        }

        @NotNull
        public final GetSession copy(String token, @NotNull List<Signal> signals) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            return new GetSession(token, signals);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetSession)) {
                return false;
            }
            GetSession getSession = (GetSession) other;
            return Intrinsics.m123810e(this.token, getSession.token) && Intrinsics.m123810e(this.signals, getSession.signals);
        }

        @NotNull
        public final List<Signal> getSignals() {
            return this.signals;
        }

        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            String str = this.token;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.signals.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetSession(token=" + this.token + ", signals=" + this.signals + ")";
        }

        @Deprecated
        public static /* synthetic */ void getSignals$annotations() {
        }
    }
}

package com.expedia.bookings.apollographql.Checkout;

import com.expedia.bookings.apollographql.Checkout.adapter.CheckoutBookMutation_ResponseAdapter;
import com.expedia.bookings.apollographql.Checkout.adapter.CheckoutBookMutation_VariablesAdapter;
import com.expedia.bookings.apollographql.Checkout.fragment.CheckoutUISignal;
import com.expedia.bookings.apollographql.Checkout.fragment.UISignalSharedType;
import com.expedia.bookings.apollographql.Checkout.selections.CheckoutBookMutationSelections;
import com.expedia.bookings.apollographql.type.CheckoutDomainInfoInput;
import com.expedia.bookings.apollographql.type.CheckoutSessionInfoInput;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.Mutation;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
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
import ma.InterfaceC46494q0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: CheckoutBookMutation.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000689:;<7B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b#\u0010$J\u001e\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0007HÆ\u0003¢\u0006\u0004\b%\u0010&J<\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0007HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b)\u0010\u000fJ\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020\u00162\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b2\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b4\u0010$R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010&¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation;", "Lma/q0;", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Data;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "context", "Lcom/expedia/bookings/apollographql/type/CheckoutSessionInfoInput;", "checkoutSessionInfo", "Lma/w0;", "", "Lcom/expedia/bookings/apollographql/type/CheckoutDomainInfoInput;", "domainInfoList", "<init>", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lcom/expedia/bookings/apollographql/type/CheckoutSessionInfoInput;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "component2", "()Lcom/expedia/bookings/apollographql/type/CheckoutSessionInfoInput;", "component3", "()Lma/w0;", "copy", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lcom/expedia/bookings/apollographql/type/CheckoutSessionInfoInput;Lma/w0;)Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContext", "Lcom/expedia/bookings/apollographql/type/CheckoutSessionInfoInput;", "getCheckoutSessionInfo", "Lma/w0;", "getDomainInfoList", "Companion", "Data", "Book", "Data1", "Signal", "ServerSignal", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CheckoutBookMutation implements InterfaceC46494q0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "846c588cd8d2072b5776ef2902e6fa5f7e09406b8a5372380b7517441d0f6008";

    @NotNull
    public static final String OPERATION_NAME = "CheckoutBook";

    @NotNull
    private final CheckoutSessionInfoInput checkoutSessionInfo;

    @NotNull
    private final ContextInput context;

    @NotNull
    private final AbstractC46506w0<List<CheckoutDomainInfoInput>> domainInfoList;

    /* compiled from: CheckoutBookMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Book;", "", "data", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Data1;", "<init>", "(Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Data1;)V", "getData", "()Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Data1;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Book {
        private final Data1 data;

        public Book(Data1 data1) {
            this.data = data1;
        }

        public static /* synthetic */ Book copy$default(Book book, Data1 data1, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                data1 = book.data;
            }
            return book.copy(data1);
        }

        /* renamed from: component1, reason: from getter */
        public final Data1 getData() {
            return this.data;
        }

        @NotNull
        public final Book copy(Data1 data) {
            return new Book(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Book) && Intrinsics.m123810e(this.data, ((Book) other).data);
        }

        public final Data1 getData() {
            return this.data;
        }

        public int hashCode() {
            Data1 data1 = this.data;
            if (data1 == null) {
                return 0;
            }
            return data1.hashCode();
        }

        @NotNull
        public String toString() {
            return "Book(data=" + this.data + ")";
        }
    }

    /* compiled from: CheckoutBookMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "mutation CheckoutBook($context: ContextInput!, $checkoutSessionInfo: CheckoutSessionInfoInput!, $domainInfoList: [CheckoutDomainInfoInput!]) { book(context: $context, checkoutSessionInfo: $checkoutSessionInfo, domainInfoList: $domainInfoList) { data { orderId signals { __typename ...checkoutUISignal } serverSignals { __typename ...uISignalSharedType } } } }  fragment checkoutDomainInfo on CheckoutDomainInfo { name refId }  fragment signalDetail on SignalDetail { detailedDescription summary reasonUrn }  fragment checkoutUISignal on CheckoutUISignal { signal domainInfoList { __typename ...checkoutDomainInfo } payload { __typename ...signalDetail } }  fragment uISignalSummary on UISignalSummary { description reasonUrn summary }  fragment uISignalPayloadSharedType on UISignalPayloadSharedType { publisherModule signalDetails { __typename ...uISignalSummary } signalUrn }  fragment uISignalSharedType on UISignalSharedType { topic payload { __typename ...uISignalPayloadSharedType } }";
        }

        private Companion() {
        }
    }

    /* compiled from: CheckoutBookMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Data;", "Lma/q0$a;", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Book;", CarConstants.BOOK, "<init>", "(Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Book;)V", "component1", "()Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Book;", "copy", "(Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Book;)Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Book;", "getBook", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        @NotNull
        private final Book book;

        public Data(@NotNull Book book) {
            Intrinsics.checkNotNullParameter(book, "book");
            this.book = book;
        }

        public static /* synthetic */ Data copy$default(Data data, Book book, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                book = data.book;
            }
            return data.copy(book);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Book getBook() {
            return this.book;
        }

        @NotNull
        public final Data copy(@NotNull Book book) {
            Intrinsics.checkNotNullParameter(book, "book");
            return new Data(book);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.book, ((Data) other).book);
        }

        @NotNull
        public final Book getBook() {
            return this.book;
        }

        public int hashCode() {
            return this.book.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(book=" + this.book + ")";
        }
    }

    /* compiled from: CheckoutBookMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$ServerSignal;", "", "__typename", "", "uISignalSharedType", "Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType;)V", "get__typename", "()Ljava/lang/String;", "getUISignalSharedType", "()Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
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

    /* compiled from: CheckoutBookMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Signal;", "", "__typename", "", "checkoutUISignal", "Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;)V", "get__typename", "()Ljava/lang/String;", "getCheckoutUISignal", "()Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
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

    /* JADX WARN: Multi-variable type inference failed */
    public CheckoutBookMutation(@NotNull ContextInput context, @NotNull CheckoutSessionInfoInput checkoutSessionInfo, @NotNull AbstractC46506w0<? extends List<CheckoutDomainInfoInput>> domainInfoList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkoutSessionInfo, "checkoutSessionInfo");
        Intrinsics.checkNotNullParameter(domainInfoList, "domainInfoList");
        this.context = context;
        this.checkoutSessionInfo = checkoutSessionInfo;
        this.domainInfoList = domainInfoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckoutBookMutation copy$default(CheckoutBookMutation checkoutBookMutation, ContextInput contextInput, CheckoutSessionInfoInput checkoutSessionInfoInput, AbstractC46506w0 abstractC46506w0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = checkoutBookMutation.context;
        }
        if ((i14 & 2) != 0) {
            checkoutSessionInfoInput = checkoutBookMutation.checkoutSessionInfo;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w0 = checkoutBookMutation.domainInfoList;
        }
        return checkoutBookMutation.copy(contextInput, checkoutSessionInfoInput, abstractC46506w0);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(CheckoutBookMutation_ResponseAdapter.Data.INSTANCE, false, 1, null);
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
    public final AbstractC46506w0<List<CheckoutDomainInfoInput>> component3() {
        return this.domainInfoList;
    }

    @NotNull
    public final CheckoutBookMutation copy(@NotNull ContextInput context, @NotNull CheckoutSessionInfoInput checkoutSessionInfo, @NotNull AbstractC46506w0<? extends List<CheckoutDomainInfoInput>> domainInfoList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkoutSessionInfo, "checkoutSessionInfo");
        Intrinsics.checkNotNullParameter(domainInfoList, "domainInfoList");
        return new CheckoutBookMutation(context, checkoutSessionInfo, domainInfoList);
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
        if (!(other instanceof CheckoutBookMutation)) {
            return false;
        }
        CheckoutBookMutation checkoutBookMutation = (CheckoutBookMutation) other;
        return Intrinsics.m123810e(this.context, checkoutBookMutation.context) && Intrinsics.m123810e(this.checkoutSessionInfo, checkoutBookMutation.checkoutSessionInfo) && Intrinsics.m123810e(this.domainInfoList, checkoutBookMutation.domainInfoList);
    }

    @NotNull
    public final CheckoutSessionInfoInput getCheckoutSessionInfo() {
        return this.checkoutSessionInfo;
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<List<CheckoutDomainInfoInput>> getDomainInfoList() {
        return this.domainInfoList;
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.checkoutSessionInfo.hashCode()) * 31) + this.domainInfoList.hashCode();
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
        return new C46499t.a("data", Mutation.INSTANCE.getType()).m146486e(CheckoutBookMutationSelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CheckoutBookMutation_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CheckoutBookMutation(context=" + this.context + ", checkoutSessionInfo=" + this.checkoutSessionInfo + ", domainInfoList=" + this.domainInfoList + ")";
    }

    public /* synthetic */ CheckoutBookMutation(ContextInput contextInput, CheckoutSessionInfoInput checkoutSessionInfoInput, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, checkoutSessionInfoInput, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }

    /* compiled from: CheckoutBookMutation.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Data1;", "", "orderId", "", "signals", "", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Signal;", "serverSignals", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$ServerSignal;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getOrderId", "()Ljava/lang/String;", "getSignals$annotations", "()V", "getSignals", "()Ljava/util/List;", "getServerSignals", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data1 {
        private final String orderId;

        @NotNull
        private final List<ServerSignal> serverSignals;

        @NotNull
        private final List<Signal> signals;

        public Data1(String str, @NotNull List<Signal> signals, @NotNull List<ServerSignal> serverSignals) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            Intrinsics.checkNotNullParameter(serverSignals, "serverSignals");
            this.orderId = str;
            this.signals = signals;
            this.serverSignals = serverSignals;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Data1 copy$default(Data1 data1, String str, List list, List list2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = data1.orderId;
            }
            if ((i14 & 2) != 0) {
                list = data1.signals;
            }
            if ((i14 & 4) != 0) {
                list2 = data1.serverSignals;
            }
            return data1.copy(str, list, list2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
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
        public final Data1 copy(String orderId, @NotNull List<Signal> signals, @NotNull List<ServerSignal> serverSignals) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            Intrinsics.checkNotNullParameter(serverSignals, "serverSignals");
            return new Data1(orderId, signals, serverSignals);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data1)) {
                return false;
            }
            Data1 data1 = (Data1) other;
            return Intrinsics.m123810e(this.orderId, data1.orderId) && Intrinsics.m123810e(this.signals, data1.signals) && Intrinsics.m123810e(this.serverSignals, data1.serverSignals);
        }

        public final String getOrderId() {
            return this.orderId;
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
            String str = this.orderId;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.signals.hashCode()) * 31) + this.serverSignals.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data1(orderId=" + this.orderId + ", signals=" + this.signals + ", serverSignals=" + this.serverSignals + ")";
        }

        @Deprecated
        public static /* synthetic */ void getSignals$annotations() {
        }
    }
}

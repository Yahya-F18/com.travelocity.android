package com.expedia.bookings.apollographql.Checkout;

import com.expedia.bookings.apollographql.Checkout.adapter.OKCCCheckoutSessionValidateMutation_ResponseAdapter;
import com.expedia.bookings.apollographql.Checkout.adapter.OKCCCheckoutSessionValidateMutation_VariablesAdapter;
import com.expedia.bookings.apollographql.Checkout.selections.OKCCCheckoutSessionValidateMutationSelections;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.CreditCardCheckoutSessionValidateRequestInput;
import com.expedia.bookings.apollographql.type.CreditCardCheckoutSignalType;
import com.expedia.bookings.apollographql.type.Mutation;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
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

/* compiled from: OKCCCheckoutSessionValidateMutation.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000301/B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J$\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b#\u0010\u000bJ\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b,\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010 ¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation;", "Lma/q0;", "Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation$Data;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "context", "Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSessionValidateRequestInput;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSessionValidateRequestInput;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "component2", "()Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSessionValidateRequestInput;", "copy", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSessionValidateRequestInput;)Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContext", "Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSessionValidateRequestInput;", "getRequest", "Companion", "Data", "CreditCardCheckoutSessionValidate", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class OKCCCheckoutSessionValidateMutation implements InterfaceC46494q0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "5b145447ee8c8627f32e1cd1c397c073a8694c4d261f3d301e0521a88996a613";

    @NotNull
    public static final String OPERATION_NAME = "OKCCCheckoutSessionValidate";

    @NotNull
    private final ContextInput context;

    @NotNull
    private final CreditCardCheckoutSessionValidateRequestInput request;

    /* compiled from: OKCCCheckoutSessionValidateMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "mutation OKCCCheckoutSessionValidate($context: ContextInput!, $request: CreditCardCheckoutSessionValidateRequestInput!) { creditCardCheckoutSessionValidate(context: $context, request: $request) { signals } }";
        }

        private Companion() {
        }
    }

    /* compiled from: OKCCCheckoutSessionValidateMutation.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation$CreditCardCheckoutSessionValidate;", "", "signals", "", "Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSignalType;", "<init>", "(Ljava/util/List;)V", "getSignals", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CreditCardCheckoutSessionValidate {

        @NotNull
        private final List<CreditCardCheckoutSignalType> signals;

        /* JADX WARN: Multi-variable type inference failed */
        public CreditCardCheckoutSessionValidate(@NotNull List<? extends CreditCardCheckoutSignalType> signals) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            this.signals = signals;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CreditCardCheckoutSessionValidate copy$default(CreditCardCheckoutSessionValidate creditCardCheckoutSessionValidate, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = creditCardCheckoutSessionValidate.signals;
            }
            return creditCardCheckoutSessionValidate.copy(list);
        }

        @NotNull
        public final List<CreditCardCheckoutSignalType> component1() {
            return this.signals;
        }

        @NotNull
        public final CreditCardCheckoutSessionValidate copy(@NotNull List<? extends CreditCardCheckoutSignalType> signals) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            return new CreditCardCheckoutSessionValidate(signals);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreditCardCheckoutSessionValidate) && Intrinsics.m123810e(this.signals, ((CreditCardCheckoutSessionValidate) other).signals);
        }

        @NotNull
        public final List<CreditCardCheckoutSignalType> getSignals() {
            return this.signals;
        }

        public int hashCode() {
            return this.signals.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreditCardCheckoutSessionValidate(signals=" + this.signals + ")";
        }
    }

    /* compiled from: OKCCCheckoutSessionValidateMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation$Data;", "Lma/q0$a;", "Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation$CreditCardCheckoutSessionValidate;", "creditCardCheckoutSessionValidate", "<init>", "(Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation$CreditCardCheckoutSessionValidate;)V", "component1", "()Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation$CreditCardCheckoutSessionValidate;", "copy", "(Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation$CreditCardCheckoutSessionValidate;)Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation$CreditCardCheckoutSessionValidate;", "getCreditCardCheckoutSessionValidate", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        @NotNull
        private final CreditCardCheckoutSessionValidate creditCardCheckoutSessionValidate;

        public Data(@NotNull CreditCardCheckoutSessionValidate creditCardCheckoutSessionValidate) {
            Intrinsics.checkNotNullParameter(creditCardCheckoutSessionValidate, "creditCardCheckoutSessionValidate");
            this.creditCardCheckoutSessionValidate = creditCardCheckoutSessionValidate;
        }

        public static /* synthetic */ Data copy$default(Data data, CreditCardCheckoutSessionValidate creditCardCheckoutSessionValidate, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                creditCardCheckoutSessionValidate = data.creditCardCheckoutSessionValidate;
            }
            return data.copy(creditCardCheckoutSessionValidate);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final CreditCardCheckoutSessionValidate getCreditCardCheckoutSessionValidate() {
            return this.creditCardCheckoutSessionValidate;
        }

        @NotNull
        public final Data copy(@NotNull CreditCardCheckoutSessionValidate creditCardCheckoutSessionValidate) {
            Intrinsics.checkNotNullParameter(creditCardCheckoutSessionValidate, "creditCardCheckoutSessionValidate");
            return new Data(creditCardCheckoutSessionValidate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.creditCardCheckoutSessionValidate, ((Data) other).creditCardCheckoutSessionValidate);
        }

        @NotNull
        public final CreditCardCheckoutSessionValidate getCreditCardCheckoutSessionValidate() {
            return this.creditCardCheckoutSessionValidate;
        }

        public int hashCode() {
            return this.creditCardCheckoutSessionValidate.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(creditCardCheckoutSessionValidate=" + this.creditCardCheckoutSessionValidate + ")";
        }
    }

    public OKCCCheckoutSessionValidateMutation(@NotNull ContextInput context, @NotNull CreditCardCheckoutSessionValidateRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
        this.request = request;
    }

    public static /* synthetic */ OKCCCheckoutSessionValidateMutation copy$default(OKCCCheckoutSessionValidateMutation oKCCCheckoutSessionValidateMutation, ContextInput contextInput, CreditCardCheckoutSessionValidateRequestInput creditCardCheckoutSessionValidateRequestInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = oKCCCheckoutSessionValidateMutation.context;
        }
        if ((i14 & 2) != 0) {
            creditCardCheckoutSessionValidateRequestInput = oKCCCheckoutSessionValidateMutation.request;
        }
        return oKCCCheckoutSessionValidateMutation.copy(contextInput, creditCardCheckoutSessionValidateRequestInput);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(OKCCCheckoutSessionValidateMutation_ResponseAdapter.Data.INSTANCE, false, 1, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CreditCardCheckoutSessionValidateRequestInput getRequest() {
        return this.request;
    }

    @NotNull
    public final OKCCCheckoutSessionValidateMutation copy(@NotNull ContextInput context, @NotNull CreditCardCheckoutSessionValidateRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        return new OKCCCheckoutSessionValidateMutation(context, request);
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
        if (!(other instanceof OKCCCheckoutSessionValidateMutation)) {
            return false;
        }
        OKCCCheckoutSessionValidateMutation oKCCCheckoutSessionValidateMutation = (OKCCCheckoutSessionValidateMutation) other;
        return Intrinsics.m123810e(this.context, oKCCCheckoutSessionValidateMutation.context) && Intrinsics.m123810e(this.request, oKCCCheckoutSessionValidateMutation.request);
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final CreditCardCheckoutSessionValidateRequestInput getRequest() {
        return this.request;
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.request.hashCode();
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
        return new C46499t.a("data", Mutation.INSTANCE.getType()).m146486e(OKCCCheckoutSessionValidateMutationSelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        OKCCCheckoutSessionValidateMutation_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "OKCCCheckoutSessionValidateMutation(context=" + this.context + ", request=" + this.request + ")";
    }
}

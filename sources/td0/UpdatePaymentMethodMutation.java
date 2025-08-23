package td0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import ud0.C75477e;
import ud0.C75480h;
import vd0.CreditCardPaymentFop;
import xd0.C82465b;
import yd0.C85239a0;
import yd0.ContextInput;
import yd0.UpdatePaymentMethodMutationRequestInput;

/* compiled from: UpdatePaymentMethodMutation.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004%'+,B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*¨\u0006-"}, m122960d2 = {"Ltd0/b;", "Lma/q0;", "Ltd0/b$b;", "Lyd0/v0;", "updatePaymentMethodRequest", "Lyd0/h;", "context", "<init>", "(Lyd0/v0;Lyd0/h;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyd0/v0;", "b", "()Lyd0/v0;", "Lyd0/h;", "()Lyd0/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: td0.b, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UpdatePaymentMethodMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final UpdatePaymentMethodMutationRequestInput updatePaymentMethodRequest;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: UpdatePaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ltd0/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td0.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m225327a() {
            return "mutation UpdatePaymentMethod($updatePaymentMethodRequest: UpdatePaymentMethodMutationRequestInput!, $context: ContextInput!) { updatePaymentMethod(updatePaymentMethodRequest: $updatePaymentMethodRequest, context: $context) { updatedFops { __typename ...creditCardPaymentFop } } }  fragment mark on Mark { __typename description token markSize: size }  fragment paymentCardCVVConfiguration on PaymentCardCVVConfiguration { maxLength minLength }  fragment creditCardPaymentMethodAttribute on CreditCardPaymentMethodAttribute { binSpec { brand cardLogo { __typename ...mark } issuerCountry cvvConfig { __typename ...paymentCardCVVConfiguration } } }  fragment creditCardPaymentFop on CreditCardPaymentFop { paymentMethod paymentMethodAttribute { __typename ...creditCardPaymentMethodAttribute } }";
        }

        public Companion() {
        }
    }

    /* compiled from: UpdatePaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ltd0/b$b;", "Lma/q0$a;", "Ltd0/b$c;", "updatePaymentMethod", "<init>", "(Ltd0/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ltd0/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltd0/b$c;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td0.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final UpdatePaymentMethod updatePaymentMethod;

        public Data(@NotNull UpdatePaymentMethod updatePaymentMethod) {
            Intrinsics.checkNotNullParameter(updatePaymentMethod, "updatePaymentMethod");
            this.updatePaymentMethod = updatePaymentMethod;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UpdatePaymentMethod getUpdatePaymentMethod() {
            return this.updatePaymentMethod;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.updatePaymentMethod, ((Data) other).updatePaymentMethod);
        }

        public int hashCode() {
            return this.updatePaymentMethod.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(updatePaymentMethod=" + this.updatePaymentMethod + ")";
        }
    }

    /* compiled from: UpdatePaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltd0/b$c;", "", "", "Ltd0/b$d;", "updatedFops", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td0.b$c, reason: from toString */
    public static final /* data */ class UpdatePaymentMethod {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<UpdatedFop> updatedFops;

        public UpdatePaymentMethod(@NotNull List<UpdatedFop> updatedFops) {
            Intrinsics.checkNotNullParameter(updatedFops, "updatedFops");
            this.updatedFops = updatedFops;
        }

        @NotNull
        /* renamed from: a */
        public final List<UpdatedFop> m225329a() {
            return this.updatedFops;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdatePaymentMethod) && Intrinsics.m123810e(this.updatedFops, ((UpdatePaymentMethod) other).updatedFops);
        }

        public int hashCode() {
            return this.updatedFops.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdatePaymentMethod(updatedFops=" + this.updatedFops + ")";
        }
    }

    /* compiled from: UpdatePaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltd0/b$d;", "", "", "__typename", "Lvd0/a;", "creditCardPaymentFop", "<init>", "(Ljava/lang/String;Lvd0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lvd0/a;", "()Lvd0/a;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td0.b$d, reason: from toString */
    public static final /* data */ class UpdatedFop {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CreditCardPaymentFop creditCardPaymentFop;

        public UpdatedFop(@NotNull String __typename, CreditCardPaymentFop creditCardPaymentFop) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.creditCardPaymentFop = creditCardPaymentFop;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardPaymentFop getCreditCardPaymentFop() {
            return this.creditCardPaymentFop;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatedFop)) {
                return false;
            }
            UpdatedFop updatedFop = (UpdatedFop) other;
            return Intrinsics.m123810e(this.__typename, updatedFop.__typename) && Intrinsics.m123810e(this.creditCardPaymentFop, updatedFop.creditCardPaymentFop);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            CreditCardPaymentFop creditCardPaymentFop = this.creditCardPaymentFop;
            return iHashCode + (creditCardPaymentFop == null ? 0 : creditCardPaymentFop.hashCode());
        }

        @NotNull
        public String toString() {
            return "UpdatedFop(__typename=" + this.__typename + ", creditCardPaymentFop=" + this.creditCardPaymentFop + ")";
        }
    }

    public UpdatePaymentMethodMutation(@NotNull UpdatePaymentMethodMutationRequestInput updatePaymentMethodRequest, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(updatePaymentMethodRequest, "updatePaymentMethodRequest");
        Intrinsics.checkNotNullParameter(context, "context");
        this.updatePaymentMethodRequest = updatePaymentMethodRequest;
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C75477e.f305650a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UpdatePaymentMethodMutationRequestInput getUpdatePaymentMethodRequest() {
        return this.updatePaymentMethodRequest;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m225327a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdatePaymentMethodMutation)) {
            return false;
        }
        UpdatePaymentMethodMutation updatePaymentMethodMutation = (UpdatePaymentMethodMutation) other;
        return Intrinsics.m123810e(this.updatePaymentMethodRequest, updatePaymentMethodMutation.updatePaymentMethodRequest) && Intrinsics.m123810e(this.context, updatePaymentMethodMutation.context);
    }

    public int hashCode() {
        return (this.updatePaymentMethodRequest.hashCode() * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "7b2970e85130b3faf03ea51aa78edb456adbbde0cfd0c5439b0750e80c73bd68";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "UpdatePaymentMethod";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", C85239a0.INSTANCE.m267936a()).m146486e(C82465b.f340411a.m260490a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C75480h.f305656a.m236655a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "UpdatePaymentMethodMutation(updatePaymentMethodRequest=" + this.updatePaymentMethodRequest + ", context=" + this.context + ")";
    }
}

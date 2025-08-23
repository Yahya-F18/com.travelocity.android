package ve;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.RemovePaymentMethodRequestInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p702we.C79346l;
import p702we.C79348n;
import p737xe.PaymentAction;
import p808ze.C87142c;
import qa.InterfaceC62145g;

/* compiled from: RemovePaymentMethodMutation.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,-&)B!\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006."}, m122960d2 = {"Lve/c;", "Lma/q0;", "Lve/c$c;", "Lma/w0;", "Lmd0/u40;", "context", "Lmd0/d53;", "removePaymentMethodRequest", "<init>", "(Lma/w0;Lmd0/d53;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/d53;", "()Lmd0/d53;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ve.c, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class RemovePaymentMethodMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f317090d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ContextInput> context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final RemovePaymentMethodRequestInput removePaymentMethodRequest;

    /* compiled from: RemovePaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lve/c$a;", "", "", "__typename", "Lxe/l;", "paymentAction", "<init>", "(Ljava/lang/String;Lxe/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxe/l;", "()Lxe/l;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ve.c$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentAction paymentAction;

        public Action(@NotNull String __typename, @NotNull PaymentAction paymentAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentAction, "paymentAction");
            this.__typename = __typename;
            this.paymentAction = paymentAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentAction getPaymentAction() {
            return this.paymentAction;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.paymentAction, action.paymentAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paymentAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", paymentAction=" + this.paymentAction + ")";
        }
    }

    /* compiled from: RemovePaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lve/c$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ve.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m243796a() {
            return "mutation RemovePaymentMethod($context: ContextInput, $removePaymentMethodRequest: RemovePaymentMethodRequestInput!) { removePaymentMethod(context: $context, removePaymentMethodRequest: $removePaymentMethodRequest) { actions { __typename ...paymentAction } } }  fragment egdsToast on EGDSToast { text }  fragment egdsText on EGDSText { text }  fragment paymentParagraph on PaymentParagraph { egdsText { __typename ...egdsText } }  fragment icon on Icon { id description size token theme title spotLight }  fragment tertiaryButton on UITertiaryButton { primary accessibility disabled icon { __typename ...icon } analytics { linkName referrerId __typename } __typename }  fragment paymentTertiaryButton on PaymentTertiaryButton { button { __typename ...tertiaryButton } }  fragment paymentDialog on PaymentDialog { elements { __typename ...paymentParagraph ...paymentTertiaryButton } }  fragment messageLink on MessageLink { target text uri }  fragment illustration on Illustration { url id description egdsElementId }  fragment messageContent on MessageContent { theme heading message actions { __typename ...messageLink } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { description token } ... on Illustration { __typename ...illustration } } analyticsKeyword }  fragment signals on PaymentUiSignalWrapper { mappedUiSignal signal { domainInfoList { name refId } signalDetails { detailedDescription reasonUrn summary } type urn } }  fragment graphQLPair on GraphQLPair { key value }  fragment uISignalSummary on UISignalSummary { description reasonUrn summary }  fragment uISignalPayloadSharedType on UISignalPayloadSharedType { metadata { __typename ...graphQLPair } publisherModule signalDetails { __typename ...uISignalSummary } signalUrn }  fragment uISignalSharedType on UISignalSharedType { topic payload { __typename ...uISignalPayloadSharedType } }  fragment paymentAction on PaymentAction { __typename analytics { eventName eventVersion payload } ... on PaymentShowToastMessageAction { toast { __typename ...egdsToast } } ... on PaymentNavigateToExternalLink { navigationLink } ... on PaymentShowDialogAction { dialog { __typename ...paymentDialog } } ... on PaymentShowErrorMessageAction { error { __typename ...messageContent } } ... on PaymentPublishSignalAction { signals { __typename ...signals } serverSignals { __typename ...uISignalSharedType } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: RemovePaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lve/c$c;", "Lma/q0$a;", "Lve/c$d;", "removePaymentMethod", "<init>", "(Lve/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lve/c$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lve/c$d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ve.c$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final RemovePaymentMethod removePaymentMethod;

        public Data(@NotNull RemovePaymentMethod removePaymentMethod) {
            Intrinsics.checkNotNullParameter(removePaymentMethod, "removePaymentMethod");
            this.removePaymentMethod = removePaymentMethod;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RemovePaymentMethod getRemovePaymentMethod() {
            return this.removePaymentMethod;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.removePaymentMethod, ((Data) other).removePaymentMethod);
        }

        public int hashCode() {
            return this.removePaymentMethod.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(removePaymentMethod=" + this.removePaymentMethod + ")";
        }
    }

    /* compiled from: RemovePaymentMethodMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lve/c$d;", "", "", "Lve/c$a;", "actions", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ve.c$d, reason: from toString */
    public static final /* data */ class RemovePaymentMethod {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Action> actions;

        public RemovePaymentMethod(List<Action> list) {
            this.actions = list;
        }

        /* renamed from: a */
        public final List<Action> m243798a() {
            return this.actions;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RemovePaymentMethod) && Intrinsics.m123810e(this.actions, ((RemovePaymentMethod) other).actions);
        }

        public int hashCode() {
            List<Action> list = this.actions;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "RemovePaymentMethod(actions=" + this.actions + ")";
        }
    }

    public RemovePaymentMethodMutation(@NotNull AbstractC46506w0<ContextInput> context, @NotNull RemovePaymentMethodRequestInput removePaymentMethodRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(removePaymentMethodRequest, "removePaymentMethodRequest");
        this.context = context;
        this.removePaymentMethodRequest = removePaymentMethodRequest;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<ContextInput> m243792a() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C79346l.f327121a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final RemovePaymentMethodRequestInput getRemovePaymentMethodRequest() {
        return this.removePaymentMethodRequest;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m243796a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemovePaymentMethodMutation)) {
            return false;
        }
        RemovePaymentMethodMutation removePaymentMethodMutation = (RemovePaymentMethodMutation) other;
        return Intrinsics.m123810e(this.context, removePaymentMethodMutation.context) && Intrinsics.m123810e(this.removePaymentMethodRequest, removePaymentMethodMutation.removePaymentMethodRequest);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.removePaymentMethodRequest.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "aecd78ffda41b729b435f01866c653c3fc95845f6655627a8e14d58da7453cc8";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "RemovePaymentMethod";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C87142c.f360224a.m273458a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C79348n.f327127a.m250103a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "RemovePaymentMethodMutation(context=" + this.context + ", removePaymentMethodRequest=" + this.removePaymentMethodRequest + ")";
    }
}

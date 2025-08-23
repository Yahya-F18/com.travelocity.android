package v30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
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
import md0.DealsShoppingCriteriaInput;
import md0.UpdateDealsTrackingOperationDataInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import w30.C78798m;
import w30.C78801p;
import x30.DealsTrackingView;
import z30.C86710d;

/* compiled from: UpdateDealsTrackingMutation.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004*.1(B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b(\u0010-R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100¨\u00062"}, m122960d2 = {"Lv30/d;", "Lma/q0;", "Lv30/d$b;", "Lmd0/yy4;", "operationData", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/pd0;", "shoppingCriteria", "<init>", "(Lmd0/yy4;Lmd0/u40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/yy4;", "b", "()Lmd0/yy4;", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v30.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class UpdateDealsTrackingMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final UpdateDealsTrackingOperationDataInput operationData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DealsShoppingCriteriaInput> shoppingCriteria;

    /* compiled from: UpdateDealsTrackingMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lv30/d$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v30.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m242437a() {
            return "mutation UpdateDealsTracking($operationData: UpdateDealsTrackingOperationDataInput!, $context: ContextInput!, $shoppingCriteria: DealsShoppingCriteriaInput) { dealsTrackingMutation(context: $context) { updateDealsTracking(operationData: $operationData, shoppingCriteria: $shoppingCriteria) { __typename ...dealsTrackingView } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment dealsClickstreamAnalytics on DealsClickstreamAnalytics { event { __typename ...clickStreamEventFragment } payload }  fragment insightsStandardToggle on InsightsStandardToggle { actionData { __typename ... on DealsToggleActionData { __typename subscriptionId } } actionTrigger { accessibility actionId } toggle { checked checkedAccessibilityLabel checkedDescription checkedLabel enabled uncheckedAccessibilityLabel uncheckedDescription uncheckedLabel } displayAnalytics { __typename ...clickStreamEventFragment } actionAnalytics { __typename ...dealsClickstreamAnalytics } errorStateId }  fragment egdsToast on EGDSToast { text }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment dealsShoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId analytics { __typename ...clientSideAnalytics } accessibility overlayId }  fragment dealsShoppingInvokeFunction on ShoppingInvokeFunction { actionId event { __typename ...clickStreamEventFragment } }  fragment toggleOverlayContainer on ShoppingOverlayContainer { __typename contentId overlayId }  fragment togglesOverlayJoinListContainer on ShoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { __typename ...dealsShoppingNavigateToOverlay } ... on ShoppingInvokeFunction { __typename ...dealsShoppingInvokeFunction } } overlays { __typename ...toggleOverlayContainer } }  fragment toggleOverlayContentContainer on ShoppingProductContentSectionGroupContainer { contentId content { __typename ... on ShoppingProductContentSheet { body { __typename ... on EGDSUnorderedList { listItems { __typename ... on EGDSTextStandardListItem { text } } } } footer { primary buttonType actions { actionId } } header { text } } } displayAnalytics }  fragment dealsTrackingView on DealsTrackingView { graphic { __typename ...UIGraphicFragment } insightsToggle { __typename ...insightsStandardToggle } insightsToast { toast { __typename ...egdsToast } } actionContainer { __typename ...togglesOverlayJoinListContainer } contentContainer { __typename ...toggleOverlayContentContainer } toggleErrorId }";
        }

        public Companion() {
        }
    }

    /* compiled from: UpdateDealsTrackingMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lv30/d$b;", "Lma/q0$a;", "Lv30/d$c;", "dealsTrackingMutation", "<init>", "(Lv30/d$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lv30/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv30/d$c;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v30.d$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsTrackingMutation dealsTrackingMutation;

        public Data(@NotNull DealsTrackingMutation dealsTrackingMutation) {
            Intrinsics.checkNotNullParameter(dealsTrackingMutation, "dealsTrackingMutation");
            this.dealsTrackingMutation = dealsTrackingMutation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsTrackingMutation getDealsTrackingMutation() {
            return this.dealsTrackingMutation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.dealsTrackingMutation, ((Data) other).dealsTrackingMutation);
        }

        public int hashCode() {
            return this.dealsTrackingMutation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(dealsTrackingMutation=" + this.dealsTrackingMutation + ")";
        }
    }

    /* compiled from: UpdateDealsTrackingMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lv30/d$c;", "", "Lv30/d$d;", "updateDealsTracking", "<init>", "(Lv30/d$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv30/d$d;", "()Lv30/d$d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v30.d$c, reason: from toString */
    public static final /* data */ class DealsTrackingMutation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final UpdateDealsTracking updateDealsTracking;

        public DealsTrackingMutation(@NotNull UpdateDealsTracking updateDealsTracking) {
            Intrinsics.checkNotNullParameter(updateDealsTracking, "updateDealsTracking");
            this.updateDealsTracking = updateDealsTracking;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UpdateDealsTracking getUpdateDealsTracking() {
            return this.updateDealsTracking;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DealsTrackingMutation) && Intrinsics.m123810e(this.updateDealsTracking, ((DealsTrackingMutation) other).updateDealsTracking);
        }

        public int hashCode() {
            return this.updateDealsTracking.hashCode();
        }

        @NotNull
        public String toString() {
            return "DealsTrackingMutation(updateDealsTracking=" + this.updateDealsTracking + ")";
        }
    }

    /* compiled from: UpdateDealsTrackingMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv30/d$d;", "", "", "__typename", "Lx30/g;", "dealsTrackingView", "<init>", "(Ljava/lang/String;Lx30/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx30/g;", "()Lx30/g;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v30.d$d, reason: from toString */
    public static final /* data */ class UpdateDealsTracking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsTrackingView dealsTrackingView;

        public UpdateDealsTracking(@NotNull String __typename, @NotNull DealsTrackingView dealsTrackingView) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dealsTrackingView, "dealsTrackingView");
            this.__typename = __typename;
            this.dealsTrackingView = dealsTrackingView;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsTrackingView getDealsTrackingView() {
            return this.dealsTrackingView;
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
            if (!(other instanceof UpdateDealsTracking)) {
                return false;
            }
            UpdateDealsTracking updateDealsTracking = (UpdateDealsTracking) other;
            return Intrinsics.m123810e(this.__typename, updateDealsTracking.__typename) && Intrinsics.m123810e(this.dealsTrackingView, updateDealsTracking.dealsTrackingView);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dealsTrackingView.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateDealsTracking(__typename=" + this.__typename + ", dealsTrackingView=" + this.dealsTrackingView + ")";
        }
    }

    public UpdateDealsTrackingMutation(@NotNull UpdateDealsTrackingOperationDataInput operationData, @NotNull ContextInput context, @NotNull AbstractC46506w0<DealsShoppingCriteriaInput> shoppingCriteria) {
        Intrinsics.checkNotNullParameter(operationData, "operationData");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shoppingCriteria, "shoppingCriteria");
        this.operationData = operationData;
        this.context = context;
        this.shoppingCriteria = shoppingCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C78798m.f323339a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UpdateDealsTrackingOperationDataInput getOperationData() {
        return this.operationData;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<DealsShoppingCriteriaInput> m242436c() {
        return this.shoppingCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m242437a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateDealsTrackingMutation)) {
            return false;
        }
        UpdateDealsTrackingMutation updateDealsTrackingMutation = (UpdateDealsTrackingMutation) other;
        return Intrinsics.m123810e(this.operationData, updateDealsTrackingMutation.operationData) && Intrinsics.m123810e(this.context, updateDealsTrackingMutation.context) && Intrinsics.m123810e(this.shoppingCriteria, updateDealsTrackingMutation.shoppingCriteria);
    }

    public int hashCode() {
        return (((this.operationData.hashCode() * 31) + this.context.hashCode()) * 31) + this.shoppingCriteria.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "76ef5705a6a2eda920de4cd41d90e3aae8e9968866069cd3d905150699476a4b";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "UpdateDealsTracking";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C86710d.f357821a.m272197a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C78801p.f323345a.m247462a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "UpdateDealsTrackingMutation(operationData=" + this.operationData + ", context=" + this.context + ", shoppingCriteria=" + this.shoppingCriteria + ")";
    }
}

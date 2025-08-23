package v30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.DisableDealsTrackingOperationDataInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import w30.C78794i;
import w30.C78797l;
import x30.DealsTrackingView;
import z30.C86709c;

/* compiled from: DisableDealsTrackingMutation.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004(+,%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006-"}, m122960d2 = {"Lv30/c;", "Lma/q0;", "Lv30/c$b;", "Lmd0/u40;", "context", "Lmd0/fh0;", "operationData", "<init>", "(Lmd0/u40;Lmd0/fh0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/fh0;", "()Lmd0/fh0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v30.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class DisableDealsTrackingMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DisableDealsTrackingOperationDataInput operationData;

    /* compiled from: DisableDealsTrackingMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lv30/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v30.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m242429a() {
            return "mutation DisableDealsTracking($context: ContextInput!, $operationData: DisableDealsTrackingOperationDataInput!) { dealsTrackingMutation(context: $context) { disableDealsTracking(operationData: $operationData) { __typename ...dealsTrackingView } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment dealsClickstreamAnalytics on DealsClickstreamAnalytics { event { __typename ...clickStreamEventFragment } payload }  fragment insightsStandardToggle on InsightsStandardToggle { actionData { __typename ... on DealsToggleActionData { __typename subscriptionId } } actionTrigger { accessibility actionId } toggle { checked checkedAccessibilityLabel checkedDescription checkedLabel enabled uncheckedAccessibilityLabel uncheckedDescription uncheckedLabel } displayAnalytics { __typename ...clickStreamEventFragment } actionAnalytics { __typename ...dealsClickstreamAnalytics } errorStateId }  fragment egdsToast on EGDSToast { text }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment dealsShoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId analytics { __typename ...clientSideAnalytics } accessibility overlayId }  fragment dealsShoppingInvokeFunction on ShoppingInvokeFunction { actionId event { __typename ...clickStreamEventFragment } }  fragment toggleOverlayContainer on ShoppingOverlayContainer { __typename contentId overlayId }  fragment togglesOverlayJoinListContainer on ShoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { __typename ...dealsShoppingNavigateToOverlay } ... on ShoppingInvokeFunction { __typename ...dealsShoppingInvokeFunction } } overlays { __typename ...toggleOverlayContainer } }  fragment toggleOverlayContentContainer on ShoppingProductContentSectionGroupContainer { contentId content { __typename ... on ShoppingProductContentSheet { body { __typename ... on EGDSUnorderedList { listItems { __typename ... on EGDSTextStandardListItem { text } } } } footer { primary buttonType actions { actionId } } header { text } } } displayAnalytics }  fragment dealsTrackingView on DealsTrackingView { graphic { __typename ...UIGraphicFragment } insightsToggle { __typename ...insightsStandardToggle } insightsToast { toast { __typename ...egdsToast } } actionContainer { __typename ...togglesOverlayJoinListContainer } contentContainer { __typename ...toggleOverlayContentContainer } toggleErrorId }";
        }

        public Companion() {
        }
    }

    /* compiled from: DisableDealsTrackingMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lv30/c$b;", "Lma/q0$a;", "Lv30/c$c;", "dealsTrackingMutation", "<init>", "(Lv30/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lv30/c$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv30/c$c;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v30.c$b, reason: from toString */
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

    /* compiled from: DisableDealsTrackingMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lv30/c$c;", "", "Lv30/c$d;", "disableDealsTracking", "<init>", "(Lv30/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv30/c$d;", "()Lv30/c$d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v30.c$c, reason: from toString */
    public static final /* data */ class DealsTrackingMutation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DisableDealsTracking disableDealsTracking;

        public DealsTrackingMutation(@NotNull DisableDealsTracking disableDealsTracking) {
            Intrinsics.checkNotNullParameter(disableDealsTracking, "disableDealsTracking");
            this.disableDealsTracking = disableDealsTracking;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DisableDealsTracking getDisableDealsTracking() {
            return this.disableDealsTracking;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DealsTrackingMutation) && Intrinsics.m123810e(this.disableDealsTracking, ((DealsTrackingMutation) other).disableDealsTracking);
        }

        public int hashCode() {
            return this.disableDealsTracking.hashCode();
        }

        @NotNull
        public String toString() {
            return "DealsTrackingMutation(disableDealsTracking=" + this.disableDealsTracking + ")";
        }
    }

    /* compiled from: DisableDealsTrackingMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv30/c$d;", "", "", "__typename", "Lx30/g;", "dealsTrackingView", "<init>", "(Ljava/lang/String;Lx30/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx30/g;", "()Lx30/g;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v30.c$d, reason: from toString */
    public static final /* data */ class DisableDealsTracking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsTrackingView dealsTrackingView;

        public DisableDealsTracking(@NotNull String __typename, @NotNull DealsTrackingView dealsTrackingView) {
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
            if (!(other instanceof DisableDealsTracking)) {
                return false;
            }
            DisableDealsTracking disableDealsTracking = (DisableDealsTracking) other;
            return Intrinsics.m123810e(this.__typename, disableDealsTracking.__typename) && Intrinsics.m123810e(this.dealsTrackingView, disableDealsTracking.dealsTrackingView);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dealsTrackingView.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisableDealsTracking(__typename=" + this.__typename + ", dealsTrackingView=" + this.dealsTrackingView + ")";
        }
    }

    public DisableDealsTrackingMutation(@NotNull ContextInput context, @NotNull DisableDealsTrackingOperationDataInput operationData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operationData, "operationData");
        this.context = context;
        this.operationData = operationData;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C78794i.f323332a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DisableDealsTrackingOperationDataInput getOperationData() {
        return this.operationData;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m242429a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisableDealsTrackingMutation)) {
            return false;
        }
        DisableDealsTrackingMutation disableDealsTrackingMutation = (DisableDealsTrackingMutation) other;
        return Intrinsics.m123810e(this.context, disableDealsTrackingMutation.context) && Intrinsics.m123810e(this.operationData, disableDealsTrackingMutation.operationData);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.operationData.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "70bd68769ece1f06b693435d5d203cb81df08b24b408edbd4055f6e073be6865";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "DisableDealsTracking";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C86709c.f357817a.m272196a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C78797l.f323338a.m247455a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "DisableDealsTrackingMutation(context=" + this.context + ", operationData=" + this.operationData + ")";
    }
}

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
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.DealsShoppingCriteriaInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import w30.C78790e;
import w30.C78793h;
import z30.C86708b;

/* compiled from: DealsTrackingInsightsQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004(+,%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006-"}, m122960d2 = {"Lv30/b;", "Lma/y0;", "Lv30/b$b;", "Lmd0/u40;", "context", "Lmd0/pd0;", "dealsShoppingCriteria", "<init>", "(Lmd0/u40;Lmd0/pd0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/pd0;", "()Lmd0/pd0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v30.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class DealsTrackingInsightsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DealsShoppingCriteriaInput dealsShoppingCriteria;

    /* compiled from: DealsTrackingInsightsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lv30/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v30.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m242422a() {
            return "query DealsTrackingInsights($context: ContextInput!, $dealsShoppingCriteria: DealsShoppingCriteriaInput!) { dealsTrackingInsights(context: $context) { dealsTrackingView(shoppingCriteria: $dealsShoppingCriteria) { __typename ...dealsTrackingView } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment dealsClickstreamAnalytics on DealsClickstreamAnalytics { event { __typename ...clickStreamEventFragment } payload }  fragment insightsStandardToggle on InsightsStandardToggle { actionData { __typename ... on DealsToggleActionData { __typename subscriptionId } } actionTrigger { accessibility actionId } toggle { checked checkedAccessibilityLabel checkedDescription checkedLabel enabled uncheckedAccessibilityLabel uncheckedDescription uncheckedLabel } displayAnalytics { __typename ...clickStreamEventFragment } actionAnalytics { __typename ...dealsClickstreamAnalytics } errorStateId }  fragment egdsToast on EGDSToast { text }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment dealsShoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId analytics { __typename ...clientSideAnalytics } accessibility overlayId }  fragment dealsShoppingInvokeFunction on ShoppingInvokeFunction { actionId event { __typename ...clickStreamEventFragment } }  fragment toggleOverlayContainer on ShoppingOverlayContainer { __typename contentId overlayId }  fragment togglesOverlayJoinListContainer on ShoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { __typename ...dealsShoppingNavigateToOverlay } ... on ShoppingInvokeFunction { __typename ...dealsShoppingInvokeFunction } } overlays { __typename ...toggleOverlayContainer } }  fragment toggleOverlayContentContainer on ShoppingProductContentSectionGroupContainer { contentId content { __typename ... on ShoppingProductContentSheet { body { __typename ... on EGDSUnorderedList { listItems { __typename ... on EGDSTextStandardListItem { text } } } } footer { primary buttonType actions { actionId } } header { text } } } displayAnalytics }  fragment dealsTrackingView on DealsTrackingView { graphic { __typename ...UIGraphicFragment } insightsToggle { __typename ...insightsStandardToggle } insightsToast { toast { __typename ...egdsToast } } actionContainer { __typename ...togglesOverlayJoinListContainer } contentContainer { __typename ...toggleOverlayContentContainer } toggleErrorId }";
        }

        public Companion() {
        }
    }

    /* compiled from: DealsTrackingInsightsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lv30/b$b;", "Lma/y0$a;", "Lv30/b$c;", "dealsTrackingInsights", "<init>", "(Lv30/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lv30/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv30/b$c;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v30.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsTrackingInsights dealsTrackingInsights;

        public Data(@NotNull DealsTrackingInsights dealsTrackingInsights) {
            Intrinsics.checkNotNullParameter(dealsTrackingInsights, "dealsTrackingInsights");
            this.dealsTrackingInsights = dealsTrackingInsights;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsTrackingInsights getDealsTrackingInsights() {
            return this.dealsTrackingInsights;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.dealsTrackingInsights, ((Data) other).dealsTrackingInsights);
        }

        public int hashCode() {
            return this.dealsTrackingInsights.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(dealsTrackingInsights=" + this.dealsTrackingInsights + ")";
        }
    }

    /* compiled from: DealsTrackingInsightsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lv30/b$c;", "", "Lv30/b$d;", "dealsTrackingView", "<init>", "(Lv30/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv30/b$d;", "()Lv30/b$d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v30.b$c, reason: from toString */
    public static final /* data */ class DealsTrackingInsights {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final DealsTrackingView dealsTrackingView;

        public DealsTrackingInsights(DealsTrackingView dealsTrackingView) {
            this.dealsTrackingView = dealsTrackingView;
        }

        /* renamed from: a, reason: from getter */
        public final DealsTrackingView getDealsTrackingView() {
            return this.dealsTrackingView;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DealsTrackingInsights) && Intrinsics.m123810e(this.dealsTrackingView, ((DealsTrackingInsights) other).dealsTrackingView);
        }

        public int hashCode() {
            DealsTrackingView dealsTrackingView = this.dealsTrackingView;
            if (dealsTrackingView == null) {
                return 0;
            }
            return dealsTrackingView.hashCode();
        }

        @NotNull
        public String toString() {
            return "DealsTrackingInsights(dealsTrackingView=" + this.dealsTrackingView + ")";
        }
    }

    /* compiled from: DealsTrackingInsightsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv30/b$d;", "", "", "__typename", "Lx30/g;", "dealsTrackingView", "<init>", "(Ljava/lang/String;Lx30/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx30/g;", "()Lx30/g;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v30.b$d, reason: from toString */
    public static final /* data */ class DealsTrackingView {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final x30.DealsTrackingView dealsTrackingView;

        public DealsTrackingView(@NotNull String __typename, x30.DealsTrackingView dealsTrackingView) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.dealsTrackingView = dealsTrackingView;
        }

        /* renamed from: a, reason: from getter */
        public final x30.DealsTrackingView getDealsTrackingView() {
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
            if (!(other instanceof DealsTrackingView)) {
                return false;
            }
            DealsTrackingView dealsTrackingView = (DealsTrackingView) other;
            return Intrinsics.m123810e(this.__typename, dealsTrackingView.__typename) && Intrinsics.m123810e(this.dealsTrackingView, dealsTrackingView.dealsTrackingView);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            x30.DealsTrackingView dealsTrackingView = this.dealsTrackingView;
            return iHashCode + (dealsTrackingView == null ? 0 : dealsTrackingView.hashCode());
        }

        @NotNull
        public String toString() {
            return "DealsTrackingView(__typename=" + this.__typename + ", dealsTrackingView=" + this.dealsTrackingView + ")";
        }
    }

    public DealsTrackingInsightsQuery(@NotNull ContextInput context, @NotNull DealsShoppingCriteriaInput dealsShoppingCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dealsShoppingCriteria, "dealsShoppingCriteria");
        this.context = context;
        this.dealsShoppingCriteria = dealsShoppingCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C78790e.f323325a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DealsShoppingCriteriaInput getDealsShoppingCriteria() {
        return this.dealsShoppingCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m242422a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsTrackingInsightsQuery)) {
            return false;
        }
        DealsTrackingInsightsQuery dealsTrackingInsightsQuery = (DealsTrackingInsightsQuery) other;
        return Intrinsics.m123810e(this.context, dealsTrackingInsightsQuery.context) && Intrinsics.m123810e(this.dealsShoppingCriteria, dealsTrackingInsightsQuery.dealsShoppingCriteria);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.dealsShoppingCriteria.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "3e8267150338f61afcc1e4d9c94c191820d136719c978f55230b3fecc3fc8601";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "DealsTrackingInsights";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C86708b.f357813a.m272195a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C78793h.f323331a.m247448a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "DealsTrackingInsightsQuery(context=" + this.context + ", dealsShoppingCriteria=" + this.dealsShoppingCriteria + ")";
    }
}

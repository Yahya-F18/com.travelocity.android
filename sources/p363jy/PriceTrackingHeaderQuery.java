package p363jy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ky.C42369g;
import ky.C42371i;
import ly.LodgingPriceInsightTrackingView;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p458ny.C56399c;
import qa.InterfaceC62145g;

/* compiled from: PriceTrackingHeaderQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+.(B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b \u0010\u000fJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u0010\u000fR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102¨\u00064"}, m122960d2 = {"Ljy/c;", "Lma/y0;", "Ljy/c$b;", "Lmd0/u40;", "context", "", "freshInstall", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "<init>", "(Lmd0/u40;ZLjava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Z", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Lma/w0;", "()Lma/w0;", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jy.c, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PriceTrackingHeaderQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f148367f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean freshInstall;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String propertyId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria;

    /* compiled from: PriceTrackingHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljy/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jy.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m114960a() {
            return "query PriceTrackingHeaderQuery($context: ContextInput!, $freshInstall: Boolean!, $propertyId: String!, $searchCriteria: PropertySearchCriteriaInput) { priceTrackingHeaderQuery(context: $context, freshInstall: $freshInstall, propertyId: $propertyId, searchCriteria: $searchCriteria) { __typename ...lodgingPriceInsightTrackingView } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsToast on EGDSToast { text }  fragment lodgingPriceInsightsTrackingToast on LodgingPriceInsightsTrackingToast { impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } toast { __typename ...egdsToast } type }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment lodgingPriceInsightTrackingAction on LodgingPriceInsightTrackingAction { description { __typename ...egdsStylizedText } actionType impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } priceInsightsTrackingToasts { __typename ...lodgingPriceInsightsTrackingToast } priceTrackingButton { __typename ...uiPrimaryButton } }  fragment lodgingPriceInsightTrackingView on LodgingPriceInsightTrackingView { actions { __typename ...lodgingPriceInsightTrackingAction } showBottomSheet subscriptionId subscriptionStatus }";
        }

        public Companion() {
        }
    }

    /* compiled from: PriceTrackingHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljy/c$b;", "Lma/y0$a;", "Ljy/c$c;", "priceTrackingHeaderQuery", "<init>", "(Ljy/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljy/c$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljy/c$c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jy.c$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceTrackingHeaderQuery priceTrackingHeaderQuery;

        public Data(@NotNull PriceTrackingHeaderQuery priceTrackingHeaderQuery) {
            Intrinsics.checkNotNullParameter(priceTrackingHeaderQuery, "priceTrackingHeaderQuery");
            this.priceTrackingHeaderQuery = priceTrackingHeaderQuery;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PriceTrackingHeaderQuery getPriceTrackingHeaderQuery() {
            return this.priceTrackingHeaderQuery;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.priceTrackingHeaderQuery, ((Data) other).priceTrackingHeaderQuery);
        }

        public int hashCode() {
            return this.priceTrackingHeaderQuery.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(priceTrackingHeaderQuery=" + this.priceTrackingHeaderQuery + ")";
        }
    }

    /* compiled from: PriceTrackingHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljy/c$c;", "", "", "__typename", "Lly/g;", "lodgingPriceInsightTrackingView", "<init>", "(Ljava/lang/String;Lly/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lly/g;", "()Lly/g;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jy.c$c, reason: from toString */
    public static final /* data */ class PriceTrackingHeaderQuery {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView;

        public PriceTrackingHeaderQuery(@NotNull String __typename, @NotNull LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingPriceInsightTrackingView, "lodgingPriceInsightTrackingView");
            this.__typename = __typename;
            this.lodgingPriceInsightTrackingView = lodgingPriceInsightTrackingView;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingPriceInsightTrackingView getLodgingPriceInsightTrackingView() {
            return this.lodgingPriceInsightTrackingView;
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
            if (!(other instanceof PriceTrackingHeaderQuery)) {
                return false;
            }
            PriceTrackingHeaderQuery priceTrackingHeaderQuery = (PriceTrackingHeaderQuery) other;
            return Intrinsics.m123810e(this.__typename, priceTrackingHeaderQuery.__typename) && Intrinsics.m123810e(this.lodgingPriceInsightTrackingView, priceTrackingHeaderQuery.lodgingPriceInsightTrackingView);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingPriceInsightTrackingView.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceTrackingHeaderQuery(__typename=" + this.__typename + ", lodgingPriceInsightTrackingView=" + this.lodgingPriceInsightTrackingView + ")";
        }
    }

    public PriceTrackingHeaderQuery(@NotNull ContextInput context, boolean z14, @NotNull String propertyId, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        this.context = context;
        this.freshInstall = z14;
        this.propertyId = propertyId;
        this.searchCriteria = searchCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C42369g.f168086a, false, 1, null);
    }

    /* renamed from: b, reason: from getter */
    public final boolean getFreshInstall() {
        return this.freshInstall;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m114959d() {
        return this.searchCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m114960a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceTrackingHeaderQuery)) {
            return false;
        }
        PriceTrackingHeaderQuery priceTrackingHeaderQuery = (PriceTrackingHeaderQuery) other;
        return Intrinsics.m123810e(this.context, priceTrackingHeaderQuery.context) && this.freshInstall == priceTrackingHeaderQuery.freshInstall && Intrinsics.m123810e(this.propertyId, priceTrackingHeaderQuery.propertyId) && Intrinsics.m123810e(this.searchCriteria, priceTrackingHeaderQuery.searchCriteria);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + Boolean.hashCode(this.freshInstall)) * 31) + this.propertyId.hashCode()) * 31) + this.searchCriteria.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "a4b1f02f63b938eeddf7386a603f244f5e57dd342cf66b636ac1289189ec3a64";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PriceTrackingHeaderQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C56399c.f223521a.m175695a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C42371i.f168092a.m133477a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PriceTrackingHeaderQuery(context=" + this.context + ", freshInstall=" + this.freshInstall + ", propertyId=" + this.propertyId + ", searchCriteria=" + this.searchCriteria + ")";
    }

    public /* synthetic */ PriceTrackingHeaderQuery(ContextInput contextInput, boolean z14, String str, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, z14, str, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}

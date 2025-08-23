package p457nx;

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
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p496ox.C58476e;
import p496ox.C58479h;
import p587rx.APIPriceInsightLivePriceDetail;
import p719wx.C81024b;
import qa.InterfaceC62145g;

/* compiled from: PriceInsightLivePriceQuery.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004*,0'B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010!\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/¨\u00061"}, m122960d2 = {"Lnx/b;", "Lma/y0;", "Lnx/b$b;", "Lmd0/u40;", "context", "", "", "subscriptionIds", "Lma/w0;", "", "displayedIndex", "<init>", "(Lmd0/u40;Ljava/util/List;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lma/w0;", "()Lma/w0;", "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nx.b, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PriceInsightLivePriceQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> subscriptionIds;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> displayedIndex;

    /* compiled from: PriceInsightLivePriceQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lnx/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m175606a() {
            return "query priceInsightLivePrice($context: ContextInput!, $subscriptionIds: [String!]!, $displayedIndex: Int) { priceInsights(context: $context) { priceInsightsTrackingLivePrice(subscriptionIds: $subscriptionIds, displayedIndex: $displayedIndex) { __typename ...APIPriceInsightLivePriceDetail } } }  fragment APIClientAccessibility on ClientAccessibility { text }  fragment APIPriceInsightLivePriceDetail on PriceInsightsTrackingLivePrice { displayAnalyticsList { referrerId event } onClickAnalyticsList { linkName referrerId } lastSeenPriceLabel { text } livePriceLabel { __typename ... on EGDSIconText { text icon { id token title theme size } } ... on EGDSStylizedText { text } ... on EGDSText { text } } livePriceUnavailableLabel { text icon { id token title theme size } } seenAction { accessibility priceValue subscriptionId } subscriptionId accessibility { __typename ...APIClientAccessibility } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PriceInsightLivePriceQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lnx/b$b;", "Lma/y0$a;", "Lnx/b$c;", "priceInsights", "<init>", "(Lnx/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lnx/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lnx/b$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PriceInsights priceInsights;

        public Data(PriceInsights priceInsights) {
            this.priceInsights = priceInsights;
        }

        /* renamed from: a, reason: from getter */
        public final PriceInsights getPriceInsights() {
            return this.priceInsights;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.priceInsights, ((Data) other).priceInsights);
        }

        public int hashCode() {
            PriceInsights priceInsights = this.priceInsights;
            if (priceInsights == null) {
                return 0;
            }
            return priceInsights.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(priceInsights=" + this.priceInsights + ")";
        }
    }

    /* compiled from: PriceInsightLivePriceQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lnx/b$c;", "", "", "Lnx/b$d;", "priceInsightsTrackingLivePrice", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.b$c, reason: from toString */
    public static final /* data */ class PriceInsights {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<PriceInsightsTrackingLivePrice> priceInsightsTrackingLivePrice;

        public PriceInsights(List<PriceInsightsTrackingLivePrice> list) {
            this.priceInsightsTrackingLivePrice = list;
        }

        /* renamed from: a */
        public final List<PriceInsightsTrackingLivePrice> m175608a() {
            return this.priceInsightsTrackingLivePrice;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PriceInsights) && Intrinsics.m123810e(this.priceInsightsTrackingLivePrice, ((PriceInsights) other).priceInsightsTrackingLivePrice);
        }

        public int hashCode() {
            List<PriceInsightsTrackingLivePrice> list = this.priceInsightsTrackingLivePrice;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceInsights(priceInsightsTrackingLivePrice=" + this.priceInsightsTrackingLivePrice + ")";
        }
    }

    /* compiled from: PriceInsightLivePriceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnx/b$d;", "", "", "__typename", "Lrx/j0;", "aPIPriceInsightLivePriceDetail", "<init>", "(Ljava/lang/String;Lrx/j0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/j0;", "()Lrx/j0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.b$d, reason: from toString */
    public static final /* data */ class PriceInsightsTrackingLivePrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightLivePriceDetail aPIPriceInsightLivePriceDetail;

        public PriceInsightsTrackingLivePrice(@NotNull String __typename, @NotNull APIPriceInsightLivePriceDetail aPIPriceInsightLivePriceDetail) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightLivePriceDetail, "aPIPriceInsightLivePriceDetail");
            this.__typename = __typename;
            this.aPIPriceInsightLivePriceDetail = aPIPriceInsightLivePriceDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightLivePriceDetail getAPIPriceInsightLivePriceDetail() {
            return this.aPIPriceInsightLivePriceDetail;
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
            if (!(other instanceof PriceInsightsTrackingLivePrice)) {
                return false;
            }
            PriceInsightsTrackingLivePrice priceInsightsTrackingLivePrice = (PriceInsightsTrackingLivePrice) other;
            return Intrinsics.m123810e(this.__typename, priceInsightsTrackingLivePrice.__typename) && Intrinsics.m123810e(this.aPIPriceInsightLivePriceDetail, priceInsightsTrackingLivePrice.aPIPriceInsightLivePriceDetail);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightLivePriceDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceInsightsTrackingLivePrice(__typename=" + this.__typename + ", aPIPriceInsightLivePriceDetail=" + this.aPIPriceInsightLivePriceDetail + ")";
        }
    }

    public PriceInsightLivePriceQuery(@NotNull ContextInput context, @NotNull List<String> subscriptionIds, @NotNull AbstractC46506w0<Integer> displayedIndex) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subscriptionIds, "subscriptionIds");
        Intrinsics.checkNotNullParameter(displayedIndex, "displayedIndex");
        this.context = context;
        this.subscriptionIds = subscriptionIds;
        this.displayedIndex = displayedIndex;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C58476e.f232587a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Integer> m175604b() {
        return this.displayedIndex;
    }

    @NotNull
    /* renamed from: c */
    public final List<String> m175605c() {
        return this.subscriptionIds;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m175606a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInsightLivePriceQuery)) {
            return false;
        }
        PriceInsightLivePriceQuery priceInsightLivePriceQuery = (PriceInsightLivePriceQuery) other;
        return Intrinsics.m123810e(this.context, priceInsightLivePriceQuery.context) && Intrinsics.m123810e(this.subscriptionIds, priceInsightLivePriceQuery.subscriptionIds) && Intrinsics.m123810e(this.displayedIndex, priceInsightLivePriceQuery.displayedIndex);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.subscriptionIds.hashCode()) * 31) + this.displayedIndex.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b19dae70fd02b37b38510fbc27b88c4d3f2999065ab3a1a058b4ff283fd93e8b";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "priceInsightLivePrice";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C81024b.f334701a.m256276a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C58479h.f232593a.m182827a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PriceInsightLivePriceQuery(context=" + this.context + ", subscriptionIds=" + this.subscriptionIds + ", displayedIndex=" + this.displayedIndex + ")";
    }

    public /* synthetic */ PriceInsightLivePriceQuery(ContextInput contextInput, List list, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, list, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}

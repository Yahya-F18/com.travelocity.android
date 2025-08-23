package af;

import bf.C6438a;
import bf.C6440c;
import cf.InsurtechPostBookResponse;
import com.appsflyer.AdRevenueScheme;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.p063eg.clickstream.serde.Key;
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
import md0.InsurTechComponentPlacementInput;
import md0.InsurtechMetadataInput;
import md0.InsurtechPostBookCriteriaInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p208ef.C24673a;
import qa.InterfaceC62145g;

/* compiled from: InsurtechPostBookViewResolutionQuery.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003-/*B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u00101\u001a\u0004\b2\u00103R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b-\u00105¨\u00067"}, m122960d2 = {"Laf/a;", "Lma/y0;", "Laf/a$b;", "Lmd0/u40;", "context", "Lmd0/yp1;", AdRevenueScheme.PLACEMENT, "Lmd0/rt1;", "shoppingCriteria", "Lma/w0;", "Lmd0/ht1;", Key.METADATA, "<init>", "(Lmd0/u40;Lmd0/yp1;Lmd0/rt1;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/yp1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/yp1;", "Lmd0/rt1;", "d", "()Lmd0/rt1;", "Lma/w0;", "()Lma/w0;", "e", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class InsurtechPostBookViewResolutionQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f3811f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InsurTechComponentPlacementInput placement;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final InsurtechPostBookCriteriaInput shoppingCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<InsurtechMetadataInput> metadata;

    /* compiled from: InsurtechPostBookViewResolutionQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Laf/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: af.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m2466a() {
            return "query InsurtechPostBookViewResolutionQuery($context: ContextInput!, $placement: InsurTechComponentPlacementInput!, $shoppingCriteria: InsurtechPostBookCriteriaInput!, $metadata: InsurtechMetadataInput) { insurtechPostBookWithViewResolution(context: $context, placement: $placement, shoppingCriteria: $shoppingCriteria, metadata: $metadata) { __typename ...InsurtechPostBookResponse } }  fragment InsurtechSectionDetail on InsurtechSectionDetail { id type config { isFooter } }  fragment insurtechClickstreamAnalyticsData on InsurtechClickstreamAnalyticsData { referenceId eventName eventVersion payload }  fragment InsurtechPostBookModule on InsurtechPostBookBasicModuleDetail { id views { id type sections { __typename ...InsurtechSectionDetail } analytics { __typename ...insurtechClickstreamAnalyticsData } } selectedView }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment HttpURI on HttpURI { relativePath value }  fragment InsurtechResourceLinkAction on InsurtechResourceLinkAction { link { analytics { __typename ...clientSideAnalytics } accessibility resource { __typename ...HttpURI } target } analytics { __typename ...clientSideAnalytics } egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } accessibility }  fragment InsurtechPostBookStandardMessagingCard on InsurtechStandardMessagingCard { id card { heading message graphic { __typename ...UIGraphicFragment } } cardAction { __typename ...InsurtechResourceLinkAction } actionGraphic { __typename ...UIGraphicFragment } }  fragment InsurtechPostBookData on InsurtechBasicPostBookData { card { __typename id ...InsurtechPostBookStandardMessagingCard } }  fragment InsurtechBasicErrorTemplate on InsurtechBasicErrorTemplate { type message analytics { __typename ...clientSideAnalytics } egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } }  fragment InsurtechPostBookResponse on InsurtechBasicPostBookResponse { modules { __typename ...InsurtechPostBookModule } data { __typename ...InsurtechPostBookData } error { __typename ...InsurtechBasicErrorTemplate } }";
        }

        public Companion() {
        }
    }

    /* compiled from: InsurtechPostBookViewResolutionQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Laf/a$b;", "Lma/y0$a;", "Laf/a$c;", "insurtechPostBookWithViewResolution", "<init>", "(Laf/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Laf/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Laf/a$c;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: af.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final InsurtechPostBookWithViewResolution insurtechPostBookWithViewResolution;

        public Data(InsurtechPostBookWithViewResolution insurtechPostBookWithViewResolution) {
            this.insurtechPostBookWithViewResolution = insurtechPostBookWithViewResolution;
        }

        /* renamed from: a, reason: from getter */
        public final InsurtechPostBookWithViewResolution getInsurtechPostBookWithViewResolution() {
            return this.insurtechPostBookWithViewResolution;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.insurtechPostBookWithViewResolution, ((Data) other).insurtechPostBookWithViewResolution);
        }

        public int hashCode() {
            InsurtechPostBookWithViewResolution insurtechPostBookWithViewResolution = this.insurtechPostBookWithViewResolution;
            if (insurtechPostBookWithViewResolution == null) {
                return 0;
            }
            return insurtechPostBookWithViewResolution.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(insurtechPostBookWithViewResolution=" + this.insurtechPostBookWithViewResolution + ")";
        }
    }

    /* compiled from: InsurtechPostBookViewResolutionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Laf/a$c;", "", "", "__typename", "Lcf/g0;", "insurtechPostBookResponse", "<init>", "(Ljava/lang/String;Lcf/g0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcf/g0;", "()Lcf/g0;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: af.a$c, reason: from toString */
    public static final /* data */ class InsurtechPostBookWithViewResolution {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final InsurtechPostBookResponse insurtechPostBookResponse;

        public InsurtechPostBookWithViewResolution(@NotNull String __typename, InsurtechPostBookResponse insurtechPostBookResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.insurtechPostBookResponse = insurtechPostBookResponse;
        }

        /* renamed from: a, reason: from getter */
        public final InsurtechPostBookResponse getInsurtechPostBookResponse() {
            return this.insurtechPostBookResponse;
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
            if (!(other instanceof InsurtechPostBookWithViewResolution)) {
                return false;
            }
            InsurtechPostBookWithViewResolution insurtechPostBookWithViewResolution = (InsurtechPostBookWithViewResolution) other;
            return Intrinsics.m123810e(this.__typename, insurtechPostBookWithViewResolution.__typename) && Intrinsics.m123810e(this.insurtechPostBookResponse, insurtechPostBookWithViewResolution.insurtechPostBookResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            InsurtechPostBookResponse insurtechPostBookResponse = this.insurtechPostBookResponse;
            return iHashCode + (insurtechPostBookResponse == null ? 0 : insurtechPostBookResponse.hashCode());
        }

        @NotNull
        public String toString() {
            return "InsurtechPostBookWithViewResolution(__typename=" + this.__typename + ", insurtechPostBookResponse=" + this.insurtechPostBookResponse + ")";
        }
    }

    public InsurtechPostBookViewResolutionQuery(@NotNull ContextInput context, @NotNull InsurTechComponentPlacementInput placement, @NotNull InsurtechPostBookCriteriaInput shoppingCriteria, @NotNull AbstractC46506w0<InsurtechMetadataInput> metadata) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(shoppingCriteria, "shoppingCriteria");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.context = context;
        this.placement = placement;
        this.shoppingCriteria = shoppingCriteria;
        this.metadata = metadata;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C6438a.f33534a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<InsurtechMetadataInput> m2463b() {
        return this.metadata;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final InsurTechComponentPlacementInput getPlacement() {
        return this.placement;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final InsurtechPostBookCriteriaInput getShoppingCriteria() {
        return this.shoppingCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m2466a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechPostBookViewResolutionQuery)) {
            return false;
        }
        InsurtechPostBookViewResolutionQuery insurtechPostBookViewResolutionQuery = (InsurtechPostBookViewResolutionQuery) other;
        return Intrinsics.m123810e(this.context, insurtechPostBookViewResolutionQuery.context) && Intrinsics.m123810e(this.placement, insurtechPostBookViewResolutionQuery.placement) && Intrinsics.m123810e(this.shoppingCriteria, insurtechPostBookViewResolutionQuery.shoppingCriteria) && Intrinsics.m123810e(this.metadata, insurtechPostBookViewResolutionQuery.metadata);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.placement.hashCode()) * 31) + this.shoppingCriteria.hashCode()) * 31) + this.metadata.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "d675fe2c695f3491487e11fcbd40d563255f726400524c372e29081b58638604";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "InsurtechPostBookViewResolutionQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C24673a.f88076a.m72972a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C6440c.f33540a.m28005a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "InsurtechPostBookViewResolutionQuery(context=" + this.context + ", placement=" + this.placement + ", shoppingCriteria=" + this.shoppingCriteria + ", metadata=" + this.metadata + ")";
    }
}

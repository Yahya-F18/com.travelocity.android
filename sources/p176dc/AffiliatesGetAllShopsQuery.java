package p176dc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ec.C24474e;
import ec.C24476g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.AffiliatesClientContextInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesGetTravelerShopsFailureResponse;
import p237fc.AffiliatesGetTravelerShopsSuccessResponse;
import p286hc.C31816b;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesGetAllShopsQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004+%,'B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*¨\u0006-"}, m122960d2 = {"Ldc/b;", "Lma/y0;", "Ldc/b$c;", "Lmd0/u40;", "context", "Lmd0/s7;", "clientContext", "<init>", "(Lmd0/u40;Lmd0/s7;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/s7;", "()Lmd0/s7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dc.b, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesGetAllShopsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f74634d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesClientContextInput clientContext;

    /* compiled from: AffiliatesGetAllShopsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ldc/b$a;", "", "Ldc/b$d;", "getTravelerShops", "<init>", "(Ldc/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldc/b$d;", "()Ldc/b$d;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dc.b$a, reason: from toString */
    public static final /* data */ class AffiliatesTravelerShops {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final GetTravelerShops getTravelerShops;

        public AffiliatesTravelerShops(@NotNull GetTravelerShops getTravelerShops) {
            Intrinsics.checkNotNullParameter(getTravelerShops, "getTravelerShops");
            this.getTravelerShops = getTravelerShops;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final GetTravelerShops getGetTravelerShops() {
            return this.getTravelerShops;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AffiliatesTravelerShops) && Intrinsics.m123810e(this.getTravelerShops, ((AffiliatesTravelerShops) other).getTravelerShops);
        }

        public int hashCode() {
            return this.getTravelerShops.hashCode();
        }

        @NotNull
        public String toString() {
            return "AffiliatesTravelerShops(getTravelerShops=" + this.getTravelerShops + ")";
        }
    }

    /* compiled from: AffiliatesGetAllShopsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ldc/b$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dc.b$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m63460a() {
            return "query AffiliatesGetAllShopsQuery($context: ContextInput!, $clientContext: AffiliatesClientContextInput!) { affiliatesTravelerShops(context: $context, clientContext: $clientContext) { getTravelerShops { __typename ...affiliatesGetTravelerShopsSuccessResponse ...affiliatesGetTravelerShopsFailureResponse } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment affiliatesInteractionAnalyticEvent on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesImpressionAnalyticEvent on AffiliatesImpressionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesCloseAction on AffiliatesCloseAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsToast on EGDSToast { text }  fragment affiliatesShareLinkAction on AffiliatesShareLinkAction { toast { __typename ...egdsToast } url analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment viewMoreShopsNavigationButton on AffiliatesButton { button { icon { __typename ...icon } primary accessibility disabled } action { __typename ...affiliatesCloseAction ...affiliatesShareLinkAction } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment affiliatesText on AffiliatesText { text }  fragment affiliatesOutwardLinkAction on AffiliatesOutwardLinkAction { url openLinkInExternalView analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesNavigateAction on AffiliatesNavigateAction { destination analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesInlineLink on AffiliatesInlineLink { text disabled action { __typename ...affiliatesOutwardLinkAction ...affiliatesNavigateAction } trailingIcons { __typename ...icon } }  fragment affiliatesSpannableText on AffiliatesSpannableText { inlineContent { __typename ...affiliatesText ...affiliatesInlineLink } }  fragment affiliatesInwardLinkAction on AffiliatesInwardLinkAction { url analytics { __typename ...affiliatesInteractionAnalyticEvent } }  fragment affiliatesTravelerShopCard on AffiliatesTravelerShopCard { accessibility cardLinkAction { __typename ...affiliatesInwardLinkAction } creatorBio { __typename ...affiliatesSpannableText } creatorImage { __typename ...image } shopName }  fragment affiliatesGetTravelerShopsSuccessResponse on AffiliatesGetTravelerShopsSuccessResponse { title dismissButton { __typename ...viewMoreShopsNavigationButton } shareButton { __typename ...viewMoreShopsNavigationButton } heroImage { __typename ...image } heading { __typename ...affiliatesSpannableText } description { __typename ...affiliatesSpannableText } shops { __typename ...affiliatesTravelerShopCard } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesErrorView on AffiliatesErrorView { heading icon { __typename ...icon } message { __typename ...affiliatesSpannableText } }  fragment affiliatesGetTravelerShopsFailureResponse on AffiliatesGetTravelerShopsFailureResponse { dismissButton { __typename ...viewMoreShopsNavigationButton } errorView { __typename ...affiliatesErrorView } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AffiliatesGetAllShopsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ldc/b$c;", "Lma/y0$a;", "Ldc/b$a;", "affiliatesTravelerShops", "<init>", "(Ldc/b$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldc/b$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldc/b$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dc.b$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTravelerShops affiliatesTravelerShops;

        public Data(@NotNull AffiliatesTravelerShops affiliatesTravelerShops) {
            Intrinsics.checkNotNullParameter(affiliatesTravelerShops, "affiliatesTravelerShops");
            this.affiliatesTravelerShops = affiliatesTravelerShops;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTravelerShops getAffiliatesTravelerShops() {
            return this.affiliatesTravelerShops;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.affiliatesTravelerShops, ((Data) other).affiliatesTravelerShops);
        }

        public int hashCode() {
            return this.affiliatesTravelerShops.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(affiliatesTravelerShops=" + this.affiliatesTravelerShops + ")";
        }
    }

    /* compiled from: AffiliatesGetAllShopsQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ldc/b$d;", "", "", "__typename", "Lfc/q0;", "affiliatesGetTravelerShopsSuccessResponse", "Lfc/l0;", "affiliatesGetTravelerShopsFailureResponse", "<init>", "(Ljava/lang/String;Lfc/q0;Lfc/l0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lfc/q0;", "()Lfc/q0;", "Lfc/l0;", "()Lfc/l0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dc.b$d, reason: from toString */
    public static final /* data */ class GetTravelerShops {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesGetTravelerShopsSuccessResponse affiliatesGetTravelerShopsSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AffiliatesGetTravelerShopsFailureResponse affiliatesGetTravelerShopsFailureResponse;

        public GetTravelerShops(@NotNull String __typename, AffiliatesGetTravelerShopsSuccessResponse affiliatesGetTravelerShopsSuccessResponse, AffiliatesGetTravelerShopsFailureResponse affiliatesGetTravelerShopsFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesGetTravelerShopsSuccessResponse = affiliatesGetTravelerShopsSuccessResponse;
            this.affiliatesGetTravelerShopsFailureResponse = affiliatesGetTravelerShopsFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesGetTravelerShopsFailureResponse getAffiliatesGetTravelerShopsFailureResponse() {
            return this.affiliatesGetTravelerShopsFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final AffiliatesGetTravelerShopsSuccessResponse getAffiliatesGetTravelerShopsSuccessResponse() {
            return this.affiliatesGetTravelerShopsSuccessResponse;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetTravelerShops)) {
                return false;
            }
            GetTravelerShops getTravelerShops = (GetTravelerShops) other;
            return Intrinsics.m123810e(this.__typename, getTravelerShops.__typename) && Intrinsics.m123810e(this.affiliatesGetTravelerShopsSuccessResponse, getTravelerShops.affiliatesGetTravelerShopsSuccessResponse) && Intrinsics.m123810e(this.affiliatesGetTravelerShopsFailureResponse, getTravelerShops.affiliatesGetTravelerShopsFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesGetTravelerShopsSuccessResponse affiliatesGetTravelerShopsSuccessResponse = this.affiliatesGetTravelerShopsSuccessResponse;
            int iHashCode2 = (iHashCode + (affiliatesGetTravelerShopsSuccessResponse == null ? 0 : affiliatesGetTravelerShopsSuccessResponse.hashCode())) * 31;
            AffiliatesGetTravelerShopsFailureResponse affiliatesGetTravelerShopsFailureResponse = this.affiliatesGetTravelerShopsFailureResponse;
            return iHashCode2 + (affiliatesGetTravelerShopsFailureResponse != null ? affiliatesGetTravelerShopsFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GetTravelerShops(__typename=" + this.__typename + ", affiliatesGetTravelerShopsSuccessResponse=" + this.affiliatesGetTravelerShopsSuccessResponse + ", affiliatesGetTravelerShopsFailureResponse=" + this.affiliatesGetTravelerShopsFailureResponse + ")";
        }
    }

    public AffiliatesGetAllShopsQuery(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput clientContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        this.context = context;
        this.clientContext = clientContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AffiliatesClientContextInput getClientContext() {
        return this.clientContext;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C24474e.f87144a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m63460a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesGetAllShopsQuery)) {
            return false;
        }
        AffiliatesGetAllShopsQuery affiliatesGetAllShopsQuery = (AffiliatesGetAllShopsQuery) other;
        return Intrinsics.m123810e(this.context, affiliatesGetAllShopsQuery.context) && Intrinsics.m123810e(this.clientContext, affiliatesGetAllShopsQuery.clientContext);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.clientContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "1fd6b7b7a859ebe54a1281f2ef8cdef15eed9ae524492f23231181537662e606";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AffiliatesGetAllShopsQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C31816b.f119570a.m94428a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C24476g.f87150a.m72300a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AffiliatesGetAllShopsQuery(context=" + this.context + ", clientContext=" + this.clientContext + ")";
    }
}

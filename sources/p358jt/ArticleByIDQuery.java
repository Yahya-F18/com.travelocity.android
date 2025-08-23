package p358jt;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lt.ArticleByIDContent;
import lt.ArticleContentError;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p389kt.C41725f;
import p389kt.C41731h;
import p454nt.C56007b;
import qa.InterfaceC62145g;

/* compiled from: ArticleByIDQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004+,&)B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b,\u0010\fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b+\u0010\f¨\u0006."}, m122960d2 = {"Ljt/b;", "Lma/y0;", "Ljt/b$c;", "Lmd0/u40;", "context", "", "helpArticleId", "productId", "product", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jt.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ArticleByIDQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f146032f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String helpArticleId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String productId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String product;

    /* compiled from: ArticleByIDQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ljt/b$a;", "", "", "__typename", "Llt/i;", "articleByIDContent", "Llt/p;", "articleContentError", "<init>", "(Ljava/lang/String;Llt/i;Llt/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Llt/i;", "()Llt/i;", "Llt/p;", "()Llt/p;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.b$a, reason: from toString */
    public static final /* data */ class ArticlesById {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ArticleByIDContent articleByIDContent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ArticleContentError articleContentError;

        public ArticlesById(@NotNull String __typename, ArticleByIDContent articleByIDContent, ArticleContentError articleContentError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.articleByIDContent = articleByIDContent;
            this.articleContentError = articleContentError;
        }

        /* renamed from: a, reason: from getter */
        public final ArticleByIDContent getArticleByIDContent() {
            return this.articleByIDContent;
        }

        /* renamed from: b, reason: from getter */
        public final ArticleContentError getArticleContentError() {
            return this.articleContentError;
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
            if (!(other instanceof ArticlesById)) {
                return false;
            }
            ArticlesById articlesById = (ArticlesById) other;
            return Intrinsics.m123810e(this.__typename, articlesById.__typename) && Intrinsics.m123810e(this.articleByIDContent, articlesById.articleByIDContent) && Intrinsics.m123810e(this.articleContentError, articlesById.articleContentError);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ArticleByIDContent articleByIDContent = this.articleByIDContent;
            int iHashCode2 = (iHashCode + (articleByIDContent == null ? 0 : articleByIDContent.hashCode())) * 31;
            ArticleContentError articleContentError = this.articleContentError;
            return iHashCode2 + (articleContentError != null ? articleContentError.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ArticlesById(__typename=" + this.__typename + ", articleByIDContent=" + this.articleByIDContent + ", articleContentError=" + this.articleContentError + ")";
        }
    }

    /* compiled from: ArticleByIDQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljt/b$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.b$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m113821a() {
            return "query ArticleByID($context: ContextInput!, $helpArticleId: String!, $productId: String!, $product: String!) { searchHelpArticles(context: $context) { articlesById(helpArticlesSearchRequest: { helpArticleId: $helpArticleId productId: $productId product: $product } ) { __typename ...articleByIDContent ...articleContentError } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment MoreAboutFragment on HelpArticleHeadingSection { headingText icon { __typename ...icon } }  fragment articleContentHeader on HelpArticleHeadingSection { headingText icon { __typename ...icon } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment ArticleSpannableText on EGDSSpannableText { text inlineContent { __typename ...egdsHeading ...egdsStylizedText ...egdsPlainText ...egdsStandardLink ...egdsGraphicText ...egdsInlineLink } contents { __typename ...egdsHeading ...egdsStylizedText ...egdsPlainText ...egdsStandardLink ...egdsGraphicText ...egdsInlineLink } }  fragment ArticleOrderList on EGDSOrderedList { items { __typename ...ArticleSpannableText } }  fragment ArticleUnorderedList on EGDSUnorderedList { items { __typename ...ArticleSpannableText } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsBasicOption on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment ArticleSearchFormSelectAction on EGDSSearchFormSelectAction { accessibility apply { __typename ...egdsButton } label options { __typename ...egdsBasicOption } }  fragment HelpArticleTable on HelpArticleTable { caption header body { rows { cells { content { __typename ...egdsPlainText ...egdsHeading ...egdsInlineLink ...ArticleSpannableText ...egdsStylizedText } } } } }  fragment HelpArticleClickStreamAnalytics on HelpArticleClickStreamAnalytics { article { __typename ... on HelpArticleEventPayload { articleGroup articleLink articleLinkType articleName documentId searchTerm } } event { __typename ... on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion } } experience { __typename ... on Experience { appName appVersion pageName pageNameDetailed } } workFlowList { __typename ... on WorkFlowItem { automationStatus channel intent orderLineId product } } }  fragment articleByIDContent on HelpArticleData { categories { __typename ...MoreAboutFragment } heading { __typename ...articleContentHeader } helpArticleContent { helpArticlePortableTextContent { __typename ...ArticleOrderList ...ArticleUnorderedList ...egdsPlainText ...egdsStylizedText ...egdsInlineLink ...ArticleSpannableText ...egdsHeading ...ArticleSearchFormSelectAction ...HelpArticleTable } } moreAboutCategory productTitle productId helpArticleClickStreamAnalytics { __typename ...HelpArticleClickStreamAnalytics } }  fragment articleContentError on HelpArticleErrorView { errorHeading errorMessage }";
        }

        public Companion() {
        }
    }

    /* compiled from: ArticleByIDQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljt/b$c;", "Lma/y0$a;", "Ljt/b$d;", "searchHelpArticles", "<init>", "(Ljt/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljt/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljt/b$d;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.b$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchHelpArticles searchHelpArticles;

        public Data(@NotNull SearchHelpArticles searchHelpArticles) {
            Intrinsics.checkNotNullParameter(searchHelpArticles, "searchHelpArticles");
            this.searchHelpArticles = searchHelpArticles;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchHelpArticles getSearchHelpArticles() {
            return this.searchHelpArticles;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.searchHelpArticles, ((Data) other).searchHelpArticles);
        }

        public int hashCode() {
            return this.searchHelpArticles.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(searchHelpArticles=" + this.searchHelpArticles + ")";
        }
    }

    /* compiled from: ArticleByIDQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljt/b$d;", "", "Ljt/b$a;", "articlesById", "<init>", "(Ljt/b$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljt/b$a;", "()Ljt/b$a;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.b$d, reason: from toString */
    public static final /* data */ class SearchHelpArticles {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ArticlesById articlesById;

        public SearchHelpArticles(@NotNull ArticlesById articlesById) {
            Intrinsics.checkNotNullParameter(articlesById, "articlesById");
            this.articlesById = articlesById;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ArticlesById getArticlesById() {
            return this.articlesById;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchHelpArticles) && Intrinsics.m123810e(this.articlesById, ((SearchHelpArticles) other).articlesById);
        }

        public int hashCode() {
            return this.articlesById.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchHelpArticles(articlesById=" + this.articlesById + ")";
        }
    }

    public ArticleByIDQuery(@NotNull ContextInput context, @NotNull String helpArticleId, @NotNull String productId, @NotNull String product) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helpArticleId, "helpArticleId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(product, "product");
        this.context = context;
        this.helpArticleId = helpArticleId;
        this.productId = productId;
        this.product = product;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C41725f.f165785a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getHelpArticleId() {
        return this.helpArticleId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getProduct() {
        return this.product;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m113821a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArticleByIDQuery)) {
            return false;
        }
        ArticleByIDQuery articleByIDQuery = (ArticleByIDQuery) other;
        return Intrinsics.m123810e(this.context, articleByIDQuery.context) && Intrinsics.m123810e(this.helpArticleId, articleByIDQuery.helpArticleId) && Intrinsics.m123810e(this.productId, articleByIDQuery.productId) && Intrinsics.m123810e(this.product, articleByIDQuery.product);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.helpArticleId.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.product.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "0bc152545b602299f2035959a8d6004ef29d206677d57e182a911a5a9c883d5d";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ArticleByID";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C56007b.f222336a.m174797a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C41731h.f165801a.m131496a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ArticleByIDQuery(context=" + this.context + ", helpArticleId=" + this.helpArticleId + ", productId=" + this.productId + ", product=" + this.product + ")";
    }
}

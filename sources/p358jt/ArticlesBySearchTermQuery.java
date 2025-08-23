package p358jt;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lt.HelpArticleSearchError;
import lt.MoreHelpArticles;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p389kt.C41749n;
import p389kt.C41755p;
import p454nt.C56009d;
import qa.InterfaceC62145g;

/* compiled from: ArticlesBySearchTermQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004)*$'B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\n¨\u0006+"}, m122960d2 = {"Ljt/d;", "Lma/y0;", "Ljt/d$c;", "Lmd0/u40;", "context", "", "helpArticlesSearchTerm", "<init>", "(Lmd0/u40;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jt.d, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ArticlesBySearchTermQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f146053d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String helpArticlesSearchTerm;

    /* compiled from: ArticlesBySearchTermQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ljt/d$a;", "", "", "__typename", "Llt/y2;", "moreHelpArticles", "Llt/d2;", "helpArticleSearchError", "<init>", "(Ljava/lang/String;Llt/y2;Llt/d2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Llt/y2;", "()Llt/y2;", "Llt/d2;", "()Llt/d2;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.d$a, reason: from toString */
    public static final /* data */ class ArticlesBySearchTerm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final MoreHelpArticles moreHelpArticles;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final HelpArticleSearchError helpArticleSearchError;

        public ArticlesBySearchTerm(@NotNull String __typename, MoreHelpArticles moreHelpArticles, HelpArticleSearchError helpArticleSearchError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.moreHelpArticles = moreHelpArticles;
            this.helpArticleSearchError = helpArticleSearchError;
        }

        /* renamed from: a, reason: from getter */
        public final HelpArticleSearchError getHelpArticleSearchError() {
            return this.helpArticleSearchError;
        }

        /* renamed from: b, reason: from getter */
        public final MoreHelpArticles getMoreHelpArticles() {
            return this.moreHelpArticles;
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
            if (!(other instanceof ArticlesBySearchTerm)) {
                return false;
            }
            ArticlesBySearchTerm articlesBySearchTerm = (ArticlesBySearchTerm) other;
            return Intrinsics.m123810e(this.__typename, articlesBySearchTerm.__typename) && Intrinsics.m123810e(this.moreHelpArticles, articlesBySearchTerm.moreHelpArticles) && Intrinsics.m123810e(this.helpArticleSearchError, articlesBySearchTerm.helpArticleSearchError);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            MoreHelpArticles moreHelpArticles = this.moreHelpArticles;
            int iHashCode2 = (iHashCode + (moreHelpArticles == null ? 0 : moreHelpArticles.hashCode())) * 31;
            HelpArticleSearchError helpArticleSearchError = this.helpArticleSearchError;
            return iHashCode2 + (helpArticleSearchError != null ? helpArticleSearchError.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ArticlesBySearchTerm(__typename=" + this.__typename + ", moreHelpArticles=" + this.moreHelpArticles + ", helpArticleSearchError=" + this.helpArticleSearchError + ")";
        }
    }

    /* compiled from: ArticlesBySearchTermQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljt/d$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.d$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m113838a() {
            return "query ArticlesBySearchTerm($context: ContextInput!, $helpArticlesSearchTerm: String!) { searchHelpArticles(context: $context) { articlesBySearchTerm(helpArticlesSearchRequest: { helpArticlesSearchTerm: $helpArticlesSearchTerm } ) { __typename ...moreHelpArticles ...helpArticleSearchError } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment articleContentHeader on HelpArticleHeadingSection { headingText icon { __typename ...icon } }  fragment articleLink on HelpArticle { helpArticleId icon { __typename ...icon } product productId title }  fragment moreHelpArticles on MoreHelpArticles { helpArticleHeadingSection { __typename ...articleContentHeader } articlesList { __typename ...articleLink } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment helpArticleSearchError on HelpArticleSearchErrorView { helpArticleSearchErrorMessage { __typename ...egdsBulletedList ...egdsPlainText } helpArticleSearchSubHeading searchTerm }";
        }

        public Companion() {
        }
    }

    /* compiled from: ArticlesBySearchTermQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljt/d$c;", "Lma/y0$a;", "Ljt/d$d;", "searchHelpArticles", "<init>", "(Ljt/d$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljt/d$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljt/d$d;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.d$c, reason: from toString */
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

    /* compiled from: ArticlesBySearchTermQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljt/d$d;", "", "Ljt/d$a;", "articlesBySearchTerm", "<init>", "(Ljt/d$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljt/d$a;", "()Ljt/d$a;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.d$d, reason: from toString */
    public static final /* data */ class SearchHelpArticles {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ArticlesBySearchTerm articlesBySearchTerm;

        public SearchHelpArticles(@NotNull ArticlesBySearchTerm articlesBySearchTerm) {
            Intrinsics.checkNotNullParameter(articlesBySearchTerm, "articlesBySearchTerm");
            this.articlesBySearchTerm = articlesBySearchTerm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ArticlesBySearchTerm getArticlesBySearchTerm() {
            return this.articlesBySearchTerm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchHelpArticles) && Intrinsics.m123810e(this.articlesBySearchTerm, ((SearchHelpArticles) other).articlesBySearchTerm);
        }

        public int hashCode() {
            return this.articlesBySearchTerm.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchHelpArticles(articlesBySearchTerm=" + this.articlesBySearchTerm + ")";
        }
    }

    public ArticlesBySearchTermQuery(@NotNull ContextInput context, @NotNull String helpArticlesSearchTerm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helpArticlesSearchTerm, "helpArticlesSearchTerm");
        this.context = context;
        this.helpArticlesSearchTerm = helpArticlesSearchTerm;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C41749n.f165849a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getHelpArticlesSearchTerm() {
        return this.helpArticlesSearchTerm;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m113838a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArticlesBySearchTermQuery)) {
            return false;
        }
        ArticlesBySearchTermQuery articlesBySearchTermQuery = (ArticlesBySearchTermQuery) other;
        return Intrinsics.m123810e(this.context, articlesBySearchTermQuery.context) && Intrinsics.m123810e(this.helpArticlesSearchTerm, articlesBySearchTermQuery.helpArticlesSearchTerm);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.helpArticlesSearchTerm.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "7c0361390767c279620e54769d5776d1d0c694913068681cc0168d261d55e43e";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ArticlesBySearchTerm";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C56009d.f222346a.m174799a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C41755p.f165867a.m131541a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ArticlesBySearchTermQuery(context=" + this.context + ", helpArticlesSearchTerm=" + this.helpArticlesSearchTerm + ")";
    }
}

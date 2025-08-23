package t11;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Article.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0001\u0015BW\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u000e\"\u0004\b+\u0010\u001fR$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001c\u001a\u0004\b-\u0010\u000e\"\u0004\b.\u0010\u001f¨\u00060"}, m122960d2 = {"Lt11/a;", "", "", "articleId", "", "articleName", "articleGroup", "articleLink", "articleLinkType", "documentId", "searchTerm", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "getArticleId", "()Ljava/lang/Integer;", "setArticleId", "(Ljava/lang/Integer;)V", "b", "Ljava/lang/String;", "getArticleName", "setArticleName", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getArticleGroup", "setArticleGroup", "d", "getArticleLink", "setArticleLink", "e", "getArticleLinkType", "setArticleLinkType", PhoneLaunchActivity.TAG, "getDocumentId", "setDocumentId", "g", "getSearchTerm", "setSearchTerm", "h", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t11.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Article {

    /* renamed from: i */
    public static final int f285762i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("article_id")
    public Integer articleId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("article_name")
    @NotNull
    public String articleName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("article_group")
    public String articleGroup;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("article_link")
    public String articleLink;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("article_link_type")
    public String articleLinkType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("document_id")
    public String documentId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_term")
    public String searchTerm;

    public Article(Integer num, @NotNull String articleName, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(articleName, "articleName");
        this.articleId = num;
        this.articleName = articleName;
        this.articleGroup = str;
        this.articleLink = str2;
        this.articleLinkType = str3;
        this.documentId = str4;
        this.searchTerm = str5;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Article)) {
            return false;
        }
        Article article = (Article) other;
        return Intrinsics.m123810e(this.articleId, article.articleId) && Intrinsics.m123810e(this.articleName, article.articleName) && Intrinsics.m123810e(this.articleGroup, article.articleGroup) && Intrinsics.m123810e(this.articleLink, article.articleLink) && Intrinsics.m123810e(this.articleLinkType, article.articleLinkType) && Intrinsics.m123810e(this.documentId, article.documentId) && Intrinsics.m123810e(this.searchTerm, article.searchTerm);
    }

    public int hashCode() {
        Integer num = this.articleId;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.articleName.hashCode()) * 31;
        String str = this.articleGroup;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.articleLink;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.articleLinkType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.documentId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.searchTerm;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Article(articleId=" + this.articleId + ", articleName=" + this.articleName + ", articleGroup=" + this.articleGroup + ", articleLink=" + this.articleLink + ", articleLinkType=" + this.articleLinkType + ", documentId=" + this.documentId + ", searchTerm=" + this.searchTerm + ")";
    }

    public /* synthetic */ Article(Integer num, String str, String str2, String str3, String str4, String str5, String str6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : num, str, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? null : str5, (i14 & 64) != 0 ? null : str6);
    }
}

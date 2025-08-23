package l72;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpCenterUrlParams.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0015\u0017B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0017\u0010\r¨\u0006\u001d"}, m122960d2 = {"Ll72/k;", "", "", "articleId", "productId", "product", "isCategory", "searchTerm", "quickLinkId", CancelUrlParams.intent, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "e", PhoneLaunchActivity.TAG, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l72.k, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class HelpCenterUrlParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String articleId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String productId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String product;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String isCategory;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String searchTerm;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String quickLinkId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String intent;

    /* compiled from: HelpCenterUrlParams.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ll72/k$a;", "", "<init>", "()V", "", "", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "legacyArticle", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l72.k$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public static final a f172800a = new a();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final List<String> legacyArticle = C41063f.m123530q("#/article/", "#/articles/", "#/link/");

        /* renamed from: c */
        public static final int f172802c = 8;

        @NotNull
        /* renamed from: a */
        public final List<String> m136407a() {
            return legacyArticle;
        }
    }

    /* compiled from: HelpCenterUrlParams.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ll72/k$b;", "", "<init>", "()V", "", "", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "contactUsLinkFragments", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l72.k$b */
    public static final class b {

        /* renamed from: a */
        @NotNull
        public static final b f172803a = new b();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final List<String> contactUsLinkFragments = C41062e.m123518e("/contact-us");

        /* renamed from: c */
        public static final int f172805c = 8;

        @NotNull
        /* renamed from: a */
        public final List<String> m136408a() {
            return contactUsLinkFragments;
        }
    }

    public HelpCenterUrlParams() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getArticleId() {
        return this.articleId;
    }

    /* renamed from: b, reason: from getter */
    public final String getIntent() {
        return this.intent;
    }

    /* renamed from: c, reason: from getter */
    public final String getProduct() {
        return this.product;
    }

    /* renamed from: d, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* renamed from: e, reason: from getter */
    public final String getQuickLinkId() {
        return this.quickLinkId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelpCenterUrlParams)) {
            return false;
        }
        HelpCenterUrlParams helpCenterUrlParams = (HelpCenterUrlParams) other;
        return Intrinsics.m123810e(this.articleId, helpCenterUrlParams.articleId) && Intrinsics.m123810e(this.productId, helpCenterUrlParams.productId) && Intrinsics.m123810e(this.product, helpCenterUrlParams.product) && Intrinsics.m123810e(this.isCategory, helpCenterUrlParams.isCategory) && Intrinsics.m123810e(this.searchTerm, helpCenterUrlParams.searchTerm) && Intrinsics.m123810e(this.quickLinkId, helpCenterUrlParams.quickLinkId) && Intrinsics.m123810e(this.intent, helpCenterUrlParams.intent);
    }

    /* renamed from: f, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    /* renamed from: g, reason: from getter */
    public final String getIsCategory() {
        return this.isCategory;
    }

    public int hashCode() {
        String str = this.articleId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.product;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.isCategory;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.searchTerm;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.quickLinkId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.intent;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HelpCenterUrlParams(articleId=" + this.articleId + ", productId=" + this.productId + ", product=" + this.product + ", isCategory=" + this.isCategory + ", searchTerm=" + this.searchTerm + ", quickLinkId=" + this.quickLinkId + ", intent=" + this.intent + ")";
    }

    public HelpCenterUrlParams(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.articleId = str;
        this.productId = str2;
        this.product = str3;
        this.isCategory = str4;
        this.searchTerm = str5;
        this.quickLinkId = str6;
        this.intent = str7;
    }

    public /* synthetic */ HelpCenterUrlParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6, (i14 & 64) != 0 ? null : str7);
    }
}

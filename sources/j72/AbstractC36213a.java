package j72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpArticles.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lj72/a;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "Lj72/a$a;", "Lj72/a$b;", "Lj72/a$c;", "Lj72/a$d;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j72.a */
/* loaded from: classes19.dex */
public abstract class AbstractC36213a {

    /* compiled from: HelpArticles.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lj72/a$a;", "Lj72/a;", "", "category", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j72.a$a, reason: from toString */
    public static final /* data */ class ByArticleCategory extends AbstractC36213a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String category;

        public ByArticleCategory(String str) {
            super(null);
            this.category = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ByArticleCategory) && Intrinsics.m123810e(this.category, ((ByArticleCategory) other).category);
        }

        public int hashCode() {
            String str = this.category;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "ByArticleCategory(category=" + this.category + ")";
        }
    }

    /* compiled from: HelpArticles.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lj72/a$b;", "Lj72/a;", "", "helpArticleId", "product", "productId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j72.a$b, reason: from toString */
    public static final /* data */ class ByArticleID extends AbstractC36213a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String helpArticleId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String product;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String productId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ByArticleID(@NotNull String helpArticleId, String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(helpArticleId, "helpArticleId");
            this.helpArticleId = helpArticleId;
            this.product = str;
            this.productId = str2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getHelpArticleId() {
            return this.helpArticleId;
        }

        /* renamed from: b, reason: from getter */
        public final String getProduct() {
            return this.product;
        }

        /* renamed from: c, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ByArticleID)) {
                return false;
            }
            ByArticleID byArticleID = (ByArticleID) other;
            return Intrinsics.m123810e(this.helpArticleId, byArticleID.helpArticleId) && Intrinsics.m123810e(this.product, byArticleID.product) && Intrinsics.m123810e(this.productId, byArticleID.productId);
        }

        public int hashCode() {
            int iHashCode = this.helpArticleId.hashCode() * 31;
            String str = this.product;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.productId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ByArticleID(helpArticleId=" + this.helpArticleId + ", product=" + this.product + ", productId=" + this.productId + ")";
        }
    }

    /* compiled from: HelpArticles.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lj72/a$c;", "Lj72/a;", "", "product", "productId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j72.a$c, reason: from toString */
    public static final /* data */ class ByArticleProduct extends AbstractC36213a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String product;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String productId;

        public ByArticleProduct(String str, String str2) {
            super(null);
            this.product = str;
            this.productId = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getProduct() {
            return this.product;
        }

        /* renamed from: b, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ByArticleProduct)) {
                return false;
            }
            ByArticleProduct byArticleProduct = (ByArticleProduct) other;
            return Intrinsics.m123810e(this.product, byArticleProduct.product) && Intrinsics.m123810e(this.productId, byArticleProduct.productId);
        }

        public int hashCode() {
            String str = this.product;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.productId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ByArticleProduct(product=" + this.product + ", productId=" + this.productId + ")";
        }
    }

    /* compiled from: HelpArticles.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lj72/a$d;", "Lj72/a;", "", "searchTerm", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j72.a$d, reason: from toString */
    public static final /* data */ class BySearchTerm extends AbstractC36213a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String searchTerm;

        public BySearchTerm(String str) {
            super(null);
            this.searchTerm = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getSearchTerm() {
            return this.searchTerm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BySearchTerm) && Intrinsics.m123810e(this.searchTerm, ((BySearchTerm) other).searchTerm);
        }

        public int hashCode() {
            String str = this.searchTerm;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "BySearchTerm(searchTerm=" + this.searchTerm + ")";
        }
    }

    public /* synthetic */ AbstractC36213a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC36213a() {
    }
}

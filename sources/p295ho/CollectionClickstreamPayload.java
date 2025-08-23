package p295ho;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.a20;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionClickstreamPayload.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001:\u00076)(;.,&Bµ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0010\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b&\u0010+R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010'\u001a\u0004\b0\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b.\u00103R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010'\u001a\u0004\b,\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010'\u001a\u0004\b)\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b6\u0010\u001eR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b7\u0010'\u001a\u0004\b1\u0010\u001eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010'\u001a\u0004\b8\u0010\u001eR\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b0\u0010:\u001a\u0004\b7\u0010<R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b5\u0010<R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b4\u0010@R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b9\u0010C¨\u0006D"}, m122960d2 = {"Lho/e;", "Lma/m0;", "", "collectionId", "Lmd0/a20;", "collectionType", "productId", "destinationGeoId", "trackingId", "", "componentPosition", "componentName", "componentId", "categoryId", "globalResponseId", "responseId", "", "Lho/e$a;", "categoryList", "Lho/e$e;", "productList", "Lho/e$c;", "imageList", "Lho/e$b;", "imageGallery", "Lho/e$g;", "saveToTrip", "<init>", "(Ljava/lang/String;Lmd0/a20;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lho/e$b;Lho/e$g;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lmd0/a20;", "()Lmd0/a20;", PhoneLaunchActivity.TAG, "l", "g", "h", "p", "i", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "j", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "m", "n", "o", "Ljava/util/List;", "b", "()Ljava/util/List;", "q", "r", "Lho/e$b;", "()Lho/e$b;", "s", "Lho/e$g;", "()Lho/e$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ho.e, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CollectionClickstreamPayload implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collectionId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final a20 collectionType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String productId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String destinationGeoId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String trackingId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer componentPosition;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String componentName;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String componentId;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String categoryId;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String globalResponseId;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final String responseId;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final List<CategoryList> categoryList;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final List<ProductList> productList;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final List<ImageList> imageList;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final ImageGallery imageGallery;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final SaveToTrip saveToTrip;

    /* compiled from: CollectionClickstreamPayload.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lho/e$a;", "", "", "categoryId", "categoryPosition", "destinationGeoId", "productLine", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ho.e$a, reason: from toString */
    public static final /* data */ class CategoryList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String categoryId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String categoryPosition;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String destinationGeoId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String productLine;

        public CategoryList(@NotNull String categoryId, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            this.categoryId = categoryId;
            this.categoryPosition = str;
            this.destinationGeoId = str2;
            this.productLine = str3;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCategoryId() {
            return this.categoryId;
        }

        /* renamed from: b, reason: from getter */
        public final String getCategoryPosition() {
            return this.categoryPosition;
        }

        /* renamed from: c, reason: from getter */
        public final String getDestinationGeoId() {
            return this.destinationGeoId;
        }

        /* renamed from: d, reason: from getter */
        public final String getProductLine() {
            return this.productLine;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CategoryList)) {
                return false;
            }
            CategoryList categoryList = (CategoryList) other;
            return Intrinsics.m123810e(this.categoryId, categoryList.categoryId) && Intrinsics.m123810e(this.categoryPosition, categoryList.categoryPosition) && Intrinsics.m123810e(this.destinationGeoId, categoryList.destinationGeoId) && Intrinsics.m123810e(this.productLine, categoryList.productLine);
        }

        public int hashCode() {
            int iHashCode = this.categoryId.hashCode() * 31;
            String str = this.categoryPosition;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.destinationGeoId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.productLine;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CategoryList(categoryId=" + this.categoryId + ", categoryPosition=" + this.categoryPosition + ", destinationGeoId=" + this.destinationGeoId + ", productLine=" + this.productLine + ")";
        }
    }

    /* compiled from: CollectionClickstreamPayload.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lho/e$b;", "", "", "galleryName", "galleryMaxPosition", "galleryType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ho.e$b, reason: from toString */
    public static final /* data */ class ImageGallery {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String galleryName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String galleryMaxPosition;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String galleryType;

        public ImageGallery(@NotNull String galleryName, @NotNull String galleryMaxPosition, @NotNull String galleryType) {
            Intrinsics.checkNotNullParameter(galleryName, "galleryName");
            Intrinsics.checkNotNullParameter(galleryMaxPosition, "galleryMaxPosition");
            Intrinsics.checkNotNullParameter(galleryType, "galleryType");
            this.galleryName = galleryName;
            this.galleryMaxPosition = galleryMaxPosition;
            this.galleryType = galleryType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getGalleryMaxPosition() {
            return this.galleryMaxPosition;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getGalleryName() {
            return this.galleryName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getGalleryType() {
            return this.galleryType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageGallery)) {
                return false;
            }
            ImageGallery imageGallery = (ImageGallery) other;
            return Intrinsics.m123810e(this.galleryName, imageGallery.galleryName) && Intrinsics.m123810e(this.galleryMaxPosition, imageGallery.galleryMaxPosition) && Intrinsics.m123810e(this.galleryType, imageGallery.galleryType);
        }

        public int hashCode() {
            return (((this.galleryName.hashCode() * 31) + this.galleryMaxPosition.hashCode()) * 31) + this.galleryType.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageGallery(galleryName=" + this.galleryName + ", galleryMaxPosition=" + this.galleryMaxPosition + ", galleryType=" + this.galleryType + ")";
        }
    }

    /* compiled from: CollectionClickstreamPayload.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lho/e$c;", "", "", "imageId", "imageUrl", "galleryPosition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ho.e$c, reason: from toString */
    public static final /* data */ class ImageList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String imageId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String imageUrl;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String galleryPosition;

        public ImageList(String str, @NotNull String imageUrl, String str2) {
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            this.imageId = str;
            this.imageUrl = imageUrl;
            this.galleryPosition = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getGalleryPosition() {
            return this.galleryPosition;
        }

        /* renamed from: b, reason: from getter */
        public final String getImageId() {
            return this.imageId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageList)) {
                return false;
            }
            ImageList imageList = (ImageList) other;
            return Intrinsics.m123810e(this.imageId, imageList.imageId) && Intrinsics.m123810e(this.imageUrl, imageList.imageUrl) && Intrinsics.m123810e(this.galleryPosition, imageList.galleryPosition);
        }

        public int hashCode() {
            String str = this.imageId;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.imageUrl.hashCode()) * 31;
            String str2 = this.galleryPosition;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ImageList(imageId=" + this.imageId + ", imageUrl=" + this.imageUrl + ", galleryPosition=" + this.galleryPosition + ")";
        }
    }

    /* compiled from: CollectionClickstreamPayload.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, m122960d2 = {"Lho/e$d;", "", "", "currencyDisplayed", "priceDiscountPercent", "", "priceDisplayedDouble", "priceStrikethrough", "priceType", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "D", "()D", "d", "e", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ho.e$d, reason: from toString */
    public static final /* data */ class Pricing {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String currencyDisplayed;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String priceDiscountPercent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final double priceDisplayedDouble;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String priceStrikethrough;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String priceType;

        public Pricing(@NotNull String currencyDisplayed, String str, double d14, String str2, String str3) {
            Intrinsics.checkNotNullParameter(currencyDisplayed, "currencyDisplayed");
            this.currencyDisplayed = currencyDisplayed;
            this.priceDiscountPercent = str;
            this.priceDisplayedDouble = d14;
            this.priceStrikethrough = str2;
            this.priceType = str3;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCurrencyDisplayed() {
            return this.currencyDisplayed;
        }

        /* renamed from: b, reason: from getter */
        public final String getPriceDiscountPercent() {
            return this.priceDiscountPercent;
        }

        /* renamed from: c, reason: from getter */
        public final double getPriceDisplayedDouble() {
            return this.priceDisplayedDouble;
        }

        /* renamed from: d, reason: from getter */
        public final String getPriceStrikethrough() {
            return this.priceStrikethrough;
        }

        /* renamed from: e, reason: from getter */
        public final String getPriceType() {
            return this.priceType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pricing)) {
                return false;
            }
            Pricing pricing = (Pricing) other;
            return Intrinsics.m123810e(this.currencyDisplayed, pricing.currencyDisplayed) && Intrinsics.m123810e(this.priceDiscountPercent, pricing.priceDiscountPercent) && Double.compare(this.priceDisplayedDouble, pricing.priceDisplayedDouble) == 0 && Intrinsics.m123810e(this.priceStrikethrough, pricing.priceStrikethrough) && Intrinsics.m123810e(this.priceType, pricing.priceType);
        }

        public int hashCode() {
            int iHashCode = this.currencyDisplayed.hashCode() * 31;
            String str = this.priceDiscountPercent;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Double.hashCode(this.priceDisplayedDouble)) * 31;
            String str2 = this.priceStrikethrough;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.priceType;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Pricing(currencyDisplayed=" + this.currencyDisplayed + ", priceDiscountPercent=" + this.priceDiscountPercent + ", priceDisplayedDouble=" + this.priceDisplayedDouble + ", priceStrikethrough=" + this.priceStrikethrough + ", priceType=" + this.priceType + ")";
        }
    }

    /* compiled from: CollectionClickstreamPayload.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lho/e$e;", "", "", "productId", "productLine", "Lho/e$f;", "productUseDates", "Lho/e$d;", "pricing", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lho/e$f;Lho/e$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lho/e$f;", "d", "()Lho/e$f;", "Lho/e$d;", "()Lho/e$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ho.e$e, reason: from toString */
    public static final /* data */ class ProductList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String productId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String productLine;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ProductUseDates productUseDates;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Pricing pricing;

        public ProductList(@NotNull String productId, String str, ProductUseDates productUseDates, Pricing pricing) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            this.productId = productId;
            this.productLine = str;
            this.productUseDates = productUseDates;
            this.pricing = pricing;
        }

        /* renamed from: a, reason: from getter */
        public final Pricing getPricing() {
            return this.pricing;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        /* renamed from: c, reason: from getter */
        public final String getProductLine() {
            return this.productLine;
        }

        /* renamed from: d, reason: from getter */
        public final ProductUseDates getProductUseDates() {
            return this.productUseDates;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductList)) {
                return false;
            }
            ProductList productList = (ProductList) other;
            return Intrinsics.m123810e(this.productId, productList.productId) && Intrinsics.m123810e(this.productLine, productList.productLine) && Intrinsics.m123810e(this.productUseDates, productList.productUseDates) && Intrinsics.m123810e(this.pricing, productList.pricing);
        }

        public int hashCode() {
            int iHashCode = this.productId.hashCode() * 31;
            String str = this.productLine;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            ProductUseDates productUseDates = this.productUseDates;
            int iHashCode3 = (iHashCode2 + (productUseDates == null ? 0 : productUseDates.hashCode())) * 31;
            Pricing pricing = this.pricing;
            return iHashCode3 + (pricing != null ? pricing.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ProductList(productId=" + this.productId + ", productLine=" + this.productLine + ", productUseDates=" + this.productUseDates + ", pricing=" + this.pricing + ")";
        }
    }

    /* compiled from: CollectionClickstreamPayload.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lho/e$f;", "", "", "startDate", "endDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ho.e$f, reason: from toString */
    public static final /* data */ class ProductUseDates {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String startDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String endDate;

        public ProductUseDates(String str, String str2) {
            this.startDate = str;
            this.endDate = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getEndDate() {
            return this.endDate;
        }

        /* renamed from: b, reason: from getter */
        public final String getStartDate() {
            return this.startDate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductUseDates)) {
                return false;
            }
            ProductUseDates productUseDates = (ProductUseDates) other;
            return Intrinsics.m123810e(this.startDate, productUseDates.startDate) && Intrinsics.m123810e(this.endDate, productUseDates.endDate);
        }

        public int hashCode() {
            String str = this.startDate;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.endDate;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ProductUseDates(startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
        }
    }

    /* compiled from: CollectionClickstreamPayload.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lho/e$g;", "", "", "componentName", "", "savedInMultipleTrips", "toggleState", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ho.e$g, reason: from toString */
    public static final /* data */ class SaveToTrip {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean savedInMultipleTrips;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean toggleState;

        public SaveToTrip(@NotNull String componentName, Boolean bool, boolean z14) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            this.componentName = componentName;
            this.savedInMultipleTrips = bool;
            this.toggleState = z14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getComponentName() {
            return this.componentName;
        }

        /* renamed from: b, reason: from getter */
        public final Boolean getSavedInMultipleTrips() {
            return this.savedInMultipleTrips;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getToggleState() {
            return this.toggleState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SaveToTrip)) {
                return false;
            }
            SaveToTrip saveToTrip = (SaveToTrip) other;
            return Intrinsics.m123810e(this.componentName, saveToTrip.componentName) && Intrinsics.m123810e(this.savedInMultipleTrips, saveToTrip.savedInMultipleTrips) && this.toggleState == saveToTrip.toggleState;
        }

        public int hashCode() {
            int iHashCode = this.componentName.hashCode() * 31;
            Boolean bool = this.savedInMultipleTrips;
            return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.toggleState);
        }

        @NotNull
        public String toString() {
            return "SaveToTrip(componentName=" + this.componentName + ", savedInMultipleTrips=" + this.savedInMultipleTrips + ", toggleState=" + this.toggleState + ")";
        }
    }

    public CollectionClickstreamPayload(@NotNull String collectionId, @NotNull a20 collectionType, String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8, List<CategoryList> list, List<ProductList> list2, List<ImageList> list3, ImageGallery imageGallery, SaveToTrip saveToTrip) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(collectionType, "collectionType");
        this.collectionId = collectionId;
        this.collectionType = collectionType;
        this.productId = str;
        this.destinationGeoId = str2;
        this.trackingId = str3;
        this.componentPosition = num;
        this.componentName = str4;
        this.componentId = str5;
        this.categoryId = str6;
        this.globalResponseId = str7;
        this.responseId = str8;
        this.categoryList = list;
        this.productList = list2;
        this.imageList = list3;
        this.imageGallery = imageGallery;
        this.saveToTrip = saveToTrip;
    }

    /* renamed from: a, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    /* renamed from: b */
    public final List<CategoryList> m96317b() {
        return this.categoryList;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final a20 getCollectionType() {
        return this.collectionType;
    }

    /* renamed from: e, reason: from getter */
    public final String getComponentId() {
        return this.componentId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionClickstreamPayload)) {
            return false;
        }
        CollectionClickstreamPayload collectionClickstreamPayload = (CollectionClickstreamPayload) other;
        return Intrinsics.m123810e(this.collectionId, collectionClickstreamPayload.collectionId) && this.collectionType == collectionClickstreamPayload.collectionType && Intrinsics.m123810e(this.productId, collectionClickstreamPayload.productId) && Intrinsics.m123810e(this.destinationGeoId, collectionClickstreamPayload.destinationGeoId) && Intrinsics.m123810e(this.trackingId, collectionClickstreamPayload.trackingId) && Intrinsics.m123810e(this.componentPosition, collectionClickstreamPayload.componentPosition) && Intrinsics.m123810e(this.componentName, collectionClickstreamPayload.componentName) && Intrinsics.m123810e(this.componentId, collectionClickstreamPayload.componentId) && Intrinsics.m123810e(this.categoryId, collectionClickstreamPayload.categoryId) && Intrinsics.m123810e(this.globalResponseId, collectionClickstreamPayload.globalResponseId) && Intrinsics.m123810e(this.responseId, collectionClickstreamPayload.responseId) && Intrinsics.m123810e(this.categoryList, collectionClickstreamPayload.categoryList) && Intrinsics.m123810e(this.productList, collectionClickstreamPayload.productList) && Intrinsics.m123810e(this.imageList, collectionClickstreamPayload.imageList) && Intrinsics.m123810e(this.imageGallery, collectionClickstreamPayload.imageGallery) && Intrinsics.m123810e(this.saveToTrip, collectionClickstreamPayload.saveToTrip);
    }

    /* renamed from: f, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    /* renamed from: g, reason: from getter */
    public final Integer getComponentPosition() {
        return this.componentPosition;
    }

    /* renamed from: h, reason: from getter */
    public final String getDestinationGeoId() {
        return this.destinationGeoId;
    }

    public int hashCode() {
        int iHashCode = ((this.collectionId.hashCode() * 31) + this.collectionType.hashCode()) * 31;
        String str = this.productId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.destinationGeoId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.trackingId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.componentPosition;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.componentName;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.componentId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.categoryId;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.globalResponseId;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.responseId;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<CategoryList> list = this.categoryList;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        List<ProductList> list2 = this.productList;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ImageList> list3 = this.imageList;
        int iHashCode13 = (iHashCode12 + (list3 == null ? 0 : list3.hashCode())) * 31;
        ImageGallery imageGallery = this.imageGallery;
        int iHashCode14 = (iHashCode13 + (imageGallery == null ? 0 : imageGallery.hashCode())) * 31;
        SaveToTrip saveToTrip = this.saveToTrip;
        return iHashCode14 + (saveToTrip != null ? saveToTrip.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getGlobalResponseId() {
        return this.globalResponseId;
    }

    /* renamed from: j, reason: from getter */
    public final ImageGallery getImageGallery() {
        return this.imageGallery;
    }

    /* renamed from: k */
    public final List<ImageList> m96326k() {
        return this.imageList;
    }

    /* renamed from: l, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* renamed from: m */
    public final List<ProductList> m96328m() {
        return this.productList;
    }

    /* renamed from: n, reason: from getter */
    public final String getResponseId() {
        return this.responseId;
    }

    /* renamed from: o, reason: from getter */
    public final SaveToTrip getSaveToTrip() {
        return this.saveToTrip;
    }

    /* renamed from: p, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    @NotNull
    public String toString() {
        return "CollectionClickstreamPayload(collectionId=" + this.collectionId + ", collectionType=" + this.collectionType + ", productId=" + this.productId + ", destinationGeoId=" + this.destinationGeoId + ", trackingId=" + this.trackingId + ", componentPosition=" + this.componentPosition + ", componentName=" + this.componentName + ", componentId=" + this.componentId + ", categoryId=" + this.categoryId + ", globalResponseId=" + this.globalResponseId + ", responseId=" + this.responseId + ", categoryList=" + this.categoryList + ", productList=" + this.productList + ", imageList=" + this.imageList + ", imageGallery=" + this.imageGallery + ", saveToTrip=" + this.saveToTrip + ")";
    }
}

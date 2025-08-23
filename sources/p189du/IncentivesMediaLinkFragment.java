package p189du;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import ke.HttpURI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p295ho.CollectionClickstreamAnalytics;

/* compiled from: IncentivesMediaLinkFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0004$\u001a\u001e\u0018B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0018\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001c\u0010(¨\u0006)"}, m122960d2 = {"Ldu/d2;", "Lma/m0;", "Ldu/d2$b;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Ldu/d2$c;", "resource", "Ldu/d2$a;", "clickAnalytics", "Ldu/d2$d;", "selectedAnalytics", "<init>", "(Ldu/d2$b;Ljava/lang/String;Ldu/d2$c;Ldu/d2$a;Ldu/d2$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldu/d2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldu/d2$b;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Ldu/d2$c;", "()Ldu/d2$c;", "g", "Ldu/d2$a;", "b", "()Ldu/d2$a;", "h", "Ldu/d2$d;", "()Ldu/d2$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: du.d2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class IncentivesMediaLinkFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Image image;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Resource resource;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClickAnalytics clickAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final SelectedAnalytics selectedAnalytics;

    /* compiled from: IncentivesMediaLinkFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldu/d2$a;", "", "", "__typename", "Ldu/h1;", "incentivesAnalytics", "<init>", "(Ljava/lang/String;Ldu/h1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldu/h1;", "()Ldu/h1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: du.d2$a, reason: from toString */
    public static final /* data */ class ClickAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IncentivesAnalytics incentivesAnalytics;

        public ClickAnalytics(@NotNull String __typename, @NotNull IncentivesAnalytics incentivesAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(incentivesAnalytics, "incentivesAnalytics");
            this.__typename = __typename;
            this.incentivesAnalytics = incentivesAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IncentivesAnalytics getIncentivesAnalytics() {
            return this.incentivesAnalytics;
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
            if (!(other instanceof ClickAnalytics)) {
                return false;
            }
            ClickAnalytics clickAnalytics = (ClickAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickAnalytics.__typename) && Intrinsics.m123810e(this.incentivesAnalytics, clickAnalytics.incentivesAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.incentivesAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAnalytics(__typename=" + this.__typename + ", incentivesAnalytics=" + this.incentivesAnalytics + ")";
        }
    }

    /* compiled from: IncentivesMediaLinkFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldu/d2$b;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: du.d2$b, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image(@NotNull String __typename, @NotNull ke.Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Image getImage() {
            return this.image;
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.image, image.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: IncentivesMediaLinkFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldu/d2$c;", "", "", "__typename", "Lke/x1;", "httpURI", "<init>", "(Ljava/lang/String;Lke/x1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/x1;", "()Lke/x1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: du.d2$c, reason: from toString */
    public static final /* data */ class Resource {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final HttpURI httpURI;

        public Resource(@NotNull String __typename, @NotNull HttpURI httpURI) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(httpURI, "httpURI");
            this.__typename = __typename;
            this.httpURI = httpURI;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final HttpURI getHttpURI() {
            return this.httpURI;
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
            if (!(other instanceof Resource)) {
                return false;
            }
            Resource resource = (Resource) other;
            return Intrinsics.m123810e(this.__typename, resource.__typename) && Intrinsics.m123810e(this.httpURI, resource.httpURI);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.httpURI.hashCode();
        }

        @NotNull
        public String toString() {
            return "Resource(__typename=" + this.__typename + ", httpURI=" + this.httpURI + ")";
        }
    }

    /* compiled from: IncentivesMediaLinkFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldu/d2$d;", "", "", "__typename", "Lho/a;", "collectionClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lho/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lho/a;", "()Lho/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: du.d2$d, reason: from toString */
    public static final /* data */ class SelectedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollectionClickstreamAnalytics collectionClickstreamAnalytics;

        public SelectedAnalytics(@NotNull String __typename, @NotNull CollectionClickstreamAnalytics collectionClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(collectionClickstreamAnalytics, "collectionClickstreamAnalytics");
            this.__typename = __typename;
            this.collectionClickstreamAnalytics = collectionClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollectionClickstreamAnalytics getCollectionClickstreamAnalytics() {
            return this.collectionClickstreamAnalytics;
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
            if (!(other instanceof SelectedAnalytics)) {
                return false;
            }
            SelectedAnalytics selectedAnalytics = (SelectedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, selectedAnalytics.__typename) && Intrinsics.m123810e(this.collectionClickstreamAnalytics, selectedAnalytics.collectionClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.collectionClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectedAnalytics(__typename=" + this.__typename + ", collectionClickstreamAnalytics=" + this.collectionClickstreamAnalytics + ")";
        }
    }

    public IncentivesMediaLinkFragment(Image image, String str, @NotNull Resource resource, @NotNull ClickAnalytics clickAnalytics, SelectedAnalytics selectedAnalytics) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
        this.image = image;
        this.accessibility = str;
        this.resource = resource;
        this.clickAnalytics = clickAnalytics;
        this.selectedAnalytics = selectedAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClickAnalytics getClickAnalytics() {
        return this.clickAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Resource getResource() {
        return this.resource;
    }

    /* renamed from: e, reason: from getter */
    public final SelectedAnalytics getSelectedAnalytics() {
        return this.selectedAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IncentivesMediaLinkFragment)) {
            return false;
        }
        IncentivesMediaLinkFragment incentivesMediaLinkFragment = (IncentivesMediaLinkFragment) other;
        return Intrinsics.m123810e(this.image, incentivesMediaLinkFragment.image) && Intrinsics.m123810e(this.accessibility, incentivesMediaLinkFragment.accessibility) && Intrinsics.m123810e(this.resource, incentivesMediaLinkFragment.resource) && Intrinsics.m123810e(this.clickAnalytics, incentivesMediaLinkFragment.clickAnalytics) && Intrinsics.m123810e(this.selectedAnalytics, incentivesMediaLinkFragment.selectedAnalytics);
    }

    public int hashCode() {
        Image image = this.image;
        int iHashCode = (image == null ? 0 : image.hashCode()) * 31;
        String str = this.accessibility;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.resource.hashCode()) * 31) + this.clickAnalytics.hashCode()) * 31;
        SelectedAnalytics selectedAnalytics = this.selectedAnalytics;
        return iHashCode2 + (selectedAnalytics != null ? selectedAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IncentivesMediaLinkFragment(image=" + this.image + ", accessibility=" + this.accessibility + ", resource=" + this.resource + ", clickAnalytics=" + this.clickAnalytics + ", selectedAnalytics=" + this.selectedAnalytics + ")";
    }
}

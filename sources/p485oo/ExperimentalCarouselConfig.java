package p485oo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExperimentalCarouselConfig.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001d!%BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001b\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b#\u0010\u0013R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010+\u001a\u0004\b*\u0010\u0013R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b\u001f\u0010\"R\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b'\u0010\"¨\u0006/"}, m122960d2 = {"Loo/z;", "Lma/m0;", "Loo/z$a;", "analytics", "", "hideNav", "", "Loo/z$b;", "imagesList", "Loo/z$c;", "itemsVisible", "", "nextButton", "prevButton", "naturalWidth", CarouselElement.JSON_PROPERTY_PEEK, "<init>", "(Loo/z$a;ZLjava/util/List;Loo/z$c;Ljava/lang/String;Ljava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Loo/z$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Loo/z$a;", "e", "Z", "b", "()Z", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "Loo/z$c;", "()Loo/z$c;", "h", "Ljava/lang/String;", "i", "j", "k", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.z, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ExperimentalCarouselConfig implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Analytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean hideNav;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<ImagesList> imagesList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ItemsVisible itemsVisible;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String nextButton;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String prevButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean naturalWidth;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean peek;

    /* compiled from: ExperimentalCarouselConfig.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loo/z$a;", "", "", "__typename", "Loo/v;", "experimentalCarouselAnalytics", "<init>", "(Ljava/lang/String;Loo/v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loo/v;", "()Loo/v;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oo.z$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExperimentalCarouselAnalytics experimentalCarouselAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ExperimentalCarouselAnalytics experimentalCarouselAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(experimentalCarouselAnalytics, "experimentalCarouselAnalytics");
            this.__typename = __typename;
            this.experimentalCarouselAnalytics = experimentalCarouselAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ExperimentalCarouselAnalytics getExperimentalCarouselAnalytics() {
            return this.experimentalCarouselAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.experimentalCarouselAnalytics, analytics.experimentalCarouselAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.experimentalCarouselAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", experimentalCarouselAnalytics=" + this.experimentalCarouselAnalytics + ")";
        }
    }

    /* compiled from: ExperimentalCarouselConfig.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loo/z$b;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oo.z$b, reason: from toString */
    public static final /* data */ class ImagesList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public ImagesList(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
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
            if (!(other instanceof ImagesList)) {
                return false;
            }
            ImagesList imagesList = (ImagesList) other;
            return Intrinsics.m123810e(this.__typename, imagesList.__typename) && Intrinsics.m123810e(this.image, imagesList.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImagesList(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: ExperimentalCarouselConfig.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loo/z$c;", "", "", "__typename", "Loo/a;", "breakpointConfig", "<init>", "(Ljava/lang/String;Loo/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loo/a;", "()Loo/a;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oo.z$c, reason: from toString */
    public static final /* data */ class ItemsVisible {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BreakpointConfig breakpointConfig;

        public ItemsVisible(@NotNull String __typename, @NotNull BreakpointConfig breakpointConfig) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(breakpointConfig, "breakpointConfig");
            this.__typename = __typename;
            this.breakpointConfig = breakpointConfig;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BreakpointConfig getBreakpointConfig() {
            return this.breakpointConfig;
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
            if (!(other instanceof ItemsVisible)) {
                return false;
            }
            ItemsVisible itemsVisible = (ItemsVisible) other;
            return Intrinsics.m123810e(this.__typename, itemsVisible.__typename) && Intrinsics.m123810e(this.breakpointConfig, itemsVisible.breakpointConfig);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.breakpointConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "ItemsVisible(__typename=" + this.__typename + ", breakpointConfig=" + this.breakpointConfig + ")";
        }
    }

    public ExperimentalCarouselConfig(Analytics analytics, boolean z14, List<ImagesList> list, ItemsVisible itemsVisible, String str, String str2, boolean z15, boolean z16) {
        this.analytics = analytics;
        this.hideNav = z14;
        this.imagesList = list;
        this.itemsVisible = itemsVisible;
        this.nextButton = str;
        this.prevButton = str2;
        this.naturalWidth = z15;
        this.peek = z16;
    }

    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getHideNav() {
        return this.hideNav;
    }

    /* renamed from: c */
    public final List<ImagesList> m181836c() {
        return this.imagesList;
    }

    /* renamed from: d, reason: from getter */
    public final ItemsVisible getItemsVisible() {
        return this.itemsVisible;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getNaturalWidth() {
        return this.naturalWidth;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentalCarouselConfig)) {
            return false;
        }
        ExperimentalCarouselConfig experimentalCarouselConfig = (ExperimentalCarouselConfig) other;
        return Intrinsics.m123810e(this.analytics, experimentalCarouselConfig.analytics) && this.hideNav == experimentalCarouselConfig.hideNav && Intrinsics.m123810e(this.imagesList, experimentalCarouselConfig.imagesList) && Intrinsics.m123810e(this.itemsVisible, experimentalCarouselConfig.itemsVisible) && Intrinsics.m123810e(this.nextButton, experimentalCarouselConfig.nextButton) && Intrinsics.m123810e(this.prevButton, experimentalCarouselConfig.prevButton) && this.naturalWidth == experimentalCarouselConfig.naturalWidth && this.peek == experimentalCarouselConfig.peek;
    }

    /* renamed from: f, reason: from getter */
    public final String getNextButton() {
        return this.nextButton;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getPeek() {
        return this.peek;
    }

    /* renamed from: h, reason: from getter */
    public final String getPrevButton() {
        return this.prevButton;
    }

    public int hashCode() {
        Analytics analytics = this.analytics;
        int iHashCode = (((analytics == null ? 0 : analytics.hashCode()) * 31) + Boolean.hashCode(this.hideNav)) * 31;
        List<ImagesList> list = this.imagesList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ItemsVisible itemsVisible = this.itemsVisible;
        int iHashCode3 = (iHashCode2 + (itemsVisible == null ? 0 : itemsVisible.hashCode())) * 31;
        String str = this.nextButton;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.prevButton;
        return ((((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.naturalWidth)) * 31) + Boolean.hashCode(this.peek);
    }

    @NotNull
    public String toString() {
        return "ExperimentalCarouselConfig(analytics=" + this.analytics + ", hideNav=" + this.hideNav + ", imagesList=" + this.imagesList + ", itemsVisible=" + this.itemsVisible + ", nextButton=" + this.nextButton + ", prevButton=" + this.prevButton + ", naturalWidth=" + this.naturalWidth + ", peek=" + this.peek + ")";
    }
}

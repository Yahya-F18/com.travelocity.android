package com.expedia.bookings.apollographql.Property.fragment;

import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyImageInfo.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001d\u001eB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo$FallbackImage;", "fallbackImage", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo$Image;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo$FallbackImage;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo$Image;)V", "component1", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo$FallbackImage;", "component2", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo$Image;", "copy", "(Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo$FallbackImage;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo$Image;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo$FallbackImage;", "getFallbackImage", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo$Image;", "getImage", "FallbackImage", "Image", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PropertyImageInfo implements InterfaceC46486m0 {
    private final FallbackImage fallbackImage;

    @NotNull
    private final Image image;

    /* compiled from: PropertyImageInfo.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo$FallbackImage;", "", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FallbackImage {

        @NotNull
        private final String url;

        public FallbackImage(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ FallbackImage copy$default(FallbackImage fallbackImage, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = fallbackImage.url;
            }
            return fallbackImage.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final FallbackImage copy(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new FallbackImage(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FallbackImage) && Intrinsics.m123810e(this.url, ((FallbackImage) other).url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "FallbackImage(url=" + this.url + ")";
        }
    }

    /* compiled from: PropertyImageInfo.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo$Image;", "", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Image {

        @NotNull
        private final String url;

        public Image(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ Image copy$default(Image image, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = image.url;
            }
            return image.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final Image copy(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new Image(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Image) && Intrinsics.m123810e(this.url, ((Image) other).url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(url=" + this.url + ")";
        }
    }

    public PropertyImageInfo(FallbackImage fallbackImage, @NotNull Image image) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.fallbackImage = fallbackImage;
        this.image = image;
    }

    public static /* synthetic */ PropertyImageInfo copy$default(PropertyImageInfo propertyImageInfo, FallbackImage fallbackImage, Image image, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            fallbackImage = propertyImageInfo.fallbackImage;
        }
        if ((i14 & 2) != 0) {
            image = propertyImageInfo.image;
        }
        return propertyImageInfo.copy(fallbackImage, image);
    }

    /* renamed from: component1, reason: from getter */
    public final FallbackImage getFallbackImage() {
        return this.fallbackImage;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    @NotNull
    public final PropertyImageInfo copy(FallbackImage fallbackImage, @NotNull Image image) {
        Intrinsics.checkNotNullParameter(image, "image");
        return new PropertyImageInfo(fallbackImage, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyImageInfo)) {
            return false;
        }
        PropertyImageInfo propertyImageInfo = (PropertyImageInfo) other;
        return Intrinsics.m123810e(this.fallbackImage, propertyImageInfo.fallbackImage) && Intrinsics.m123810e(this.image, propertyImageInfo.image);
    }

    public final FallbackImage getFallbackImage() {
        return this.fallbackImage;
    }

    @NotNull
    public final Image getImage() {
        return this.image;
    }

    public int hashCode() {
        FallbackImage fallbackImage = this.fallbackImage;
        return ((fallbackImage == null ? 0 : fallbackImage.hashCode()) * 31) + this.image.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyImageInfo(fallbackImage=" + this.fallbackImage + ", image=" + this.image + ")";
    }
}

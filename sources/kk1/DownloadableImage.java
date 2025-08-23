package kk1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesDownloadImagesGalleryForm;

/* compiled from: DownloadComponentViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lkk1/t0;", "", "Lkc/cb$c;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lkk1/s0;", "state", "<init>", "(Lkc/cb$c;Lkk1/s0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkc/cb$c;Lkk1/s0;)Lkk1/t0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkc/cb$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/cb$c;", "b", "Lkk1/s0;", "d", "()Lkk1/s0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kk1.t0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DownloadableImage {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesDownloadImagesGalleryForm.Image image;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC40660s0 state;

    public DownloadableImage(@NotNull AffiliatesDownloadImagesGalleryForm.Image image, @NotNull EnumC40660s0 state) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(state, "state");
        this.image = image;
        this.state = state;
    }

    /* renamed from: b */
    public static /* synthetic */ DownloadableImage m122200b(DownloadableImage downloadableImage, AffiliatesDownloadImagesGalleryForm.Image image, EnumC40660s0 enumC40660s0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            image = downloadableImage.image;
        }
        if ((i14 & 2) != 0) {
            enumC40660s0 = downloadableImage.state;
        }
        return downloadableImage.m122201a(image, enumC40660s0);
    }

    @NotNull
    /* renamed from: a */
    public final DownloadableImage m122201a(@NotNull AffiliatesDownloadImagesGalleryForm.Image image, @NotNull EnumC40660s0 state) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(state, "state");
        return new DownloadableImage(image, state);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AffiliatesDownloadImagesGalleryForm.Image getImage() {
        return this.image;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC40660s0 getState() {
        return this.state;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadableImage)) {
            return false;
        }
        DownloadableImage downloadableImage = (DownloadableImage) other;
        return Intrinsics.m123810e(this.image, downloadableImage.image) && this.state == downloadableImage.state;
    }

    public int hashCode() {
        return (this.image.hashCode() * 31) + this.state.hashCode();
    }

    @NotNull
    public String toString() {
        return "DownloadableImage(image=" + this.image + ", state=" + this.state + ")";
    }
}

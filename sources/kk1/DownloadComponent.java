package kk1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesDownloadImagesGalleryForm;

/* compiled from: DownloadComponentViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ6\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lkk1/h;", "", "Lkc/cb;", "data", "", "showPermissionError", "", "Lkk1/t0;", "images", "<init>", "(Lkc/cb;ZLjava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkc/cb;ZLjava/util/List;)Lkk1/h;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lkc/cb;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/cb;", "b", "Z", "e", "()Z", "Ljava/util/List;", "d", "()Ljava/util/List;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kk1.h, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DownloadComponent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final AffiliatesDownloadImagesGalleryForm data;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showPermissionError;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DownloadableImage> images;

    public DownloadComponent() {
        this(null, false, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ DownloadComponent m122101b(DownloadComponent downloadComponent, AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm, boolean z14, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            affiliatesDownloadImagesGalleryForm = downloadComponent.data;
        }
        if ((i14 & 2) != 0) {
            z14 = downloadComponent.showPermissionError;
        }
        if ((i14 & 4) != 0) {
            list = downloadComponent.images;
        }
        return downloadComponent.m122102a(affiliatesDownloadImagesGalleryForm, z14, list);
    }

    @NotNull
    /* renamed from: a */
    public final DownloadComponent m122102a(AffiliatesDownloadImagesGalleryForm data, boolean showPermissionError, @NotNull List<DownloadableImage> images) {
        Intrinsics.checkNotNullParameter(images, "images");
        return new DownloadComponent(data, showPermissionError, images);
    }

    /* renamed from: c, reason: from getter */
    public final AffiliatesDownloadImagesGalleryForm getData() {
        return this.data;
    }

    @NotNull
    /* renamed from: d */
    public final List<DownloadableImage> m122104d() {
        return this.images;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowPermissionError() {
        return this.showPermissionError;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadComponent)) {
            return false;
        }
        DownloadComponent downloadComponent = (DownloadComponent) other;
        return Intrinsics.m123810e(this.data, downloadComponent.data) && this.showPermissionError == downloadComponent.showPermissionError && Intrinsics.m123810e(this.images, downloadComponent.images);
    }

    public int hashCode() {
        AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm = this.data;
        return ((((affiliatesDownloadImagesGalleryForm == null ? 0 : affiliatesDownloadImagesGalleryForm.hashCode()) * 31) + Boolean.hashCode(this.showPermissionError)) * 31) + this.images.hashCode();
    }

    @NotNull
    public String toString() {
        return "DownloadComponent(data=" + this.data + ", showPermissionError=" + this.showPermissionError + ", images=" + this.images + ")";
    }

    public DownloadComponent(AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm, boolean z14, @NotNull List<DownloadableImage> images) {
        Intrinsics.checkNotNullParameter(images, "images");
        this.data = affiliatesDownloadImagesGalleryForm;
        this.showPermissionError = z14;
        this.images = images;
    }

    public /* synthetic */ DownloadComponent(AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm, boolean z14, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : affiliatesDownloadImagesGalleryForm, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? C41063f.m123527n() : list);
    }
}

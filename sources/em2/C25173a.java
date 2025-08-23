package em2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductGalleryAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0011J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u000fJ\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0011J\u001d\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\rJ\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0011J\u0015\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u0011¨\u0006\u001c"}, m122960d2 = {"Lem2/a;", "", "<init>", "()V", "", "selection", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lke/l;", "groupSelection", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PhoneLaunchActivity.TAG, "(Ljava/lang/String;I)Lke/l;", "d", "()Lke/l;", "l", "(I)Lke/l;", "k", "e", "j", "i", "b", "g", "filterSelection", "h", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: em2.a */
/* loaded from: classes2.dex */
public final class C25173a {

    /* renamed from: a */
    @NotNull
    public static final C25173a f90559a = new C25173a();

    @NotNull
    /* renamed from: a */
    public final ClientSideAnalytics m74829a(int index) {
        return new ClientSideAnalytics("", "HOT.HIS.GalleryCarousel.double.tap.to.zoom." + index, vr0.f205001h);
    }

    @NotNull
    /* renamed from: b */
    public final ClientSideAnalytics m74830b() {
        return new ClientSideAnalytics("Close Thumbnail Gallery Dialog", "App.HOT.HIS.PhotoGalleryTrigger.Close", vr0.f205000g);
    }

    @NotNull
    /* renamed from: c */
    public final ClientSideAnalytics m74831c(@NotNull String selection) {
        Intrinsics.checkNotNullParameter(selection, "selection");
        return new ClientSideAnalytics("Select filters on the photo gallery", "App.Hotels.Infosite.Gallery." + selection, vr0.f205000g);
    }

    @NotNull
    /* renamed from: d */
    public final ClientSideAnalytics m74832d() {
        return new ClientSideAnalytics("Launch Image Gallery from Gallery Icon", "HOT.HIS.PhotoGalleryTrigger", vr0.f205000g);
    }

    @NotNull
    /* renamed from: e */
    public final ClientSideAnalytics m74833e() {
        return new ClientSideAnalytics("Launch Image Gallery from Image Carousel Tap", "HOT.HIS.LaunchMainPhotoGallery", vr0.f205000g);
    }

    @NotNull
    /* renamed from: f */
    public final ClientSideAnalytics m74834f(@NotNull String groupSelection, int index) {
        Intrinsics.checkNotNullParameter(groupSelection, "groupSelection");
        return new ClientSideAnalytics("Tap on thumbnail image", "App.Hotels.Infosite.Gallery.ClickThumbnailImage." + groupSelection + TypeaheadConstants.DOT_VALUE + index, vr0.f205000g);
    }

    @NotNull
    /* renamed from: g */
    public final ClientSideAnalytics m74835g(int index) {
        return new ClientSideAnalytics("View image in mosaic gallery", "HOT.HIS.MosaicTileImageImpression." + index, vr0.f205001h);
    }

    @NotNull
    /* renamed from: h */
    public final ClientSideAnalytics m74836h(@NotNull String filterSelection, int index) {
        Intrinsics.checkNotNullParameter(filterSelection, "filterSelection");
        return new ClientSideAnalytics("View image in media gallery", "HOT.HIS.ThumbnailImageImpression." + filterSelection + TypeaheadConstants.DOT_VALUE + index, vr0.f205001h);
    }

    @NotNull
    /* renamed from: i */
    public final ClientSideAnalytics m74837i(int index) {
        return new ClientSideAnalytics("Swipe Left on Full Screen", "App.Hotels.Infosite.Gallery.FullScreen.clickLeft." + index, vr0.f205001h);
    }

    @NotNull
    /* renamed from: j */
    public final ClientSideAnalytics m74838j(int index) {
        return new ClientSideAnalytics("Swipe Right on Full Screen", "App.Hotels.Infosite.Gallery.FullScreen.clickRight." + index, vr0.f205001h);
    }

    @NotNull
    /* renamed from: k */
    public final ClientSideAnalytics m74839k(int index) {
        return new ClientSideAnalytics("Swipe Left on Image Carousel", "HOT.HIS.GalleryCarousel.clickLeft." + index, vr0.f205001h);
    }

    @NotNull
    /* renamed from: l */
    public final ClientSideAnalytics m74840l(int index) {
        return new ClientSideAnalytics("Swipe Right on Image Carousel", "HOT.HIS.GalleryCarousel.clickRight." + index, vr0.f205001h);
    }

    @NotNull
    /* renamed from: m */
    public final ClientSideAnalytics m74841m(int index) {
        return new ClientSideAnalytics("", "HOT.HIS.GalleryCarousel.pinch.to.zoom." + index, vr0.f205001h);
    }
}

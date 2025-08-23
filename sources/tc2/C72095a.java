package tc2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GalleryAnalytics.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0006J\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0006J\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u000bJ\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u000bJ\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u000bJ\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u000bJ\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u000bJ-\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Ltc2/a;", "", "<init>", "()V", "Ltc2/b;", "d", "()Ltc2/b;", "e", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "h", "(I)Ltc2/b;", "g", PhoneLaunchActivity.TAG, "m", "o", "n", "k", "b", "l", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "analytics", "", "propertyId", "cardIndex", "j", "(Lke/l;Ljava/lang/String;II)Ltc2/b;", "i", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tc2.a */
/* loaded from: classes19.dex */
public final class C72095a {

    /* renamed from: a */
    @NotNull
    public static final C72095a f289039a = new C72095a();

    @NotNull
    /* renamed from: a */
    public final C72096b m224950a(int index) {
        return new C72096b("HOT.SR:HotelModule:" + index, "View selected property", null, 4, null);
    }

    @NotNull
    /* renamed from: b */
    public final C72096b m224951b(int index) {
        return new C72096b("HOT.HIS.GalleryCarousel.double.tap.to.zoom." + index, null, null, 6, null);
    }

    @NotNull
    /* renamed from: c */
    public final C72096b m224952c(int index) {
        return new C72096b("HOT.HIS.RoomandRates.GalleryCarousel.double.tap.to.zoom." + index, null, null, 6, null);
    }

    @NotNull
    /* renamed from: d */
    public final C72096b m224953d() {
        return new C72096b("HOT.HIS.PhotoGalleryTrigger", "Launch Image Gallery from Gallery Icon", null, 4, null);
    }

    @NotNull
    /* renamed from: e */
    public final C72096b m224954e() {
        return new C72096b("HOT.HIS.LaunchMainPhotoGallery", "Launch Image Gallery from Image Carousel Tap", null, 4, null);
    }

    @NotNull
    /* renamed from: f */
    public final C72096b m224955f() {
        return new C72096b("HOT.HIS.LaunchMainPhotoGallery", "Launch Fullscreen Gallery from Image Carousel Tap", null, 4, null);
    }

    @NotNull
    /* renamed from: g */
    public final C72096b m224956g(int index) {
        return new C72096b("App.Hotels.Infosite.Gallery.FullScreen.clickLeft." + index, "Swipe Left on Full Screen", null, 4, null);
    }

    @NotNull
    /* renamed from: h */
    public final C72096b m224957h(int index) {
        return new C72096b("App.Hotels.Infosite.Gallery.FullScreen.clickRight." + index, "Swipe Right on Full Screen", null, 4, null);
    }

    @NotNull
    /* renamed from: i */
    public final C72096b m224958i(@NotNull ClientSideAnalytics analytics, @NotNull String propertyId, int cardIndex, int index) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        return new C72096b(analytics.getReferrerId() + ".lodging-card-gallery-carousel-" + propertyId + FlightsConstants.MINUS_OPERATOR + cardIndex + ".GalleryCarousel.clickLeft." + index, analytics.getLinkName(), null, 4, null);
    }

    @NotNull
    /* renamed from: j */
    public final C72096b m224959j(@NotNull ClientSideAnalytics analytics, @NotNull String propertyId, int cardIndex, int index) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        return new C72096b(analytics.getReferrerId() + ".lodging-card-gallery-carousel-" + propertyId + FlightsConstants.MINUS_OPERATOR + cardIndex + ".GalleryCarousel.clickRight." + index, analytics.getLinkName(), null, 4, null);
    }

    @NotNull
    /* renamed from: k */
    public final C72096b m224960k(int index) {
        return new C72096b("HOT.HIS.GalleryCarousel.pinch.to.zoom." + index, null, null, 6, null);
    }

    @NotNull
    /* renamed from: l */
    public final C72096b m224961l(int index) {
        return new C72096b("HOT.HIS.RoomandRates.GalleryCarousel.pinch.to.zoom." + index, null, null, 6, null);
    }

    @NotNull
    /* renamed from: m */
    public final C72096b m224962m() {
        return new C72096b("HOT.HIS.LaunchRoomGalleryTrigger", "Launch Room Info view from Gallery Icon Tap", null, 4, null);
    }

    @NotNull
    /* renamed from: n */
    public final C72096b m224963n(int index) {
        return new C72096b("HOT.HIS.RoomGallery.clickLeft." + index, "Swipe Left on Image Carousel in the Room card", null, 4, null);
    }

    @NotNull
    /* renamed from: o */
    public final C72096b m224964o(int index) {
        return new C72096b("HOT.HIS.RoomGallery.clickRight." + index, "Swipe Right on Image Carousel in the Room card", null, 4, null);
    }
}

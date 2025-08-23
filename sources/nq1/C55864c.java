package nq1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.ClientSideIncludeUISPrimeAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sy.PropertyGalleryImage;
import sy.PropertyImageGallery;

/* compiled from: ImageCarouselData.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lsy/ok$b;", "Lnq1/b;", "b", "(Lsy/ok$b;)Lnq1/b;", "Lnq1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsy/ok$b;)Lnq1/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lnq1/b;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nq1.c */
/* loaded from: classes18.dex */
public final class C55864c {
    @NotNull
    /* renamed from: a */
    public static final CarouselImageTrackingData m174312a(@NotNull PropertyImageGallery.Gallery gallery) {
        Intrinsics.checkNotNullParameter(gallery, "<this>");
        return new CarouselImageTrackingData(gallery.getImageId(), gallery.getTrackingId());
    }

    @NotNull
    /* renamed from: b */
    public static final ImageCarouselData m174313b(@NotNull PropertyImageGallery.Gallery gallery) {
        PropertyImageGallery.Analytics analytics;
        ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics;
        PropertyImageGallery.OnPropertyImageDetailDialogAction onPropertyImageDetailDialogAction;
        Intrinsics.checkNotNullParameter(gallery, "<this>");
        PropertyImageGallery.OnClickAction onClickAction = gallery.getOnClickAction();
        ImageClickAction imageClickAction = null;
        PropertyImageGallery.Trigger trigger = (onClickAction == null || (onPropertyImageDetailDialogAction = onClickAction.getOnPropertyImageDetailDialogAction()) == null) ? null : onPropertyImageDetailDialogAction.getTrigger();
        String url = gallery.getImage().getPropertyGalleryImage().getUrl();
        String description = gallery.getImage().getPropertyGalleryImage().getDescription();
        PropertyGalleryImage.ThumbnailClickAnalytics thumbnailClickAnalytics = gallery.getImage().getPropertyGalleryImage().getThumbnailClickAnalytics();
        ClientSideAnalytics clientSideAnalytics = thumbnailClickAnalytics != null ? thumbnailClickAnalytics.getClientSideAnalytics() : null;
        PropertyImageGallery.ImpressionAnalytics impressionAnalytics = gallery.getImpressionAnalytics();
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = impressionAnalytics != null ? impressionAnalytics.getClientSideImpressionEventAnalytics() : null;
        if (trigger != null && (analytics = trigger.getAnalytics()) != null && (clientSideIncludeUISPrimeAnalytics = analytics.getClientSideIncludeUISPrimeAnalytics()) != null) {
            String accessibility = trigger.getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            imageClickAction = new ImageClickAction(accessibility, clientSideIncludeUISPrimeAnalytics);
        }
        return new ImageCarouselData(url, description, null, null, null, clientSideAnalytics, clientSideImpressionEventAnalytics, imageClickAction, gallery.getImageId(), gallery.getImage().getPropertyGalleryImage().getId(), 28, null);
    }

    @NotNull
    /* renamed from: c */
    public static final ImageCarouselData m174314c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new ImageCarouselData(str, null, null, null, null, null, null, null, null, null, 1020, null);
    }
}

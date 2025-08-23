package xh1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import ge.EgdsCarousel;
import ge.EgdsMediaCarouselItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityDialogTrigger;
import p707wk.EGDSBasicThumbnailMediaGallery;
import r72.InterfaceC63813b;
import sk.ActivityImageGalleryQuery;
import uz2.AbstractC76863d;
import yh1.ButtonDialogTrigger;
import yh1.CarousalItem;
import yh1.DialogToolbar;
import yh1.GalleryCarousal;
import yh1.LXGalleryDataModel;
import yh1.ThumbnailDialog;
import yh1.ThumbnailMediaGallery;

/* compiled from: LXGalleryDataMapper.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0017*\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lxh1/a;", "Lr72/b;", "Lsk/c$d;", "Lyh1/f;", "<init>", "()V", "remote", "h", "(Lsk/c$d;)Lyh1/f;", "e", "Lsk/c$b;", "", "Lyh1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsk/c$b;)Ljava/util/List;", "Lge/i5;", "Lge/i5$c;", "b", "(Lge/i5;)Lge/i5$c;", "Lsk/c$f;", "Lyh1/i;", "g", "(Lsk/c$f;)Lyh1/i;", "Lke/l;", "d", "(Lsk/c$b;)Lke/l;", PhoneLaunchActivity.TAG, "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xh1.a */
/* loaded from: classes18.dex */
public final class C82991a implements InterfaceC63813b<ActivityImageGalleryQuery.Data, LXGalleryDataModel> {
    /* renamed from: b */
    public final EgdsMediaCarouselItem.OnImage m261968b(EgdsMediaCarouselItem egdsMediaCarouselItem) {
        return egdsMediaCarouselItem.getMedia().getMedia().getOnImage();
    }

    /* renamed from: c */
    public final List<CarousalItem> m261969c(ActivityImageGalleryQuery.Carousel carousel) {
        List<EgdsCarousel.Item> listM88544b = carousel.getEgdsCarousel().m88544b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM88544b.iterator();
        while (it.hasNext()) {
            EgdsMediaCarouselItem egdsMediaCarouselItem = ((EgdsCarousel.Item) it.next()).getEgdsMediaCarouselItem();
            EgdsMediaCarouselItem.OnImage onImageM261968b = egdsMediaCarouselItem != null ? m261968b(egdsMediaCarouselItem) : null;
            if (onImageM261968b != null) {
                arrayList.add(onImageM261968b);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(new CarousalItem((EgdsMediaCarouselItem.OnImage) it4.next()));
        }
        return arrayList2;
    }

    /* renamed from: d */
    public final ClientSideAnalytics m261970d(ActivityImageGalleryQuery.Carousel carousel) {
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        EgdsCarousel.PreviousButton previousButton = carousel.getEgdsCarousel().getPreviousButton();
        if (previousButton == null || (egdsButton = previousButton.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: e */
    public final LXGalleryDataModel m261971e(ActivityImageGalleryQuery.Data data) {
        List<CarousalItem> listM123527n;
        ActivityImageGalleryQuery.ThumbnailDialog thumbnailDialog;
        ActivityImageGalleryQuery.ImageGallery imageGallery = data.getActivityInfo().getImageGallery();
        ThumbnailDialog thumbnailDialogM261973g = null;
        ActivityImageGalleryQuery.Carousel carousel = imageGallery != null ? imageGallery.getCarousel() : null;
        if (carousel == null || (listM123527n = m261969c(carousel)) == null) {
            listM123527n = C41063f.m123527n();
        }
        GalleryCarousal galleryCarousal = new GalleryCarousal(listM123527n, carousel != null ? m261970d(carousel) : null, carousel != null ? m261972f(carousel) : null);
        ActivityImageGalleryQuery.ImageGallery imageGallery2 = data.getActivityInfo().getImageGallery();
        if (imageGallery2 != null && (thumbnailDialog = imageGallery2.getThumbnailDialog()) != null) {
            thumbnailDialogM261973g = m261973g(thumbnailDialog);
        }
        return new LXGalleryDataModel(galleryCarousal, thumbnailDialogM261973g);
    }

    /* renamed from: f */
    public final ClientSideAnalytics m261972f(ActivityImageGalleryQuery.Carousel carousel) {
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        EgdsCarousel.NextButton nextButton = carousel.getEgdsCarousel().getNextButton();
        if (nextButton == null || (egdsButton = nextButton.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: g */
    public final ThumbnailDialog m261973g(ActivityImageGalleryQuery.ThumbnailDialog thumbnailDialog) {
        ActivityDialogTrigger.Button button;
        EGDSBasicThumbnailMediaGallery eGDSBasicThumbnailMediaGallery = thumbnailDialog.getActivityThumbnailMediaGalleryDialog().getDialog().getEGDSBasicThumbnailMediaGallery();
        ActivityDialogTrigger activityDialogTrigger = thumbnailDialog.getActivityThumbnailMediaGalleryDialog().getTrigger().getActivityDialogTrigger();
        ThumbnailMediaGallery thumbnailMediaGallery = new ThumbnailMediaGallery(new DialogToolbar(eGDSBasicThumbnailMediaGallery.getToolbar().getEgdsDialogToolbar().getTitle(), eGDSBasicThumbnailMediaGallery.getToolbar().getEgdsDialogToolbar().getCloseText()));
        String accessibility = activityDialogTrigger.getAccessibility();
        ClientSideAnalytics clientSideAnalytics = activityDialogTrigger.getAnalytics().getClientSideAnalytics();
        ActivityDialogTrigger.OnActivityButtonDialogTrigger onActivityButtonDialogTrigger = activityDialogTrigger.getOnActivityButtonDialogTrigger();
        return new ThumbnailDialog(thumbnailMediaGallery, new ButtonDialogTrigger(accessibility, clientSideAnalytics, (onActivityButtonDialogTrigger == null || (button = onActivityButtonDialogTrigger.getButton()) == null) ? null : button.getEgdsButtonFragment()));
    }

    @Override // r72.InterfaceC63813b
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public LXGalleryDataModel mo28671a(ActivityImageGalleryQuery.Data remote) {
        if (remote != null) {
            return m261971e(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: i */
    public AbstractC76863d<LXGalleryDataModel> m261975i(@NotNull AbstractC76863d<ActivityImageGalleryQuery.Data> abstractC76863d) {
        return InterfaceC63813b.a.m198562a(this, abstractC76863d);
    }
}

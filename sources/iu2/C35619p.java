package iu2;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.trips.C9483R;
import do0.Event;
import do0.ImageGalleryClosed;
import fo0.ImageGalleryPresented;
import go0.ImageGalleryToggleSelected;
import io0.ImageSelected;
import iu2.C35597e;
import iu2.GalleryMedia;
import iu2.InterfaceC35613m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideAnalytics;
import ke.Uri;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ku2.EnumC42182a;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import pt2.C60974d;
import t50.TripsUISheetToolbar;
import t50.TripsUITertiaryButton;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import v50.VideoMedia;
import v60.SharedUIAndroid_TripItemImageGalleryQuery;
import x60.ImageGalleryCarouselSheet;
import x60.ImageGalleryErrorResponse;
import x60.ImageGalleryMedia;
import x60.ImageGalleryMediaAction;
import x60.ImageGalleryResponse;
import x60.ImageGallerySheetToolbar;
import x60.ImageGallerySuccessResponse;
import x60.TripsGalleryFloatingButton;
import x60.TripsUIMedia;

/* compiled from: ImageGalleryViewModel.kt */
@Metadata(m122959d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a-\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\u000e\u001a\u00020\r*\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u001b\u001a\u00020\u001a*\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0012*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010\"\u001a\u0004\u0018\u00010!*\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010&\u001a\u00020%*\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001b\u0010,\u001a\u00020+*\u00020(2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0013\u00100\u001a\u00020/*\u00020.H\u0002¢\u0006\u0004\b0\u00101\u001a\u0013\u00103\u001a\u000202*\u00020.H\u0002¢\u0006\u0004\b3\u00104\u001a\u0013\u00106\u001a\u000205*\u00020.H\u0002¢\u0006\u0004\b6\u00107\u001a\u0013\u00109\u001a\u000208*\u00020.H\u0002¢\u0006\u0004\b9\u0010:* \u0010<\"\b\u0012\u0004\u0012\u0002`\f0;2\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f0;* \u0010?\"\b\u0012\u0004\u0012\u0002`=0;2\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020>0\nj\u0002`=0;*\u0016\u0010@\"\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0012\u0004\u0012\u00020\u000b0\n*\u0016\u0010A\"\b\u0012\u0004\u0012\u00020>0\n2\b\u0012\u0004\u0012\u00020>0\n¨\u0006B"}, m122960d2 = {"Lx60/y;", "toolbar", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "onClose", "Liu2/n;", PhoneLaunchActivity.TAG, "(Lx60/y;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Liu2/n;", "Luz2/d;", "Lv60/a$b;", "Lcom/eg/shareduicomponents/trips/gallery/ImageGalleryResult;", "Liu2/m;", "r", "(Luz2/d;)Liu2/m;", "Lx60/d0;", "", "Liu2/c;", "g", "(Lx60/d0;)Ljava/util/List;", "Lx60/d0$b;", "Liu2/i;", "j", "(Lx60/d0$b;)Liu2/i;", "Lx60/d0$a;", "Liu2/l;", "k", "(Lx60/d0$a;)Liu2/l;", "Lx60/k;", "i", "(Lx60/k;)Liu2/c;", "Lx60/l;", "Liu2/c$a;", "m", "(Lx60/l;)Liu2/c$a;", "Lx60/k$c;", "Liu2/c$b;", "h", "(Lx60/k$c;)Liu2/c$b;", "Lt50/p4;", "Lku2/a;", "type", "Liu2/e$b;", "l", "(Lt50/p4;Lku2/a;)Liu2/e$b;", "Lk50/c;", "Lgo0/b;", "p", "(Lk50/c;)Lgo0/b;", "Lfo0/b;", "o", "(Lk50/c;)Lfo0/b;", "Ldo0/b;", "n", "(Lk50/c;)Ldo0/b;", "Lio0/b;", "q", "(Lk50/c;)Lio0/b;", "Ln0/d3;", "ImageGalleryResultState", "Lcom/eg/shareduicomponents/trips/gallery/ImageGalleryItineraryResult;", "", "ImageGalleryItineraryResultState", "ImageGalleryResult", "ImageGalleryItineraryResult", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iu2.p */
/* loaded from: classes2.dex */
public final class C35619p {
    @NotNull
    /* renamed from: f */
    public static final InterfaceC35615n m106355f(@NotNull ImageGallerySheetToolbar toolbar, @NotNull InterfaceC74590v tracking, @NotNull Function0<Unit> onClose, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        interfaceC3048a.mo12271u(-1705735511);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1705735511, i14, -1, "com.eg.shareduicomponents.trips.gallery.createImageGalleryViewModel (ImageGalleryViewModel.kt:215)");
        }
        String strM223057b = C71330i.m223057b(C9483R.string.error_message_try_again, interfaceC3048a, 0);
        interfaceC3048a.mo12271u(358383825);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            C35617o c35617o = new C35617o(strM223057b, tracking, onClose, toolbar, null, 16, null);
            interfaceC3048a.mo12187I(c35617o);
            objMo12199O = c35617o;
        }
        C35617o c35617o2 = (C35617o) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c35617o2;
    }

    @NotNull
    /* renamed from: g */
    public static final List<GalleryMedia> m106356g(@NotNull ImageGallerySuccessResponse imageGallerySuccessResponse) {
        Intrinsics.checkNotNullParameter(imageGallerySuccessResponse, "<this>");
        List<ImageGallerySuccessResponse.Medium> listM258580d = imageGallerySuccessResponse.m258580d();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM258580d.iterator();
        while (it.hasNext()) {
            GalleryMedia galleryMediaM106358i = m106358i(((ImageGallerySuccessResponse.Medium) it.next()).getImageGalleryMedia());
            if (galleryMediaM106358i != null) {
                arrayList.add(galleryMediaM106358i);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static final GalleryMedia.Position m106357h(ImageGalleryMedia.Position position) {
        return new GalleryMedia.Position(position.getImageGalleryMediaPosition().getText(), position.getImageGalleryMediaPosition().getAccessibility());
    }

    /* renamed from: i */
    public static final GalleryMedia m106358i(@NotNull ImageGalleryMedia imageGalleryMedia) {
        Uri uri;
        Intrinsics.checkNotNullParameter(imageGalleryMedia, "<this>");
        TripsUIMedia tripsUIMedia = imageGalleryMedia.getMedia().getTripsUIMedia();
        String value = null;
        value = null;
        if (tripsUIMedia.getImageMedia() != null) {
            String text = imageGalleryMedia.getText();
            String identifier = imageGalleryMedia.getIdentifier();
            GalleryMedia.Position positionM106357h = m106357h(imageGalleryMedia.getPosition());
            String strM120543g = tripsUIMedia.getImageMedia().getImage().m120543g();
            String strM120541e = tripsUIMedia.getImageMedia().getImage().m120541e();
            ImageGalleryMedia.Action action = imageGalleryMedia.getAction();
            return new GalleryMedia(text, strM120543g, null, strM120541e, identifier, m106362m(action != null ? action.getImageGalleryMediaAction() : null), positionM106357h, EnumC35595d.f136089d);
        }
        if (tripsUIMedia.getVideoMedia() == null) {
            return null;
        }
        String text2 = imageGalleryMedia.getText();
        String identifier2 = imageGalleryMedia.getIdentifier();
        GalleryMedia.Position positionM106357h2 = m106357h(imageGalleryMedia.getPosition());
        String value2 = tripsUIMedia.getVideoMedia().getVideoUrl().getUri().getValue();
        String description = tripsUIMedia.getVideoMedia().getDescription();
        ImageGalleryMedia.Action action2 = imageGalleryMedia.getAction();
        GalleryMedia.Action actionM106362m = m106362m(action2 != null ? action2.getImageGalleryMediaAction() : null);
        VideoMedia.Thumbnail thumbnail = tripsUIMedia.getVideoMedia().getThumbnail();
        if (thumbnail != null && (uri = thumbnail.getUri()) != null) {
            value = uri.getValue();
        }
        return new GalleryMedia(text2, value2, value, description, identifier2, actionM106362m, positionM106357h2, EnumC35595d.f136090e);
    }

    @NotNull
    /* renamed from: j */
    public static final ImageCarouselSheet m106359j(@NotNull ImageGallerySuccessResponse.GallerySheet gallerySheet) {
        Intrinsics.checkNotNullParameter(gallerySheet, "<this>");
        ImageGalleryCarouselSheet imageGalleryCarouselSheet = gallerySheet.getImageGalleryCarouselSheet();
        TripsUISheetToolbar tripsUISheetToolbar = imageGalleryCarouselSheet.getToolbar().getTripsUISheetToolbar();
        ClientSideAnalytics clientSideAnalytics = imageGalleryCarouselSheet.getCarousel().getAnalytics().getClientSideAnalytics();
        List<ImageGalleryCarouselSheet.Item> listM258546b = imageGalleryCarouselSheet.m258546b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM258546b.iterator();
        while (it.hasNext()) {
            GalleryMedia galleryMediaM106358i = m106358i(((ImageGalleryCarouselSheet.Item) it.next()).getImageGalleryMedia());
            if (galleryMediaM106358i != null) {
                arrayList.add(galleryMediaM106358i);
            }
        }
        return new ImageCarouselSheet(arrayList, tripsUISheetToolbar, clientSideAnalytics);
    }

    @NotNull
    /* renamed from: k */
    public static final ImageGalleryFloatingButton m106360k(@NotNull ImageGallerySuccessResponse.FloatingButton floatingButton) {
        Intrinsics.checkNotNullParameter(floatingButton, "<this>");
        TripsGalleryFloatingButton tripsGalleryFloatingButton = floatingButton.getTripsGalleryFloatingButton();
        return new ImageGalleryFloatingButton(tripsGalleryFloatingButton.getButton().getTripsFloatingButton(), C60974d.m190422a(tripsGalleryFloatingButton.getAction().getUiLinkAction(), tripsGalleryFloatingButton.getAction().getTripsViewPackageAction()));
    }

    /* renamed from: l */
    public static final C35597e.b m106361l(TripsUITertiaryButton tripsUITertiaryButton, EnumC42182a enumC42182a) {
        return new C35597e.b(tripsUITertiaryButton.getTripsUIButton(), enumC42182a);
    }

    /* renamed from: m */
    public static final GalleryMedia.Action m106362m(ImageGalleryMediaAction imageGalleryMediaAction) {
        if (imageGalleryMediaAction == null) {
            return null;
        }
        ImageGalleryMediaAction.ClickstreamAnalytics clickstreamAnalytics = imageGalleryMediaAction.getClickstreamAnalytics();
        return new GalleryMedia.Action(clickstreamAnalytics != null ? clickstreamAnalytics.getTripsUIClickstreamAnalytics() : null);
    }

    /* renamed from: n */
    public static final ImageGalleryClosed m106363n(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new ImageGalleryClosed(new Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: o */
    public static final ImageGalleryPresented m106364o(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new ImageGalleryPresented(new fo0.Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: p */
    public static final ImageGalleryToggleSelected m106365p(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new ImageGalleryToggleSelected(new go0.Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: q */
    public static final ImageSelected m106366q(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new ImageSelected(new io0.Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    @NotNull
    /* renamed from: r */
    public static final InterfaceC35613m m106367r(@NotNull AbstractC76863d<SharedUIAndroid_TripItemImageGalleryQuery.Data> abstractC76863d) {
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            return InterfaceC35613m.a.f136153a;
        }
        if (abstractC76863d instanceof AbstractC76863d.Loading) {
            return InterfaceC35613m.c.f136159a;
        }
        if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        ImageGalleryResponse imageGalleryResponse = ((SharedUIAndroid_TripItemImageGalleryQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getTripItemImageGallery().getImageGalleryResponse();
        ImageGalleryErrorResponse imageGalleryErrorResponse = imageGalleryResponse.getImageGalleryErrorResponse();
        if (imageGalleryErrorResponse != null) {
            return new InterfaceC35613m.Retry(imageGalleryErrorResponse);
        }
        ImageGallerySuccessResponse imageGallerySuccessResponse = imageGalleryResponse.getImageGallerySuccessResponse();
        if (imageGallerySuccessResponse == null) {
            return InterfaceC35613m.a.f136153a;
        }
        String primary = imageGallerySuccessResponse.getPrimary();
        List<GalleryMedia> listM106356g = m106356g(imageGallerySuccessResponse);
        ImageCarouselSheet imageCarouselSheetM106359j = m106359j(imageGallerySuccessResponse.getGallerySheet());
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = imageGallerySuccessResponse.getImpressionClickstreamAnalytics().getTripsUIClickstreamAnalytics();
        ImageGallerySuccessResponse.FloatingButton floatingButton = imageGallerySuccessResponse.getFloatingButton();
        return new InterfaceC35613m.Gallery(primary, listM106356g, tripsUIClickstreamAnalytics, imageCarouselSheetM106359j, floatingButton != null ? m106360k(floatingButton) : null);
    }
}

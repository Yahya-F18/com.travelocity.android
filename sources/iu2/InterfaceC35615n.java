package iu2;

import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import iz2.InterfaceC35841c;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import v60.SharedUIAndroid_TripItemImageGalleryQuery;
import x60.ImageGallerySheetToolbar;

/* compiled from: ImageGalleryViewModel.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H&¢\u0006\u0004\b\u0019\u0010\u0018R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Liu2/n;", "", "Luz2/d;", "Lv60/a$b;", "Lcom/eg/shareduicomponents/trips/gallery/ImageGalleryResult;", "result", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luz2/d;)V", "Lke/l;", "analytics", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/l;)V", "Lk50/c;", "clickStreamAnalytics", "Liu2/k;", ProductTemplateFailureEventKeys.EVENT_TYPE, PhoneLaunchActivity.TAG, "(Lk50/c;Liu2/k;)V", "Liz2/c;", "refresh", "d", "(Liz2/c;)V", "dismiss", "()V", "g", "Law3/e0;", "Liu2/m;", "getUiState", "()Law3/e0;", "uiState", "Law3/d0;", "", "b", "()Law3/d0;", "toast", "Lx60/y;", "e", "()Lx60/y;", "toolbar", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iu2.n */
/* loaded from: classes2.dex */
public interface InterfaceC35615n {
    /* renamed from: a */
    void mo106342a(ClientSideAnalytics analytics);

    @NotNull
    /* renamed from: b */
    InterfaceC5595d0<String> mo106343b();

    /* renamed from: c */
    void mo106344c(@NotNull AbstractC76863d<SharedUIAndroid_TripItemImageGalleryQuery.Data> result);

    /* renamed from: d */
    void mo106345d(@NotNull InterfaceC35841c refresh);

    void dismiss();

    @NotNull
    /* renamed from: e */
    ImageGallerySheetToolbar mo106346e();

    /* renamed from: f */
    void mo106347f(TripsUIClickstreamAnalytics clickStreamAnalytics, @NotNull InterfaceC35609k eventType);

    /* renamed from: g */
    void mo106348g();

    @NotNull
    InterfaceC5597e0<InterfaceC35613m> getUiState();
}

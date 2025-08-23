package q50;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import q50.ERTripsAlbumCardFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ERTripsAlbumCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lq50/e;", "Lma/a;", "Lq50/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lq50/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lq50/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q50.e */
/* loaded from: classes16.dex */
public final class C61964e implements InterfaceC46460a<ERTripsAlbumCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C61964e f246364a = new C61964e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "secondaries", "action", "icons", "impressionTracking", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "button", Constants.HOTEL_FILTER_ACCESSIBILITY);

    /* renamed from: c */
    public static final int f246366c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ERTripsAlbumCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List list = null;
        ERTripsAlbumCardFragment.Action action = null;
        List list2 = null;
        ERTripsAlbumCardFragment.ImpressionTracking impressionTracking = null;
        ERTripsAlbumCardFragment.Image image = null;
        ERTripsAlbumCardFragment.Button button = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    action = (ERTripsAlbumCardFragment.Action) C46463b.m146340d(C61961b.f246355a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C61966g.f246370a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    impressionTracking = (ERTripsAlbumCardFragment.ImpressionTracking) C46463b.m146339c(C61968i.f246376a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    image = (ERTripsAlbumCardFragment.Image) C46463b.m146338b(C46463b.m146340d(C61967h.f246373a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    button = (ERTripsAlbumCardFragment.Button) C46463b.m146338b(C46463b.m146340d(C61963d.f246361a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (action == null) {
                        C46471f.m146418a(reader, "action");
                        throw new KotlinNothingValueException();
                    }
                    if (impressionTracking != null) {
                        return new ERTripsAlbumCardFragment(strFromJson, list, action, list2, impressionTracking, image, button, strFromJson2);
                    }
                    C46471f.m146418a(reader, "impressionTracking");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ERTripsAlbumCardFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m193238h());
        writer.mo193593r0("action");
        C46463b.m146340d(C61961b.f246355a, false, 1, null).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("icons");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C61966g.f246370a, false, 1, null))).toJson(writer, customScalarAdapters, value.m193234d());
        writer.mo193593r0("impressionTracking");
        C46463b.m146339c(C61968i.f246376a, true).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146340d(C61967h.f246373a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146340d(C61963d.f246361a, false, 1, null)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
    }
}

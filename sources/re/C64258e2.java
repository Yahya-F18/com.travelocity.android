package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.BookingServicingChangeLodgingSuccessFragment;

/* compiled from: BookingServicingChangeLodgingSuccessFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/e2;", "Lma/a;", "Lre/c2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/c2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/c2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.e2 */
/* loaded from: classes13.dex */
public final class C64258e2 implements InterfaceC46460a<BookingServicingChangeLodgingSuccessFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64258e2 f256492a = new C64258e2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("banner", "cards", "criteria", "successDisplayAnalytics", "heading", "subheading", "overlayContent", "overlayTrigger", "shoppingJoinListContainer");

    /* renamed from: c */
    public static final int f256494c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingChangeLodgingSuccessFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        BookingServicingChangeLodgingSuccessFragment.Banner banner = null;
        List list = null;
        BookingServicingChangeLodgingSuccessFragment.Criteria criteria = null;
        BookingServicingChangeLodgingSuccessFragment.SuccessDisplayAnalytics successDisplayAnalytics = null;
        String strFromJson = null;
        String strFromJson2 = null;
        List list2 = null;
        BookingServicingChangeLodgingSuccessFragment.OverlayTrigger overlayTrigger = null;
        BookingServicingChangeLodgingSuccessFragment.ShoppingJoinListContainer shoppingJoinListContainer = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    banner = (BookingServicingChangeLodgingSuccessFragment.Banner) C46463b.m146338b(C46463b.m146339c(C64219d2.f256240a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64310f2.f256715a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    criteria = (BookingServicingChangeLodgingSuccessFragment.Criteria) C46463b.m146338b(C46463b.m146339c(C64358g2.f256909a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    successDisplayAnalytics = (BookingServicingChangeLodgingSuccessFragment.SuccessDisplayAnalytics) C46463b.m146338b(C46463b.m146339c(C64537k2.f257853a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64407h2.f257195a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    overlayTrigger = (BookingServicingChangeLodgingSuccessFragment.OverlayTrigger) C46463b.m146338b(C46463b.m146339c(C64454i2.f257435a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    shoppingJoinListContainer = (BookingServicingChangeLodgingSuccessFragment.ShoppingJoinListContainer) C46463b.m146338b(C46463b.m146339c(C64500j2.f257649a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new BookingServicingChangeLodgingSuccessFragment(banner, list, criteria, successDisplayAnalytics, strFromJson, strFromJson2, list2, overlayTrigger, shoppingJoinListContainer);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingChangeLodgingSuccessFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("banner");
        C46463b.m146338b(C46463b.m146339c(C64219d2.f256240a, true)).toJson(writer, customScalarAdapters, value.getBanner());
        writer.mo193593r0("cards");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64310f2.f256715a, true))).toJson(writer, customScalarAdapters, value.m199603b());
        writer.mo193593r0("criteria");
        C46463b.m146338b(C46463b.m146339c(C64358g2.f256909a, true)).toJson(writer, customScalarAdapters, value.getCriteria());
        writer.mo193593r0("successDisplayAnalytics");
        C46463b.m146338b(C46463b.m146339c(C64537k2.f257853a, true)).toJson(writer, customScalarAdapters, value.getSuccessDisplayAnalytics());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("subheading");
        c46496r0.toJson(writer, customScalarAdapters, value.getSubheading());
        writer.mo193593r0("overlayContent");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64407h2.f257195a, true))).toJson(writer, customScalarAdapters, value.m199606e());
        writer.mo193593r0("overlayTrigger");
        C46463b.m146338b(C46463b.m146339c(C64454i2.f257435a, true)).toJson(writer, customScalarAdapters, value.getOverlayTrigger());
        writer.mo193593r0("shoppingJoinListContainer");
        C46463b.m146338b(C46463b.m146339c(C64500j2.f257649a, true)).toJson(writer, customScalarAdapters, value.getShoppingJoinListContainer());
    }
}

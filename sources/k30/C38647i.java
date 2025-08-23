package k30;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j30.TravellerSearchQuery;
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

/* compiled from: TravellerSearchQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lk30/i;", "Lma/a;", "Lj30/b$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lj30/b$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lj30/b$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k30.i */
/* loaded from: classes15.dex */
public final class C38647i implements InterfaceC46460a<TravellerSearchQuery.TravellerSearch> {

    /* renamed from: a */
    @NotNull
    public static final C38647i f149474a = new C38647i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("content", Navigation.NAV_CUSTOMER_RECOMMENDATION, "callToAction", "theme", "noResultsMessage", Constants.HOTEL_FILTER_ACCESSIBILITY, "disclaimerText");

    /* renamed from: c */
    public static final int f149476c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TravellerSearchQuery.TravellerSearch fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TravellerSearchQuery.Content content = null;
        TravellerSearchQuery.Review review = null;
        TravellerSearchQuery.CallToAction callToAction = null;
        TravellerSearchQuery.Theme theme = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    content = (TravellerSearchQuery.Content) C46463b.m146338b(C46463b.m146339c(C38643e.f149462a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    review = (TravellerSearchQuery.Review) C46463b.m146338b(C46463b.m146339c(C38645g.f149468a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    callToAction = (TravellerSearchQuery.CallToAction) C46463b.m146338b(C46463b.m146339c(C38642d.f149459a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    theme = (TravellerSearchQuery.Theme) C46463b.m146338b(C46463b.m146339c(C38646h.f149471a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new TravellerSearchQuery.TravellerSearch(content, review, callToAction, theme, strFromJson, strFromJson2, strFromJson3);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TravellerSearchQuery.TravellerSearch value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("content");
        C46463b.m146338b(C46463b.m146339c(C38643e.f149462a, true)).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0(Navigation.NAV_CUSTOMER_RECOMMENDATION);
        C46463b.m146338b(C46463b.m146339c(C38645g.f149468a, true)).toJson(writer, customScalarAdapters, value.getReview());
        writer.mo193593r0("callToAction");
        C46463b.m146338b(C46463b.m146339c(C38642d.f149459a, true)).toJson(writer, customScalarAdapters, value.getCallToAction());
        writer.mo193593r0("theme");
        C46463b.m146338b(C46463b.m146339c(C38646h.f149471a, true)).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0("noResultsMessage");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getNoResultsMessage());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("disclaimerText");
        c46496r0.toJson(writer, customScalarAdapters, value.getDisclaimerText());
    }
}

package p819zq;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p819zq.NearbyAirportStandardMessagingCardFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: NearbyAirportStandardMessagingCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzq/o1;", "Lma/a;", "Lzq/j1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzq/j1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzq/j1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq.o1 */
/* loaded from: classes14.dex */
public final class C88226o1 implements InterfaceC46460a<NearbyAirportStandardMessagingCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C88226o1 f365056a = new C88226o1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "background", "graphic", "dismiss", GrowthMobileProviderImpl.MESSAGE, "impressionTracking", OTUXParamsKeys.OT_UX_BUTTONS);

    /* renamed from: c */
    public static final int f365058c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public NearbyAirportStandardMessagingCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        NearbyAirportStandardMessagingCardFragment.Graphic graphic = null;
        NearbyAirportStandardMessagingCardFragment.Dismiss dismiss = null;
        String strFromJson3 = null;
        NearbyAirportStandardMessagingCardFragment.ImpressionTracking impressionTracking = null;
        List list = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    graphic = (NearbyAirportStandardMessagingCardFragment.Graphic) C46463b.m146338b(C46463b.m146339c(C88220m1.f365038a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    dismiss = (NearbyAirportStandardMessagingCardFragment.Dismiss) C46463b.m146338b(C46463b.m146339c(C88216l1.f365026a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    impressionTracking = (NearbyAirportStandardMessagingCardFragment.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C88223n1.f365047a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C88212k1.f365008a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson3 != null) {
                        return new NearbyAirportStandardMessagingCardFragment(strFromJson, strFromJson2, graphic, dismiss, strFromJson3, impressionTracking, list);
                    }
                    C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull NearbyAirportStandardMessagingCardFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("background");
        c46496r0.toJson(writer, customScalarAdapters, value.getBackground());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C88220m1.f365038a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("dismiss");
        C46463b.m146338b(C46463b.m146339c(C88216l1.f365026a, true)).toJson(writer, customScalarAdapters, value.getDismiss());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C88223n1.f365047a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_BUTTONS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C88212k1.f365008a, true))).toJson(writer, customScalarAdapters, value.m277572b());
    }
}

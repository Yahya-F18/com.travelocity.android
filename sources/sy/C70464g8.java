package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.LodgingPrepareCheckoutAction;

/* compiled from: LodgingPrepareCheckoutActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/g8;", "Lma/a;", "Lsy/b8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/b8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/b8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.g8 */
/* loaded from: classes15.dex */
public final class C70464g8 implements InterfaceC46460a<LodgingPrepareCheckoutAction> {

    /* renamed from: a */
    @NotNull
    public static final C70464g8 f282258a = new C70464g8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("offerTokens", "checkoutOptions", "totalPrice", "analyticsList", "moreDetailsAnalyticsList", "analytics", "adaptExSuccessEvents");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingPrepareCheckoutAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List list2 = null;
        LodgingPrepareCheckoutAction.TotalPrice totalPrice = null;
        List list3 = null;
        List list4 = null;
        LodgingPrepareCheckoutAction.Analytics analytics = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70543i8.f282629a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70427f8.f282093a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    totalPrice = (LodgingPrepareCheckoutAction.TotalPrice) C46463b.m146338b(C46463b.m146339c(C70578j8.f282739a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70390e8.f281982a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70506h8.f282404a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    analytics = (LodgingPrepareCheckoutAction.Analytics) C46463b.m146338b(C46463b.m146339c(C70353d8.f281842a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C70316c8.f281663a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new LodgingPrepareCheckoutAction(list, list2, totalPrice, list3, list4, analytics, listFromJson);
                    }
                    C46471f.m146418a(reader, "adaptExSuccessEvents");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingPrepareCheckoutAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("offerTokens");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70543i8.f282629a, true))).toJson(writer, customScalarAdapters, value.m219289f());
        writer.mo193593r0("checkoutOptions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70427f8.f282093a, false, 1, null))).toJson(writer, customScalarAdapters, value.m219287d());
        writer.mo193593r0("totalPrice");
        C46463b.m146338b(C46463b.m146339c(C70578j8.f282739a, true)).toJson(writer, customScalarAdapters, value.getTotalPrice());
        writer.mo193593r0("analyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70390e8.f281982a, true))).toJson(writer, customScalarAdapters, value.m219286c());
        writer.mo193593r0("moreDetailsAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70506h8.f282404a, true))).toJson(writer, customScalarAdapters, value.m219288e());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C70353d8.f281842a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("adaptExSuccessEvents");
        C46463b.m146337a(C46463b.m146339c(C70316c8.f281663a, true)).toJson(writer, customScalarAdapters, value.m219284a());
    }
}

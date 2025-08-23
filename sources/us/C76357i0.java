package us;

import com.expedia.bookings.utils.Constants;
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
import us.HomePrepareCheckoutAction;

/* compiled from: HomePrepareCheckoutActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lus/i0;", "Lma/a;", "Lus/f0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lus/f0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lus/f0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: us.i0 */
/* loaded from: classes14.dex */
public final class C76357i0 implements InterfaceC46460a<HomePrepareCheckoutAction> {

    /* renamed from: a */
    @NotNull
    public static final C76357i0 f309726a = new C76357i0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "propertyNaturalKeys", "offerTokens", "checkoutOptions", "totalPrice");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public HomePrepareCheckoutAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        HomePrepareCheckoutAction.Analytics analytics = null;
        List listFromJson = null;
        List list = null;
        List list2 = null;
        HomePrepareCheckoutAction.TotalPrice totalPrice = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                analytics = (HomePrepareCheckoutAction.Analytics) C46463b.m146339c(C76349g0.f309705a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C76365k0.f309749a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76361j0.f309734a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76353h0.f309713a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                totalPrice = (HomePrepareCheckoutAction.TotalPrice) C46463b.m146338b(C46463b.m146339c(C76369l0.f309757a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new HomePrepareCheckoutAction(strFromJson, analytics, listFromJson, list, list2, totalPrice);
        }
        C46471f.m146418a(reader, "propertyNaturalKeys");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull HomePrepareCheckoutAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C76349g0.f309705a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("propertyNaturalKeys");
        C46463b.m146337a(C46463b.m146339c(C76365k0.f309749a, true)).toJson(writer, customScalarAdapters, value.m239203e());
        writer.mo193593r0("offerTokens");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76361j0.f309734a, true))).toJson(writer, customScalarAdapters, value.m239202d());
        writer.mo193593r0("checkoutOptions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76353h0.f309713a, true))).toJson(writer, customScalarAdapters, value.m239201c());
        writer.mo193593r0("totalPrice");
        C46463b.m146338b(C46463b.m146339c(C76369l0.f309757a, true)).toJson(writer, customScalarAdapters, value.getTotalPrice());
    }
}

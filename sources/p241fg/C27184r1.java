package p241fg;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eg.AndroidPackagesShoppingPathPrimersQuery;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidPackagesShoppingPathPrimersQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfg/r1;", "Lma/a;", "Leg/b$x0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Leg/b$x0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Leg/b$x0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fg.r1 */
/* loaded from: classes13.dex */
public final class C27184r1 implements InterfaceC46460a<AndroidPackagesShoppingPathPrimersQuery.Primers> {

    /* renamed from: a */
    @NotNull
    public static final C27184r1 f99549a = new C27184r1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("productContentPrimer", "crossSellPrimer", "pricingDetailsPrimer", "error", "state", "stepIndicatorPrimer", "checkoutButtonPrimer", "tripSaveItemPrimer");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidPackagesShoppingPathPrimersQuery.Primers fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidPackagesShoppingPathPrimersQuery.ProductContentPrimer productContentPrimer = null;
        AndroidPackagesShoppingPathPrimersQuery.CrossSellPrimer crossSellPrimer = null;
        AndroidPackagesShoppingPathPrimersQuery.PricingDetailsPrimer pricingDetailsPrimer = null;
        AndroidPackagesShoppingPathPrimersQuery.Error error = null;
        AndroidPackagesShoppingPathPrimersQuery.State state = null;
        AndroidPackagesShoppingPathPrimersQuery.StepIndicatorPrimer stepIndicatorPrimer = null;
        AndroidPackagesShoppingPathPrimersQuery.CheckoutButtonPrimer checkoutButtonPrimer = null;
        AndroidPackagesShoppingPathPrimersQuery.TripSaveItemPrimer tripSaveItemPrimer = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    productContentPrimer = (AndroidPackagesShoppingPathPrimersQuery.ProductContentPrimer) C46463b.m146338b(C46463b.m146340d(C27189s1.f99559a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    crossSellPrimer = (AndroidPackagesShoppingPathPrimersQuery.CrossSellPrimer) C46463b.m146338b(C46463b.m146340d(C27143j0.f99471a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    pricingDetailsPrimer = (AndroidPackagesShoppingPathPrimersQuery.PricingDetailsPrimer) C46463b.m146338b(C46463b.m146340d(C27164n1.f99512a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    error = (AndroidPackagesShoppingPathPrimersQuery.Error) C46463b.m146338b(C46463b.m146340d(C27168o0.f99519a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    state = (AndroidPackagesShoppingPathPrimersQuery.State) C46463b.m146338b(C46463b.m146340d(C27140i2.f99465a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    stepIndicatorPrimer = (AndroidPackagesShoppingPathPrimersQuery.StepIndicatorPrimer) C46463b.m146338b(C46463b.m146340d(C27145j2.f99475a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    checkoutButtonPrimer = (AndroidPackagesShoppingPathPrimersQuery.CheckoutButtonPrimer) C46463b.m146338b(C46463b.m146340d(C27118e0.f99421a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    tripSaveItemPrimer = (AndroidPackagesShoppingPathPrimersQuery.TripSaveItemPrimer) C46463b.m146338b(C46463b.m146340d(C27165n2.f99514a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new AndroidPackagesShoppingPathPrimersQuery.Primers(productContentPrimer, crossSellPrimer, pricingDetailsPrimer, error, state, stepIndicatorPrimer, checkoutButtonPrimer, tripSaveItemPrimer);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidPackagesShoppingPathPrimersQuery.Primers value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("productContentPrimer");
        C46463b.m146338b(C46463b.m146340d(C27189s1.f99559a, false, 1, null)).toJson(writer, customScalarAdapters, value.getProductContentPrimer());
        writer.mo193593r0("crossSellPrimer");
        C46463b.m146338b(C46463b.m146340d(C27143j0.f99471a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCrossSellPrimer());
        writer.mo193593r0("pricingDetailsPrimer");
        C46463b.m146338b(C46463b.m146340d(C27164n1.f99512a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPricingDetailsPrimer());
        writer.mo193593r0("error");
        C46463b.m146338b(C46463b.m146340d(C27168o0.f99519a, false, 1, null)).toJson(writer, customScalarAdapters, value.getError());
        writer.mo193593r0("state");
        C46463b.m146338b(C46463b.m146340d(C27140i2.f99465a, false, 1, null)).toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("stepIndicatorPrimer");
        C46463b.m146338b(C46463b.m146340d(C27145j2.f99475a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStepIndicatorPrimer());
        writer.mo193593r0("checkoutButtonPrimer");
        C46463b.m146338b(C46463b.m146340d(C27118e0.f99421a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCheckoutButtonPrimer());
        writer.mo193593r0("tripSaveItemPrimer");
        C46463b.m146338b(C46463b.m146340d(C27165n2.f99514a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTripSaveItemPrimer());
    }
}

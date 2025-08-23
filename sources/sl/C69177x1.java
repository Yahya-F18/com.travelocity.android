package sl;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p579rl.CarDetailQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CarDetailQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsl/x1;", "Lma/a;", "Lrl/a$y1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrl/a$y1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrl/a$y1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl.x1 */
/* loaded from: classes14.dex */
public final class C69177x1 implements InterfaceC46460a<CarDetailQuery.PriceSummary> {

    /* renamed from: a */
    @NotNull
    public static final C69177x1 f277331a = new C69177x1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("lead", "total", "strikeThroughFirst", "loyaltyPointsOption", "reference", "paymentInfo", "floatingCTAPriceDetailsAnalytics", "floatingCTAReserveButtonAnalytics", "discountBadge", "carPriceAdditionalInfo", "priceAdditionalInfo", Constants.HOTEL_FILTER_ACCESSIBILITY);

    /* renamed from: c */
    public static final int f277333c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDetailQuery.PriceSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        CarDetailQuery.Lead lead;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CarDetailQuery.Lead lead2 = null;
        CarDetailQuery.Total total = null;
        Boolean boolFromJson = null;
        CarDetailQuery.LoyaltyPointsOption loyaltyPointsOption = null;
        CarDetailQuery.Reference reference = null;
        CarDetailQuery.PaymentInfo paymentInfo = null;
        CarDetailQuery.FloatingCTAPriceDetailsAnalytics floatingCTAPriceDetailsAnalytics = null;
        CarDetailQuery.FloatingCTAReserveButtonAnalytics floatingCTAReserveButtonAnalytics = null;
        CarDetailQuery.DiscountBadge discountBadge = null;
        List list = null;
        List list2 = null;
        String strFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    lead2 = (CarDetailQuery.Lead) C46463b.m146338b(C46463b.m146339c(C69047c1.f276943a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    lead = lead2;
                    total = (CarDetailQuery.Total) C46463b.m146339c(C69136q2.f277208a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    lead = lead2;
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    lead = lead2;
                    loyaltyPointsOption = (CarDetailQuery.LoyaltyPointsOption) C46463b.m146338b(C46463b.m146340d(C69068f1.f277006a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    lead = lead2;
                    reference = (CarDetailQuery.Reference) C46463b.m146338b(C46463b.m146340d(C69189z1.f277365a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    lead = lead2;
                    paymentInfo = (CarDetailQuery.PaymentInfo) C46463b.m146338b(C46463b.m146340d(C69105l1.f277115a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    floatingCTAPriceDetailsAnalytics = (CarDetailQuery.FloatingCTAPriceDetailsAnalytics) C46463b.m146338b(C46463b.m146339c(C69092j0.f277076a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    floatingCTAReserveButtonAnalytics = (CarDetailQuery.FloatingCTAReserveButtonAnalytics) C46463b.m146338b(C46463b.m146339c(C69098k0.f277094a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    discountBadge = (CarDetailQuery.DiscountBadge) C46463b.m146338b(C46463b.m146339c(C69039b0.f276919a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69115n.f277145a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (total != null) {
                        return new CarDetailQuery.PriceSummary(lead2, total, boolFromJson, loyaltyPointsOption, reference, paymentInfo, floatingCTAPriceDetailsAnalytics, floatingCTAReserveButtonAnalytics, discountBadge, list, list2, strFromJson);
                    }
                    C46471f.m146418a(reader, "total");
                    throw new KotlinNothingValueException();
            }
            lead2 = lead;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDetailQuery.PriceSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("lead");
        C46463b.m146338b(C46463b.m146339c(C69047c1.f276943a, true)).toJson(writer, customScalarAdapters, value.getLead());
        writer.mo193593r0("total");
        C46463b.m146339c(C69136q2.f277208a, true).toJson(writer, customScalarAdapters, value.getTotal());
        writer.mo193593r0("strikeThroughFirst");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getStrikeThroughFirst());
        writer.mo193593r0("loyaltyPointsOption");
        C46463b.m146338b(C46463b.m146340d(C69068f1.f277006a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLoyaltyPointsOption());
        writer.mo193593r0("reference");
        C46463b.m146338b(C46463b.m146340d(C69189z1.f277365a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReference());
        writer.mo193593r0("paymentInfo");
        C46463b.m146338b(C46463b.m146340d(C69105l1.f277115a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPaymentInfo());
        writer.mo193593r0("floatingCTAPriceDetailsAnalytics");
        C46463b.m146338b(C46463b.m146339c(C69092j0.f277076a, true)).toJson(writer, customScalarAdapters, value.getFloatingCTAPriceDetailsAnalytics());
        writer.mo193593r0("floatingCTAReserveButtonAnalytics");
        C46463b.m146338b(C46463b.m146339c(C69098k0.f277094a, true)).toJson(writer, customScalarAdapters, value.getFloatingCTAReserveButtonAnalytics());
        writer.mo193593r0("discountBadge");
        C46463b.m146338b(C46463b.m146339c(C69039b0.f276919a, true)).toJson(writer, customScalarAdapters, value.getDiscountBadge());
        writer.mo193593r0("carPriceAdditionalInfo");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69115n.f277145a, true))).toJson(writer, customScalarAdapters, value.m205617b());
        writer.mo193593r0("priceAdditionalInfo");
        C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).toJson(writer, customScalarAdapters, value.m205624i());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
    }
}

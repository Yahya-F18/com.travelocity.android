package tl;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tl.OfferPriceSummary;

/* compiled from: OfferPriceSummaryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/i9;", "Lma/a;", "Ltl/c9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/c9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/c9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.i9 */
/* loaded from: classes14.dex */
public final class C73011i9 implements InterfaceC46460a<OfferPriceSummary> {

    /* renamed from: a */
    @NotNull
    public static final C73011i9 f294714a = new C73011i9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("discountBadge", "lead", "total", "strikeThroughFirst", "loyaltyPointsOption", Constants.HOTEL_FILTER_ACCESSIBILITY, "paymentInfo", "carPriceAdditionalInfo", "priceAdditionalInfo", "reference");

    /* renamed from: c */
    public static final int f294716c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public OfferPriceSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        OfferPriceSummary.DiscountBadge discountBadge = null;
        OfferPriceSummary.Lead lead = null;
        OfferPriceSummary.Total total = null;
        Boolean boolFromJson = null;
        OfferPriceSummary.LoyaltyPointsOption loyaltyPointsOption = null;
        String strFromJson = null;
        OfferPriceSummary.PaymentInfo paymentInfo = null;
        List list = null;
        List list2 = null;
        OfferPriceSummary.Reference reference = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    discountBadge = (OfferPriceSummary.DiscountBadge) C46463b.m146338b(C46463b.m146339c(C72963e9.f294530a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    lead = (OfferPriceSummary.Lead) C46463b.m146338b(C46463b.m146339c(C72987g9.f294631a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    total = (OfferPriceSummary.Total) C46463b.m146339c(C73059m9.f294903a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    loyaltyPointsOption = (OfferPriceSummary.LoyaltyPointsOption) C46463b.m146338b(C46463b.m146340d(C72999h9.f294667a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    paymentInfo = (OfferPriceSummary.PaymentInfo) C46463b.m146338b(C46463b.m146340d(C73023j9.f294757a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72951d9.f294485a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    reference = (OfferPriceSummary.Reference) C46463b.m146338b(C46463b.m146340d(C73047l9.f294837a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (total != null) {
                        return new OfferPriceSummary(discountBadge, lead, total, boolFromJson, loyaltyPointsOption, strFromJson, paymentInfo, list, list2, reference);
                    }
                    C46471f.m146418a(reader, "total");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull OfferPriceSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("discountBadge");
        C46463b.m146338b(C46463b.m146339c(C72963e9.f294530a, true)).toJson(writer, customScalarAdapters, value.getDiscountBadge());
        writer.mo193593r0("lead");
        C46463b.m146338b(C46463b.m146339c(C72987g9.f294631a, true)).toJson(writer, customScalarAdapters, value.getLead());
        writer.mo193593r0("total");
        C46463b.m146339c(C73059m9.f294903a, true).toJson(writer, customScalarAdapters, value.getTotal());
        writer.mo193593r0("strikeThroughFirst");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getStrikeThroughFirst());
        writer.mo193593r0("loyaltyPointsOption");
        C46463b.m146338b(C46463b.m146340d(C72999h9.f294667a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLoyaltyPointsOption());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("paymentInfo");
        C46463b.m146338b(C46463b.m146340d(C73023j9.f294757a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPaymentInfo());
        writer.mo193593r0("carPriceAdditionalInfo");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72951d9.f294485a, true))).toJson(writer, customScalarAdapters, value.m229707b());
        writer.mo193593r0("priceAdditionalInfo");
        C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).toJson(writer, customScalarAdapters, value.m229712g());
        writer.mo193593r0("reference");
        C46463b.m146338b(C46463b.m146340d(C73047l9.f294837a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReference());
    }
}

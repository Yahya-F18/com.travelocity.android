package p714wr;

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
import p714wr.FlightsStandardOffer;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsStandardOfferImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/fg;", "Lma/a;", "Lwr/cf$a0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/cf$a0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/cf$a0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.fg */
/* loaded from: classes14.dex */
public final class C80378fg implements InterfaceC46460a<FlightsStandardOffer.PricingInformation> {

    /* renamed from: a */
    @NotNull
    public static final C80378fg f332409a = new C80378fg();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("mainPrice", "subPrice", "loyaltyEarnMessage", "tripType", "priceLockup", "subText", "subTexts");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsStandardOffer.PricingInformation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsStandardOffer.MainPrice mainPrice = null;
        FlightsStandardOffer.SubPrice subPrice = null;
        FlightsStandardOffer.LoyaltyEarnMessage loyaltyEarnMessage = null;
        String strFromJson = null;
        FlightsStandardOffer.PriceLockup priceLockup = null;
        List list = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    mainPrice = (FlightsStandardOffer.MainPrice) C46463b.m146340d(C80712vf.f333593a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    subPrice = (FlightsStandardOffer.SubPrice) C46463b.m146338b(C46463b.m146340d(C80461jg.f332675a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    loyaltyEarnMessage = (FlightsStandardOffer.LoyaltyEarnMessage) C46463b.m146338b(C46463b.m146340d(C80691uf.f333527a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    priceLockup = (FlightsStandardOffer.PriceLockup) C46463b.m146339c(C80357eg.f332332a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80482kg.f332763a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (mainPrice == null) {
                        C46471f.m146418a(reader, "mainPrice");
                        throw new KotlinNothingValueException();
                    }
                    if (priceLockup != null) {
                        return new FlightsStandardOffer.PricingInformation(mainPrice, subPrice, loyaltyEarnMessage, strFromJson, priceLockup, list, list2);
                    }
                    C46471f.m146418a(reader, "priceLockup");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsStandardOffer.PricingInformation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("mainPrice");
        C46463b.m146340d(C80712vf.f333593a, false, 1, null).toJson(writer, customScalarAdapters, value.getMainPrice());
        writer.mo193593r0("subPrice");
        C46463b.m146338b(C46463b.m146340d(C80461jg.f332675a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSubPrice());
        writer.mo193593r0("loyaltyEarnMessage");
        C46463b.m146338b(C46463b.m146340d(C80691uf.f333527a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLoyaltyEarnMessage());
        writer.mo193593r0("tripType");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getTripType());
        writer.mo193593r0("priceLockup");
        C46463b.m146339c(C80357eg.f332332a, true).toJson(writer, customScalarAdapters, value.getPriceLockup());
        writer.mo193593r0("subText");
        C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).toJson(writer, customScalarAdapters, value.m253866e());
        writer.mo193593r0("subTexts");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80482kg.f332763a, true))).toJson(writer, customScalarAdapters, value.m253867f());
    }
}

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
import p714wr.PricingInformation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PricingInformationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/ej;", "Lma/a;", "Lwr/zi;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/zi;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/zi;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.ej */
/* loaded from: classes14.dex */
public final class C80360ej implements InterfaceC46460a<PricingInformation> {

    /* renamed from: a */
    @NotNull
    public static final C80360ej f332344a = new C80360ej();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("mainPrice", "subPrice", "loyaltyEarnMessage", "tripType", "priceLockup", "subTexts", "subText");

    /* renamed from: c */
    public static final int f332346c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PricingInformation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PricingInformation.MainPrice mainPrice = null;
        PricingInformation.SubPrice subPrice = null;
        PricingInformation.LoyaltyEarnMessage loyaltyEarnMessage = null;
        String strFromJson = null;
        PricingInformation.PriceLockup priceLockup = null;
        List list = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    mainPrice = (PricingInformation.MainPrice) C46463b.m146340d(C80297bj.f332013a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    subPrice = (PricingInformation.SubPrice) C46463b.m146338b(C46463b.m146340d(C80381fj.f332416a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    loyaltyEarnMessage = (PricingInformation.LoyaltyEarnMessage) C46463b.m146338b(C46463b.m146340d(C80276aj.f331924a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    priceLockup = (PricingInformation.PriceLockup) C46463b.m146339c(C80339dj.f332227a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80402gj.f332503a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (mainPrice == null) {
                        C46471f.m146418a(reader, "mainPrice");
                        throw new KotlinNothingValueException();
                    }
                    if (priceLockup != null) {
                        return new PricingInformation(mainPrice, subPrice, loyaltyEarnMessage, strFromJson, priceLockup, list, list2);
                    }
                    C46471f.m146418a(reader, "priceLockup");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PricingInformation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("mainPrice");
        C46463b.m146340d(C80297bj.f332013a, false, 1, null).toJson(writer, customScalarAdapters, value.getMainPrice());
        writer.mo193593r0("subPrice");
        C46463b.m146338b(C46463b.m146340d(C80381fj.f332416a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSubPrice());
        writer.mo193593r0("loyaltyEarnMessage");
        C46463b.m146338b(C46463b.m146340d(C80276aj.f331924a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLoyaltyEarnMessage());
        writer.mo193593r0("tripType");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getTripType());
        writer.mo193593r0("priceLockup");
        C46463b.m146339c(C80339dj.f332227a, true).toJson(writer, customScalarAdapters, value.getPriceLockup());
        writer.mo193593r0("subTexts");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80402gj.f332503a, true))).toJson(writer, customScalarAdapters, value.m255664f());
        writer.mo193593r0("subText");
        C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).toJson(writer, customScalarAdapters, value.m255663e());
    }
}

package sy;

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
import sy.PriceInsightCard;

/* compiled from: PriceInsightCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/zc;", "Lma/a;", "Lsy/sc;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/sc;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/sc;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.zc */
/* loaded from: classes15.dex */
public final class C71174zc implements InterfaceC46460a<PriceInsightCard> {

    /* renamed from: a */
    @NotNull
    public static final C71174zc f285200a = new C71174zc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("expando", "footer", "rangeIndicator", "priceInsightTrackingView");

    /* renamed from: c */
    public static final int f285202c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PriceInsightCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PriceInsightCard.Expando expando = null;
        PriceInsightCard.Footer footer = null;
        PriceInsightCard.RangeIndicator rangeIndicator = null;
        PriceInsightCard.PriceInsightTrackingView priceInsightTrackingView = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                expando = (PriceInsightCard.Expando) C46463b.m146339c(C70989uc.f284577a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                footer = (PriceInsightCard.Footer) C46463b.m146338b(C46463b.m146339c(C71026vc.f284723a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                rangeIndicator = (PriceInsightCard.RangeIndicator) C46463b.m146340d(C70285bd.f281560a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                priceInsightTrackingView = (PriceInsightCard.PriceInsightTrackingView) C46463b.m146338b(C46463b.m146339c(C70247ad.f281408a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (expando == null) {
            C46471f.m146418a(reader, "expando");
            throw new KotlinNothingValueException();
        }
        if (rangeIndicator != null) {
            return new PriceInsightCard(expando, footer, rangeIndicator, priceInsightTrackingView);
        }
        C46471f.m146418a(reader, "rangeIndicator");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PriceInsightCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("expando");
        C46463b.m146339c(C70989uc.f284577a, true).toJson(writer, customScalarAdapters, value.getExpando());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146339c(C71026vc.f284723a, true)).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("rangeIndicator");
        C46463b.m146340d(C70285bd.f281560a, false, 1, null).toJson(writer, customScalarAdapters, value.getRangeIndicator());
        writer.mo193593r0("priceInsightTrackingView");
        C46463b.m146338b(C46463b.m146339c(C70247ad.f281408a, true)).toJson(writer, customScalarAdapters, value.getPriceInsightTrackingView());
    }
}

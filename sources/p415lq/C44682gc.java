package p415lq;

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
import p415lq.FlightsPMPJourneyFareFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsPMPJourneyFareFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/gc;", "Lma/a;", "Llq/fc;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/fc;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/fc;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.gc */
/* loaded from: classes14.dex */
public final class C44682gc implements InterfaceC46460a<FlightsPMPJourneyFareFragment> {

    /* renamed from: a */
    @NotNull
    public static final C44682gc f179534a = new C44682gc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("priceMatchPromiseToggleCard", "priceDisplay", "priceLockupWithPMP", "selectFareActionWithPMP");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsPMPJourneyFareFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsPMPJourneyFareFragment.PriceMatchPromiseToggleCard priceMatchPromiseToggleCard = null;
        FlightsPMPJourneyFareFragment.PriceDisplay priceDisplay = null;
        FlightsPMPJourneyFareFragment.PriceLockupWithPMP priceLockupWithPMP = null;
        FlightsPMPJourneyFareFragment.SelectFareActionWithPMP selectFareActionWithPMP = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                priceMatchPromiseToggleCard = (FlightsPMPJourneyFareFragment.PriceMatchPromiseToggleCard) C46463b.m146338b(C46463b.m146339c(C44741jc.f179769a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                priceDisplay = (FlightsPMPJourneyFareFragment.PriceDisplay) C46463b.m146338b(C46463b.m146339c(C44702hc.f179588a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                priceLockupWithPMP = (FlightsPMPJourneyFareFragment.PriceLockupWithPMP) C46463b.m146339c(C44722ic.f179712a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                selectFareActionWithPMP = (FlightsPMPJourneyFareFragment.SelectFareActionWithPMP) C46463b.m146339c(C44761kc.f179842a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (priceLockupWithPMP == null) {
            C46471f.m146418a(reader, "priceLockupWithPMP");
            throw new KotlinNothingValueException();
        }
        if (selectFareActionWithPMP != null) {
            return new FlightsPMPJourneyFareFragment(priceMatchPromiseToggleCard, priceDisplay, priceLockupWithPMP, selectFareActionWithPMP);
        }
        C46471f.m146418a(reader, "selectFareActionWithPMP");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsPMPJourneyFareFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("priceMatchPromiseToggleCard");
        C46463b.m146338b(C46463b.m146339c(C44741jc.f179769a, true)).toJson(writer, customScalarAdapters, value.getPriceMatchPromiseToggleCard());
        writer.mo193593r0("priceDisplay");
        C46463b.m146338b(C46463b.m146339c(C44702hc.f179588a, true)).toJson(writer, customScalarAdapters, value.getPriceDisplay());
        writer.mo193593r0("priceLockupWithPMP");
        C46463b.m146339c(C44722ic.f179712a, true).toJson(writer, customScalarAdapters, value.getPriceLockupWithPMP());
        writer.mo193593r0("selectFareActionWithPMP");
        C46463b.m146339c(C44761kc.f179842a, true).toJson(writer, customScalarAdapters, value.getSelectFareActionWithPMP());
    }
}

package p650uq;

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
import p650uq.FlightsOneClickFareUpgradeLoadedFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsOneClickFareUpgradeLoadedFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Luq/m0;", "Lma/a;", "Luq/i0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luq/i0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luq/i0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq.m0 */
/* loaded from: classes14.dex */
public final class C76171m0 implements InterfaceC46460a<FlightsOneClickFareUpgradeLoadedFragment> {

    /* renamed from: a */
    @NotNull
    public static final C76171m0 f308914a = new C76171m0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("oneClickFareUpgradeCard", "oneClickFareUpgrade", "actionToast", "scrollIndex", "flightsMaximumAmenitiesCount", "lastSelectedOfferTokensInformation", "headerSectionForSplit");

    /* renamed from: c */
    public static final int f308916c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsOneClickFareUpgradeLoadedFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        List list = null;
        FlightsOneClickFareUpgradeLoadedFragment.OneClickFareUpgrade oneClickFareUpgrade = null;
        FlightsOneClickFareUpgradeLoadedFragment.ActionToast actionToast = null;
        FlightsOneClickFareUpgradeLoadedFragment.FlightsMaximumAmenitiesCount flightsMaximumAmenitiesCount = null;
        FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation = null;
        FlightsOneClickFareUpgradeLoadedFragment.HeaderSectionForSplit headerSectionForSplit = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    num = numFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76183q0.f308950a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    num = numFromJson;
                    oneClickFareUpgrade = (FlightsOneClickFareUpgradeLoadedFragment.OneClickFareUpgrade) C46463b.m146338b(C46463b.m146339c(C76180p0.f308941a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    num = numFromJson;
                    actionToast = (FlightsOneClickFareUpgradeLoadedFragment.ActionToast) C46463b.m146338b(C46463b.m146340d(C76162j0.f308880a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 4:
                    num = numFromJson;
                    flightsMaximumAmenitiesCount = (FlightsOneClickFareUpgradeLoadedFragment.FlightsMaximumAmenitiesCount) C46463b.m146338b(C46463b.m146339c(C76168l0.f308898a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    num = numFromJson;
                    lastSelectedOfferTokensInformation = (FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation) C46463b.m146338b(C46463b.m146340d(C76177o0.f308932a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    num = numFromJson;
                    headerSectionForSplit = (FlightsOneClickFareUpgradeLoadedFragment.HeaderSectionForSplit) C46463b.m146338b(C46463b.m146339c(C76174n0.f308923a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Integer num2 = numFromJson;
                    if (num2 != null) {
                        return new FlightsOneClickFareUpgradeLoadedFragment(list, oneClickFareUpgrade, actionToast, num2.intValue(), flightsMaximumAmenitiesCount, lastSelectedOfferTokensInformation, headerSectionForSplit);
                    }
                    C46471f.m146418a(reader, "scrollIndex");
                    throw new KotlinNothingValueException();
            }
            numFromJson = num;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsOneClickFareUpgradeLoadedFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("oneClickFareUpgradeCard");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76183q0.f308950a, true))).toJson(writer, customScalarAdapters, value.m238565f());
        writer.mo193593r0("oneClickFareUpgrade");
        C46463b.m146338b(C46463b.m146339c(C76180p0.f308941a, true)).toJson(writer, customScalarAdapters, value.getOneClickFareUpgrade());
        writer.mo193593r0("actionToast");
        C46463b.m146338b(C46463b.m146340d(C76162j0.f308880a, false, 1, null)).toJson(writer, customScalarAdapters, value.getActionToast());
        writer.mo193593r0("scrollIndex");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getScrollIndex()));
        writer.mo193593r0("flightsMaximumAmenitiesCount");
        C46463b.m146338b(C46463b.m146339c(C76168l0.f308898a, true)).toJson(writer, customScalarAdapters, value.getFlightsMaximumAmenitiesCount());
        writer.mo193593r0("lastSelectedOfferTokensInformation");
        C46463b.m146338b(C46463b.m146340d(C76177o0.f308932a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLastSelectedOfferTokensInformation());
        writer.mo193593r0("headerSectionForSplit");
        C46463b.m146338b(C46463b.m146339c(C76174n0.f308923a, true)).toJson(writer, customScalarAdapters, value.getHeaderSectionForSplit());
    }
}

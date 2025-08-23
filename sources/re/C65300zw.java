package re;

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
import re.FlightsStandardFareSelectedJourneyDetailsFragment;

/* compiled from: FlightsStandardFareSelectedJourneyDetailsFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/zw;", "Lma/a;", "Lre/sw;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/sw;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/sw;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.zw */
/* loaded from: classes13.dex */
public final class C65300zw implements InterfaceC46460a<FlightsStandardFareSelectedJourneyDetailsFragment> {

    /* renamed from: a */
    @NotNull
    public static final C65300zw f261620a = new C65300zw();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("changeFlight", "changeFare", "changeFlightDialog", "onViewedAnalyticsList", "journeyHighlights", "badges", "upsellFareUpdatedMessage");

    /* renamed from: c */
    public static final int f261622c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsStandardFareSelectedJourneyDetailsFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsStandardFareSelectedJourneyDetailsFragment.ChangeFlight changeFlight = null;
        FlightsStandardFareSelectedJourneyDetailsFragment.ChangeFare changeFare = null;
        FlightsStandardFareSelectedJourneyDetailsFragment.ChangeFlightDialog changeFlightDialog = null;
        List list = null;
        List listFromJson = null;
        List list2 = null;
        FlightsStandardFareSelectedJourneyDetailsFragment.UpsellFareUpdatedMessage upsellFareUpdatedMessage = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    changeFlight = (FlightsStandardFareSelectedJourneyDetailsFragment.ChangeFlight) C46463b.m146339c(C65153ww.f260924a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    changeFare = (FlightsStandardFareSelectedJourneyDetailsFragment.ChangeFare) C46463b.m146338b(C46463b.m146339c(C65107vw.f260678a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    changeFlightDialog = (FlightsStandardFareSelectedJourneyDetailsFragment.ChangeFlightDialog) C46463b.m146338b(C46463b.m146340d(C65194xw.f261097a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C64213cx.f256216a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C64114ax.f255726a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C65059uw.f260434a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    upsellFareUpdatedMessage = (FlightsStandardFareSelectedJourneyDetailsFragment.UpsellFareUpdatedMessage) C46463b.m146338b(C46463b.m146339c(C64304ex.f256691a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (changeFlight == null) {
                        C46471f.m146418a(reader, "changeFlight");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new FlightsStandardFareSelectedJourneyDetailsFragment(changeFlight, changeFare, changeFlightDialog, list, listFromJson, list2, upsellFareUpdatedMessage);
                    }
                    C46471f.m146418a(reader, "journeyHighlights");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsStandardFareSelectedJourneyDetailsFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("changeFlight");
        C46463b.m146339c(C65153ww.f260924a, true).toJson(writer, customScalarAdapters, value.getChangeFlight());
        writer.mo193593r0("changeFare");
        C46463b.m146338b(C46463b.m146339c(C65107vw.f260678a, true)).toJson(writer, customScalarAdapters, value.getChangeFare());
        writer.mo193593r0("changeFlightDialog");
        C46463b.m146338b(C46463b.m146340d(C65194xw.f261097a, false, 1, null)).toJson(writer, customScalarAdapters, value.getChangeFlightDialog());
        writer.mo193593r0("onViewedAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C64213cx.f256216a, false, 1, null))).toJson(writer, customScalarAdapters, value.m202907f());
        writer.mo193593r0("journeyHighlights");
        C46463b.m146337a(C46463b.m146339c(C64114ax.f255726a, true)).toJson(writer, customScalarAdapters, value.m202906e());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C65059uw.f260434a, true))).toJson(writer, customScalarAdapters, value.m202902a());
        writer.mo193593r0("upsellFareUpdatedMessage");
        C46463b.m146338b(C46463b.m146339c(C64304ex.f256691a, true)).toJson(writer, customScalarAdapters, value.getUpsellFareUpdatedMessage());
    }
}

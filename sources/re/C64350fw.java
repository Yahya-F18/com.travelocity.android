package re;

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
import re.FlightsJourneyHeadersFragment;

/* compiled from: FlightsJourneyHeadersFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/fw;", "Lma/a;", "Lre/bw;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/bw;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/bw;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.fw */
/* loaded from: classes13.dex */
public final class C64350fw implements InterfaceC46460a<FlightsJourneyHeadersFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64350fw f256871a = new C64350fw();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("flightsJourneySubheading", "heading", "flightsJourneySubheadingMark", "journeyTimeAndStopsSubheading", "journeyDurationAndStopsSubheading");

    /* renamed from: c */
    public static final int f256873c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneyHeadersFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        FlightsJourneyHeadersFragment.FlightsJourneySubheadingMark flightsJourneySubheadingMark = null;
        FlightsJourneyHeadersFragment.JourneyTimeAndStopsSubheading journeyTimeAndStopsSubheading = null;
        FlightsJourneyHeadersFragment.JourneyDurationAndStopsSubheading journeyDurationAndStopsSubheading = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                flightsJourneySubheadingMark = (FlightsJourneyHeadersFragment.FlightsJourneySubheadingMark) C46463b.m146338b(C46463b.m146340d(C64396gw.f257140a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                journeyTimeAndStopsSubheading = (FlightsJourneyHeadersFragment.JourneyTimeAndStopsSubheading) C46463b.m146340d(C64491iw.f257615a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                journeyDurationAndStopsSubheading = (FlightsJourneyHeadersFragment.JourneyDurationAndStopsSubheading) C46463b.m146338b(C46463b.m146340d(C64447hw.f257401a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "flightsJourneySubheading");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (journeyTimeAndStopsSubheading != null) {
            return new FlightsJourneyHeadersFragment(strFromJson, strFromJson2, flightsJourneySubheadingMark, journeyTimeAndStopsSubheading, journeyDurationAndStopsSubheading);
        }
        C46471f.m146418a(reader, "journeyTimeAndStopsSubheading");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneyHeadersFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("flightsJourneySubheading");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getFlightsJourneySubheading());
        writer.mo193593r0("heading");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("flightsJourneySubheadingMark");
        C46463b.m146338b(C46463b.m146340d(C64396gw.f257140a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFlightsJourneySubheadingMark());
        writer.mo193593r0("journeyTimeAndStopsSubheading");
        C46463b.m146340d(C64491iw.f257615a, false, 1, null).toJson(writer, customScalarAdapters, value.getJourneyTimeAndStopsSubheading());
        writer.mo193593r0("journeyDurationAndStopsSubheading");
        C46463b.m146338b(C46463b.m146340d(C64447hw.f257401a, false, 1, null)).toJson(writer, customScalarAdapters, value.getJourneyDurationAndStopsSubheading());
    }
}

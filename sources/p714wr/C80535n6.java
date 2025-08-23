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
import p714wr.FlightsDetailsAndFaresPresentation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailsAndFaresPresentationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/n6;", "Lma/a;", "Lwr/k6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/k6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/k6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.n6 */
/* loaded from: classes14.dex */
public final class C80535n6 implements InterfaceC46460a<FlightsDetailsAndFaresPresentation> {

    /* renamed from: a */
    @NotNull
    public static final C80535n6 f332974a = new C80535n6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("flightsDetailsAndFares", "flightsFaresWrapper", "footer", "trigger", "preloadedInfo", "airlineTabs", "sideSheetInformationText");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsDetailsAndFaresPresentation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares flightsDetailsAndFares = null;
        FlightsDetailsAndFaresPresentation.FlightsFaresWrapper flightsFaresWrapper = null;
        FlightsDetailsAndFaresPresentation.Footer footer = null;
        FlightsDetailsAndFaresPresentation.Trigger trigger = null;
        FlightsDetailsAndFaresPresentation.PreloadedInfo preloadedInfo = null;
        FlightsDetailsAndFaresPresentation.AirlineTabs airlineTabs = null;
        FlightsDetailsAndFaresPresentation.SideSheetInformationText sideSheetInformationText = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    flightsDetailsAndFares = (FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares) C46463b.m146339c(C80514m6.f332908a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    flightsFaresWrapper = (FlightsDetailsAndFaresPresentation.FlightsFaresWrapper) C46463b.m146339c(C80556o6.f333031a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    footer = (FlightsDetailsAndFaresPresentation.Footer) C46463b.m146338b(C46463b.m146339c(C80577p6.f333106a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    trigger = (FlightsDetailsAndFaresPresentation.Trigger) C46463b.m146339c(C80682u6.f333492a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    preloadedInfo = (FlightsDetailsAndFaresPresentation.PreloadedInfo) C46463b.m146338b(C46463b.m146340d(C80619r6.f333237a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    airlineTabs = (FlightsDetailsAndFaresPresentation.AirlineTabs) C46463b.m146338b(C46463b.m146339c(C80493l6.f332812a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    sideSheetInformationText = (FlightsDetailsAndFaresPresentation.SideSheetInformationText) C46463b.m146338b(C46463b.m146339c(C80640s6.f333312a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (flightsDetailsAndFares == null) {
                        C46471f.m146418a(reader, "flightsDetailsAndFares");
                        throw new KotlinNothingValueException();
                    }
                    if (flightsFaresWrapper == null) {
                        C46471f.m146418a(reader, "flightsFaresWrapper");
                        throw new KotlinNothingValueException();
                    }
                    if (trigger != null) {
                        return new FlightsDetailsAndFaresPresentation(flightsDetailsAndFares, flightsFaresWrapper, footer, trigger, preloadedInfo, airlineTabs, sideSheetInformationText);
                    }
                    C46471f.m146418a(reader, "trigger");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsDetailsAndFaresPresentation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("flightsDetailsAndFares");
        C46463b.m146339c(C80514m6.f332908a, true).toJson(writer, customScalarAdapters, value.getFlightsDetailsAndFares());
        writer.mo193593r0("flightsFaresWrapper");
        C46463b.m146339c(C80556o6.f333031a, true).toJson(writer, customScalarAdapters, value.getFlightsFaresWrapper());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146339c(C80577p6.f333106a, true)).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("trigger");
        C46463b.m146339c(C80682u6.f333492a, true).toJson(writer, customScalarAdapters, value.getTrigger());
        writer.mo193593r0("preloadedInfo");
        C46463b.m146338b(C46463b.m146340d(C80619r6.f333237a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPreloadedInfo());
        writer.mo193593r0("airlineTabs");
        C46463b.m146338b(C46463b.m146339c(C80493l6.f332812a, true)).toJson(writer, customScalarAdapters, value.getAirlineTabs());
        writer.mo193593r0("sideSheetInformationText");
        C46463b.m146338b(C46463b.m146339c(C80640s6.f333312a, true)).toJson(writer, customScalarAdapters, value.getSideSheetInformationText());
    }
}

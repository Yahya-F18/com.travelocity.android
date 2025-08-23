package p415lq;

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
import p415lq.FlightsJourneyHeaders;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsJourneyHeadersImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/v9;", "Lma/a;", "Llq/u9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/u9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/u9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.v9 */
/* loaded from: classes14.dex */
public final class C44970v9 implements InterfaceC46460a<FlightsJourneyHeaders> {

    /* renamed from: a */
    @NotNull
    public static final C44970v9 f180720a = new C44970v9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "heading", "flightsJourneySubheading", "headingAccessibilityMessage", "flightsJourneySubheadingImage", "flightsJourneySubheadingMark", "journeyDurationAndStopsSubheading");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneyHeaders fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        FlightsJourneyHeaders.FlightsJourneySubheadingImage flightsJourneySubheadingImage = null;
        FlightsJourneyHeaders.FlightsJourneySubheadingMark flightsJourneySubheadingMark = null;
        FlightsJourneyHeaders.JourneyDurationAndStopsSubheading journeyDurationAndStopsSubheading = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    flightsJourneySubheadingImage = (FlightsJourneyHeaders.FlightsJourneySubheadingImage) C46463b.m146338b(C46463b.m146340d(C44989w9.f180761a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    flightsJourneySubheadingMark = (FlightsJourneyHeaders.FlightsJourneySubheadingMark) C46463b.m146338b(C46463b.m146340d(C45008x9.f180830a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    journeyDurationAndStopsSubheading = (FlightsJourneyHeaders.JourneyDurationAndStopsSubheading) C46463b.m146338b(C46463b.m146340d(C45027y9.f180877a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new FlightsJourneyHeaders(strFromJson, strFromJson2, strFromJson3, strFromJson4, flightsJourneySubheadingImage, flightsJourneySubheadingMark, journeyDurationAndStopsSubheading);
                    }
                    C46471f.m146418a(reader, "flightsJourneySubheading");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneyHeaders value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("heading");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("flightsJourneySubheading");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getFlightsJourneySubheading());
        writer.mo193593r0("headingAccessibilityMessage");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHeadingAccessibilityMessage());
        writer.mo193593r0("flightsJourneySubheadingImage");
        C46463b.m146338b(C46463b.m146340d(C44989w9.f180761a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFlightsJourneySubheadingImage());
        writer.mo193593r0("flightsJourneySubheadingMark");
        C46463b.m146338b(C46463b.m146340d(C45008x9.f180830a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFlightsJourneySubheadingMark());
        writer.mo193593r0("journeyDurationAndStopsSubheading");
        C46463b.m146338b(C46463b.m146340d(C45027y9.f180877a, false, 1, null)).toJson(writer, customScalarAdapters, value.getJourneyDurationAndStopsSubheading());
    }
}

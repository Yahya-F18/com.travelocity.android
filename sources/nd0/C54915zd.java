package nd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.FlightsJourneyCriteriaInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsJourneyCriteriaInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/zd;", "Lma/a;", "Lmd0/j51;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/j51;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/j51;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.zd */
/* loaded from: classes17.dex */
public final class C54915zd implements InterfaceC46460a<FlightsJourneyCriteriaInput> {

    /* renamed from: a */
    @NotNull
    public static final C54915zd f217315a = new C54915zd();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneyCriteriaInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneyCriteriaInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m151980a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("arrivalDate");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54835x7.f217235a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151980a());
        }
        writer.mo193593r0("departureDate");
        C46463b.m146340d(C54835x7.f217235a, false, 1, null).toJson(writer, customScalarAdapters, value.getDepartureDate());
        writer.mo193593r0("destination");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDestination());
        if (value.m151983d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("destinationAirportLocationType");
            C46463b.m146341e(C46463b.m146338b(C54459n1.f216859a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151983d());
        }
        if (value.m151984e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsCabinClass");
            C46463b.m146341e(C46463b.m146338b(C54031bd.f216419a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151984e());
        }
        writer.mo193593r0("origin");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getOrigin());
        if (value.m151986g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("originAirportLocationType");
            C46463b.m146341e(C46463b.m146338b(C54459n1.f216859a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m151986g());
        }
    }
}

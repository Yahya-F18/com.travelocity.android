package nd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.FlightsDetailAncillaryUpdateCriteriaInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailAncillaryUpdateCriteriaInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/kd;", "Lma/a;", "Lmd0/u21;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/u21;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/u21;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.kd */
/* loaded from: classes17.dex */
public final class C54360kd implements InterfaceC46460a<FlightsDetailAncillaryUpdateCriteriaInput> {

    /* renamed from: a */
    @NotNull
    public static final C54360kd f216757a = new C54360kd();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsDetailAncillaryUpdateCriteriaInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsDetailAncillaryUpdateCriteriaInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("airAncillaryDetails");
        C46463b.m146337a(C46463b.m146340d(C54618rc.f217018a, false, 1, null)).toJson(writer, customScalarAdapters, value.m158903a());
        if (value.m158904b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("ancillaryJourneySelections");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54644s1.f217044a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158904b());
        }
        if (value.m158905c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("ancillaryShoppingPath");
            C46463b.m146341e(C46463b.m146338b(C54681t1.f217081a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158905c());
        }
        if (value.m158906d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("ancillaryType");
            C46463b.m146341e(C46463b.m146338b(C54840xc.f217240a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158906d());
        }
        if (value.m158907e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightAncillaryJourneySelections");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C53993ac.f216380a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158907e());
        }
        if (value.m158908f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsDetailComponentsCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54397ld.f216795a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m158908f());
        }
        writer.mo193593r0("journeyContinuationId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getJourneyContinuationId());
        writer.mo193593r0("journeyIdentifier");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getJourneyIdentifier());
    }
}

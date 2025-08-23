package nd0;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.FlightsDetailComponentsCriteriaInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailComponentsCriteriaInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/ld;", "Lma/a;", "Lmd0/v21;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/v21;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/v21;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.ld */
/* loaded from: classes17.dex */
public final class C54397ld implements InterfaceC46460a<FlightsDetailComponentsCriteriaInput> {

    /* renamed from: a */
    @NotNull
    public static final C54397ld f216795a = new C54397ld();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsDetailComponentsCriteriaInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsDetailComponentsCriteriaInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("flightsSearchContext");
        C46463b.m146340d(C54435me.f216834a, false, 1, null).toJson(writer, customScalarAdapters, value.getFlightsSearchContext());
        writer.mo193593r0("journeyCriteria");
        C46463b.m146337a(C46463b.m146340d(C54915zd.f217315a, false, 1, null)).toJson(writer, customScalarAdapters, value.m159502b());
        writer.mo193593r0("journeyIdentifier");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getJourneyIdentifier());
        if (value.m159504d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("originalPrice");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54922zk.f217322a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m159504d());
        }
        if (value.m159505e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("queryParams");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54769vf.f217169a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m159505e());
        }
        if (value.m159506f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchPreferences");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54620re.f217020a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m159506f());
        }
        writer.mo193593r0("travelerDetails");
        C46463b.m146337a(C46463b.m146340d(C54473nf.f216873a, false, 1, null)).toJson(writer, customScalarAdapters, value.m159507g());
        if (value.m159508h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.UPSELL_OFFER_TOKEN);
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m159508h());
        }
    }
}

package nd0;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.FlightsDetailCriteriaInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailCriteriaInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/md;", "Lma/a;", "Lmd0/x21;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/x21;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/x21;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.md */
/* loaded from: classes17.dex */
public final class C54434md implements InterfaceC46460a<FlightsDetailCriteriaInput> {

    /* renamed from: a */
    @NotNull
    public static final C54434md f216833a = new C54434md();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsDetailCriteriaInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsDetailCriteriaInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m162039c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("additionalShoppedAncillaries");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54054c0.f216442a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162039c());
        }
        if (value.m162040d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("ancillaryId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162040d());
        }
        if (value.m162041e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("channelType");
            C46463b.m146341e(C46463b.m146338b(C54647s4.f217047a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162041e());
        }
        if (value.m162042f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("currentStep");
            C46463b.m146341e(C46463b.m146338b(C53996af.f216383a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162042f());
        }
        if (value.m162043g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsOneClickFareUpgradeCardType");
            C46463b.m146341e(C46463b.m146338b(C54215ge.f216608a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162043g());
        }
        writer.mo193593r0("journeyContinuationId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getJourneyContinuationId());
        if (value.m162045i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("lastSelectedOfferToken");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162045i());
        }
        if (value.m162046j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("lastSelectedOfferTokensInformation");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54178fe.f216570a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162046j());
        }
        if (value.m162047k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(UrlParamsAndKeys.obidParam);
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162047k());
        }
        if (value.m162048l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.UPSELL_OFFER_TOKEN);
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m162048l());
        }
    }
}

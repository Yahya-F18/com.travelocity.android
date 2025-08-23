package nd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.FlightsSearchFilterValuesInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsSearchFilterValuesInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/pe;", "Lma/a;", "Lmd0/r91;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/r91;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/r91;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.pe */
/* loaded from: classes17.dex */
public final class C54546pe implements InterfaceC46460a<FlightsSearchFilterValuesInput> {

    /* renamed from: a */
    @NotNull
    public static final C54546pe f216946a = new C54546pe();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsSearchFilterValuesInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsSearchFilterValuesInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m156648a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("additionalAmenityFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54544pc.f216944a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156648a());
        }
        if (value.m156649b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("arrivalAirportCodeFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54655sc.f217055a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156649b());
        }
        if (value.m156650c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("arrivalTimeFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54253hf.f216647a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156650c());
        }
        if (value.m156651d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("arrivalTimeSliderFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54805we.f217205a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156651d());
        }
        if (value.m156652e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("carryOnBagBasedFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54104dd.f216494a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156652e());
        }
        if (value.m156653f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("checkedBagBasedFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54177fd.f216569a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156653f());
        }
        if (value.m156654g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("creditEligibleFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54214gd.f216607a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156654g());
        }
        if (value.m156655h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("departureAirportCodeFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54655sc.f217055a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156655h());
        }
        if (value.m156656i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("departureTimeFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54253hf.f216647a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156656i());
        }
        if (value.m156657j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("departureTimeSliderFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54805we.f217205a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156657j());
        }
        if (value.m156658k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("durationFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54619rd.f217019a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156658k());
        }
        if (value.m156659l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flexibleChangePolicyBasedFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54767vd.f217167a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156659l());
        }
        if (value.m156660m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("layoverAirportCodeFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54655sc.f217055a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156660m());
        }
        if (value.m156661n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("layoverDurationFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54805we.f217205a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156661n());
        }
        if (value.m156662o() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("noCancelFeeBasedFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54105de.f216495a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156662o());
        }
        if (value.m156663p() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("noChangeFeeBasedFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54141ee.f216532a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156663p());
        }
        if (value.m156664q() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("numOfStopFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54069cf.f216458a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156664q());
        }
        if (value.m156665r() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("preferredAirlineFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54324je.f216720a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156665r());
        }
        if (value.m156666s() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("preferredCabinFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C53994ad.f216381a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156666s());
        }
        if (value.m156667t() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("priceFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54805we.f217205a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156667t());
        }
        if (value.m156668u() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("seatChoiceBasedFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54731ue.f217131a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156668u());
        }
        if (value.m156669v() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelAndBaggageBasedFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54436mf.f216835a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156669v());
        }
        if (value.m156670w() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelTimeSliderFilterValue");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54805we.f217205a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156670w());
        }
    }
}

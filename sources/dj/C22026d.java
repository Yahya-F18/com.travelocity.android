package dj;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54118ds;
import nd0.C54435me;
import nd0.C54473nf;
import nd0.C54892yr;
import nd0.C54915zd;
import org.jetbrains.annotations.NotNull;
import p061cj.AndroidBookingServicingFlightsSortAndFilterQuery;
import qa.InterfaceC62145g;

/* compiled from: AndroidBookingServicingFlightsSortAndFilterQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ldj/d;", "", "<init>", "()V", "Lqa/g;", "writer", "Lcj/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lcj/a;Lma/c0;Z)V", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dj.d */
/* loaded from: classes13.dex */
public final class C22026d {

    /* renamed from: a */
    @NotNull
    public static final C22026d f76154a = new C22026d();

    /* renamed from: a */
    public final void m64620a(@NotNull InterfaceC62145g writer, @NotNull AndroidBookingServicingFlightsSortAndFilterQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("journeyCriteria");
        C46463b.m146337a(C46463b.m146340d(C54915zd.f217315a, false, 1, null)).toJson(writer, customScalarAdapters, value.m33771d());
        if (value.m33772e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m33772e());
        }
        if (value.m33773f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("shoppingSearchCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54118ds.f216508a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m33773f());
        }
        if (value.m33770c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeSortAndFilterSignals");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m33770c());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeSortAndFilterSignals");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m33769b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsSearchContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54435me.f216834a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m33769b());
        }
        if (value.m33774g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelerDetails");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54473nf.f216873a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m33774g());
        }
    }
}

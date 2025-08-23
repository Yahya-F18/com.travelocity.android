package p298hs;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gs.AndroidFlightsUniversalSortAndFilterResultQuery;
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
import qa.InterfaceC62145g;

/* compiled from: AndroidFlightsUniversalSortAndFilterResultQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lhs/d;", "", "<init>", "()V", "Lqa/g;", "writer", "Lgs/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lgs/a;Lma/c0;Z)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hs.d */
/* loaded from: classes14.dex */
public final class C32897d {

    /* renamed from: a */
    @NotNull
    public static final C32897d f123987a = new C32897d();

    /* renamed from: a */
    public final void m97637a(@NotNull InterfaceC62145g writer, @NotNull AndroidFlightsUniversalSortAndFilterResultQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("journeyCriteria");
        C46463b.m146337a(C46463b.m146340d(C54915zd.f217315a, false, 1, null)).toJson(writer, customScalarAdapters, value.m91434d());
        if (value.m91435e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m91435e());
        }
        if (value.m91436f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("shoppingSearchCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54118ds.f216508a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m91436f());
        }
        if (value.m91433c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeSortAndFilterSignals");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m91433c());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeSortAndFilterSignals");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m91432b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsSearchContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54435me.f216834a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m91432b());
        }
        if (value.m91437g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelerDetails");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54473nf.f216873a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m91437g());
        }
    }
}

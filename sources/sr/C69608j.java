package sr;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54032be;
import nd0.C54118ds;
import nd0.C54187fn;
import nd0.C54398le;
import nd0.C54399lf;
import nd0.C54435me;
import nd0.C54473nf;
import nd0.C54693td;
import nd0.C54892yr;
import nd0.C54915zd;
import nd0.C54919zh;
import org.jetbrains.annotations.NotNull;
import p584rr.FlightListingsLoadedQuery;
import qa.InterfaceC62145g;

/* compiled from: FlightListingsLoadedQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lsr/j;", "", "<init>", "()V", "Lqa/g;", "writer", "Lrr/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lrr/a;Lma/c0;Z)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sr.j */
/* loaded from: classes14.dex */
public final class C69608j {

    /* renamed from: a */
    @NotNull
    public static final C69608j f279002a = new C69608j();

    /* renamed from: a */
    public final void m217395a(@NotNull InterfaceC62145g writer, @NotNull FlightListingsLoadedQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("journeyCriteria");
        C46463b.m146337a(C46463b.m146340d(C54915zd.f217315a, false, 1, null)).toJson(writer, customScalarAdapters, value.m206829i());
        if (value.m206834n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelerDetails");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54473nf.f216873a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206834n());
        }
        if (value.m206832l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("shoppingSearchCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54118ds.f216508a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206832l());
        }
        if (value.m206831k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206831k());
        }
        if (value.m206830j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchPagination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54187fn.f216579a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206830j());
        }
        if (value.m206823c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("faresSeparationType");
            C46463b.m146341e(C46463b.m146338b(C54693td.f217093a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206823c());
        }
        if (value.m206826f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsSearchContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54435me.f216834a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206826f());
        }
        if (value.m206828h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("insuranceCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54919zh.f217319a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206828h());
        }
        if (value.m206824d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsListingsViewType");
            C46463b.m146341e(C46463b.m146338b(C54032be.f216420a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206824d());
        }
        if (value.m206833m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("toastContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54399lf.f216797a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206833m());
        }
        if (value.m206825e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsSearchComponentCriteriaInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54398le.f216796a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206825e());
        }
        if (value.m206822b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("faresOnSearchResultsEnabled");
            C46463b.m146341e(C46463b.f186412f).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206822b());
        } else if (withDefaultValues) {
            writer.mo193593r0("faresOnSearchResultsEnabled");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m206827g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("hideDetailsExpando");
            C46463b.m146341e(C46463b.f186412f).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206827g());
        } else if (withDefaultValues) {
            writer.mo193593r0("hideDetailsExpando");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
    }
}

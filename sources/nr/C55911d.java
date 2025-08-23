package nr;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import mr.FlightsOneClickRefundabilityFareUpgradeCardLoadedQuery;
import nd0.C54024b6;
import nd0.C54397ld;
import nd0.C54434md;
import nd0.C54892yr;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lnr/d;", "", "<init>", "()V", "Lqa/g;", "writer", "Lmr/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lmr/a;Lma/c0;Z)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nr.d */
/* loaded from: classes14.dex */
public final class C55911d {

    /* renamed from: a */
    @NotNull
    public static final C55911d f221863a = new C55911d();

    /* renamed from: a */
    public final void m174469a(@NotNull InterfaceC62145g writer, @NotNull FlightsOneClickRefundabilityFareUpgradeCardLoadedQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m166678c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsDetailComponentsCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54397ld.f216795a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m166678c());
        }
        if (value.m166679d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsDetailCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54434md.f216833a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m166679d());
        }
        if (value.m166681f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m166681f());
        }
        if (value.m166677b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("faresOnSearchResultsEnabled");
            C46463b.m146341e(C46463b.f186412f).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m166677b());
        } else if (withDefaultValues) {
            writer.mo193593r0("faresOnSearchResultsEnabled");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m166680e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("hideDetailsExpando");
            C46463b.m146341e(C46463b.f186412f).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m166680e());
        } else if (withDefaultValues) {
            writer.mo193593r0("hideDetailsExpando");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
    }
}

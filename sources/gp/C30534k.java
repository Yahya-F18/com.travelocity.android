package gp;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54118ds;
import nd0.C54187fn;
import nd0.C54338js;
import nd0.C54361ke;
import nd0.C54398le;
import nd0.C54435me;
import nd0.C54473nf;
import nd0.C54509oe;
import nd0.C54546pe;
import nd0.C54620re;
import nd0.C54693td;
import nd0.C54842xe;
import nd0.C54892yr;
import nd0.C54915zd;
import org.jetbrains.annotations.NotNull;
import p245fp.FlightsDetailsFSRQuery;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailsFSRQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lgp/k;", "", "<init>", "()V", "Lqa/g;", "writer", "Lfp/b;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lfp/b;Lma/c0;Z)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gp.k */
/* loaded from: classes14.dex */
public final class C30534k {

    /* renamed from: a */
    @NotNull
    public static final C30534k f114022a = new C30534k();

    /* renamed from: a */
    public final void m91099a(@NotNull InterfaceC62145g writer, @NotNull FlightsDetailsFSRQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m82567d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsSearchContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54435me.f216834a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82567d());
        }
        writer.mo193593r0("journeyCriteria");
        C46463b.m146337a(C46463b.m146340d(C54915zd.f217315a, false, 1, null)).toJson(writer, customScalarAdapters, value.m82569f());
        if (value.m82570g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("queryState");
            C46463b.m146341e(C46463b.m146338b(C54361ke.f216758a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82570g());
        }
        if (value.m82571h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchFiltersList");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54546pe.f216946a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82571h());
        }
        if (value.m82573j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchPreferences");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54620re.f217020a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82573j());
        }
        if (value.m82577n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("sortOption");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54842xe.f217242a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82577n());
        }
        if (value.m82578o() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelerDetails");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54473nf.f216873a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82578o());
        }
        if (value.m82565b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("faresSeparationType");
            C46463b.m146341e(C46463b.m146338b(C54693td.f217093a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82565b());
        }
        if (value.m82566c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsSearchComponentCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54398le.f216796a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82566c());
        }
        if (value.m82574k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82574k());
        }
        if (value.m82576m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("sideSheetQueryContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54338js.f216734a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82576m());
        }
        if (value.m82568e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsSearchExperienceType");
            C46463b.m146341e(C46463b.m146338b(C54509oe.f216909a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82568e());
        }
        if (value.m82572i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchPagination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54187fn.f216579a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82572i());
        }
        if (value.m82575l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("shoppingSearchCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54118ds.f216508a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82575l());
        }
    }
}

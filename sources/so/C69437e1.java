package so;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import nd0.C54032be;
import nd0.C54118ds;
import nd0.C54187fn;
import nd0.C54361ke;
import nd0.C54398le;
import nd0.C54435me;
import nd0.C54471nd;
import nd0.C54473nf;
import nd0.C54546pe;
import nd0.C54620re;
import nd0.C54693td;
import nd0.C54842xe;
import nd0.C54892yr;
import nd0.C54915zd;
import nd0.C54919zh;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import ro.AndroidFlightsResultsFlightsSearchQuery;

/* compiled from: AndroidFlightsResultsFlightsSearchQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lso/e1;", "", "<init>", "()V", "Lqa/g;", "writer", "Lro/c;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lro/c;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: so.e1 */
/* loaded from: classes14.dex */
public final class C69437e1 {

    /* renamed from: a */
    @NotNull
    public static final C69437e1 f278308a = new C69437e1();

    /* renamed from: a */
    public final void m216840a(@NotNull InterfaceC62145g writer, @NotNull AndroidFlightsResultsFlightsSearchQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m206144f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsSearchComponentCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54398le.f216796a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206144f());
        }
        writer.mo193593r0("journeyCriteria");
        C46463b.m146337a(C46463b.m146340d(C54915zd.f217315a, false, 1, null)).toJson(writer, customScalarAdapters, value.m206149k());
        if (value.m206156r() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("sortOption");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54842xe.f217242a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206156r());
        }
        if (value.m206151m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchFiltersList");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54546pe.f216946a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206151m());
        }
        if (value.m206157s() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelerDetails");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54473nf.f216873a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206157s());
        }
        if (value.m206145g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsSearchContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54435me.f216834a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206145g());
        }
        if (value.m206150l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("queryState");
            C46463b.m146341e(C46463b.m146338b(C54361ke.f216758a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206150l());
        }
        if (value.m206153o() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchPreferences");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54620re.f217020a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206153o());
        }
        if (value.m206155q() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("shoppingSearchCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54118ds.f216508a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206155q());
        }
        if (value.m206154p() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206154p());
        }
        if (value.m206141c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("faresSeparationType");
            C46463b.m146341e(C46463b.m146338b(C54693td.f217093a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206141c());
        }
        if (value.m206142d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsDevicePermissionsInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54471nd.f216871a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206142d());
        }
        if (value.m206152n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchPagination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54187fn.f216579a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206152n());
        }
        if (value.m206148j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("insuranceCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54919zh.f217319a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206148j());
        }
        if (value.m206143e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsListingsViewType");
            C46463b.m146341e(C46463b.m146338b(C54032be.f216420a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206143e());
        }
        if (value.m206140b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("faresOnSearchResultsEnabled");
            C46463b.m146341e(C46463b.f186412f).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206140b());
        } else if (withDefaultValues) {
            writer.mo193593r0("faresOnSearchResultsEnabled");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        writer.mo193593r0("includeCarryOverFilter");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIncludeCarryOverFilter()));
        writer.mo193593r0("hideDetailsExpando");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getHideDetailsExpando()));
    }
}

package so;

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
import ro.AndroidFlightsSearchResultsLoadingQuery;

/* compiled from: AndroidFlightsSearchResultsLoadingQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lso/n1;", "", "<init>", "()V", "Lqa/g;", "writer", "Lro/d;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lro/d;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: so.n1 */
/* loaded from: classes14.dex */
public final class C69464n1 {

    /* renamed from: a */
    @NotNull
    public static final C69464n1 f278370a = new C69464n1();

    /* renamed from: a */
    public final void m216893a(@NotNull InterfaceC62145g writer, @NotNull AndroidFlightsSearchResultsLoadingQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m206245d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsSearchComponentCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54398le.f216796a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206245d());
        }
        writer.mo193593r0("journeyCriteria");
        C46463b.m146337a(C46463b.m146340d(C54915zd.f217315a, false, 1, null)).toJson(writer, customScalarAdapters, value.m206248g());
        if (value.m206255n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("sortOption");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54842xe.f217242a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206255n());
        }
        if (value.m206250i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchFiltersList");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54546pe.f216946a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206250i());
        }
        if (value.m206256o() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelerDetails");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54473nf.f216873a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206256o());
        }
        if (value.m206246e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsSearchContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54435me.f216834a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206246e());
        }
        if (value.m206249h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("queryState");
            C46463b.m146341e(C46463b.m146338b(C54361ke.f216758a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206249h());
        }
        if (value.m206252k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchPreferences");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54620re.f217020a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206252k());
        }
        if (value.m206254m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("shoppingSearchCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54118ds.f216508a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206254m());
        }
        if (value.m206253l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206253l());
        }
        if (value.m206243b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("faresSeparationType");
            C46463b.m146341e(C46463b.m146338b(C54693td.f217093a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206243b());
        }
        if (value.m206244c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightsDevicePermissionsInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54471nd.f216871a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206244c());
        }
        if (value.m206251j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchPagination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54187fn.f216579a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206251j());
        }
        if (value.m206247f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("insuranceCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54919zh.f217319a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m206247f());
        }
    }
}

package nf;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54187fn;
import nd0.C54200g;
import nd0.C54237h;
import nd0.C54309j;
import nd0.C54679t;
import nd0.C54716u;
import nd0.C54753v;
import nd0.C54827x;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import qa.InterfaceC62145g;

/* compiled from: AndroidActivityResultsActivitySearchQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lnf/w0;", "", "<init>", "()V", "Lqa/g;", "writer", "Lmf/d;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lmf/d;Lma/c0;Z)V", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nf.w0 */
/* loaded from: classes13.dex */
public final class C55038w0 {

    /* renamed from: a */
    @NotNull
    public static final C55038w0 f217648a = new C55038w0();

    /* renamed from: a */
    public final void m171250a(@NotNull InterfaceC62145g writer, @NotNull AndroidActivityResultsActivitySearchQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("dateRange");
        C46463b.m146340d(C54200g.f216592a, false, 1, null).toJson(writer, customScalarAdapters, value.getDateRange());
        if (value.m164084e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("filters");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54679t.f217079a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m164084e());
        }
        if (value.m164087h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pagination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54187fn.f216579a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m164087h());
        }
        if (value.m164083d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("destination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54237h.f216630a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m164083d());
        }
        if (value.m164090k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_SORT_KEY);
            C46463b.m146341e(C46463b.m146338b(C54827x.f217227a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m164090k());
        }
        if (value.m164088i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54716u.f217116a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m164088i());
        }
        if (value.m164080a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("activityGroupTypes");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54309j.f216704a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m164080a());
        }
        if (value.m164089j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchViewOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54753v.f217153a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m164089j());
        }
        if (value.m164086g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("onlyActivityCards");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m164086g());
        } else if (withDefaultValues) {
            writer.mo193593r0("onlyActivityCards");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m164085f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeSortAndFilterSignals");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m164085f());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeSortAndFilterSignals");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
    }
}

package p360jv;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54190fq;
import nd0.C54283i8;
import nd0.C54336jq;
import nd0.C54409lp;
import nd0.C54816wp;
import nd0.C54892yr;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchUniversalFiltersQuery;
import qa.InterfaceC62145g;

/* compiled from: PropertySearchUniversalFiltersQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ljv/o1;", "", "<init>", "()V", "Lqa/g;", "writer", "Liv/c;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Liv/c;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jv.o1 */
/* loaded from: classes15.dex */
public final class C38216o1 {

    /* renamed from: a */
    @NotNull
    public static final C38216o1 f147751a = new C38216o1();

    /* renamed from: a */
    public final void m114444a(@NotNull InterfaceC62145g writer, @NotNull PropertySearchUniversalFiltersQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("destination");
        C46463b.m146340d(C54283i8.f216678a, false, 1, null).toJson(writer, customScalarAdapters, value.getDestination());
        if (value.m106638i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("marketing");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54816wp.f217216a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106638i());
        }
        if (value.m106639j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("productShoppingCriteriaInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54409lp.f216807a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106639j());
        }
        if (value.m106640k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("propertyShopOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54336jq.f216732a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106640k());
        }
        if (value.m106642m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106642m());
        }
        if (value.m106633d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("criteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54190fq.f216582a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106633d());
        }
        if (value.m106641l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("returnPropertyType");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106641l());
        } else if (withDefaultValues) {
            writer.mo193593r0("returnPropertyType");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m106637h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeSortAndFilterSignals");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106637h());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeSortAndFilterSignals");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m106635f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("dynamicFooterEnabled");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106635f());
        } else if (withDefaultValues) {
            writer.mo193593r0("dynamicFooterEnabled");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m106636g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeCriteria");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m106636g());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeCriteria");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
    }
}

package b10;

import a10.FlightSearchFormQuery;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54322jc;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: FlightSearchFormQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lb10/d;", "", "<init>", "()V", "Lqa/g;", "writer", "La10/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;La10/a;Lma/c0;Z)V", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b10.d */
/* loaded from: classes15.dex */
public final class C5853d {

    /* renamed from: a */
    @NotNull
    public static final C5853d f30953a = new C5853d();

    /* renamed from: a */
    public final void m26467a(@NotNull InterfaceC62145g writer, @NotNull FlightSearchFormQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m303d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightSearchCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54322jc.f216718a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m303d());
        }
        if (value.m301b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("features");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186407a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m301b());
        }
        if (value.m302c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("fixedTravelers");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m302c());
        }
        if (value.m305f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeFlightType");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m305f());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeFlightType");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m304e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includeCabinClass");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m304e());
        } else if (withDefaultValues) {
            writer.mo193593r0("includeCabinClass");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
    }
}

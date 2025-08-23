package p588ry;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54190fq;
import nd0.C54668sp;
import nd0.C54798w7;
import nd0.C54892yr;
import org.jetbrains.annotations.NotNull;
import p556qy.PropertySummaryQuery;
import qa.InterfaceC62145g;

/* compiled from: PropertySummaryQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lry/w2;", "", "<init>", "()V", "Lqa/g;", "writer", "Lqy/s;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lqy/s;Lma/c0;Z)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ry.w2 */
/* loaded from: classes15.dex */
public final class C66841w2 {

    /* renamed from: a */
    @NotNull
    public static final C66841w2 f267679a = new C66841w2();

    /* renamed from: a */
    public final void m209570a(@NotNull InterfaceC62145g writer, @NotNull PropertySummaryQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("propertyId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPropertyId());
        if (value.m197392c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("dateRange");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54668sp.f217068a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197392c());
        }
        if (value.m197391b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("damageLiability");
            C46463b.m146341e(C46463b.m146338b(C54798w7.f217198a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197391b());
        }
        if (value.m197394e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54190fq.f216582a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197394e());
        }
        if (value.m197395f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m197395f());
        }
    }
}

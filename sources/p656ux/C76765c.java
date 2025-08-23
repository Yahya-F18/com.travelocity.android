package p656ux;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54519oo;
import nd0.C54556po;
import nd0.C54630ro;
import org.jetbrains.annotations.NotNull;
import p624tx.CreatePriceTrackingMutation;
import qa.InterfaceC62145g;

/* compiled from: CreatePriceTrackingMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lux/c;", "", "<init>", "()V", "Lqa/g;", "writer", "Ltx/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Ltx/a;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ux.c */
/* loaded from: classes15.dex */
public final class C76765c {

    /* renamed from: a */
    @NotNull
    public static final C76765c f311418a = new C76765c();

    /* renamed from: a */
    public final void m240507a(@NotNull InterfaceC62145g writer, @NotNull CreatePriceTrackingMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m234333b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("deepLinkQueryParams");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54556po.f216956a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m234333b());
        }
        writer.mo193593r0("priceInsightsSearchContext");
        C46463b.m146340d(C54630ro.f217030a, false, 1, null).toJson(writer, customScalarAdapters, value.getPriceInsightsSearchContext());
        if (value.m234336e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("priceShown");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m234336e());
        }
        if (value.m234337f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("timeSeriesTierShown");
            C46463b.m146341e(C46463b.f186417k).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m234337f());
        }
        if (value.m234334c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("priceInsightsOperationData");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54519oo.f216919a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m234334c());
        }
    }
}

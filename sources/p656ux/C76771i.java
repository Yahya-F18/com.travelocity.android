package p656ux;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import nd0.C54556po;
import nd0.C54630ro;
import nd0.C54667so;
import org.jetbrains.annotations.NotNull;
import p624tx.UpdatePriceTrackingMutation;
import qa.InterfaceC62145g;

/* compiled from: UpdatePriceTrackingMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lux/i;", "", "<init>", "()V", "Lqa/g;", "writer", "Ltx/c;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Ltx/c;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ux.i */
/* loaded from: classes15.dex */
public final class C76771i {

    /* renamed from: a */
    @NotNull
    public static final C76771i f311428a = new C76771i();

    /* renamed from: a */
    public final void m240517a(@NotNull InterfaceC62145g writer, @NotNull UpdatePriceTrackingMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m234352b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("deepLinkQueryParams");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54556po.f216956a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m234352b());
        }
        writer.mo193593r0("priceInsightsSearchContext");
        C46463b.m146340d(C54630ro.f217030a, false, 1, null).toJson(writer, customScalarAdapters, value.getPriceInsightsSearchContext());
        if (value.m234353c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("priceInsightsOperationData");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54667so.f217067a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m234353c());
        }
        writer.mo193593r0("priceShown");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPriceShown());
        writer.mo193593r0("subscriptionId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSubscriptionId());
    }
}

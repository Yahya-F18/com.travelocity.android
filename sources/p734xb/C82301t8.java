package p734xb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54103dc;
import nd0.C54139ec;
import org.jetbrains.annotations.NotNull;
import p699wb.FlightDelayBenefitPageQuery;
import qa.InterfaceC62145g;

/* compiled from: FlightDelayBenefitPageQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lxb/t8;", "", "<init>", "()V", "Lqa/g;", "writer", "Lwb/h0;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lwb/h0;Lma/c0;Z)V", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.t8 */
/* loaded from: classes12.dex */
public final class C82301t8 {

    /* renamed from: a */
    @NotNull
    public static final C82301t8 f339836a = new C82301t8();

    /* renamed from: a */
    public final void m260131a(@NotNull InterfaceC62145g writer, @NotNull FlightDelayBenefitPageQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m248481b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flightRegistrationId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248481b());
        }
        if (value.m248482c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("orderId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248482c());
        }
        if (value.m248485f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("source");
            C46463b.m146341e(C46463b.m146338b(C54103dc.f216493a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248485f());
        }
        if (value.m248483d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pageOrigin");
            C46463b.m146341e(C46463b.m146338b(C54139ec.f216530a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248483d());
        }
        if (value.m248484e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("redirectUrl");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248484e());
        }
    }
}

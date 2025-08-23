package p241fg;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eg.PrepareCheckoutMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54213gc;
import nd0.C54371ko;
import nd0.C54420m;
import nd0.C54554pm;
import nd0.C54795w4;
import nd0.C54890yp;
import nd0.C54917zf;
import nd0.C54922zk;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: PrepareCheckoutMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lfg/t3;", "", "<init>", "()V", "Lqa/g;", "writer", "Leg/g;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Leg/g;Lma/c0;Z)V", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fg.t3 */
/* loaded from: classes13.dex */
public final class C27196t3 {

    /* renamed from: a */
    @NotNull
    public static final C27196t3 f99573a = new C27196t3();

    /* renamed from: a */
    public final void m80642a(@NotNull InterfaceC62145g writer, @NotNull PrepareCheckoutMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m73354d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flights");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54213gc.f216606a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73354d());
        }
        if (value.m73357g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("properties");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54890yp.f217290a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73357g());
        }
        if (value.m73355e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("groundTransfers");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54917zf.f217317a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73355e());
        }
        if (value.m73351a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("activities");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54420m.f216818a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73351a());
        }
        if (value.m73356f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.SERVICE_PACKAGES);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54554pm.f216954a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73356f());
        }
        if (value.m73358h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("responseOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54371ko.f216768a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73358h());
        }
        if (value.m73359i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("totalPrice");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54922zk.f217322a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73359i());
        }
        if (value.m73352b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("checkoutOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54795w4.f217195a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73352b());
        }
    }
}

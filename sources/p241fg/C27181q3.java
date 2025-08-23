package p241fg;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eg.PrepareCheckoutBySessionIdMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54795w4;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: PrepareCheckoutBySessionIdMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lfg/q3;", "", "<init>", "()V", "Lqa/g;", "writer", "Leg/f;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Leg/f;Lma/c0;Z)V", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fg.q3 */
/* loaded from: classes13.dex */
public final class C27181q3 {

    /* renamed from: a */
    @NotNull
    public static final C27181q3 f99544a = new C27181q3();

    /* renamed from: a */
    public final void m80613a(@NotNull InterfaceC62145g writer, @NotNull PrepareCheckoutBySessionIdMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("multiItemSessionId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getMultiItemSessionId());
        if (value.m73344a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("checkoutOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54795w4.f217195a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m73344a());
        }
    }
}

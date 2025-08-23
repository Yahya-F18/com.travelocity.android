package am;

import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54040bm;
import nd0.C54205g4;
import nd0.C54213gc;
import nd0.C54420m;
import nd0.C54795w4;
import nd0.C54890yp;
import nd0.C54917zf;
import nd0.C54922zk;
import org.jetbrains.annotations.NotNull;
import p815zl.AndroidLodgingPrepareCheckoutMutation;
import qa.InterfaceC62145g;

/* compiled from: AndroidLodgingPrepareCheckoutMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lam/d;", "", "<init>", "()V", "Lqa/g;", "writer", "Lzl/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lzl/a;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: am.d */
/* loaded from: classes14.dex */
public final class C1348d {

    /* renamed from: a */
    @NotNull
    public static final C1348d f6762a = new C1348d();

    /* renamed from: a */
    public final void m4324a(@NotNull InterfaceC62145g writer, @NotNull AndroidLodgingPrepareCheckoutMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m276720h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("properties");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54890yp.f217290a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m276720h());
        }
        if (value.m276717e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flights");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54213gc.f216606a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m276717e());
        }
        if (value.m276713a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("activities");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54420m.f216818a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m276713a());
        }
        if (value.m276714b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54205g4.f216598a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m276714b());
        }
        if (value.m276718f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("groundTransfers");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54917zf.f217317a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m276718f());
        }
        if (value.m276721i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("totalPrice");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54922zk.f217322a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m276721i());
        }
        if (value.m276715c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("checkoutOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54795w4.f217195a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m276715c());
        }
        if (value.m276719g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("offerTokens");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54040bm.f216428a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m276719g());
        }
    }
}

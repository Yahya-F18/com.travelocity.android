package kg;

import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p348jg.AndroidPropertyCheckoutPrepareCheckoutMutation;
import qa.InterfaceC62145g;

/* compiled from: AndroidPropertyCheckoutPrepareCheckoutMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lkg/c;", "", "<init>", "()V", "Lqa/g;", "writer", "Ljg/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Ljg/a;Lma/c0;Z)V", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kg.c */
/* loaded from: classes13.dex */
public final class C40416c {

    /* renamed from: a */
    @NotNull
    public static final C40416c f157250a = new C40416c();

    /* renamed from: a */
    public final void m121397a(@NotNull InterfaceC62145g writer, @NotNull AndroidPropertyCheckoutPrepareCheckoutMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m109286h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("properties");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54890yp.f217290a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m109286h());
        }
        if (value.m109283e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flights");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54213gc.f216606a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m109283e());
        }
        if (value.m109279a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("activities");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54420m.f216818a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m109279a());
        }
        if (value.m109280b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54205g4.f216598a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m109280b());
        }
        if (value.m109284f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("groundTransfers");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54917zf.f217317a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m109284f());
        }
        if (value.m109287i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("totalPrice");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54922zk.f217322a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m109287i());
        }
        if (value.m109281c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("checkoutOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54795w4.f217195a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m109281c());
        }
        if (value.m109285g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("offerTokens");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54040bm.f216428a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m109285g());
        }
    }
}

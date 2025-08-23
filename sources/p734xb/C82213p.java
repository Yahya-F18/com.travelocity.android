package p734xb;

import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import nd0.C54112dl;
import nd0.C54205g4;
import nd0.C54213gc;
import nd0.C54890yp;
import org.jetbrains.annotations.NotNull;
import p699wb.AndroidMishopSharedUIChangeSelectedProductMutation;
import qa.InterfaceC62145g;

/* compiled from: AndroidMishopSharedUIChangeSelectedProductMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lxb/p;", "", "<init>", "()V", "Lqa/g;", "writer", "Lwb/c;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lwb/c;Lma/c0;Z)V", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.p */
/* loaded from: classes12.dex */
public final class C82213p {

    /* renamed from: a */
    @NotNull
    public static final C82213p f339612a = new C82213p();

    /* renamed from: a */
    public final void m259975a(@NotNull InterfaceC62145g writer, @NotNull AndroidMishopSharedUIChangeSelectedProductMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("sessionId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSessionId());
        writer.mo193593r0("priceToken");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPriceToken());
        if (value.m248240f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("properties");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54890yp.f217290a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248240f());
        }
        if (value.m248235a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54205g4.f216598a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248235a());
        }
        if (value.m248238d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("flights");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54213gc.f216606a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248238d());
        }
        writer.mo193593r0("changeAction");
        C54112dl.f216502a.toJson(writer, customScalarAdapters, value.getChangeAction());
    }
}

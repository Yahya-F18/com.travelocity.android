package f80;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e80.SharedUIAndroid_UpdateTripItemTripMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import nd0.C54041bn;
import nd0.C54160ex;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_UpdateTripItemTripMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lf80/k1;", "", "<init>", "()V", "Lqa/g;", "writer", "Le80/q;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Le80/q;Lma/c0;Z)V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f80.k1 */
/* loaded from: classes16.dex */
public final class C26546k1 {

    /* renamed from: a */
    @NotNull
    public static final C26546k1 f96866a = new C26546k1();

    /* renamed from: a */
    public final void m78837a(@NotNull InterfaceC62145g writer, @NotNull SharedUIAndroid_UpdateTripItemTripMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("itemId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getItemId());
        writer.mo193593r0("tripContext");
        C46463b.m146340d(C54160ex.f216551a, false, 1, null).toJson(writer, customScalarAdapters, value.getTripContext());
        writer.mo193593r0("operationType");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getOperationType());
        if (value.m71876d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pageLocation");
            C46463b.m146341e(C46463b.m146338b(C54041bn.f216429a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m71876d());
        }
    }
}

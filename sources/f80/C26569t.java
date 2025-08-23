package f80;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e80.SharedUIAndroid_CreateTripMutation;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54160ex;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_CreateTripMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lf80/t;", "", "<init>", "()V", "Lqa/g;", "writer", "Le80/f;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Le80/f;Lma/c0;Z)V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f80.t */
/* loaded from: classes16.dex */
public final class C26569t {

    /* renamed from: a */
    @NotNull
    public static final C26569t f96921a = new C26569t();

    /* renamed from: a */
    public final void m78876a(@NotNull InterfaceC62145g writer, @NotNull SharedUIAndroid_CreateTripMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m71763b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("description");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m71763b());
        }
        if (value.m71764c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("itemId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m71764c());
        }
        writer.mo193593r0("name");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getName());
        if (value.m71766e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("operationType");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m71766e());
        }
        if (value.m71767f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("tripContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54160ex.f216551a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m71767f());
        }
    }
}

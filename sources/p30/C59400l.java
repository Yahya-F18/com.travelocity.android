package p30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54600qv;
import nd0.C54769vf;
import o30.SaveItemToTripMutation;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SaveItemToTripMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lp30/l;", "", "<init>", "()V", "Lqa/g;", "writer", "Lo30/c;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lo30/c;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p30.l */
/* loaded from: classes16.dex */
public final class C59400l {

    /* renamed from: a */
    @NotNull
    public static final C59400l f235995a = new C59400l();

    /* renamed from: a */
    public final void m185827a(@NotNull InterfaceC62145g writer, @NotNull SaveItemToTripMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m177357c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("newTripInputs");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54769vf.f217169a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m177357c());
        }
        writer.mo193593r0("itemInput");
        C46463b.m146340d(C54600qv.f217000a, false, 1, null).toJson(writer, customScalarAdapters, value.getItemInput());
        if (value.m177358d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("tripId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m177358d());
        }
    }
}

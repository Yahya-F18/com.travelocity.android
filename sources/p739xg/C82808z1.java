package p739xg;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54525ou;
import nd0.C54769vf;
import org.jetbrains.annotations.NotNull;
import p703wg.MoveTripItemToTripMutation;
import qa.InterfaceC62145g;

/* compiled from: MoveTripItemToTripMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lxg/z1;", "", "<init>", "()V", "Lqa/g;", "writer", "Lwg/t;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lwg/t;Lma/c0;Z)V", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xg.z1 */
/* loaded from: classes13.dex */
public final class C82808z1 {

    /* renamed from: a */
    @NotNull
    public static final C82808z1 f341577a = new C82808z1();

    /* renamed from: a */
    public final void m261393a(@NotNull InterfaceC62145g writer, @NotNull MoveTripItemToTripMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("item");
        C46463b.m146340d(C54525ou.f216925a, false, 1, null).toJson(writer, customScalarAdapters, value.getItem());
        if (value.m250506d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("toTripId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m250506d());
        }
        if (value.m250507e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("toTripName");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m250507e());
        }
        if (value.m250504b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("inputs");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54769vf.f217169a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m250504b());
        }
    }
}

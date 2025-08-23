package ax;

import com.expedia.destination.navigation.ScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54725u8;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import zw.PlaceCardDetailsQuery;

/* compiled from: PlaceCardDetailsQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lax/j;", "", "<init>", "()V", "Lqa/g;", "writer", "Lzw/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lzw/a;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax.j */
/* loaded from: classes15.dex */
public final class C5648j {

    /* renamed from: a */
    @NotNull
    public static final C5648j f30118a = new C5648j();

    /* renamed from: a */
    public final void m25842a(@NotNull InterfaceC62145g writer, @NotNull PlaceCardDetailsQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0(ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPlaceId());
        if (value.m278971b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("directionsTo");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54725u8.f217125a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m278971b());
        }
    }
}

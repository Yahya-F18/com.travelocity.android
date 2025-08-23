package u80;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import nd0.C54749uw;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import t80.SharedUIAndroid_TripItemRideShareFooterQuery;

/* compiled from: SharedUIAndroid_TripItemRideShareFooterQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lu80/d;", "", "<init>", "()V", "Lqa/g;", "writer", "Lt80/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lt80/a;Lma/c0;Z)V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u80.d */
/* loaded from: classes16.dex */
public final class C75063d {

    /* renamed from: a */
    @NotNull
    public static final C75063d f303084a = new C75063d();

    /* renamed from: a */
    public final void m235310a(@NotNull InterfaceC62145g writer, @NotNull SharedUIAndroid_TripItemRideShareFooterQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("tripId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTripId());
        writer.mo193593r0("tripItemId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTripItemId());
        if (value.m224310c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pickupLocation");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54749uw.f217149a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m224310c());
        }
        if (value.m224309b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("dropoffLocation");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54749uw.f217149a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m224309b());
        }
    }
}

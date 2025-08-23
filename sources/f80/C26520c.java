package f80;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e80.PropertyPrepareCheckoutMutation;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54040bm;
import nd0.C54371ko;
import nd0.C54795w4;
import nd0.C54890yp;
import nd0.C54922zk;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: PropertyPrepareCheckoutMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lf80/c;", "", "<init>", "()V", "Lqa/g;", "writer", "Le80/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Le80/a;Lma/c0;Z)V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f80.c */
/* loaded from: classes16.dex */
public final class C26520c {

    /* renamed from: a */
    @NotNull
    public static final C26520c f96800a = new C26520c();

    /* renamed from: a */
    public final void m78791a(@NotNull InterfaceC62145g writer, @NotNull PropertyPrepareCheckoutMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m71722a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("checkoutOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54795w4.f217195a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m71722a());
        }
        if (value.m71725d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("properties");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54890yp.f217290a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m71725d());
        }
        if (value.m71726e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("responseOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54371ko.f216768a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m71726e());
        }
        if (value.m71724c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("offerTokens");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54040bm.f216428a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m71724c());
        }
        if (value.m71727f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("totalPrice");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54922zk.f217322a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m71727f());
        }
    }
}

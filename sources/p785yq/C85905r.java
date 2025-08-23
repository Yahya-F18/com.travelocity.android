package p785yq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54075cl;
import nd0.C54391l7;
import nd0.C54428m7;
import org.jetbrains.annotations.NotNull;
import p749xq.PackagesStaticCrossSellQuery;
import qa.InterfaceC62145g;

/* compiled from: PackagesStaticCrossSellQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lyq/r;", "", "<init>", "()V", "Lqa/g;", "writer", "Lxq/b;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lxq/b;Lma/c0;Z)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yq.r */
/* loaded from: classes14.dex */
public final class C85905r {

    /* renamed from: a */
    @NotNull
    public static final C85905r f354247a = new C85905r();

    /* renamed from: a */
    public final void m269725a(@NotNull InterfaceC62145g writer, @NotNull PackagesStaticCrossSellQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("searchContext");
        C46463b.m146340d(C54075cl.f216464a, false, 1, null).toJson(writer, customScalarAdapters, value.getSearchContext());
        if (value.m263461d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("userLocation");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54428m7.f216827a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m263461d());
        }
        if (value.m263459b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("crossSellProductType");
            C46463b.m146341e(C46463b.m146338b(C54391l7.f216789a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m263459b());
        }
    }
}

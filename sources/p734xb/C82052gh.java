package p734xb;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54190fq;
import nd0.C54562pu;
import nd0.C54892yr;
import org.jetbrains.annotations.NotNull;
import p699wb.ShoppingCompareTableQuery;
import qa.InterfaceC62145g;

/* compiled from: ShoppingCompareTableQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lxb/gh;", "", "<init>", "()V", "Lqa/g;", "writer", "Lwb/g1;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lwb/g1;Lma/c0;Z)V", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.gh */
/* loaded from: classes12.dex */
public final class C82052gh {

    /* renamed from: a */
    @NotNull
    public static final C82052gh f339163a = new C82052gh();

    /* renamed from: a */
    public final void m259670a(@NotNull InterfaceC62145g writer, @NotNull ShoppingCompareTableQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m248410b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("criteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54190fq.f216582a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248410b());
        }
        if (value.m248411c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("propertyIds");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.f186407a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248411c());
        }
        if (value.m248413e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("tripItems");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54562pu.f216962a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248413e());
        }
        if (value.m248412d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54892yr.f217292a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m248412d());
        }
    }
}

package p269go;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fo.DiscoveryRecentActivityModuleQuery;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54136e9;
import nd0.C54706tq;
import nd0.C54799w8;
import nd0.C54836x8;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: DiscoveryRecentActivityModuleQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lgo/y1;", "", "<init>", "()V", "Lqa/g;", "writer", "Lfo/c;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lfo/c;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: go.y1 */
/* loaded from: classes14.dex */
public final class C30494y1 {

    /* renamed from: a */
    @NotNull
    public static final C30494y1 f113925a = new C30494y1();

    /* renamed from: a */
    public final void m91001a(@NotNull InterfaceC62145g writer, @NotNull DiscoveryRecentActivityModuleQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("cardContentSize");
        C54799w8.f217199a.toJson(writer, customScalarAdapters, value.getCardContentSize());
        writer.mo193593r0("ctx");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getCtx());
        if (value.m82437d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("recentActivityContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54136e9.f216527a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82437d());
        }
        if (value.m82438e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("regionId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82438e());
        }
        if (value.m82439f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("typeFilter");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54706tq.f217106a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82439f());
        }
        writer.mo193593r0("containerType");
        C54836x8.f217236a.toJson(writer, customScalarAdapters, value.getContainerType());
    }
}

package d20;

import c20.PackagesSearchFormQuery;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54409lp;
import nd0.C54591qm;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: PackagesSearchFormQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ld20/d;", "", "<init>", "()V", "Lqa/g;", "writer", "Lc20/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lc20/a;Lma/c0;Z)V", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d20.d */
/* loaded from: classes15.dex */
public final class C21194d {

    /* renamed from: a */
    @NotNull
    public static final C21194d f73055a = new C21194d();

    /* renamed from: a */
    public final void m62282a(@NotNull InterfaceC62145g writer, @NotNull PackagesSearchFormQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m31215d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("packageShoppingCriteria");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54409lp.f216807a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m31215d());
        }
        if (value.m31216e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("packageType");
            C46463b.m146341e(C46463b.m146338b(C54591qm.f216991a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m31216e());
        }
        if (value.m31213b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includePackageType");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m31213b());
        } else if (withDefaultValues) {
            writer.mo193593r0("includePackageType");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
        if (value.m31214c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("includePlayback");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m31214c());
        } else if (withDefaultValues) {
            writer.mo193593r0("includePlayback");
            C46463b.f186419m.toJson(writer, customScalarAdapters, Boolean.FALSE);
        }
    }
}

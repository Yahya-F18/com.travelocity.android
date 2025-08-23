package tk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54200g;
import nd0.C54237h;
import nd0.C54274i;
import nd0.C54716u;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import sk.AndroidActivityDetailsActivityInfoQuery;

/* compiled from: AndroidActivityDetailsActivityInfoQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ltk/z2;", "", "<init>", "()V", "Lqa/g;", "writer", "Lsk/i;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lsk/i;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk.z2 */
/* loaded from: classes13.dex */
public final class C72857z2 {

    /* renamed from: a */
    @NotNull
    public static final C72857z2 f293934a = new C72857z2();

    /* renamed from: a */
    public final void m229348a(@NotNull InterfaceC62145g writer, @NotNull AndroidActivityDetailsActivityInfoQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("activityId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getActivityId());
        if (value.m215470c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("dateRange");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54200g.f216592a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215470c());
        }
        if (value.m215473f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("priceOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54716u.f217116a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215473f());
        }
        if (value.m215474g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("viewOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54716u.f217116a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215474g());
        }
        if (value.m215471d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("destination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54237h.f216630a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215471d());
        }
        if (value.m215472e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("detailsViewOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54274i.f216668a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215472e());
        }
    }
}

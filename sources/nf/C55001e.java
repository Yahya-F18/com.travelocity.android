package nf;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54716u;
import nd0.C54835x7;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityDetailsActivityOffersQuery;
import qa.InterfaceC62145g;

/* compiled from: AndroidActivityDetailsActivityOffersQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lnf/e;", "", "<init>", "()V", "Lqa/g;", "writer", "Lmf/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lmf/a;Lma/c0;Z)V", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nf.e */
/* loaded from: classes13.dex */
public final class C55001e {

    /* renamed from: a */
    @NotNull
    public static final C55001e f217577a = new C55001e();

    /* renamed from: a */
    public final void m171179a(@NotNull InterfaceC62145g writer, @NotNull AndroidActivityDetailsActivityOffersQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("activityId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getActivityId());
        if (value.m163997c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("selectedDate");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54835x7.f217235a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m163997c());
        }
        if (value.m163998d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("viewOptions");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C54716u.f217116a))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m163998d());
        }
    }
}

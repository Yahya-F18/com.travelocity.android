package p269go;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fo.PersonalizedModuleListQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54063c9;
import nd0.C54799w8;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: PersonalizedModuleListQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lgo/e2;", "", "<init>", "()V", "Lqa/g;", "writer", "Lfo/e;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lfo/e;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: go.e2 */
/* loaded from: classes14.dex */
public final class C30434e2 {

    /* renamed from: a */
    @NotNull
    public static final C30434e2 f113807a = new C30434e2();

    /* renamed from: a */
    public final void m90883a(@NotNull InterfaceC62145g writer, @NotNull PersonalizedModuleListQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("cardContentSize");
        C54799w8.f217199a.toJson(writer, customScalarAdapters, value.getCardContentSize());
        writer.mo193593r0("ctx");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getCtx());
        writer.mo193593r0("personalizedContext");
        C46463b.m146340d(C54063c9.f216452a, false, 1, null).toJson(writer, customScalarAdapters, value.getPersonalizedContext());
        if (value.m82458c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("orderId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82458c());
        }
        if (value.m82460e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("tripId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m82460e());
        }
    }
}

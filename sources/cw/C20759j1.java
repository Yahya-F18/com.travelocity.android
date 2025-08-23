package cw;

import bw.OnDevicePasswordStorageAuthSubmitMutation;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54149em;
import nd0.C54770vg;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: OnDevicePasswordStorageAuthSubmitMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcw/j1;", "", "<init>", "()V", "Lqa/g;", "writer", "Lbw/t;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lbw/t;Lma/c0;Z)V", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cw.j1 */
/* loaded from: classes15.dex */
public final class C20759j1 {

    /* renamed from: a */
    @NotNull
    public static final C20759j1 f71559a = new C20759j1();

    /* renamed from: a */
    public final void m60758a(@NotNull InterfaceC62145g writer, @NotNull OnDevicePasswordStorageAuthSubmitMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("identityClientContext");
        C46463b.m146340d(C54770vg.f217170a, false, 1, null).toJson(writer, customScalarAdapters, value.getIdentityClientContext());
        writer.mo193593r0(ReqResponseLog.KEY_REQUEST);
        C46463b.m146340d(C54149em.f216540a, false, 1, null).toJson(writer, customScalarAdapters, value.getRequest());
    }
}

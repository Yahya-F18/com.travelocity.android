package k03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j03.CreateSocialSessionMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import y03.C84494c0;
import y03.C84499f;
import y03.C84502g0;
import y03.C84514m0;

/* compiled from: CreateSocialSessionMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lk03/c;", "", "<init>", "()V", "Lqa/g;", "writer", "Lj03/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lj03/a;Lma/c0;Z)V", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: k03.c */
/* loaded from: classes3.dex */
public final class C38583c {

    /* renamed from: a */
    @NotNull
    public static final C38583c f149223a = new C38583c();

    /* renamed from: a */
    public final void m115438a(@NotNull InterfaceC62145g writer, @NotNull CreateSocialSessionMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C84499f.f348222a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m107297b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("identityLoginType");
            C46463b.m146341e(C46463b.m146338b(C84494c0.f348217a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m107297b());
        }
        if (value.m107298c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("identitySocialType");
            C46463b.m146341e(C46463b.m146338b(C84502g0.f348225a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m107298c());
        }
        if (value.m107299d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("openIdConnectInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C84514m0.f348237a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m107299d());
        }
    }
}

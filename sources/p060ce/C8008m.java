package p060ce;

import be.RemoveCouponMutation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import nd0.C54501o6;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: RemoveCouponMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lce/m;", "", "<init>", "()V", "Lqa/g;", "writer", "Lbe/c;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lbe/c;Lma/c0;Z)V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ce.m */
/* loaded from: classes12.dex */
public final class C8008m {

    /* renamed from: a */
    @NotNull
    public static final C8008m f41252a = new C8008m();

    /* renamed from: a */
    public final void m33008a(@NotNull InterfaceC62145g writer, @NotNull RemoveCouponMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        if (value.m27939a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("checkoutURL");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m27939a());
        }
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("coupons");
        C46463b.m146337a(C46463b.m146340d(C54501o6.f216901a, false, 1, null)).toJson(writer, customScalarAdapters, value.m27941c());
        writer.mo193593r0("sessionId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSessionId());
        writer.mo193593r0("sessionToken");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSessionToken());
    }
}

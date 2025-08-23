package androidx.compose.material3;

import androidx.compose.foundation.InterfaceC1966l0;
import androidx.compose.foundation.InterfaceC2265p0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p305i0.C33433n;
import p396l2.C42759h;

/* compiled from: Ripple.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a0\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a0\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\"&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\f8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010\"(\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u000e\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\r\u0010\u0010\"\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m122960d2 = {"", "bounded", "Ll2/h;", "radius", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/foundation/p0;", "b", "(ZFJ)Landroidx/compose/foundation/p0;", "Landroidx/compose/foundation/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZFJLandroidx/compose/runtime/a;II)Landroidx/compose/foundation/l0;", "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "getLocalUseFallbackRippleImplementation", "()Ln0/u1;", "getLocalUseFallbackRippleImplementation$annotations", "()V", "LocalUseFallbackRippleImplementation", "Landroidx/compose/material3/l0;", "getLocalRippleConfiguration$annotations", "LocalRippleConfiguration", "Landroidx/compose/material3/o0;", "Landroidx/compose/material3/o0;", "DefaultBoundedRipple", "d", "DefaultUnboundedRipple", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.n0 */
/* loaded from: classes.dex */
public final class C2982n0 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<Boolean> f17163a = C53482q.m167590f(b.f17168d);

    /* renamed from: b */
    @NotNull
    public static final AbstractC53500u1<RippleConfiguration> f17164b = C53482q.m167588d(null, a.f17167d, 1, null);

    /* renamed from: c */
    @NotNull
    public static final C2985o0 f17165c;

    /* renamed from: d */
    @NotNull
    public static final C2985o0 f17166d;

    /* compiled from: Ripple.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material3/l0;", "g", "()Landroidx/compose/material3/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.n0$a */
    public static final class a extends Lambda implements Function0<RippleConfiguration> {

        /* renamed from: d */
        public static final a f17167d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final RippleConfiguration invoke() {
            return new RippleConfiguration(0L, null, 3, null);
        }
    }

    /* compiled from: Ripple.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.n0$b */
    public static final class b extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public static final b f17168d = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    static {
        C42759h.Companion companion = C42759h.INSTANCE;
        float fM134772c = companion.m134772c();
        Color.Companion companion2 = Color.INSTANCE;
        f17165c = new C2985o0(true, fM134772c, companion2.m13138h(), (DefaultConstructorMarker) null);
        f17166d = new C2985o0(false, companion.m134772c(), companion2.m13138h(), (DefaultConstructorMarker) null);
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC53500u1<RippleConfiguration> m11977a() {
        return f17164b;
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC2265p0 m11978b(boolean z14, float f14, long j14) {
        return (C42759h.m134764r(f14, C42759h.INSTANCE.m134772c()) && Color.m13122p(j14, Color.INSTANCE.m13138h())) ? z14 ? f17165c : f17166d : new C2985o0(z14, f14, j14, (DefaultConstructorMarker) null);
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC1966l0 m11979c(boolean z14, float f14, long j14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC1966l0 interfaceC1966l0M11978b;
        if ((i15 & 1) != 0) {
            z14 = true;
        }
        boolean z15 = z14;
        if ((i15 & 2) != 0) {
            f14 = C42759h.INSTANCE.m134772c();
        }
        float f15 = f14;
        if ((i15 & 4) != 0) {
            j14 = Color.INSTANCE.m13138h();
        }
        long j15 = j14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1315814667, i14, -1, "androidx.compose.material3.rippleOrFallbackImplementation (Ripple.kt:230)");
        }
        interfaceC3048a.mo12271u(-1280632857);
        if (((Boolean) interfaceC3048a.mo12231e(f17163a)).booleanValue()) {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC1966l0M11978b = C33433n.m99079f(z15, f15, j15, interfaceC3048a2, i14 & 1022, 0);
        } else {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC1966l0M11978b = m11978b(z15, f15, j15);
        }
        interfaceC3048a2.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC1966l0M11978b;
    }
}

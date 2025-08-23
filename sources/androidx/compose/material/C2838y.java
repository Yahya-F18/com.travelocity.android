package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Colors.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0088\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001c\u0010\u0011\u001a\u00020\u0000*\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001a\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\" \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0015\u0010 \u001a\u00020\u0000*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", "primary", "primaryVariant", "secondary", "secondaryVariant", "background", "surface", "error", "onPrimary", "onSecondary", "onBackground", "onSurface", "onError", "Landroidx/compose/material/x;", "e", "(JJJJJJJJJJJJ)Landroidx/compose/material/x;", "backgroundColor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/x;J)J", "b", "(JLandroidx/compose/runtime/a;I)J", "other", "", "g", "(Landroidx/compose/material/x;Landroidx/compose/material/x;)V", "Ln0/u1;", "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln0/u1;", "LocalColors", "d", "(Landroidx/compose/material/x;)J", "primarySurface", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.y */
/* loaded from: classes.dex */
public final class C2838y {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<Colors> f15896a = C53482q.m167590f(a.f15897d);

    /* compiled from: Colors.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material/x;", "g", "()Landroidx/compose/material/x;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.y$a */
    public static final class a extends Lambda implements Function0<Colors> {

        /* renamed from: d */
        public static final a f15897d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Colors invoke() {
            return C2838y.m11336f(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, null);
        }
    }

    /* renamed from: a */
    public static final long m11331a(@NotNull Colors colors, long j14) {
        return Color.m13122p(j14, colors.m11284j()) ? colors.m11281g() : Color.m13122p(j14, colors.m11285k()) ? colors.m11281g() : Color.m13122p(j14, colors.m11286l()) ? colors.m11282h() : Color.m13122p(j14, colors.m11287m()) ? colors.m11282h() : Color.m13122p(j14, colors.m11277c()) ? colors.m11279e() : Color.m13122p(j14, colors.m11288n()) ? colors.m11283i() : Color.m13122p(j14, colors.m11278d()) ? colors.m11280f() : Color.INSTANCE.m13138h();
    }

    /* renamed from: b */
    public static final long m11332b(long j14, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(441849991, i14, -1, "androidx.compose.material.contentColorFor (Colors.kt:296)");
        }
        interfaceC3048a.mo12271u(-702395103);
        long jM11331a = m11331a(C2835x1.f15803a.m11305a(interfaceC3048a, 6), j14);
        if (jM11331a == 16) {
            jM11331a = ((Color) interfaceC3048a.mo12231e(C2746h0.m10846a())).getValue();
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM11331a;
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC53500u1<Colors> m11333c() {
        return f15896a;
    }

    /* renamed from: d */
    public static final long m11334d(@NotNull Colors colors) {
        return colors.m11289o() ? colors.m11284j() : colors.m11288n();
    }

    @NotNull
    /* renamed from: e */
    public static final Colors m11335e(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, long j28, long j29) {
        return new Colors(j14, j15, j16, j17, j18, j19, j24, j25, j26, j27, j28, j29, true, null);
    }

    /* renamed from: f */
    public static /* synthetic */ Colors m11336f(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, long j28, long j29, int i14, Object obj) {
        long jColor = (i14 & 1) != 0 ? ColorKt.Color(4284612846L) : j14;
        long jColor2 = (i14 & 2) != 0 ? ColorKt.Color(4281794739L) : j15;
        long jColor3 = (i14 & 4) != 0 ? ColorKt.Color(4278442694L) : j16;
        long jColor4 = (i14 & 8) != 0 ? ColorKt.Color(4278290310L) : j17;
        long jM13139i = (i14 & 16) != 0 ? Color.INSTANCE.m13139i() : j18;
        long jM13139i2 = (i14 & 32) != 0 ? Color.INSTANCE.m13139i() : j19;
        long jColor5 = (i14 & 64) != 0 ? ColorKt.Color(4289724448L) : j24;
        long jM13139i3 = (i14 & 128) != 0 ? Color.INSTANCE.m13139i() : j25;
        long j34 = jColor;
        long jM13131a = (i14 & 256) != 0 ? Color.INSTANCE.m13131a() : j26;
        long jM13131a2 = (i14 & 512) != 0 ? Color.INSTANCE.m13131a() : j27;
        long jM13131a3 = (i14 & 1024) != 0 ? Color.INSTANCE.m13131a() : j28;
        if ((i14 & 2048) != 0) {
            j29 = Color.INSTANCE.m13139i();
        }
        return m11335e(j34, jColor2, jColor3, jColor4, jM13139i, jM13139i2, jColor5, jM13139i3, jM13131a, jM13131a2, jM13131a3, j29);
    }

    /* renamed from: g */
    public static final void m11337g(@NotNull Colors colors, @NotNull Colors colors2) {
        colors.m11298x(colors2.m11284j());
        colors.m11299y(colors2.m11285k());
        colors.m11300z(colors2.m11286l());
        colors.m11274A(colors2.m11287m());
        colors.m11290p(colors2.m11277c());
        colors.m11275B(colors2.m11288n());
        colors.m11291q(colors2.m11278d());
        colors.m11295u(colors2.m11281g());
        colors.m11296v(colors2.m11282h());
        colors.m11293s(colors2.m11279e());
        colors.m11297w(colors2.m11283i());
        colors.m11294t(colors2.m11280f());
        colors.m11292r(colors2.m11289o());
    }
}

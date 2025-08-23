package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.C53493s2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Colors.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0092\u0001\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R1\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR1\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR1\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR1\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR1\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b'\u0010\u0019\u001a\u0004\b!\u0010\u001b\"\u0004\b(\u0010\u001dR1\u0010\b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010\u001dR1\u0010\t\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b$\u0010\u001b\"\u0004\b-\u0010\u001dR1\u0010\n\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b.\u0010\u0019\u001a\u0004\b,\u0010\u001b\"\u0004\b/\u0010\u001dR1\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b0\u0010\u0019\u001a\u0004\b.\u0010\u001b\"\u0004\b1\u0010\u001dR1\u0010\f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b'\u0010\u001b\"\u0004\b2\u0010\u001dR1\u0010\r\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b0\u0010\u001b\"\u0004\b3\u0010\u001dR1\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\"\u0010\u0019\u001a\u0004\b)\u0010\u001b\"\u0004\b4\u0010\u001dR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0019\u001a\u0004\b5\u00106\"\u0004\b7\u00108\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, m122960d2 = {"Landroidx/compose/material/x;", "", "Landroidx/compose/ui/graphics/Color;", "primary", "primaryVariant", "secondary", "secondaryVariant", "background", "surface", "error", "onPrimary", "onSecondary", "onBackground", "onSurface", "onError", "", "isLight", "<init>", "(JJJJJJJJJJJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJJJJJJJJJJJZ)Landroidx/compose/material/x;", "", "toString", "()Ljava/lang/String;", "<set-?>", "Ln0/i1;", "j", "()J", "x", "(J)V", "b", "k", "y", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "l", "z", "d", "m", "A", "e", "p", PhoneLaunchActivity.TAG, "n", "B", "g", "q", "h", "u", "i", Defaults.ABLY_VERSION_PARAM, "s", "w", "t", "o", "()Z", "r", "(Z)V", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.x, reason: from toString */
/* loaded from: classes.dex */
public final class Colors {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 primary;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 primaryVariant;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 secondary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 secondaryVariant;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 background;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 surface;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 error;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onPrimary;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onSecondary;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onBackground;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onSurface;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onError;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isLight;

    public /* synthetic */ Colors(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, long j28, long j29, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16, j17, j18, j19, j24, j25, j26, j27, j28, j29, z14);
    }

    /* renamed from: A */
    public final void m11274A(long j14) {
        this.secondaryVariant.setValue(Color.m13116j(j14));
    }

    /* renamed from: B */
    public final void m11275B(long j14) {
        this.surface.setValue(Color.m13116j(j14));
    }

    @NotNull
    /* renamed from: a */
    public final Colors m11276a(long primary, long primaryVariant, long secondary, long secondaryVariant, long background, long surface, long error, long onPrimary, long onSecondary, long onBackground, long onSurface, long onError, boolean isLight) {
        return new Colors(primary, primaryVariant, secondary, secondaryVariant, background, surface, error, onPrimary, onSecondary, onBackground, onSurface, onError, isLight, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final long m11277c() {
        return ((Color) this.background.getValue()).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public final long m11278d() {
        return ((Color) this.error.getValue()).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final long m11279e() {
        return ((Color) this.onBackground.getValue()).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final long m11280f() {
        return ((Color) this.onError.getValue()).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final long m11281g() {
        return ((Color) this.onPrimary.getValue()).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public final long m11282h() {
        return ((Color) this.onSecondary.getValue()).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final long m11283i() {
        return ((Color) this.onSurface.getValue()).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final long m11284j() {
        return ((Color) this.primary.getValue()).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public final long m11285k() {
        return ((Color) this.primaryVariant.getValue()).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public final long m11286l() {
        return ((Color) this.secondary.getValue()).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public final long m11287m() {
        return ((Color) this.secondaryVariant.getValue()).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public final long m11288n() {
        return ((Color) this.surface.getValue()).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public final boolean m11289o() {
        return ((Boolean) this.isLight.getValue()).booleanValue();
    }

    /* renamed from: p */
    public final void m11290p(long j14) {
        this.background.setValue(Color.m13116j(j14));
    }

    /* renamed from: q */
    public final void m11291q(long j14) {
        this.error.setValue(Color.m13116j(j14));
    }

    /* renamed from: r */
    public final void m11292r(boolean z14) {
        this.isLight.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public final void m11293s(long j14) {
        this.onBackground.setValue(Color.m13116j(j14));
    }

    /* renamed from: t */
    public final void m11294t(long j14) {
        this.onError.setValue(Color.m13116j(j14));
    }

    @NotNull
    public String toString() {
        return "Colors(primary=" + ((Object) Color.m13129w(m11284j())) + ", primaryVariant=" + ((Object) Color.m13129w(m11285k())) + ", secondary=" + ((Object) Color.m13129w(m11286l())) + ", secondaryVariant=" + ((Object) Color.m13129w(m11287m())) + ", background=" + ((Object) Color.m13129w(m11277c())) + ", surface=" + ((Object) Color.m13129w(m11288n())) + ", error=" + ((Object) Color.m13129w(m11278d())) + ", onPrimary=" + ((Object) Color.m13129w(m11281g())) + ", onSecondary=" + ((Object) Color.m13129w(m11282h())) + ", onBackground=" + ((Object) Color.m13129w(m11279e())) + ", onSurface=" + ((Object) Color.m13129w(m11283i())) + ", onError=" + ((Object) Color.m13129w(m11280f())) + ", isLight=" + m11289o() + ')';
    }

    /* renamed from: u */
    public final void m11295u(long j14) {
        this.onPrimary.setValue(Color.m13116j(j14));
    }

    /* renamed from: v */
    public final void m11296v(long j14) {
        this.onSecondary.setValue(Color.m13116j(j14));
    }

    /* renamed from: w */
    public final void m11297w(long j14) {
        this.onSurface.setValue(Color.m13116j(j14));
    }

    /* renamed from: x */
    public final void m11298x(long j14) {
        this.primary.setValue(Color.m13116j(j14));
    }

    /* renamed from: y */
    public final void m11299y(long j14) {
        this.primaryVariant.setValue(Color.m13116j(j14));
    }

    /* renamed from: z */
    public final void m11300z(long j14) {
        this.secondary.setValue(Color.m13116j(j14));
    }

    public Colors(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, long j28, long j29, boolean z14) {
        this.primary = C53493s2.m167623j(Color.m13116j(j14), C53493s2.m167633t());
        this.primaryVariant = C53493s2.m167623j(Color.m13116j(j15), C53493s2.m167633t());
        this.secondary = C53493s2.m167623j(Color.m13116j(j16), C53493s2.m167633t());
        this.secondaryVariant = C53493s2.m167623j(Color.m13116j(j17), C53493s2.m167633t());
        this.background = C53493s2.m167623j(Color.m13116j(j18), C53493s2.m167633t());
        this.surface = C53493s2.m167623j(Color.m13116j(j19), C53493s2.m167633t());
        this.error = C53493s2.m167623j(Color.m13116j(j24), C53493s2.m167633t());
        this.onPrimary = C53493s2.m167623j(Color.m13116j(j25), C53493s2.m167633t());
        this.onSecondary = C53493s2.m167623j(Color.m13116j(j26), C53493s2.m167633t());
        this.onBackground = C53493s2.m167623j(Color.m13116j(j27), C53493s2.m167633t());
        this.onSurface = C53493s2.m167623j(Color.m13116j(j28), C53493s2.m167633t());
        this.onError = C53493s2.m167623j(Color.m13116j(j29), C53493s2.m167633t());
        this.isLight = C53493s2.m167623j(Boolean.valueOf(z14), C53493s2.m167633t());
    }
}

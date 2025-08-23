package androidx.compose.p019ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidPaint.android.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0013\u0010\b\u001a\u00060\u0002j\u0002`\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001e\u0010\u0014\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R.\u0010!\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010%\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010#\"\u0004\b\u0012\u0010$R*\u0010'\u001a\u00020&2\u0006\u0010'\u001a\u00020&8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0016\u0010(\"\u0004\b)\u0010*R*\u0010/\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u00103\u001a\u0002002\u0006\u0010\u001a\u001a\u0002008V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R$\u00106\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u0010#\"\u0004\b5\u0010$R*\u0010:\u001a\u0002072\u0006\u0010\u001a\u001a\u0002078V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b8\u0010,\"\u0004\b9\u0010.R*\u0010>\u001a\u00020;2\u0006\u0010\u001a\u001a\u00020;8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b<\u0010,\"\u0004\b=\u0010.R$\u0010A\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b?\u0010#\"\u0004\b@\u0010$R*\u0010E\u001a\u00020B2\u0006\u0010\u001a\u001a\u00020B8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bC\u0010,\"\u0004\bD\u0010.R4\u0010J\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00112\u000e\u0010\u001a\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010N\u001a\u0004\u0018\u00010\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u00158V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010K\"\u0004\bL\u0010M\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006O"}, m122960d2 = {"Landroidx/compose/ui/graphics/j;", "Landroidx/compose/ui/graphics/j1;", "Landroid/graphics/Paint;", "internalPaint", "<init>", "(Landroid/graphics/Paint;)V", "()V", "Landroidx/compose/ui/graphics/NativePaint;", Defaults.ABLY_VERSION_PARAM, "()Landroid/graphics/Paint;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/w;", "b", "I", "_blendMode", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/graphics/Shader;", "internalShader", "Landroidx/compose/ui/graphics/j0;", "d", "Landroidx/compose/ui/graphics/j0;", "internalColorFilter", "Landroidx/compose/ui/graphics/m1;", "value", "e", "Landroidx/compose/ui/graphics/m1;", "D", "()Landroidx/compose/ui/graphics/m1;", "C", "(Landroidx/compose/ui/graphics/m1;)V", "pathEffect", "", "()F", "(F)V", "alpha", "Landroidx/compose/ui/graphics/Color;", "color", "()J", "s", "(J)V", "n", "()I", "B", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/k1;", "getStyle-TiuSbCo", "y", "style", "A", "z", "strokeWidth", "Landroidx/compose/ui/graphics/h2;", "q", "o", "strokeCap", "Landroidx/compose/ui/graphics/i2;", "t", "r", "strokeJoin", "u", "x", "strokeMiterLimit", "Landroidx/compose/ui/graphics/u0;", "G", "p", "filterQuality", "w", "()Landroid/graphics/Shader;", "E", "(Landroid/graphics/Shader;)V", "shader", "()Landroidx/compose/ui/graphics/j0;", "F", "(Landroidx/compose/ui/graphics/j0;)V", "colorFilter", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.j */
/* loaded from: classes.dex */
public final class C3185j implements InterfaceC3187j1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Paint internalPaint;

    /* renamed from: b, reason: from kotlin metadata */
    public int _blendMode;

    /* renamed from: c, reason: from kotlin metadata */
    public Shader internalShader;

    /* renamed from: d, reason: from kotlin metadata */
    public C3186j0 internalColorFilter;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC3199m1 pathEffect;

    public C3185j(@NotNull Paint paint) {
        this.internalPaint = paint;
        this._blendMode = C3237w.INSTANCE.m13724B();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: A */
    public float mo13390A() {
        return C3189k.m13426i(this.internalPaint);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: B */
    public void mo13391B(int i14) {
        if (C3237w.m13694E(this._blendMode, i14)) {
            return;
        }
        this._blendMode = i14;
        C3189k.m13429l(this.internalPaint, i14);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: C */
    public void mo13392C(InterfaceC3199m1 interfaceC3199m1) {
        C3189k.m13433p(this.internalPaint, interfaceC3199m1);
        this.pathEffect = interfaceC3199m1;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: D, reason: from getter */
    public InterfaceC3199m1 getPathEffect() {
        return this.pathEffect;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: E */
    public void mo13394E(Shader shader) {
        this.internalShader = shader;
        C3189k.m13434q(this.internalPaint, shader);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: F */
    public void mo13395F(C3186j0 c3186j0) {
        this.internalColorFilter = c3186j0;
        C3189k.m13431n(this.internalPaint, c3186j0);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: G */
    public int mo13396G() {
        return C3189k.m13422e(this.internalPaint);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: a */
    public float mo13397a() {
        return C3189k.m13420c(this.internalPaint);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: b, reason: from getter */
    public C3186j0 getInternalColorFilter() {
        return this.internalColorFilter;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: c */
    public void mo13399c(float f14) {
        C3189k.m13428k(this.internalPaint, f14);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: d */
    public long mo13400d() {
        return C3189k.m13421d(this.internalPaint);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: n, reason: from getter */
    public int get_blendMode() {
        return this._blendMode;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: o */
    public void mo13402o(int i14) {
        C3189k.m13435r(this.internalPaint, i14);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: p */
    public void mo13403p(int i14) {
        C3189k.m13432o(this.internalPaint, i14);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: q */
    public int mo13404q() {
        return C3189k.m13423f(this.internalPaint);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: r */
    public void mo13405r(int i14) {
        C3189k.m13436s(this.internalPaint, i14);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: s */
    public void mo13406s(long j14) {
        C3189k.m13430m(this.internalPaint, j14);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: t */
    public int mo13407t() {
        return C3189k.m13424g(this.internalPaint);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: u */
    public float mo13408u() {
        return C3189k.m13425h(this.internalPaint);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    @NotNull
    /* renamed from: v, reason: from getter */
    public Paint getInternalPaint() {
        return this.internalPaint;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: w, reason: from getter */
    public Shader getInternalShader() {
        return this.internalShader;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: x */
    public void mo13411x(float f14) {
        C3189k.m13437t(this.internalPaint, f14);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: y */
    public void mo13412y(int i14) {
        C3189k.m13439v(this.internalPaint, i14);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3187j1
    /* renamed from: z */
    public void mo13413z(float f14) {
        C3189k.m13438u(this.internalPaint, f14);
    }

    public C3185j() {
        this(C3189k.m13427j());
    }
}

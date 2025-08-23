package androidx.compose.p019ui.graphics;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p396l2.C42757f;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: GraphicsLayerScope.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0003R\"\u0010\u000e\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R*\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R*\u0010#\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010\u0012\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R*\u0010&\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0012\u001a\u0004\b%\u0010\u0014\"\u0004\b\u0011\u0010\u0016R*\u0010)\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R0\u00100\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020*8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b+\u0010\u0019\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R0\u00102\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020*8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b1\u0010-\"\u0004\b\u0012\u0010/R*\u00103\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0012\u001a\u0004\b\t\u0010\u0014\"\u0004\b\u001c\u0010\u0016R*\u00106\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0012\u001a\u0004\b5\u0010\u0014\"\u0004\b \u0010\u0016R*\u00109\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0012\u001a\u0004\b8\u0010\u0014\"\u0004\b$\u0010\u0016R*\u0010<\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0012\u001a\u0004\b;\u0010\u0014\"\u0004\b\u0018\u0010\u0016R0\u0010A\u001a\u00020=2\u0006\u0010\u0010\u001a\u00020=8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b>\u0010\u0019\u001a\u0004\b?\u0010-\"\u0004\b@\u0010/R*\u0010H\u001a\u00020B2\u0006\u0010\u0010\u001a\u00020B8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010O\u001a\u00020I2\u0006\u0010\u0010\u001a\u00020I8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR0\u0010R\u001a\u00020P2\u0006\u0010\u0010\u001a\u00020P8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bM\u0010\t\u001a\u0004\bQ\u0010\u000b\"\u0004\b:\u0010\rR(\u0010U\u001a\u00020S8\u0016@\u0016X\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b(\u0010\u0019\u001a\u0004\b\b\u0010-\"\u0004\bT\u0010/R\"\u0010\\\u001a\u00020V8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010d\u001a\u00020]8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR.\u0010k\u001a\u0004\u0018\u00010e2\b\u0010\u0010\u001a\u0004\u0018\u00010e8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\b+\u0010jR.\u0010r\u001a\u0004\u0018\u00010l2\b\u0010m\u001a\u0004\u0018\u00010l8\u0000@AX\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010n\u001a\u0004\bJ\u0010o\"\u0004\bp\u0010qR\u0014\u0010t\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bs\u0010\u0014R\u0014\u0010v\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bu\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006w"}, m122960d2 = {"Landroidx/compose/ui/graphics/a2;", "Landroidx/compose/ui/graphics/z0;", "<init>", "()V", "", "m0", "y0", "", "d", "I", "O", "()I", "setMutatedFields$ui_release", "(I)V", "mutatedFields", "", "value", "e", "F", "H", "()F", "j", "(F)V", "scaleX", PhoneLaunchActivity.TAG, "J", "l", "scaleY", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "alpha", "h", "z", "m", "translationX", "i", "y", "translationY", "i0", "u", "shadowElevation", "Landroidx/compose/ui/graphics/Color;", "k", "r", "()J", "E", "(J)V", "ambientShadowColor", "l0", "spotShadowColor", "rotationX", "n", "C", "rotationY", "o", "D", "rotationZ", "p", "s", "cameraDistance", "Landroidx/compose/ui/graphics/n2;", "q", "Q0", "W", "transformOrigin", "Landroidx/compose/ui/graphics/f2;", "Landroidx/compose/ui/graphics/f2;", "k0", "()Landroidx/compose/ui/graphics/f2;", "r0", "(Landroidx/compose/ui/graphics/f2;)V", "shape", "", "Z", Defaults.ABLY_VERSION_PARAM, "()Z", "t", "(Z)V", "clip", "Landroidx/compose/ui/graphics/t0;", "G", "compositingStrategy", "Ld1/m;", "s0", "size", "Ll2/d;", "Ll2/d;", "L", "()Ll2/d;", "o0", "(Ll2/d;)V", "graphicsDensity", "Ll2/t;", "w", "Ll2/t;", "M", "()Ll2/t;", "p0", "(Ll2/t;)V", "layoutDirection", "Landroidx/compose/ui/graphics/t1;", "x", "Landroidx/compose/ui/graphics/t1;", "d0", "()Landroidx/compose/ui/graphics/t1;", "(Landroidx/compose/ui/graphics/t1;)V", "renderEffect", "Landroidx/compose/ui/graphics/h1;", "<set-?>", "Landroidx/compose/ui/graphics/h1;", "()Landroidx/compose/ui/graphics/h1;", "setOutline$ui_release", "(Landroidx/compose/ui/graphics/h1;)V", "outline", "getDensity", "density", "t1", "fontScale", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.a2 */
/* loaded from: classes.dex */
public final class C3152a2 implements InterfaceC3247z0 {

    /* renamed from: d, reason: from kotlin metadata */
    public int mutatedFields;

    /* renamed from: h, reason: from kotlin metadata */
    public float translationX;

    /* renamed from: i, reason: from kotlin metadata */
    public float translationY;

    /* renamed from: j, reason: from kotlin metadata */
    public float shadowElevation;

    /* renamed from: m, reason: from kotlin metadata */
    public float rotationX;

    /* renamed from: n, reason: from kotlin metadata */
    public float rotationY;

    /* renamed from: o, reason: from kotlin metadata */
    public float rotationZ;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean clip;

    /* renamed from: x, reason: from kotlin metadata */
    public AbstractC3223t1 renderEffect;

    /* renamed from: y, reason: from kotlin metadata */
    public AbstractC3179h1 outline;

    /* renamed from: e, reason: from kotlin metadata */
    public float scaleX = 1.0f;

    /* renamed from: f, reason: from kotlin metadata */
    public float scaleY = 1.0f;

    /* renamed from: g, reason: from kotlin metadata */
    public float alpha = 1.0f;

    /* renamed from: k, reason: from kotlin metadata */
    public long ambientShadowColor = C3151a1.m13146a();

    /* renamed from: l, reason: from kotlin metadata */
    public long spotShadowColor = C3151a1.m13146a();

    /* renamed from: p, reason: from kotlin metadata */
    public float cameraDistance = 8.0f;

    /* renamed from: q, reason: from kotlin metadata */
    public long transformOrigin = C3204n2.INSTANCE.m13515a();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3172f2 shape = C3220s1.m13574a();

    /* renamed from: t, reason: from kotlin metadata */
    public int compositingStrategy = C3222t0.INSTANCE.m13587a();

    /* renamed from: u, reason: from kotlin metadata */
    public long size = C21067m.INSTANCE.m61974a();

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public InterfaceC42755d graphicsDensity = C42757f.m134756b(1.0f, 0.0f, 2, null);

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public EnumC42771t layoutDirection = EnumC42771t.Ltr;

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: C, reason: from getter */
    public float getRotationY() {
        return this.rotationY;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: D, reason: from getter */
    public float getRotationZ() {
        return this.rotationZ;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: E */
    public void mo13149E(long j14) {
        if (Color.m13122p(this.ambientShadowColor, j14)) {
            return;
        }
        this.mutatedFields |= 64;
        this.ambientShadowColor = j14;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: F */
    public void mo13150F(long j14) {
        if (Color.m13122p(this.spotShadowColor, j14)) {
            return;
        }
        this.mutatedFields |= 128;
        this.spotShadowColor = j14;
    }

    /* renamed from: G, reason: from getter */
    public int getCompositingStrategy() {
        return this.compositingStrategy;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: H, reason: from getter */
    public float getScaleX() {
        return this.scaleX;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: I, reason: from getter */
    public float getRotationX() {
        return this.rotationX;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: J, reason: from getter */
    public float getScaleY() {
        return this.scaleY;
    }

    @NotNull
    /* renamed from: L, reason: from getter */
    public final InterfaceC42755d getGraphicsDensity() {
        return this.graphicsDensity;
    }

    @NotNull
    /* renamed from: M, reason: from getter */
    public final EnumC42771t getLayoutDirection() {
        return this.layoutDirection;
    }

    /* renamed from: O, reason: from getter */
    public final int getMutatedFields() {
        return this.mutatedFields;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: Q0, reason: from getter */
    public long getTransformOrigin() {
        return this.transformOrigin;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: W */
    public void mo13159W(long j14) {
        if (C3204n2.m13509e(this.transformOrigin, j14)) {
            return;
        }
        this.mutatedFields |= 4096;
        this.transformOrigin = j14;
    }

    /* renamed from: Z, reason: from getter */
    public final AbstractC3179h1 getOutline() {
        return this.outline;
    }

    /* renamed from: a, reason: from getter */
    public float getAlpha() {
        return this.alpha;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: c */
    public void mo13162c(float f14) {
        if (this.alpha == f14) {
            return;
        }
        this.mutatedFields |= 4;
        this.alpha = f14;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: d, reason: from getter */
    public long getSize() {
        return this.size;
    }

    /* renamed from: d0, reason: from getter */
    public AbstractC3223t1 getRenderEffect() {
        return this.renderEffect;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: e */
    public void mo13165e(float f14) {
        if (this.translationY == f14) {
            return;
        }
        this.mutatedFields |= 16;
        this.translationY = f14;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: f */
    public void mo13166f(float f14) {
        if (this.cameraDistance == f14) {
            return;
        }
        this.mutatedFields |= 2048;
        this.cameraDistance = f14;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: g */
    public void mo13167g(float f14) {
        if (this.rotationX == f14) {
            return;
        }
        this.mutatedFields |= 256;
        this.rotationX = f14;
    }

    @Override // p396l2.InterfaceC42755d
    public float getDensity() {
        return this.graphicsDensity.getDensity();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: h */
    public void mo13168h(float f14) {
        if (this.rotationY == f14) {
            return;
        }
        this.mutatedFields |= 512;
        this.rotationY = f14;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: i */
    public void mo13169i(float f14) {
        if (this.rotationZ == f14) {
            return;
        }
        this.mutatedFields |= 1024;
        this.rotationZ = f14;
    }

    /* renamed from: i0, reason: from getter */
    public float getShadowElevation() {
        return this.shadowElevation;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: j */
    public void mo13171j(float f14) {
        if (this.scaleX == f14) {
            return;
        }
        this.mutatedFields |= 1;
        this.scaleX = f14;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: k */
    public void mo13172k(AbstractC3223t1 abstractC3223t1) {
        if (Intrinsics.m123810e(this.renderEffect, abstractC3223t1)) {
            return;
        }
        this.mutatedFields |= 131072;
        this.renderEffect = abstractC3223t1;
    }

    @NotNull
    /* renamed from: k0, reason: from getter */
    public InterfaceC3172f2 getShape() {
        return this.shape;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: l */
    public void mo13174l(float f14) {
        if (this.scaleY == f14) {
            return;
        }
        this.mutatedFields |= 2;
        this.scaleY = f14;
    }

    /* renamed from: l0, reason: from getter */
    public long getSpotShadowColor() {
        return this.spotShadowColor;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: m */
    public void mo13176m(float f14) {
        if (this.translationX == f14) {
            return;
        }
        this.mutatedFields |= 8;
        this.translationX = f14;
    }

    /* renamed from: m0 */
    public final void m13177m0() {
        mo13171j(1.0f);
        mo13174l(1.0f);
        mo13162c(1.0f);
        mo13176m(0.0f);
        mo13165e(0.0f);
        mo13186u(0.0f);
        mo13149E(C3151a1.m13146a());
        mo13150F(C3151a1.m13146a());
        mo13167g(0.0f);
        mo13168h(0.0f);
        mo13169i(0.0f);
        mo13166f(8.0f);
        mo13159W(C3204n2.INSTANCE.m13515a());
        mo13182r0(C3220s1.m13574a());
        mo13185t(false);
        mo13172k(null);
        mo13179p(C3222t0.INSTANCE.m13587a());
        m13184s0(C21067m.INSTANCE.m61974a());
        this.outline = null;
        this.mutatedFields = 0;
    }

    /* renamed from: o0 */
    public final void m13178o0(@NotNull InterfaceC42755d interfaceC42755d) {
        this.graphicsDensity = interfaceC42755d;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: p */
    public void mo13179p(int i14) {
        if (C3222t0.m13583g(this.compositingStrategy, i14)) {
            return;
        }
        this.mutatedFields |= 32768;
        this.compositingStrategy = i14;
    }

    /* renamed from: p0 */
    public final void m13180p0(@NotNull EnumC42771t enumC42771t) {
        this.layoutDirection = enumC42771t;
    }

    /* renamed from: r, reason: from getter */
    public long getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: r0 */
    public void mo13182r0(@NotNull InterfaceC3172f2 interfaceC3172f2) {
        if (Intrinsics.m123810e(this.shape, interfaceC3172f2)) {
            return;
        }
        this.mutatedFields |= Segment.SIZE;
        this.shape = interfaceC3172f2;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: s, reason: from getter */
    public float getCameraDistance() {
        return this.cameraDistance;
    }

    /* renamed from: s0 */
    public void m13184s0(long j14) {
        this.size = j14;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: t */
    public void mo13185t(boolean z14) {
        if (this.clip != z14) {
            this.mutatedFields |= Http2.INITIAL_MAX_FRAME_SIZE;
            this.clip = z14;
        }
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: t1 */
    public float getFontScale() {
        return this.graphicsDensity.getFontScale();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: u */
    public void mo13186u(float f14) {
        if (this.shadowElevation == f14) {
            return;
        }
        this.mutatedFields |= 32;
        this.shadowElevation = f14;
    }

    /* renamed from: v, reason: from getter */
    public boolean getClip() {
        return this.clip;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: y, reason: from getter */
    public float getTranslationY() {
        return this.translationY;
    }

    /* renamed from: y0 */
    public final void m13189y0() {
        this.outline = getShape().mo8675a(getSize(), this.layoutDirection, this.graphicsDensity);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3247z0
    /* renamed from: z, reason: from getter */
    public float getTranslationX() {
        return this.translationX;
    }
}

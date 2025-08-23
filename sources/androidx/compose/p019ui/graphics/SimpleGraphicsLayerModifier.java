package androidx.compose.p019ui.graphics;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.AbstractC3386l;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p501p1.C59269h;
import p501p1.C59293p0;
import p501p1.InterfaceC59308x;

/* compiled from: GraphicsLayerModifier.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0093\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ&\u0010(\u001a\u00020%*\u00020 2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010-\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010-\u001a\u0004\b9\u0010/\"\u0004\b:\u00101R\"\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010-\u001a\u0004\b<\u0010/\"\u0004\b2\u00101R\"\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010-\u001a\u0004\b>\u0010/\"\u0004\b?\u00101R\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010-\u001a\u0004\b@\u0010/\"\u0004\b8\u00101R\"\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010-\u001a\u0004\bB\u0010/\"\u0004\b;\u00101R\"\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010-\u001a\u0004\bC\u0010/\"\u0004\b=\u00101R\"\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010-\u001a\u0004\bD\u0010/\"\u0004\b5\u00101R(\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bE\u00103\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bA\u0010ZR(\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b[\u00103\u001a\u0004\b\\\u0010G\"\u0004\b]\u0010IR(\u0010\u0018\u001a\u00020\u00168\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bD\u00103\u001a\u0004\b^\u0010G\"\u0004\b-\u0010IR(\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bT\u0010@\u001a\u0004\b_\u0010`\"\u0004\bP\u0010aR'\u0010f\u001a\u0013\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020\u001d0b¢\u0006\u0002\bd8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010eR\u0014\u0010h\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010S\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006i"}, m122960d2 = {"Landroidx/compose/ui/graphics/g2;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/n2;", "transformOrigin", "Landroidx/compose/ui/graphics/f2;", "shape", "", "clip", "Landroidx/compose/ui/graphics/t1;", "renderEffect", "Landroidx/compose/ui/graphics/Color;", "ambientShadowColor", "spotShadowColor", "Landroidx/compose/ui/graphics/t0;", "compositingStrategy", "<init>", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/f2;ZLandroidx/compose/ui/graphics/t1;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Q1", "()V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "", "toString", "()Ljava/lang/String;", "d", "F", "H", "()F", "j", "(F)V", "e", "J", "l", PhoneLaunchActivity.TAG, "I1", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "z", "m", "h", "y", "i", "N1", "u", "I", "k", "C", "D", "s", "n", "Q0", "()J", "W", "(J)V", "o", "Landroidx/compose/ui/graphics/f2;", "O1", "()Landroidx/compose/ui/graphics/f2;", "r0", "(Landroidx/compose/ui/graphics/f2;)V", "p", "Z", "K1", "()Z", "t", "(Z)V", "q", "Landroidx/compose/ui/graphics/t1;", "M1", "()Landroidx/compose/ui/graphics/t1;", "(Landroidx/compose/ui/graphics/t1;)V", "r", "J1", "E", "P1", "L1", "()I", "(I)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "layerBlock", "getShouldAutoInvalidate", "shouldAutoInvalidate", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.g2, reason: from toString */
/* loaded from: classes.dex */
public final class SimpleGraphicsLayerModifier extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public float scaleX;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public float scaleY;

    /* renamed from: f, reason: from kotlin metadata */
    public float alpha;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public float translationX;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public float translationY;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public float shadowElevation;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public float rotationX;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public float rotationY;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public float rotationZ;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public float cameraDistance;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public long transformOrigin;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public InterfaceC3172f2 shape;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public boolean clip;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public AbstractC3223t1 renderEffect;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public long ambientShadowColor;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public long spotShadowColor;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public int compositingStrategy;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC3247z0, Unit> layerBlock;

    /* compiled from: GraphicsLayerModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.graphics.g2$a */
    public static final class a extends Lambda implements Function1<InterfaceC3247z0, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m13339a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
            interfaceC3247z0.mo13171j(SimpleGraphicsLayerModifier.this.getScaleX());
            interfaceC3247z0.mo13174l(SimpleGraphicsLayerModifier.this.getScaleY());
            interfaceC3247z0.mo13162c(SimpleGraphicsLayerModifier.this.getAlpha());
            interfaceC3247z0.mo13176m(SimpleGraphicsLayerModifier.this.getTranslationX());
            interfaceC3247z0.mo13165e(SimpleGraphicsLayerModifier.this.getTranslationY());
            interfaceC3247z0.mo13186u(SimpleGraphicsLayerModifier.this.getShadowElevation());
            interfaceC3247z0.mo13167g(SimpleGraphicsLayerModifier.this.getRotationX());
            interfaceC3247z0.mo13168h(SimpleGraphicsLayerModifier.this.getRotationY());
            interfaceC3247z0.mo13169i(SimpleGraphicsLayerModifier.this.getRotationZ());
            interfaceC3247z0.mo13166f(SimpleGraphicsLayerModifier.this.getCameraDistance());
            interfaceC3247z0.mo13159W(SimpleGraphicsLayerModifier.this.getTransformOrigin());
            interfaceC3247z0.mo13182r0(SimpleGraphicsLayerModifier.this.getShape());
            interfaceC3247z0.mo13185t(SimpleGraphicsLayerModifier.this.getClip());
            interfaceC3247z0.mo13172k(SimpleGraphicsLayerModifier.this.getRenderEffect());
            interfaceC3247z0.mo13149E(SimpleGraphicsLayerModifier.this.getAmbientShadowColor());
            interfaceC3247z0.mo13150F(SimpleGraphicsLayerModifier.this.getSpotShadowColor());
            interfaceC3247z0.mo13179p(SimpleGraphicsLayerModifier.this.getCompositingStrategy());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
            m13339a(interfaceC3247z0);
            return Unit.f159932a;
        }
    }

    /* compiled from: GraphicsLayerModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.graphics.g2$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f18138d;

        /* renamed from: e */
        public final /* synthetic */ SimpleGraphicsLayerModifier f18139e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC3298c1 abstractC3298c1, SimpleGraphicsLayerModifier simpleGraphicsLayerModifier) {
            super(1);
            this.f18138d = abstractC3298c1;
            this.f18139e = simpleGraphicsLayerModifier;
        }

        /* renamed from: a */
        public final void m13340a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14011w(aVar, this.f18138d, 0, 0, 0.0f, this.f18139e.layerBlock, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m13340a(aVar);
            return Unit.f159932a;
        }
    }

    public /* synthetic */ SimpleGraphicsLayerModifier(float f14, float f15, float f16, float f17, float f18, float f19, float f24, float f25, float f26, float f27, long j14, InterfaceC3172f2 interfaceC3172f2, boolean z14, AbstractC3223t1 abstractC3223t1, long j15, long j16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, f16, f17, f18, f19, f24, f25, f26, f27, j14, interfaceC3172f2, z14, abstractC3223t1, j15, j16, i14);
    }

    /* renamed from: C, reason: from getter */
    public final float getRotationY() {
        return this.rotationY;
    }

    /* renamed from: D, reason: from getter */
    public final float getRotationZ() {
        return this.rotationZ;
    }

    /* renamed from: E */
    public final void m13306E(long j14) {
        this.ambientShadowColor = j14;
    }

    /* renamed from: F */
    public final void m13307F(long j14) {
        this.spotShadowColor = j14;
    }

    /* renamed from: H, reason: from getter */
    public final float getScaleX() {
        return this.scaleX;
    }

    /* renamed from: I, reason: from getter */
    public final float getRotationX() {
        return this.rotationX;
    }

    /* renamed from: I1, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    /* renamed from: J, reason: from getter */
    public final float getScaleY() {
        return this.scaleY;
    }

    /* renamed from: J1, reason: from getter */
    public final long getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    /* renamed from: K1, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    /* renamed from: L1, reason: from getter */
    public final int getCompositingStrategy() {
        return this.compositingStrategy;
    }

    /* renamed from: M1, reason: from getter */
    public final AbstractC3223t1 getRenderEffect() {
        return this.renderEffect;
    }

    /* renamed from: N1, reason: from getter */
    public final float getShadowElevation() {
        return this.shadowElevation;
    }

    @NotNull
    /* renamed from: O1, reason: from getter */
    public final InterfaceC3172f2 getShape() {
        return this.shape;
    }

    /* renamed from: P1, reason: from getter */
    public final long getSpotShadowColor() {
        return this.spotShadowColor;
    }

    /* renamed from: Q0, reason: from getter */
    public final long getTransformOrigin() {
        return this.transformOrigin;
    }

    /* renamed from: Q1 */
    public final void m13320Q1() {
        AbstractC3386l wrapped = C59269h.m185266h(this, C59293p0.m185387a(2)).getWrapped();
        if (wrapped != null) {
            wrapped.m14628A3(this.layerBlock, true);
        }
    }

    /* renamed from: W */
    public final void m13321W(long j14) {
        this.transformOrigin = j14;
    }

    /* renamed from: c */
    public final void m13322c(float f14) {
        this.alpha = f14;
    }

    /* renamed from: e */
    public final void m13323e(float f14) {
        this.translationY = f14;
    }

    /* renamed from: f */
    public final void m13324f(float f14) {
        this.cameraDistance = f14;
    }

    /* renamed from: g */
    public final void m13325g(float f14) {
        this.rotationX = f14;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    /* renamed from: h */
    public final void m13326h(float f14) {
        this.rotationY = f14;
    }

    /* renamed from: i */
    public final void m13327i(float f14) {
        this.rotationZ = f14;
    }

    /* renamed from: j */
    public final void m13328j(float f14) {
        this.scaleX = f14;
    }

    /* renamed from: k */
    public final void m13329k(AbstractC3223t1 abstractC3223t1) {
        this.renderEffect = abstractC3223t1;
    }

    /* renamed from: l */
    public final void m13330l(float f14) {
        this.scaleY = f14;
    }

    /* renamed from: m */
    public final void m13331m(float f14) {
        this.translationX = f14;
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new b(abstractC3298c1Mo14089Y0, this), 4, null);
    }

    /* renamed from: p */
    public final void m13332p(int i14) {
        this.compositingStrategy = i14;
    }

    /* renamed from: r0 */
    public final void m13333r0(@NotNull InterfaceC3172f2 interfaceC3172f2) {
        this.shape = interfaceC3172f2;
    }

    /* renamed from: s, reason: from getter */
    public final float getCameraDistance() {
        return this.cameraDistance;
    }

    /* renamed from: t */
    public final void m13335t(boolean z14) {
        this.clip = z14;
    }

    @NotNull
    public String toString() {
        return "SimpleGraphicsLayerModifier(scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", alpha = " + this.alpha + ", translationX=" + this.translationX + ", translationY=" + this.translationY + ", shadowElevation=" + this.shadowElevation + ", rotationX=" + this.rotationX + ", rotationY=" + this.rotationY + ", rotationZ=" + this.rotationZ + ", cameraDistance=" + this.cameraDistance + ", transformOrigin=" + ((Object) C3204n2.m13513i(this.transformOrigin)) + ", shape=" + this.shape + ", clip=" + this.clip + ", renderEffect=" + this.renderEffect + ", ambientShadowColor=" + ((Object) Color.m13129w(this.ambientShadowColor)) + ", spotShadowColor=" + ((Object) Color.m13129w(this.spotShadowColor)) + ", compositingStrategy=" + ((Object) C3222t0.m13585i(this.compositingStrategy)) + ')';
    }

    /* renamed from: u */
    public final void m13336u(float f14) {
        this.shadowElevation = f14;
    }

    /* renamed from: y, reason: from getter */
    public final float getTranslationY() {
        return this.translationY;
    }

    /* renamed from: z, reason: from getter */
    public final float getTranslationX() {
        return this.translationX;
    }

    public SimpleGraphicsLayerModifier(float f14, float f15, float f16, float f17, float f18, float f19, float f24, float f25, float f26, float f27, long j14, InterfaceC3172f2 interfaceC3172f2, boolean z14, AbstractC3223t1 abstractC3223t1, long j15, long j16, int i14) {
        this.scaleX = f14;
        this.scaleY = f15;
        this.alpha = f16;
        this.translationX = f17;
        this.translationY = f18;
        this.shadowElevation = f19;
        this.rotationX = f24;
        this.rotationY = f25;
        this.rotationZ = f26;
        this.cameraDistance = f27;
        this.transformOrigin = j14;
        this.shape = interfaceC3172f2;
        this.clip = z14;
        this.renderEffect = abstractC3223t1;
        this.ambientShadowColor = j15;
        this.spotShadowColor = j16;
        this.compositingStrategy = i14;
        this.layerBlock = new a();
    }
}

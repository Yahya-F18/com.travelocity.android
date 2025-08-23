package androidx.compose.p019ui.graphics;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphicsLayerModifier.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u00020 *\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b(\u0010'J\u0010\u0010)\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b)\u0010'J\u0010\u0010*\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b*\u0010'J\u0010\u0010+\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b+\u0010'J\u0010\u0010,\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b,\u0010'J\u0010\u0010-\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b-\u0010'J\u0010\u0010.\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b.\u0010'J\u0010\u0010/\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b/\u0010'J\u0010\u00100\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b0\u0010'J\u0016\u00103\u001a\u00020\u000eHÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b1\u00102J\u0010\u00104\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b8\u00109J\u0016\u0010;\u001a\u00020\u0016HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b:\u00102J\u0016\u0010=\u001a\u00020\u0016HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b<\u00102J\u0016\u0010@\u001a\u00020\u0019HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b>\u0010?J¿\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u0019HÆ\u0001ø\u0001\u0001¢\u0006\u0004\bA\u0010BJ\u0010\u0010E\u001a\u00020DHÖ\u0001¢\u0006\u0004\bE\u0010FJ\u0010\u0010H\u001a\u00020GHÖ\u0001¢\u0006\u0004\bH\u0010?J\u001a\u0010K\u001a\u00020\u00122\b\u0010J\u001a\u0004\u0018\u00010IHÖ\u0003¢\u0006\u0004\bK\u0010LR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010M\u001a\u0004\bN\u0010'R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010M\u001a\u0004\bO\u0010'R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010M\u001a\u0004\bP\u0010'R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010M\u001a\u0004\bQ\u0010'R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010M\u001a\u0004\bR\u0010'R\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010M\u001a\u0004\bS\u0010'R\u0017\u0010\n\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010M\u001a\u0004\bT\u0010'R\u0017\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010M\u001a\u0004\bU\u0010'R\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010M\u001a\u0004\bV\u0010'R\u0017\u0010\r\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010M\u001a\u0004\bW\u0010'R\u001d\u0010\u000f\u001a\u00020\u000e8\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010X\u001a\u0004\bY\u00102R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010Z\u001a\u0004\b[\u00105R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\\\u001a\u0004\b]\u00107R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010^\u001a\u0004\b_\u00109R\u001d\u0010\u0017\u001a\u00020\u00168\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0017\u0010X\u001a\u0004\b`\u00102R\u001d\u0010\u0018\u001a\u00020\u00168\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0018\u0010X\u001a\u0004\ba\u00102R\u001d\u0010\u001a\u001a\u00020\u00198\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u001a\u0010b\u001a\u0004\bc\u0010?\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006d"}, m122960d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/graphics/g2;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/n2;", "transformOrigin", "Landroidx/compose/ui/graphics/f2;", "shape", "", "clip", "Landroidx/compose/ui/graphics/t1;", "renderEffect", "Landroidx/compose/ui/graphics/Color;", "ambientShadowColor", "spotShadowColor", "Landroidx/compose/ui/graphics/t0;", "compositingStrategy", "<init>", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/f2;ZLandroidx/compose/ui/graphics/t1;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "create", "()Landroidx/compose/ui/graphics/g2;", "node", "", "update", "(Landroidx/compose/ui/graphics/g2;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "component1", "()F", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11-SzJe1aQ", "()J", "component11", "component12", "()Landroidx/compose/ui/graphics/f2;", "component13", "()Z", "component14", "()Landroidx/compose/ui/graphics/t1;", "component15-0d7_KjU", "component15", "component16-0d7_KjU", "component16", "component17--NrFUSI", "()I", "component17", "copy-JVvOYNQ", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/f2;ZLandroidx/compose/ui/graphics/t1;JJI)Landroidx/compose/ui/graphics/GraphicsLayerElement;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "F", "getScaleX", "getScaleY", "getAlpha", "getTranslationX", "getTranslationY", "getShadowElevation", "getRotationX", "getRotationY", "getRotationZ", "getCameraDistance", "J", "getTransformOrigin-SzJe1aQ", "Landroidx/compose/ui/graphics/f2;", "getShape", "Z", "getClip", "Landroidx/compose/ui/graphics/t1;", "getRenderEffect", "getAmbientShadowColor-0d7_KjU", "getSpotShadowColor-0d7_KjU", "I", "getCompositingStrategy--NrFUSI", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final /* data */ class GraphicsLayerElement extends ModifierNodeElement<SimpleGraphicsLayerModifier> {
    private final float alpha;
    private final long ambientShadowColor;
    private final float cameraDistance;
    private final boolean clip;
    private final int compositingStrategy;
    private final AbstractC3223t1 renderEffect;
    private final float rotationX;
    private final float rotationY;
    private final float rotationZ;
    private final float scaleX;
    private final float scaleY;
    private final float shadowElevation;

    @NotNull
    private final InterfaceC3172f2 shape;
    private final long spotShadowColor;
    private final long transformOrigin;
    private final float translationX;
    private final float translationY;

    public /* synthetic */ GraphicsLayerElement(float f14, float f15, float f16, float f17, float f18, float f19, float f24, float f25, float f26, float f27, long j14, InterfaceC3172f2 interfaceC3172f2, boolean z14, AbstractC3223t1 abstractC3223t1, long j15, long j16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, f16, f17, f18, f19, f24, f25, f26, f27, j14, interfaceC3172f2, z14, abstractC3223t1, j15, j16, i14);
    }

    /* renamed from: copy-JVvOYNQ$default, reason: not valid java name */
    public static /* synthetic */ GraphicsLayerElement m279790copyJVvOYNQ$default(GraphicsLayerElement graphicsLayerElement, float f14, float f15, float f16, float f17, float f18, float f19, float f24, float f25, float f26, float f27, long j14, InterfaceC3172f2 interfaceC3172f2, boolean z14, AbstractC3223t1 abstractC3223t1, long j15, long j16, int i14, int i15, Object obj) {
        int i16;
        long j17;
        float f28 = (i15 & 1) != 0 ? graphicsLayerElement.scaleX : f14;
        float f29 = (i15 & 2) != 0 ? graphicsLayerElement.scaleY : f15;
        float f34 = (i15 & 4) != 0 ? graphicsLayerElement.alpha : f16;
        float f35 = (i15 & 8) != 0 ? graphicsLayerElement.translationX : f17;
        float f36 = (i15 & 16) != 0 ? graphicsLayerElement.translationY : f18;
        float f37 = (i15 & 32) != 0 ? graphicsLayerElement.shadowElevation : f19;
        float f38 = (i15 & 64) != 0 ? graphicsLayerElement.rotationX : f24;
        float f39 = (i15 & 128) != 0 ? graphicsLayerElement.rotationY : f25;
        float f44 = (i15 & 256) != 0 ? graphicsLayerElement.rotationZ : f26;
        float f45 = (i15 & 512) != 0 ? graphicsLayerElement.cameraDistance : f27;
        long j18 = (i15 & 1024) != 0 ? graphicsLayerElement.transformOrigin : j14;
        InterfaceC3172f2 interfaceC3172f22 = (i15 & 2048) != 0 ? graphicsLayerElement.shape : interfaceC3172f2;
        boolean z15 = (i15 & 4096) != 0 ? graphicsLayerElement.clip : z14;
        float f46 = f28;
        AbstractC3223t1 abstractC3223t12 = (i15 & Segment.SIZE) != 0 ? graphicsLayerElement.renderEffect : abstractC3223t1;
        long j19 = (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? graphicsLayerElement.ambientShadowColor : j15;
        long j24 = (i15 & 32768) != 0 ? graphicsLayerElement.spotShadowColor : j16;
        if ((i15 & 65536) != 0) {
            j17 = j24;
            i16 = graphicsLayerElement.compositingStrategy;
        } else {
            i16 = i14;
            j17 = j24;
        }
        return graphicsLayerElement.m279795copyJVvOYNQ(f46, f29, f34, f35, f36, f37, f38, f39, f44, f45, j18, interfaceC3172f22, z15, abstractC3223t12, j19, j17, i16);
    }

    /* renamed from: component1, reason: from getter */
    public final float getScaleX() {
        return this.scaleX;
    }

    /* renamed from: component10, reason: from getter */
    public final float getCameraDistance() {
        return this.cameraDistance;
    }

    /* renamed from: component11-SzJe1aQ, reason: not valid java name and from getter */
    public final long getTransformOrigin() {
        return this.transformOrigin;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final InterfaceC3172f2 getShape() {
        return this.shape;
    }

    /* renamed from: component13, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    /* renamed from: component14, reason: from getter */
    public final AbstractC3223t1 getRenderEffect() {
        return this.renderEffect;
    }

    /* renamed from: component15-0d7_KjU, reason: not valid java name and from getter */
    public final long getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    /* renamed from: component16-0d7_KjU, reason: not valid java name and from getter */
    public final long getSpotShadowColor() {
        return this.spotShadowColor;
    }

    /* renamed from: component17--NrFUSI, reason: not valid java name and from getter */
    public final int getCompositingStrategy() {
        return this.compositingStrategy;
    }

    /* renamed from: component2, reason: from getter */
    public final float getScaleY() {
        return this.scaleY;
    }

    /* renamed from: component3, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    /* renamed from: component4, reason: from getter */
    public final float getTranslationX() {
        return this.translationX;
    }

    /* renamed from: component5, reason: from getter */
    public final float getTranslationY() {
        return this.translationY;
    }

    /* renamed from: component6, reason: from getter */
    public final float getShadowElevation() {
        return this.shadowElevation;
    }

    /* renamed from: component7, reason: from getter */
    public final float getRotationX() {
        return this.rotationX;
    }

    /* renamed from: component8, reason: from getter */
    public final float getRotationY() {
        return this.rotationY;
    }

    /* renamed from: component9, reason: from getter */
    public final float getRotationZ() {
        return this.rotationZ;
    }

    @NotNull
    /* renamed from: copy-JVvOYNQ, reason: not valid java name */
    public final GraphicsLayerElement m279795copyJVvOYNQ(float scaleX, float scaleY, float alpha, float translationX, float translationY, float shadowElevation, float rotationX, float rotationY, float rotationZ, float cameraDistance, long transformOrigin, @NotNull InterfaceC3172f2 shape, boolean clip, AbstractC3223t1 renderEffect, long ambientShadowColor, long spotShadowColor, int compositingStrategy) {
        return new GraphicsLayerElement(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, renderEffect, ambientShadowColor, spotShadowColor, compositingStrategy, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) other;
        return Float.compare(this.scaleX, graphicsLayerElement.scaleX) == 0 && Float.compare(this.scaleY, graphicsLayerElement.scaleY) == 0 && Float.compare(this.alpha, graphicsLayerElement.alpha) == 0 && Float.compare(this.translationX, graphicsLayerElement.translationX) == 0 && Float.compare(this.translationY, graphicsLayerElement.translationY) == 0 && Float.compare(this.shadowElevation, graphicsLayerElement.shadowElevation) == 0 && Float.compare(this.rotationX, graphicsLayerElement.rotationX) == 0 && Float.compare(this.rotationY, graphicsLayerElement.rotationY) == 0 && Float.compare(this.rotationZ, graphicsLayerElement.rotationZ) == 0 && Float.compare(this.cameraDistance, graphicsLayerElement.cameraDistance) == 0 && C3204n2.m13509e(this.transformOrigin, graphicsLayerElement.transformOrigin) && Intrinsics.m123810e(this.shape, graphicsLayerElement.shape) && this.clip == graphicsLayerElement.clip && Intrinsics.m123810e(this.renderEffect, graphicsLayerElement.renderEffect) && Color.m13122p(this.ambientShadowColor, graphicsLayerElement.ambientShadowColor) && Color.m13122p(this.spotShadowColor, graphicsLayerElement.spotShadowColor) && C3222t0.m13583g(this.compositingStrategy, graphicsLayerElement.compositingStrategy);
    }

    public final float getAlpha() {
        return this.alpha;
    }

    /* renamed from: getAmbientShadowColor-0d7_KjU, reason: not valid java name */
    public final long m279796getAmbientShadowColor0d7_KjU() {
        return this.ambientShadowColor;
    }

    public final float getCameraDistance() {
        return this.cameraDistance;
    }

    public final boolean getClip() {
        return this.clip;
    }

    /* renamed from: getCompositingStrategy--NrFUSI, reason: not valid java name */
    public final int m279797getCompositingStrategyNrFUSI() {
        return this.compositingStrategy;
    }

    public final AbstractC3223t1 getRenderEffect() {
        return this.renderEffect;
    }

    public final float getRotationX() {
        return this.rotationX;
    }

    public final float getRotationY() {
        return this.rotationY;
    }

    public final float getRotationZ() {
        return this.rotationZ;
    }

    public final float getScaleX() {
        return this.scaleX;
    }

    public final float getScaleY() {
        return this.scaleY;
    }

    public final float getShadowElevation() {
        return this.shadowElevation;
    }

    @NotNull
    public final InterfaceC3172f2 getShape() {
        return this.shape;
    }

    /* renamed from: getSpotShadowColor-0d7_KjU, reason: not valid java name */
    public final long m279798getSpotShadowColor0d7_KjU() {
        return this.spotShadowColor;
    }

    /* renamed from: getTransformOrigin-SzJe1aQ, reason: not valid java name */
    public final long m279799getTransformOriginSzJe1aQ() {
        return this.transformOrigin;
    }

    public final float getTranslationX() {
        return this.translationX;
    }

    public final float getTranslationY() {
        return this.translationY;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((Float.hashCode(this.scaleX) * 31) + Float.hashCode(this.scaleY)) * 31) + Float.hashCode(this.alpha)) * 31) + Float.hashCode(this.translationX)) * 31) + Float.hashCode(this.translationY)) * 31) + Float.hashCode(this.shadowElevation)) * 31) + Float.hashCode(this.rotationX)) * 31) + Float.hashCode(this.rotationY)) * 31) + Float.hashCode(this.rotationZ)) * 31) + Float.hashCode(this.cameraDistance)) * 31) + C3204n2.m13512h(this.transformOrigin)) * 31) + this.shape.hashCode()) * 31) + Boolean.hashCode(this.clip)) * 31;
        AbstractC3223t1 abstractC3223t1 = this.renderEffect;
        return ((((((iHashCode + (abstractC3223t1 == null ? 0 : abstractC3223t1.hashCode())) * 31) + Color.m13128v(this.ambientShadowColor)) * 31) + Color.m13128v(this.spotShadowColor)) * 31) + C3222t0.m13584h(this.compositingStrategy);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("graphicsLayer");
        c3523r1.getProperties().m15356c("scaleX", Float.valueOf(this.scaleX));
        c3523r1.getProperties().m15356c("scaleY", Float.valueOf(this.scaleY));
        c3523r1.getProperties().m15356c("alpha", Float.valueOf(this.alpha));
        c3523r1.getProperties().m15356c("translationX", Float.valueOf(this.translationX));
        c3523r1.getProperties().m15356c("translationY", Float.valueOf(this.translationY));
        c3523r1.getProperties().m15356c("shadowElevation", Float.valueOf(this.shadowElevation));
        c3523r1.getProperties().m15356c("rotationX", Float.valueOf(this.rotationX));
        c3523r1.getProperties().m15356c("rotationY", Float.valueOf(this.rotationY));
        c3523r1.getProperties().m15356c("rotationZ", Float.valueOf(this.rotationZ));
        c3523r1.getProperties().m15356c("cameraDistance", Float.valueOf(this.cameraDistance));
        c3523r1.getProperties().m15356c("transformOrigin", C3204n2.m13506b(this.transformOrigin));
        c3523r1.getProperties().m15356c("shape", this.shape);
        c3523r1.getProperties().m15356c("clip", Boolean.valueOf(this.clip));
        c3523r1.getProperties().m15356c("renderEffect", this.renderEffect);
        c3523r1.getProperties().m15356c("ambientShadowColor", Color.m13116j(this.ambientShadowColor));
        c3523r1.getProperties().m15356c("spotShadowColor", Color.m13116j(this.spotShadowColor));
        c3523r1.getProperties().m15356c("compositingStrategy", C3222t0.m13580d(this.compositingStrategy));
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "GraphicsLayerElement(scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", alpha=" + this.alpha + ", translationX=" + this.translationX + ", translationY=" + this.translationY + ", shadowElevation=" + this.shadowElevation + ", rotationX=" + this.rotationX + ", rotationY=" + this.rotationY + ", rotationZ=" + this.rotationZ + ", cameraDistance=" + this.cameraDistance + ", transformOrigin=" + ((Object) C3204n2.m13513i(this.transformOrigin)) + ", shape=" + this.shape + ", clip=" + this.clip + ", renderEffect=" + this.renderEffect + ", ambientShadowColor=" + ((Object) Color.m13129w(this.ambientShadowColor)) + ", spotShadowColor=" + ((Object) Color.m13129w(this.spotShadowColor)) + ", compositingStrategy=" + ((Object) C3222t0.m13585i(this.compositingStrategy)) + ')';
    }

    private GraphicsLayerElement(float f14, float f15, float f16, float f17, float f18, float f19, float f24, float f25, float f26, float f27, long j14, InterfaceC3172f2 interfaceC3172f2, boolean z14, AbstractC3223t1 abstractC3223t1, long j15, long j16, int i14) {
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
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public SimpleGraphicsLayerModifier getNode() {
        return new SimpleGraphicsLayerModifier(this.scaleX, this.scaleY, this.alpha, this.translationX, this.translationY, this.shadowElevation, this.rotationX, this.rotationY, this.rotationZ, this.cameraDistance, this.transformOrigin, this.shape, this.clip, this.renderEffect, this.ambientShadowColor, this.spotShadowColor, this.compositingStrategy, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull SimpleGraphicsLayerModifier node) {
        node.m13328j(this.scaleX);
        node.m13330l(this.scaleY);
        node.m13322c(this.alpha);
        node.m13331m(this.translationX);
        node.m13323e(this.translationY);
        node.m13336u(this.shadowElevation);
        node.m13325g(this.rotationX);
        node.m13326h(this.rotationY);
        node.m13327i(this.rotationZ);
        node.m13324f(this.cameraDistance);
        node.m13321W(this.transformOrigin);
        node.m13333r0(this.shape);
        node.m13335t(this.clip);
        node.m13329k(this.renderEffect);
        node.m13306E(this.ambientShadowColor);
        node.m13307F(this.spotShadowColor);
        node.m13332p(this.compositingStrategy);
        node.m13320Q1();
    }
}

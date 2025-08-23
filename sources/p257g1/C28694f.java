package p257g1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.p019ui.graphics.AbstractC3223t1;
import androidx.compose.p019ui.graphics.C3153b;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.C3166e0;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.C3237w;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.C26239a;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p257g1.C28690b;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: GraphicsLayerV29.android.kt */
@Metadata(m122959d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u0010\u001a\u00020\n*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J*\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ$\u0010!\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J@\u0010-\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\n0)¢\u0006\u0002\b+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\nH\u0016¢\u0006\u0004\b6\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010\u001b\u001a\u00020B8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bC\u00108R\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR*\u0010U\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\b;\u0010TR0\u0010]\u001a\u00020V2\u0006\u0010O\u001a\u00020V8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R.\u0010d\u001a\u0004\u0018\u00010^2\b\u0010O\u001a\u0004\u0018\u00010^8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\b7\u0010a\"\u0004\bb\u0010cR0\u0010j\u001a\u00020e2\u0006\u0010O\u001a\u00020e8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bf\u00108\u001a\u0004\bg\u0010:\"\u0004\bh\u0010iR*\u0010l\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bY\u0010Q\u001a\u0004\bk\u0010S\"\u0004\bP\u0010TR*\u0010m\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u0010Q\u001a\u0004\b8\u0010S\"\u0004\b_\u0010TR*\u0010o\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010Q\u001a\u0004\bn\u0010S\"\u0004\bf\u0010TR*\u0010q\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bp\u0010Q\u001a\u0004\b\u0019\u0010S\"\u0004\b?\u0010TR*\u0010t\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\br\u0010Q\u001a\u0004\b\u0018\u0010S\"\u0004\bs\u0010TR0\u0010y\u001a\u00020u2\u0006\u0010O\u001a\u00020u8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bv\u00108\u001a\u0004\bw\u0010:\"\u0004\bx\u0010iR0\u0010{\u001a\u00020u2\u0006\u0010O\u001a\u00020u8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bz\u00108\u001a\u0004\br\u0010:\"\u0004\bQ\u0010iR*\u0010|\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bs\u0010Q\u001a\u0004\bX\u0010S\"\u0004\bE\u0010TR*\u0010~\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010Q\u001a\u0004\b}\u0010S\"\u0004\bH\u0010TR+\u0010\u0080\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010Q\u001a\u0004\b\u007f\u0010S\"\u0004\bK\u0010TR+\u0010\u0081\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010Q\u001a\u0004\bv\u0010S\"\u0004\bC\u0010TR-\u0010\u0084\u0001\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u00138\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0004\b\u0019\u0010L\u001a\u0005\b\u0082\u0001\u0010\u0015\"\u0005\bz\u0010\u0083\u0001R\u0017\u0010\u0085\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010LR\u0017\u0010\u0086\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010LR5\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0087\u00012\t\u0010O\u001a\u0005\u0018\u00010\u0087\u00018\u0016@VX\u0096\u000e¢\u0006\u0016\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0005\bp\u0010\u008a\u0001\"\u0005\bW\u0010\u008b\u0001R2\u0010\u000f\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020\u000e8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0014\n\u0004\b}\u0010X\u001a\u0005\b\u0088\u0001\u0010Z\"\u0005\b\u008d\u0001\u0010\\R&\u0010\u008e\u0001\u001a\u00020\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0004\b\u007f\u0010L\u001a\u0005\b\u008e\u0001\u0010\u0015\"\u0006\b\u008f\u0001\u0010\u0083\u0001R\u0015\u0010\u0090\u0001\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0091\u0001"}, m122960d2 = {"Lg1/f;", "Lg1/d;", "", "ownerId", "Landroidx/compose/ui/graphics/e0;", "canvasHolder", "Lf1/a;", "canvasDrawScope", "<init>", "(JLandroidx/compose/ui/graphics/e0;Lf1/a;)V", "", "O", "()V", "Landroid/graphics/RenderNode;", "Lg1/b;", "compositingStrategy", "P", "(Landroid/graphics/RenderNode;I)V", "T", "", "R", "()Z", "S", "", "x", "y", "Ll2/r;", "size", "G", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", "w", "(Landroid/graphics/Outline;J)V", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "Lg1/c;", "layer", "Lkotlin/Function1;", "Lf1/f;", "Lkotlin/ExtensionFunctionType;", "block", "p", "(Ll2/d;Ll2/t;Lg1/c;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/d0;", "canvas", "A", "(Landroidx/compose/ui/graphics/d0;)V", "Landroid/graphics/Matrix;", Defaults.ABLY_VERSION_PARAM, "()Landroid/graphics/Matrix;", "o", "b", "J", "getOwnerId", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/graphics/e0;", "d", "Lf1/a;", "e", "Landroid/graphics/RenderNode;", "renderNode", "Ld1/m;", PhoneLaunchActivity.TAG, "Landroid/graphics/Paint;", "g", "Landroid/graphics/Paint;", "layerPaint", "h", "Landroid/graphics/Matrix;", "matrix", "i", "Z", "outlineIsProvided", "", "value", "j", "F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()F", "(F)V", "alpha", "Landroidx/compose/ui/graphics/w;", "k", "I", "n", "()I", "setBlendMode-s9anfk8", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/j0;", "l", "Landroidx/compose/ui/graphics/j0;", "()Landroidx/compose/ui/graphics/j0;", "setColorFilter", "(Landroidx/compose/ui/graphics/j0;)V", "colorFilter", "Ld1/g;", "m", "getPivotOffset-F1C5BW0", "M", "(J)V", "pivotOffset", "H", "scaleX", "scaleY", "z", "translationX", "q", "translationY", "r", "u", "shadowElevation", "Landroidx/compose/ui/graphics/Color;", "s", "K", "E", "ambientShadowColor", "t", "spotShadowColor", "rotationX", "C", "rotationY", "D", "rotationZ", "cameraDistance", "Q", "(Z)V", "clip", "clipToBounds", "clipToOutline", "Landroidx/compose/ui/graphics/t1;", "B", "Landroidx/compose/ui/graphics/t1;", "()Landroidx/compose/ui/graphics/t1;", "(Landroidx/compose/ui/graphics/t1;)V", "renderEffect", "N", "isInvalidated", "L", "hasDisplayList", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g1.f */
/* loaded from: classes.dex */
public final class C28694f implements InterfaceC28692d {

    /* renamed from: A, reason: from kotlin metadata */
    public boolean clipToOutline;

    /* renamed from: B, reason: from kotlin metadata */
    public AbstractC3223t1 renderEffect;

    /* renamed from: C, reason: from kotlin metadata */
    public int compositingStrategy;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean isInvalidated;

    /* renamed from: b, reason: from kotlin metadata */
    public final long ownerId;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C3166e0 canvasHolder;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C26239a canvasDrawScope;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final RenderNode renderNode;

    /* renamed from: f, reason: from kotlin metadata */
    public long size;

    /* renamed from: g, reason: from kotlin metadata */
    public Paint layerPaint;

    /* renamed from: h, reason: from kotlin metadata */
    public Matrix matrix;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean outlineIsProvided;

    /* renamed from: j, reason: from kotlin metadata */
    public float alpha;

    /* renamed from: k, reason: from kotlin metadata */
    public int blendMode;

    /* renamed from: l, reason: from kotlin metadata */
    public C3186j0 colorFilter;

    /* renamed from: m, reason: from kotlin metadata */
    public long pivotOffset;

    /* renamed from: n, reason: from kotlin metadata */
    public float scaleX;

    /* renamed from: o, reason: from kotlin metadata */
    public float scaleY;

    /* renamed from: p, reason: from kotlin metadata */
    public float translationX;

    /* renamed from: q, reason: from kotlin metadata */
    public float translationY;

    /* renamed from: r, reason: from kotlin metadata */
    public float shadowElevation;

    /* renamed from: s, reason: from kotlin metadata */
    public long ambientShadowColor;

    /* renamed from: t, reason: from kotlin metadata */
    public long spotShadowColor;

    /* renamed from: u, reason: from kotlin metadata */
    public float rotationX;

    /* renamed from: v, reason: from kotlin metadata */
    public float rotationY;

    /* renamed from: w, reason: from kotlin metadata */
    public float rotationZ;

    /* renamed from: x, reason: from kotlin metadata */
    public float cameraDistance;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean clip;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean clipToBounds;

    public C28694f(long j14, @NotNull C3166e0 c3166e0, @NotNull C26239a c26239a) {
        this.ownerId = j14;
        this.canvasHolder = c3166e0;
        this.canvasDrawScope = c26239a;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.renderNode = renderNode;
        this.size = C21067m.INSTANCE.m61975b();
        renderNode.setClipToBounds(false);
        C28690b.Companion companion = C28690b.INSTANCE;
        m85567P(renderNode, companion.m85460a());
        this.alpha = 1.0f;
        this.blendMode = C3237w.INSTANCE.m13724B();
        this.pivotOffset = C21061g.INSTANCE.m61907b();
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        Color.Companion companion2 = Color.INSTANCE;
        this.ambientShadowColor = companion2.m13131a();
        this.spotShadowColor = companion2.m13131a();
        this.cameraDistance = 8.0f;
        this.compositingStrategy = companion.m85460a();
        this.isInvalidated = true;
    }

    /* renamed from: O */
    private final void m85564O() {
        boolean z14 = false;
        boolean z15 = getClip() && !this.outlineIsProvided;
        if (getClip() && this.outlineIsProvided) {
            z14 = true;
        }
        if (z15 != this.clipToBounds) {
            this.clipToBounds = z15;
            this.renderNode.setClipToBounds(z15);
        }
        if (z14 != this.clipToOutline) {
            this.clipToOutline = z14;
            this.renderNode.setClipToOutline(z14);
        }
    }

    /* renamed from: R */
    private final boolean m85565R() {
        return C28690b.m85459e(getCompositingStrategy(), C28690b.INSTANCE.m85462c()) || m85569S() || getRenderEffect() != null;
    }

    /* renamed from: T */
    private final void m85566T() {
        if (m85565R()) {
            m85567P(this.renderNode, C28690b.INSTANCE.m85462c());
        } else {
            m85567P(this.renderNode, getCompositingStrategy());
        }
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: A */
    public void mo85522A(@NotNull InterfaceC3162d0 canvas) {
        C3157c.m13233d(canvas).drawRenderNode(this.renderNode);
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: B, reason: from getter */
    public int getCompositingStrategy() {
        return this.compositingStrategy;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: C, reason: from getter */
    public float getRotationY() {
        return this.rotationY;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: D, reason: from getter */
    public float getRotationZ() {
        return this.rotationZ;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: E */
    public void mo85526E(long j14) {
        this.ambientShadowColor = j14;
        this.renderNode.setAmbientShadowColor(ColorKt.m279789toArgb8_81llA(j14));
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: F */
    public void mo85527F(long j14) {
        this.spotShadowColor = j14;
        this.renderNode.setSpotShadowColor(ColorKt.m279789toArgb8_81llA(j14));
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: G */
    public void mo85528G(int x14, int y14, long size) {
        this.renderNode.setPosition(x14, y14, C42769r.m134846g(size) + x14, C42769r.m134845f(size) + y14);
        this.size = C42770s.m134855e(size);
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: H, reason: from getter */
    public float getScaleX() {
        return this.scaleX;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: I, reason: from getter */
    public float getRotationX() {
        return this.rotationX;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: J, reason: from getter */
    public float getScaleY() {
        return this.scaleY;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: K, reason: from getter */
    public long getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: L */
    public void mo85533L(boolean z14) {
        this.isInvalidated = z14;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: M */
    public void mo85534M(long j14) {
        this.pivotOffset = j14;
        if (C21062h.m61912d(j14)) {
            this.renderNode.resetPivot();
        } else {
            this.renderNode.setPivotX(C21061g.m61896m(j14));
            this.renderNode.setPivotY(C21061g.m61897n(j14));
        }
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: N */
    public void mo85535N(int i14) {
        this.compositingStrategy = i14;
        m85566T();
    }

    /* renamed from: P */
    public final void m85567P(RenderNode renderNode, int i14) {
        C28690b.Companion companion = C28690b.INSTANCE;
        if (C28690b.m85459e(i14, companion.m85462c())) {
            renderNode.setUseCompositingLayer(true, this.layerPaint);
            renderNode.setHasOverlappingRendering(true);
        } else if (C28690b.m85459e(i14, companion.m85461b())) {
            renderNode.setUseCompositingLayer(false, this.layerPaint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.layerPaint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    /* renamed from: Q, reason: from getter */
    public boolean getClip() {
        return this.clip;
    }

    /* renamed from: S */
    public final boolean m85569S() {
        return (C3237w.m13694E(getBlendMode(), C3237w.INSTANCE.m13724B()) && getColorFilter() == null) ? false : true;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: a, reason: from getter */
    public float getAlpha() {
        return this.alpha;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: b, reason: from getter */
    public C3186j0 getColorFilter() {
        return this.colorFilter;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: c */
    public void mo85538c(float f14) {
        this.alpha = f14;
        this.renderNode.setAlpha(f14);
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: d */
    public boolean mo85539d() {
        return this.renderNode.hasDisplayList();
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: e */
    public void mo85540e(float f14) {
        this.translationY = f14;
        this.renderNode.setTranslationY(f14);
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: f */
    public void mo85541f(float f14) {
        this.cameraDistance = f14;
        this.renderNode.setCameraDistance(f14);
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: g */
    public void mo85542g(float f14) {
        this.rotationX = f14;
        this.renderNode.setRotationX(f14);
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: h */
    public void mo85543h(float f14) {
        this.rotationY = f14;
        this.renderNode.setRotationY(f14);
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: i */
    public void mo85544i(float f14) {
        this.rotationZ = f14;
        this.renderNode.setRotationZ(f14);
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: j */
    public void mo85545j(float f14) {
        this.scaleX = f14;
        this.renderNode.setScaleX(f14);
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: k */
    public void mo85546k(AbstractC3223t1 abstractC3223t1) {
        this.renderEffect = abstractC3223t1;
        if (Build.VERSION.SDK_INT >= 31) {
            C28702n.f106528a.m85575a(this.renderNode, abstractC3223t1);
        }
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: l */
    public void mo85547l(float f14) {
        this.scaleY = f14;
        this.renderNode.setScaleY(f14);
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: m */
    public void mo85548m(float f14) {
        this.translationX = f14;
        this.renderNode.setTranslationX(f14);
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: n, reason: from getter */
    public int getBlendMode() {
        return this.blendMode;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: o */
    public void mo85550o() {
        this.renderNode.discardDisplayList();
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: p */
    public void mo85551p(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection, @NotNull C28691c layer, @NotNull Function1<? super InterfaceC26244f, Unit> block) {
        RecordingCanvas recordingCanvasBeginRecording = this.renderNode.beginRecording();
        try {
            C3166e0 c3166e0 = this.canvasHolder;
            Canvas canvasM13192B = c3166e0.getAndroidCanvas().getInternalCanvas();
            c3166e0.getAndroidCanvas().m13193C(recordingCanvasBeginRecording);
            C3153b androidCanvas = c3166e0.getAndroidCanvas();
            InterfaceC26242d drawContext = this.canvasDrawScope.getDrawContext();
            drawContext.mo77858c(density);
            drawContext.mo77856a(layoutDirection);
            drawContext.mo77863h(layer);
            drawContext.mo77860e(this.size);
            drawContext.mo77864i(androidCanvas);
            block.invoke(this.canvasDrawScope);
            c3166e0.getAndroidCanvas().m13193C(canvasM13192B);
            this.renderNode.endRecording();
            mo85533L(false);
        } catch (Throwable th4) {
            this.renderNode.endRecording();
            throw th4;
        }
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: q, reason: from getter */
    public AbstractC3223t1 getRenderEffect() {
        return this.renderEffect;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: r, reason: from getter */
    public long getSpotShadowColor() {
        return this.spotShadowColor;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: s, reason: from getter */
    public float getCameraDistance() {
        return this.cameraDistance;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: t */
    public void mo85555t(boolean z14) {
        this.clip = z14;
        m85564O();
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: u */
    public void mo85556u(float f14) {
        this.shadowElevation = f14;
        this.renderNode.setElevation(f14);
    }

    @Override // p257g1.InterfaceC28692d
    @NotNull
    /* renamed from: v */
    public Matrix mo85557v() {
        Matrix matrix = this.matrix;
        if (matrix == null) {
            matrix = new Matrix();
            this.matrix = matrix;
        }
        this.renderNode.getMatrix(matrix);
        return matrix;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: w */
    public void mo85558w(Outline outline, long outlineSize) {
        this.renderNode.setOutline(outline);
        this.outlineIsProvided = outline != null;
        m85564O();
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: x, reason: from getter */
    public float getShadowElevation() {
        return this.shadowElevation;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: y, reason: from getter */
    public float getTranslationY() {
        return this.translationY;
    }

    @Override // p257g1.InterfaceC28692d
    /* renamed from: z, reason: from getter */
    public float getTranslationX() {
        return this.translationX;
    }

    public /* synthetic */ C28694f(long j14, C3166e0 c3166e0, C26239a c26239a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, (i14 & 2) != 0 ? new C3166e0() : c3166e0, (i14 & 4) != 0 ? new C26239a() : c26239a);
    }
}

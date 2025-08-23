package androidx.compose.p019ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.p019ui.graphics.AbstractC3223t1;
import androidx.compose.p019ui.graphics.C3153b;
import androidx.compose.p019ui.graphics.C3166e0;
import androidx.compose.p019ui.graphics.C3222t0;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RenderNodeApi29.android.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b<\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J5\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\b0\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0010H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001c\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\f\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010\r\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010>R\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010>R\u0014\u0010\u000f\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010>R\u0014\u0010B\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010>R\u0014\u0010D\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010>R$\u0010K\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010N\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bL\u0010H\"\u0004\bM\u0010JR$\u0010Q\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bO\u0010H\"\u0004\bP\u0010JR$\u0010T\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bR\u0010H\"\u0004\bS\u0010JR$\u0010W\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bU\u0010H\"\u0004\bV\u0010JR$\u0010Z\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bX\u0010>\"\u0004\bY\u0010\u0015R$\u0010\\\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b[\u0010>\"\u0004\b;\u0010\u0015R$\u0010_\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b]\u0010H\"\u0004\b^\u0010JR$\u0010b\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b`\u0010H\"\u0004\ba\u0010JR$\u0010e\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bc\u0010H\"\u0004\bd\u0010JR$\u0010h\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bf\u0010H\"\u0004\bg\u0010JR$\u0010k\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bi\u0010H\"\u0004\bj\u0010JR$\u0010n\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bl\u0010H\"\u0004\bm\u0010JR$\u0010s\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR$\u0010v\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bt\u0010p\"\u0004\bu\u0010rR$\u0010w\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010H\"\u0004\b6\u0010JR(\u0010|\u001a\u0004\u0018\u0001052\b\u0010F\u001a\u0004\u0018\u0001058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R*\u0010\u007f\u001a\u0002092\u0006\u0010F\u001a\u0002098V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b}\u0010>\"\u0004\b~\u0010\u0015R\u0015\u0010\u0080\u0001\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010p\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0081\u0001"}, m122960d2 = {"Landroidx/compose/ui/platform/h2;", "Landroidx/compose/ui/platform/f1;", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "Landroid/graphics/Outline;", "outline", "", "B", "(Landroid/graphics/Outline;)V", "", "left", "top", "right", "bottom", "", "D", "(IIII)Z", "offset", "x", "(I)V", "t", "Landroidx/compose/ui/graphics/e0;", "canvasHolder", "Landroidx/compose/ui/graphics/l1;", "clipPath", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/d0;", "drawBlock", "H", "(Landroidx/compose/ui/graphics/e0;Landroidx/compose/ui/graphics/l1;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Matrix;", "matrix", "w", "(Landroid/graphics/Matrix;)V", "Landroid/graphics/Canvas;", "canvas", "q", "(Landroid/graphics/Canvas;)V", "hasOverlappingRendering", Defaults.ABLY_VERSION_PARAM, "(Z)Z", "o", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/platform/AndroidComposeView;", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "Landroid/graphics/RenderNode;", "b", "Landroid/graphics/RenderNode;", "renderNode", "Landroidx/compose/ui/graphics/t1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/graphics/t1;", "internalRenderEffect", "Landroidx/compose/ui/graphics/t0;", "d", "I", "internalCompositingStrategy", "n", "()I", "F", "y", "getWidth", OTUXParamsKeys.OT_UX_WIDTH, "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "", "value", "getScaleX", "()F", "j", "(F)V", "scaleX", "getScaleY", "l", "scaleY", "getTranslationX", "m", "translationX", "getTranslationY", "e", "translationY", "J", "s", "elevation", "getAmbientShadowColor", "G", "ambientShadowColor", "getSpotShadowColor", "spotShadowColor", "getRotationZ", "i", "rotationZ", "getRotationX", "g", "rotationX", "getRotationY", "h", "rotationY", "getCameraDistance", PhoneLaunchActivity.TAG, "cameraDistance", "getPivotX", "z", "pivotX", "getPivotY", "A", "pivotY", "u", "()Z", "C", "(Z)V", "clipToOutline", "E", "r", "clipToBounds", "alpha", "getRenderEffect", "()Landroidx/compose/ui/graphics/t1;", "k", "(Landroidx/compose/ui/graphics/t1;)V", "renderEffect", "getCompositingStrategy--NrFUSI", "p", "compositingStrategy", "hasDisplayList", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.h2 */
/* loaded from: classes.dex */
public final class C3474h2 implements InterfaceC3463f1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AndroidComposeView ownerView;

    /* renamed from: c, reason: from kotlin metadata */
    public AbstractC3223t1 internalRenderEffect;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final RenderNode renderNode = new RenderNode("Compose");

    /* renamed from: d, reason: from kotlin metadata */
    public int internalCompositingStrategy = C3222t0.INSTANCE.m13587a();

    public C3474h2(@NotNull AndroidComposeView androidComposeView) {
        this.ownerView = androidComposeView;
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: A */
    public void mo15003A(float f14) {
        this.renderNode.setPivotY(f14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: B */
    public void mo15004B(Outline outline) {
        this.renderNode.setOutline(outline);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: C */
    public void mo15005C(boolean z14) {
        this.renderNode.setClipToOutline(z14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: D */
    public boolean mo15006D(int left, int top, int right, int bottom) {
        return this.renderNode.setPosition(left, top, right, bottom);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: E */
    public boolean mo15007E() {
        return this.renderNode.getClipToBounds();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: F */
    public int mo15008F() {
        return this.renderNode.getTop();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: G */
    public void mo15009G(int i14) {
        this.renderNode.setAmbientShadowColor(i14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: H */
    public void mo15010H(@NotNull C3166e0 canvasHolder, InterfaceC3195l1 clipPath, @NotNull Function1<? super InterfaceC3162d0, Unit> drawBlock) {
        RecordingCanvas recordingCanvasBeginRecording = this.renderNode.beginRecording();
        Canvas internalCanvas = canvasHolder.getAndroidCanvas().getInternalCanvas();
        canvasHolder.getAndroidCanvas().m13193C(recordingCanvasBeginRecording);
        C3153b androidCanvas = canvasHolder.getAndroidCanvas();
        if (clipPath != null) {
            androidCanvas.mo13211v();
            InterfaceC3162d0.m13260o(androidCanvas, clipPath, 0, 2, null);
        }
        drawBlock.invoke(androidCanvas);
        if (clipPath != null) {
            androidCanvas.mo13207n();
        }
        canvasHolder.getAndroidCanvas().m13193C(internalCanvas);
        this.renderNode.endRecording();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: I */
    public void mo15011I(int i14) {
        this.renderNode.setSpotShadowColor(i14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: J */
    public float mo15012J() {
        return this.renderNode.getElevation();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: a */
    public float mo15013a() {
        return this.renderNode.getAlpha();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: b */
    public int mo15014b() {
        return this.renderNode.getRight();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: c */
    public void mo15015c(float f14) {
        this.renderNode.setAlpha(f14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: d */
    public boolean mo15016d() {
        return this.renderNode.hasDisplayList();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: e */
    public void mo15017e(float f14) {
        this.renderNode.setTranslationY(f14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: f */
    public void mo15018f(float f14) {
        this.renderNode.setCameraDistance(f14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: g */
    public void mo15019g(float f14) {
        this.renderNode.setRotationX(f14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    public int getHeight() {
        return this.renderNode.getHeight();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    public int getWidth() {
        return this.renderNode.getWidth();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: h */
    public void mo15020h(float f14) {
        this.renderNode.setRotationY(f14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: i */
    public void mo15021i(float f14) {
        this.renderNode.setRotationZ(f14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: j */
    public void mo15022j(float f14) {
        this.renderNode.setScaleX(f14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: k */
    public void mo15023k(AbstractC3223t1 abstractC3223t1) {
        this.internalRenderEffect = abstractC3223t1;
        if (Build.VERSION.SDK_INT >= 31) {
            C3479i2.f19560a.m15071a(this.renderNode, abstractC3223t1);
        }
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: l */
    public void mo15024l(float f14) {
        this.renderNode.setScaleY(f14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: m */
    public void mo15025m(float f14) {
        this.renderNode.setTranslationX(f14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: n */
    public int mo15026n() {
        return this.renderNode.getLeft();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: o */
    public void mo15027o() {
        this.renderNode.discardDisplayList();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: p */
    public void mo15028p(int i14) {
        RenderNode renderNode = this.renderNode;
        C3222t0.Companion companion = C3222t0.INSTANCE;
        if (C3222t0.m13583g(i14, companion.m13589c())) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (C3222t0.m13583g(i14, companion.m13588b())) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
        this.internalCompositingStrategy = i14;
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: q */
    public void mo15029q(@NotNull Canvas canvas) {
        canvas.drawRenderNode(this.renderNode);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: r */
    public void mo15030r(boolean z14) {
        this.renderNode.setClipToBounds(z14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: s */
    public void mo15031s(float f14) {
        this.renderNode.setElevation(f14);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: t */
    public void mo15032t(int offset) {
        this.renderNode.offsetTopAndBottom(offset);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: u */
    public boolean mo15033u() {
        return this.renderNode.getClipToOutline();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: v */
    public boolean mo15034v(boolean hasOverlappingRendering) {
        return this.renderNode.setHasOverlappingRendering(hasOverlappingRendering);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: w */
    public void mo15035w(@NotNull Matrix matrix) {
        this.renderNode.getMatrix(matrix);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: x */
    public void mo15036x(int offset) {
        this.renderNode.offsetLeftAndRight(offset);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: y */
    public int mo15037y() {
        return this.renderNode.getBottom();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3463f1
    /* renamed from: z */
    public void mo15038z(float f14) {
        this.renderNode.setPivotX(f14);
    }
}

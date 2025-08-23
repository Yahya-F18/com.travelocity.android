package androidx.compose.foundation;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.DrawModifier;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.platform.AbstractC3527s1;
import androidx.compose.p019ui.platform.C3523r1;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26242d;
import p257g1.C28691c;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: AndroidOverscroll.android.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B0\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J#\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00122\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J#\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00122\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u0018J#\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00122\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u0018J+\u0010\"\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00122\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001a\u00020\t*\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010'R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Landroidx/compose/foundation/DrawStretchOverscrollModifier;", "Landroidx/compose/ui/draw/DrawModifier;", "Landroidx/compose/ui/platform/s1;", "Landroidx/compose/foundation/b;", "overscrollEffect", "Landroidx/compose/foundation/y;", "edgeEffectWrapper", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/r1;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(Landroidx/compose/foundation/b;Landroidx/compose/foundation/y;Lkotlin/jvm/functions/Function1;)V", "", "shouldDrawVerticalStretch", "()Z", "shouldDrawHorizontalStretch", "Landroid/widget/EdgeEffect;", "left", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "canvas", "drawLeftStretch", "(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "top", "drawTopStretch", "right", "drawRightStretch", "bottom", "drawBottomStretch", "", "rotationDegrees", "edgeEffect", "drawWithRotation", "(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "Lf1/c;", "draw", "(Lf1/c;)V", "Landroidx/compose/foundation/b;", "Landroidx/compose/foundation/y;", "Landroid/graphics/RenderNode;", "_renderNode", "Landroid/graphics/RenderNode;", "getRenderNode", "()Landroid/graphics/RenderNode;", "renderNode", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
final class DrawStretchOverscrollModifier extends AbstractC3527s1 implements DrawModifier {
    private RenderNode _renderNode;

    @NotNull
    private final C2662y edgeEffectWrapper;

    @NotNull
    private final C1868b overscrollEffect;

    public DrawStretchOverscrollModifier(@NotNull C1868b c1868b, @NotNull C2662y c2662y, @NotNull Function1<? super C3523r1, Unit> function1) {
        super(function1);
        this.overscrollEffect = c1868b;
        this.edgeEffectWrapper = c2662y;
    }

    private final boolean drawBottomStretch(EdgeEffect bottom, Canvas canvas) {
        return drawWithRotation(180.0f, bottom, canvas);
    }

    private final boolean drawLeftStretch(EdgeEffect left, Canvas canvas) {
        return drawWithRotation(270.0f, left, canvas);
    }

    private final boolean drawRightStretch(EdgeEffect right, Canvas canvas) {
        return drawWithRotation(90.0f, right, canvas);
    }

    private final boolean drawTopStretch(EdgeEffect top, Canvas canvas) {
        return drawWithRotation(0.0f, top, canvas);
    }

    private final boolean drawWithRotation(float rotationDegrees, EdgeEffect edgeEffect, Canvas canvas) {
        if (rotationDegrees == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(rotationDegrees);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final RenderNode getRenderNode() {
        RenderNode renderNode = this._renderNode;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this._renderNode = renderNode2;
        return renderNode2;
    }

    private final boolean shouldDrawHorizontalStretch() {
        C2662y c2662y = this.edgeEffectWrapper;
        return c2662y.m10520r() || c2662y.m10521s() || c2662y.m10523u() || c2662y.m10524v();
    }

    private final boolean shouldDrawVerticalStretch() {
        C2662y c2662y = this.edgeEffectWrapper;
        return c2662y.m10527y() || c2662y.m10528z() || c2662y.m10517o() || c2662y.m10518p();
    }

    @Override // androidx.compose.p019ui.draw.DrawModifier
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        boolean zDrawLeftStretch;
        float f14;
        float f15;
        this.overscrollEffect.m6731r(interfaceC26241c.mo77893d());
        if (C21067m.m61970k(interfaceC26241c.mo77893d())) {
            interfaceC26241c.mo77875z0();
            return;
        }
        this.overscrollEffect.m6723j().getValue();
        float fMo6765w1 = interfaceC26241c.mo6765w1(C2317s.m8674b());
        Canvas canvasM13233d = C3157c.m13233d(interfaceC26241c.getDrawContext().mo77857b());
        C2662y c2662y = this.edgeEffectWrapper;
        boolean zShouldDrawVerticalStretch = shouldDrawVerticalStretch();
        boolean zShouldDrawHorizontalStretch = shouldDrawHorizontalStretch();
        if (zShouldDrawVerticalStretch && zShouldDrawHorizontalStretch) {
            getRenderNode().setPosition(0, 0, canvasM13233d.getWidth(), canvasM13233d.getHeight());
        } else if (zShouldDrawVerticalStretch) {
            getRenderNode().setPosition(0, 0, canvasM13233d.getWidth() + (C38171b.m114355d(fMo6765w1) * 2), canvasM13233d.getHeight());
        } else {
            if (!zShouldDrawHorizontalStretch) {
                interfaceC26241c.mo77875z0();
                return;
            }
            getRenderNode().setPosition(0, 0, canvasM13233d.getWidth(), canvasM13233d.getHeight() + (C38171b.m114355d(fMo6765w1) * 2));
        }
        RecordingCanvas recordingCanvasBeginRecording = getRenderNode().beginRecording();
        if (c2662y.m10521s()) {
            EdgeEffect edgeEffectM10511i = c2662y.m10511i();
            drawRightStretch(edgeEffectM10511i, recordingCanvasBeginRecording);
            edgeEffectM10511i.finish();
        }
        if (c2662y.m10520r()) {
            EdgeEffect edgeEffectM10510h = c2662y.m10510h();
            zDrawLeftStretch = drawLeftStretch(edgeEffectM10510h, recordingCanvasBeginRecording);
            if (c2662y.m10522t()) {
                float fM61897n = C21061g.m61897n(this.overscrollEffect.m6722i());
                C2660x c2660x = C2660x.f13787a;
                c2660x.m10499d(c2662y.m10511i(), c2660x.m10497b(edgeEffectM10510h), 1 - fM61897n);
            }
        } else {
            zDrawLeftStretch = false;
        }
        if (c2662y.m10528z()) {
            EdgeEffect edgeEffectM10515m = c2662y.m10515m();
            drawBottomStretch(edgeEffectM10515m, recordingCanvasBeginRecording);
            edgeEffectM10515m.finish();
        }
        if (c2662y.m10527y()) {
            EdgeEffect edgeEffectM10514l = c2662y.m10514l();
            zDrawLeftStretch = drawTopStretch(edgeEffectM10514l, recordingCanvasBeginRecording) || zDrawLeftStretch;
            if (c2662y.m10505A()) {
                float fM61896m = C21061g.m61896m(this.overscrollEffect.m6722i());
                C2660x c2660x2 = C2660x.f13787a;
                c2660x2.m10499d(c2662y.m10515m(), c2660x2.m10497b(edgeEffectM10514l), fM61896m);
            }
        }
        if (c2662y.m10524v()) {
            EdgeEffect edgeEffectM10513k = c2662y.m10513k();
            drawLeftStretch(edgeEffectM10513k, recordingCanvasBeginRecording);
            edgeEffectM10513k.finish();
        }
        if (c2662y.m10523u()) {
            EdgeEffect edgeEffectM10512j = c2662y.m10512j();
            zDrawLeftStretch = drawRightStretch(edgeEffectM10512j, recordingCanvasBeginRecording) || zDrawLeftStretch;
            if (c2662y.m10525w()) {
                float fM61897n2 = C21061g.m61897n(this.overscrollEffect.m6722i());
                C2660x c2660x3 = C2660x.f13787a;
                c2660x3.m10499d(c2662y.m10513k(), c2660x3.m10497b(edgeEffectM10512j), fM61897n2);
            }
        }
        if (c2662y.m10518p()) {
            EdgeEffect edgeEffectM10509g = c2662y.m10509g();
            drawTopStretch(edgeEffectM10509g, recordingCanvasBeginRecording);
            edgeEffectM10509g.finish();
        }
        if (c2662y.m10517o()) {
            EdgeEffect edgeEffectM10508f = c2662y.m10508f();
            boolean z14 = drawBottomStretch(edgeEffectM10508f, recordingCanvasBeginRecording) || zDrawLeftStretch;
            if (c2662y.m10519q()) {
                float fM61896m2 = C21061g.m61896m(this.overscrollEffect.m6722i());
                C2660x c2660x4 = C2660x.f13787a;
                c2660x4.m10499d(c2662y.m10509g(), c2660x4.m10497b(edgeEffectM10508f), 1 - fM61896m2);
            }
            zDrawLeftStretch = z14;
        }
        if (zDrawLeftStretch) {
            this.overscrollEffect.m6724k();
        }
        float f16 = zShouldDrawHorizontalStretch ? 0.0f : fMo6765w1;
        if (zShouldDrawVerticalStretch) {
            fMo6765w1 = 0.0f;
        }
        EnumC42771t layoutDirection = interfaceC26241c.getLayoutDirection();
        InterfaceC3162d0 interfaceC3162d0M13231b = C3157c.m13231b(recordingCanvasBeginRecording);
        long jMo77893d = interfaceC26241c.mo77893d();
        InterfaceC42755d density = interfaceC26241c.getDrawContext().getDensity();
        EnumC42771t layoutDirection2 = interfaceC26241c.getDrawContext().getLayoutDirection();
        InterfaceC3162d0 interfaceC3162d0Mo77857b = interfaceC26241c.getDrawContext().mo77857b();
        long jMo77859d = interfaceC26241c.getDrawContext().mo77859d();
        C28691c graphicsLayer = interfaceC26241c.getDrawContext().getGraphicsLayer();
        InterfaceC26242d drawContext = interfaceC26241c.getDrawContext();
        drawContext.mo77858c(interfaceC26241c);
        drawContext.mo77856a(layoutDirection);
        drawContext.mo77864i(interfaceC3162d0M13231b);
        drawContext.mo77860e(jMo77893d);
        drawContext.mo77863h(null);
        interfaceC3162d0M13231b.mo13211v();
        try {
            interfaceC26241c.getDrawContext().getTransform().mo77868b(f16, fMo6765w1);
            try {
                interfaceC26241c.mo77875z0();
                interfaceC3162d0M13231b.mo13207n();
                InterfaceC26242d drawContext2 = interfaceC26241c.getDrawContext();
                drawContext2.mo77858c(density);
                drawContext2.mo77856a(layoutDirection2);
                drawContext2.mo77864i(interfaceC3162d0Mo77857b);
                drawContext2.mo77860e(jMo77859d);
                drawContext2.mo77863h(graphicsLayer);
                getRenderNode().endRecording();
                int iSave = canvasM13233d.save();
                canvasM13233d.translate(f14, f15);
                canvasM13233d.drawRenderNode(getRenderNode());
                canvasM13233d.restoreToCount(iSave);
            } finally {
                interfaceC26241c.getDrawContext().getTransform().mo77868b(-f16, -fMo6765w1);
            }
        } catch (Throwable th4) {
            interfaceC3162d0M13231b.mo13207n();
            InterfaceC26242d drawContext3 = interfaceC26241c.getDrawContext();
            drawContext3.mo77858c(density);
            drawContext3.mo77856a(layoutDirection2);
            drawContext3.mo77864i(interfaceC3162d0Mo77857b);
            drawContext3.mo77860e(jMo77859d);
            drawContext3.mo77863h(graphicsLayer);
            throw th4;
        }
    }

    @Override // androidx.compose.p019ui.draw.DrawModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }
}

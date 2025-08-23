package androidx.compose.foundation;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.DrawModifier;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.platform.AbstractC3527s1;
import androidx.compose.p019ui.platform.C3523r1;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;

/* compiled from: AndroidOverscroll.android.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B8\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0017\u001a\u00020\u0016*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\u0016*\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00112\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J'\u0010\u001c\u001a\u00020\u0016*\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00112\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u0018J'\u0010\u001e\u001a\u00020\u0016*\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00112\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u0018J6\u0010&\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00112\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u0013\u0010(\u001a\u00020\u000b*\u00020'H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m122960d2 = {"Landroidx/compose/foundation/DrawGlowOverscrollModifier;", "Landroidx/compose/ui/draw/DrawModifier;", "Landroidx/compose/ui/platform/s1;", "Landroidx/compose/foundation/b;", "overscrollEffect", "Landroidx/compose/foundation/y;", "edgeEffectWrapper", "Landroidx/compose/foundation/z0;", "overscrollConfig", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/r1;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(Landroidx/compose/foundation/b;Landroidx/compose/foundation/y;Landroidx/compose/foundation/z0;Lkotlin/jvm/functions/Function1;)V", "Lf1/f;", "Landroid/widget/EdgeEffect;", "left", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "canvas", "", "drawLeftGlow", "(Lf1/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "top", "drawTopGlow", "right", "drawRightGlow", "bottom", "drawBottomGlow", "", "rotationDegrees", "Ld1/g;", "offset", "edgeEffect", "drawWithRotationAndOffset-ubNVwUQ", "(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "drawWithRotationAndOffset", "Lf1/c;", "draw", "(Lf1/c;)V", "Landroidx/compose/foundation/b;", "Landroidx/compose/foundation/y;", "Landroidx/compose/foundation/z0;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final class DrawGlowOverscrollModifier extends AbstractC3527s1 implements DrawModifier {

    @NotNull
    private final C2662y edgeEffectWrapper;

    @NotNull
    private final OverscrollConfiguration overscrollConfig;

    @NotNull
    private final C1868b overscrollEffect;

    public DrawGlowOverscrollModifier(@NotNull C1868b c1868b, @NotNull C2662y c2662y, @NotNull OverscrollConfiguration overscrollConfiguration, @NotNull Function1<? super C3523r1, Unit> function1) {
        super(function1);
        this.overscrollEffect = c1868b;
        this.edgeEffectWrapper = c2662y;
        this.overscrollConfig = overscrollConfiguration;
    }

    private final boolean drawBottomGlow(InterfaceC26244f interfaceC26244f, EdgeEffect edgeEffect, Canvas canvas) {
        return m279711drawWithRotationAndOffsetubNVwUQ(180.0f, C21062h.m61909a(-C21067m.m61968i(interfaceC26244f.mo77893d()), (-C21067m.m61966g(interfaceC26244f.mo77893d())) + interfaceC26244f.mo6765w1(this.overscrollConfig.getDrawPadding().getBottom())), edgeEffect, canvas);
    }

    private final boolean drawLeftGlow(InterfaceC26244f interfaceC26244f, EdgeEffect edgeEffect, Canvas canvas) {
        return m279711drawWithRotationAndOffsetubNVwUQ(270.0f, C21062h.m61909a(-C21067m.m61966g(interfaceC26244f.mo77893d()), interfaceC26244f.mo6765w1(this.overscrollConfig.getDrawPadding().mo7410b(interfaceC26244f.getLayoutDirection()))), edgeEffect, canvas);
    }

    private final boolean drawRightGlow(InterfaceC26244f interfaceC26244f, EdgeEffect edgeEffect, Canvas canvas) {
        return m279711drawWithRotationAndOffsetubNVwUQ(90.0f, C21062h.m61909a(0.0f, (-C38171b.m114355d(C21067m.m61968i(interfaceC26244f.mo77893d()))) + interfaceC26244f.mo6765w1(this.overscrollConfig.getDrawPadding().mo7411c(interfaceC26244f.getLayoutDirection()))), edgeEffect, canvas);
    }

    private final boolean drawTopGlow(InterfaceC26244f interfaceC26244f, EdgeEffect edgeEffect, Canvas canvas) {
        return m279711drawWithRotationAndOffsetubNVwUQ(0.0f, C21062h.m61909a(0.0f, interfaceC26244f.mo6765w1(this.overscrollConfig.getDrawPadding().getTop())), edgeEffect, canvas);
    }

    /* renamed from: drawWithRotationAndOffset-ubNVwUQ, reason: not valid java name */
    private final boolean m279711drawWithRotationAndOffsetubNVwUQ(float rotationDegrees, long offset, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(rotationDegrees);
        canvas.translate(C21061g.m61896m(offset), C21061g.m61897n(offset));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // androidx.compose.p019ui.draw.DrawModifier
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        this.overscrollEffect.m6731r(interfaceC26241c.mo77893d());
        if (C21067m.m61970k(interfaceC26241c.mo77893d())) {
            interfaceC26241c.mo77875z0();
            return;
        }
        interfaceC26241c.mo77875z0();
        this.overscrollEffect.m6723j().getValue();
        Canvas canvasM13233d = C3157c.m13233d(interfaceC26241c.getDrawContext().mo77857b());
        C2662y c2662y = this.edgeEffectWrapper;
        boolean zDrawLeftGlow = c2662y.m10520r() ? drawLeftGlow(interfaceC26241c, c2662y.m10510h(), canvasM13233d) : false;
        if (c2662y.m10527y()) {
            zDrawLeftGlow = drawTopGlow(interfaceC26241c, c2662y.m10514l(), canvasM13233d) || zDrawLeftGlow;
        }
        if (c2662y.m10523u()) {
            zDrawLeftGlow = drawRightGlow(interfaceC26241c, c2662y.m10512j(), canvasM13233d) || zDrawLeftGlow;
        }
        if (c2662y.m10517o()) {
            zDrawLeftGlow = drawBottomGlow(interfaceC26241c, c2662y.m10508f(), canvasM13233d) || zDrawLeftGlow;
        }
        if (zDrawLeftGlow) {
            this.overscrollEffect.m6724k();
        }
    }

    @Override // androidx.compose.p019ui.draw.DrawModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }
}

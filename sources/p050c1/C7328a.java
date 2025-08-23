package p050c1;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.C26239a;
import p226f1.InterfaceC26244f;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: ComposeDragShadowBuilder.android.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B0\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R%\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, m122960d2 = {"Lc1/a;", "Landroid/view/View$DragShadowBuilder;", "Ll2/d;", "density", "Ld1/m;", "decorationSize", "Lkotlin/Function1;", "Lf1/f;", "", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "<init>", "(Ll2/d;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/graphics/Point;", "outShadowSize", "outShadowTouchPoint", "onProvideShadowMetrics", "(Landroid/graphics/Point;Landroid/graphics/Point;)V", "Landroid/graphics/Canvas;", "canvas", "onDrawShadow", "(Landroid/graphics/Canvas;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll2/d;", "b", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c1.a */
/* loaded from: classes.dex */
public final class C7328a extends View.DragShadowBuilder {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC42755d density;

    /* renamed from: b, reason: from kotlin metadata */
    public final long decorationSize;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC26244f, Unit> drawDragDecoration;

    public /* synthetic */ C7328a(InterfaceC42755d interfaceC42755d, long j14, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC42755d, j14, function1);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(@NotNull Canvas canvas) {
        C26239a c26239a = new C26239a();
        InterfaceC42755d interfaceC42755d = this.density;
        long j14 = this.decorationSize;
        EnumC42771t enumC42771t = EnumC42771t.Ltr;
        InterfaceC3162d0 interfaceC3162d0M13231b = C3157c.m13231b(canvas);
        Function1<InterfaceC26244f, Unit> function1 = this.drawDragDecoration;
        C26239a.DrawParams drawParams = c26239a.getDrawParams();
        InterfaceC42755d density = drawParams.getDensity();
        EnumC42771t layoutDirection = drawParams.getLayoutDirection();
        InterfaceC3162d0 canvas2 = drawParams.getCanvas();
        long size = drawParams.getSize();
        C26239a.DrawParams drawParams2 = c26239a.getDrawParams();
        drawParams2.m77853j(interfaceC42755d);
        drawParams2.m77854k(enumC42771t);
        drawParams2.m77852i(interfaceC3162d0M13231b);
        drawParams2.m77855l(j14);
        interfaceC3162d0M13231b.mo13211v();
        function1.invoke(c26239a);
        interfaceC3162d0M13231b.mo13207n();
        C26239a.DrawParams drawParams3 = c26239a.getDrawParams();
        drawParams3.m77853j(density);
        drawParams3.m77854k(layoutDirection);
        drawParams3.m77852i(canvas2);
        drawParams3.m77855l(size);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(@NotNull Point outShadowSize, @NotNull Point outShadowTouchPoint) {
        InterfaceC42755d interfaceC42755d = this.density;
        outShadowSize.set(interfaceC42755d.mo6757S0(interfaceC42755d.mo6766x(C21067m.m61968i(this.decorationSize))), interfaceC42755d.mo6757S0(interfaceC42755d.mo6766x(C21067m.m61966g(this.decorationSize))));
        outShadowTouchPoint.set(outShadowSize.x / 2, outShadowSize.y / 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7328a(InterfaceC42755d interfaceC42755d, long j14, Function1<? super InterfaceC26244f, Unit> function1) {
        this.density = interfaceC42755d;
        this.decorationSize = j14;
        this.drawDragDecoration = function1;
    }
}

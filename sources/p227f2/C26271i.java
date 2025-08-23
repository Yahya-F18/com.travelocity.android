package p227f2;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.AbstractC3156b2;
import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.C3191k1;
import androidx.compose.p019ui.graphics.C3237w;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.graphics.Shadow;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21067m;
import p226f1.AbstractC26245g;
import p226f1.C26248j;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p258g2.C28729d;
import p307i2.C33520k;

/* compiled from: AndroidTextPaint.android.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J,\u0010\u001a\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010#R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b(\u0010)R(\u0010\u000e\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b0\u0010!\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0010R*\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001a\u00101\u0012\u0004\b6\u0010!\u001a\u0004\b2\u00103\"\u0004\b4\u00105R2\u0010?\u001a\u0012\u0012\f\u0012\n\u0018\u000108j\u0004\u0018\u0001`9\u0018\u0001078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R0\u0010F\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0018\n\u0004\b\u001e\u0010@\u0012\u0004\bE\u0010!\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010GR*\u0010K\u001a\u00020'2\u0006\u0010H\u001a\u00020'8F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b%\u0010I\"\u0004\b+\u0010JR\u0014\u0010M\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010L\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006N"}, m122960d2 = {"Lf2/i;", "Landroid/text/TextPaint;", "", "flags", "", "density", "<init>", "(IF)V", "Li2/k;", "textDecoration", "", "i", "(Li2/k;)V", "Landroidx/compose/ui/graphics/d2;", IconElement.JSON_PROPERTY_SHADOW, "h", "(Landroidx/compose/ui/graphics/d2;)V", "Landroidx/compose/ui/graphics/Color;", "color", PhoneLaunchActivity.TAG, "(J)V", "Landroidx/compose/ui/graphics/b0;", "brush", "Ld1/m;", "size", "alpha", "e", "(Landroidx/compose/ui/graphics/b0;JF)V", "Lf1/g;", "drawStyle", "g", "(Lf1/g;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Landroidx/compose/ui/graphics/j1;", "Landroidx/compose/ui/graphics/j1;", "backingComposePaint", "b", "Li2/k;", "Landroidx/compose/ui/graphics/w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "backingBlendMode", "d", "Landroidx/compose/ui/graphics/d2;", "getShadow$ui_text_release", "()Landroidx/compose/ui/graphics/d2;", "setShadow$ui_text_release", "getShadow$ui_text_release$annotations", "Landroidx/compose/ui/graphics/b0;", "getBrush$ui_text_release", "()Landroidx/compose/ui/graphics/b0;", "setBrush$ui_text_release", "(Landroidx/compose/ui/graphics/b0;)V", "getBrush$ui_text_release$annotations", "Ln0/d3;", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "Ln0/d3;", "getShaderState$ui_text_release", "()Ln0/d3;", "setShaderState$ui_text_release", "(Ln0/d3;)V", "shaderState", "Ld1/m;", "getBrushSize-VsRJwc0$ui_text_release", "()Ld1/m;", "setBrushSize-iaC8Vc4$ui_text_release", "(Ld1/m;)V", "getBrushSize-VsRJwc0$ui_text_release$annotations", "brushSize", "Lf1/g;", "value", "()I", "(I)V", "blendMode", "()Landroidx/compose/ui/graphics/j1;", "composePaint", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f2.i */
/* loaded from: classes.dex */
public final class C26271i extends TextPaint {

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC3187j1 backingComposePaint;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C33520k textDecoration;

    /* renamed from: c, reason: from kotlin metadata */
    public int backingBlendMode;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Shadow shadow;

    /* renamed from: e, reason: from kotlin metadata */
    public AbstractC3154b0 brush;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC53426d3<? extends Shader> shaderState;

    /* renamed from: g, reason: from kotlin metadata */
    public C21067m brushSize;

    /* renamed from: h, reason: from kotlin metadata */
    public AbstractC26245g drawStyle;

    /* compiled from: AndroidTextPaint.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "g", "()Landroid/graphics/Shader;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: f2.i$a */
    public static final class a extends Lambda implements Function0<Shader> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3154b0 f95292d;

        /* renamed from: e */
        public final /* synthetic */ long f95293e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3154b0 abstractC3154b0, long j14) {
            super(0);
            this.f95292d = abstractC3154b0;
            this.f95293e = j14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Shader invoke() {
            return ((AbstractC3156b2) this.f95292d).mo13140b(this.f95293e);
        }
    }

    public C26271i(int i14, float f14) {
        super(i14);
        ((TextPaint) this).density = f14;
        this.textDecoration = C33520k.INSTANCE.m99540c();
        this.backingBlendMode = InterfaceC26244f.INSTANCE.m77896a();
        this.shadow = Shadow.INSTANCE.m13271a();
    }

    /* renamed from: a */
    public final void m78003a() {
        this.shaderState = null;
        this.brush = null;
        this.brushSize = null;
        setShader(null);
    }

    /* renamed from: b, reason: from getter */
    public final int getBackingBlendMode() {
        return this.backingBlendMode;
    }

    /* renamed from: c */
    public final InterfaceC3187j1 m78005c() {
        InterfaceC3187j1 interfaceC3187j1 = this.backingComposePaint;
        if (interfaceC3187j1 != null) {
            return interfaceC3187j1;
        }
        InterfaceC3187j1 interfaceC3187j1M13419b = C3189k.m13419b(this);
        this.backingComposePaint = interfaceC3187j1M13419b;
        return interfaceC3187j1M13419b;
    }

    /* renamed from: d */
    public final void m78006d(int i14) {
        if (C3237w.m13694E(i14, this.backingBlendMode)) {
            return;
        }
        m78005c().mo13391B(i14);
        this.backingBlendMode = i14;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m78007e(androidx.compose.p019ui.graphics.AbstractC3154b0 r5, long r6, float r8) {
        /*
            r4 = this;
            if (r5 != 0) goto L6
            r4.m78003a()
            return
        L6:
            boolean r0 = r5 instanceof androidx.compose.p019ui.graphics.SolidColor
            if (r0 == 0) goto L18
            androidx.compose.ui.graphics.SolidColor r5 = (androidx.compose.p019ui.graphics.SolidColor) r5
            long r5 = r5.getValue()
            long r5 = p307i2.C33522m.m99563c(r5, r8)
            r4.m78008f(r5)
            return
        L18:
            boolean r0 = r5 instanceof androidx.compose.p019ui.graphics.AbstractC3156b2
            if (r0 == 0) goto L6a
            androidx.compose.ui.graphics.b0 r0 = r4.brush
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r5)
            r1 = 0
            if (r0 == 0) goto L35
            d1.m r0 = r4.brushSize
            if (r0 != 0) goto L2b
            r0 = r1
            goto L33
        L2b:
            long r2 = r0.getPackedValue()
            boolean r0 = p165d1.C21067m.m61965f(r2, r6)
        L33:
            if (r0 != 0) goto L54
        L35:
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 == 0) goto L3f
            r1 = 1
        L3f:
            if (r1 == 0) goto L54
            r4.brush = r5
            d1.m r0 = p165d1.C21067m.m61962c(r6)
            r4.brushSize = r0
            f2.i$a r0 = new f2.i$a
            r0.<init>(r5, r6)
            n0.d3 r5 = kotlin.C53493s2.m167617d(r0)
            r4.shaderState = r5
        L54:
            androidx.compose.ui.graphics.j1 r5 = r4.m78005c()
            n0.d3<? extends android.graphics.Shader> r6 = r4.shaderState
            if (r6 == 0) goto L63
            java.lang.Object r6 = r6.getValue()
            android.graphics.Shader r6 = (android.graphics.Shader) r6
            goto L64
        L63:
            r6 = 0
        L64:
            r5.mo13394E(r6)
            p227f2.C26272j.m78013a(r4, r8)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p227f2.C26271i.m78007e(androidx.compose.ui.graphics.b0, long, float):void");
    }

    /* renamed from: f */
    public final void m78008f(long color) {
        if (color != 16) {
            setColor(ColorKt.m279789toArgb8_81llA(color));
            m78003a();
        }
    }

    /* renamed from: g */
    public final void m78009g(AbstractC26245g drawStyle) {
        if (drawStyle == null || Intrinsics.m123810e(this.drawStyle, drawStyle)) {
            return;
        }
        this.drawStyle = drawStyle;
        if (Intrinsics.m123810e(drawStyle, C26248j.f95199a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (drawStyle instanceof Stroke) {
            m78005c().mo13412y(C3191k1.INSTANCE.m13451b());
            Stroke stroke = (Stroke) drawStyle;
            m78005c().mo13413z(stroke.getWidth());
            m78005c().mo13411x(stroke.getMiter());
            m78005c().mo13405r(stroke.getJoin());
            m78005c().mo13402o(stroke.getCap());
            m78005c().mo13392C(stroke.getPathEffect());
        }
    }

    /* renamed from: h */
    public final void m78010h(Shadow shadow) {
        if (shadow == null || Intrinsics.m123810e(this.shadow, shadow)) {
            return;
        }
        this.shadow = shadow;
        if (Intrinsics.m123810e(shadow, Shadow.INSTANCE.m13271a())) {
            clearShadowLayer();
        } else {
            setShadowLayer(C28729d.m85663b(this.shadow.getBlurRadius()), C21061g.m61896m(this.shadow.getOffset()), C21061g.m61897n(this.shadow.getOffset()), ColorKt.m279789toArgb8_81llA(this.shadow.getColor()));
        }
    }

    /* renamed from: i */
    public final void m78011i(C33520k textDecoration) {
        if (textDecoration == null || Intrinsics.m123810e(this.textDecoration, textDecoration)) {
            return;
        }
        this.textDecoration = textDecoration;
        C33520k.Companion companion = C33520k.INSTANCE;
        setUnderlineText(textDecoration.m99535d(companion.m99541d()));
        setStrikeThruText(this.textDecoration.m99535d(companion.m99539b()));
    }
}

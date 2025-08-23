package androidx.compose.p019ui.platform;

import android.graphics.Canvas;
import android.os.Build;
import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.C3152a2;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.C3204n2;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.C3222t0;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21068n;
import p165d1.MutableRect;
import p226f1.C26239a;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p257g1.C28690b;
import p257g1.C28691c;
import p257g1.C28693e;
import p396l2.C42757f;
import p396l2.C42765n;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p501p1.InterfaceC59307w0;

/* compiled from: GraphicsLayerOwnerLayer.android.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002Bi\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u00128\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!H\u0016ø\u0001\u0000¢\u0006\u0004\b#\u0010 J!\u0010$\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000fH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000fH\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u000fH\u0016¢\u0006\u0004\b)\u0010'J\"\u0010,\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.2\u0006\u0010+\u001a\u00020\u001bH\u0016¢\u0006\u0004\b0\u00101JW\u00102\u001a\u00020\u000f28\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016¢\u0006\u0004\b2\u00103J\u001a\u00106\u001a\u00020\u000f2\u0006\u00105\u001a\u000204H\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u001a\u00108\u001a\u00020\u000f2\u0006\u00105\u001a\u000204H\u0016ø\u0001\u0000¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\u000fH\u0002¢\u0006\u0004\b9\u0010'J\u000f\u0010:\u001a\u00020\u000fH\u0002¢\u0006\u0004\b:\u0010'J\u0015\u0010;\u001a\u000204H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u0004\u0018\u000104H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020\u000fH\u0002¢\u0006\u0004\b>\u0010'J\u0017\u0010?\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b?\u0010@R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010AR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010BR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010CRJ\u0010\u0010\u001a6\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010DR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010ER\u001c\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b8\u0010FR\u0016\u0010H\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010GR\u001a\u0010J\u001a\u0002048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u0010IR\u001e\u0010L\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bK\u0010IR$\u0010P\u001a\u00020\u001b2\u0006\u0010M\u001a\u00020\u001b8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b?\u0010G\"\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010RR\u0016\u0010V\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010UR\u0014\u0010\u0016\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010XR\u0016\u0010[\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010ZR\u001c\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b>\u0010FR\u0018\u0010`\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010j\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010GR%\u0010p\u001a\u0013\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020\u000f0k¢\u0006\u0002\bm8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010o\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006q"}, m122960d2 = {"Landroidx/compose/ui/platform/l1;", "Lp1/w0;", "", "Lg1/c;", "graphicsLayer", "Landroidx/compose/ui/graphics/x0;", "context", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/d0;", "Lkotlin/ParameterName;", "name", "canvas", "parentLayer", "", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "<init>", "(Lg1/c;Landroidx/compose/ui/graphics/x0;Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/a2;", "scope", "h", "(Landroidx/compose/ui/graphics/a2;)V", "Ld1/g;", "position", "", "g", "(J)Z", "Ll2/n;", "j", "(J)V", "Ll2/r;", "size", PhoneLaunchActivity.TAG, "b", "(Landroidx/compose/ui/graphics/d0;Lg1/c;)V", "k", "()V", "invalidate", "destroy", "point", "inverse", "e", "(JZ)J", "Ld1/e;", "rect", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld1/e;Z)V", "d", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/f1;", "matrix", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([F)V", "i", "q", "s", "o", "()[F", "n", "r", "m", "(Landroidx/compose/ui/graphics/d0;)V", "Lg1/c;", "Landroidx/compose/ui/graphics/x0;", "Landroidx/compose/ui/platform/AndroidComposeView;", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "J", "Z", "isDestroyed", "[F", "matrixCache", "l", "inverseMatrixCache", "value", "p", "(Z)V", "isDirty", "Ll2/d;", "Ll2/d;", "density", "Ll2/t;", "Ll2/t;", "layoutDirection", "Lf1/a;", "Lf1/a;", "", "I", "mutatedFields", "Landroidx/compose/ui/graphics/n2;", "transformOrigin", "Landroidx/compose/ui/graphics/h1;", "Landroidx/compose/ui/graphics/h1;", "outline", "Landroidx/compose/ui/graphics/l1;", "t", "Landroidx/compose/ui/graphics/l1;", "tmpPath", "Landroidx/compose/ui/graphics/j1;", "u", "Landroidx/compose/ui/graphics/j1;", "softwareLayerPaint", Defaults.ABLY_VERSION_PARAM, "drawnWithEnabledZ", "Lkotlin/Function1;", "Lf1/f;", "Lkotlin/ExtensionFunctionType;", "w", "Lkotlin/jvm/functions/Function1;", "recordLambda", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.l1 */
/* loaded from: classes.dex */
public final class C3493l1 implements InterfaceC59307w0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C28691c graphicsLayer;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC3241x0 context;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AndroidComposeView ownerView;

    /* renamed from: g, reason: from kotlin metadata */
    public Function2<? super InterfaceC3162d0, ? super C28691c, Unit> drawBlock;

    /* renamed from: h, reason: from kotlin metadata */
    public Function0<Unit> invalidateParentLayer;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean isDestroyed;

    /* renamed from: l, reason: from kotlin metadata */
    public float[] inverseMatrixCache;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isDirty;

    /* renamed from: q, reason: from kotlin metadata */
    public int mutatedFields;

    /* renamed from: s, reason: from kotlin metadata */
    public AbstractC3179h1 outline;

    /* renamed from: t, reason: from kotlin metadata */
    public InterfaceC3195l1 tmpPath;

    /* renamed from: u, reason: from kotlin metadata */
    public InterfaceC3187j1 softwareLayerPaint;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean drawnWithEnabledZ;

    /* renamed from: i, reason: from kotlin metadata */
    public long size = C42770s.m134851a(Integer.MAX_VALUE, Integer.MAX_VALUE);

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final float[] matrixCache = C3171f1.m13282c(null, 1, null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public InterfaceC42755d density = C42757f.m134756b(1.0f, 0.0f, 2, null);

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public EnumC42771t layoutDirection = EnumC42771t.Ltr;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C26239a scope = new C26239a();

    /* renamed from: r, reason: from kotlin metadata */
    public long transformOrigin = C3204n2.INSTANCE.m13515a();

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC26244f, Unit> recordLambda = new a();

    /* compiled from: GraphicsLayerOwnerLayer.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.platform.l1$a */
    public static final class a extends Lambda implements Function1<InterfaceC26244f, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            C3493l1 c3493l1 = C3493l1.this;
            InterfaceC3162d0 interfaceC3162d0Mo77857b = interfaceC26244f.getDrawContext().mo77857b();
            Function2 function2 = c3493l1.drawBlock;
            if (function2 != null) {
                function2.invoke(interfaceC3162d0Mo77857b, interfaceC26244f.getDrawContext().getGraphicsLayer());
            }
        }
    }

    public C3493l1(@NotNull C28691c c28691c, InterfaceC3241x0 interfaceC3241x0, @NotNull AndroidComposeView androidComposeView, @NotNull Function2<? super InterfaceC3162d0, ? super C28691c, Unit> function2, @NotNull Function0<Unit> function0) {
        this.graphicsLayer = c28691c;
        this.context = interfaceC3241x0;
        this.ownerView = androidComposeView;
        this.drawBlock = function2;
        this.invalidateParentLayer = function0;
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: a */
    public void mo14855a(@NotNull MutableRect rect, boolean inverse) {
        if (!inverse) {
            C3171f1.m13286g(m15129o(), rect);
            return;
        }
        float[] fArrM15128n = m15128n();
        if (fArrM15128n == null) {
            rect.m61878g(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            C3171f1.m13286g(fArrM15128n, rect);
        }
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: b */
    public void mo14856b(@NotNull InterfaceC3162d0 canvas, C28691c parentLayer) {
        Canvas canvasM13233d = C3157c.m13233d(canvas);
        if (canvasM13233d.isHardwareAccelerated()) {
            mo14865k();
            this.drawnWithEnabledZ = this.graphicsLayer.m85516u() > 0.0f;
            InterfaceC26242d drawContext = this.scope.getDrawContext();
            drawContext.mo77864i(canvas);
            drawContext.mo77863h(parentLayer);
            C28693e.m85562a(this.scope, this.graphicsLayer);
            return;
        }
        float fM134810j = C42765n.m134810j(this.graphicsLayer.getTopLeft());
        float fM134811k = C42765n.m134811k(this.graphicsLayer.getTopLeft());
        float fM134846g = fM134810j + C42769r.m134846g(this.size);
        float fM134845f = fM134811k + C42769r.m134845f(this.size);
        if (this.graphicsLayer.m85504i() < 1.0f) {
            InterfaceC3187j1 interfaceC3187j1M13418a = this.softwareLayerPaint;
            if (interfaceC3187j1M13418a == null) {
                interfaceC3187j1M13418a = C3189k.m13418a();
                this.softwareLayerPaint = interfaceC3187j1M13418a;
            }
            interfaceC3187j1M13418a.mo13399c(this.graphicsLayer.m85504i());
            canvasM13233d.saveLayer(fM134810j, fM134811k, fM134846g, fM134845f, interfaceC3187j1M13418a.getInternalPaint());
        } else {
            canvas.mo13211v();
        }
        canvas.mo13196b(fM134810j, fM134811k);
        canvas.mo13212w(m15129o());
        if (this.graphicsLayer.getClip()) {
            m15127m(canvas);
        }
        Function2<? super InterfaceC3162d0, ? super C28691c, Unit> function2 = this.drawBlock;
        if (function2 != null) {
            function2.invoke(canvas, null);
        }
        canvas.mo13207n();
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: c */
    public void mo14857c(@NotNull float[] matrix) {
        C3171f1.m13293n(matrix, m15129o());
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: d */
    public void mo14858d(@NotNull Function2<? super InterfaceC3162d0, ? super C28691c, Unit> drawBlock, @NotNull Function0<Unit> invalidateParentLayer) {
        InterfaceC3241x0 interfaceC3241x0 = this.context;
        if (interfaceC3241x0 == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.graphicsLayer.getIsReleased()) {
            throw new IllegalArgumentException("layer should have been released before reuse");
        }
        this.graphicsLayer = interfaceC3241x0.mo12871a();
        this.isDestroyed = false;
        this.drawBlock = drawBlock;
        this.invalidateParentLayer = invalidateParentLayer;
        this.transformOrigin = C3204n2.INSTANCE.m13515a();
        this.drawnWithEnabledZ = false;
        this.size = C42770s.m134851a(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.outline = null;
        this.mutatedFields = 0;
    }

    @Override // p501p1.InterfaceC59307w0
    public void destroy() {
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.isDestroyed = true;
        m15130p(false);
        InterfaceC3241x0 interfaceC3241x0 = this.context;
        if (interfaceC3241x0 != null) {
            interfaceC3241x0.mo12872b(this.graphicsLayer);
            this.ownerView.m14752G0(this);
        }
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: e */
    public long mo14859e(long point, boolean inverse) {
        if (!inverse) {
            return C3171f1.m13285f(m15129o(), point);
        }
        float[] fArrM15128n = m15128n();
        return fArrM15128n != null ? C3171f1.m13285f(fArrM15128n, point) : C21061g.INSTANCE.m61906a();
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: f */
    public void mo14860f(long size) {
        if (C42769r.m134844e(size, this.size)) {
            return;
        }
        this.size = size;
        invalidate();
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: g */
    public boolean mo14861g(long position) {
        float fM61896m = C21061g.m61896m(position);
        float fM61897n = C21061g.m61897n(position);
        if (this.graphicsLayer.getClip()) {
            return C3509o2.m15186c(this.graphicsLayer.m85509n(), fM61896m, fM61897n, null, null, 24, null);
        }
        return true;
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: h */
    public void mo14862h(@NotNull C3152a2 scope) {
        boolean z14;
        int iM85461b;
        Function0<Unit> function0;
        int mutatedFields = scope.getMutatedFields() | this.mutatedFields;
        this.layoutDirection = scope.getLayoutDirection();
        this.density = scope.getGraphicsDensity();
        int i14 = mutatedFields & 4096;
        if (i14 != 0) {
            this.transformOrigin = scope.getTransformOrigin();
        }
        if ((mutatedFields & 1) != 0) {
            this.graphicsLayer.m85489X(scope.getScaleX());
        }
        if ((mutatedFields & 2) != 0) {
            this.graphicsLayer.m85490Y(scope.getScaleY());
        }
        if ((mutatedFields & 4) != 0) {
            this.graphicsLayer.m85475J(scope.getAlpha());
        }
        if ((mutatedFields & 8) != 0) {
            this.graphicsLayer.m85496d0(scope.getTranslationX());
        }
        if ((mutatedFields & 16) != 0) {
            this.graphicsLayer.m85498e0(scope.getTranslationY());
        }
        if ((mutatedFields & 32) != 0) {
            this.graphicsLayer.m85491Z(scope.getShadowElevation());
            if (scope.getShadowElevation() > 0.0f && !this.drawnWithEnabledZ && (function0 = this.invalidateParentLayer) != null) {
                function0.invoke();
            }
        }
        if ((mutatedFields & 64) != 0) {
            this.graphicsLayer.m85476K(scope.getAmbientShadowColor());
        }
        if ((mutatedFields & 128) != 0) {
            this.graphicsLayer.m85493b0(scope.getSpotShadowColor());
        }
        if ((mutatedFields & 1024) != 0) {
            this.graphicsLayer.m85487V(scope.getRotationZ());
        }
        if ((mutatedFields & 256) != 0) {
            this.graphicsLayer.m85485T(scope.getRotationX());
        }
        if ((mutatedFields & 512) != 0) {
            this.graphicsLayer.m85486U(scope.getRotationY());
        }
        if ((mutatedFields & 2048) != 0) {
            this.graphicsLayer.m85477L(scope.getCameraDistance());
        }
        if (i14 != 0) {
            if (C3204n2.m13509e(this.transformOrigin, C3204n2.INSTANCE.m13515a())) {
                this.graphicsLayer.m85481P(C21061g.INSTANCE.m61907b());
            } else {
                this.graphicsLayer.m85481P(C21062h.m61909a(C3204n2.m13510f(this.transformOrigin) * C42769r.m134846g(this.size), C3204n2.m13511g(this.transformOrigin) * C42769r.m134845f(this.size)));
            }
        }
        if ((mutatedFields & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            this.graphicsLayer.m85478M(scope.getClip());
        }
        if ((131072 & mutatedFields) != 0) {
            this.graphicsLayer.m85484S(scope.getRenderEffect());
        }
        if ((32768 & mutatedFields) != 0) {
            C28691c c28691c = this.graphicsLayer;
            int compositingStrategy = scope.getCompositingStrategy();
            C3222t0.Companion companion = C3222t0.INSTANCE;
            if (C3222t0.m13583g(compositingStrategy, companion.m13587a())) {
                iM85461b = C28690b.INSTANCE.m85460a();
            } else if (C3222t0.m13583g(compositingStrategy, companion.m13589c())) {
                iM85461b = C28690b.INSTANCE.m85462c();
            } else {
                if (!C3222t0.m13583g(compositingStrategy, companion.m13588b())) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
                iM85461b = C28690b.INSTANCE.m85461b();
            }
            c28691c.m85479N(iM85461b);
        }
        if (Intrinsics.m123810e(this.outline, scope.getOutline())) {
            z14 = false;
        } else {
            this.outline = scope.getOutline();
            m15133s();
            z14 = true;
        }
        this.mutatedFields = scope.getMutatedFields();
        if (mutatedFields != 0 || z14) {
            m15131q();
        }
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: i */
    public void mo14863i(@NotNull float[] matrix) {
        float[] fArrM15128n = m15128n();
        if (fArrM15128n != null) {
            C3171f1.m13293n(matrix, fArrM15128n);
        }
    }

    @Override // p501p1.InterfaceC59307w0
    public void invalidate() {
        if (this.isDirty || this.isDestroyed) {
            return;
        }
        this.ownerView.invalidate();
        m15130p(true);
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: j */
    public void mo14864j(long position) {
        this.graphicsLayer.m85494c0(position);
        m15131q();
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: k */
    public void mo14865k() {
        if (this.isDirty) {
            if (!C3204n2.m13509e(this.transformOrigin, C3204n2.INSTANCE.m13515a()) && !C42769r.m134844e(this.graphicsLayer.getSize(), this.size)) {
                this.graphicsLayer.m85481P(C21062h.m61909a(C3204n2.m13510f(this.transformOrigin) * C42769r.m134846g(this.size), C3204n2.m13511g(this.transformOrigin) * C42769r.m134845f(this.size)));
            }
            this.graphicsLayer.m85470E(this.density, this.layoutDirection, this.size, this.recordLambda);
            m15130p(false);
        }
    }

    /* renamed from: m */
    public final void m15127m(InterfaceC3162d0 canvas) {
        if (this.graphicsLayer.getClip()) {
            AbstractC3179h1 abstractC3179h1M85509n = this.graphicsLayer.m85509n();
            if (abstractC3179h1M85509n instanceof AbstractC3179h1.b) {
                InterfaceC3162d0.m13261p(canvas, ((AbstractC3179h1.b) abstractC3179h1M85509n).m13349b(), 0, 2, null);
                return;
            }
            if (!(abstractC3179h1M85509n instanceof AbstractC3179h1.c)) {
                if (abstractC3179h1M85509n instanceof AbstractC3179h1.a) {
                    InterfaceC3162d0.m13260o(canvas, ((AbstractC3179h1.a) abstractC3179h1M85509n).getPath(), 0, 2, null);
                    return;
                }
                return;
            }
            InterfaceC3195l1 interfaceC3195l1M13537a = this.tmpPath;
            if (interfaceC3195l1M13537a == null) {
                interfaceC3195l1M13537a = C3213q.m13537a();
                this.tmpPath = interfaceC3195l1M13537a;
            }
            interfaceC3195l1M13537a.reset();
            InterfaceC3195l1.m13487r(interfaceC3195l1M13537a, ((AbstractC3179h1.c) abstractC3179h1M85509n).getRoundRect(), null, 2, null);
            InterfaceC3162d0.m13260o(canvas, interfaceC3195l1M13537a, 0, 2, null);
        }
    }

    /* renamed from: n */
    public final float[] m15128n() {
        float[] fArrM15129o = m15129o();
        float[] fArrM13282c = this.inverseMatrixCache;
        if (fArrM13282c == null) {
            fArrM13282c = C3171f1.m13282c(null, 1, null);
            this.inverseMatrixCache = fArrM13282c;
        }
        if (C3531t1.m15221a(fArrM15129o, fArrM13282c)) {
            return fArrM13282c;
        }
        return null;
    }

    /* renamed from: o */
    public final float[] m15129o() {
        m15132r();
        return this.matrixCache;
    }

    /* renamed from: p */
    public final void m15130p(boolean z14) {
        if (z14 != this.isDirty) {
            this.isDirty = z14;
            this.ownerView.m14786x0(this, z14);
        }
    }

    /* renamed from: q */
    public final void m15131q() {
        C3515p3.f19732a.m15204a(this.ownerView);
    }

    /* renamed from: r */
    public final void m15132r() {
        C28691c c28691c = this.graphicsLayer;
        long jM61977b = C21062h.m61912d(c28691c.getPivotOffset()) ? C21068n.m61977b(C42770s.m134855e(this.size)) : c28691c.getPivotOffset();
        C3171f1.m13287h(this.matrixCache);
        float[] fArr = this.matrixCache;
        float[] fArrM13282c = C3171f1.m13282c(null, 1, null);
        C3171f1.m13296q(fArrM13282c, -C21061g.m61896m(jM61977b), -C21061g.m61897n(jM61977b), 0.0f, 4, null);
        C3171f1.m13293n(fArr, fArrM13282c);
        float[] fArr2 = this.matrixCache;
        float[] fArrM13282c2 = C3171f1.m13282c(null, 1, null);
        C3171f1.m13296q(fArrM13282c2, c28691c.m85519x(), c28691c.m85520y(), 0.0f, 4, null);
        C3171f1.m13288i(fArrM13282c2, c28691c.m85511p());
        C3171f1.m13289j(fArrM13282c2, c28691c.m85512q());
        C3171f1.m13290k(fArrM13282c2, c28691c.m85513r());
        C3171f1.m13292m(fArrM13282c2, c28691c.m85514s(), c28691c.m85515t(), 0.0f, 4, null);
        C3171f1.m13293n(fArr2, fArrM13282c2);
        float[] fArr3 = this.matrixCache;
        float[] fArrM13282c3 = C3171f1.m13282c(null, 1, null);
        C3171f1.m13296q(fArrM13282c3, C21061g.m61896m(jM61977b), C21061g.m61897n(jM61977b), 0.0f, 4, null);
        C3171f1.m13293n(fArr3, fArrM13282c3);
    }

    /* renamed from: s */
    public final void m15133s() {
        Function0<Unit> function0;
        AbstractC3179h1 abstractC3179h1 = this.outline;
        if (abstractC3179h1 == null) {
            return;
        }
        C28693e.m85563b(this.graphicsLayer, abstractC3179h1);
        if (!(abstractC3179h1 instanceof AbstractC3179h1.a) || Build.VERSION.SDK_INT >= 33 || (function0 = this.invalidateParentLayer) == null) {
            return;
        }
        function0.invoke();
    }
}

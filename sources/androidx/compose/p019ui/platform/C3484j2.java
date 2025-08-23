package androidx.compose.p019ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import androidx.compose.p019ui.graphics.C3152a2;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.C3166e0;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.C3204n2;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.MutableRect;
import p257g1.C28691c;
import p396l2.C42765n;
import p396l2.C42769r;
import p501p1.InterfaceC59307w0;

/* compiled from: RenderNodeLayer.android.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u0000 \\2\u00020\u00012\u00020\u0002:\u0001$BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00128\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020!H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010\u0013J!\u0010$\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u0013J\u000f\u0010'\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010\u0013J\"\u0010*\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\b.\u0010/JW\u00100\u001a\u00020\f28\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0016¢\u0006\u0004\b0\u00101J\u001a\u00104\u001a\u00020\f2\u0006\u00103\u001a\u000202H\u0016ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u001a\u00106\u001a\u00020\f2\u0006\u00103\u001a\u000202H\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00105J\u0017\u00107\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u00108R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b0\u00109\u001a\u0004\b:\u0010;RJ\u0010\r\u001a6\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010<R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010=R$\u0010B\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u001a8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001b\u0010?\"\u0004\b@\u0010AR\u0014\u0010E\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010DR\u0016\u0010F\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010?R\u0016\u0010G\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010?R\u0018\u0010J\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020L0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010PR\u001c\u0010T\u001a\u00020R8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010SR\u0014\u0010W\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010[\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010Z\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006]"}, m122960d2 = {"Landroidx/compose/ui/platform/j2;", "Lp1/w0;", "", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/d0;", "Lkotlin/ParameterName;", "name", "canvas", "Lg1/c;", "parentLayer", "", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "n", "()V", "Landroidx/compose/ui/graphics/a2;", "scope", "h", "(Landroidx/compose/ui/graphics/a2;)V", "Ld1/g;", "position", "", "g", "(J)Z", "Ll2/r;", "size", PhoneLaunchActivity.TAG, "(J)V", "Ll2/n;", "j", "invalidate", "b", "(Landroidx/compose/ui/graphics/d0;Lg1/c;)V", "k", "destroy", "point", "inverse", "e", "(JZ)J", "Ld1/e;", "rect", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld1/e;Z)V", "d", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/f1;", "matrix", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([F)V", "i", "l", "(Landroidx/compose/ui/graphics/d0;)V", "Landroidx/compose/ui/platform/AndroidComposeView;", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "value", "Z", "m", "(Z)V", "isDirty", "Landroidx/compose/ui/platform/a2;", "Landroidx/compose/ui/platform/a2;", "outlineResolver", "isDestroyed", "drawnWithZ", "Landroidx/compose/ui/graphics/j1;", "Landroidx/compose/ui/graphics/j1;", "softwareLayerPaint", "Landroidx/compose/ui/platform/v1;", "Landroidx/compose/ui/platform/f1;", "Landroidx/compose/ui/platform/v1;", "matrixCache", "Landroidx/compose/ui/graphics/e0;", "Landroidx/compose/ui/graphics/e0;", "canvasHolder", "Landroidx/compose/ui/graphics/n2;", "J", "transformOrigin", "o", "Landroidx/compose/ui/platform/f1;", "renderNode", "", "p", "I", "mutatedFields", "q", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.j2 */
/* loaded from: classes.dex */
public final class C3484j2 implements InterfaceC59307w0 {

    /* renamed from: r */
    public static final int f19567r = 8;

    /* renamed from: s */
    @NotNull
    public static final Function2<InterfaceC3463f1, Matrix, Unit> f19568s = a.f19582d;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AndroidComposeView ownerView;

    /* renamed from: e, reason: from kotlin metadata */
    public Function2<? super InterfaceC3162d0, ? super C28691c, Unit> drawBlock;

    /* renamed from: f, reason: from kotlin metadata */
    public Function0<Unit> invalidateParentLayer;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isDirty;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isDestroyed;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean drawnWithZ;

    /* renamed from: k, reason: from kotlin metadata */
    public InterfaceC3187j1 softwareLayerPaint;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3463f1 renderNode;

    /* renamed from: p, reason: from kotlin metadata */
    public int mutatedFields;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C3439a2 outlineResolver = new C3439a2();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C3539v1<InterfaceC3463f1> matrixCache = new C3539v1<>(f19568s);

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C3166e0 canvasHolder = new C3166e0();

    /* renamed from: n, reason: from kotlin metadata */
    public long transformOrigin = C3204n2.INSTANCE.m13515a();

    /* compiled from: RenderNodeLayer.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroidx/compose/ui/platform/f1;", "rn", "Landroid/graphics/Matrix;", "matrix", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/platform/f1;Landroid/graphics/Matrix;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.j2$a */
    public static final class a extends Lambda implements Function2<InterfaceC3463f1, Matrix, Unit> {

        /* renamed from: d */
        public static final a f19582d = new a();

        public a() {
            super(2);
        }

        /* renamed from: a */
        public final void m15095a(@NotNull InterfaceC3463f1 interfaceC3463f1, @NotNull Matrix matrix) {
            interfaceC3463f1.mo15035w(matrix);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3463f1 interfaceC3463f1, Matrix matrix) {
            m15095a(interfaceC3463f1, matrix);
            return Unit.f159932a;
        }
    }

    /* compiled from: RenderNodeLayer.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/graphics/d0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/d0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.j2$c */
    public static final class c extends Lambda implements Function1<InterfaceC3162d0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3162d0, C28691c, Unit> f19583d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC3162d0, ? super C28691c, Unit> function2) {
            super(1);
            this.f19583d = function2;
        }

        /* renamed from: a */
        public final void m15096a(@NotNull InterfaceC3162d0 interfaceC3162d0) {
            this.f19583d.invoke(interfaceC3162d0, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3162d0 interfaceC3162d0) {
            m15096a(interfaceC3162d0);
            return Unit.f159932a;
        }
    }

    public C3484j2(@NotNull AndroidComposeView androidComposeView, @NotNull Function2<? super InterfaceC3162d0, ? super C28691c, Unit> function2, @NotNull Function0<Unit> function0) {
        this.ownerView = androidComposeView;
        this.drawBlock = function2;
        this.invalidateParentLayer = function0;
        C3474h2 c3474h2 = new C3474h2(androidComposeView);
        c3474h2.mo15034v(true);
        c3474h2.mo15030r(false);
        this.renderNode = c3474h2;
    }

    /* renamed from: m */
    private final void m15092m(boolean z14) {
        if (z14 != this.isDirty) {
            this.isDirty = z14;
            this.ownerView.m14786x0(this, z14);
        }
    }

    /* renamed from: n */
    private final void m15093n() {
        C3515p3.f19732a.m15204a(this.ownerView);
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: a */
    public void mo14855a(@NotNull MutableRect rect, boolean inverse) {
        if (!inverse) {
            C3171f1.m13286g(this.matrixCache.m15343b(this.renderNode), rect);
            return;
        }
        float[] fArrM15342a = this.matrixCache.m15342a(this.renderNode);
        if (fArrM15342a == null) {
            rect.m61878g(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            C3171f1.m13286g(fArrM15342a, rect);
        }
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: b */
    public void mo14856b(@NotNull InterfaceC3162d0 canvas, C28691c parentLayer) {
        Canvas canvasM13233d = C3157c.m13233d(canvas);
        if (canvasM13233d.isHardwareAccelerated()) {
            mo14865k();
            boolean z14 = this.renderNode.mo15012J() > 0.0f;
            this.drawnWithZ = z14;
            if (z14) {
                canvas.mo13208q();
            }
            this.renderNode.mo15029q(canvasM13233d);
            if (this.drawnWithZ) {
                canvas.mo13203i();
                return;
            }
            return;
        }
        float fMo15026n = this.renderNode.mo15026n();
        float fMo15008F = this.renderNode.mo15008F();
        float fMo15014b = this.renderNode.mo15014b();
        float fMo15037y = this.renderNode.mo15037y();
        if (this.renderNode.mo15013a() < 1.0f) {
            InterfaceC3187j1 interfaceC3187j1M13418a = this.softwareLayerPaint;
            if (interfaceC3187j1M13418a == null) {
                interfaceC3187j1M13418a = C3189k.m13418a();
                this.softwareLayerPaint = interfaceC3187j1M13418a;
            }
            interfaceC3187j1M13418a.mo13399c(this.renderNode.mo15013a());
            canvasM13233d.saveLayer(fMo15026n, fMo15008F, fMo15014b, fMo15037y, interfaceC3187j1M13418a.getInternalPaint());
        } else {
            canvas.mo13211v();
        }
        canvas.mo13196b(fMo15026n, fMo15008F);
        canvas.mo13212w(this.matrixCache.m15343b(this.renderNode));
        m15094l(canvas);
        Function2<? super InterfaceC3162d0, ? super C28691c, Unit> function2 = this.drawBlock;
        if (function2 != null) {
            function2.invoke(canvas, null);
        }
        canvas.mo13207n();
        m15092m(false);
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: c */
    public void mo14857c(@NotNull float[] matrix) {
        C3171f1.m13293n(matrix, this.matrixCache.m15343b(this.renderNode));
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: d */
    public void mo14858d(@NotNull Function2<? super InterfaceC3162d0, ? super C28691c, Unit> drawBlock, @NotNull Function0<Unit> invalidateParentLayer) {
        m15092m(false);
        this.isDestroyed = false;
        this.drawnWithZ = false;
        this.transformOrigin = C3204n2.INSTANCE.m13515a();
        this.drawBlock = drawBlock;
        this.invalidateParentLayer = invalidateParentLayer;
    }

    @Override // p501p1.InterfaceC59307w0
    public void destroy() {
        if (this.renderNode.mo15016d()) {
            this.renderNode.mo15027o();
        }
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.isDestroyed = true;
        m15092m(false);
        this.ownerView.m14754I0();
        this.ownerView.m14752G0(this);
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: e */
    public long mo14859e(long point, boolean inverse) {
        if (!inverse) {
            return C3171f1.m13285f(this.matrixCache.m15343b(this.renderNode), point);
        }
        float[] fArrM15342a = this.matrixCache.m15342a(this.renderNode);
        return fArrM15342a != null ? C3171f1.m13285f(fArrM15342a, point) : C21061g.INSTANCE.m61906a();
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: f */
    public void mo14860f(long size) {
        int iM134846g = C42769r.m134846g(size);
        int iM134845f = C42769r.m134845f(size);
        this.renderNode.mo15038z(C3204n2.m13510f(this.transformOrigin) * iM134846g);
        this.renderNode.mo15003A(C3204n2.m13511g(this.transformOrigin) * iM134845f);
        InterfaceC3463f1 interfaceC3463f1 = this.renderNode;
        if (interfaceC3463f1.mo15006D(interfaceC3463f1.mo15026n(), this.renderNode.mo15008F(), this.renderNode.mo15026n() + iM134846g, this.renderNode.mo15008F() + iM134845f)) {
            this.renderNode.mo15004B(this.outlineResolver.m14891b());
            invalidate();
            this.matrixCache.m15344c();
        }
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: g */
    public boolean mo14861g(long position) {
        float fM61896m = C21061g.m61896m(position);
        float fM61897n = C21061g.m61897n(position);
        if (this.renderNode.mo15007E()) {
            return 0.0f <= fM61896m && fM61896m < ((float) this.renderNode.getWidth()) && 0.0f <= fM61897n && fM61897n < ((float) this.renderNode.getHeight());
        }
        if (this.renderNode.mo15033u()) {
            return this.outlineResolver.m14895f(position);
        }
        return true;
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: h */
    public void mo14862h(@NotNull C3152a2 scope) {
        Function0<Unit> function0;
        int mutatedFields = scope.getMutatedFields() | this.mutatedFields;
        int i14 = mutatedFields & 4096;
        if (i14 != 0) {
            this.transformOrigin = scope.getTransformOrigin();
        }
        boolean z14 = false;
        boolean z15 = this.renderNode.mo15033u() && !this.outlineResolver.m14894e();
        if ((mutatedFields & 1) != 0) {
            this.renderNode.mo15022j(scope.getScaleX());
        }
        if ((mutatedFields & 2) != 0) {
            this.renderNode.mo15024l(scope.getScaleY());
        }
        if ((mutatedFields & 4) != 0) {
            this.renderNode.mo15015c(scope.getAlpha());
        }
        if ((mutatedFields & 8) != 0) {
            this.renderNode.mo15025m(scope.getTranslationX());
        }
        if ((mutatedFields & 16) != 0) {
            this.renderNode.mo15017e(scope.getTranslationY());
        }
        if ((mutatedFields & 32) != 0) {
            this.renderNode.mo15031s(scope.getShadowElevation());
        }
        if ((mutatedFields & 64) != 0) {
            this.renderNode.mo15009G(ColorKt.m279789toArgb8_81llA(scope.getAmbientShadowColor()));
        }
        if ((mutatedFields & 128) != 0) {
            this.renderNode.mo15011I(ColorKt.m279789toArgb8_81llA(scope.getSpotShadowColor()));
        }
        if ((mutatedFields & 1024) != 0) {
            this.renderNode.mo15021i(scope.getRotationZ());
        }
        if ((mutatedFields & 256) != 0) {
            this.renderNode.mo15019g(scope.getRotationX());
        }
        if ((mutatedFields & 512) != 0) {
            this.renderNode.mo15020h(scope.getRotationY());
        }
        if ((mutatedFields & 2048) != 0) {
            this.renderNode.mo15018f(scope.getCameraDistance());
        }
        if (i14 != 0) {
            this.renderNode.mo15038z(C3204n2.m13510f(this.transformOrigin) * this.renderNode.getWidth());
            this.renderNode.mo15003A(C3204n2.m13511g(this.transformOrigin) * this.renderNode.getHeight());
        }
        boolean z16 = scope.getClip() && scope.getShape() != C3220s1.m13574a();
        if ((mutatedFields & 24576) != 0) {
            this.renderNode.mo15005C(z16);
            this.renderNode.mo15030r(scope.getClip() && scope.getShape() == C3220s1.m13574a());
        }
        if ((131072 & mutatedFields) != 0) {
            this.renderNode.mo15023k(scope.getRenderEffect());
        }
        if ((32768 & mutatedFields) != 0) {
            this.renderNode.mo15028p(scope.getCompositingStrategy());
        }
        boolean zM14897h = this.outlineResolver.m14897h(scope.getOutline(), scope.getAlpha(), z16, scope.getShadowElevation(), scope.getSize());
        if (this.outlineResolver.getCacheIsDirty()) {
            this.renderNode.mo15004B(this.outlineResolver.m14891b());
        }
        if (z16 && !this.outlineResolver.m14894e()) {
            z14 = true;
        }
        if (z15 != z14 || (z14 && zM14897h)) {
            invalidate();
        } else {
            m15093n();
        }
        if (!this.drawnWithZ && this.renderNode.mo15012J() > 0.0f && (function0 = this.invalidateParentLayer) != null) {
            function0.invoke();
        }
        if ((mutatedFields & 7963) != 0) {
            this.matrixCache.m15344c();
        }
        this.mutatedFields = scope.getMutatedFields();
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: i */
    public void mo14863i(@NotNull float[] matrix) {
        float[] fArrM15342a = this.matrixCache.m15342a(this.renderNode);
        if (fArrM15342a != null) {
            C3171f1.m13293n(matrix, fArrM15342a);
        }
    }

    @Override // p501p1.InterfaceC59307w0
    public void invalidate() {
        if (this.isDirty || this.isDestroyed) {
            return;
        }
        this.ownerView.invalidate();
        m15092m(true);
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: j */
    public void mo14864j(long position) {
        int iMo15026n = this.renderNode.mo15026n();
        int iMo15008F = this.renderNode.mo15008F();
        int iM134810j = C42765n.m134810j(position);
        int iM134811k = C42765n.m134811k(position);
        if (iMo15026n == iM134810j && iMo15008F == iM134811k) {
            return;
        }
        if (iMo15026n != iM134810j) {
            this.renderNode.mo15036x(iM134810j - iMo15026n);
        }
        if (iMo15008F != iM134811k) {
            this.renderNode.mo15032t(iM134811k - iMo15008F);
        }
        m15093n();
        this.matrixCache.m15344c();
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: k */
    public void mo14865k() {
        if (this.isDirty || !this.renderNode.mo15016d()) {
            InterfaceC3195l1 interfaceC3195l1M14893d = (!this.renderNode.mo15033u() || this.outlineResolver.m14894e()) ? null : this.outlineResolver.m14893d();
            Function2<? super InterfaceC3162d0, ? super C28691c, Unit> function2 = this.drawBlock;
            if (function2 != null) {
                this.renderNode.mo15010H(this.canvasHolder, interfaceC3195l1M14893d, new c(function2));
            }
            m15092m(false);
        }
    }

    /* renamed from: l */
    public final void m15094l(InterfaceC3162d0 canvas) {
        if (this.renderNode.mo15033u() || this.renderNode.mo15007E()) {
            this.outlineResolver.m14890a(canvas);
        }
    }
}

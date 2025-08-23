package androidx.compose.p019ui.platform;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.p019ui.graphics.C3152a2;
import androidx.compose.p019ui.graphics.C3153b;
import androidx.compose.p019ui.graphics.C3166e0;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.graphics.C3204n2;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.C3222t0;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.MutableRect;
import p257g1.C28691c;
import p396l2.C42765n;
import p396l2.C42769r;
import p501p1.InterfaceC59307w0;

/* compiled from: ViewLayer.android.kt */
@Metadata(m122959d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u007f2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002C?B_\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00128\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020$H\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010#J!\u0010&\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020(H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0016¢\u0006\u0004\b+\u0010,J7\u00102\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020.2\u0006\u0010&\u001a\u00020.H\u0014¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000fH\u0016¢\u0006\u0004\b4\u0010,J\u000f\u00105\u001a\u00020\u000fH\u0016¢\u0006\u0004\b5\u0010,J\u000f\u00106\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u0010,J\"\u00109\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020;2\u0006\u00108\u001a\u00020\u0019H\u0016¢\u0006\u0004\b=\u0010>JW\u0010?\u001a\u00020\u000f28\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016¢\u0006\u0004\b?\u0010@J\u001a\u0010C\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020AH\u0016ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ\u001a\u0010E\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020AH\u0016ø\u0001\u0000¢\u0006\u0004\bE\u0010DJ\u000f\u0010F\u001a\u00020\u000fH\u0002¢\u0006\u0004\bF\u0010,J\u000f\u0010G\u001a\u00020\u000fH\u0002¢\u0006\u0004\bG\u0010,R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b?\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b9\u0010K\u001a\u0004\bL\u0010MRJ\u0010\u0010\u001a6\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010NR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010OR\u0014\u0010R\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010QR\u0016\u0010T\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010SR\u0018\u0010W\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010VR*\u0010\\\u001a\u00020\u00192\u0006\u0010X\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010S\u001a\u0004\bY\u0010\u001b\"\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010SR\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00010b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u001c\u0010i\u001a\u00020f8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010k\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010SR\u001a\u0010p\u001a\u00020l8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010h\u001a\u0004\bn\u0010oR\u0016\u0010r\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010qR\u0014\u0010t\u001a\u00020l8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bs\u0010oR$\u0010z\u001a\u00020u2\u0006\u0010X\u001a\u00020u8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u0016\u0010~\u001a\u0004\u0018\u00010{8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0080\u0001"}, m122960d2 = {"Landroidx/compose/ui/platform/ViewLayer;", "Landroid/view/View;", "Lp1/w0;", "", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "Landroidx/compose/ui/platform/DrawChildContainer;", "container", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/d0;", "Lkotlin/ParameterName;", "name", "canvas", "Lg1/c;", "parentLayer", "", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/platform/DrawChildContainer;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/a2;", "scope", "h", "(Landroidx/compose/ui/graphics/a2;)V", "", "hasOverlappingRendering", "()Z", "Ld1/g;", "position", "g", "(J)Z", "Ll2/r;", "size", PhoneLaunchActivity.TAG, "(J)V", "Ll2/n;", "j", "b", "(Landroidx/compose/ui/graphics/d0;Lg1/c;)V", "Landroid/graphics/Canvas;", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "invalidate", "()V", "changed", "", "l", "t", "r", "onLayout", "(ZIIII)V", "destroy", "k", "forceLayout", "point", "inverse", "e", "(JZ)J", "Ld1/e;", "rect", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld1/e;Z)V", "d", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/f1;", "matrix", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([F)V", "i", "w", Defaults.ABLY_VERSION_PARAM, "Landroidx/compose/ui/platform/AndroidComposeView;", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "Landroidx/compose/ui/platform/DrawChildContainer;", "getContainer", "()Landroidx/compose/ui/platform/DrawChildContainer;", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/platform/a2;", "Landroidx/compose/ui/platform/a2;", "outlineResolver", "Z", "clipToBounds", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "clipBoundsCache", "value", "u", "setInvalidated", "(Z)V", "isInvalidated", "drawnWithZ", "Landroidx/compose/ui/graphics/e0;", "m", "Landroidx/compose/ui/graphics/e0;", "canvasHolder", "Landroidx/compose/ui/platform/v1;", "n", "Landroidx/compose/ui/platform/v1;", "matrixCache", "Landroidx/compose/ui/graphics/n2;", "o", "J", "mTransformOrigin", "p", "mHasOverlappingRendering", "", "q", "getLayerId", "()J", "layerId", "I", "mutatedFields", "getOwnerViewId", "ownerViewId", "", "getCameraDistancePx", "()F", "setCameraDistancePx", "(F)V", "cameraDistancePx", "Landroidx/compose/ui/graphics/l1;", "getManualClipPath", "()Landroidx/compose/ui/graphics/l1;", "manualClipPath", "s", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class ViewLayer extends View implements InterfaceC59307w0 {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: t */
    public static final int f19396t = 8;

    /* renamed from: u */
    @NotNull
    public static final Function2<View, Matrix, Unit> f19397u = C3432b.f19418d;

    /* renamed from: v */
    @NotNull
    public static final ViewOutlineProvider f19398v = new C3431a();

    /* renamed from: w */
    public static Method f19399w;

    /* renamed from: x */
    public static Field f19400x;

    /* renamed from: y */
    public static boolean f19401y;

    /* renamed from: z */
    public static boolean f19402z;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AndroidComposeView ownerView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final DrawChildContainer container;

    /* renamed from: f, reason: from kotlin metadata */
    public Function2<? super InterfaceC3162d0, ? super C28691c, Unit> drawBlock;

    /* renamed from: g, reason: from kotlin metadata */
    public Function0<Unit> invalidateParentLayer;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C3439a2 outlineResolver;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean clipToBounds;

    /* renamed from: j, reason: from kotlin metadata */
    public Rect clipBoundsCache;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isInvalidated;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean drawnWithZ;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C3166e0 canvasHolder;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C3539v1<View> matrixCache;

    /* renamed from: o, reason: from kotlin metadata */
    public long mTransformOrigin;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean mHasOverlappingRendering;

    /* renamed from: q, reason: from kotlin metadata */
    public final long layerId;

    /* renamed from: r, reason: from kotlin metadata */
    public int mutatedFields;

    /* compiled from: ViewLayer.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"androidx/compose/ui/platform/ViewLayer$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.ViewLayer$a */
    public static final class C3431a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(@NotNull View view, @NotNull Outline outline) {
            Intrinsics.m123813h(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            Outline outlineM14891b = ((ViewLayer) view).outlineResolver.m14891b();
            Intrinsics.m123812g(outlineM14891b);
            outline.set(outlineM14891b);
        }
    }

    /* compiled from: ViewLayer.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroid/view/View;", "view", "Landroid/graphics/Matrix;", "matrix", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;Landroid/graphics/Matrix;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.ViewLayer$b */
    public static final class C3432b extends Lambda implements Function2<View, Matrix, Unit> {

        /* renamed from: d */
        public static final C3432b f19418d = new C3432b();

        public C3432b() {
            super(2);
        }

        /* renamed from: a */
        public final void m14869a(@NotNull View view, @NotNull Matrix matrix) {
            matrix.set(view.getMatrix());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(View view, Matrix matrix) {
            m14869a(view, matrix);
            return Unit.f159932a;
        }
    }

    /* compiled from: ViewLayer.android.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000e\"\u0004\b\u0011\u0010\u0012R&\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/platform/ViewLayer$c;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "d", "(Landroid/view/View;)V", "", "<set-?>", "hasRetrievedMethod", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "shouldUseDispatchDraw", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)V", "Lkotlin/Function2;", "Landroid/graphics/Matrix;", "getMatrix", "Lkotlin/jvm/functions/Function2;", "Ljava/lang/reflect/Field;", "recreateDisplayList", "Ljava/lang/reflect/Field;", "Ljava/lang/reflect/Method;", "updateDisplayListIfDirtyMethod", "Ljava/lang/reflect/Method;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.platform.ViewLayer$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final boolean m14870a() {
            return ViewLayer.f19401y;
        }

        /* renamed from: b */
        public final boolean m14871b() {
            return ViewLayer.f19402z;
        }

        /* renamed from: c */
        public final void m14872c(boolean z14) {
            ViewLayer.f19402z = z14;
        }

        @SuppressLint({"BanUncheckedReflection"})
        /* renamed from: d */
        public final void m14873d(@NotNull View view) {
            try {
                if (!m14870a()) {
                    ViewLayer.f19401y = true;
                    ViewLayer.f19399w = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    ViewLayer.f19400x = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                    Method method = ViewLayer.f19399w;
                    if (method != null) {
                        method.setAccessible(true);
                    }
                    Field field = ViewLayer.f19400x;
                    if (field != null) {
                        field.setAccessible(true);
                    }
                }
                Field field2 = ViewLayer.f19400x;
                if (field2 != null) {
                    field2.setBoolean(view, true);
                }
                Method method2 = ViewLayer.f19399w;
                if (method2 != null) {
                    method2.invoke(view, null);
                }
            } catch (Throwable unused) {
                m14872c(true);
            }
        }

        public Companion() {
        }
    }

    /* compiled from: ViewLayer.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/platform/ViewLayer$d;", "", "<init>", "()V", "Landroid/view/View;", "view", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)J", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.ViewLayer$d */
    public static final class C3434d {

        /* renamed from: a */
        @NotNull
        public static final C3434d f19419a = new C3434d();

        @JvmStatic
        /* renamed from: a */
        public static final long m14874a(@NotNull View view) {
            return view.getUniqueDrawingId();
        }
    }

    public ViewLayer(@NotNull AndroidComposeView androidComposeView, @NotNull DrawChildContainer drawChildContainer, @NotNull Function2<? super InterfaceC3162d0, ? super C28691c, Unit> function2, @NotNull Function0<Unit> function0) {
        super(androidComposeView.getContext());
        this.ownerView = androidComposeView;
        this.container = drawChildContainer;
        this.drawBlock = function2;
        this.invalidateParentLayer = function0;
        this.outlineResolver = new C3439a2();
        this.canvasHolder = new C3166e0();
        this.matrixCache = new C3539v1<>(f19397u);
        this.mTransformOrigin = C3204n2.INSTANCE.m13515a();
        this.mHasOverlappingRendering = true;
        setWillNotDraw(false);
        drawChildContainer.addView(this);
        this.layerId = View.generateViewId();
    }

    private final InterfaceC3195l1 getManualClipPath() {
        if (!getClipToOutline() || this.outlineResolver.m14894e()) {
            return null;
        }
        return this.outlineResolver.m14893d();
    }

    private final void setInvalidated(boolean z14) {
        if (z14 != this.isInvalidated) {
            this.isInvalidated = z14;
            this.ownerView.m14786x0(this, z14);
        }
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: a */
    public void mo14855a(@NotNull MutableRect rect, boolean inverse) {
        if (!inverse) {
            C3171f1.m13286g(this.matrixCache.m15343b(this), rect);
            return;
        }
        float[] fArrM15342a = this.matrixCache.m15342a(this);
        if (fArrM15342a != null) {
            C3171f1.m13286g(fArrM15342a, rect);
        } else {
            rect.m61878g(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: b */
    public void mo14856b(@NotNull InterfaceC3162d0 canvas, C28691c parentLayer) {
        boolean z14 = getElevation() > 0.0f;
        this.drawnWithZ = z14;
        if (z14) {
            canvas.mo13208q();
        }
        this.container.m14845a(canvas, this, getDrawingTime());
        if (this.drawnWithZ) {
            canvas.mo13203i();
        }
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: c */
    public void mo14857c(@NotNull float[] matrix) {
        C3171f1.m13293n(matrix, this.matrixCache.m15343b(this));
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: d */
    public void mo14858d(@NotNull Function2<? super InterfaceC3162d0, ? super C28691c, Unit> drawBlock, @NotNull Function0<Unit> invalidateParentLayer) {
        this.container.addView(this);
        this.clipToBounds = false;
        this.drawnWithZ = false;
        this.mTransformOrigin = C3204n2.INSTANCE.m13515a();
        this.drawBlock = drawBlock;
        this.invalidateParentLayer = invalidateParentLayer;
    }

    @Override // p501p1.InterfaceC59307w0
    public void destroy() {
        setInvalidated(false);
        this.ownerView.m14754I0();
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.ownerView.m14752G0(this);
        this.container.removeViewInLayout(this);
    }

    @Override // android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        boolean z14;
        C3166e0 c3166e0 = this.canvasHolder;
        Canvas canvasM13192B = c3166e0.getAndroidCanvas().getInternalCanvas();
        c3166e0.getAndroidCanvas().m13193C(canvas);
        C3153b c3153bM13274a = c3166e0.getAndroidCanvas();
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z14 = false;
        } else {
            c3153bM13274a.mo13211v();
            this.outlineResolver.m14890a(c3153bM13274a);
            z14 = true;
        }
        Function2<? super InterfaceC3162d0, ? super C28691c, Unit> function2 = this.drawBlock;
        if (function2 != null) {
            function2.invoke(c3153bM13274a, null);
        }
        if (z14) {
            c3153bM13274a.mo13207n();
        }
        c3166e0.getAndroidCanvas().m13193C(canvasM13192B);
        setInvalidated(false);
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: e */
    public long mo14859e(long point, boolean inverse) {
        if (!inverse) {
            return C3171f1.m13285f(this.matrixCache.m15343b(this), point);
        }
        float[] fArrM15342a = this.matrixCache.m15342a(this);
        return fArrM15342a != null ? C3171f1.m13285f(fArrM15342a, point) : C21061g.INSTANCE.m61906a();
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: f */
    public void mo14860f(long size) {
        int iM134846g = C42769r.m134846g(size);
        int iM134845f = C42769r.m134845f(size);
        if (iM134846g == getWidth() && iM134845f == getHeight()) {
            return;
        }
        setPivotX(C3204n2.m13510f(this.mTransformOrigin) * iM134846g);
        setPivotY(C3204n2.m13511g(this.mTransformOrigin) * iM134845f);
        m14868w();
        layout(getLeft(), getTop(), getLeft() + iM134846g, getTop() + iM134845f);
        m14867v();
        this.matrixCache.m15344c();
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: g */
    public boolean mo14861g(long position) {
        float fM61896m = C21061g.m61896m(position);
        float fM61897n = C21061g.m61897n(position);
        if (this.clipToBounds) {
            return 0.0f <= fM61896m && fM61896m < ((float) getWidth()) && 0.0f <= fM61897n && fM61897n < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.outlineResolver.m14895f(position);
        }
        return true;
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    @NotNull
    public final DrawChildContainer getContainer() {
        return this.container;
    }

    public long getLayerId() {
        return this.layerId;
    }

    @NotNull
    public final AndroidComposeView getOwnerView() {
        return this.ownerView;
    }

    public long getOwnerViewId() {
        return C3434d.m14874a(this.ownerView);
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: h */
    public void mo14862h(@NotNull C3152a2 scope) {
        Function0<Unit> function0;
        int iM13157O = scope.getMutatedFields() | this.mutatedFields;
        if ((iM13157O & 4096) != 0) {
            long jMo13158Q0 = scope.getTransformOrigin();
            this.mTransformOrigin = jMo13158Q0;
            setPivotX(C3204n2.m13510f(jMo13158Q0) * getWidth());
            setPivotY(C3204n2.m13511g(this.mTransformOrigin) * getHeight());
        }
        if ((iM13157O & 1) != 0) {
            setScaleX(scope.getScaleX());
        }
        if ((iM13157O & 2) != 0) {
            setScaleY(scope.getScaleY());
        }
        if ((iM13157O & 4) != 0) {
            setAlpha(scope.getAlpha());
        }
        if ((iM13157O & 8) != 0) {
            setTranslationX(scope.getTranslationX());
        }
        if ((iM13157O & 16) != 0) {
            setTranslationY(scope.getTranslationY());
        }
        if ((iM13157O & 32) != 0) {
            setElevation(scope.getShadowElevation());
        }
        if ((iM13157O & 1024) != 0) {
            setRotation(scope.getRotationZ());
        }
        if ((iM13157O & 256) != 0) {
            setRotationX(scope.getRotationX());
        }
        if ((iM13157O & 512) != 0) {
            setRotationY(scope.getRotationY());
        }
        if ((iM13157O & 2048) != 0) {
            setCameraDistancePx(scope.getCameraDistance());
        }
        boolean z14 = false;
        boolean z15 = getManualClipPath() != null;
        boolean z16 = scope.getClip() && scope.getShape() != C3220s1.m13574a();
        if ((iM13157O & 24576) != 0) {
            this.clipToBounds = scope.getClip() && scope.getShape() == C3220s1.m13574a();
            m14867v();
            setClipToOutline(z16);
        }
        boolean zM14897h = this.outlineResolver.m14897h(scope.getOutline(), scope.getAlpha(), z16, scope.getShadowElevation(), scope.getSize());
        if (this.outlineResolver.getCacheIsDirty()) {
            m14868w();
        }
        boolean z17 = getManualClipPath() != null;
        if (z15 != z17 || (z17 && zM14897h)) {
            invalidate();
        }
        if (!this.drawnWithZ && getElevation() > 0.0f && (function0 = this.invalidateParentLayer) != null) {
            function0.invoke();
        }
        if ((iM13157O & 7963) != 0) {
            this.matrixCache.m15344c();
        }
        int i14 = Build.VERSION.SDK_INT;
        if ((iM13157O & 64) != 0) {
            C3455d3.f19522a.m14986a(this, ColorKt.m279789toArgb8_81llA(scope.getAmbientShadowColor()));
        }
        if ((iM13157O & 128) != 0) {
            C3455d3.f19522a.m14987b(this, ColorKt.m279789toArgb8_81llA(scope.getSpotShadowColor()));
        }
        if (i14 >= 31 && (131072 & iM13157O) != 0) {
            C3465f3.f19533a.m15040a(this, scope.getRenderEffect());
        }
        if ((iM13157O & 32768) != 0) {
            int iM13151G = scope.getCompositingStrategy();
            C3222t0.Companion companion = C3222t0.INSTANCE;
            if (C3222t0.m13583g(iM13151G, companion.m13589c())) {
                setLayerType(2, null);
            } else if (C3222t0.m13583g(iM13151G, companion.m13588b())) {
                setLayerType(0, null);
                this.mHasOverlappingRendering = z14;
            } else {
                setLayerType(0, null);
            }
            z14 = true;
            this.mHasOverlappingRendering = z14;
        }
        this.mutatedFields = scope.getMutatedFields();
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.mHasOverlappingRendering;
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: i */
    public void mo14863i(@NotNull float[] matrix) {
        float[] fArrM15342a = this.matrixCache.m15342a(this);
        if (fArrM15342a != null) {
            C3171f1.m13293n(matrix, fArrM15342a);
        }
    }

    @Override // android.view.View, p501p1.InterfaceC59307w0
    public void invalidate() {
        if (this.isInvalidated) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.ownerView.invalidate();
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: j */
    public void mo14864j(long position) {
        int iM134810j = C42765n.m134810j(position);
        if (iM134810j != getLeft()) {
            offsetLeftAndRight(iM134810j - getLeft());
            this.matrixCache.m15344c();
        }
        int iM134811k = C42765n.m134811k(position);
        if (iM134811k != getTop()) {
            offsetTopAndBottom(iM134811k - getTop());
            this.matrixCache.m15344c();
        }
    }

    @Override // p501p1.InterfaceC59307w0
    /* renamed from: k */
    public void mo14865k() {
        if (!this.isInvalidated || f19402z) {
            return;
        }
        INSTANCE.m14873d(this);
        setInvalidated(false);
    }

    public final void setCameraDistancePx(float f14) {
        setCameraDistance(f14 * getResources().getDisplayMetrics().densityDpi);
    }

    /* renamed from: u, reason: from getter */
    public final boolean getIsInvalidated() {
        return this.isInvalidated;
    }

    /* renamed from: v */
    public final void m14867v() {
        Rect rect;
        if (this.clipToBounds) {
            Rect rect2 = this.clipBoundsCache;
            if (rect2 == null) {
                this.clipBoundsCache = new Rect(0, 0, getWidth(), getHeight());
            } else {
                Intrinsics.m123812g(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.clipBoundsCache;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    /* renamed from: w */
    public final void m14868w() {
        setOutlineProvider(this.outlineResolver.m14891b() != null ? f19398v : null);
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int l14, int t14, int r14, int b14) {
    }
}

package androidx.compose.p019ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import androidx.compose.p019ui.graphics.AbstractC3223t1;
import androidx.compose.p019ui.graphics.C3166e0;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceRenderNode.android.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0004\b\u0012\u0010\u0011J5\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\u0017H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H&¢\u0006\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010\t\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010*R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010*R\u0014\u0010\u000b\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010*R\u0014\u0010/\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010*R\u0014\u00101\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010*R\u001c\u00107\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001c\u0010:\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u00104\"\u0004\b9\u00106R\u001c\u0010=\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\b;\u00104\"\u0004\b<\u00106R\u001c\u0010@\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\b>\u00104\"\u0004\b?\u00106R\u001c\u0010C\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u00104\"\u0004\bB\u00106R\u001c\u0010F\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u0010*\"\u0004\bE\u0010\u0011R\u001c\u0010I\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u0010*\"\u0004\bH\u0010\u0011R\u001c\u0010L\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u00104\"\u0004\bK\u00106R\u001c\u0010O\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bM\u00104\"\u0004\bN\u00106R\u001c\u0010R\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bP\u00104\"\u0004\bQ\u00106R\u001c\u0010U\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bS\u00104\"\u0004\bT\u00106R\u001c\u0010X\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bV\u00104\"\u0004\bW\u00106R\u001c\u0010[\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bY\u00104\"\u0004\bZ\u00106R\u001c\u0010`\u001a\u00020\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001c\u0010c\u001a\u00020\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\ba\u0010]\"\u0004\bb\u0010_R\u001c\u0010f\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bd\u00104\"\u0004\be\u00106R\u001e\u0010l\u001a\u0004\u0018\u00010g8&@&X¦\u000e¢\u0006\f\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0014\u0010n\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\bm\u0010]R\"\u0010r\u001a\u00020o8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bp\u0010*\"\u0004\bq\u0010\u0011ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006sÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/platform/f1;", "", "Landroid/graphics/Outline;", "outline", "", "B", "(Landroid/graphics/Outline;)V", "", "left", "top", "right", "bottom", "", "D", "(IIII)Z", "offset", "x", "(I)V", "t", "Landroidx/compose/ui/graphics/e0;", "canvasHolder", "Landroidx/compose/ui/graphics/l1;", "clipPath", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/d0;", "drawBlock", "H", "(Landroidx/compose/ui/graphics/e0;Landroidx/compose/ui/graphics/l1;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Matrix;", "matrix", "w", "(Landroid/graphics/Matrix;)V", "Landroid/graphics/Canvas;", "canvas", "q", "(Landroid/graphics/Canvas;)V", "hasOverlappingRendering", Defaults.ABLY_VERSION_PARAM, "(Z)Z", "o", "()V", "n", "()I", "F", "b", "y", "getWidth", OTUXParamsKeys.OT_UX_WIDTH, "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "", "getScaleX", "()F", "j", "(F)V", "scaleX", "getScaleY", "l", "scaleY", "getTranslationX", "m", "translationX", "getTranslationY", "e", "translationY", "J", "s", "elevation", "getAmbientShadowColor", "G", "ambientShadowColor", "getSpotShadowColor", "I", "spotShadowColor", "getRotationZ", "i", "rotationZ", "getRotationX", "g", "rotationX", "getRotationY", "h", "rotationY", "getCameraDistance", PhoneLaunchActivity.TAG, "cameraDistance", "getPivotX", "z", "pivotX", "getPivotY", "A", "pivotY", "u", "()Z", "C", "(Z)V", "clipToOutline", "E", "r", "clipToBounds", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "alpha", "Landroidx/compose/ui/graphics/t1;", "getRenderEffect", "()Landroidx/compose/ui/graphics/t1;", "k", "(Landroidx/compose/ui/graphics/t1;)V", "renderEffect", "d", "hasDisplayList", "Landroidx/compose/ui/graphics/t0;", "getCompositingStrategy--NrFUSI", "p", "compositingStrategy", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.f1 */
/* loaded from: classes.dex */
public interface InterfaceC3463f1 {
    /* renamed from: A */
    void mo15003A(float f14);

    /* renamed from: B */
    void mo15004B(Outline outline);

    /* renamed from: C */
    void mo15005C(boolean z14);

    /* renamed from: D */
    boolean mo15006D(int left, int top, int right, int bottom);

    /* renamed from: E */
    boolean mo15007E();

    /* renamed from: F */
    int mo15008F();

    /* renamed from: G */
    void mo15009G(int i14);

    /* renamed from: H */
    void mo15010H(@NotNull C3166e0 canvasHolder, InterfaceC3195l1 clipPath, @NotNull Function1<? super InterfaceC3162d0, Unit> drawBlock);

    /* renamed from: I */
    void mo15011I(int i14);

    /* renamed from: J */
    float mo15012J();

    /* renamed from: a */
    float mo15013a();

    /* renamed from: b */
    int mo15014b();

    /* renamed from: c */
    void mo15015c(float f14);

    /* renamed from: d */
    boolean mo15016d();

    /* renamed from: e */
    void mo15017e(float f14);

    /* renamed from: f */
    void mo15018f(float f14);

    /* renamed from: g */
    void mo15019g(float f14);

    int getHeight();

    int getWidth();

    /* renamed from: h */
    void mo15020h(float f14);

    /* renamed from: i */
    void mo15021i(float f14);

    /* renamed from: j */
    void mo15022j(float f14);

    /* renamed from: k */
    void mo15023k(AbstractC3223t1 abstractC3223t1);

    /* renamed from: l */
    void mo15024l(float f14);

    /* renamed from: m */
    void mo15025m(float f14);

    /* renamed from: n */
    int mo15026n();

    /* renamed from: o */
    void mo15027o();

    /* renamed from: p */
    void mo15028p(int i14);

    /* renamed from: q */
    void mo15029q(@NotNull Canvas canvas);

    /* renamed from: r */
    void mo15030r(boolean z14);

    /* renamed from: s */
    void mo15031s(float f14);

    /* renamed from: t */
    void mo15032t(int offset);

    /* renamed from: u */
    boolean mo15033u();

    /* renamed from: v */
    boolean mo15034v(boolean hasOverlappingRendering);

    /* renamed from: w */
    void mo15035w(@NotNull Matrix matrix);

    /* renamed from: x */
    void mo15036x(int offset);

    /* renamed from: y */
    int mo15037y();

    /* renamed from: z */
    void mo15038z(float f14);
}

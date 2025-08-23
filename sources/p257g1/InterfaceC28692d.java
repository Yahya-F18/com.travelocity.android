package p257g1;

import android.graphics.Matrix;
import android.graphics.Outline;
import androidx.compose.p019ui.graphics.AbstractC3223t1;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26244f;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: AndroidGraphicsLayer.android.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b`\u0018\u0000 12\u00020\u0001:\u00011J*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ$\u0010\r\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\u0002\b\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#R\"\u0010)\u001a\u00020$8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010/\u001a\u00020*8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u00105\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00109\u001a\u0002068&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b7\u0010&\"\u0004\b8\u0010(R\u001e\u0010?\u001a\u0004\u0018\u00010:8&@&X¦\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010B\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b@\u00102\"\u0004\bA\u00104R\u001c\u0010E\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\bC\u00102\"\u0004\bD\u00104R\u001c\u0010H\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u00102\"\u0004\bG\u00104R\u001c\u0010J\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u00102\"\u0004\bI\u00104R\u001c\u0010L\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u00102\"\u0004\bK\u00104R\"\u0010P\u001a\u00020M8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bN\u0010,\"\u0004\bO\u0010.R\"\u0010S\u001a\u00020M8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bQ\u0010,\"\u0004\bR\u0010.R\u001c\u0010V\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\bT\u00102\"\u0004\bU\u00104R\u001c\u0010Y\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\bW\u00102\"\u0004\bX\u00104R\u001c\u0010\\\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\bZ\u00102\"\u0004\b[\u00104R\u001c\u0010_\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b]\u00102\"\u0004\b^\u00104R\u001c\u0010e\u001a\u00020`8&@&X¦\u000e¢\u0006\f\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001e\u0010k\u001a\u0004\u0018\u00010f8&@&X¦\u000e¢\u0006\f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001c\u0010l\u001a\u00020`8&@&X¦\u000e¢\u0006\f\u001a\u0004\bl\u0010b\"\u0004\bm\u0010dR\u0014\u0010o\u001a\u00020`8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010bø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006pÀ\u0006\u0001"}, m122960d2 = {"Lg1/d;", "", "", "x", "y", "Ll2/r;", "size", "", "G", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", "w", "(Landroid/graphics/Outline;J)V", "Landroidx/compose/ui/graphics/d0;", "canvas", "A", "(Landroidx/compose/ui/graphics/d0;)V", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "Lg1/c;", "layer", "Lkotlin/Function1;", "Lf1/f;", "Lkotlin/ExtensionFunctionType;", "block", "p", "(Ll2/d;Ll2/t;Lg1/c;Lkotlin/jvm/functions/Function1;)V", "o", "()V", "Landroid/graphics/Matrix;", Defaults.ABLY_VERSION_PARAM, "()Landroid/graphics/Matrix;", "Lg1/b;", "B", "()I", "N", "(I)V", "compositingStrategy", "Ld1/g;", "getPivotOffset-F1C5BW0", "()J", "M", "(J)V", "pivotOffset", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(F)V", "alpha", "Landroidx/compose/ui/graphics/w;", "n", "setBlendMode-s9anfk8", "blendMode", "Landroidx/compose/ui/graphics/j0;", "b", "()Landroidx/compose/ui/graphics/j0;", "setColorFilter", "(Landroidx/compose/ui/graphics/j0;)V", "colorFilter", "H", "j", "scaleX", "J", "l", "scaleY", "z", "m", "translationX", "e", "translationY", "u", "shadowElevation", "Landroidx/compose/ui/graphics/Color;", "K", "E", "ambientShadowColor", "r", "F", "spotShadowColor", "I", "g", "rotationX", "C", "h", "rotationY", "D", "i", "rotationZ", "s", PhoneLaunchActivity.TAG, "cameraDistance", "", "getClip", "()Z", "t", "(Z)V", "clip", "Landroidx/compose/ui/graphics/t1;", "q", "()Landroidx/compose/ui/graphics/t1;", "k", "(Landroidx/compose/ui/graphics/t1;)V", "renderEffect", "isInvalidated", "L", "d", "hasDisplayList", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: g1.d */
/* loaded from: classes.dex */
public interface InterfaceC28692d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f106491a;

    /* compiled from: AndroidGraphicsLayer.android.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lg1/d$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Lf1/f;", "", "Lkotlin/ExtensionFunctionType;", "b", "Lkotlin/jvm/functions/Function1;", "getDefaultDrawBlock", "()Lkotlin/jvm/functions/Function1;", "DefaultDrawBlock", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: g1.d$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f106491a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Function1<InterfaceC26244f, Unit> DefaultDrawBlock = C89712a.f106493d;

        /* compiled from: AndroidGraphicsLayer.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: g1.d$a$a, reason: collision with other inner class name */
        public static final class C89712a extends Lambda implements Function1<InterfaceC26244f, Unit> {

            /* renamed from: d */
            public static final C89712a f106493d = new C89712a();

            public C89712a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
                invoke2(interfaceC26244f);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
                InterfaceC26244f.m77888i1(interfaceC26244f, Color.INSTANCE.m13137g(), 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
            }
        }
    }

    /* renamed from: A */
    void mo85522A(@NotNull InterfaceC3162d0 canvas);

    /* renamed from: B */
    int getCompositingStrategy();

    /* renamed from: C */
    float getRotationY();

    /* renamed from: D */
    float getRotationZ();

    /* renamed from: E */
    void mo85526E(long j14);

    /* renamed from: F */
    void mo85527F(long j14);

    /* renamed from: G */
    void mo85528G(int x14, int y14, long size);

    /* renamed from: H */
    float getScaleX();

    /* renamed from: I */
    float getRotationX();

    /* renamed from: J */
    float getScaleY();

    /* renamed from: K */
    long getAmbientShadowColor();

    /* renamed from: L */
    void mo85533L(boolean z14);

    /* renamed from: M */
    void mo85534M(long j14);

    /* renamed from: N */
    void mo85535N(int i14);

    /* renamed from: a */
    float getAlpha();

    /* renamed from: b */
    C3186j0 getColorFilter();

    /* renamed from: c */
    void mo85538c(float f14);

    /* renamed from: d */
    default boolean mo85539d() {
        return true;
    }

    /* renamed from: e */
    void mo85540e(float f14);

    /* renamed from: f */
    void mo85541f(float f14);

    /* renamed from: g */
    void mo85542g(float f14);

    /* renamed from: h */
    void mo85543h(float f14);

    /* renamed from: i */
    void mo85544i(float f14);

    /* renamed from: j */
    void mo85545j(float f14);

    /* renamed from: k */
    void mo85546k(AbstractC3223t1 abstractC3223t1);

    /* renamed from: l */
    void mo85547l(float f14);

    /* renamed from: m */
    void mo85548m(float f14);

    /* renamed from: n */
    int getBlendMode();

    /* renamed from: o */
    void mo85550o();

    /* renamed from: p */
    void mo85551p(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection, @NotNull C28691c layer, @NotNull Function1<? super InterfaceC26244f, Unit> block);

    /* renamed from: q */
    AbstractC3223t1 getRenderEffect();

    /* renamed from: r */
    long getSpotShadowColor();

    /* renamed from: s */
    float getCameraDistance();

    /* renamed from: t */
    void mo85555t(boolean z14);

    /* renamed from: u */
    void mo85556u(float f14);

    @NotNull
    /* renamed from: v */
    Matrix mo85557v();

    /* renamed from: w */
    void mo85558w(Outline outline, long outlineSize);

    /* renamed from: x */
    float getShadowElevation();

    /* renamed from: y */
    float getTranslationY();

    /* renamed from: z */
    float getTranslationX();
}

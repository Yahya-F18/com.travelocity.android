package androidx.compose.p019ui.graphics;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p396l2.InterfaceC42755d;

/* compiled from: GraphicsLayerScope.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0004\"\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0004\"\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0004\"\u0004\b\u0015\u0010\u0006R*\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00178V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001c\u0010\"\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0004\"\u0004\b!\u0010\u0006R\u001c\u0010%\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0004\"\u0004\b$\u0010\u0006R\u001c\u0010(\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0004\"\u0004\b'\u0010\u0006R\u001c\u0010+\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0004\"\u0004\b*\u0010\u0006R\"\u0010/\u001a\u00020,8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\u001c\u00105\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068f@&X¦\u000e¢\u0006\u0012\u0012\u0004\b;\u0010<\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010D\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR*\u0010F\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001a\u0010M\u001a\u00020K8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bL\u0010\u001aø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006NÀ\u0006\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "Ll2/d;", "", "H", "()F", "j", "(F)V", "scaleX", "J", "l", "scaleY", "getAlpha", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "alpha", "z", "m", "translationX", "y", "e", "translationY", "getShadowElevation", "u", "shadowElevation", "Landroidx/compose/ui/graphics/Color;", "ambientShadowColor", "getAmbientShadowColor-0d7_KjU", "()J", "E", "(J)V", "spotShadowColor", "getSpotShadowColor-0d7_KjU", "F", "I", "g", "rotationX", "C", "h", "rotationY", "D", "i", "rotationZ", "s", PhoneLaunchActivity.TAG, "cameraDistance", "Landroidx/compose/ui/graphics/n2;", "Q0", "W", "transformOrigin", "Landroidx/compose/ui/graphics/f2;", "getShape", "()Landroidx/compose/ui/graphics/f2;", "r0", "(Landroidx/compose/ui/graphics/f2;)V", "shape", "", "getClip", "()Z", "t", "(Z)V", "getClip$annotations", "()V", "clip", "Landroidx/compose/ui/graphics/t1;", "<anonymous parameter 0>", "getRenderEffect", "()Landroidx/compose/ui/graphics/t1;", "k", "(Landroidx/compose/ui/graphics/t1;)V", "renderEffect", "Landroidx/compose/ui/graphics/t0;", "compositingStrategy", "getCompositingStrategy--NrFUSI", "()I", "p", "(I)V", "Ld1/m;", "d", "size", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.z0 */
/* loaded from: classes.dex */
public interface InterfaceC3247z0 extends InterfaceC42755d {
    /* renamed from: C */
    float mo13147C();

    /* renamed from: D */
    float mo13148D();

    /* renamed from: H */
    float mo13152H();

    /* renamed from: I */
    float mo13153I();

    /* renamed from: J */
    float mo13154J();

    /* renamed from: Q0 */
    long mo13158Q0();

    /* renamed from: W */
    void mo13159W(long j14);

    /* renamed from: c */
    void mo13162c(float f14);

    /* renamed from: d */
    default long mo13163d() {
        return C21067m.INSTANCE.m61974a();
    }

    /* renamed from: e */
    void mo13165e(float f14);

    /* renamed from: f */
    void mo13166f(float f14);

    /* renamed from: g */
    void mo13167g(float f14);

    /* renamed from: h */
    void mo13168h(float f14);

    /* renamed from: i */
    void mo13169i(float f14);

    /* renamed from: j */
    void mo13171j(float f14);

    /* renamed from: l */
    void mo13174l(float f14);

    /* renamed from: m */
    void mo13176m(float f14);

    /* renamed from: r0 */
    void mo13182r0(@NotNull InterfaceC3172f2 interfaceC3172f2);

    /* renamed from: s */
    float mo13183s();

    /* renamed from: t */
    void mo13185t(boolean z14);

    /* renamed from: u */
    void mo13186u(float f14);

    /* renamed from: y */
    float mo13188y();

    /* renamed from: z */
    float mo13190z();

    /* renamed from: E */
    default void mo13149E(long j14) {
    }

    /* renamed from: F */
    default void mo13150F(long j14) {
    }

    /* renamed from: k */
    default void mo13172k(AbstractC3223t1 abstractC3223t1) {
    }

    /* renamed from: p */
    default void mo13179p(int i14) {
    }
}

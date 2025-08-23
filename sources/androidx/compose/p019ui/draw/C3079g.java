package androidx.compose.p019ui.draw;

import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26241c;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: DrawModifier.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\t2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010!\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010*\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0017\u0010-\u001a\u00020+8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010,R\u0011\u00101\u001a\u00020.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00107\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00104\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00068"}, m122960d2 = {"Landroidx/compose/ui/draw/g;", "Ll2/d;", "<init>", "()V", "Lkotlin/Function1;", "Lf1/c;", "", "Lkotlin/ExtensionFunctionType;", "block", "Landroidx/compose/ui/draw/k;", "r", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/k;", "Landroidx/compose/ui/draw/d;", "d", "Landroidx/compose/ui/draw/d;", "getCacheParams$ui_release", "()Landroidx/compose/ui/draw/d;", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/draw/d;)V", "cacheParams", "e", "Landroidx/compose/ui/draw/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/draw/k;", "L", "(Landroidx/compose/ui/draw/k;)V", "drawResult", PhoneLaunchActivity.TAG, "Lf1/c;", "getContentDrawScope$ui_release", "()Lf1/c;", "G", "(Lf1/c;)V", "contentDrawScope", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/x0;", "g", "Lkotlin/jvm/functions/Function0;", "getGraphicsContextProvider$ui_release", "()Lkotlin/jvm/functions/Function0;", "M", "(Lkotlin/jvm/functions/Function0;)V", "graphicsContextProvider", "Ld1/m;", "()J", "size", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "", "getDensity", "()F", "density", "t1", "fontScale", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.draw.g */
/* loaded from: classes.dex */
public final class C3079g implements InterfaceC42755d {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3076d cacheParams = C3085m.f17904d;

    /* renamed from: e, reason: from kotlin metadata */
    public C3083k drawResult;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC26241c contentDrawScope;

    /* renamed from: g, reason: from kotlin metadata */
    public Function0<? extends InterfaceC3241x0> graphicsContextProvider;

    /* renamed from: G */
    public final void m12836G(InterfaceC26241c interfaceC26241c) {
        this.contentDrawScope = interfaceC26241c;
    }

    /* renamed from: L */
    public final void m12837L(C3083k c3083k) {
        this.drawResult = c3083k;
    }

    /* renamed from: M */
    public final void m12838M(Function0<? extends InterfaceC3241x0> function0) {
        this.graphicsContextProvider = function0;
    }

    /* renamed from: a, reason: from getter */
    public final C3083k getDrawResult() {
        return this.drawResult;
    }

    /* renamed from: d */
    public final long m12840d() {
        return this.cacheParams.mo12829d();
    }

    @Override // p396l2.InterfaceC42755d
    public float getDensity() {
        return this.cacheParams.getDensity().getDensity();
    }

    @NotNull
    public final EnumC42771t getLayoutDirection() {
        return this.cacheParams.getLayoutDirection();
    }

    @NotNull
    /* renamed from: r */
    public final C3083k m12841r(@NotNull Function1<? super InterfaceC26241c, Unit> block) {
        C3083k c3083k = new C3083k(block);
        this.drawResult = c3083k;
        return c3083k;
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: t1 */
    public float getFontScale() {
        return this.cacheParams.getDensity().getFontScale();
    }

    /* renamed from: v */
    public final void m12842v(@NotNull InterfaceC3076d interfaceC3076d) {
        this.cacheParams = interfaceC3076d;
    }
}

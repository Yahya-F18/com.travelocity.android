package androidx.compose.p019ui.platform;

import android.view.View;
import android.view.ViewParent;
import androidx.compose.p019ui.graphics.C3171f1;
import com.expedia.bookings.androidcommon.mojo.LayoutFlexConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.InterfaceC21162l0;
import p592s1.C67013b;
import p592s1.C67014c;

/* compiled from: AndroidComposeView.android.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001e\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a.\u0010\t\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a2\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0014\u001a\u00020\u0013*\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\".\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/graphics/f1;", "other", "", "h", "([F[F)V", "", "x", "y", "tmpMatrix", "i", "([FFF[F)V", "m1", "", "row", "m2", LayoutFlexConstants.DIR_VERTICAL, "e", "([FI[FI)F", "Landroid/view/View;", "", "d", "(Landroid/view/View;Landroid/view/View;)Z", "Ls1/b;", PhoneLaunchActivity.TAG, "(Landroid/view/View;)Ls1/b;", "Lkotlin/Function1;", "Ld2/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "setPlatformTextInputServiceInterceptor", "(Lkotlin/jvm/functions/Function1;)V", "platformTextInputServiceInterceptor", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.i0 */
/* loaded from: classes.dex */
public final class C3477i0 {

    /* renamed from: a */
    @NotNull
    public static Function1<? super InterfaceC21162l0, ? extends InterfaceC21162l0> f19553a = a.f19554d;

    /* renamed from: d */
    public static final boolean m15056d(View view, View view2) {
        if (Intrinsics.m123810e(view2, view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static final float m15057e(float[] fArr, int i14, float[] fArr2, int i15) {
        int i16 = i14 * 4;
        return (fArr[i16] * fArr2[i15]) + (fArr[i16 + 1] * fArr2[4 + i15]) + (fArr[i16 + 2] * fArr2[8 + i15]) + (fArr[i16 + 3] * fArr2[12 + i15]);
    }

    /* renamed from: f */
    public static final C67013b m15058f(View view) {
        C67014c.m210090c(view, 1);
        return C67014c.m210089b(view);
    }

    @NotNull
    /* renamed from: g */
    public static final Function1<InterfaceC21162l0, InterfaceC21162l0> m15059g() {
        return f19553a;
    }

    /* renamed from: h */
    public static final void m15060h(float[] fArr, float[] fArr2) {
        float fM15057e = m15057e(fArr2, 0, fArr, 0);
        float fM15057e2 = m15057e(fArr2, 0, fArr, 1);
        float fM15057e3 = m15057e(fArr2, 0, fArr, 2);
        float fM15057e4 = m15057e(fArr2, 0, fArr, 3);
        float fM15057e5 = m15057e(fArr2, 1, fArr, 0);
        float fM15057e6 = m15057e(fArr2, 1, fArr, 1);
        float fM15057e7 = m15057e(fArr2, 1, fArr, 2);
        float fM15057e8 = m15057e(fArr2, 1, fArr, 3);
        float fM15057e9 = m15057e(fArr2, 2, fArr, 0);
        float fM15057e10 = m15057e(fArr2, 2, fArr, 1);
        float fM15057e11 = m15057e(fArr2, 2, fArr, 2);
        float fM15057e12 = m15057e(fArr2, 2, fArr, 3);
        float fM15057e13 = m15057e(fArr2, 3, fArr, 0);
        float fM15057e14 = m15057e(fArr2, 3, fArr, 1);
        float fM15057e15 = m15057e(fArr2, 3, fArr, 2);
        float fM15057e16 = m15057e(fArr2, 3, fArr, 3);
        fArr[0] = fM15057e;
        fArr[1] = fM15057e2;
        fArr[2] = fM15057e3;
        fArr[3] = fM15057e4;
        fArr[4] = fM15057e5;
        fArr[5] = fM15057e6;
        fArr[6] = fM15057e7;
        fArr[7] = fM15057e8;
        fArr[8] = fM15057e9;
        fArr[9] = fM15057e10;
        fArr[10] = fM15057e11;
        fArr[11] = fM15057e12;
        fArr[12] = fM15057e13;
        fArr[13] = fM15057e14;
        fArr[14] = fM15057e15;
        fArr[15] = fM15057e16;
    }

    /* renamed from: i */
    public static final void m15061i(float[] fArr, float f14, float f15, float[] fArr2) {
        C3171f1.m13287h(fArr2);
        C3171f1.m13296q(fArr2, f14, f15, 0.0f, 4, null);
        m15060h(fArr, fArr2);
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ld2/l0;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld2/l0;)Ld2/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.i0$a */
    public static final class a extends Lambda implements Function1<InterfaceC21162l0, InterfaceC21162l0> {

        /* renamed from: d */
        public static final a f19554d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC21162l0 invoke(@NotNull InterfaceC21162l0 interfaceC21162l0) {
            return interfaceC21162l0;
        }
    }
}

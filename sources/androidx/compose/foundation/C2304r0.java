package androidx.compose.foundation;

import android.os.Build;
import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42759h;
import p396l2.C42762k;
import p396l2.InterfaceC42755d;
import p659v1.C77037v;

/* compiled from: Magnifier.android.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¬\u0001\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u001b\b\u0002\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001¢\u0006\u0002\b\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00012\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001c\u001a\u00020\f*\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\"&\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u001f0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Ll2/d;", "Ld1/g;", "Lkotlin/ExtensionFunctionType;", "sourceCenter", "magnifierCenter", "Ll2/k;", "", "onSizeChanged", "", "zoom", "", "useTextDefault", "size", "Ll2/h;", "cornerRadius", "elevation", "clippingEnabled", "Landroidx/compose/foundation/e1;", "platformMagnifierFactory", "e", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/e1;)Landroidx/compose/ui/Modifier;", "", "sdkVersion", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Z", "other", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)Z", "Lv1/v;", "Lkotlin/Function0;", "Lv1/v;", "b", "()Lv1/v;", "MagnifierPositionInRoot", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.r0 */
/* loaded from: classes.dex */
public final class C2304r0 {

    /* renamed from: a */
    @NotNull
    public static final C77037v<Function0<C21061g>> f11648a = new C77037v<>("MagnifierPositionInRoot", null, 2, null);

    /* renamed from: a */
    public static final boolean m8639a(float f14, float f15) {
        return (Float.isNaN(f14) && Float.isNaN(f15)) || f14 == f15;
    }

    @NotNull
    /* renamed from: b */
    public static final C77037v<Function0<C21061g>> m8640b() {
        return f11648a;
    }

    /* renamed from: c */
    public static final boolean m8641c(int i14) {
        return i14 >= 28;
    }

    /* renamed from: d */
    public static /* synthetic */ boolean m8642d(int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = Build.VERSION.SDK_INT;
        }
        return m8641c(i14);
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m8643e(@NotNull Modifier modifier, @NotNull Function1<? super InterfaceC42755d, C21061g> function1, Function1<? super InterfaceC42755d, C21061g> function12, Function1<? super C42762k, Unit> function13, float f14, boolean z14, long j14, float f15, float f16, boolean z15, InterfaceC1884e1 interfaceC1884e1) {
        if (m8642d(0, 1, null)) {
            return modifier.then(new MagnifierElement(function1, function12, function13, f14, z14, j14, f15, f16, z15, interfaceC1884e1 == null ? InterfaceC1884e1.INSTANCE.m6784a() : interfaceC1884e1, null));
        }
        return modifier;
    }

    /* renamed from: f */
    public static /* synthetic */ Modifier m8644f(Modifier modifier, Function1 function1, Function1 function12, Function1 function13, float f14, boolean z14, long j14, float f15, float f16, boolean z15, InterfaceC1884e1 interfaceC1884e1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function12 = null;
        }
        if ((i14 & 4) != 0) {
            function13 = null;
        }
        if ((i14 & 8) != 0) {
            f14 = Float.NaN;
        }
        if ((i14 & 16) != 0) {
            z14 = false;
        }
        if ((i14 & 32) != 0) {
            j14 = C42762k.INSTANCE.m134797a();
        }
        if ((i14 & 64) != 0) {
            f15 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 128) != 0) {
            f16 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 256) != 0) {
            z15 = true;
        }
        if ((i14 & 512) != 0) {
            interfaceC1884e1 = null;
        }
        return m8643e(modifier, function1, function12, function13, f14, z14, j14, f15, f16, z15, interfaceC1884e1);
    }
}

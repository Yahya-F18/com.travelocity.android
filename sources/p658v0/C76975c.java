package p658v0;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.C3054g;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.InterfaceC53508w1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComposableLambda.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u001d\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"", "bits", "slot", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)I", "g", "(I)I", "d", "Ln0/w1;", "other", "", PhoneLaunchActivity.TAG, "(Ln0/w1;Ln0/w1;)Z", "Landroidx/compose/runtime/a;", "composer", Element.JSON_PROPERTY_KEY, "tracked", "", "block", "Lv0/a;", "b", "(Landroidx/compose/runtime/a;IZLjava/lang/Object;)Lv0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IZLjava/lang/Object;)Lv0/a;", "e", "(IZLjava/lang/Object;Landroidx/compose/runtime/a;I)Lv0/a;", "Ljava/lang/Object;", "lambdaKey", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v0.c */
/* loaded from: classes.dex */
public final class C76975c {

    /* renamed from: a */
    @NotNull
    public static final Object f312698a = new Object();

    /* renamed from: a */
    public static final int m241304a(int i14, int i15) {
        return i14 << (((i15 % 10) * 3) + 1);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC76973a m241305b(@NotNull InterfaceC3048a interfaceC3048a, int i14, boolean z14, @NotNull Object obj) {
        C76974b c76974b;
        interfaceC3048a.mo12209T(Integer.rotateLeft(i14, 1), f312698a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            c76974b = new C76974b(i14, z14, obj);
            interfaceC3048a.mo12187I(c76974b);
        } else {
            Intrinsics.m123813h(objMo12199O, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            c76974b = (C76974b) objMo12199O;
            c76974b.m241291I(obj);
        }
        interfaceC3048a.mo12219Y();
        return c76974b;
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC76973a m241306c(int i14, boolean z14, @NotNull Object obj) {
        return new C76974b(i14, z14, obj);
    }

    /* renamed from: d */
    public static final int m241307d(int i14) {
        return m241304a(2, i14);
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC76973a m241308e(int i14, boolean z14, @NotNull Object obj, InterfaceC3048a interfaceC3048a, int i15) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1573003438, i15, -1, "androidx.compose.runtime.internal.rememberComposableLambda (ComposableLambda.kt:628)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C76974b(i14, z14, obj);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C76974b c76974b = (C76974b) objMo12199O;
        c76974b.m241291I(obj);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c76974b;
    }

    /* renamed from: f */
    public static final boolean m241309f(InterfaceC53508w1 interfaceC53508w1, @NotNull InterfaceC53508w1 interfaceC53508w12) {
        if (interfaceC53508w1 == null) {
            return true;
        }
        if (!(interfaceC53508w1 instanceof C3054g) || !(interfaceC53508w12 instanceof C3054g)) {
            return false;
        }
        C3054g c3054g = (C3054g) interfaceC53508w1;
        return !c3054g.m12549r() || Intrinsics.m123810e(interfaceC53508w1, interfaceC53508w12) || Intrinsics.m123810e(c3054g.getAnchor(), ((C3054g) interfaceC53508w12).getAnchor());
    }

    /* renamed from: g */
    public static final int m241310g(int i14) {
        return m241304a(1, i14);
    }
}

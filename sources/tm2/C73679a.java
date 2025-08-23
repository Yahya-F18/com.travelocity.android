package tm2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import dd3.EnumC21643f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import pq1.C60875j;

/* compiled from: ProductLocation.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm2.a */
/* loaded from: classes2.dex */
public final class C73679a {

    /* renamed from: a */
    @NotNull
    public static final C73679a f297681a = new C73679a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f297682b = C76975c.m241306c(1130914922, false, a.f297683d);

    /* compiled from: ProductLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f297683d = new a();

        /* renamed from: a */
        public final void m232289a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1130914922, i14, -1, "com.eg.shareduicomponents.product.location.ComposableSingletons$ProductLocationKt.lambda-1.<anonymous> (ProductLocation.kt:345)");
            }
            C60875j.m190242r(Modifier.INSTANCE, EnumC21643f.f74846d, null, null, null, 0.0f, null, interfaceC3048a, 438, Constants.SWIPE_MIN_DISTANCE);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232289a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m232288a() {
        return f297682b;
    }
}

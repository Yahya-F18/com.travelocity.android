package cd2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ShoppingJoinListContainerInteractions.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.e */
/* loaded from: classes19.dex */
public final class C7891e {

    /* renamed from: a */
    @NotNull
    public static final C7891e f40459a = new C7891e();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f40460b = C76975c.m241306c(2039391601, false, a.f40461d);

    /* compiled from: ShoppingJoinListContainerInteractions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.e$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f40461d = new a();

        /* renamed from: a */
        public final void m32423a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2039391601, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.ComposableSingletons$ShoppingJoinListContainerInteractionsKt.lambda-1.<anonymous> (ShoppingJoinListContainerInteractions.kt:226)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m32423a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m32422a() {
        return f40460b;
    }
}

package coil.compose;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: SubcomposeAsyncImage.kt */
@Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: coil.compose.b */
/* loaded from: classes12.dex */
public final class C8502b {

    /* renamed from: a */
    @NotNull
    public static final C8502b f43302a = new C8502b();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC8512k, InterfaceC3048a, Integer, Unit> f43303b = C76975c.m241306c(-1692951203, false, a.f43304d);

    /* compiled from: SubcomposeAsyncImage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lcoil/compose/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcoil/compose/k;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: coil.compose.b$a */
    public static final class a extends Lambda implements Function3<InterfaceC8512k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f43304d = new a();

        public a() {
            super(3);
        }

        /* renamed from: a */
        public final void m34565a(@NotNull InterfaceC8512k interfaceC8512k, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            if ((i14 & 14) == 0) {
                i15 = (interfaceC3048a.mo12268t(interfaceC8512k) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1692951203, i15, -1, "coil.compose.ComposableSingletons$SubcomposeAsyncImageKt.lambda-1.<anonymous> (SubcomposeAsyncImage.kt:238)");
            }
            C8511j.m34590c(interfaceC8512k, null, null, null, null, null, 0.0f, null, interfaceC3048a, i15 & 14, 127);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC8512k interfaceC8512k, InterfaceC3048a interfaceC3048a, Integer num) {
            m34565a(interfaceC8512k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC8512k, InterfaceC3048a, Integer, Unit> m34564a() {
        return f43303b;
    }
}

package n23;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.Function0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n23.C53635h;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import wc3.AbstractC79166b;

/* compiled from: LobBadgeComposable.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "item", "", "b", "(Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Landroidx/compose/runtime/a;I)V", "egcomponents_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n23.h */
/* loaded from: classes3.dex */
public final class C53635h {

    /* compiled from: LobBadgeComposable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n23.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DrawableResource.ResIdHolder f214851d;

        public a(DrawableResource.ResIdHolder resIdHolder) {
            this.f214851d = resIdHolder;
        }

        /* renamed from: h */
        public static final Unit m168109h(DrawableResource.ResIdHolder resIdHolder, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String contentDescription = resIdHolder.getContentDescription();
            if (contentDescription != null) {
                C77035t.m241632d0(semantics, contentDescription);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m168110g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2018546622, i14, -1, "com.egcomponents.badge.LobBadgeComposable.<anonymous> (LobBadgeComposable.kt:20)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null);
            interfaceC3048a.mo12271u(1129153284);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f214851d);
            final DrawableResource.ResIdHolder resIdHolder = this.f214851d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: n23.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C53635h.a.m168109h(resIdHolder, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316544e, EnumC77608b.f316457k), C3519q2.m15206a(C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), "LobBadgeComposableTestTag"), null, new AbstractC79166b.a(this.f214851d.getId(), null, this.f214851d.getContentDescription(), 2, null), null, interfaceC3048a, AbstractC77610d.Standard.f316509e | (AbstractC79166b.a.f326108e << 9), 20);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m168110g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m168106b(@NotNull final DrawableResource.ResIdHolder item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-849661239);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-849661239, i15, -1, "com.egcomponents.badge.LobBadgeComposable (LobBadgeComposable.kt:18)");
            }
            Function0.m31514c(C76975c.m241308e(2018546622, true, new a(item), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n23.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53635h.m168107c(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m168107c(DrawableResource.ResIdHolder resIdHolder, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168106b(resIdHolder, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

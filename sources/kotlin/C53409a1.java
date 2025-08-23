package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: MovableContent.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a3\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"P", "Lkotlin/Function1;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function3;)Lkotlin/jvm/functions/Function3;", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.a1 */
/* loaded from: classes.dex */
public final class C53409a1 {

    /* JADX INFO: Add missing generic type declarations: [P] */
    /* compiled from: MovableContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"P", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: n0.a1$a */
    public static final class a<P> extends Lambda implements Function3<P, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C53519z0<P> f214115d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C53519z0<P> c53519z0) {
            super(3);
            this.f214115d = c53519z0;
        }

        /* renamed from: a */
        public final void m167364a(P p14, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(p14) : interfaceC3048a.mo12203Q(p14) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-434707029, i14, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:64)");
            }
            interfaceC3048a.mo12233f(this.f214115d, p14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Object obj, InterfaceC3048a interfaceC3048a, Integer num) {
            m167364a(obj, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <P> Function3<P, InterfaceC3048a, Integer, Unit> m167363a(@NotNull Function3<? super P, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
        return C76975c.m241306c(-434707029, true, new a(new C53519z0(function3)));
    }
}

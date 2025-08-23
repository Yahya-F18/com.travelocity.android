package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.Map;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p723x0.C81225c;
import p723x0.C81229g;
import p723x0.C81232j;
import p723x0.InterfaceC81227e;
import p723x0.InterfaceC81230h;
import p723x0.InterfaceC81233k;

/* compiled from: LazySaveableStateHolder.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lkotlin/Function1;", "Lx0/e;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.l0 */
/* loaded from: classes.dex */
public final class C2172l0 {

    /* compiled from: LazySaveableStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.layout.l0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2170k0 f10862d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC81227e, InterfaceC3048a, Integer, Unit> f10863e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C2170k0 c2170k0, Function3<? super InterfaceC81227e, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f10862d = c2170k0;
            this.f10863e = function3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1863926504, i14, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider.<anonymous> (LazySaveableStateHolder.kt:49)");
            }
            this.f10862d.m8101i(C81229g.m256820a(interfaceC3048a, 0));
            this.f10863e.invoke(this.f10862d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: LazySaveableStateHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.l0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC81227e, InterfaceC3048a, Integer, Unit> f10864d;

        /* renamed from: e */
        public final /* synthetic */ int f10865e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super InterfaceC81227e, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14) {
            super(2);
            this.f10864d = function3;
            this.f10865e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2172l0.m8107a(this.f10864d, interfaceC3048a, C53512x1.m167679a(this.f10865e | 1));
        }
    }

    /* compiled from: LazySaveableStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/k0;", "g", "()Landroidx/compose/foundation/lazy/layout/k0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.layout.l0$c */
    public static final class c extends Lambda implements Function0<C2170k0> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC81230h f10866d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC81230h interfaceC81230h) {
            super(0);
            this.f10866d = interfaceC81230h;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2170k0 invoke() {
            return new C2170k0(this.f10866d, C41077t.m123590j());
        }
    }

    /* renamed from: a */
    public static final void m8107a(@NotNull Function3<? super InterfaceC81227e, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(674185128);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(674185128, i15, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider (LazySaveableStateHolder.kt:41)");
            }
            InterfaceC81230h interfaceC81230h = (InterfaceC81230h) interfaceC3048aMo12172C.mo12231e(C81232j.m256827d());
            Object[] objArr = {interfaceC81230h};
            InterfaceC81233k<C2170k0, Map<String, List<Object>>> interfaceC81233kM8102a = C2170k0.INSTANCE.m8102a(interfaceC81230h);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC81230h);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(interfaceC81230h);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C2170k0 c2170k0 = (C2170k0) C81225c.m256795d(objArr, interfaceC81233kM8102a, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 4);
            C53482q.m167585a(C81232j.m256827d().m167645d(c2170k0), C76975c.m241308e(1863926504, true, new a(c2170k0, function3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(function3, i14));
        }
    }
}

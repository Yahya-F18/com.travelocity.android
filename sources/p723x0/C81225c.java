package p723x0;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Arrays;
import kotlin.C53447i;
import kotlin.C53493s2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53489r2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import p760y0.InterfaceC84466u;

/* compiled from: RememberSaveable.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001ac\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001ai\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u00012\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aE\u0010\u0011\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\r0\u0004\"\u0004\b\u0000\u0010\u00012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0016\u001a\u00020\u0015*\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"", "T", "", "inputs", "Lx0/k;", "saver", "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function0;", "init", "d", "([Ljava/lang/Object;Lx0/k;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Ljava/lang/Object;", "stateSaver", "Ln0/i1;", "e", "([Ljava/lang/Object;Lx0/k;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Ln0/i1;", "inner", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx0/k;)Lx0/k;", "Lx0/h;", "value", "", PhoneLaunchActivity.TAG, "(Lx0/h;Ljava/lang/Object;)V", "b", "(Ljava/lang/Object;)Ljava/lang/String;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "MaxSupportedRadix", "runtime-saveable_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x0.c */
/* loaded from: classes.dex */
public final class C81225c {

    /* renamed from: a */
    public static final int f335375a = 36;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: RememberSaveable.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lx0/m;", "Ln0/i1;", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Ln0/i1;)Ln0/i1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x0.c$a */
    public static final class a<T> extends Lambda implements Function2<InterfaceC81235m, InterfaceC53449i1<T>, InterfaceC53449i1<Object>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC81233k<T, Object> f335376d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC81233k<T, Object> interfaceC81233k) {
            super(2);
            this.f335376d = interfaceC81233k;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53449i1<Object> invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull InterfaceC53449i1<T> interfaceC53449i1) {
            if (!(interfaceC53449i1 instanceof InterfaceC84466u)) {
                throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
            }
            Object objSave = this.f335376d.save(interfaceC81235m, interfaceC53449i1.getValue());
            if (objSave == null) {
                return null;
            }
            InterfaceC53489r2<T> policy = ((InterfaceC84466u) interfaceC53449i1).getPolicy();
            Intrinsics.m123813h(policy, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
            return C53493s2.m167623j(objSave, policy);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: RememberSaveable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Ln0/i1;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/i1;)Ln0/i1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x0.c$b */
    public static final class b<T> extends Lambda implements Function1<InterfaceC53449i1<Object>, InterfaceC53449i1<T>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC81233k<T, Object> f335377d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC81233k<T, Object> interfaceC81233k) {
            super(1);
            this.f335377d = interfaceC81233k;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53449i1<T> invoke(@NotNull InterfaceC53449i1<Object> interfaceC53449i1) {
            T tRestore;
            if (!(interfaceC53449i1 instanceof InterfaceC84466u)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (interfaceC53449i1.getValue() != null) {
                InterfaceC81233k<T, Object> interfaceC81233k = this.f335377d;
                Object value = interfaceC53449i1.getValue();
                Intrinsics.m123812g(value);
                tRestore = interfaceC81233k.restore(value);
            } else {
                tRestore = null;
            }
            InterfaceC53489r2<T> policy = ((InterfaceC84466u) interfaceC53449i1).getPolicy();
            Intrinsics.m123813h(policy, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver$lambda$3?>");
            InterfaceC53449i1<T> interfaceC53449i1M167623j = C53493s2.m167623j(tRestore, policy);
            Intrinsics.m123813h(interfaceC53449i1M167623j, "null cannot be cast to non-null type androidx.compose.runtime.MutableState<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver$lambda$3>");
            return interfaceC53449i1M167623j;
        }
    }

    /* compiled from: RememberSaveable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x0.c$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C81226d<T> f335378d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC81233k<T, ? extends Object> f335379e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC81230h f335380f;

        /* renamed from: g */
        public final /* synthetic */ String f335381g;

        /* renamed from: h */
        public final /* synthetic */ T f335382h;

        /* renamed from: i */
        public final /* synthetic */ Object[] f335383i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C81226d<T> c81226d, InterfaceC81233k<T, ? extends Object> interfaceC81233k, InterfaceC81230h interfaceC81230h, String str, T t14, Object[] objArr) {
            super(0);
            this.f335378d = c81226d;
            this.f335379e = interfaceC81233k;
            this.f335380f = interfaceC81230h;
            this.f335381g = str;
            this.f335382h = t14;
            this.f335383i = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f335378d.m256805i(this.f335379e, this.f335380f, this.f335381g, this.f335382h, this.f335383i);
        }
    }

    @NotNull
    /* renamed from: b */
    public static final String m256793b(@NotNull Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    /* renamed from: c */
    public static final <T> InterfaceC81233k<InterfaceC53449i1<T>, InterfaceC53449i1<Object>> m256794c(InterfaceC81233k<T, ? extends Object> interfaceC81233k) {
        Intrinsics.m123813h(interfaceC81233k, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver, kotlin.Any>");
        return C81234l.m256829a(new a(interfaceC81233k), new b(interfaceC81233k));
    }

    @NotNull
    /* renamed from: d */
    public static final <T> T m256795d(@NotNull Object[] objArr, InterfaceC81233k<T, ? extends Object> interfaceC81233k, String str, @NotNull Function0<? extends T> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Object[] objArr2;
        T t14;
        Object objMo8099f;
        if ((i15 & 2) != 0) {
            interfaceC81233k = C81234l.m256830b();
        }
        InterfaceC81233k<T, ? extends Object> interfaceC81233k2 = interfaceC81233k;
        int i16 = i15 & 4;
        T tInvoke = null;
        if (i16 != 0) {
            str = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(441892779, i14, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:70)");
        }
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        if (str == null || str.length() == 0) {
            str = Integer.toString(iM167445a, CharsKt.checkRadix(f335375a));
            Intrinsics.checkNotNullExpressionValue(str, "toString(this, checkRadix(radix))");
        }
        String str2 = str;
        Intrinsics.m123813h(interfaceC81233k2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        InterfaceC81230h interfaceC81230h = (InterfaceC81230h) interfaceC3048a.mo12231e(C81232j.m256827d());
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            if (interfaceC81230h != null && (objMo8099f = interfaceC81230h.mo8099f(str2)) != null) {
                tInvoke = interfaceC81233k2.restore(objMo8099f);
            }
            if (tInvoke == null) {
                tInvoke = function0.invoke();
            }
            objArr2 = objArr;
            Object c81226d = new C81226d(interfaceC81233k2, interfaceC81230h, str2, tInvoke, objArr2);
            interfaceC3048a.mo12187I(c81226d);
            objMo12199O = c81226d;
        } else {
            objArr2 = objArr;
        }
        C81226d c81226d2 = (C81226d) objMo12199O;
        Object objM256804g = c81226d2.m256804g(objArr2);
        if (objM256804g == null) {
            objM256804g = function0.invoke();
        }
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c81226d2) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12203Q(interfaceC81233k2)) || (i14 & 48) == 32) | interfaceC3048a.mo12203Q(interfaceC81230h) | interfaceC3048a.mo12268t(str2) | interfaceC3048a.mo12203Q(objM256804g) | interfaceC3048a.mo12203Q(objArr2);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            Object[] objArr3 = objArr2;
            t14 = (T) objM256804g;
            Object cVar = new c(c81226d2, interfaceC81233k2, interfaceC81230h, str2, t14, objArr3);
            interfaceC3048a.mo12187I(cVar);
            objMo12199O2 = cVar;
        } else {
            t14 = (T) objM256804g;
        }
        C90423g0.m167429i((Function0) objMo12199O2, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return t14;
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC53449i1<T> m256796e(@NotNull Object[] objArr, @NotNull InterfaceC81233k<T, ? extends Object> interfaceC81233k, String str, @NotNull Function0<? extends InterfaceC53449i1<T>> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 4) != 0) {
            str = null;
        }
        String str2 = str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-202053668, i14, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:127)");
        }
        InterfaceC53449i1<T> interfaceC53449i1 = (InterfaceC53449i1) m256795d(Arrays.copyOf(objArr, objArr.length), m256794c(interfaceC81233k), str2, function0, interfaceC3048a, i14 & 8064, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53449i1;
    }

    /* renamed from: f */
    public static final void m256797f(InterfaceC81230h interfaceC81230h, Object obj) {
        String strM256793b;
        if (obj == null || interfaceC81230h.mo8094a(obj)) {
            return;
        }
        if (obj instanceof InterfaceC84466u) {
            InterfaceC84466u interfaceC84466u = (InterfaceC84466u) obj;
            if (interfaceC84466u.getPolicy() == C53493s2.m167625l() || interfaceC84466u.getPolicy() == C53493s2.m167633t() || interfaceC84466u.getPolicy() == C53493s2.m167630q()) {
                strM256793b = "MutableState containing " + interfaceC84466u.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
            } else {
                strM256793b = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
            }
        } else {
            strM256793b = m256793b(obj);
        }
        throw new IllegalArgumentException(strM256793b);
    }
}

package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompositionLocal.kt */
@Metadata(m122959d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0015\u001a\u00020\u00132\u001a\u0010\u0012\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00110\u0010\"\u0006\u0012\u0002\b\u00030\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0018\u001a\u00020\u00132\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"T", "Ln0/r2;", "policy", "Lkotlin/Function0;", "defaultFactory", "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/r2;Lkotlin/jvm/functions/Function0;)Ln0/u1;", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function0;)Ln0/u1;", "Lkotlin/Function1;", "Ln0/p;", "Lkotlin/ExtensionFunctionType;", "defaultComputation", "e", "(Lkotlin/jvm/functions/Function1;)Ln0/u1;", "", "Ln0/v1;", "values", "", "content", "b", "([Ln0/v1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/v1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.q */
/* loaded from: classes.dex */
public final class C53482q {

    /* compiled from: CompositionLocal.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: n0.q$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C53504v1<?>[] f214214d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f214215e;

        /* renamed from: f */
        public final /* synthetic */ int f214216f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C53504v1<?>[] c53504v1Arr, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f214214d = c53504v1Arr;
            this.f214215e = function2;
            this.f214216f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C53504v1<?>[] c53504v1Arr = this.f214214d;
            C53482q.m167586b((C53504v1[]) Arrays.copyOf(c53504v1Arr, c53504v1Arr.length), this.f214215e, interfaceC3048a, C53512x1.m167679a(this.f214216f | 1));
        }
    }

    /* compiled from: CompositionLocal.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: n0.q$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C53504v1<?> f214217d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f214218e;

        /* renamed from: f */
        public final /* synthetic */ int f214219f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C53504v1<?> c53504v1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f214217d = c53504v1;
            this.f214218e = function2;
            this.f214219f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C53482q.m167585a(this.f214217d, this.f214218e, interfaceC3048a, C53512x1.m167679a(this.f214219f | 1));
        }
    }

    /* renamed from: a */
    public static final void m167585a(@NotNull C53504v1<?> c53504v1, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1350970552);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1350970552, i14, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:398)");
        }
        interfaceC3048aMo12172C.mo12205R(c53504v1);
        function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i14 >> 3) & 14));
        interfaceC3048aMo12172C.mo12243k();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(c53504v1, function2, i14));
        }
    }

    /* renamed from: b */
    public static final void m167586b(@NotNull C53504v1<?>[] c53504v1Arr, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1390796515);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1390796515, i14, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:377)");
        }
        interfaceC3048aMo12172C.mo12175D(c53504v1Arr);
        function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i14 >> 3) & 14));
        interfaceC3048aMo12172C.mo12215W();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(c53504v1Arr, function2, i14));
        }
    }

    @NotNull
    /* renamed from: c */
    public static final <T> AbstractC53500u1<T> m167587c(@NotNull InterfaceC53489r2<T> interfaceC53489r2, @NotNull Function0<? extends T> function0) {
        return new C53428e0(interfaceC53489r2, function0);
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC53500u1 m167588d(InterfaceC53489r2 interfaceC53489r2, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC53489r2 = C53493s2.m167633t();
        }
        return m167587c(interfaceC53489r2, function0);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> AbstractC53500u1<T> m167589e(@NotNull Function1<? super InterfaceC53478p, ? extends T> function1) {
        return new C53506w(function1);
    }

    @NotNull
    /* renamed from: f */
    public static final <T> AbstractC53500u1<T> m167590f(@NotNull Function0<? extends T> function0) {
        return new C53431e3(function0);
    }
}

package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84056d2;
import xv3.C84061e2;
import xv3.C84107p0;
import xv3.InterfaceC84039a0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: Effects.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a2\u0010\u000b\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a<\u0010\u000e\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aF\u0010\u0011\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a@\u0010\u0015\u001a\u00020\u00012\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0013\"\u0004\u0018\u00010\u00052\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aB\u0010\u001b\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052'\u0010\u001a\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0017¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aL\u0010\u001d\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052'\u0010\u001a\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0017¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aV\u0010\u001f\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052'\u0010\u001a\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0017¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u001f\u0010 \u001aP\u0010!\u001a\u00020\u00012\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0013\"\u0004\u0018\u00010\u00052'\u0010\u001a\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0017¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010'\u001a\u00020\u00182\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b'\u0010(\"\u0014\u0010*\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010)¨\u0006+"}, m122960d2 = {"Lkotlin/Function0;", "", "effect", "i", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "key1", "Lkotlin/Function1;", "Ln0/d0;", "Ln0/c0;", "Lkotlin/ExtensionFunctionType;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "key2", "b", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "key3", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", C20312i.a.f69511n, "d", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function2;", "Lxv3/o0;", "Lkotlin/coroutines/Continuation;", "block", "g", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "e", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "h", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroidx/compose/runtime/a;", "composer", "k", "(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/a;)Lxv3/o0;", "Ln0/d0;", "InternalDisposableEffectScope", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.g0, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C90423g0 {

    /* renamed from: a */
    @NotNull
    public static final C53423d0 f214154a = new C53423d0();

    /* renamed from: a */
    public static final void m167421a(Object obj, Object obj2, Object obj3, @NotNull Function1<? super C53423d0, ? extends InterfaceC53418c0> function1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1239538271, i14, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:236)");
        }
        boolean zMo12268t = interfaceC3048a.mo12268t(obj) | interfaceC3048a.mo12268t(obj2) | interfaceC3048a.mo12268t(obj3);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C53413b0(function1);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }

    /* renamed from: b */
    public static final void m167422b(Object obj, Object obj2, @NotNull Function1<? super C53423d0, ? extends InterfaceC53418c0> function1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1429097729, i14, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:195)");
        }
        boolean zMo12268t = interfaceC3048a.mo12268t(obj) | interfaceC3048a.mo12268t(obj2);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C53413b0(function1);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }

    /* renamed from: c */
    public static final void m167423c(Object obj, @NotNull Function1<? super C53423d0, ? extends InterfaceC53418c0> function1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1371986847, i14, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:155)");
        }
        boolean zMo12268t = interfaceC3048a.mo12268t(obj);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C53413b0(function1);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }

    /* renamed from: d */
    public static final void m167424d(@NotNull Object[] objArr, @NotNull Function1<? super C53423d0, ? extends InterfaceC53418c0> function1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1307627122, i14, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:276)");
        }
        boolean zMo12268t = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zMo12268t |= interfaceC3048a.mo12268t(obj);
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            interfaceC3048a.mo12187I(new C53413b0(function1));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }

    /* renamed from: e */
    public static final void m167425e(Object obj, Object obj2, Object obj3, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-54093371, i14, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:384)");
        }
        CoroutineContext coroutineContextMo12185H = interfaceC3048a.mo12185H();
        boolean zMo12268t = interfaceC3048a.mo12268t(obj) | interfaceC3048a.mo12268t(obj2) | interfaceC3048a.mo12268t(obj3);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C53491s0(coroutineContextMo12185H, function2);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }

    /* renamed from: f */
    public static final void m167426f(Object obj, Object obj2, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(590241125, i14, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:360)");
        }
        CoroutineContext coroutineContextMo12185H = interfaceC3048a.mo12185H();
        boolean zMo12268t = interfaceC3048a.mo12268t(obj) | interfaceC3048a.mo12268t(obj2);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C53491s0(coroutineContextMo12185H, function2);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }

    /* renamed from: g */
    public static final void m167427g(Object obj, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1179185413, i14, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:337)");
        }
        CoroutineContext coroutineContextMo12185H = interfaceC3048a.mo12185H();
        boolean zMo12268t = interfaceC3048a.mo12268t(obj);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C53491s0(coroutineContextMo12185H, function2);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }

    /* renamed from: h */
    public static final void m167428h(@NotNull Object[] objArr, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-139560008, i14, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:410)");
        }
        CoroutineContext coroutineContextMo12185H = interfaceC3048a.mo12185H();
        boolean zMo12268t = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zMo12268t |= interfaceC3048a.mo12268t(obj);
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            interfaceC3048a.mo12187I(new C53491s0(coroutineContextMo12185H, function2));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }

    /* renamed from: i */
    public static final void m167429i(@NotNull Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1288466761, i14, -1, "androidx.compose.runtime.SideEffect (Effects.kt:48)");
        }
        interfaceC3048a.mo12247m(function0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }

    @PublishedApi
    @NotNull
    /* renamed from: k */
    public static final InterfaceC84103o0 m167431k(@NotNull CoroutineContext coroutineContext, @NotNull InterfaceC3048a interfaceC3048a) {
        InterfaceC84046b2.Companion companion = InterfaceC84046b2.INSTANCE;
        if (coroutineContext.get(companion) == null) {
            CoroutineContext coroutineContextMo12185H = interfaceC3048a.mo12185H();
            return C84107p0.m264714a(coroutineContextMo12185H.plus(C84056d2.m264464a((InterfaceC84046b2) coroutineContextMo12185H.get(companion))).plus(coroutineContext));
        }
        InterfaceC84039a0 interfaceC84039a0M264499b = C84061e2.m264499b(null, 1, null);
        interfaceC84039a0M264499b.mo264416b(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"));
        return C84107p0.m264714a(interfaceC84039a0M264499b);
    }
}

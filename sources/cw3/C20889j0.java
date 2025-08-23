package cw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84141x2;

/* compiled from: ThreadContext.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"*\u0010\u0014\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"2\u0010\u0017\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013\"&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00180\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013¨\u0006\u001b"}, m122960d2 = {"Lkotlin/coroutines/CoroutineContext;", "context", "", "g", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/Object;", "countOrElement", "i", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;", "oldState", "", PhoneLaunchActivity.TAG, "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "Lcw3/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcw3/c0;", "NO_THREAD_ELEMENTS", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext$Element;", "b", "Lkotlin/jvm/functions/Function2;", "countAll", "Lxv3/x2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "findOne", "Lcw3/n0;", "d", "updateState", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cw3.j0 */
/* loaded from: classes11.dex */
public final class C20889j0 {

    /* renamed from: a */
    @JvmField
    @NotNull
    public static final C20875c0 f71964a = new C20875c0("NO_THREAD_ELEMENTS");

    /* renamed from: b */
    @NotNull
    public static final Function2<Object, CoroutineContext.Element, Object> f71965b = new Function2() { // from class: cw3.g0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C20889j0.m61094d(obj, (CoroutineContext.Element) obj2);
        }
    };

    /* renamed from: c */
    @NotNull
    public static final Function2<InterfaceC84141x2<?>, CoroutineContext.Element, InterfaceC84141x2<?>> f71966c = new Function2() { // from class: cw3.h0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C20889j0.m61095e((InterfaceC84141x2) obj, (CoroutineContext.Element) obj2);
        }
    };

    /* renamed from: d */
    @NotNull
    public static final Function2<C20897n0, CoroutineContext.Element, C20897n0> f71967d = new Function2() { // from class: cw3.i0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C20889j0.m61098h((C20897n0) obj, (CoroutineContext.Element) obj2);
        }
    };

    /* renamed from: d */
    public static final Object m61094d(Object obj, CoroutineContext.Element element) {
        if (!(element instanceof InterfaceC84141x2)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
    }

    /* renamed from: e */
    public static final InterfaceC84141x2<?> m61095e(InterfaceC84141x2<?> interfaceC84141x2, CoroutineContext.Element element) {
        if (interfaceC84141x2 != null) {
            return interfaceC84141x2;
        }
        if (element instanceof InterfaceC84141x2) {
            return (InterfaceC84141x2) element;
        }
        return null;
    }

    /* renamed from: f */
    public static final void m61096f(@NotNull CoroutineContext coroutineContext, Object obj) {
        if (obj == f71964a) {
            return;
        }
        if (obj instanceof C20897n0) {
            ((C20897n0) obj).m61137b(coroutineContext);
            return;
        }
        Object objFold = coroutineContext.fold(null, f71966c);
        Intrinsics.m123813h(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((InterfaceC84141x2) objFold).m264758z(coroutineContext, obj);
    }

    @NotNull
    /* renamed from: g */
    public static final Object m61097g(@NotNull CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, f71965b);
        Intrinsics.m123812g(objFold);
        return objFold;
    }

    /* renamed from: h */
    public static final C20897n0 m61098h(C20897n0 c20897n0, CoroutineContext.Element element) {
        if (element instanceof InterfaceC84141x2) {
            InterfaceC84141x2<?> interfaceC84141x2 = (InterfaceC84141x2) element;
            c20897n0.m61136a(interfaceC84141x2, interfaceC84141x2.m264757o0(c20897n0.context));
        }
        return c20897n0;
    }

    /* renamed from: i */
    public static final Object m61099i(@NotNull CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = m61097g(coroutineContext);
        }
        if (obj == 0) {
            return f71964a;
        }
        if (obj instanceof Integer) {
            return coroutineContext.fold(new C20897n0(coroutineContext, ((Number) obj).intValue()), f71967d);
        }
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((InterfaceC84141x2) obj).m264757o0(coroutineContext);
    }
}

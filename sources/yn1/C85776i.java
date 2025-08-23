package yn1;

import java.util.Iterator;
import java.util.List;
import jm1.C37238i1;
import jm1.C37262p;
import jm1.C37276t1;
import jm1.C37281v0;
import jm1.C37282v1;
import jm1.C37293z0;
import jm1.EnumC37216d;
import jm1.NewMessageModuleData;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.UISignalPayloadSharedInput;
import md0.kq4;
import md0.m82;
import org.jetbrains.annotations.NotNull;
import p740xh.CheckoutSubscriptions;
import p740xh.NewMessageModuleData;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: SignalHandling.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aG\u0010\f\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007H\u0000¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"", "Lxh/j0$b;", "checkoutSubscriptions", "Lvj0/d;", "signalProvider", "Lxv3/o0;", "scope", "Lkotlin/Function2;", "Lmd0/fr4;", "", "", "fetchMessageModuleData", "n", "(Ljava/util/List;Lvj0/d;Lxv3/o0;Lkotlin/jvm/functions/Function2;)V", "isErrorBanner", "Lkotlin/Function0;", "shouldHideMessageBanner", "shouldShowFallback", "Lmd0/m82;", "mmLocation", "h", "(Lvj0/d;Lxv3/o0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lmd0/m82;)V", "", "moduleName", "g", "(Ljava/lang/String;Lmd0/m82;)Z", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yn1.i */
/* loaded from: classes18.dex */
public final class C85776i {

    /* compiled from: SignalHandling.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yn1.i$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f353783a;

        static {
            int[] iArr = new int[kq4.values().length];
            try {
                iArr[kq4.f194504i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kq4.f194503h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[kq4.f194502g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[kq4.f194505j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f353783a = iArr;
        }
    }

    /* renamed from: g */
    public static final boolean m269320g(@NotNull String moduleName, @NotNull m82 mmLocation) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(mmLocation, "mmLocation");
        if (Intrinsics.m123810e(moduleName, "coupon_module") && mmLocation == m82.f195601v) {
            return true;
        }
        if (Intrinsics.m123810e(moduleName, "gift_card_module") && mmLocation == m82.f195605z) {
            return true;
        }
        return Intrinsics.m123810e(moduleName, "payment") && mmLocation == m82.f195602w;
    }

    /* renamed from: h */
    public static final void m269321h(@NotNull InterfaceC77835d signalProvider, @NotNull InterfaceC84103o0 scope, final boolean z14, @NotNull final Function0<Unit> shouldHideMessageBanner, @NotNull final Function0<Unit> shouldShowFallback, @NotNull final m82 mmLocation) {
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(shouldHideMessageBanner, "shouldHideMessageBanner");
        Intrinsics.checkNotNullParameter(shouldShowFallback, "shouldShowFallback");
        Intrinsics.checkNotNullParameter(mmLocation, "mmLocation");
        Function1 function1 = new Function1() { // from class: yn1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85776i.m269322i(z14, shouldHideMessageBanner, (C37293z0) obj);
            }
        };
        signalProvider.subscribe(Reflection.m123839c(C37293z0.class), scope, C84060e1.m264496c(), null, function1);
        Function1 function12 = new Function1() { // from class: yn1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85776i.m269323j(mmLocation, shouldHideMessageBanner, (C37262p) obj);
            }
        };
        signalProvider.subscribe(Reflection.m123839c(C37262p.class), scope, C84060e1.m264496c(), null, function12);
        Function1 function13 = new Function1() { // from class: yn1.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85776i.m269324k(mmLocation, shouldShowFallback, (C37281v0) obj);
            }
        };
        signalProvider.subscribe(Reflection.m123839c(C37281v0.class), scope, C84060e1.m264496c(), null, function13);
        Function1 function14 = new Function1() { // from class: yn1.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85776i.m269325l(z14, shouldHideMessageBanner, (C37276t1) obj);
            }
        };
        signalProvider.subscribe(Reflection.m123839c(C37276t1.class), scope, C84060e1.m264496c(), null, function14);
        Function1 function15 = new Function1() { // from class: yn1.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85776i.m269326m(mmLocation, shouldHideMessageBanner, (C37238i1) obj);
            }
        };
        signalProvider.subscribe(Reflection.m123839c(C37238i1.class), scope, C84060e1.m264496c(), null, function15);
    }

    /* renamed from: i */
    public static final Unit m269322i(boolean z14, Function0 function0, C37293z0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getModuleName(), "checkout") && z14) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m269323j(m82 m82Var, Function0 function0, C37262p signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getModuleName(), "payment") && m82Var == m82.f195602w) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m269324k(m82 m82Var, Function0 function0, C37281v0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (m269320g(signal.getModuleName(), m82Var)) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m269325l(boolean z14, Function0 function0, C37276t1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal.getPayload().getSignal() == EnumC37216d.f143037w && z14) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m269326m(m82 m82Var, Function0 function0, C37238i1 signal) {
        NewMessageModuleData payload;
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (((Intrinsics.m123810e(signal.getModuleName(), "gift_card_module") && m82Var == m82.f195605z) || (Intrinsics.m123810e(signal.getModuleName(), "coupon_module") && m82Var == m82.f195601v)) && (payload = signal.getPayload()) != null && payload.getHideBanner()) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m269327n(@NotNull final List<NewMessageModuleData.CheckoutSubscription> checkoutSubscriptions, @NotNull InterfaceC77835d signalProvider, @NotNull InterfaceC84103o0 scope, @NotNull final Function2<? super UISignalPayloadSharedInput, ? super Boolean, Unit> fetchMessageModuleData) {
        Intrinsics.checkNotNullParameter(checkoutSubscriptions, "checkoutSubscriptions");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(fetchMessageModuleData, "fetchMessageModuleData");
        Function1 function1 = new Function1() { // from class: yn1.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85776i.m269328o(checkoutSubscriptions, fetchMessageModuleData, (C37282v1) obj);
            }
        };
        signalProvider.subscribe(Reflection.m123839c(C37282v1.class), scope, C84060e1.m264496c(), null, function1);
    }

    /* renamed from: o */
    public static final Unit m269328o(List list, Function2 function2, C37282v1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NewMessageModuleData.CheckoutSubscription checkoutSubscription = (NewMessageModuleData.CheckoutSubscription) it.next();
            if (Intrinsics.m123810e(signal.getTopic(), checkoutSubscription.getCheckoutSubscriptions().getSignalUrn())) {
                Iterator<T> it4 = checkoutSubscription.getCheckoutSubscriptions().m261797a().iterator();
                while (it4.hasNext()) {
                    int i14 = a.f353783a[((CheckoutSubscriptions.ActionPayload) it4.next()).getName().ordinal()];
                    if (i14 == 1) {
                        function2.invoke(signal.getPayload(), Boolean.TRUE);
                    } else if (i14 != 2 && i14 != 3 && i14 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }
        return Unit.f159932a;
    }
}

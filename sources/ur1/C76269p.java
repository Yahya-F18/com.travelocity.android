package ur1;

import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import db3.C21585p;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p662v4.C77249d;
import sc3.C68245c;
import sc3.EGDSLayoutContext;
import xv3.InterfaceC84103o0;

/* compiled from: ComposableUtils.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0012\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0014²\u0006\f\u0010\u0013\u001a\u00020\t8\nX\u008a\u0084\u0002"}, m122960d2 = {"", Element.JSON_PROPERTY_KEY, "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lkotlin/Function0;", "", "onItemViewed", "q", "(Ljava/lang/Object;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "shouldBeSeen", C20312i.a.f69511n, "i", "(ZLjava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "j", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/runtime/a;I)Z", "u", "isItemWithKeyInView", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ur1.p */
/* loaded from: classes18.dex */
public final class C76269p {

    /* compiled from: ComposableUtils.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.common.ComposableUtilsKt$ComponentImpression$2$1", m123675f = "ComposableUtils.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ur1.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f309413d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f309414e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f309414e = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f309414e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f309413d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f309414e.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ComposableUtils.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.common.ComposableUtilsKt$ComponentImpression$5$1", m123675f = "ComposableUtils.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ur1.p$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f309415d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f309416e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f309416e = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f309416e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f309415d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f309416e.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ur1/p$c", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ur1.p$c */
    public static final class c implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC4149x f309417a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f309418b;

        public c(InterfaceC4149x interfaceC4149x, InterfaceC4139u interfaceC4139u) {
            this.f309417a = interfaceC4149x;
            this.f309418b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f309417a.getLifecycle().mo18746d(this.f309418b);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ur1/p$d", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ur1.p$d */
    public static final class d implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC4149x f309419a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f309420b;

        public d(InterfaceC4149x interfaceC4149x, InterfaceC4139u interfaceC4139u) {
            this.f309419a = interfaceC4149x;
            this.f309420b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f309419a.getLifecycle().mo18746d(this.f309420b);
        }
    }

    /* compiled from: ComposableUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ur1.p$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f309421a;

        static {
            int[] iArr = new int[AbstractC4126q.a.values().length];
            try {
                iArr[AbstractC4126q.a.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC4126q.a.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f309421a = iArr;
        }
    }

    /* renamed from: i */
    public static final void m238935i(boolean z14, @NotNull final Object keys, @NotNull final Function0<Unit> onItemViewed, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(onItemViewed, "onItemViewed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1794925654);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(keys) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onItemViewed) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = true;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1794925654, i16, -1, "com.eg.shareduicomponents.communicationcenter.common.ComponentImpression (ComposableUtils.kt:37)");
            }
            final InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(C77249d.m242502a());
            interfaceC3048aMo12172C.mo12271u(-492249176);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-492246335);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC4149x);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ur1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76269p.m238941o(interfaceC4149x, interfaceC53449i1, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(interfaceC4149x, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue() && z14) {
                interfaceC3048aMo12172C.mo12271u(-492226785);
                boolean z15 = (i16 & 896) == 256;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new a(onItemViewed, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(keys, (Function2) objMo12199O3, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final boolean z16 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ur1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76269p.m238937k(z16, keys, onItemViewed, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final void m238936j(final boolean z14, @NotNull final Function0<Unit> onItemViewed, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(onItemViewed, "onItemViewed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1367341686);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onItemViewed) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = true;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1367341686, i16, -1, "com.eg.shareduicomponents.communicationcenter.common.ComponentImpression (ComposableUtils.kt:69)");
            }
            final InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(C77249d.m242502a());
            interfaceC3048aMo12172C.mo12271u(-492219832);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-492216991);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC4149x);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ur1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76269p.m238938l(interfaceC4149x, interfaceC53449i1, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(interfaceC4149x, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue() && z14) {
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(-492197441);
                boolean z15 = (i16 & 112) == 32;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new b(onItemViewed, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ur1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76269p.m238940n(z14, onItemViewed, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m238937k(boolean z14, Object obj, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m238935i(z14, obj, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final InterfaceC53418c0 m238938l(InterfaceC4149x interfaceC4149x, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: ur1.j
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                C76269p.m238939m(interfaceC53449i1, interfaceC4149x2, aVar);
            }
        };
        interfaceC4149x.getLifecycle().mo18743a(interfaceC4139u);
        return new c(interfaceC4149x, interfaceC4139u);
    }

    /* renamed from: m */
    public static final void m238939m(InterfaceC53449i1 interfaceC53449i1, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i14 = e.f309421a[event.ordinal()];
        if (i14 == 1) {
            interfaceC53449i1.setValue(Boolean.TRUE);
        } else {
            if (i14 != 2) {
                return;
            }
            interfaceC53449i1.setValue(Boolean.FALSE);
        }
    }

    /* renamed from: n */
    public static final Unit m238940n(boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m238936j(z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final InterfaceC53418c0 m238941o(InterfaceC4149x interfaceC4149x, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: ur1.o
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                C76269p.m238942p(interfaceC53449i1, interfaceC4149x2, aVar);
            }
        };
        interfaceC4149x.getLifecycle().mo18743a(interfaceC4139u);
        return new d(interfaceC4149x, interfaceC4139u);
    }

    /* renamed from: p */
    public static final void m238942p(InterfaceC53449i1 interfaceC53449i1, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i14 = e.f309421a[event.ordinal()];
        if (i14 == 1) {
            interfaceC53449i1.setValue(Boolean.TRUE);
        } else {
            if (i14 != 2) {
                return;
            }
            interfaceC53449i1.setValue(Boolean.FALSE);
        }
    }

    /* renamed from: q */
    public static final void m238943q(@NotNull final Object key, @NotNull final LazyListState lazyListState, @NotNull final Function0<Unit> onItemViewed, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        Intrinsics.checkNotNullParameter(onItemViewed, "onItemViewed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2093818701);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(key) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lazyListState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onItemViewed) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2093818701, i15, -1, "com.eg.shareduicomponents.communicationcenter.common.ItemImpression (ComposableUtils.kt:18)");
            }
            interfaceC3048aMo12172C.mo12271u(1427348157);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: ur1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C76269p.m238944r(lazyListState, key));
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m238936j(m238945s((InterfaceC53426d3) objMo12199O), onItemViewed, interfaceC3048aMo12172C, (i15 >> 3) & 112, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ur1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76269p.m238946t(key, lazyListState, onItemViewed, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final boolean m238944r(LazyListState lazyListState, Object obj) {
        List<InterfaceC2135l> listMo7673h = lazyListState.m7718t().mo7673h();
        if ((listMo7673h instanceof Collection) && listMo7673h.isEmpty()) {
            return false;
        }
        Iterator<T> it = listMo7673h.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(((InterfaceC2135l) it.next()).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s */
    public static final boolean m238945s(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: t */
    public static final Unit m238946t(Object obj, LazyListState lazyListState, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m238943q(obj, lazyListState, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final boolean m238947u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1862612514);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1862612514, i14, -1, "com.eg.shareduicomponents.communicationcenter.common.isExpandedView (ComposableUtils.kt:107)");
        }
        boolean zM214131a = C68245c.m214131a((EGDSLayoutContext) interfaceC3048a.mo12231e(C21585p.m63424e()), interfaceC3048a, EGDSLayoutContext.f273111c);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM214131a;
    }

    /* renamed from: v */
    public static final boolean m238948v(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1601539466);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1601539466, i14, -1, "com.eg.shareduicomponents.communicationcenter.common.isTablet (ComposableUtils.kt:101)");
        }
        EGDSLayoutContext eGDSLayoutContext = (EGDSLayoutContext) interfaceC3048a.mo12231e(C21585p.m63424e());
        int i15 = EGDSLayoutContext.f273111c;
        boolean z14 = C68245c.m214132b(eGDSLayoutContext, interfaceC3048a, i15) || C68245c.m214131a(eGDSLayoutContext, interfaceC3048a, i15);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }
}

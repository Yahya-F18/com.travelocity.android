package ka3;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import ec3.InterfaceC24583d;
import ik3.PagerState;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: InitialAutoScroll.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/foundation/ScrollState;", "monthSequenceScrollState", "Lik3/f;", "pagerState", "Lec3/d;", "selectionState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/ScrollState;Lik3/f;Lec3/d;Landroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ka3.d */
/* loaded from: classes7.dex */
public final class C39019d {

    /* compiled from: InitialAutoScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ka3.d$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ScrollState f151290d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f151291e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f151292f;

        /* renamed from: g */
        public final /* synthetic */ int f151293g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ScrollState scrollState, PagerState pagerState, InterfaceC24583d interfaceC24583d, int i14) {
            super(2);
            this.f151290d = scrollState;
            this.f151291e = pagerState;
            this.f151292f = interfaceC24583d;
            this.f151293g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C39019d.m116557a(this.f151290d, this.f151291e, this.f151292f, interfaceC3048a, C53512x1.m167679a(this.f151293g | 1));
        }
    }

    /* compiled from: InitialAutoScroll.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.calendarNavigation.flexCalendar.InitialAutoScrollKt$InitialAutoScroll$2", m123675f = "InitialAutoScroll.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ka3.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f151294d;

        /* renamed from: e */
        public final /* synthetic */ List<LocalDate> f151295e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f151296f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f151297g;

        /* renamed from: h */
        public final /* synthetic */ int f151298h;

        /* renamed from: i */
        public final /* synthetic */ PagerState f151299i;

        /* compiled from: InitialAutoScroll.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.calendarNavigation.flexCalendar.InitialAutoScrollKt$InitialAutoScroll$2$1", m123675f = "InitialAutoScroll.kt", m123676l = {32, PendingPointsDialogFragment.HOTEL_DAYS}, m123677m = "invokeSuspend")
        /* renamed from: ka3.d$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f151300d;

            /* renamed from: e */
            public final /* synthetic */ LocalDate f151301e;

            /* renamed from: f */
            public final /* synthetic */ ScrollState f151302f;

            /* renamed from: g */
            public final /* synthetic */ int f151303g;

            /* renamed from: h */
            public final /* synthetic */ PagerState f151304h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LocalDate localDate, ScrollState scrollState, int i14, PagerState pagerState, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f151301e = localDate;
                this.f151302f = scrollState;
                this.f151303g = i14;
                this.f151304h = pagerState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f151301e, this.f151302f, this.f151303g, this.f151304h, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
            
                if (ik3.PagerState.m104306e(r3, r4, 0.0f, r6, 2, null) == r0) goto L20;
             */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r10.f151300d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r11)
                    goto L53
                L12:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L1a:
                    kotlin.ResultKt.m122984b(r11)
                    goto L40
                L1e:
                    kotlin.ResultKt.m122984b(r11)
                    java.time.LocalDate r11 = r10.f151301e
                    int r11 = r11.getDayOfMonth()
                    r1 = 14
                    if (r11 <= r1) goto L40
                    androidx.compose.foundation.ScrollState r4 = r10.f151302f
                    int r11 = r4.m6677i()
                    float r5 = (float) r11
                    r10.f151300d = r3
                    r6 = 0
                    r8 = 2
                    r9 = 0
                    r7 = r10
                    java.lang.Object r10 = androidx.compose.foundation.gestures.C1914g0.m6875b(r4, r5, r6, r7, r8, r9)
                    r6 = r7
                    if (r10 != r0) goto L41
                    goto L52
                L40:
                    r6 = r10
                L41:
                    int r4 = r6.f151303g
                    if (r4 <= 0) goto L53
                    ik3.f r3 = r6.f151304h
                    r6.f151300d = r2
                    r5 = 0
                    r7 = 2
                    r8 = 0
                    java.lang.Object r10 = ik3.PagerState.m104306e(r3, r4, r5, r6, r7, r8)
                    if (r10 != r0) goto L53
                L52:
                    return r0
                L53:
                    kotlin.Unit r10 = kotlin.Unit.f159932a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: ka3.C39019d.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<LocalDate> list, InterfaceC84103o0 interfaceC84103o0, ScrollState scrollState, int i14, PagerState pagerState, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f151295e = list;
            this.f151296f = interfaceC84103o0;
            this.f151297g = scrollState;
            this.f151298h = i14;
            this.f151299i = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f151295e, this.f151296f, this.f151297g, this.f151298h, this.f151299i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f151294d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84086k.m264625d(this.f151296f, null, null, new a((LocalDate) CollectionsKt.m123361v0(this.f151295e), this.f151297g, this.f151298h, this.f151299i, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InitialAutoScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ka3.d$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ScrollState f151305d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f151306e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f151307f;

        /* renamed from: g */
        public final /* synthetic */ int f151308g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ScrollState scrollState, PagerState pagerState, InterfaceC24583d interfaceC24583d, int i14) {
            super(2);
            this.f151305d = scrollState;
            this.f151306e = pagerState;
            this.f151307f = interfaceC24583d;
            this.f151308g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C39019d.m116557a(this.f151305d, this.f151306e, this.f151307f, interfaceC3048a, C53512x1.m167679a(this.f151308g | 1));
        }
    }

    /* renamed from: a */
    public static final void m116557a(@NotNull ScrollState monthSequenceScrollState, @NotNull PagerState pagerState, @NotNull InterfaceC24583d selectionState, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        ScrollState scrollState;
        PagerState pagerState2;
        Intrinsics.checkNotNullParameter(monthSequenceScrollState, "monthSequenceScrollState");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1023840190);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(monthSequenceScrollState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(selectionState) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            scrollState = monthSequenceScrollState;
            pagerState2 = pagerState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1023840190, i15, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.flexCalendar.InitialAutoScroll (InitialAutoScroll.kt:18)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            List<LocalDate> listM72622b = selectionState.getSelection().m72622b();
            if (listM72622b.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new a(monthSequenceScrollState, pagerState, selectionState, i14));
                    return;
                }
                return;
            }
            scrollState = monthSequenceScrollState;
            pagerState2 = pagerState;
            C90423g0.m167427g(Unit.f159932a, new b(listM72622b, coroutineScope, scrollState, Period.between(LocalDate.now(), (LocalDate) CollectionsKt.m123361v0(listM72622b)).getMonths(), pagerState2, null), interfaceC3048aMo12172C, 70);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new c(scrollState, pagerState2, selectionState, i14));
        }
    }
}

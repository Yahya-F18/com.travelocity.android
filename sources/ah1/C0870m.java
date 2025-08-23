package ah1;

import ah1.AbstractC0871n;
import ah1.C0870m;
import androidx.compose.animation.C1802b;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1827n;
import androidx.compose.animation.InterfaceC1804c;
import androidx.compose.animation.InterfaceC1809e;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import kotlin.C53423d0;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: ComposeChoreographyWrapper.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a_\u0010\f\u001a\u00020\n\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001ac\u0010\u0013\u001a\u00020\n\"\b\b\u0000\u0010\u0001*\u00020\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a[\u0010\u0017\u001a\u00020\n\"\b\b\u0000\u0010\u0001*\u00020\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001c²\u0006\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00008\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006 \u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0012\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "T", "Law3/s0;", "Luz2/d;", "componentStateFlow", "Lah1/f;", "choreographyStateFlow", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "content", PhoneLaunchActivity.TAG, "(Law3/s0;Law3/s0;Lah1/d;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "viewState", "choreographyState", "", "hideLoading", "isVisible", "q", "(Luz2/d;Lah1/f;ZLah1/d;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Lah1/n$a;", "contentTransform", "s", "(Luz2/d;Lah1/n$a;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "componentState", "Lxv3/b2;", "job", "choreography_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ah1.m */
/* loaded from: classes14.dex */
public final class C0870m {

    /* compiled from: ComposeChoreographyWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.sharedui.choreography.ComposeChoreographyWrapperKt$ComposeChoreographyWrapper$1$1$1", m123675f = "ComposeChoreographyWrapper.kt", m123676l = {66}, m123677m = "invokeSuspend")
    /* renamed from: ah1.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f4256d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<T>> f4257e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<AbstractC76863d<T>> f4258f;

        /* compiled from: ComposeChoreographyWrapper.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ah1.m$a$a, reason: collision with other inner class name */
        public static final class C89045a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<AbstractC76863d<T>> f4259d;

            public C89045a(InterfaceC53449i1<AbstractC76863d<T>> interfaceC53449i1) {
                this.f4259d = interfaceC53449i1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends T> abstractC76863d, Continuation<? super Unit> continuation) {
                C0870m.m2739m(this.f4259d, abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC76863d<? extends T>> interfaceC53426d3, InterfaceC53449i1<AbstractC76863d<T>> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f4257e = interfaceC53426d3;
            this.f4258f = interfaceC53449i1;
        }

        /* renamed from: n */
        public static final AbstractC76863d m2752n(InterfaceC53426d3 interfaceC53426d3) {
            return C0870m.m2733g(interfaceC53426d3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f4257e, this.f4258f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f4256d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC53426d3<AbstractC76863d<T>> interfaceC53426d3 = this.f4257e;
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: ah1.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C0870m.a.m2752n(interfaceC53426d3);
                    }
                }));
                C89045a c89045a = new C89045a(this.f4258f);
                this.f4256d = 1;
                if (interfaceC5604iM25707t.collect(c89045a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ah1/m$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ah1.m$b */
    public static final class b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53449i1 f4260a;

        public b(InterfaceC53449i1 interfaceC53449i1) {
            this.f4260a = interfaceC53449i1;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            InterfaceC84046b2 interfaceC84046b2M2742p = C0870m.m2742p(this.f4260a);
            if (interfaceC84046b2M2742p != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b2M2742p, null, 1, null);
            }
        }
    }

    /* compiled from: ComposeChoreographyWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ah1.m$c */
    public static final class c implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<T> f4261d;

        /* renamed from: e */
        public final /* synthetic */ Function3<AbstractC76863d<? extends T>, InterfaceC3048a, Integer, Unit> f4262e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<? extends T> abstractC76863d, Function3<? super AbstractC76863d<? extends T>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f4261d = abstractC76863d;
            this.f4262e = function3;
        }

        /* renamed from: a */
        public final void m2754a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(753044244, i14, -1, "com.eg.sharedui.choreography.RenderWithAnimation.<anonymous> (ComposeChoreographyWrapper.kt:148)");
            }
            Object obj = this.f4261d;
            if (obj != null) {
                this.f4262e.invoke(obj, interfaceC3048a, Integer.valueOf(AbstractC76863d.f311893d));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m2754a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ComposeChoreographyWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ah1.m$d */
    public static final class d<T> implements Function4<InterfaceC1804c, AbstractC76863d<? extends T>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<AbstractC76863d<? extends T>, InterfaceC3048a, Integer, Unit> f4263d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function3<? super AbstractC76863d<? extends T>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f4263d = function3;
        }

        /* renamed from: a */
        public final void m2755a(InterfaceC1804c AnimatedContent, AbstractC76863d<? extends T> abstractC76863d, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1232554909, i14, -1, "com.eg.sharedui.choreography.RenderWithAnimation.<anonymous> (ComposeChoreographyWrapper.kt:161)");
            }
            if (abstractC76863d != null) {
                this.f4263d.invoke(abstractC76863d, interfaceC3048a, Integer.valueOf(AbstractC76863d.f311893d));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1804c interfaceC1804c, Object obj, InterfaceC3048a interfaceC3048a, Integer num) {
            m2755a(interfaceC1804c, (AbstractC76863d) obj, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01cd  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void m2732f(@org.jetbrains.annotations.NotNull final aw3.InterfaceC5625s0<? extends uz2.AbstractC76863d<? extends T>> r20, @org.jetbrains.annotations.NotNull final aw3.InterfaceC5625s0<? extends ah1.EnumC0863f> r21, ah1.ChoreographyConfig r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super uz2.AbstractC76863d<? extends T>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah1.C0870m.m2732f(aw3.s0, aw3.s0, ah1.d, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final <T> AbstractC76863d<T> m2733g(InterfaceC53426d3<? extends AbstractC76863d<? extends T>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: h */
    public static final EnumC0863f m2734h(InterfaceC53426d3<? extends EnumC0863f> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: i */
    public static final void m2735i(InterfaceC53449i1<InterfaceC84046b2> interfaceC53449i1, InterfaceC84046b2 interfaceC84046b2) {
        interfaceC53449i1.setValue(interfaceC84046b2);
    }

    /* renamed from: j */
    public static final InterfaceC53418c0 m2736j(InterfaceC84103o0 interfaceC84103o0, InterfaceC53426d3 interfaceC53426d3, InterfaceC53449i1 interfaceC53449i1, InterfaceC53426d3 interfaceC53426d32, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        if (m2734h(interfaceC53426d3) == EnumC0863f.f4226e) {
            m2741o(interfaceC53449i1, true);
            m2735i(interfaceC53449i13, C84086k.m264625d(interfaceC84103o0, null, null, new a(interfaceC53426d32, interfaceC53449i12, null), 3, null));
        } else {
            m2741o(interfaceC53449i1, false);
            InterfaceC84046b2 interfaceC84046b2M2742p = m2742p(interfaceC53449i13);
            if (interfaceC84046b2M2742p != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b2M2742p, null, 1, null);
            }
        }
        return new b(interfaceC53449i13);
    }

    /* renamed from: k */
    public static final Unit m2737k(InterfaceC5625s0 interfaceC5625s0, InterfaceC5625s0 interfaceC5625s02, ChoreographyConfig choreographyConfig, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2732f(interfaceC5625s0, interfaceC5625s02, choreographyConfig, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final <T> AbstractC76863d<T> m2738l(InterfaceC53449i1<AbstractC76863d<T>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public static final <T> void m2739m(InterfaceC53449i1<AbstractC76863d<T>> interfaceC53449i1, AbstractC76863d<? extends T> abstractC76863d) {
        interfaceC53449i1.setValue(abstractC76863d);
    }

    /* renamed from: n */
    public static final boolean m2740n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: o */
    public static final void m2741o(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: p */
    public static final InterfaceC84046b2 m2742p(InterfaceC53449i1<InterfaceC84046b2> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q */
    public static final <T> void m2743q(final AbstractC76863d<? extends T> abstractC76863d, final EnumC0863f enumC0863f, boolean z14, final ChoreographyConfig choreographyConfig, boolean z15, Function3<? super AbstractC76863d<? extends T>, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z16;
        Function3<? super AbstractC76863d<? extends T>, ? super InterfaceC3048a, ? super Integer, Unit> function32;
        final boolean z17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-167289654);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC0863f) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(choreographyConfig) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z16 = z14;
            function32 = function3;
            z17 = z15;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-167289654, i15, -1, "com.eg.sharedui.choreography.RenderContent (ComposeChoreographyWrapper.kt:108)");
            }
            if ((z14 || !(abstractC76863d instanceof AbstractC76863d.Loading)) && enumC0863f != EnumC0863f.f4226e) {
                z16 = z14;
                function32 = function3;
                z17 = z15;
                if (z16) {
                    interfaceC3048aMo12172C.mo12271u(810420698);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(810375531);
                    function32.invoke(new AbstractC76863d.Loading(null, null, 2, null), interfaceC3048aMo12172C, Integer.valueOf(AbstractC76863d.Loading.f311903g | ((i15 >> 12) & 112)));
                    interfaceC3048aMo12172C.mo12262r();
                }
            } else {
                interfaceC3048aMo12172C.mo12271u(995947141);
                AbstractC0871n abstractC0871nM2764g = C0874q.m2764g(choreographyConfig.getContentAnimation());
                if (abstractC0871nM2764g instanceof AbstractC0871n.Animate) {
                    interfaceC3048aMo12172C.mo12271u(995951610);
                    AbstractC0871n.Animate animate = (AbstractC0871n.Animate) abstractC0871nM2764g;
                    int i16 = AbstractC76863d.f311893d | (i15 & 14) | (i15 & 896);
                    int i17 = i15 >> 3;
                    z16 = z14;
                    function32 = function3;
                    m2745s(abstractC76863d, animate, z16, z15, function32, interfaceC3048aMo12172C, i16 | (i17 & 7168) | (i17 & 57344));
                    z17 = z15;
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    z16 = z14;
                    function32 = function3;
                    z17 = z15;
                    if (!(abstractC0871nM2764g instanceof AbstractC0871n.c)) {
                        interfaceC3048aMo12172C.mo12271u(995947445);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(810014567);
                    if (abstractC76863d != null) {
                        function32.invoke(abstractC76863d, interfaceC3048aMo12172C, Integer.valueOf(AbstractC76863d.f311893d | ((i15 >> 12) & 112)));
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final boolean z18 = z16;
            final Function3<? super AbstractC76863d<? extends T>, ? super InterfaceC3048a, ? super Integer, Unit> function33 = function32;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0870m.m2744r(abstractC76863d, enumC0863f, z18, choreographyConfig, z17, function33, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m2744r(AbstractC76863d abstractC76863d, EnumC0863f enumC0863f, boolean z14, ChoreographyConfig choreographyConfig, boolean z15, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m2743q(abstractC76863d, enumC0863f, z14, choreographyConfig, z15, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final <T> void m2745s(final AbstractC76863d<? extends T> abstractC76863d, final AbstractC0871n.Animate animate, final boolean z14, final boolean z15, final Function3<? super AbstractC76863d<? extends T>, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-60359711);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(animate) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-60359711, i15, -1, "com.eg.sharedui.choreography.RenderWithAnimation (ComposeChoreographyWrapper.kt:141)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1530680665);
                C1811f.m6367g(z15, null, animate.getEnterTransition(), animate.getExitTransition(), null, C76975c.m241308e(753044244, true, new c(abstractC76863d, function3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 9) & 14) | 196608, 18);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1530432696);
                interfaceC3048aMo12172C.mo12271u(-1434839356);
                boolean z16 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ah1.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C0870m.m2746t(animate, (InterfaceC1809e) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C1802b.m6341a(abstractC76863d, null, (Function1) objMo12199O, null, "Animation", null, C76975c.m241308e(1232554909, true, new d(function3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1597440 | AbstractC76863d.f311893d | (i15 & 14), 42);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0870m.m2747u(abstractC76863d, animate, z14, z15, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final C1827n m2746t(AbstractC0871n.Animate animate, InterfaceC1809e AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return new C1827n(animate.getEnterTransition(), animate.getExitTransition(), 0.0f, null, 12, null);
    }

    /* renamed from: u */
    public static final Unit m2747u(AbstractC76863d abstractC76863d, AbstractC0871n.Animate animate, boolean z14, boolean z15, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m2745s(abstractC76863d, animate, z14, z15, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

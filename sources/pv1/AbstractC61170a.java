package pv1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.Event;
import cu1.InterfaceC20688b;
import dt1.EnumC23119b;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pu1.InterfaceC61003c;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: OKCCApplicationPrefillViewModel.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b!\u0018\u0000 .2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJe\u0010\u0015\u001a\u00020\u00062V\u0010\u0014\u001a,\u0012(\b\u0001\u0012$\u0012\u0004\u0012\u00020\u0010\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00110\u000f0\u000e\"$\u0012\u0004\u0012\u00020\u0010\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00110\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\bJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0004¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010%¨\u00060"}, m122960d2 = {"Lpv1/a;", "Landroidx/lifecycle/d1;", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "", "u3", "()V", "Ldt1/b;", "event", "Lcom/eg/clickstream/Event;", "q3", "(Ldt1/b;)Lcom/eg/clickstream/Event;", "", "Lkotlin/Pair;", "Lpu1/c;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "eventActions", "r3", "([Lkotlin/Pair;)V", "x3", "(Ldt1/b;)V", "w3", "(Lpu1/c;)V", "v3", "t3", "Lcu1/b;", "navigationEvent", "s3", "(Lcu1/b;)V", "d", "Ltz2/v;", "Law3/d0;", "e", "Law3/d0;", "_navigationEvent", "Law3/i0;", PhoneLaunchActivity.TAG, "Law3/i0;", "getNavigationEvent", "()Law3/i0;", "g", "dataSubmissions", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pv1.a */
/* loaded from: classes18.dex */
public abstract class AbstractC61170a extends AbstractC4086d1 {

    /* renamed from: i */
    public static final int f243306i = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<InterfaceC20688b> _navigationEvent;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<InterfaceC20688b> navigationEvent;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<InterfaceC61003c> dataSubmissions;

    /* compiled from: OKCCApplicationPrefillViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.prefill.OKCCApplicationPrefillViewModel$handleClicksWithDebounce$1$1", m123675f = "OKCCApplicationPrefillViewModel.kt", m123676l = {43}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: pv1.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f243311d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC61003c f243313f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Continuation<? super Unit>, Object> f243314g;

        /* compiled from: OKCCApplicationPrefillViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pv1.a$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<Continuation<? super Unit>, Object> f243315d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
                this.f243315d = function1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC61003c interfaceC61003c, Continuation<? super Unit> continuation) {
                Object objInvoke = this.f243315d.invoke(continuation);
                return objInvoke == C23268a.m68194g() ? objInvoke : Unit.f159932a;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: pv1.a$b$b, reason: collision with other inner class name */
        public static final class C90049b implements InterfaceC5604i<InterfaceC61003c> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f243316d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC61003c f243317e;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: pv1.a$b$b$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f243318d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC61003c f243319e;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.prefill.OKCCApplicationPrefillViewModel$handleClicksWithDebounce$1$1$invokeSuspend$$inlined$filter$1$2", m123675f = "OKCCApplicationPrefillViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: pv1.a$b$b$a$a, reason: collision with other inner class name */
                public static final class C90050a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f243320d;

                    /* renamed from: e */
                    public int f243321e;

                    public C90050a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f243320d = obj;
                        this.f243321e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j, InterfaceC61003c interfaceC61003c) {
                    this.f243318d = interfaceC5606j;
                    this.f243319e = interfaceC61003c;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof pv1.AbstractC61170a.b.C90049b.a.C90050a
                        if (r0 == 0) goto L13
                        r0 = r6
                        pv1.a$b$b$a$a r0 = (pv1.AbstractC61170a.b.C90049b.a.C90050a) r0
                        int r1 = r0.f243321e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f243321e = r1
                        goto L18
                    L13:
                        pv1.a$b$b$a$a r0 = new pv1.a$b$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f243320d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f243321e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L4a
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r6 = r4.f243318d
                        r2 = r5
                        pu1.c r2 = (pu1.InterfaceC61003c) r2
                        pu1.c r4 = r4.f243319e
                        boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r4)
                        if (r4 == 0) goto L4a
                        r0.f243321e = r3
                        java.lang.Object r4 = r6.emit(r5, r0)
                        if (r4 != r1) goto L4a
                        return r1
                    L4a:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: pv1.AbstractC61170a.b.C90049b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C90049b(InterfaceC5604i interfaceC5604i, InterfaceC61003c interfaceC61003c) {
                this.f243316d = interfaceC5604i;
                this.f243317e = interfaceC61003c;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super InterfaceC61003c> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f243316d.collect(new a(interfaceC5606j, this.f243317e), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC61003c interfaceC61003c, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f243313f = interfaceC61003c;
            this.f243314g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC61170a.this.new b(this.f243313f, this.f243314g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f243311d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25705r = C5608k.m25705r(new C90049b(AbstractC61170a.this.dataSubmissions, this.f243313f), 500L);
                a aVar = new a(this.f243314g);
                this.f243311d = 1;
                if (interfaceC5604iM25705r.collect(aVar, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OKCCApplicationPrefillViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.prefill.OKCCApplicationPrefillViewModel$navigateToScreen$1", m123675f = "OKCCApplicationPrefillViewModel.kt", m123676l = {72}, m123677m = "invokeSuspend")
    /* renamed from: pv1.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f243323d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC20688b f243325f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC20688b interfaceC20688b, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f243325f = interfaceC20688b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC61170a.this.new c(this.f243325f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f243323d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = AbstractC61170a.this._navigationEvent;
                InterfaceC20688b interfaceC20688b = this.f243325f;
                this.f243323d = 1;
                if (interfaceC5595d0.emit(interfaceC20688b, this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OKCCApplicationPrefillViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.prefill.OKCCApplicationPrefillViewModel$onUserAction$1", m123675f = "OKCCApplicationPrefillViewModel.kt", m123676l = {56}, m123677m = "invokeSuspend")
    /* renamed from: pv1.a$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f243326d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC61003c f243328f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC61003c interfaceC61003c, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f243328f = interfaceC61003c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC61170a.this.new d(this.f243328f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f243326d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = AbstractC61170a.this.dataSubmissions;
                InterfaceC61003c interfaceC61003c = this.f243328f;
                this.f243326d = 1;
                if (interfaceC5595d0.emit(interfaceC61003c, this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AbstractC61170a(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
        InterfaceC5595d0<InterfaceC20688b> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._navigationEvent = interfaceC5595d0M25715b;
        this.navigationEvent = interfaceC5595d0M25715b;
        this.dataSubmissions = C5609k0.m25715b(0, 0, null, 7, null);
    }

    @NotNull
    public final InterfaceC5605i0<InterfaceC20688b> getNavigationEvent() {
        return this.navigationEvent;
    }

    /* renamed from: q3 */
    public abstract Event mo191093q3(@NotNull EnumC23119b event);

    /* renamed from: r3 */
    public final void m191094r3(@NotNull Pair<? extends InterfaceC61003c, ? extends Function1<? super Continuation<? super Unit>, ? extends Object>>... eventActions) {
        Intrinsics.checkNotNullParameter(eventActions, "eventActions");
        for (Pair<? extends InterfaceC61003c, ? extends Function1<? super Continuation<? super Unit>, ? extends Object>> pair : eventActions) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(pair.m122967a(), pair.m122968b(), null), 3, null);
        }
    }

    /* renamed from: s3 */
    public final void m191095s3(@NotNull InterfaceC20688b navigationEvent) {
        Intrinsics.checkNotNullParameter(navigationEvent, "navigationEvent");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(navigationEvent, null), 3, null);
    }

    /* renamed from: t3 */
    public final void m191096t3() {
        m191100x3(EnumC23119b.f80536j);
        mo191097u3();
        m191095s3(InterfaceC20688b.f.f71369a);
    }

    /* renamed from: u3 */
    public abstract void mo191097u3();

    /* renamed from: v3 */
    public final void m191098v3() {
        m191095s3(new InterfaceC20688b.NavigateToApplicationFormScreen(null, 1, null));
    }

    /* renamed from: w3 */
    public final void m191099w3(@NotNull InterfaceC61003c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(event, null), 3, null);
    }

    /* renamed from: x3 */
    public final void m191100x3(@NotNull EnumC23119b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Event eventMo191093q3 = mo191093q3(event);
        if (eventMo191093q3 != null) {
            InterfaceC74590v.a.m234668b(this.tracking, eventMo191093q3, null, 2, null);
        }
    }
}

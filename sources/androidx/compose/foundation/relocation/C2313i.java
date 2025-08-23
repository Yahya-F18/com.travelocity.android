package androidx.compose.foundation.relocation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p501p1.C59269h;
import p501p1.InterfaceC59283l1;
import p501p1.InterfaceC59306w;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: BringIntoViewResponder.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0000\u0018\u0000 %2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001&B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\bR\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096D¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010$\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006'"}, m122960d2 = {"Landroidx/compose/foundation/relocation/i;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/foundation/relocation/a;", "Lp1/w;", "Lp1/l1;", "Landroidx/compose/foundation/relocation/h;", "responder", "<init>", "(Landroidx/compose/foundation/relocation/h;)V", "Landroidx/compose/ui/layout/w;", "coordinates", "", "onPlaced", "(Landroidx/compose/ui/layout/w;)V", "childCoordinates", "Lkotlin/Function0;", "Ld1/i;", "boundsProvider", "L0", "(Landroidx/compose/ui/layout/w;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Landroidx/compose/foundation/relocation/h;", "J1", "()Landroidx/compose/foundation/relocation/h;", "K1", "", "e", "Z", "getShouldAutoInvalidate", "()Z", "shouldAutoInvalidate", PhoneLaunchActivity.TAG, "hasBeenPlaced", "", "B0", "()Ljava/lang/Object;", "traverseKey", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.relocation.i */
/* loaded from: classes.dex */
public final class C2313i extends Modifier.AbstractC3066a implements InterfaceC2305a, InterfaceC59306w, InterfaceC59283l1 {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f11660h = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC2312h responder;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean hasBeenPlaced;

    /* compiled from: BringIntoViewResponder.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Landroidx/compose/foundation/relocation/i$a;", "", "<init>", "()V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.relocation.i$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    /* compiled from: BringIntoViewResponder.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2", m123675f = "BringIntoViewResponder.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.relocation.i$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {

        /* renamed from: d */
        public int f11664d;

        /* renamed from: e */
        public /* synthetic */ Object f11665e;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3348w f11667g;

        /* renamed from: h */
        public final /* synthetic */ Function0<C21063i> f11668h;

        /* renamed from: i */
        public final /* synthetic */ Function0<C21063i> f11669i;

        /* compiled from: BringIntoViewResponder.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1", m123675f = "BringIntoViewResponder.kt", m123676l = {196}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.relocation.i$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f11670d;

            /* renamed from: e */
            public final /* synthetic */ C2313i f11671e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC3348w f11672f;

            /* renamed from: g */
            public final /* synthetic */ Function0<C21063i> f11673g;

            /* compiled from: BringIntoViewResponder.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.foundation.relocation.i$b$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C89108a extends FunctionReferenceImpl implements Function0<C21063i> {

                /* renamed from: d */
                public final /* synthetic */ C2313i f11674d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC3348w f11675e;

                /* renamed from: f */
                public final /* synthetic */ Function0<C21063i> f11676f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89108a(C2313i c2313i, InterfaceC3348w interfaceC3348w, Function0<C21063i> function0) {
                    super(0, Intrinsics.Kotlin.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                    this.f11674d = c2313i;
                    this.f11675e = interfaceC3348w;
                    this.f11676f = function0;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: r, reason: merged with bridge method [inline-methods] */
                public final C21063i invoke() {
                    return C2313i.m8660I1(this.f11674d, this.f11675e, this.f11676f);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2313i c2313i, InterfaceC3348w interfaceC3348w, Function0<C21063i> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f11671e = c2313i;
                this.f11672f = interfaceC3348w;
                this.f11673g = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f11671e, this.f11672f, this.f11673g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f11670d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC2312h responder = this.f11671e.getResponder();
                    C89108a c89108a = new C89108a(this.f11671e, this.f11672f, this.f11673g);
                    this.f11670d = 1;
                    if (responder.mo6918x1(c89108a, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: BringIntoViewResponder.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$2", m123675f = "BringIntoViewResponder.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.relocation.i$b$b, reason: collision with other inner class name */
        public static final class C89109b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f11677d;

            /* renamed from: e */
            public final /* synthetic */ C2313i f11678e;

            /* renamed from: f */
            public final /* synthetic */ Function0<C21063i> f11679f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89109b(C2313i c2313i, Function0<C21063i> function0, Continuation<? super C89109b> continuation) {
                super(2, continuation);
                this.f11678e = c2313i;
                this.f11679f = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89109b(this.f11678e, this.f11679f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                InterfaceC2305a interfaceC2305aM8651c;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f11677d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (this.f11678e.getIsAttached() && (interfaceC2305aM8651c = C2308d.m8651c(this.f11678e)) != null) {
                        InterfaceC3348w interfaceC3348wM185269k = C59269h.m185269k(this.f11678e);
                        Function0<C21063i> function0 = this.f11679f;
                        this.f11677d = 1;
                        if (interfaceC2305aM8651c.mo8645L0(interfaceC3348wM185269k, function0, this) == objM68194g) {
                            return objM68194g;
                        }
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89109b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3348w interfaceC3348w, Function0<C21063i> function0, Function0<C21063i> function02, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f11667g = interfaceC3348w;
            this.f11668h = function0;
            this.f11669i = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = C2313i.this.new b(this.f11667g, this.f11668h, this.f11669i, continuation);
            bVar.f11665e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f11664d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f11665e;
            C84086k.m264625d(interfaceC84103o0, null, null, new a(C2313i.this, this.f11667g, this.f11668h, null), 3, null);
            return C84086k.m264625d(interfaceC84103o0, null, null, new C89109b(C2313i.this, this.f11669i, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BringIntoViewResponder.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/i;", "g", "()Ld1/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.relocation.i$c */
    public static final class c extends Lambda implements Function0<C21063i> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3348w f11681e;

        /* renamed from: f */
        public final /* synthetic */ Function0<C21063i> f11682f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC3348w interfaceC3348w, Function0<C21063i> function0) {
            super(0);
            this.f11681e = interfaceC3348w;
            this.f11682f = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C21063i invoke() {
            C21063i c21063iM8660I1 = C2313i.m8660I1(C2313i.this, this.f11681e, this.f11682f);
            if (c21063iM8660I1 != null) {
                return C2313i.this.getResponder().mo6917o0(c21063iM8660I1);
            }
            return null;
        }
    }

    public C2313i(@NotNull InterfaceC2312h interfaceC2312h) {
        this.responder = interfaceC2312h;
    }

    /* renamed from: I1 */
    public static final C21063i m8660I1(C2313i c2313i, InterfaceC3348w interfaceC3348w, Function0<C21063i> function0) {
        C21063i c21063iInvoke;
        if (!c2313i.getIsAttached() || !c2313i.hasBeenPlaced) {
            return null;
        }
        InterfaceC3348w interfaceC3348wM185269k = C59269h.m185269k(c2313i);
        if (!interfaceC3348w.isAttached()) {
            interfaceC3348w = null;
        }
        if (interfaceC3348w == null || (c21063iInvoke = function0.invoke()) == null) {
            return null;
        }
        return C2310f.m8656c(interfaceC3348wM185269k, interfaceC3348w, c21063iInvoke);
    }

    @Override // p501p1.InterfaceC59283l1
    @NotNull
    /* renamed from: B0 */
    public Object getTraverseKey() {
        return INSTANCE;
    }

    @NotNull
    /* renamed from: J1, reason: from getter */
    public final InterfaceC2312h getResponder() {
        return this.responder;
    }

    /* renamed from: K1 */
    public final void m8662K1(@NotNull InterfaceC2312h interfaceC2312h) {
        this.responder = interfaceC2312h;
    }

    @Override // androidx.compose.foundation.relocation.InterfaceC2305a
    /* renamed from: L0 */
    public Object mo8645L0(@NotNull InterfaceC3348w interfaceC3348w, @NotNull Function0<C21063i> function0, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new b(interfaceC3348w, function0, new c(interfaceC3348w, function0), null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // p501p1.InterfaceC59306w
    public void onPlaced(@NotNull InterfaceC3348w coordinates) {
        this.hasBeenPlaced = true;
    }
}

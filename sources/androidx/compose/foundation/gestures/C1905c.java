package androidx.compose.foundation.gestures;

import androidx.compose.foundation.InterfaceC1870b1;
import androidx.compose.foundation.gestures.AbstractC1929o;
import androidx.compose.p019ui.input.nestedscroll.C3266f;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p396l2.C42776y;
import p396l2.C42777z;
import p396l2.EnumC42771t;
import p501p1.C59269h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AnchoredDraggable.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BK\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010JO\u0010\u001b\u001a\u00020\u00172=\u0010\u001a\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0011H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!H\u0016ø\u0001\u0000¢\u0006\u0004\b#\u0010 J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010%JQ\u0010&\u001a\u00020\u00172\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\u0010J\u0019\u0010(\u001a\u00020!*\u00020'H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u0016\u0010*\u001a\u00020'*\u00020!H\u0002ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u0016\u0010,\u001a\u00020'*\u00020\u001dH\u0002ø\u0001\u0000¢\u0006\u0004\b,\u0010+J\u0016\u0010-\u001a\u00020!*\u00020!H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u0016\u0010/\u001a\u00020\u001d*\u00020\u001dH\u0002ø\u0001\u0000¢\u0006\u0004\b/\u0010.R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u000e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006:"}, m122960d2 = {"Landroidx/compose/foundation/gestures/c;", "T", "Landroidx/compose/foundation/gestures/q;", "Landroidx/compose/foundation/gestures/d;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "enabled", "reverseDirection", "La0/l;", "interactionSource", "Landroidx/compose/foundation/b1;", "overscrollEffect", "startDragImmediately", "<init>", "(Landroidx/compose/foundation/gestures/d;Landroidx/compose/foundation/gestures/c0;ZLjava/lang/Boolean;La0/l;Landroidx/compose/foundation/b1;Z)V", "Lkotlin/Function2;", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/o$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "Q1", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld1/g;", "startedPosition", "U1", "(J)V", "Ll2/y;", "velocity", "V1", "Z1", "()Z", "q2", "", "p2", "(F)J", "n2", "(J)F", "o2", "l2", "(J)J", "m2", "m", "Landroidx/compose/foundation/gestures/c0;", "n", "Ljava/lang/Boolean;", "o", "Landroidx/compose/foundation/b1;", "p", "Z", "k2", "isReverseDirection", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.c */
/* loaded from: classes.dex */
public final class C1905c<T> extends AbstractC1933q {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public EnumC1906c0 orientation;

    /* renamed from: n, reason: from kotlin metadata */
    public Boolean reverseDirection;

    /* renamed from: o, reason: from kotlin metadata */
    public InterfaceC1870b1 overscrollEffect;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean startDragImmediately;

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/gestures/a;", "Landroidx/compose/foundation/gestures/v;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/v;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2", m123675f = "AnchoredDraggable.kt", m123676l = {251}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.c$a */
    public static final class a extends SuspendLambda implements Function3<InterfaceC1899a, InterfaceC1943v<T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9262d;

        /* renamed from: e */
        public /* synthetic */ Object f9263e;

        /* renamed from: f */
        public final /* synthetic */ Function2<Function1<? super AbstractC1929o.b, Unit>, Continuation<? super Unit>, Object> f9264f;

        /* renamed from: g */
        public final /* synthetic */ C1905c<T> f9265g;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Landroidx/compose/foundation/gestures/o$b;", "dragDelta", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/gestures/o$b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.c$a$a, reason: collision with other inner class name */
        public static final class C89072a extends Lambda implements Function1<AbstractC1929o.b, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C1905c<T> f9266d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC1899a f9267e;

            /* compiled from: AnchoredDraggable.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Ld1/g;", "deltaForDrag", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.gestures.c$a$a$a, reason: collision with other inner class name */
            public static final class C89073a extends Lambda implements Function1<C21061g, C21061g> {

                /* renamed from: d */
                public final /* synthetic */ C1905c<T> f9268d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC1899a f9269e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89073a(C1905c<T> c1905c, InterfaceC1899a interfaceC1899a) {
                    super(1);
                    this.f9268d = c1905c;
                    this.f9269e = interfaceC1899a;
                }

                /* renamed from: a */
                public final long m6859a(long j14) {
                    C1905c.m6840e2(this.f9268d);
                    this.f9268d.m6854o2(j14);
                    throw null;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ C21061g invoke(C21061g c21061g) {
                    return C21061g.m61887d(m6859a(c21061g.getPackedValue()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89072a(C1905c<T> c1905c, InterfaceC1899a interfaceC1899a) {
                super(1);
                this.f9266d = c1905c;
                this.f9267e = interfaceC1899a;
            }

            /* renamed from: a */
            public final void m6858a(@NotNull AbstractC1929o.b bVar) {
                if (this.f9266d.overscrollEffect != null) {
                    InterfaceC1870b1 interfaceC1870b1 = this.f9266d.overscrollEffect;
                    Intrinsics.m123812g(interfaceC1870b1);
                    interfaceC1870b1.mo6719c(this.f9266d.m6852m2(bVar.getDelta()), C3266f.INSTANCE.m13870d(), new C89073a(this.f9266d, this.f9267e));
                } else {
                    C1905c.m6840e2(this.f9266d);
                    C1905c<T> c1905c = this.f9266d;
                    c1905c.m6854o2(c1905c.m6852m2(bVar.getDelta()));
                    throw null;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC1929o.b bVar) {
                m6858a(bVar);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super Function1<? super AbstractC1929o.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, C1905c<T> c1905c, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f9264f = function2;
            this.f9265g = c1905c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9262d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1899a interfaceC1899a = (InterfaceC1899a) this.f9263e;
                Function2<Function1<? super AbstractC1929o.b, Unit>, Continuation<? super Unit>, Object> function2 = this.f9264f;
                C89072a c89072a = new C89072a(this.f9265g, interfaceC1899a);
                this.f9262d = 1;
                if (function2.invoke(c89072a, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1899a interfaceC1899a, @NotNull InterfaceC1943v<T> interfaceC1943v, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f9264f, this.f9265g, continuation);
            aVar.f9263e = interfaceC1899a;
            return aVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1", m123675f = "AnchoredDraggable.kt", m123676l = {275, 277}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f9270d;

        /* renamed from: e */
        public int f9271e;

        /* renamed from: f */
        public final /* synthetic */ C1905c<T> f9272f;

        /* renamed from: g */
        public final /* synthetic */ long f9273g;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Ll2/y;", "availableVelocity", "<anonymous>", "(Ll2/y;)Ll2/y;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1", m123675f = "AnchoredDraggable.kt", m123676l = {280}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.gestures.c$b$a */
        public static final class a extends SuspendLambda implements Function2<C42776y, Continuation<? super C42776y>, Object> {

            /* renamed from: d */
            public Object f9274d;

            /* renamed from: e */
            public int f9275e;

            /* renamed from: f */
            public /* synthetic */ long f9276f;

            /* renamed from: g */
            public final /* synthetic */ C1905c<T> f9277g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1905c<T> c1905c, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9277g = c1905c;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f9277g, continuation);
                aVar.f9276f = ((C42776y) obj).getPackedValue();
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(C42776y c42776y, Continuation<? super C42776y> continuation) {
                return m6860m(c42776y.getPackedValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                int i14 = this.f9275e;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1905c c1905c = (C1905c) this.f9274d;
                    ResultKt.m122984b(obj);
                    c1905c.m6855p2(((Number) obj).floatValue());
                    C1905c.m6840e2(this.f9277g);
                    throw null;
                }
                ResultKt.m122984b(obj);
                long j14 = this.f9276f;
                C1905c<T> c1905c2 = this.f9277g;
                C1905c.m6840e2(c1905c2);
                this.f9277g.m6853n2(j14);
                this.f9274d = c1905c2;
                this.f9276f = j14;
                this.f9275e = 1;
                throw null;
            }

            /* renamed from: m */
            public final Object m6860m(long j14, Continuation<? super C42776y> continuation) {
                return ((a) create(C42776y.m134894b(j14), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1905c<T> c1905c, long j14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9272f = c1905c;
            this.f9273g = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f9272f, this.f9273g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9271e;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f9272f.overscrollEffect == null) {
                    C1905c<T> c1905c = this.f9272f;
                    C1905c.m6840e2(c1905c);
                    C1905c<T> c1905c2 = this.f9272f;
                    c1905c2.m6853n2(c1905c2.m6851l2(this.f9273g));
                    this.f9270d = c1905c;
                    this.f9271e = 1;
                    throw null;
                }
                InterfaceC1870b1 interfaceC1870b1 = this.f9272f.overscrollEffect;
                Intrinsics.m123812g(interfaceC1870b1);
                long jM6851l2 = this.f9272f.m6851l2(this.f9273g);
                a aVar = new a(this.f9272f, null);
                this.f9271e = 2;
                if (interfaceC1870b1.mo6720d(jM6851l2, aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else if (i14 == 1) {
                C1905c c1905c3 = (C1905c) this.f9270d;
                ResultKt.m122984b(obj);
                c1905c3.m6855p2(((Number) obj).floatValue());
            } else {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C1905c(@NotNull C1907d<T> c1907d, @NotNull EnumC1906c0 enumC1906c0, boolean z14, Boolean bool, InterfaceC0016l interfaceC0016l, InterfaceC1870b1 interfaceC1870b1, boolean z15) {
        super(C1902b.f9236a, z14, interfaceC0016l, enumC1906c0);
        this.orientation = enumC1906c0;
        this.reverseDirection = bool;
        this.overscrollEffect = interfaceC1870b1;
        this.startDragImmediately = z15;
    }

    /* renamed from: e2 */
    public static final /* synthetic */ C1907d m6840e2(C1905c c1905c) {
        c1905c.getClass();
        return null;
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: Q1 */
    public Object mo6846Q1(@NotNull Function2<? super Function1<? super AbstractC1929o.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM6862a = C1907d.m6862a(null, null, new a(function2, this, null), continuation, 1, null);
        return objM6862a == C23268a.m68194g() ? objM6862a : Unit.f159932a;
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: V1 */
    public void mo6848V1(long velocity) {
        if (getIsAttached()) {
            C84086k.m264625d(getCoroutineScope(), null, null, new b(this, velocity, null), 3, null);
        }
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: Z1, reason: from getter */
    public boolean getStartDragImmediately() {
        return this.startDragImmediately;
    }

    /* renamed from: k2 */
    public final boolean m6850k2() {
        Boolean bool = this.reverseDirection;
        if (bool == null) {
            return C59269h.m185270l(this) == EnumC42771t.Rtl && this.orientation == EnumC1906c0.Horizontal;
        }
        Intrinsics.m123812g(bool);
        return bool.booleanValue();
    }

    /* renamed from: l2 */
    public final long m6851l2(long j14) {
        return C42776y.m134905m(j14, m6850k2() ? -1.0f : 1.0f);
    }

    /* renamed from: m2 */
    public final long m6852m2(long j14) {
        return C21061g.m61902s(j14, m6850k2() ? -1.0f : 1.0f);
    }

    /* renamed from: n2 */
    public final float m6853n2(long j14) {
        return this.orientation == EnumC1906c0.Vertical ? C42776y.m134901i(j14) : C42776y.m134900h(j14);
    }

    /* renamed from: o2 */
    public final float m6854o2(long j14) {
        return this.orientation == EnumC1906c0.Vertical ? C21061g.m61897n(j14) : C21061g.m61896m(j14);
    }

    /* renamed from: p2 */
    public final long m6855p2(float f14) {
        EnumC1906c0 enumC1906c0 = this.orientation;
        float f15 = enumC1906c0 == EnumC1906c0.Horizontal ? f14 : 0.0f;
        if (enumC1906c0 != EnumC1906c0.Vertical) {
            f14 = 0.0f;
        }
        return C42777z.m134909a(f15, f14);
    }

    /* renamed from: q2 */
    public final void m6856q2(@NotNull C1907d<T> state, @NotNull EnumC1906c0 orientation, boolean enabled, Boolean reverseDirection, InterfaceC0016l interactionSource, InterfaceC1870b1 overscrollEffect, boolean startDragImmediately) {
        boolean z14;
        boolean z15 = !Intrinsics.m123810e(null, state);
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z15 = true;
        }
        if (Intrinsics.m123810e(this.reverseDirection, reverseDirection)) {
            z14 = z15;
        } else {
            this.reverseDirection = reverseDirection;
            z14 = true;
        }
        this.startDragImmediately = startDragImmediately;
        this.overscrollEffect = overscrollEffect;
        AbstractC1933q.m7045c2(this, null, enabled, interactionSource, orientation, z14, 1, null);
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: U1 */
    public void mo6847U1(long startedPosition) {
    }
}

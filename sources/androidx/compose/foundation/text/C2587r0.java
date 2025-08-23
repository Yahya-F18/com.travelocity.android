package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.InterfaceC1908d0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53423d0;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0016l;
import p002a0.InterfaceC0018n;
import p165d1.C21061g;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TextFieldPressGestureFilter.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "La0/l;", "interactionSource", "", "enabled", "Lkotlin/Function1;", "Ld1/g;", "", "onTap", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;La0/l;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.r0 */
/* loaded from: classes.dex */
public final class C2587r0 {

    /* compiled from: TextFieldPressGestureFilter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.r0$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function1<C21061g, Unit> f13227d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0016l f13228e;

        /* compiled from: TextFieldPressGestureFilter.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.r0$a$a, reason: collision with other inner class name */
        public static final class C89133a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<InterfaceC0018n.b> f13229d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC0016l f13230e;

            /* compiled from: Effects.kt */
            @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/foundation/text/r0$a$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: androidx.compose.foundation.text.r0$a$a$a, reason: collision with other inner class name */
            public static final class C89134a implements InterfaceC53418c0 {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC53449i1 f13231a;

                /* renamed from: b */
                public final /* synthetic */ InterfaceC0016l f13232b;

                public C89134a(InterfaceC53449i1 interfaceC53449i1, InterfaceC0016l interfaceC0016l) {
                    this.f13231a = interfaceC53449i1;
                    this.f13232b = interfaceC0016l;
                }

                @Override // kotlin.InterfaceC53418c0
                public void dispose() {
                    InterfaceC0018n.b bVar = (InterfaceC0018n.b) this.f13231a.getValue();
                    if (bVar != null) {
                        InterfaceC0018n.a aVar = new InterfaceC0018n.a(bVar);
                        InterfaceC0016l interfaceC0016l = this.f13232b;
                        if (interfaceC0016l != null) {
                            interfaceC0016l.mo17a(aVar);
                        }
                        this.f13231a.setValue(null);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89133a(InterfaceC53449i1<InterfaceC0018n.b> interfaceC53449i1, InterfaceC0016l interfaceC0016l) {
                super(1);
                this.f13229d = interfaceC53449i1;
                this.f13230e = interfaceC0016l;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
                return new C89134a(this.f13229d, this.f13230e);
            }
        }

        /* compiled from: TextFieldPressGestureFilter.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1", m123675f = "TextFieldPressGestureFilter.kt", m123676l = {54}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.r0$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f13233d;

            /* renamed from: e */
            public /* synthetic */ Object f13234e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f13235f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<InterfaceC0018n.b> f13236g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC0016l f13237h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53426d3<Function1<C21061g, Unit>> f13238i;

            /* compiled from: TextFieldPressGestureFilter.kt */
            @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/gestures/d0;", "Ld1/g;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d0;Ld1/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", m123675f = "TextFieldPressGestureFilter.kt", m123676l = {67}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.text.r0$a$b$a, reason: collision with other inner class name */
            public static final class C89135a extends SuspendLambda implements Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f13239d;

                /* renamed from: e */
                public /* synthetic */ Object f13240e;

                /* renamed from: f */
                public /* synthetic */ long f13241f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC84103o0 f13242g;

                /* renamed from: h */
                public final /* synthetic */ InterfaceC53449i1<InterfaceC0018n.b> f13243h;

                /* renamed from: i */
                public final /* synthetic */ InterfaceC0016l f13244i;

                /* compiled from: TextFieldPressGestureFilter.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1", m123675f = "TextFieldPressGestureFilter.kt", m123676l = {60, 64}, m123677m = "invokeSuspend")
                /* renamed from: androidx.compose.foundation.text.r0$a$b$a$a, reason: collision with other inner class name */
                public static final class C89136a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public Object f13245d;

                    /* renamed from: e */
                    public int f13246e;

                    /* renamed from: f */
                    public final /* synthetic */ InterfaceC53449i1<InterfaceC0018n.b> f13247f;

                    /* renamed from: g */
                    public final /* synthetic */ long f13248g;

                    /* renamed from: h */
                    public final /* synthetic */ InterfaceC0016l f13249h;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89136a(InterfaceC53449i1<InterfaceC0018n.b> interfaceC53449i1, long j14, InterfaceC0016l interfaceC0016l, Continuation<? super C89136a> continuation) {
                        super(2, continuation);
                        this.f13247f = interfaceC53449i1;
                        this.f13248g = j14;
                        this.f13249h = interfaceC0016l;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        return new C89136a(this.f13247f, this.f13248g, this.f13249h, continuation);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
                        /*
                            r7 = this;
                            java.lang.Object r0 = du3.C23268a.m68194g()
                            int r1 = r7.f13246e
                            r2 = 0
                            r3 = 2
                            r4 = 1
                            if (r1 == 0) goto L27
                            if (r1 == r4) goto L1f
                            if (r1 != r3) goto L17
                            java.lang.Object r0 = r7.f13245d
                            a0.n$b r0 = (p002a0.InterfaceC0018n.b) r0
                            kotlin.ResultKt.m122984b(r8)
                            goto L66
                        L17:
                            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                            r7.<init>(r8)
                            throw r7
                        L1f:
                            java.lang.Object r1 = r7.f13245d
                            n0.i1 r1 = (kotlin.InterfaceC53449i1) r1
                            kotlin.ResultKt.m122984b(r8)
                            goto L4b
                        L27:
                            kotlin.ResultKt.m122984b(r8)
                            n0.i1<a0.n$b> r8 = r7.f13247f
                            java.lang.Object r8 = r8.getValue()
                            a0.n$b r8 = (p002a0.InterfaceC0018n.b) r8
                            if (r8 == 0) goto L4f
                            a0.l r1 = r7.f13249h
                            n0.i1<a0.n$b> r5 = r7.f13247f
                            a0.n$a r6 = new a0.n$a
                            r6.<init>(r8)
                            if (r1 == 0) goto L4c
                            r7.f13245d = r5
                            r7.f13246e = r4
                            java.lang.Object r8 = r1.mo18b(r6, r7)
                            if (r8 != r0) goto L4a
                            goto L64
                        L4a:
                            r1 = r5
                        L4b:
                            r5 = r1
                        L4c:
                            r5.setValue(r2)
                        L4f:
                            a0.n$b r8 = new a0.n$b
                            long r4 = r7.f13248g
                            r8.<init>(r4, r2)
                            a0.l r1 = r7.f13249h
                            if (r1 == 0) goto L67
                            r7.f13245d = r8
                            r7.f13246e = r3
                            java.lang.Object r1 = r1.mo18b(r8, r7)
                            if (r1 != r0) goto L65
                        L64:
                            return r0
                        L65:
                            r0 = r8
                        L66:
                            r8 = r0
                        L67:
                            n0.i1<a0.n$b> r7 = r7.f13247f
                            r7.setValue(r8)
                            kotlin.Unit r7 = kotlin.Unit.f159932a
                            return r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2587r0.a.b.C89135a.C89136a.invokeSuspend(java.lang.Object):java.lang.Object");
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((C89136a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* compiled from: TextFieldPressGestureFilter.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2", m123675f = "TextFieldPressGestureFilter.kt", m123676l = {76}, m123677m = "invokeSuspend")
                /* renamed from: androidx.compose.foundation.text.r0$a$b$a$b, reason: collision with other inner class name */
                public static final class C89137b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public Object f13250d;

                    /* renamed from: e */
                    public int f13251e;

                    /* renamed from: f */
                    public final /* synthetic */ InterfaceC53449i1<InterfaceC0018n.b> f13252f;

                    /* renamed from: g */
                    public final /* synthetic */ boolean f13253g;

                    /* renamed from: h */
                    public final /* synthetic */ InterfaceC0016l f13254h;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89137b(InterfaceC53449i1<InterfaceC0018n.b> interfaceC53449i1, boolean z14, InterfaceC0016l interfaceC0016l, Continuation<? super C89137b> continuation) {
                        super(2, continuation);
                        this.f13252f = interfaceC53449i1;
                        this.f13253g = z14;
                        this.f13254h = interfaceC0016l;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        return new C89137b(this.f13252f, this.f13253g, this.f13254h, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        InterfaceC53449i1<InterfaceC0018n.b> interfaceC53449i1;
                        InterfaceC53449i1<InterfaceC0018n.b> interfaceC53449i12;
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f13251e;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            InterfaceC0018n.b value = this.f13252f.getValue();
                            if (value != null) {
                                boolean z14 = this.f13253g;
                                InterfaceC0016l interfaceC0016l = this.f13254h;
                                interfaceC53449i1 = this.f13252f;
                                InterfaceC0013i cVar = z14 ? new InterfaceC0018n.c(value) : new InterfaceC0018n.a(value);
                                if (interfaceC0016l != null) {
                                    this.f13250d = interfaceC53449i1;
                                    this.f13251e = 1;
                                    if (interfaceC0016l.mo18b(cVar, this) == objM68194g) {
                                        return objM68194g;
                                    }
                                    interfaceC53449i12 = interfaceC53449i1;
                                }
                                interfaceC53449i1.setValue(null);
                            }
                            return Unit.f159932a;
                        }
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC53449i12 = (InterfaceC53449i1) this.f13250d;
                        ResultKt.m122984b(obj);
                        interfaceC53449i1 = interfaceC53449i12;
                        interfaceC53449i1.setValue(null);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((C89137b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89135a(InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<InterfaceC0018n.b> interfaceC53449i1, InterfaceC0016l interfaceC0016l, Continuation<? super C89135a> continuation) {
                    super(3, continuation);
                    this.f13242g = interfaceC84103o0;
                    this.f13243h = interfaceC53449i1;
                    this.f13244i = interfaceC0016l;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(InterfaceC1908d0 interfaceC1908d0, C21061g c21061g, Continuation<? super Unit> continuation) {
                    return m279759invoked4ec7I(interfaceC1908d0, c21061g.getPackedValue(), continuation);
                }

                /* renamed from: invoke-d-4ec7I, reason: not valid java name */
                public final Object m279759invoked4ec7I(@NotNull InterfaceC1908d0 interfaceC1908d0, long j14, Continuation<? super Unit> continuation) {
                    C89135a c89135a = new C89135a(this.f13242g, this.f13243h, this.f13244i, continuation);
                    c89135a.f13240e = interfaceC1908d0;
                    c89135a.f13241f = j14;
                    return c89135a.invokeSuspend(Unit.f159932a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f13239d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC1908d0 interfaceC1908d0 = (InterfaceC1908d0) this.f13240e;
                        C84086k.m264625d(this.f13242g, null, null, new C89136a(this.f13243h, this.f13241f, this.f13244i, null), 3, null);
                        this.f13239d = 1;
                        obj = interfaceC1908d0.mo6863U0(this);
                        if (obj == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    C84086k.m264625d(this.f13242g, null, null, new C89137b(this.f13243h, ((Boolean) obj).booleanValue(), this.f13244i, null), 3, null);
                    return Unit.f159932a;
                }
            }

            /* compiled from: TextFieldPressGestureFilter.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.text.r0$a$b$b, reason: collision with other inner class name */
            public static final class C89138b extends Lambda implements Function1<C21061g, Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC53426d3<Function1<C21061g, Unit>> f13255d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89138b(InterfaceC53426d3<? extends Function1<? super C21061g, Unit>> interfaceC53426d3) {
                    super(1);
                    this.f13255d = interfaceC53426d3;
                }

                /* renamed from: a */
                public final void m9908a(long j14) {
                    this.f13255d.getValue().invoke(C21061g.m61887d(j14));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                    m9908a(c21061g.getPackedValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<InterfaceC0018n.b> interfaceC53449i1, InterfaceC0016l interfaceC0016l, InterfaceC53426d3<? extends Function1<? super C21061g, Unit>> interfaceC53426d3, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f13235f = interfaceC84103o0;
                this.f13236g = interfaceC53449i1;
                this.f13237h = interfaceC0016l;
                this.f13238i = interfaceC53426d3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                b bVar = new b(this.f13235f, this.f13236g, this.f13237h, this.f13238i, continuation);
                bVar.f13234e = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f13233d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f13234e;
                    C89135a c89135a = new C89135a(this.f13235f, this.f13236g, this.f13237h, null);
                    C89138b c89138b = new C89138b(this.f13238i);
                    this.f13233d = 1;
                    if (C1934q0.m7067h(interfaceC45853e0, c89135a, c89138b, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super C21061g, Unit> function1, InterfaceC0016l interfaceC0016l) {
            super(3);
            this.f13227d = function1;
            this.f13228e = interfaceC0016l;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m9906a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-102778667);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-102778667, i14, -1, "androidx.compose.foundation.text.tapPressTextFieldModifier.<anonymous> (TextFieldPressGestureFilter.kt:40)");
            }
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(this.f13227d, interfaceC3048a, 0);
            Object obj = this.f13228e;
            boolean zMo12268t = interfaceC3048a.mo12268t(obj);
            InterfaceC0016l interfaceC0016l = this.f13228e;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C89133a(interfaceC53449i1, interfaceC0016l);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            C90423g0.m167423c(obj, (Function1) objMo12199O3, interfaceC3048a, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC0016l interfaceC0016l2 = this.f13228e;
            boolean zMo12203Q = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12268t(this.f13228e) | interfaceC3048a.mo12268t(interfaceC53426d3M167631r);
            InterfaceC0016l interfaceC0016l3 = this.f13228e;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                Object bVar = new b(coroutineScope, interfaceC53449i1, interfaceC0016l3, interfaceC53426d3M167631r, null);
                interfaceC3048a.mo12187I(bVar);
                objMo12199O4 = bVar;
            }
            Modifier modifierM144485d = C45869m0.m144485d(companion2, interfaceC0016l2, (Function2) objMo12199O4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM144485d;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m9906a(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m9905a(@NotNull Modifier modifier, InterfaceC0016l interfaceC0016l, boolean z14, @NotNull Function1<? super C21061g, Unit> function1) {
        return z14 ? C3093f.m12880c(modifier, null, new a(function1, interfaceC0016l), 1, null) : modifier;
    }
}

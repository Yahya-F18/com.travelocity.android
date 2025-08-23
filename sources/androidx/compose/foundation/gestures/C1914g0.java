package androidx.compose.foundation.gestures;

import androidx.compose.foundation.EnumC2657v0;
import com.appsflyer.attribution.RequestError;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C76914j;
import kotlin.C76954t1;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScrollExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a,\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0007\u0010\b\u001a\u001e\u0010\f\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/foundation/gestures/n0;", "", "value", "Lv/i;", "animationSpec", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/gestures/n0;FLv/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/gestures/n0;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/v0;", "scrollPriority", "", "d", "(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/v0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.g0 */
/* loaded from: classes.dex */
public final class C1914g0 {

    /* compiled from: ScrollExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", m123675f = "ScrollExtensions.kt", m123676l = {40}, m123677m = "animateScrollBy")
    /* renamed from: androidx.compose.foundation.gestures.g0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f9302d;

        /* renamed from: e */
        public /* synthetic */ Object f9303e;

        /* renamed from: f */
        public int f9304f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9303e = obj;
            this.f9304f |= Integer.MIN_VALUE;
            return C1914g0.m6874a(null, 0.0f, null, this);
        }
    }

    /* compiled from: ScrollExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2", m123675f = "ScrollExtensions.kt", m123676l = {RequestError.NO_DEV_KEY}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.g0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9305d;

        /* renamed from: e */
        public /* synthetic */ Object f9306e;

        /* renamed from: f */
        public final /* synthetic */ float f9307f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC76910i<Float> f9308g;

        /* renamed from: h */
        public final /* synthetic */ Ref.FloatRef f9309h;

        /* compiled from: ScrollExtensions.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "currentValue", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.g0$b$a */
        public static final class a extends Lambda implements Function2<Float, Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.FloatRef f9310d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC1916h0 f9311e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.FloatRef floatRef, InterfaceC1916h0 interfaceC1916h0) {
                super(2);
                this.f9310d = floatRef;
                this.f9311e = interfaceC1916h0;
            }

            /* renamed from: a */
            public final void m6880a(float f14, float f15) {
                Ref.FloatRef floatRef = this.f9310d;
                float f16 = floatRef.f160325d;
                floatRef.f160325d = f16 + this.f9311e.mo6809a(f14 - f16);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f14, Float f15) {
                m6880a(f14.floatValue(), f15.floatValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, InterfaceC76910i<Float> interfaceC76910i, Ref.FloatRef floatRef, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9307f = f14;
            this.f9308g = interfaceC76910i;
            this.f9309h = floatRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f9307f, this.f9308g, this.f9309h, continuation);
            bVar.f9306e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9305d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1916h0 interfaceC1916h0 = (InterfaceC1916h0) this.f9306e;
                float f14 = this.f9307f;
                InterfaceC76910i<Float> interfaceC76910i = this.f9308g;
                a aVar = new a(this.f9309h, interfaceC1916h0);
                this.f9305d = 1;
                if (C76954t1.m241108e(0.0f, f14, 0.0f, interfaceC76910i, aVar, this, 4, null) == objM68194g) {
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
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ScrollExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", m123675f = "ScrollExtensions.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "scrollBy")
    /* renamed from: androidx.compose.foundation.gestures.g0$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f9312d;

        /* renamed from: e */
        public /* synthetic */ Object f9313e;

        /* renamed from: f */
        public int f9314f;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9313e = obj;
            this.f9314f |= Integer.MIN_VALUE;
            return C1914g0.m6876c(null, 0.0f, this);
        }
    }

    /* compiled from: ScrollExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$scrollBy$2", m123675f = "ScrollExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.g0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9315d;

        /* renamed from: e */
        public /* synthetic */ Object f9316e;

        /* renamed from: f */
        public final /* synthetic */ Ref.FloatRef f9317f;

        /* renamed from: g */
        public final /* synthetic */ float f9318g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.FloatRef floatRef, float f14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f9317f = floatRef;
            this.f9318g = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.f9317f, this.f9318g, continuation);
            dVar.f9316e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f9315d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC1916h0 interfaceC1916h0 = (InterfaceC1916h0) this.f9316e;
            this.f9317f.f160325d = interfaceC1916h0.mo6809a(this.f9318g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ScrollExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$stopScroll$2", m123675f = "ScrollExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.g0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9319d;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f9319d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6874a(@org.jetbrains.annotations.NotNull androidx.compose.foundation.gestures.InterfaceC1928n0 r7, float r8, @org.jetbrains.annotations.NotNull kotlin.InterfaceC76910i<java.lang.Float> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Float> r10) {
        /*
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.C1914g0.a
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.foundation.gestures.g0$a r0 = (androidx.compose.foundation.gestures.C1914g0.a) r0
            int r1 = r0.f9304f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f9304f = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            androidx.compose.foundation.gestures.g0$a r0 = new androidx.compose.foundation.gestures.g0$a
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r4.f9303e
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.f9304f
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r7 = r4.f9302d
            kotlin.jvm.internal.Ref$FloatRef r7 = (kotlin.jvm.internal.Ref.FloatRef) r7
            kotlin.ResultKt.m122984b(r10)
            goto L55
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.m122984b(r10)
            kotlin.jvm.internal.Ref$FloatRef r10 = new kotlin.jvm.internal.Ref$FloatRef
            r10.<init>()
            androidx.compose.foundation.gestures.g0$b r3 = new androidx.compose.foundation.gestures.g0$b
            r1 = 0
            r3.<init>(r8, r9, r10, r1)
            r4.f9302d = r10
            r4.f9304f = r2
            r2 = 0
            r5 = 1
            r6 = 0
            r1 = r7
            java.lang.Object r7 = androidx.compose.foundation.gestures.InterfaceC1928n0.m6972a(r1, r2, r3, r4, r5, r6)
            if (r7 != r0) goto L54
            return r0
        L54:
            r7 = r10
        L55:
            float r7 = r7.f160325d
            java.lang.Float r7 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1914g0.m6874a(androidx.compose.foundation.gestures.n0, float, v.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public static /* synthetic */ Object m6875b(InterfaceC1928n0 interfaceC1928n0, float f14, InterfaceC76910i interfaceC76910i, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            interfaceC76910i = C76914j.m240972l(0.0f, 0.0f, null, 7, null);
        }
        return m6874a(interfaceC1928n0, f14, interfaceC76910i, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6876c(@org.jetbrains.annotations.NotNull androidx.compose.foundation.gestures.InterfaceC1928n0 r7, float r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Float> r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.C1914g0.c
            if (r0 == 0) goto L14
            r0 = r9
            androidx.compose.foundation.gestures.g0$c r0 = (androidx.compose.foundation.gestures.C1914g0.c) r0
            int r1 = r0.f9314f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f9314f = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            androidx.compose.foundation.gestures.g0$c r0 = new androidx.compose.foundation.gestures.g0$c
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.f9313e
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.f9314f
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r7 = r4.f9312d
            kotlin.jvm.internal.Ref$FloatRef r7 = (kotlin.jvm.internal.Ref.FloatRef) r7
            kotlin.ResultKt.m122984b(r9)
            goto L55
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.m122984b(r9)
            kotlin.jvm.internal.Ref$FloatRef r9 = new kotlin.jvm.internal.Ref$FloatRef
            r9.<init>()
            androidx.compose.foundation.gestures.g0$d r3 = new androidx.compose.foundation.gestures.g0$d
            r1 = 0
            r3.<init>(r9, r8, r1)
            r4.f9312d = r9
            r4.f9314f = r2
            r2 = 0
            r5 = 1
            r6 = 0
            r1 = r7
            java.lang.Object r7 = androidx.compose.foundation.gestures.InterfaceC1928n0.m6972a(r1, r2, r3, r4, r5, r6)
            if (r7 != r0) goto L54
            return r0
        L54:
            r7 = r9
        L55:
            float r7 = r7.f160325d
            java.lang.Float r7 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1914g0.m6876c(androidx.compose.foundation.gestures.n0, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: d */
    public static final Object m6877d(@NotNull InterfaceC1928n0 interfaceC1928n0, @NotNull EnumC2657v0 enumC2657v0, @NotNull Continuation<? super Unit> continuation) {
        Object objScroll = interfaceC1928n0.scroll(enumC2657v0, new e(null), continuation);
        return objScroll == C23268a.m68194g() ? objScroll : Unit.f159932a;
    }

    /* renamed from: e */
    public static /* synthetic */ Object m6878e(InterfaceC1928n0 interfaceC1928n0, EnumC2657v0 enumC2657v0, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC2657v0 = EnumC2657v0.Default;
        }
        return m6877d(interfaceC1928n0, enumC2657v0, continuation);
    }
}

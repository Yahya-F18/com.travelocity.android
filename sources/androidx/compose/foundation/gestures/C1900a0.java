package androidx.compose.foundation.gestures;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;

/* compiled from: ForEachGesture.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a=\u0010\u0007\u001a\u00020\u0003*\u00020\u00002'\u0010\u0006\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001¢\u0006\u0002\b\u0005H\u0087@¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0014\u0010\r\u001a\u00020\u0003*\u00020\u0000H\u0080@¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u000f\u001a\u00020\u0003*\u00020\tH\u0080@¢\u0006\u0004\b\u000f\u0010\u0010\u001a=\u0010\u0011\u001a\u00020\u0003*\u00020\u00002'\u0010\u0006\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001¢\u0006\u0002\b\u0005H\u0086@¢\u0006\u0004\b\u0011\u0010\b¨\u0006\u0012"}, m122960d2 = {"Lm1/e0;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Lm1/e0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lm1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/c;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lm1/e0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lm1/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.a0 */
/* loaded from: classes.dex */
public final class C1900a0 {

    /* compiled from: ForEachGesture.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$2", m123675f = "ForEachGesture.kt", m123676l = {77}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.a0$a */
    public static final class a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9221d;

        /* renamed from: e */
        public /* synthetic */ Object f9222e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(continuation);
            aVar.f9222e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9221d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45848c interfaceC45848c = (InterfaceC45848c) this.f9222e;
                this.f9221d = 1;
                if (C1900a0.m6814b(interfaceC45848c, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ForEachGesture.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ForEachGestureKt", m123675f = "ForEachGesture.kt", m123676l = {86}, m123677m = "awaitAllPointersUp")
    /* renamed from: androidx.compose.foundation.gestures.a0$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f9223d;

        /* renamed from: e */
        public /* synthetic */ Object f9224e;

        /* renamed from: f */
        public int f9225f;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9224e = obj;
            this.f9225f |= Integer.MIN_VALUE;
            return C1900a0.m6814b(null, this);
        }
    }

    /* compiled from: ForEachGesture.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ForEachGestureKt$awaitEachGesture$2", m123675f = "ForEachGesture.kt", m123676l = {104, 107, 112}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.a0$c */
    public static final class c extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9226d;

        /* renamed from: e */
        public /* synthetic */ Object f9227e;

        /* renamed from: f */
        public final /* synthetic */ CoroutineContext f9228f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC45848c, Continuation<? super Unit>, Object> f9229g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(CoroutineContext coroutineContext, Function2<? super InterfaceC45848c, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9228f = coroutineContext;
            this.f9229g = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.f9228f, this.f9229g, continuation);
            cVar.f9227e = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
        
            if (r8 != r0) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
        
            if (r8 == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, m1.c] */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, m1.c] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0059 -> B:12:0x0028). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0070 -> B:12:0x0028). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.f9226d
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L34
                if (r1 == r4) goto L2c
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                java.lang.Object r1 = r7.f9227e
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                kotlin.ResultKt.m122984b(r8)
                goto L28
            L19:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L21:
                java.lang.Object r1 = r7.f9227e
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                kotlin.ResultKt.m122984b(r8)     // Catch: java.util.concurrent.CancellationException -> L2a
            L28:
                r8 = r1
                goto L3b
            L2a:
                r8 = move-exception
                goto L60
            L2c:
                java.lang.Object r1 = r7.f9227e
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                kotlin.ResultKt.m122984b(r8)     // Catch: java.util.concurrent.CancellationException -> L2a
                goto L51
            L34:
                kotlin.ResultKt.m122984b(r8)
                java.lang.Object r8 = r7.f9227e
                m1.c r8 = (p421m1.InterfaceC45848c) r8
            L3b:
                kotlin.coroutines.CoroutineContext r1 = r7.f9228f
                boolean r1 = xv3.C84056d2.m264479p(r1)
                if (r1 == 0) goto L74
                kotlin.jvm.functions.Function2<m1.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r7.f9229g     // Catch: java.util.concurrent.CancellationException -> L5c
                r7.f9227e = r8     // Catch: java.util.concurrent.CancellationException -> L5c
                r7.f9226d = r4     // Catch: java.util.concurrent.CancellationException -> L5c
                java.lang.Object r1 = r1.invoke(r8, r7)     // Catch: java.util.concurrent.CancellationException -> L5c
                if (r1 != r0) goto L50
                goto L72
            L50:
                r1 = r8
            L51:
                r7.f9227e = r1     // Catch: java.util.concurrent.CancellationException -> L2a
                r7.f9226d = r3     // Catch: java.util.concurrent.CancellationException -> L2a
                java.lang.Object r8 = androidx.compose.foundation.gestures.C1900a0.m6814b(r1, r7)     // Catch: java.util.concurrent.CancellationException -> L2a
                if (r8 != r0) goto L28
                goto L72
            L5c:
                r1 = move-exception
                r6 = r1
                r1 = r8
                r8 = r6
            L60:
                kotlin.coroutines.CoroutineContext r5 = r7.f9228f
                boolean r5 = xv3.C84056d2.m264479p(r5)
                if (r5 == 0) goto L73
                r7.f9227e = r1
                r7.f9226d = r2
                java.lang.Object r8 = androidx.compose.foundation.gestures.C1900a0.m6814b(r1, r7)
                if (r8 != r0) goto L28
            L72:
                return r0
            L73:
                throw r8
            L74:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1900a0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ForEachGesture.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ForEachGestureKt", m123675f = "ForEachGesture.kt", m123676l = {48, 51, 56}, m123677m = "forEachGesture")
    /* renamed from: androidx.compose.foundation.gestures.a0$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f9230d;

        /* renamed from: e */
        public Object f9231e;

        /* renamed from: f */
        public Object f9232f;

        /* renamed from: g */
        public /* synthetic */ Object f9233g;

        /* renamed from: h */
        public int f9234h;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9233g = obj;
            this.f9234h |= Integer.MIN_VALUE;
            return C1900a0.m6817e(null, null, this);
        }
    }

    /* renamed from: a */
    public static final boolean m6813a(@NotNull InterfaceC45848c interfaceC45848c) {
        List<PointerInputChange> listM144477c = interfaceC45848c.mo144397b1().m144477c();
        int size = listM144477c.size();
        boolean z14 = false;
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                break;
            }
            if (listM144477c.get(i14).getPressed()) {
                z14 = true;
                break;
            }
            i14++;
        }
        return !z14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (m6813a(r6) == false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0048 -> B:19:0x004b). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6814b(@org.jetbrains.annotations.NotNull p421m1.InterfaceC45848c r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof androidx.compose.foundation.gestures.C1900a0.b
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.foundation.gestures.a0$b r0 = (androidx.compose.foundation.gestures.C1900a0.b) r0
            int r1 = r0.f9225f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9225f = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.a0$b r0 = new androidx.compose.foundation.gestures.a0$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f9224e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9225f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r6 = r0.f9223d
            m1.c r6 = (p421m1.InterfaceC45848c) r6
            kotlin.ResultKt.m122984b(r7)
            goto L4b
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.m122984b(r7)
            boolean r7 = m6813a(r6)
            if (r7 != 0) goto L68
        L3e:
            m1.o r7 = p421m1.EnumC45872o.Final
            r0.f9223d = r6
            r0.f9225f = r3
            java.lang.Object r7 = r6.mo144396b0(r7, r0)
            if (r7 != r1) goto L4b
            return r1
        L4b:
            m1.m r7 = (p421m1.C45868m) r7
            java.util.List r7 = r7.m144477c()
            int r2 = r7.size()
            r4 = 0
        L56:
            if (r4 >= r2) goto L68
            java.lang.Object r5 = r7.get(r4)
            m1.x r5 = (p421m1.PointerInputChange) r5
            boolean r5 = r5.getPressed()
            if (r5 == 0) goto L65
            goto L3e
        L65:
            int r4 = r4 + 1
            goto L56
        L68:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1900a0.m6814b(m1.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public static final Object m6815c(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Continuation<? super Unit> continuation) {
        Object objMo6756F0 = interfaceC45853e0.mo6756F0(new a(null), continuation);
        return objMo6756F0 == C23268a.m68194g() ? objMo6756F0 : Unit.f159932a;
    }

    /* renamed from: d */
    public static final Object m6816d(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Function2<? super InterfaceC45848c, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objMo6756F0 = interfaceC45853e0.mo6756F0(new c(continuation.getContext(), function2, null), continuation);
        return objMo6756F0 == C23268a.m68194g() ? objMo6756F0 : Unit.f159932a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0091, code lost:
    
        if (r10 != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ab, code lost:
    
        if (r10 == r1) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, m1.e0] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, m1.e0] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [m1.e0] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0091 -> B:18:0x0052). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00ab -> B:18:0x0052). Please report as a decompilation issue!!! */
    @kotlin.Deprecated
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6817e(@org.jetbrains.annotations.NotNull p421m1.InterfaceC45853e0 r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super p421m1.InterfaceC45853e0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.C1900a0.d
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.foundation.gestures.a0$d r0 = (androidx.compose.foundation.gestures.C1900a0.d) r0
            int r1 = r0.f9234h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9234h = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.a0$d r0 = new androidx.compose.foundation.gestures.a0$d
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f9233g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9234h
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L67
            if (r2 == r5) goto L57
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r8 = r0.f9232f
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            java.lang.Object r9 = r0.f9231e
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            java.lang.Object r2 = r0.f9230d
            m1.e0 r2 = (p421m1.InterfaceC45853e0) r2
            kotlin.ResultKt.m122984b(r10)
            goto L52
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            java.lang.Object r8 = r0.f9232f
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            java.lang.Object r9 = r0.f9231e
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            java.lang.Object r2 = r0.f9230d
            m1.e0 r2 = (p421m1.InterfaceC45853e0) r2
            kotlin.ResultKt.m122984b(r10)     // Catch: java.util.concurrent.CancellationException -> L55
        L52:
            r10 = r8
            r8 = r2
            goto L6e
        L55:
            r10 = move-exception
            goto L99
        L57:
            java.lang.Object r8 = r0.f9232f
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            java.lang.Object r9 = r0.f9231e
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            java.lang.Object r2 = r0.f9230d
            m1.e0 r2 = (p421m1.InterfaceC45853e0) r2
            kotlin.ResultKt.m122984b(r10)     // Catch: java.util.concurrent.CancellationException -> L55
            goto L85
        L67:
            kotlin.ResultKt.m122984b(r10)
            kotlin.coroutines.CoroutineContext r10 = r0.getContext()
        L6e:
            boolean r2 = xv3.C84056d2.m264479p(r10)
            if (r2 == 0) goto Laf
            r0.f9230d = r8     // Catch: java.util.concurrent.CancellationException -> L94
            r0.f9231e = r9     // Catch: java.util.concurrent.CancellationException -> L94
            r0.f9232f = r10     // Catch: java.util.concurrent.CancellationException -> L94
            r0.f9234h = r5     // Catch: java.util.concurrent.CancellationException -> L94
            java.lang.Object r2 = r9.invoke(r8, r0)     // Catch: java.util.concurrent.CancellationException -> L94
            if (r2 != r1) goto L83
            goto Lad
        L83:
            r2 = r8
            r8 = r10
        L85:
            r0.f9230d = r2     // Catch: java.util.concurrent.CancellationException -> L55
            r0.f9231e = r9     // Catch: java.util.concurrent.CancellationException -> L55
            r0.f9232f = r8     // Catch: java.util.concurrent.CancellationException -> L55
            r0.f9234h = r4     // Catch: java.util.concurrent.CancellationException -> L55
            java.lang.Object r10 = m6815c(r2, r0)     // Catch: java.util.concurrent.CancellationException -> L55
            if (r10 != r1) goto L52
            goto Lad
        L94:
            r2 = move-exception
            r7 = r2
            r2 = r8
            r8 = r10
            r10 = r7
        L99:
            boolean r6 = xv3.C84056d2.m264479p(r8)
            if (r6 == 0) goto Lae
            r0.f9230d = r2
            r0.f9231e = r9
            r0.f9232f = r8
            r0.f9234h = r3
            java.lang.Object r10 = m6815c(r2, r0)
            if (r10 != r1) goto L52
        Lad:
            return r1
        Lae:
            throw r10
        Laf:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1900a0.m6817e(m1.e0, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

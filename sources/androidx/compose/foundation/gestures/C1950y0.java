package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.AbstractC1942u0;
import com.appsflyer.AppsFlyerProperties;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.C45869m0;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.InterfaceC45873o0;
import p501p1.AbstractC59275j;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.EnumC84111q0;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: Transformable.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Landroidx/compose/foundation/gestures/y0;", "Lp1/j;", "Landroidx/compose/foundation/gestures/z0;", "state", "Lkotlin/Function1;", "Ld1/g;", "", "canPan", "lockRotationOnZoomPan", "enabled", "<init>", "(Landroidx/compose/foundation/gestures/z0;Lkotlin/jvm/functions/Function1;ZZ)V", "", "N1", "d", "Landroidx/compose/foundation/gestures/z0;", "e", "Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "Z", "g", "h", "updatedCanPan", "Lzv3/g;", "Landroidx/compose/foundation/gestures/u0;", "i", "Lzv3/g;", AppsFlyerProperties.CHANNEL, "Lm1/o0;", "j", "Lm1/o0;", "pointerInputNode", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.y0 */
/* loaded from: classes.dex */
public final class C1950y0 extends AbstractC59275j {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC1952z0 state;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C21061g, Boolean> canPan;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean lockRotationOnZoomPan;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean enabled;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<C21061g, Boolean> updatedCanPan = new b();

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88748g<AbstractC1942u0> channel = C88751j.m278926b(Integer.MAX_VALUE, null, null, 6, null);

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC45873o0 pointerInputNode = (InterfaceC45873o0) delegate(C45869m0.m144482a(new a(null)));

    /* compiled from: Transformable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1", m123675f = "Transformable.kt", m123676l = {155}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.y0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9837d;

        /* renamed from: e */
        public /* synthetic */ Object f9838e;

        /* compiled from: Transformable.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1", m123675f = "Transformable.kt", m123676l = {174}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.gestures.y0$a$a, reason: collision with other inner class name */
        public static final class C89085a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f9840d;

            /* renamed from: e */
            public /* synthetic */ Object f9841e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC45853e0 f9842f;

            /* renamed from: g */
            public final /* synthetic */ C1950y0 f9843g;

            /* compiled from: Transformable.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1", m123675f = "Transformable.kt", m123676l = {158, 161}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.y0$a$a$a, reason: collision with other inner class name */
            public static final class C89086a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public Object f9844d;

                /* renamed from: e */
                public Object f9845e;

                /* renamed from: f */
                public int f9846f;

                /* renamed from: g */
                public /* synthetic */ Object f9847g;

                /* renamed from: h */
                public final /* synthetic */ C1950y0 f9848h;

                /* compiled from: Transformable.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/w0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/w0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1", m123675f = "Transformable.kt", m123676l = {166}, m123677m = "invokeSuspend")
                /* renamed from: androidx.compose.foundation.gestures.y0$a$a$a$a, reason: collision with other inner class name */
                public static final class C89087a extends SuspendLambda implements Function2<InterfaceC1946w0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public Object f9849d;

                    /* renamed from: e */
                    public int f9850e;

                    /* renamed from: f */
                    public /* synthetic */ Object f9851f;

                    /* renamed from: g */
                    public final /* synthetic */ Ref.ObjectRef<AbstractC1942u0> f9852g;

                    /* renamed from: h */
                    public final /* synthetic */ C1950y0 f9853h;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89087a(Ref.ObjectRef<AbstractC1942u0> objectRef, C1950y0 c1950y0, Continuation<? super C89087a> continuation) {
                        super(2, continuation);
                        this.f9852g = objectRef;
                        this.f9853h = c1950y0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        C89087a c89087a = new C89087a(this.f9852g, this.f9853h, continuation);
                        c89087a.f9851f = obj;
                        return c89087a;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005a -> B:20:0x005d). Please report as a decompilation issue!!! */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
                        /*
                            r6 = this;
                            java.lang.Object r0 = du3.C23268a.m68194g()
                            int r1 = r6.f9850e
                            r2 = 1
                            if (r1 == 0) goto L1f
                            if (r1 != r2) goto L17
                            java.lang.Object r1 = r6.f9849d
                            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                            java.lang.Object r3 = r6.f9851f
                            androidx.compose.foundation.gestures.w0 r3 = (androidx.compose.foundation.gestures.InterfaceC1946w0) r3
                            kotlin.ResultKt.m122984b(r7)
                            goto L5d
                        L17:
                            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                            r6.<init>(r7)
                            throw r6
                        L1f:
                            kotlin.ResultKt.m122984b(r7)
                            java.lang.Object r7 = r6.f9851f
                            androidx.compose.foundation.gestures.w0 r7 = (androidx.compose.foundation.gestures.InterfaceC1946w0) r7
                            r3 = r7
                        L27:
                            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.u0> r7 = r6.f9852g
                            T r7 = r7.f160328d
                            boolean r1 = r7 instanceof androidx.compose.foundation.gestures.AbstractC1942u0.c
                            if (r1 != 0) goto L60
                            boolean r1 = r7 instanceof androidx.compose.foundation.gestures.AbstractC1942u0.a
                            if (r1 == 0) goto L36
                            androidx.compose.foundation.gestures.u0$a r7 = (androidx.compose.foundation.gestures.AbstractC1942u0.a) r7
                            goto L37
                        L36:
                            r7 = 0
                        L37:
                            if (r7 == 0) goto L48
                            float r1 = r7.getZoomChange()
                            long r4 = r7.getPanChange()
                            float r7 = r7.getRotationChange()
                            r3.mo6955a(r1, r4, r7)
                        L48:
                            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.u0> r1 = r6.f9852g
                            androidx.compose.foundation.gestures.y0 r7 = r6.f9853h
                            zv3.g r7 = androidx.compose.foundation.gestures.C1950y0.m7142I1(r7)
                            r6.f9851f = r3
                            r6.f9849d = r1
                            r6.f9850e = r2
                            java.lang.Object r7 = r7.mo278843e(r6)
                            if (r7 != r0) goto L5d
                            return r0
                        L5d:
                            r1.f160328d = r7
                            goto L27
                        L60:
                            kotlin.Unit r6 = kotlin.Unit.f159932a
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1950y0.a.C89085a.C89086a.C89087a.invokeSuspend(java.lang.Object):java.lang.Object");
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* renamed from: m, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(@NotNull InterfaceC1946w0 interfaceC1946w0, Continuation<? super Unit> continuation) {
                        return ((C89087a) create(interfaceC1946w0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89086a(C1950y0 c1950y0, Continuation<? super C89086a> continuation) {
                    super(2, continuation);
                    this.f9848h = c1950y0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    C89086a c89086a = new C89086a(this.f9848h, continuation);
                    c89086a.f9847g = obj;
                    return c89086a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:22:0x007d, code lost:
                
                    if (r10.mo6952a(r1, r6, r9) == r0) goto L23;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0080 -> B:13:0x0036). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
                    /*
                        r9 = this;
                        java.lang.Object r0 = du3.C23268a.m68194g()
                        int r1 = r9.f9846f
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L2f
                        if (r1 == r3) goto L1f
                        if (r1 != r2) goto L17
                        java.lang.Object r1 = r9.f9847g
                        xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                        kotlin.ResultKt.m122984b(r10)     // Catch: java.util.concurrent.CancellationException -> L15
                    L15:
                        r10 = r1
                        goto L36
                    L17:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r10)
                        throw r9
                    L1f:
                        java.lang.Object r1 = r9.f9845e
                        kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                        java.lang.Object r4 = r9.f9844d
                        kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
                        java.lang.Object r5 = r9.f9847g
                        xv3.o0 r5 = (xv3.InterfaceC84103o0) r5
                        kotlin.ResultKt.m122984b(r10)
                        goto L59
                    L2f:
                        kotlin.ResultKt.m122984b(r10)
                        java.lang.Object r10 = r9.f9847g
                        xv3.o0 r10 = (xv3.InterfaceC84103o0) r10
                    L36:
                        boolean r1 = xv3.C84107p0.m264720g(r10)
                        if (r1 == 0) goto L82
                        kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                        r1.<init>()
                        androidx.compose.foundation.gestures.y0 r4 = r9.f9848h
                        zv3.g r4 = androidx.compose.foundation.gestures.C1950y0.m7142I1(r4)
                        r9.f9847g = r10
                        r9.f9844d = r1
                        r9.f9845e = r1
                        r9.f9846f = r3
                        java.lang.Object r4 = r4.mo278843e(r9)
                        if (r4 != r0) goto L56
                        goto L7f
                    L56:
                        r5 = r10
                        r10 = r4
                        r4 = r1
                    L59:
                        r1.f160328d = r10
                        T r10 = r4.f160328d
                        boolean r10 = r10 instanceof androidx.compose.foundation.gestures.AbstractC1942u0.b
                        if (r10 == 0) goto L80
                        androidx.compose.foundation.gestures.y0 r10 = r9.f9848h     // Catch: java.util.concurrent.CancellationException -> L80
                        androidx.compose.foundation.gestures.z0 r10 = androidx.compose.foundation.gestures.C1950y0.m7145L1(r10)     // Catch: java.util.concurrent.CancellationException -> L80
                        androidx.compose.foundation.v0 r1 = androidx.compose.foundation.EnumC2657v0.UserInput     // Catch: java.util.concurrent.CancellationException -> L80
                        androidx.compose.foundation.gestures.y0$a$a$a$a r6 = new androidx.compose.foundation.gestures.y0$a$a$a$a     // Catch: java.util.concurrent.CancellationException -> L80
                        androidx.compose.foundation.gestures.y0 r7 = r9.f9848h     // Catch: java.util.concurrent.CancellationException -> L80
                        r8 = 0
                        r6.<init>(r4, r7, r8)     // Catch: java.util.concurrent.CancellationException -> L80
                        r9.f9847g = r5     // Catch: java.util.concurrent.CancellationException -> L80
                        r9.f9844d = r8     // Catch: java.util.concurrent.CancellationException -> L80
                        r9.f9845e = r8     // Catch: java.util.concurrent.CancellationException -> L80
                        r9.f9846f = r2     // Catch: java.util.concurrent.CancellationException -> L80
                        java.lang.Object r10 = r10.mo6952a(r1, r6, r9)     // Catch: java.util.concurrent.CancellationException -> L80
                        if (r10 != r0) goto L80
                    L7f:
                        return r0
                    L80:
                        r10 = r5
                        goto L36
                    L82:
                        kotlin.Unit r9 = kotlin.Unit.f159932a
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1950y0.a.C89085a.C89086a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89086a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: Transformable.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$2", m123675f = "Transformable.kt", m123676l = {176}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.y0$a$a$b */
            public static final class b extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9854d;

                /* renamed from: e */
                public /* synthetic */ Object f9855e;

                /* renamed from: f */
                public final /* synthetic */ C1950y0 f9856f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC84103o0 f9857g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C1950y0 c1950y0, InterfaceC84103o0 interfaceC84103o0, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f9856f = c1950y0;
                    this.f9857g = interfaceC84103o0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    b bVar = new b(this.f9856f, this.f9857g, continuation);
                    bVar.f9855e = obj;
                    return bVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f9854d;
                    try {
                        try {
                            if (i14 == 0) {
                                ResultKt.m122984b(obj);
                                InterfaceC45848c interfaceC45848c = (InterfaceC45848c) this.f9855e;
                                boolean z14 = this.f9856f.lockRotationOnZoomPan;
                                InterfaceC88748g interfaceC88748g = this.f9856f.channel;
                                Function1 function1 = this.f9856f.updatedCanPan;
                                this.f9854d = 1;
                                if (C1948x0.m7135b(interfaceC45848c, z14, interfaceC88748g, function1, this) == objM68194g) {
                                    return objM68194g;
                                }
                            } else {
                                if (i14 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.m122984b(obj);
                            }
                        } catch (CancellationException e14) {
                            if (!C84107p0.m264720g(this.f9857g)) {
                                throw e14;
                            }
                        }
                        return Unit.f159932a;
                    } finally {
                        this.f9856f.channel.mo136338j(AbstractC1942u0.c.f9779a);
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                    return ((b) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89085a(InterfaceC45853e0 interfaceC45853e0, C1950y0 c1950y0, Continuation<? super C89085a> continuation) {
                super(2, continuation);
                this.f9842f = interfaceC45853e0;
                this.f9843g = c1950y0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                C89085a c89085a = new C89085a(this.f9842f, this.f9843g, continuation);
                c89085a.f9841e = obj;
                return c89085a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f9840d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f9841e;
                    C84086k.m264625d(interfaceC84103o0, null, EnumC84111q0.f346806g, new C89086a(this.f9843g, null), 1, null);
                    InterfaceC45853e0 interfaceC45853e0 = this.f9842f;
                    b bVar = new b(this.f9843g, interfaceC84103o0, null);
                    this.f9840d = 1;
                    if (C1900a0.m6816d(interfaceC45853e0, bVar, this) == objM68194g) {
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
                return ((C89085a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = C1950y0.this.new a(continuation);
            aVar.f9838e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9837d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f9838e;
                if (!C1950y0.this.enabled) {
                    return Unit.f159932a;
                }
                C89085a c89085a = new C89085a(interfaceC45853e0, C1950y0.this, null);
                this.f9837d = 1;
                if (C84107p0.m264718e(c89085a, this) == objM68194g) {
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
            return ((a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Transformable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.y0$b */
    public static final class b extends Lambda implements Function1<C21061g, Boolean> {
        public b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m7149a(long j14) {
            return (Boolean) C1950y0.this.canPan.invoke(C21061g.m61887d(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(C21061g c21061g) {
            return m7149a(c21061g.getPackedValue());
        }
    }

    public C1950y0(@NotNull InterfaceC1952z0 interfaceC1952z0, @NotNull Function1<? super C21061g, Boolean> function1, boolean z14, boolean z15) {
        this.state = interfaceC1952z0;
        this.canPan = function1;
        this.lockRotationOnZoomPan = z14;
        this.enabled = z15;
    }

    /* renamed from: N1 */
    public final void m7147N1(@NotNull InterfaceC1952z0 state, @NotNull Function1<? super C21061g, Boolean> canPan, boolean lockRotationOnZoomPan, boolean enabled) {
        this.canPan = canPan;
        if (Intrinsics.m123810e(this.state, state) && this.enabled == enabled && this.lockRotationOnZoomPan == lockRotationOnZoomPan) {
            return;
        }
        this.state = state;
        this.enabled = enabled;
        this.lockRotationOnZoomPan = lockRotationOnZoomPan;
        this.pointerInputNode.mo144500Y0();
    }
}

package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.AbstractC7160d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import zv3.EnumC88742a;
import zv3.InterfaceC88761t;

/* compiled from: Builders.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BT\u0012-\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0013\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0094@¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0016\u0010\u0017R;\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Law3/b;", "T", "Law3/f;", "Lkotlin/Function2;", "Lzv3/t;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lzv3/a;", "onBufferOverflow", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;ILzv3/a;)V", "scope", "e", "(Lzv3/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbw3/d;", PhoneLaunchActivity.TAG, "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Lbw3/d;", "h", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw3.b */
/* loaded from: classes11.dex */
public final class C5590b<T> extends C5598f<T> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC88761t<? super T>, Continuation<? super Unit>, Object> block;

    /* compiled from: Builders.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.CallbackFlowBuilder", m123675f = "Builders.kt", m123676l = {330}, m123677m = "collectTo")
    /* renamed from: aw3.b$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f29732d;

        /* renamed from: e */
        public /* synthetic */ Object f29733e;

        /* renamed from: f */
        public final /* synthetic */ C5590b<T> f29734f;

        /* renamed from: g */
        public int f29735g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C5590b<T> c5590b, Continuation<? super a> continuation) {
            super(continuation);
            this.f29734f = c5590b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f29733e = obj;
            this.f29735g |= Integer.MIN_VALUE;
            return this.f29734f.mo25587e(null, this);
        }
    }

    public /* synthetic */ C5590b(Function2 function2, CoroutineContext coroutineContext, int i14, EnumC88742a enumC88742a, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i15 & 2) != 0 ? EmptyCoroutineContext.f160155d : coroutineContext, (i15 & 4) != 0 ? -2 : i14, (i15 & 8) != 0 ? EnumC88742a.f367004d : enumC88742a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // aw3.C5598f, kotlin.AbstractC7160d
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo25587e(@org.jetbrains.annotations.NotNull zv3.InterfaceC88761t<? super T> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof aw3.C5590b.a
            if (r0 == 0) goto L13
            r0 = r6
            aw3.b$a r0 = (aw3.C5590b.a) r0
            int r1 = r0.f29735g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f29735g = r1
            goto L18
        L13:
            aw3.b$a r0 = new aw3.b$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f29733e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f29735g
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.f29732d
            r5 = r4
            zv3.t r5 = (zv3.InterfaceC88761t) r5
            kotlin.ResultKt.m122984b(r6)
            goto L44
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.m122984b(r6)
            r0.f29732d = r5
            r0.f29735g = r3
            java.lang.Object r4 = super.mo25587e(r5, r0)
            if (r4 != r1) goto L44
            return r1
        L44:
            boolean r4 = r5.mo278863p()
            if (r4 == 0) goto L4d
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L4d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5590b.mo25587e(zv3.t, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // aw3.C5598f, kotlin.AbstractC7160d
    @NotNull
    /* renamed from: f */
    public AbstractC7160d<T> mo25588f(@NotNull CoroutineContext context, int capacity, @NotNull EnumC88742a onBufferOverflow) {
        return new C5590b(this.block, context, capacity, onBufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5590b(@NotNull Function2<? super InterfaceC88761t<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull CoroutineContext coroutineContext, int i14, @NotNull EnumC88742a enumC88742a) {
        super(function2, coroutineContext, i14, enumC88742a);
        this.block = function2;
    }
}

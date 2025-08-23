package androidx.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84107p0;
import xv3.C84137w2;
import xv3.InterfaceC84046b2;

/* compiled from: CoroutineLiveData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BJ\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012-\u0010\r\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0013R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Landroidx/lifecycle/f;", "T", "Landroidx/lifecycle/h0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "timeoutInMs", "Lkotlin/Function2;", "Landroidx/lifecycle/f0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "<init>", "(Lkotlin/coroutines/CoroutineContext;JLkotlin/jvm/functions/Function2;)V", "t", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "()V", "m", "Landroidx/lifecycle/c;", "Landroidx/lifecycle/c;", "blockRunner", "lifecycle-livedata_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.f */
/* loaded from: classes.dex */
public final class C4090f<T> extends C4097h0<T> {

    /* renamed from: m, reason: from kotlin metadata */
    public C4081c<T> blockRunner;

    /* compiled from: CoroutineLiveData.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "T", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.f$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C4090f<T> f22494d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4090f<T> c4090f) {
            super(0);
            this.f22494d = c4090f;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f22494d.blockRunner = null;
        }
    }

    /* compiled from: CoroutineLiveData.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.lifecycle.CoroutineLiveData", m123675f = "CoroutineLiveData.kt", m123676l = {235}, m123677m = "clearSource$lifecycle_livedata_release")
    /* renamed from: androidx.lifecycle.f$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f22495d;

        /* renamed from: e */
        public /* synthetic */ Object f22496e;

        /* renamed from: f */
        public final /* synthetic */ C4090f<T> f22497f;

        /* renamed from: g */
        public int f22498g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C4090f<T> c4090f, Continuation<? super b> continuation) {
            super(continuation);
            this.f22497f = c4090f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22496e = obj;
            this.f22498g |= Integer.MIN_VALUE;
            return this.f22497f.m18682t(this);
        }
    }

    public C4090f(@NotNull CoroutineContext context, long j14, @NotNull Function2<? super InterfaceC4091f0<T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        this.blockRunner = new C4081c<>(this, block, j14, C84107p0.m264714a(C84060e1.m264496c().mo270681K0().plus(context).plus(C84137w2.m264751a((InterfaceC84046b2) context.get(InterfaceC84046b2.INSTANCE)))), new a(this));
    }

    @Override // androidx.view.C4097h0, androidx.view.AbstractC4088e0
    /* renamed from: l */
    public void mo18671l() {
        super.mo18671l();
        C4081c<T> c4081c = this.blockRunner;
        if (c4081c != null) {
            c4081c.m18638h();
        }
    }

    @Override // androidx.view.C4097h0, androidx.view.AbstractC4088e0
    /* renamed from: m */
    public void mo18672m() {
        super.mo18672m();
        C4081c<T> c4081c = this.blockRunner;
        if (c4081c != null) {
            c4081c.m18637g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m18682t(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.view.C4090f.b
            if (r0 == 0) goto L13
            r0 = r5
            androidx.lifecycle.f$b r0 = (androidx.view.C4090f.b) r0
            int r1 = r0.f22498g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f22498g = r1
            goto L18
        L13:
            androidx.lifecycle.f$b r0 = new androidx.lifecycle.f$b
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f22496e
            du3.C23268a.m68194g()
            int r1 = r0.f22498g
            if (r1 == 0) goto L28
            r4 = 1
            if (r1 != r4) goto L2c
            java.lang.Object r4 = r0.f22495d
            androidx.lifecycle.f r4 = (androidx.view.C4090f) r4
        L28:
            kotlin.ResultKt.m122984b(r5)
            goto L34
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            r4.getClass()
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.view.C4090f.m18682t(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

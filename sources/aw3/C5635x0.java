package aw3;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: Share.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BD\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012-\u0010\n\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R;\u0010\n\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158\u0016X\u0096\u0005¨\u0006\u0017"}, m122960d2 = {"Law3/x0;", "T", "Law3/i0;", "sharedFlow", "Lkotlin/Function2;", "Law3/j;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "action", "<init>", "(Law3/i0;Lkotlin/jvm/functions/Function2;)V", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Law3/i0;", "e", "Lkotlin/jvm/functions/Function2;", "", "replayCache", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw3.x0 */
/* loaded from: classes11.dex */
public final class C5635x0<T> implements InterfaceC5605i0<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<T> sharedFlow;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC5606j<? super T>, Continuation<? super Unit>, Object> action;

    /* compiled from: Share.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.SubscribedSharedFlow", m123675f = "Share.kt", m123676l = {408}, m123677m = "collect")
    /* renamed from: aw3.x0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f30041d;

        /* renamed from: e */
        public final /* synthetic */ C5635x0<T> f30042e;

        /* renamed from: f */
        public int f30043f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C5635x0<T> c5635x0, Continuation<? super a> continuation) {
            super(continuation);
            this.f30042e = c5635x0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f30041d = obj;
            this.f30043f |= Integer.MIN_VALUE;
            return this.f30042e.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5635x0(@NotNull InterfaceC5605i0<? extends T> interfaceC5605i0, @NotNull Function2<? super InterfaceC5606j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.sharedFlow = interfaceC5605i0;
        this.action = function2;
    }

    @Override // aw3.InterfaceC5605i0
    @NotNull
    /* renamed from: a */
    public List<T> mo25609a() {
        return this.sharedFlow.mo25609a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // aw3.InterfaceC5605i0, aw3.InterfaceC5604i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object collect(@org.jetbrains.annotations.NotNull aw3.InterfaceC5606j<? super T> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<?> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof aw3.C5635x0.a
            if (r0 == 0) goto L13
            r0 = r6
            aw3.x0$a r0 = (aw3.C5635x0.a) r0
            int r1 = r0.f30043f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30043f = r1
            goto L18
        L13:
            aw3.x0$a r0 = new aw3.x0$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f30041d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f30043f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.m122984b(r6)
            goto L46
        L31:
            kotlin.ResultKt.m122984b(r6)
            aw3.i0<T> r6 = r4.sharedFlow
            aw3.w0 r2 = new aw3.w0
            kotlin.jvm.functions.Function2<aw3.j<? super T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r4 = r4.action
            r2.<init>(r5, r4)
            r0.f30043f = r3
            java.lang.Object r4 = r6.collect(r2, r0)
            if (r4 != r1) goto L46
            return r1
        L46:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5635x0.collect(aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

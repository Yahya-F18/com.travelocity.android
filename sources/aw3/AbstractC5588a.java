package aw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Flow.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H¦@¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m122960d2 = {"Law3/a;", "T", "Law3/i;", "Law3/c;", "<init>", "()V", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC5588a<T> implements InterfaceC5604i<T>, InterfaceC5592c<T> {

    /* compiled from: Flow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.AbstractFlow", m123675f = "Flow.kt", m123676l = {226}, m123677m = "collect")
    /* renamed from: aw3.a$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f29714d;

        /* renamed from: e */
        public /* synthetic */ Object f29715e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC5588a<T> f29716f;

        /* renamed from: g */
        public int f29717g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC5588a<T> abstractC5588a, Continuation<? super a> continuation) {
            super(continuation);
            this.f29716f = abstractC5588a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f29715e = obj;
            this.f29717g |= Integer.MIN_VALUE;
            return this.f29716f.collect(null, this);
        }
    }

    /* renamed from: c */
    public abstract Object mo25577c(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull Continuation<? super Unit> continuation);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // aw3.InterfaceC5604i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(@org.jetbrains.annotations.NotNull aw3.InterfaceC5606j<? super T> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof aw3.AbstractC5588a.a
            if (r0 == 0) goto L13
            r0 = r6
            aw3.a$a r0 = (aw3.AbstractC5588a.a) r0
            int r1 = r0.f29717g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f29717g = r1
            goto L18
        L13:
            aw3.a$a r0 = new aw3.a$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f29715e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f29717g
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.f29714d
            bw3.t r4 = (kotlin.C7176t) r4
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r5 = move-exception
            goto L57
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.m122984b(r6)
            bw3.t r6 = new bw3.t
            kotlin.coroutines.CoroutineContext r2 = r0.getF160152d()
            r6.<init>(r5, r2)
            r0.f29714d = r6     // Catch: java.lang.Throwable -> L55
            r0.f29717g = r3     // Catch: java.lang.Throwable -> L55
            java.lang.Object r4 = r4.mo25577c(r6, r0)     // Catch: java.lang.Throwable -> L55
            if (r4 != r1) goto L4e
            return r1
        L4e:
            r4 = r6
        L4f:
            r4.releaseIntercepted()
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L55:
            r5 = move-exception
            r4 = r6
        L57:
            r4.releaseIntercepted()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.AbstractC5588a.collect(aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

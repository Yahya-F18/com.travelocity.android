package aw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharingStarted.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Law3/r0;", "Law3/o0;", "", "stopTimeout", "replayExpiration", "<init>", "(JJ)V", "Law3/s0;", "", "subscriptionCount", "Law3/i;", "Law3/m0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/s0;)Law3/i;", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw3.r0 */
/* loaded from: classes11.dex */
public final class C5623r0 implements InterfaceC5617o0 {

    /* renamed from: b, reason: from kotlin metadata */
    public final long stopTimeout;

    /* renamed from: c, reason: from kotlin metadata */
    public final long replayExpiration;

    /* compiled from: SharingStarted.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0015\u0010\u0006\u001a\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m122960d2 = {"Law3/j;", "Law3/m0;", "", "Lkotlin/ParameterName;", "name", "value", "count", "", "<anonymous>", "(Law3/j;I)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", m123675f = "SharingStarted.kt", m123676l = {174, 176, 178, 179, 181}, m123677m = "invokeSuspend")
    /* renamed from: aw3.r0$a */
    public static final class a extends SuspendLambda implements Function3<InterfaceC5606j<? super EnumC5613m0>, Integer, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f29907d;

        /* renamed from: e */
        public /* synthetic */ Object f29908e;

        /* renamed from: f */
        public /* synthetic */ int f29909f;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EnumC5613m0> interfaceC5606j, Integer num, Continuation<? super Unit> continuation) {
            return m25770m(interfaceC5606j, num.intValue(), continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
        
            if (r1.emit(r10, r9) != r0) goto L35;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x008e A[PHI: r1
  0x008e: PHI (r1v5 aw3.j) = (r1v3 aw3.j), (r1v4 aw3.j), (r1v11 aw3.j) binds: [B:25:0x006e, B:30:0x008b, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.f29907d
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L3c
                if (r1 == r6) goto L38
                if (r1 == r5) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                goto L38
            L18:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L20:
                java.lang.Object r1 = r9.f29908e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r10)
                goto L8e
            L28:
                java.lang.Object r1 = r9.f29908e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r10)
                goto L7d
            L30:
                java.lang.Object r1 = r9.f29908e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r10)
                goto L64
            L38:
                kotlin.ResultKt.m122984b(r10)
                goto L9c
            L3c:
                kotlin.ResultKt.m122984b(r10)
                java.lang.Object r10 = r9.f29908e
                r1 = r10
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                int r10 = r9.f29909f
                if (r10 <= 0) goto L53
                aw3.m0 r10 = aw3.EnumC5613m0.f29844d
                r9.f29907d = r6
                java.lang.Object r9 = r1.emit(r10, r9)
                if (r9 != r0) goto L9c
                goto L9b
            L53:
                aw3.r0 r10 = aw3.C5623r0.this
                long r6 = aw3.C5623r0.m25769c(r10)
                r9.f29908e = r1
                r9.f29907d = r5
                java.lang.Object r10 = xv3.C84143y0.m264760b(r6, r9)
                if (r10 != r0) goto L64
                goto L9b
            L64:
                aw3.r0 r10 = aw3.C5623r0.this
                long r5 = aw3.C5623r0.m25768b(r10)
                r7 = 0
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 <= 0) goto L8e
                aw3.m0 r10 = aw3.EnumC5613m0.f29845e
                r9.f29908e = r1
                r9.f29907d = r4
                java.lang.Object r10 = r1.emit(r10, r9)
                if (r10 != r0) goto L7d
                goto L9b
            L7d:
                aw3.r0 r10 = aw3.C5623r0.this
                long r4 = aw3.C5623r0.m25768b(r10)
                r9.f29908e = r1
                r9.f29907d = r3
                java.lang.Object r10 = xv3.C84143y0.m264760b(r4, r9)
                if (r10 != r0) goto L8e
                goto L9b
            L8e:
                aw3.m0 r10 = aw3.EnumC5613m0.f29846f
                r3 = 0
                r9.f29908e = r3
                r9.f29907d = r2
                java.lang.Object r9 = r1.emit(r10, r9)
                if (r9 != r0) goto L9c
            L9b:
                return r0
            L9c:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5623r0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: m */
        public final Object m25770m(InterfaceC5606j<? super EnumC5613m0> interfaceC5606j, int i14, Continuation<? super Unit> continuation) {
            a aVar = C5623r0.this.new a(continuation);
            aVar.f29908e = interfaceC5606j;
            aVar.f29909f = i14;
            return aVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SharingStarted.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/m0;", "it", "", "<anonymous>", "(Law3/m0;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", m123675f = "SharingStarted.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: aw3.r0$b */
    public static final class b extends SuspendLambda implements Function2<EnumC5613m0, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f29911d;

        /* renamed from: e */
        public /* synthetic */ Object f29912e;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation);
            bVar.f29912e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f29911d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Boxing.m123669a(((EnumC5613m0) this.f29912e) != EnumC5613m0.f29844d);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(EnumC5613m0 enumC5613m0, Continuation<? super Boolean> continuation) {
            return ((b) create(enumC5613m0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C5623r0(long j14, long j15) {
        this.stopTimeout = j14;
        this.replayExpiration = j15;
        if (j14 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j14 + " ms) cannot be negative").toString());
        }
        if (j15 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j15 + " ms) cannot be negative").toString());
    }

    @Override // aw3.InterfaceC5617o0
    @NotNull
    /* renamed from: a */
    public InterfaceC5604i<EnumC5613m0> mo25745a(@NotNull InterfaceC5625s0<Integer> subscriptionCount) {
        return C5608k.m25707t(C5608k.m25711x(C5608k.m25697k0(subscriptionCount, new a(null)), new b(null)));
    }

    public boolean equals(Object other) {
        if (!(other instanceof C5623r0)) {
            return false;
        }
        C5623r0 c5623r0 = (C5623r0) other;
        return this.stopTimeout == c5623r0.stopTimeout && this.replayExpiration == c5623r0.replayExpiration;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return (Long.hashCode(this.stopTimeout) * 31) + Long.hashCode(this.replayExpiration);
    }

    @NotNull
    public String toString() {
        List listM123517d = C41062e.m123517d(2);
        if (this.stopTimeout > 0) {
            listM123517d.add("stopTimeout=" + this.stopTimeout + "ms");
        }
        if (this.replayExpiration < Long.MAX_VALUE) {
            listM123517d.add("replayExpiration=" + this.replayExpiration + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + CollectionsKt.m123302E0(C41062e.m123514a(listM123517d), null, null, null, 0, null, null, 63, null) + ')';
    }
}

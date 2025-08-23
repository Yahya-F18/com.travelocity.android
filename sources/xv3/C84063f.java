package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Await.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a<\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u001e\u0010\u0003\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001\"\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a,\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0007H\u0086@¢\u0006\u0004\b\b\u0010\t\u001a$\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0001\"\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"T", "", "Lxv3/v0;", "deferreds", "", "b", "([Lxv3/v0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxv3/b2;", "jobs", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([Lxv3/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.f */
/* loaded from: classes11.dex */
public final class C84063f {

    /* compiled from: Await.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.AwaitKt", m123675f = "Await.kt", m123676l = {47}, m123677m = "joinAll")
    /* renamed from: xv3.f$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f346731d;

        /* renamed from: e */
        public int f346732e;

        /* renamed from: f */
        public int f346733f;

        /* renamed from: g */
        public /* synthetic */ Object f346734g;

        /* renamed from: h */
        public int f346735h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f346734g = obj;
            this.f346735h |= Integer.MIN_VALUE;
            return C84063f.m264517c(null, this);
        }
    }

    /* renamed from: a */
    public static final <T> Object m264515a(@NotNull Collection<? extends InterfaceC84131v0<? extends T>> collection, @NotNull Continuation<? super List<? extends T>> continuation) {
        return collection.isEmpty() ? C41063f.m123527n() : new C84058e((InterfaceC84131v0[]) collection.toArray(new InterfaceC84131v0[0])).m264485c(continuation);
    }

    /* renamed from: b */
    public static final <T> Object m264516b(@NotNull InterfaceC84131v0<? extends T>[] interfaceC84131v0Arr, @NotNull Continuation<? super List<? extends T>> continuation) {
        return interfaceC84131v0Arr.length == 0 ? C41063f.m123527n() : new C84058e(interfaceC84131v0Arr).m264485c(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0052 -> B:19:0x0055). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m264517c(@org.jetbrains.annotations.NotNull xv3.InterfaceC84046b2[] r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof xv3.C84063f.a
            if (r0 == 0) goto L13
            r0 = r7
            xv3.f$a r0 = (xv3.C84063f.a) r0
            int r1 = r0.f346735h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f346735h = r1
            goto L18
        L13:
            xv3.f$a r0 = new xv3.f$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f346734g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f346735h
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            int r6 = r0.f346733f
            int r2 = r0.f346732e
            java.lang.Object r4 = r0.f346731d
            xv3.b2[] r4 = (xv3.InterfaceC84046b2[]) r4
            kotlin.ResultKt.m122984b(r7)
            r7 = r4
            goto L55
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            kotlin.ResultKt.m122984b(r7)
            int r7 = r6.length
            r2 = 0
            r5 = r7
            r7 = r6
            r6 = r5
        L42:
            if (r2 >= r6) goto L57
            r4 = r7[r2]
            r0.f346731d = r7
            r0.f346732e = r2
            r0.f346733f = r6
            r0.f346735h = r3
            java.lang.Object r4 = r4.mo264435l0(r0)
            if (r4 != r1) goto L55
            return r1
        L55:
            int r2 = r2 + r3
            goto L42
        L57:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: xv3.C84063f.m264517c(xv3.b2[], kotlin.coroutines.Continuation):java.lang.Object");
    }
}

package p401l7;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43159d0;

/* compiled from: CachedPageEventFlow.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00050\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m122960d2 = {"Ll7/k;", "", "T", "<init>", "()V", "Lkotlin/collections/IndexedValue;", "Ll7/d0;", "event", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll7/d0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll7/d0$b;", "Ll7/l;", "Ll7/l;", "list", "Liw3/a;", "Liw3/a;", "lock", "", "I", "maxEventIndex", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.k */
/* loaded from: classes12.dex */
public final class C43172k<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C43174l<T> list = new C43174l<>();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a lock = C35705g.m106817b(false, 1, null);

    /* renamed from: c, reason: from kotlin metadata */
    public int maxEventIndex = -1;

    /* compiled from: CachedPageEventFlow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.paging.FlattenedPageController", m123675f = "CachedPageEventFlow.kt", m123676l = {288}, m123677m = "getStateAsEvents")
    /* renamed from: l7.k$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f172462d;

        /* renamed from: e */
        public Object f172463e;

        /* renamed from: f */
        public /* synthetic */ Object f172464f;

        /* renamed from: g */
        public final /* synthetic */ C43172k<T> f172465g;

        /* renamed from: h */
        public int f172466h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C43172k<T> c43172k, Continuation<? super a> continuation) {
            super(continuation);
            this.f172465g = c43172k;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f172464f = obj;
            this.f172466h |= Integer.MIN_VALUE;
            return this.f172465g.m136236b(this);
        }
    }

    /* compiled from: CachedPageEventFlow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.paging.FlattenedPageController", m123675f = "CachedPageEventFlow.kt", m123676l = {288}, m123677m = "record")
    /* renamed from: l7.k$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f172467d;

        /* renamed from: e */
        public Object f172468e;

        /* renamed from: f */
        public Object f172469f;

        /* renamed from: g */
        public /* synthetic */ Object f172470g;

        /* renamed from: h */
        public final /* synthetic */ C43172k<T> f172471h;

        /* renamed from: i */
        public int f172472i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C43172k<T> c43172k, Continuation<? super b> continuation) {
            super(continuation);
            this.f172471h = c43172k;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f172470g = obj;
            this.f172472i |= Integer.MIN_VALUE;
            return this.f172471h.m136237c(null, this);
        }
    }

    /* renamed from: a */
    public final AbstractC43159d0.b<T> m136235a() {
        AbstractC43159d0 abstractC43159d0 = (AbstractC43159d0) CollectionsKt.firstOrNull(this.list.m136239b());
        if (abstractC43159d0 != null && (abstractC43159d0 instanceof AbstractC43159d0.b)) {
            AbstractC43159d0.b<T> bVar = (AbstractC43159d0.b) abstractC43159d0;
            if (bVar.getLoadType() == EnumC43196w.REFRESH) {
                return bVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m136236b(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<? extends kotlin.collections.IndexedValue<? extends p401l7.AbstractC43159d0<T>>>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p401l7.C43172k.a
            if (r0 == 0) goto L13
            r0 = r8
            l7.k$a r0 = (p401l7.C43172k.a) r0
            int r1 = r0.f172466h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f172466h = r1
            goto L18
        L13:
            l7.k$a r0 = new l7.k$a
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f172464f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f172466h
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.f172463e
            iw3.a r7 = (iw3.InterfaceC35699a) r7
            java.lang.Object r0 = r0.f172462d
            l7.k r0 = (p401l7.C43172k) r0
            kotlin.ResultKt.m122984b(r8)
            r8 = r7
            r7 = r0
            goto L4e
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.m122984b(r8)
            iw3.a r8 = r7.lock
            r0.f172462d = r7
            r0.f172463e = r8
            r0.f172466h = r3
            java.lang.Object r0 = r8.mo106785d(r4, r0)
            if (r0 != r1) goto L4e
            return r1
        L4e:
            l7.l<T> r0 = r7.list     // Catch: java.lang.Throwable -> L80
            java.util.List r0 = r0.m136239b()     // Catch: java.lang.Throwable -> L80
            int r7 = r7.maxEventIndex     // Catch: java.lang.Throwable -> L80
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L80
            int r7 = r7 - r1
            int r7 = r7 + r3
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L80
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L80
            r2 = 10
            int r2 = kotlin.collections.C41064g.m123540y(r0, r2)     // Catch: java.lang.Throwable -> L80
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L80
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L80
            r2 = 0
        L6e:
            boolean r3 = r0.hasNext()     // Catch: java.lang.Throwable -> L80
            if (r3 == 0) goto L8f
            java.lang.Object r3 = r0.next()     // Catch: java.lang.Throwable -> L80
            int r5 = r2 + 1
            if (r2 >= 0) goto L82
            kotlin.collections.C41063f.m123537x()     // Catch: java.lang.Throwable -> L80
            goto L82
        L80:
            r7 = move-exception
            goto L93
        L82:
            l7.d0 r3 = (p401l7.AbstractC43159d0) r3     // Catch: java.lang.Throwable -> L80
            kotlin.collections.IndexedValue r6 = new kotlin.collections.IndexedValue     // Catch: java.lang.Throwable -> L80
            int r2 = r2 + r7
            r6.<init>(r2, r3)     // Catch: java.lang.Throwable -> L80
            r1.add(r6)     // Catch: java.lang.Throwable -> L80
            r2 = r5
            goto L6e
        L8f:
            r8.mo106786e(r4)
            return r1
        L93:
            r8.mo106786e(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p401l7.C43172k.m136236b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m136237c(@org.jetbrains.annotations.NotNull kotlin.collections.IndexedValue<? extends p401l7.AbstractC43159d0<T>> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof p401l7.C43172k.b
            if (r0 == 0) goto L13
            r0 = r7
            l7.k$b r0 = (p401l7.C43172k.b) r0
            int r1 = r0.f172472i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f172472i = r1
            goto L18
        L13:
            l7.k$b r0 = new l7.k$b
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f172470g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f172472i
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r5 = r0.f172469f
            iw3.a r5 = (iw3.InterfaceC35699a) r5
            java.lang.Object r6 = r0.f172468e
            kotlin.collections.IndexedValue r6 = (kotlin.collections.IndexedValue) r6
            java.lang.Object r0 = r0.f172467d
            l7.k r0 = (p401l7.C43172k) r0
            kotlin.ResultKt.m122984b(r7)
            r7 = r5
            r5 = r0
            goto L54
        L38:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L40:
            kotlin.ResultKt.m122984b(r7)
            iw3.a r7 = r5.lock
            r0.f172467d = r5
            r0.f172468e = r6
            r0.f172469f = r7
            r0.f172472i = r3
            java.lang.Object r0 = r7.mo106785d(r4, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            int r0 = r6.m123384c()     // Catch: java.lang.Throwable -> L6d
            r5.maxEventIndex = r0     // Catch: java.lang.Throwable -> L6d
            l7.l<T> r5 = r5.list     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r6 = r6.m123385d()     // Catch: java.lang.Throwable -> L6d
            l7.d0 r6 = (p401l7.AbstractC43159d0) r6     // Catch: java.lang.Throwable -> L6d
            r5.m136238a(r6)     // Catch: java.lang.Throwable -> L6d
            kotlin.Unit r5 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L6d
            r7.mo106786e(r4)
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        L6d:
            r5 = move-exception
            r7.mo106786e(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p401l7.C43172k.m136237c(kotlin.collections.IndexedValue, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

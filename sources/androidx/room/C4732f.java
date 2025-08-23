package androidx.room;

import android.os.CancellationSignal;
import androidx.room.C4750q;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p767y7.C84906b;
import xv3.C84078i;
import xv3.C84086k;
import xv3.C84106p;
import xv3.C84107p0;
import xv3.C84128u1;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: CoroutinesRoom.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Landroidx/room/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "room-ktx_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.room.f */
/* loaded from: classes12.dex */
public final class C4732f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CoroutinesRoom.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0087@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0087@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010JL\u0010\u0016\u001a\r\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u00150\u0014\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, m122960d2 = {"Landroidx/room/f$a;", "", "<init>", "()V", "R", "Landroidx/room/x;", "db", "", "inTransaction", "Ljava/util/concurrent/Callable;", "callable", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/room/x;ZLjava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/os/CancellationSignal;", "cancellationSignal", "b", "(Landroidx/room/x;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "tableNames", "Law3/i;", "Lkotlin/jvm/JvmSuppressWildcards;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/room/x;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Law3/i;", "room-ktx_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.room.f$a, reason: from kotlin metadata */
    public static final class Companion {

        /* JADX INFO: Add missing generic type declarations: [R] */
        /* compiled from: CoroutinesRoom.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\r\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"R", "Law3/j;", "Lkotlin/jvm/JvmSuppressWildcards;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.room.CoroutinesRoom$Companion$createFlow$1", m123675f = "CoroutinesRoom.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m123677m = "invokeSuspend")
        /* renamed from: androidx.room.f$a$a, reason: collision with other inner class name */
        public static final class C89270a<R> extends SuspendLambda implements Function2<InterfaceC5606j<R>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f26122d;

            /* renamed from: e */
            public /* synthetic */ Object f26123e;

            /* renamed from: f */
            public final /* synthetic */ boolean f26124f;

            /* renamed from: g */
            public final /* synthetic */ AbstractC4758x f26125g;

            /* renamed from: h */
            public final /* synthetic */ String[] f26126h;

            /* renamed from: i */
            public final /* synthetic */ Callable<R> f26127i;

            /* compiled from: CoroutinesRoom.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"R", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.room.CoroutinesRoom$Companion$createFlow$1$1", m123675f = "CoroutinesRoom.kt", m123676l = {137}, m123677m = "invokeSuspend")
            /* renamed from: androidx.room.f$a$a$a, reason: collision with other inner class name */
            public static final class C89271a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f26128d;

                /* renamed from: e */
                public /* synthetic */ Object f26129e;

                /* renamed from: f */
                public final /* synthetic */ boolean f26130f;

                /* renamed from: g */
                public final /* synthetic */ AbstractC4758x f26131g;

                /* renamed from: h */
                public final /* synthetic */ InterfaceC5606j<R> f26132h;

                /* renamed from: i */
                public final /* synthetic */ String[] f26133i;

                /* renamed from: j */
                public final /* synthetic */ Callable<R> f26134j;

                /* compiled from: CoroutinesRoom.kt */
                @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"R", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1", m123675f = "CoroutinesRoom.kt", m123676l = {128, 130}, m123677m = "invokeSuspend")
                /* renamed from: androidx.room.f$a$a$a$a, reason: collision with other inner class name */
                public static final class C89272a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public Object f26135d;

                    /* renamed from: e */
                    public int f26136e;

                    /* renamed from: f */
                    public final /* synthetic */ AbstractC4758x f26137f;

                    /* renamed from: g */
                    public final /* synthetic */ b f26138g;

                    /* renamed from: h */
                    public final /* synthetic */ InterfaceC88748g<Unit> f26139h;

                    /* renamed from: i */
                    public final /* synthetic */ Callable<R> f26140i;

                    /* renamed from: j */
                    public final /* synthetic */ InterfaceC88748g<R> f26141j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89272a(AbstractC4758x abstractC4758x, b bVar, InterfaceC88748g interfaceC88748g, Callable callable, InterfaceC88748g interfaceC88748g2, Continuation continuation) {
                        super(2, continuation);
                        this.f26137f = abstractC4758x;
                        this.f26138g = bVar;
                        this.f26139h = interfaceC88748g;
                        this.f26140i = callable;
                        this.f26141j = interfaceC88748g2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        return new C89272a(this.f26137f, this.f26138g, this.f26139h, this.f26140i, this.f26141j, continuation);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
                    
                        if (r4.mo136340t(r7, r6) == r0) goto L26;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
                    /* JADX WARN: Removed duplicated region for block: B:24:0x0053 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0012, B:18:0x003d, B:22:0x004b, B:24:0x0053, B:14:0x0025, B:17:0x0037), top: B:31:0x0008 }] */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0066 -> B:8:0x0015). Please report as a decompilation issue!!! */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
                        /*
                            r6 = this;
                            java.lang.Object r0 = du3.C23268a.m68194g()
                            int r1 = r6.f26136e
                            r2 = 2
                            r3 = 1
                            if (r1 == 0) goto L29
                            if (r1 == r3) goto L21
                            if (r1 != r2) goto L19
                            java.lang.Object r1 = r6.f26135d
                            zv3.i r1 = (zv3.InterfaceC88750i) r1
                            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L17
                        L15:
                            r7 = r1
                            goto L3d
                        L17:
                            r7 = move-exception
                            goto L77
                        L19:
                            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                            r6.<init>(r7)
                            throw r6
                        L21:
                            java.lang.Object r1 = r6.f26135d
                            zv3.i r1 = (zv3.InterfaceC88750i) r1
                            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L17
                            goto L4b
                        L29:
                            kotlin.ResultKt.m122984b(r7)
                            androidx.room.x r7 = r6.f26137f
                            androidx.room.q r7 = r7.getInvalidationTracker()
                            androidx.room.f$a$a$a$b r1 = r6.f26138g
                            r7.m22745c(r1)
                            zv3.g<kotlin.Unit> r7 = r6.f26139h     // Catch: java.lang.Throwable -> L17
                            zv3.i r7 = r7.iterator()     // Catch: java.lang.Throwable -> L17
                        L3d:
                            r6.f26135d = r7     // Catch: java.lang.Throwable -> L17
                            r6.f26136e = r3     // Catch: java.lang.Throwable -> L17
                            java.lang.Object r1 = r7.mo278881a(r6)     // Catch: java.lang.Throwable -> L17
                            if (r1 != r0) goto L48
                            goto L68
                        L48:
                            r5 = r1
                            r1 = r7
                            r7 = r5
                        L4b:
                            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L17
                            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L17
                            if (r7 == 0) goto L69
                            r1.next()     // Catch: java.lang.Throwable -> L17
                            java.util.concurrent.Callable<R> r7 = r6.f26140i     // Catch: java.lang.Throwable -> L17
                            java.lang.Object r7 = r7.call()     // Catch: java.lang.Throwable -> L17
                            zv3.g<R> r4 = r6.f26141j     // Catch: java.lang.Throwable -> L17
                            r6.f26135d = r1     // Catch: java.lang.Throwable -> L17
                            r6.f26136e = r2     // Catch: java.lang.Throwable -> L17
                            java.lang.Object r7 = r4.mo136340t(r7, r6)     // Catch: java.lang.Throwable -> L17
                            if (r7 != r0) goto L15
                        L68:
                            return r0
                        L69:
                            androidx.room.x r7 = r6.f26137f
                            androidx.room.q r7 = r7.getInvalidationTracker()
                            androidx.room.f$a$a$a$b r6 = r6.f26138g
                            r7.m22758p(r6)
                            kotlin.Unit r6 = kotlin.Unit.f159932a
                            return r6
                        L77:
                            androidx.room.x r0 = r6.f26137f
                            androidx.room.q r0 = r0.getInvalidationTracker()
                            androidx.room.f$a$a$a$b r6 = r6.f26138g
                            r0.m22758p(r6)
                            throw r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C4732f.Companion.C89270a.C89271a.C89272a.invokeSuspend(java.lang.Object):java.lang.Object");
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((C89272a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* compiled from: CoroutinesRoom.kt */
                @Metadata(m122959d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"androidx/room/f$a$a$a$b", "Landroidx/room/q$c;", "", "", "tables", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Set;)V", "room-ktx_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
                /* renamed from: androidx.room.f$a$a$a$b */
                public static final class b extends C4750q.c {

                    /* renamed from: b */
                    public final /* synthetic */ InterfaceC88748g<Unit> f26142b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(String[] strArr, InterfaceC88748g<Unit> interfaceC88748g) {
                        super(strArr);
                        this.f26142b = interfaceC88748g;
                    }

                    @Override // androidx.room.C4750q.c
                    /* renamed from: c */
                    public void mo22713c(@NotNull Set<String> tables) {
                        this.f26142b.mo136338j(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89271a(boolean z14, AbstractC4758x abstractC4758x, InterfaceC5606j<R> interfaceC5606j, String[] strArr, Callable<R> callable, Continuation<? super C89271a> continuation) {
                    super(2, continuation);
                    this.f26130f = z14;
                    this.f26131g = abstractC4758x;
                    this.f26132h = interfaceC5606j;
                    this.f26133i = strArr;
                    this.f26134j = callable;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    C89271a c89271a = new C89271a(this.f26130f, this.f26131g, this.f26132h, this.f26133i, this.f26134j, continuation);
                    c89271a.f26129e = obj;
                    return c89271a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    ContinuationInterceptor continuationInterceptorM22729b;
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f26128d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f26129e;
                        InterfaceC88748g interfaceC88748gM278926b = C88751j.m278926b(-1, null, null, 6, null);
                        b bVar = new b(this.f26133i, interfaceC88748gM278926b);
                        interfaceC88748gM278926b.mo136338j(Unit.f159932a);
                        C4739i0 c4739i0 = (C4739i0) interfaceC84103o0.getCoroutineContext().get(C4739i0.INSTANCE);
                        if (c4739i0 == null || (continuationInterceptorM22729b = c4739i0.getTransactionDispatcher()) == null) {
                            continuationInterceptorM22729b = this.f26130f ? C4734g.m22729b(this.f26131g) : C4734g.m22728a(this.f26131g);
                        }
                        InterfaceC88748g interfaceC88748gM278926b2 = C88751j.m278926b(0, null, null, 7, null);
                        C84086k.m264625d(interfaceC84103o0, continuationInterceptorM22729b, null, new C89272a(this.f26131g, bVar, interfaceC88748gM278926b, this.f26134j, interfaceC88748gM278926b2, null), 2, null);
                        InterfaceC5606j<R> interfaceC5606j = this.f26132h;
                        this.f26128d = 1;
                        if (C5608k.m25713z(interfaceC5606j, interfaceC88748gM278926b2, this) == objM68194g) {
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
                    return ((C89271a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89270a(boolean z14, AbstractC4758x abstractC4758x, String[] strArr, Callable<R> callable, Continuation<? super C89270a> continuation) {
                super(2, continuation);
                this.f26124f = z14;
                this.f26125g = abstractC4758x;
                this.f26126h = strArr;
                this.f26127i = callable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                C89270a c89270a = new C89270a(this.f26124f, this.f26125g, this.f26126h, this.f26127i, continuation);
                c89270a.f26123e = obj;
                return c89270a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC5606j<R> interfaceC5606j, Continuation<? super Unit> continuation) {
                return ((C89270a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f26122d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C89271a c89271a = new C89271a(this.f26124f, this.f26125g, (InterfaceC5606j) this.f26123e, this.f26126h, this.f26127i, null);
                    this.f26122d = 1;
                    if (C84107p0.m264718e(c89271a, this) == objM68194g) {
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
        }

        /* JADX INFO: Add missing generic type declarations: [R] */
        /* compiled from: CoroutinesRoom.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, m122960d2 = {"R", "Lxv3/o0;", "kotlin.jvm.PlatformType", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.room.CoroutinesRoom$Companion$execute$2", m123675f = "CoroutinesRoom.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: androidx.room.f$a$b */
        public static final class b<R> extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super R>, Object> {

            /* renamed from: d */
            public int f26143d;

            /* renamed from: e */
            public final /* synthetic */ Callable<R> f26144e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Callable<R> callable, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f26144e = callable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f26144e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f26143d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return this.f26144e.call();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super R> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: CoroutinesRoom.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "R", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.room.f$a$c */
        public static final class c extends Lambda implements Function1<Throwable, Unit> {

            /* renamed from: d */
            public final /* synthetic */ CancellationSignal f26145d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84046b2 f26146e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(CancellationSignal cancellationSignal, InterfaceC84046b2 interfaceC84046b2) {
                super(1);
                this.f26145d = cancellationSignal;
                this.f26146e = interfaceC84046b2;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
                invoke2(th4);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th4) {
                CancellationSignal cancellationSignal = this.f26145d;
                if (cancellationSignal != null) {
                    C84906b.m267124a(cancellationSignal);
                }
                InterfaceC84046b2.a.m264439a(this.f26146e, null, 1, null);
            }
        }

        /* compiled from: CoroutinesRoom.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"R", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.room.CoroutinesRoom$Companion$execute$4$job$1", m123675f = "CoroutinesRoom.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: androidx.room.f$a$d */
        public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f26147d;

            /* renamed from: e */
            public final /* synthetic */ Callable<R> f26148e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84098n<R> f26149f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public d(Callable<R> callable, InterfaceC84098n<? super R> interfaceC84098n, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f26148e = callable;
                this.f26149f = interfaceC84098n;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new d(this.f26148e, this.f26149f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f26147d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                try {
                    this.f26149f.resumeWith(Result.m122974b(this.f26148e.call()));
                } catch (Throwable th4) {
                    Continuation continuation = this.f26149f;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m122974b(ResultKt.m122983a(th4)));
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final <R> InterfaceC5604i<R> m22721a(@NotNull AbstractC4758x db4, boolean inTransaction, @NotNull String[] tableNames, @NotNull Callable<R> callable) {
            return C5608k.m25659J(new C89270a(inTransaction, db4, tableNames, callable, null));
        }

        @JvmStatic
        /* renamed from: b */
        public final <R> Object m22722b(@NotNull AbstractC4758x abstractC4758x, boolean z14, CancellationSignal cancellationSignal, @NotNull Callable<R> callable, @NotNull Continuation<? super R> continuation) {
            ContinuationInterceptor continuationInterceptorM22729b;
            if (abstractC4758x.isOpenInternal() && abstractC4758x.inTransaction()) {
                return callable.call();
            }
            C4739i0 c4739i0 = (C4739i0) continuation.getContext().get(C4739i0.INSTANCE);
            if (c4739i0 == null || (continuationInterceptorM22729b = c4739i0.getTransactionDispatcher()) == null) {
                continuationInterceptorM22729b = z14 ? C4734g.m22729b(abstractC4758x) : C4734g.m22728a(abstractC4758x);
            }
            ContinuationInterceptor continuationInterceptor = continuationInterceptorM22729b;
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            c84106p.mo106807O(new c(cancellationSignal, C84086k.m264625d(C84128u1.f346822d, continuationInterceptor, null, new d(callable, c84106p, null), 2, null)));
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u;
        }

        @JvmStatic
        /* renamed from: c */
        public final <R> Object m22723c(@NotNull AbstractC4758x abstractC4758x, boolean z14, @NotNull Callable<R> callable, @NotNull Continuation<? super R> continuation) {
            ContinuationInterceptor continuationInterceptorM22729b;
            if (abstractC4758x.isOpenInternal() && abstractC4758x.inTransaction()) {
                return callable.call();
            }
            C4739i0 c4739i0 = (C4739i0) continuation.getContext().get(C4739i0.INSTANCE);
            if (c4739i0 == null || (continuationInterceptorM22729b = c4739i0.getTransactionDispatcher()) == null) {
                continuationInterceptorM22729b = z14 ? C4734g.m22729b(abstractC4758x) : C4734g.m22728a(abstractC4758x);
            }
            return C84078i.m264606g(continuationInterceptorM22729b, new b(callable, null), continuation);
        }

        public Companion() {
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final <R> InterfaceC5604i<R> m22718a(@NotNull AbstractC4758x abstractC4758x, boolean z14, @NotNull String[] strArr, @NotNull Callable<R> callable) {
        return INSTANCE.m22721a(abstractC4758x, z14, strArr, callable);
    }

    @JvmStatic
    /* renamed from: b */
    public static final <R> Object m22719b(@NotNull AbstractC4758x abstractC4758x, boolean z14, CancellationSignal cancellationSignal, @NotNull Callable<R> callable, @NotNull Continuation<? super R> continuation) {
        return INSTANCE.m22722b(abstractC4758x, z14, cancellationSignal, callable, continuation);
    }

    @JvmStatic
    /* renamed from: c */
    public static final <R> Object m22720c(@NotNull AbstractC4758x abstractC4758x, boolean z14, @NotNull Callable<R> callable, @NotNull Continuation<? super R> continuation) {
        return INSTANCE.m22723c(abstractC4758x, z14, callable, continuation);
    }
}

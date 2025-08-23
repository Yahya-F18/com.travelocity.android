package jp3;

import android.content.Context;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.firebase.sessions.InterfaceC19420a;
import du3.C23268a;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p199e4.InterfaceC23924e;
import p229f4.C26335b;
import p260g4.C28857a;
import p278h4.AbstractC31320d;
import p278h4.C31317a;
import p278h4.C31321e;
import p278h4.C31322f;
import p278h4.C31323g;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: SessionDatastore.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0002\u0015\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, m122960d2 = {"Ljp3/x;", "Lcom/google/firebase/sessions/a;", "Landroid/content/Context;", "context", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "<init>", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)V", "", "sessionId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)V", "b", "()Ljava/lang/String;", "Lh4/d;", "preferences", "Ljp3/l;", "i", "(Lh4/d;)Ljp3/l;", "Landroid/content/Context;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/coroutines/CoroutineContext;", "Ljava/util/concurrent/atomic/AtomicReference;", "d", "Ljava/util/concurrent/atomic/AtomicReference;", "currentSessionFromDatastore", "Law3/i;", "e", "Law3/i;", "firebaseSessionDataFlow", PhoneLaunchActivity.TAG, "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jp3.x */
/* loaded from: classes10.dex */
public final class C37792x implements InterfaceC19420a {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    @NotNull
    public static final ReadOnlyProperty<Context, InterfaceC23924e<AbstractC31320d>> f145154g = C28857a.m85935b(C37791w.f145149a.m113163a(), new C26335b(b.f145162d), null, null, 12, null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext backgroundDispatcher;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<FirebaseSessionsData> currentSessionFromDatastore;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<FirebaseSessionsData> firebaseSessionDataFlow;

    /* compiled from: SessionDatastore.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.google.firebase.sessions.SessionDatastoreImpl$1", m123675f = "SessionDatastore.kt", m123676l = {82}, m123677m = "invokeSuspend")
    /* renamed from: jp3.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f145159d;

        /* compiled from: SessionDatastore.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ljp3/l;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljp3/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: jp3.x$a$a, reason: collision with other inner class name */
        public static final class C89850a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C37792x f145161d;

            public C89850a(C37792x c37792x) {
                this.f145161d = c37792x;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull FirebaseSessionsData firebaseSessionsData, @NotNull Continuation<? super Unit> continuation) {
                this.f145161d.currentSessionFromDatastore.set(firebaseSessionsData);
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C37792x.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f145159d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604i = C37792x.this.firebaseSessionDataFlow;
                C89850a c89850a = new C89850a(C37792x.this);
                this.f145159d = 1;
                if (interfaceC5604i.collect(c89850a, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SessionDatastore.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/datastore/core/CorruptionException;", "ex", "Lh4/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/datastore/core/CorruptionException;)Lh4/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: jp3.x$b */
    public static final class b extends Lambda implements Function1<CorruptionException, AbstractC31320d> {

        /* renamed from: d */
        public static final b f145162d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC31320d invoke(@NotNull CorruptionException ex4) {
            Intrinsics.checkNotNullParameter(ex4, "ex");
            Log.w("FirebaseSessionsRepo", "CorruptionException in sessions DataStore in " + C37790v.f145148a.m113162e() + '.', ex4);
            return C31321e.m93327a();
        }
    }

    /* compiled from: SessionDatastore.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ljp3/x$c;", "", "<init>", "()V", "Landroid/content/Context;", "Le4/e;", "Lh4/d;", "dataStore$delegate", "Lkotlin/properties/ReadOnlyProperty;", "b", "(Landroid/content/Context;)Le4/e;", "dataStore", "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: jp3.x$c, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ KProperty<Object>[] f145163a = {Reflection.m123849m(new PropertyReference2Impl(Companion.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final InterfaceC23924e<AbstractC31320d> m113175b(Context context) {
            return (InterfaceC23924e) C37792x.f145154g.getValue(context, f145163a[0]);
        }

        public Companion() {
        }
    }

    /* compiled from: SessionDatastore.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljp3/x$d;", "", "<init>", "()V", "Lh4/d$a;", "", "b", "Lh4/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lh4/d$a;", "SESSION_ID", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: jp3.x$d */
    public static final class d {

        /* renamed from: a */
        @NotNull
        public static final d f145164a = new d();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final AbstractC31320d.a<String> SESSION_ID = C31322f.m93334f("session_id");

        @NotNull
        /* renamed from: a */
        public final AbstractC31320d.a<String> m113176a() {
            return SESSION_ID;
        }
    }

    /* compiled from: SessionDatastore.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "Lh4/d;", "", "exception", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.google.firebase.sessions.SessionDatastoreImpl$firebaseSessionDataFlow$1", m123675f = "SessionDatastore.kt", m123676l = {76}, m123677m = "invokeSuspend")
    /* renamed from: jp3.x$e */
    public static final class e extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC31320d>, Throwable, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f145166d;

        /* renamed from: e */
        public /* synthetic */ Object f145167e;

        /* renamed from: f */
        public /* synthetic */ Object f145168f;

        public e(Continuation<? super e> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(@NotNull InterfaceC5606j<? super AbstractC31320d> interfaceC5606j, @NotNull Throwable th4, Continuation<? super Unit> continuation) {
            e eVar = new e(continuation);
            eVar.f145167e = interfaceC5606j;
            eVar.f145168f = th4;
            return eVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f145166d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f145167e;
                Log.e("FirebaseSessionsRepo", "Error reading stored session data.", (Throwable) this.f145168f);
                AbstractC31320d abstractC31320dM93327a = C31321e.m93327a();
                this.f145167e = null;
                this.f145166d = 1;
                if (interfaceC5606j.emit(abstractC31320dM93327a, this) == objM68194g) {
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

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jp3.x$f */
    public static final class f implements InterfaceC5604i<FirebaseSessionsData> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f145169d;

        /* renamed from: e */
        public final /* synthetic */ C37792x f145170e;

        /* compiled from: Emitters.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: jp3.x$f$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f145171d;

            /* renamed from: e */
            public final /* synthetic */ C37792x f145172e;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2", m123675f = "SessionDatastore.kt", m123676l = {223}, m123677m = "emit")
            @SourceDebugExtension
            /* renamed from: jp3.x$f$a$a, reason: collision with other inner class name */
            public static final class C89851a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f145173d;

                /* renamed from: e */
                public int f145174e;

                public C89851a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f145173d = obj;
                    this.f145174e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, C37792x c37792x) {
                this.f145171d = interfaceC5606j;
                this.f145172e = c37792x;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof jp3.C37792x.f.a.C89851a
                    if (r0 == 0) goto L13
                    r0 = r6
                    jp3.x$f$a$a r0 = (jp3.C37792x.f.a.C89851a) r0
                    int r1 = r0.f145174e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f145174e = r1
                    goto L18
                L13:
                    jp3.x$f$a$a r0 = new jp3.x$f$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f145173d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f145174e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L47
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r6 = r4.f145171d
                    h4.d r5 = (p278h4.AbstractC31320d) r5
                    jp3.x r4 = r4.f145172e
                    jp3.l r4 = jp3.C37792x.m113170h(r4, r5)
                    r0.f145174e = r3
                    java.lang.Object r4 = r6.emit(r4, r0)
                    if (r4 != r1) goto L47
                    return r1
                L47:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: jp3.C37792x.f.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public f(InterfaceC5604i interfaceC5604i, C37792x c37792x) {
            this.f145169d = interfaceC5604i;
            this.f145170e = c37792x;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(@NotNull InterfaceC5606j<? super FirebaseSessionsData> interfaceC5606j, @NotNull Continuation continuation) {
            Object objCollect = this.f145169d.collect(new a(interfaceC5606j, this.f145170e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: SessionDatastore.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.google.firebase.sessions.SessionDatastoreImpl$updateSessionId$1", m123675f = "SessionDatastore.kt", m123676l = {89}, m123677m = "invokeSuspend")
    /* renamed from: jp3.x$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f145176d;

        /* renamed from: f */
        public final /* synthetic */ String f145178f;

        /* compiled from: SessionDatastore.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lh4/a;", "preferences", "", "<anonymous>", "(Lh4/a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "com.google.firebase.sessions.SessionDatastoreImpl$updateSessionId$1$1", m123675f = "SessionDatastore.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: jp3.x$g$a */
        public static final class a extends SuspendLambda implements Function2<C31317a, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f145179d;

            /* renamed from: e */
            public /* synthetic */ Object f145180e;

            /* renamed from: f */
            public final /* synthetic */ String f145181f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f145181f = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f145181f, continuation);
                aVar.f145180e = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull C31317a c31317a, Continuation<? super Unit> continuation) {
                return ((a) create(c31317a, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f145179d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                ((C31317a) this.f145180e).m93317j(d.f145164a.m113176a(), this.f145181f);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f145178f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C37792x.this.new g(this.f145178f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f145176d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC23924e interfaceC23924eM113175b = C37792x.INSTANCE.m113175b(C37792x.this.context);
                    a aVar = new a(this.f145178f, null);
                    this.f145176d = 1;
                    if (C31323g.m93336a(interfaceC23924eM113175b, aVar, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
            } catch (IOException e14) {
                Log.w("FirebaseSessionsRepo", "Failed to update session Id: " + e14);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C37792x(@NotNull Context context, @NotNull CoroutineContext backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.context = context;
        this.backgroundDispatcher = backgroundDispatcher;
        this.currentSessionFromDatastore = new AtomicReference<>();
        this.firebaseSessionDataFlow = new f(C5608k.m25688g(INSTANCE.m113175b(context).getData(), new e(null)), this);
        C84086k.m264625d(C84107p0.m264714a(backgroundDispatcher), null, null, new a(null), 3, null);
    }

    @Override // com.google.firebase.sessions.InterfaceC19420a
    /* renamed from: a */
    public void mo53874a(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C84086k.m264625d(C84107p0.m264714a(this.backgroundDispatcher), null, null, new g(sessionId, null), 3, null);
    }

    @Override // com.google.firebase.sessions.InterfaceC19420a
    /* renamed from: b */
    public String mo53875b() {
        FirebaseSessionsData firebaseSessionsData = this.currentSessionFromDatastore.get();
        if (firebaseSessionsData != null) {
            return firebaseSessionsData.getSessionId();
        }
        return null;
    }

    /* renamed from: i */
    public final FirebaseSessionsData m113171i(AbstractC31320d preferences) {
        return new FirebaseSessionsData((String) preferences.mo93311b(d.f145164a.m113176a()));
    }
}

package androidx.compose.p019ui.platform;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p760y0.AbstractC84454k;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: GlobalSnapshotManager.android.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/platform/k1;", "", "<init>", "()V", "", "b", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "started", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "sent", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.k1 */
/* loaded from: classes.dex */
public final class C3488k1 {

    /* renamed from: a */
    @NotNull
    public static final C3488k1 f19600a = new C3488k1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean started = new AtomicBoolean(false);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean sent = new AtomicBoolean(false);

    /* renamed from: d */
    public static final int f19603d = 8;

    /* compiled from: GlobalSnapshotManager.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1", m123675f = "GlobalSnapshotManager.android.kt", m123676l = {67}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.platform.k1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f19604d;

        /* renamed from: e */
        public Object f19605e;

        /* renamed from: f */
        public int f19606f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC88748g<Unit> f19607g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC88748g<Unit> interfaceC88748g, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f19607g = interfaceC88748g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f19607g, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0037 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0040 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:17:0x0038, B:19:0x0040, B:14:0x002b, B:20:0x0054, B:13:0x0026), top: B:27:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:17:0x0038, B:19:0x0040, B:14:0x002b, B:20:0x0054, B:13:0x0026), top: B:27:0x0007 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0035 -> B:17:0x0038). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f19606f
                r2 = 1
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                java.lang.Object r1 = r5.f19605e
                zv3.i r1 = (zv3.InterfaceC88750i) r1
                java.lang.Object r3 = r5.f19604d
                zv3.v r3 = (zv3.InterfaceC88763v) r3
                kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L17
                goto L38
            L17:
                r5 = move-exception
                goto L5d
            L19:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L21:
                kotlin.ResultKt.m122984b(r6)
                zv3.g<kotlin.Unit> r3 = r5.f19607g
                zv3.i r6 = r3.iterator()     // Catch: java.lang.Throwable -> L17
                r1 = r6
            L2b:
                r5.f19604d = r3     // Catch: java.lang.Throwable -> L17
                r5.f19605e = r1     // Catch: java.lang.Throwable -> L17
                r5.f19606f = r2     // Catch: java.lang.Throwable -> L17
                java.lang.Object r6 = r1.mo278881a(r5)     // Catch: java.lang.Throwable -> L17
                if (r6 != r0) goto L38
                return r0
            L38:
                java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L17
                boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L17
                if (r6 == 0) goto L54
                java.lang.Object r6 = r1.next()     // Catch: java.lang.Throwable -> L17
                kotlin.Unit r6 = (kotlin.Unit) r6     // Catch: java.lang.Throwable -> L17
                java.util.concurrent.atomic.AtomicBoolean r6 = androidx.compose.p019ui.platform.C3488k1.m15108a()     // Catch: java.lang.Throwable -> L17
                r4 = 0
                r6.set(r4)     // Catch: java.lang.Throwable -> L17
                y0.k$a r6 = p760y0.AbstractC84454k.INSTANCE     // Catch: java.lang.Throwable -> L17
                r6.m265776n()     // Catch: java.lang.Throwable -> L17
                goto L2b
            L54:
                kotlin.Unit r5 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L17
                r5 = 0
                zv3.C88755n.m278954a(r3, r5)
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            L5d:
                throw r5     // Catch: java.lang.Throwable -> L5e
            L5e:
                r6 = move-exception
                zv3.C88755n.m278954a(r3, r5)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3488k1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GlobalSnapshotManager.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.k1$b */
    public static final class b extends Lambda implements Function1<Object, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC88748g<Unit> f19608d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC88748g<Unit> interfaceC88748g) {
            super(1);
            this.f19608d = interfaceC88748g;
        }

        /* renamed from: a */
        public final void m15110a(@NotNull Object obj) {
            if (C3488k1.sent.compareAndSet(false, true)) {
                this.f19608d.mo136338j(Unit.f159932a);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m15110a(obj);
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public final void m15109b() {
        if (started.compareAndSet(false, true)) {
            InterfaceC88748g interfaceC88748gM278926b = C88751j.m278926b(1, null, null, 6, null);
            C84086k.m264625d(C84107p0.m264714a(C3497m0.INSTANCE.m15156b()), null, null, new a(interfaceC88748gM278926b, null), 3, null);
            AbstractC84454k.INSTANCE.m265774k(new b(interfaceC88748gM278926b));
        }
    }
}

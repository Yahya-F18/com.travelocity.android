package jp3;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.firebase.FirebaseApp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lp3.C44546f;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: FirebaseSessions.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Ljp3/k;", "", "Lcom/google/firebase/FirebaseApp;", "firebaseApp", "Llp3/f;", "settings", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "Ljp3/e0;", "lifecycleServiceBinder", "<init>", "(Lcom/google/firebase/FirebaseApp;Llp3/f;Lkotlin/coroutines/CoroutineContext;Ljp3/e0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/google/firebase/FirebaseApp;", "b", "Llp3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: jp3.k */
/* loaded from: classes10.dex */
public final class C37779k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FirebaseApp firebaseApp;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C44546f settings;

    /* compiled from: FirebaseSessions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.google.firebase.sessions.FirebaseSessions$1", m123675f = "FirebaseSessions.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS, 49}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: jp3.k$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f145126d;

        /* renamed from: f */
        public final /* synthetic */ CoroutineContext f145128f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC37769e0 f145129g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoroutineContext coroutineContext, InterfaceC37769e0 interfaceC37769e0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f145128f = coroutineContext;
            this.f145129g = interfaceC37769e0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C37779k.this.new a(this.f145128f, this.f145129g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        
            if (r6.m140167g(r5) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f145126d
                java.lang.String r2 = "FirebaseSessions"
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                kotlin.ResultKt.m122984b(r6)
                goto L69
            L14:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1c:
                kotlin.ResultKt.m122984b(r6)
                goto L2e
            L20:
                kotlin.ResultKt.m122984b(r6)
                kp3.a r6 = kp3.C41542a.f165091a
                r5.f145126d = r4
                java.lang.Object r6 = r6.m130906c(r5)
                if (r6 != r0) goto L2e
                goto L68
            L2e:
                java.util.Map r6 = (java.util.Map) r6
                java.util.Collection r6 = r6.values()
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                boolean r1 = r6 instanceof java.util.Collection
                if (r1 == 0) goto L44
                r1 = r6
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L44
                goto L9b
            L44:
                java.util.Iterator r6 = r6.iterator()
            L48:
                boolean r1 = r6.hasNext()
                if (r1 == 0) goto L9b
                java.lang.Object r1 = r6.next()
                kp3.b r1 = (kp3.InterfaceC41543b) r1
                boolean r1 = r1.mo130911a()
                if (r1 == 0) goto L48
                jp3.k r6 = jp3.C37779k.this
                lp3.f r6 = jp3.C37779k.m113148b(r6)
                r5.f145126d = r3
                java.lang.Object r6 = r6.m140167g(r5)
                if (r6 != r0) goto L69
            L68:
                return r0
            L69:
                jp3.k r6 = jp3.C37779k.this
                lp3.f r6 = jp3.C37779k.m113148b(r6)
                boolean r6 = r6.m140164d()
                if (r6 != 0) goto L7b
                java.lang.String r5 = "Sessions SDK disabled. Not listening to lifecycle events."
                android.util.Log.d(r2, r5)
                goto La0
            L7b:
                jp3.d0 r6 = new jp3.d0
                kotlin.coroutines.CoroutineContext r0 = r5.f145128f
                r6.<init>(r0)
                jp3.e0 r0 = r5.f145129g
                r6.m113127i(r0)
                jp3.g0 r0 = jp3.C37773g0.f145115d
                r0.m113144a(r6)
                jp3.k r5 = jp3.C37779k.this
                com.google.firebase.FirebaseApp r5 = jp3.C37779k.m113147a(r5)
                jp3.j r6 = new jp3.j
                r6.<init>()
                r5.m53253h(r6)
                goto La0
            L9b:
                java.lang.String r5 = "No Sessions subscribers. Not listening to lifecycle events."
                android.util.Log.d(r2, r5)
            La0:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: jp3.C37779k.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C37779k(@NotNull FirebaseApp firebaseApp, @NotNull C44546f settings, @NotNull CoroutineContext backgroundDispatcher, @NotNull InterfaceC37769e0 lifecycleServiceBinder) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(lifecycleServiceBinder, "lifecycleServiceBinder");
        this.firebaseApp = firebaseApp;
        this.settings = settings;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions SDK.");
        Context applicationContext = firebaseApp.m53256k().getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(C37773g0.f145115d);
            C84086k.m264625d(C84107p0.m264714a(backgroundDispatcher), null, null, new a(backgroundDispatcher, lifecycleServiceBinder, null), 3, null);
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}

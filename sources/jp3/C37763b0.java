package jp3;

import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.firebase.FirebaseApp;
import com.google.firebase.sessions.InterfaceC19421b;
import ho3.InterfaceC32558g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lp3.C44546f;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: SessionFirelogPublisher.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0011B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0017H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, m122960d2 = {"Ljp3/b0;", "Lcom/google/firebase/sessions/b;", "Lcom/google/firebase/FirebaseApp;", "firebaseApp", "Lho3/g;", "firebaseInstallations", "Llp3/f;", "sessionSettings", "Ljp3/h;", "eventGDTLogger", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "<init>", "(Lcom/google/firebase/FirebaseApp;Lho3/g;Llp3/f;Ljp3/h;Lkotlin/coroutines/CoroutineContext;)V", "Ljp3/y;", "sessionDetails", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljp3/y;)V", "Ljp3/z;", "sessionEvent", "g", "(Ljp3/z;)V", "", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "()Z", "b", "Lcom/google/firebase/FirebaseApp;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lho3/g;", "d", "Llp3/f;", "e", "Ljp3/h;", PhoneLaunchActivity.TAG, "Lkotlin/coroutines/CoroutineContext;", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: jp3.b0 */
/* loaded from: classes10.dex */
public final class C37763b0 implements InterfaceC19421b {

    /* renamed from: h */
    public static final double f145024h = Math.random();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FirebaseApp firebaseApp;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32558g firebaseInstallations;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C44546f sessionSettings;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC37774h eventGDTLogger;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext backgroundDispatcher;

    /* compiled from: SessionFirelogPublisher.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1", m123675f = "SessionFirelogPublisher.kt", m123676l = {Constants.MERCH_WEB_VIEW_REQUEST_CODE, 64, TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: jp3.b0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f145030d;

        /* renamed from: e */
        public Object f145031e;

        /* renamed from: f */
        public Object f145032f;

        /* renamed from: g */
        public Object f145033g;

        /* renamed from: h */
        public Object f145034h;

        /* renamed from: i */
        public Object f145035i;

        /* renamed from: j */
        public int f145036j;

        /* renamed from: l */
        public final /* synthetic */ SessionDetails f145038l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SessionDetails sessionDetails, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f145038l = sessionDetails;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C37763b0.this.new b(this.f145038l, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.f145036j
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L45
                if (r1 == r4) goto L41
                if (r1 == r3) goto L3d
                if (r1 != r2) goto L35
                java.lang.Object r0 = r8.f145035i
                lp3.f r0 = (lp3.C44546f) r0
                java.lang.Object r1 = r8.f145034h
                jp3.y r1 = (jp3.SessionDetails) r1
                java.lang.Object r2 = r8.f145033g
                com.google.firebase.FirebaseApp r2 = (com.google.firebase.FirebaseApp) r2
                java.lang.Object r3 = r8.f145032f
                jp3.a0 r3 = (jp3.C37761a0) r3
                java.lang.Object r4 = r8.f145031e
                jp3.b0 r4 = (jp3.C37763b0) r4
                java.lang.Object r8 = r8.f145030d
                jp3.s r8 = (jp3.C37787s) r8
                kotlin.ResultKt.m122984b(r9)
                r7 = r3
                r3 = r0
                r0 = r7
                r7 = r2
                r2 = r1
                r1 = r7
            L32:
                r7 = r4
                goto L9c
            L35:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3d:
                kotlin.ResultKt.m122984b(r9)
                goto L6c
            L41:
                kotlin.ResultKt.m122984b(r9)
                goto L53
            L45:
                kotlin.ResultKt.m122984b(r9)
                jp3.b0 r9 = jp3.C37763b0.this
                r8.f145036j = r4
                java.lang.Object r9 = jp3.C37763b0.m113101f(r9, r8)
                if (r9 != r0) goto L53
                goto L94
            L53:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto Lae
                jp3.s$a r9 = jp3.C37787s.INSTANCE
                jp3.b0 r1 = jp3.C37763b0.this
                ho3.g r1 = jp3.C37763b0.m113099d(r1)
                r8.f145036j = r3
                java.lang.Object r9 = r9.m113152a(r1, r8)
                if (r9 != r0) goto L6c
                goto L94
            L6c:
                jp3.s r9 = (jp3.C37787s) r9
                jp3.b0 r4 = jp3.C37763b0.this
                jp3.a0 r3 = jp3.C37761a0.f145015a
                com.google.firebase.FirebaseApp r1 = jp3.C37763b0.m113098c(r4)
                jp3.y r5 = r8.f145038l
                jp3.b0 r6 = jp3.C37763b0.this
                lp3.f r6 = jp3.C37763b0.m113100e(r6)
                kp3.a r7 = kp3.C41542a.f165091a
                r8.f145030d = r9
                r8.f145031e = r4
                r8.f145032f = r3
                r8.f145033g = r1
                r8.f145034h = r5
                r8.f145035i = r6
                r8.f145036j = r2
                java.lang.Object r8 = r7.m130906c(r8)
                if (r8 != r0) goto L95
            L94:
                return r0
            L95:
                r0 = r9
                r9 = r8
                r8 = r0
                r0 = r3
                r2 = r5
                r3 = r6
                goto L32
            L9c:
                r4 = r9
                java.util.Map r4 = (java.util.Map) r4
                java.lang.String r5 = r8.getFid()
                java.lang.String r6 = r8.getAuthToken()
                jp3.z r8 = r0.m113087a(r1, r2, r3, r4, r5, r6)
                jp3.C37763b0.m113097b(r7, r8)
            Lae:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: jp3.C37763b0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SessionFirelogPublisher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.google.firebase.sessions.SessionFirelogPublisherImpl", m123675f = "SessionFirelogPublisher.kt", m123676l = {94}, m123677m = "shouldLogSession")
    /* renamed from: jp3.b0$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f145039d;

        /* renamed from: e */
        public /* synthetic */ Object f145040e;

        /* renamed from: g */
        public int f145042g;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f145040e = obj;
            this.f145042g |= Integer.MIN_VALUE;
            return C37763b0.this.m113104i(this);
        }
    }

    public C37763b0(@NotNull FirebaseApp firebaseApp, @NotNull InterfaceC32558g firebaseInstallations, @NotNull C44546f sessionSettings, @NotNull InterfaceC37774h eventGDTLogger, @NotNull CoroutineContext backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(firebaseInstallations, "firebaseInstallations");
        Intrinsics.checkNotNullParameter(sessionSettings, "sessionSettings");
        Intrinsics.checkNotNullParameter(eventGDTLogger, "eventGDTLogger");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.firebaseApp = firebaseApp;
        this.firebaseInstallations = firebaseInstallations;
        this.sessionSettings = sessionSettings;
        this.eventGDTLogger = eventGDTLogger;
        this.backgroundDispatcher = backgroundDispatcher;
    }

    @Override // com.google.firebase.sessions.InterfaceC19421b
    /* renamed from: a */
    public void mo53877a(@NotNull SessionDetails sessionDetails) {
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        C84086k.m264625d(C84107p0.m264714a(this.backgroundDispatcher), null, null, new b(sessionDetails, null), 3, null);
    }

    /* renamed from: g */
    public final void m113102g(SessionEvent sessionEvent) {
        try {
            this.eventGDTLogger.mo113142a(sessionEvent);
            Log.d("SessionFirelogPublisher", "Successfully logged Session Start event.");
        } catch (RuntimeException e14) {
            Log.e("SessionFirelogPublisher", "Error logging Session Start event to DataTransport: ", e14);
        }
    }

    /* renamed from: h */
    public final boolean m113103h() {
        return f145024h <= this.sessionSettings.m140162b();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m113104i(kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof jp3.C37763b0.c
            if (r0 == 0) goto L13
            r0 = r6
            jp3.b0$c r0 = (jp3.C37763b0.c) r0
            int r1 = r0.f145042g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f145042g = r1
            goto L18
        L13:
            jp3.b0$c r0 = new jp3.b0$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f145040e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f145042g
            java.lang.String r3 = "SessionFirelogPublisher"
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            java.lang.Object r5 = r0.f145039d
            jp3.b0 r5 = (jp3.C37763b0) r5
            kotlin.ResultKt.m122984b(r6)
            goto L4c
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.m122984b(r6)
            java.lang.String r6 = "Data Collection is enabled for at least one Subscriber"
            android.util.Log.d(r3, r6)
            lp3.f r6 = r5.sessionSettings
            r0.f145039d = r5
            r0.f145042g = r4
            java.lang.Object r6 = r6.m140167g(r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            lp3.f r6 = r5.sessionSettings
            boolean r6 = r6.m140164d()
            r0 = 0
            if (r6 != 0) goto L5f
            java.lang.String r5 = "Sessions SDK disabled. Events will not be sent."
            android.util.Log.d(r3, r5)
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r0)
            return r5
        L5f:
            boolean r5 = r5.m113103h()
            if (r5 != 0) goto L6f
            java.lang.String r5 = "Sessions SDK has dropped this session due to sampling."
            android.util.Log.d(r3, r5)
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r0)
            return r5
        L6f:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jp3.C37763b0.m113104i(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

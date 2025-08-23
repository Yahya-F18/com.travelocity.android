package com.expedia.bookings.androidcommon.ads;

import android.content.Context;
import com.expedia.account.presenter.Presenter;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: AdvertisingIdUtils.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdUtils;", "", "<init>", "()V", "TAG", "", "sIDFA", "sIsAdTrackingLimited", "", "loadIDFA", "", "context", "Landroid/content/Context;", "callback", "Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdUtils$OnIDFALoaded;", "getIDFA", "OnIDFALoaded", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AdvertisingIdUtils {

    @NotNull
    private static final String TAG = "TrackingUtils";
    private static String sIDFA;

    @NotNull
    public static final AdvertisingIdUtils INSTANCE = new AdvertisingIdUtils();
    private static boolean sIsAdTrackingLimited = true;
    public static final int $stable = 8;

    /* compiled from: AdvertisingIdUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdUtils$OnIDFALoaded;", "", "onIDFALoaded", "", "idfa", "", "onIDFAFailed", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface OnIDFALoaded {
        void onIDFAFailed();

        void onIDFALoaded(String idfa);
    }

    /* compiled from: AdvertisingIdUtils.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1", m123675f = "AdvertisingIdUtils.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME, 40, 46}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1 */
    public static final class C100121 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OnIDFALoaded $callback;
        final /* synthetic */ Context $context;
        int label;

        /* compiled from: AdvertisingIdUtils.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1$1", m123675f = "AdvertisingIdUtils.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ OnIDFALoaded $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OnIDFALoaded onIDFALoaded, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$callback = onIDFALoaded;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.$callback.onIDFALoaded(AdvertisingIdUtils.sIDFA);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AdvertisingIdUtils.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1$2", m123675f = "AdvertisingIdUtils.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ OnIDFALoaded $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(OnIDFALoaded onIDFALoaded, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$callback = onIDFALoaded;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.$callback.onIDFAFailed();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AdvertisingIdUtils.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1$3", m123675f = "AdvertisingIdUtils.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ OnIDFALoaded $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(OnIDFALoaded onIDFALoaded, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$callback = onIDFALoaded;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.$callback.onIDFAFailed();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C100121(Context context, OnIDFALoaded onIDFALoaded, Continuation<? super C100121> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$callback = onIDFALoaded;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C100121(this.$context, this.$callback, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
        
            if (xv3.C84078i.m264606g(r7, r1, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
        
            if (xv3.C84078i.m264606g(r7, r1, r6) != r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L26
                if (r1 == r4) goto L1f
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r7)
                goto La0
            L17:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1f:
                kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Exception -> L24
                goto La0
            L24:
                r7 = move-exception
                goto L7f
            L26:
                kotlin.ResultKt.m122984b(r7)
                com.google.android.gms.common.GoogleApiAvailability r7 = com.google.android.gms.common.GoogleApiAvailability.getInstance()     // Catch: java.lang.Exception -> L24
                android.content.Context r1 = r6.$context     // Catch: java.lang.Exception -> L24
                int r7 = r7.isGooglePlayServicesAvailable(r1)     // Catch: java.lang.Exception -> L24
                if (r7 != 0) goto L64
                android.content.Context r7 = r6.$context     // Catch: java.lang.Exception -> L24
                com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r7 = com.google.android.gms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(r7)     // Catch: java.lang.Exception -> L24
                java.lang.String r1 = "getAdvertisingIdInfo(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1)     // Catch: java.lang.Exception -> L24
                com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils r1 = com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils.INSTANCE     // Catch: java.lang.Exception -> L24
                java.lang.String r1 = r7.getId()     // Catch: java.lang.Exception -> L24
                com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils.access$setSIDFA$p(r1)     // Catch: java.lang.Exception -> L24
                boolean r7 = r7.isLimitAdTrackingEnabled()     // Catch: java.lang.Exception -> L24
                com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils.access$setSIsAdTrackingLimited$p(r7)     // Catch: java.lang.Exception -> L24
                xv3.k2 r7 = xv3.C84060e1.m264496c()     // Catch: java.lang.Exception -> L24
                com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1$1 r1 = new com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1$1     // Catch: java.lang.Exception -> L24
                com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$OnIDFALoaded r3 = r6.$callback     // Catch: java.lang.Exception -> L24
                r1.<init>(r3, r5)     // Catch: java.lang.Exception -> L24
                r6.label = r4     // Catch: java.lang.Exception -> L24
                java.lang.Object r6 = xv3.C84078i.m264606g(r7, r1, r6)     // Catch: java.lang.Exception -> L24
                if (r6 != r0) goto La0
                goto L9f
            L64:
                com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils.access$setSIDFA$p(r5)     // Catch: java.lang.Exception -> L24
                r7 = 0
                com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils.access$setSIsAdTrackingLimited$p(r7)     // Catch: java.lang.Exception -> L24
                xv3.k2 r7 = xv3.C84060e1.m264496c()     // Catch: java.lang.Exception -> L24
                com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1$2 r1 = new com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1$2     // Catch: java.lang.Exception -> L24
                com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$OnIDFALoaded r4 = r6.$callback     // Catch: java.lang.Exception -> L24
                r1.<init>(r4, r5)     // Catch: java.lang.Exception -> L24
                r6.label = r3     // Catch: java.lang.Exception -> L24
                java.lang.Object r6 = xv3.C84078i.m264606g(r7, r1, r6)     // Catch: java.lang.Exception -> L24
                if (r6 != r0) goto La0
                goto L9f
            L7f:
                java.lang.String r7 = r7.getMessage()
                if (r7 != 0) goto L87
                java.lang.String r7 = "Error loading IDFA"
            L87:
                java.lang.String r1 = "TrackingUtils"
                com.expedia.bookings.androidcommon.utils.Log.m40556e(r1, r7)
                xv3.k2 r7 = xv3.C84060e1.m264496c()
                com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1$3 r1 = new com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$loadIDFA$1$3
                com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils$OnIDFALoaded r3 = r6.$callback
                r1.<init>(r3, r5)
                r6.label = r2
                java.lang.Object r6 = xv3.C84078i.m264606g(r7, r1, r6)
                if (r6 != r0) goto La0
            L9f:
                return r0
            La0:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.ads.AdvertisingIdUtils.C100121.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C100121) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    private AdvertisingIdUtils() {
    }

    @JvmStatic
    public static final String getIDFA() {
        if (sIsAdTrackingLimited) {
            return null;
        }
        return sIDFA;
    }

    @JvmStatic
    public static final void loadIDFA(@NotNull Context context, @NotNull OnIDFALoaded callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new C100121(context, callback, null), 3, null);
    }
}

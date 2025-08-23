package com.expedia.bookings.analyticsServiceUtils;

import com.expedia.bookings.utils.Constants;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: AnalyticsTrackingUtils.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u00112\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\u0004\b\u0014\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00112\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR*\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u0013R(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010\u0013R(\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010\u001f\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010!R&\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010\u001f\u0012\u0004\b-\u0010)\u001a\u0004\b,\u0010!¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/analyticsServiceUtils/AnalyticsTrackingUtils;", "", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "firebaseAnalytics", "Lcom/google/android/gms/appset/AppSetIdClient;", "appSetIdClient", "Lcom/expedia/bookings/analyticsServiceUtils/AdvertisingIdClientHelper;", "gAidClient", "", "isGoogleApiAvailableResultCode", "Lxv3/k0;", "coroutineDispatcher", "<init>", "(Lcom/google/firebase/analytics/FirebaseAnalytics;Lcom/google/android/gms/appset/AppSetIdClient;Lcom/expedia/bookings/analyticsServiceUtils/AdvertisingIdClientHelper;ZLxv3/k0;)V", "Lcom/google/android/gms/tasks/OnSuccessListener;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setAppSetIdSuccessListener", "(Lcom/google/android/gms/tasks/OnSuccessListener;)V", "setAppInstanceIdSuccessListener", "onGAIDSuccessListener", "getGoogleAdvertisingId", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "Lcom/google/android/gms/appset/AppSetIdClient;", "Lcom/expedia/bookings/analyticsServiceUtils/AdvertisingIdClientHelper;", "Z", "Lxv3/k0;", "TAG", "Ljava/lang/String;", "appInstanceIdListener", "Lcom/google/android/gms/tasks/OnSuccessListener;", "getAppInstanceIdListener", "()Lcom/google/android/gms/tasks/OnSuccessListener;", "setAppInstanceIdListener", "appSetIdListener", "getAppSetIdListener", "setAppSetIdListener", "onAppInstanceIdSuccessListener", "getOnAppInstanceIdSuccessListener", "getOnAppInstanceIdSuccessListener$annotations", "()V", "Lcom/google/android/gms/appset/AppSetIdInfo;", "onAppSetIdSuccessListener", "getOnAppSetIdSuccessListener", "getOnAppSetIdSuccessListener$annotations", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AnalyticsTrackingUtils {
    public static final int $stable = 8;

    @NotNull
    private final String TAG;
    public OnSuccessListener<String> appInstanceIdListener;

    @NotNull
    private final AppSetIdClient appSetIdClient;
    public OnSuccessListener<String> appSetIdListener;

    @NotNull
    private final AbstractC84087k0 coroutineDispatcher;

    @NotNull
    private final FirebaseAnalytics firebaseAnalytics;

    @NotNull
    private final AdvertisingIdClientHelper gAidClient;
    private final boolean isGoogleApiAvailableResultCode;

    @NotNull
    private final OnSuccessListener<String> onAppInstanceIdSuccessListener;

    @NotNull
    private final OnSuccessListener<AppSetIdInfo> onAppSetIdSuccessListener;

    /* compiled from: AnalyticsTrackingUtils.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.analyticsServiceUtils.AnalyticsTrackingUtils$getGoogleAdvertisingId$1", m123675f = "AnalyticsTrackingUtils.kt", m123676l = {Constants.MERCH_WEB_VIEW_REQUEST_CODE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.analyticsServiceUtils.AnalyticsTrackingUtils$getGoogleAdvertisingId$1 */
    public static final class C99981 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OnSuccessListener<String> $onGAIDSuccessListener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C99981(OnSuccessListener<String> onSuccessListener, Continuation<? super C99981> continuation) {
            super(2, continuation);
            this.$onGAIDSuccessListener = onSuccessListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnalyticsTrackingUtils.this.new C99981(this.$onGAIDSuccessListener, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.label
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)     // Catch: java.lang.Exception -> L10
                goto L34
            L10:
                r5 = move-exception
                goto L5a
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                com.expedia.bookings.analyticsServiceUtils.AnalyticsTrackingUtils r5 = com.expedia.bookings.analyticsServiceUtils.AnalyticsTrackingUtils.this     // Catch: java.lang.Exception -> L10
                boolean r5 = com.expedia.bookings.analyticsServiceUtils.AnalyticsTrackingUtils.access$isGoogleApiAvailableResultCode$p(r5)     // Catch: java.lang.Exception -> L10
                if (r5 == 0) goto L4f
                com.expedia.bookings.analyticsServiceUtils.AnalyticsTrackingUtils r5 = com.expedia.bookings.analyticsServiceUtils.AnalyticsTrackingUtils.this     // Catch: java.lang.Exception -> L10
                com.expedia.bookings.analyticsServiceUtils.AdvertisingIdClientHelper r5 = com.expedia.bookings.analyticsServiceUtils.AnalyticsTrackingUtils.access$getGAidClient$p(r5)     // Catch: java.lang.Exception -> L10
                r4.label = r2     // Catch: java.lang.Exception -> L10
                java.lang.Object r5 = r5.getAdId(r4)     // Catch: java.lang.Exception -> L10
                if (r5 != r0) goto L34
                return r0
            L34:
                com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r5 = (com.google.android.gms.ads.identifier.AdvertisingIdClient.Info) r5     // Catch: java.lang.Exception -> L10
                if (r5 == 0) goto L3d
                java.lang.String r0 = r5.getId()     // Catch: java.lang.Exception -> L10
                goto L3e
            L3d:
                r0 = r3
            L3e:
                if (r5 == 0) goto L49
                boolean r5 = r5.isLimitAdTrackingEnabled()     // Catch: java.lang.Exception -> L10
                java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r5)     // Catch: java.lang.Exception -> L10
                goto L4a
            L49:
                r5 = r3
            L4a:
                boolean r2 = com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt.orTrue(r5)     // Catch: java.lang.Exception -> L10
                goto L50
            L4f:
                r0 = r3
            L50:
                com.google.android.gms.tasks.OnSuccessListener<java.lang.String> r5 = r4.$onGAIDSuccessListener     // Catch: java.lang.Exception -> L10
                if (r2 != 0) goto L55
                goto L56
            L55:
                r0 = r3
            L56:
                r5.onSuccess(r0)     // Catch: java.lang.Exception -> L10
                goto L6c
            L5a:
                com.expedia.bookings.analyticsServiceUtils.AnalyticsTrackingUtils r0 = com.expedia.bookings.analyticsServiceUtils.AnalyticsTrackingUtils.this
                java.lang.String r0 = com.expedia.bookings.analyticsServiceUtils.AnalyticsTrackingUtils.access$getTAG$p(r0)
                java.lang.String r5 = r5.getMessage()
                com.expedia.bookings.androidcommon.utils.Log.m40556e(r0, r5)
                com.google.android.gms.tasks.OnSuccessListener<java.lang.String> r4 = r4.$onGAIDSuccessListener
                r4.onSuccess(r3)
            L6c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.analyticsServiceUtils.AnalyticsTrackingUtils.C99981.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C99981) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AnalyticsTrackingUtils(@NotNull FirebaseAnalytics firebaseAnalytics, @NotNull AppSetIdClient appSetIdClient, @NotNull AdvertisingIdClientHelper gAidClient, boolean z14, @NotNull AbstractC84087k0 coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "firebaseAnalytics");
        Intrinsics.checkNotNullParameter(appSetIdClient, "appSetIdClient");
        Intrinsics.checkNotNullParameter(gAidClient, "gAidClient");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.firebaseAnalytics = firebaseAnalytics;
        this.appSetIdClient = appSetIdClient;
        this.gAidClient = gAidClient;
        this.isGoogleApiAvailableResultCode = z14;
        this.coroutineDispatcher = coroutineDispatcher;
        this.TAG = "AnalyticsTrackingUtils";
        this.onAppInstanceIdSuccessListener = new OnSuccessListener() { // from class: com.expedia.bookings.analyticsServiceUtils.a
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                AnalyticsTrackingUtils.onAppInstanceIdSuccessListener$lambda$1(this.f47351a, (String) obj);
            }
        };
        this.onAppSetIdSuccessListener = new OnSuccessListener() { // from class: com.expedia.bookings.analyticsServiceUtils.b
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                AnalyticsTrackingUtils.onAppSetIdSuccessListener$lambda$3(this.f47352a, (AppSetIdInfo) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAppInstanceIdSuccessListener$lambda$1(AnalyticsTrackingUtils analyticsTrackingUtils, String str) {
        if (str != null) {
            analyticsTrackingUtils.getAppInstanceIdListener().onSuccess(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAppSetIdSuccessListener$lambda$3(AnalyticsTrackingUtils analyticsTrackingUtils, AppSetIdInfo appSetIdInfo) {
        if (appSetIdInfo == null || appSetIdInfo.getId() == null) {
            return;
        }
        analyticsTrackingUtils.getAppSetIdListener().onSuccess(appSetIdInfo.getId());
    }

    @NotNull
    public final OnSuccessListener<String> getAppInstanceIdListener() {
        OnSuccessListener<String> onSuccessListener = this.appInstanceIdListener;
        if (onSuccessListener != null) {
            return onSuccessListener;
        }
        Intrinsics.m123828w("appInstanceIdListener");
        return null;
    }

    @NotNull
    public final OnSuccessListener<String> getAppSetIdListener() {
        OnSuccessListener<String> onSuccessListener = this.appSetIdListener;
        if (onSuccessListener != null) {
            return onSuccessListener;
        }
        Intrinsics.m123828w("appSetIdListener");
        return null;
    }

    public final void getGoogleAdvertisingId(@NotNull OnSuccessListener<String> onGAIDSuccessListener) {
        Intrinsics.checkNotNullParameter(onGAIDSuccessListener, "onGAIDSuccessListener");
        C84086k.m264625d(C84107p0.m264714a(this.coroutineDispatcher), null, null, new C99981(onGAIDSuccessListener, null), 3, null);
    }

    @NotNull
    public final OnSuccessListener<String> getOnAppInstanceIdSuccessListener() {
        return this.onAppInstanceIdSuccessListener;
    }

    @NotNull
    public final OnSuccessListener<AppSetIdInfo> getOnAppSetIdSuccessListener() {
        return this.onAppSetIdSuccessListener;
    }

    public final void setAppInstanceIdListener(@NotNull OnSuccessListener<String> onSuccessListener) {
        Intrinsics.checkNotNullParameter(onSuccessListener, "<set-?>");
        this.appInstanceIdListener = onSuccessListener;
    }

    public final void setAppInstanceIdSuccessListener(@NotNull OnSuccessListener<String> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setAppInstanceIdListener(listener);
        this.firebaseAnalytics.m53287a().addOnSuccessListener(this.onAppInstanceIdSuccessListener);
    }

    public final void setAppSetIdListener(@NotNull OnSuccessListener<String> onSuccessListener) {
        Intrinsics.checkNotNullParameter(onSuccessListener, "<set-?>");
        this.appSetIdListener = onSuccessListener;
    }

    public final void setAppSetIdSuccessListener(@NotNull OnSuccessListener<String> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setAppSetIdListener(listener);
        this.appSetIdClient.getAppSetIdInfo().addOnSuccessListener(this.onAppSetIdSuccessListener);
    }

    public static /* synthetic */ void getOnAppInstanceIdSuccessListener$annotations() {
    }

    public static /* synthetic */ void getOnAppSetIdSuccessListener$annotations() {
    }
}

package com.quantummetric.instrument;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.quantummetric.instrument.QMMaskingMap;
import com.quantummetric.instrument.internal.C19911ag;
import com.quantummetric.instrument.internal.C19985cy;
import com.quantummetric.instrument.internal.C19999dk;
import com.quantummetric.instrument.internal.C20010dv;
import com.quantummetric.instrument.internal.C20011dw;
import com.quantummetric.instrument.internal.C20012dx;
import com.quantummetric.instrument.internal.C20014dz;
import com.quantummetric.instrument.internal.C20020ed;
import com.quantummetric.instrument.internal.InterfaceC19990db;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Map;
import okhttp3.Interceptor;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class QuantumMetric {

    public static class Builder extends C20011dw.a {
        private Builder() {
            this.keys = new HashSet();
        }

        /* renamed from: a */
        public final Builder m56150a(Activity activity) {
            if (activity != null) {
                this.application = new WeakReference<>(activity.getApplication());
                this.activity = new WeakReference<>(activity);
            }
            return this;
        }

        public Builder addCertificateKey(String str) {
            if (!C20020ed.m57232b(str)) {
                this.keys.add(str);
            }
            return this;
        }

        /* renamed from: b */
        public final Builder m56153b(String str) {
            this.uid = str;
            return this;
        }

        public Builder customConfigURL(String str) {
            this.customConfigURL = str;
            return this;
        }

        public Builder disableCrashReporting() {
            this.disableCrashReporting = true;
            return this;
        }

        public Builder enableCertificatePinning() {
            this.enablePinning = true;
            return this;
        }

        public Builder enableEncryptionWithKey(String str) {
            this.encryptionKey = str;
            return this;
        }

        public Builder enableTestMode() {
            this.testMode = true;
            return this;
        }

        public Builder setWebViewInstrumentationURL(String str) {
            if (!C20020ed.m57232b(str)) {
                this.instrumentationURL = str;
            }
            return this;
        }

        public void start() {
            String str;
            if (C20020ed.m57232b(this.subscriptionName)) {
                str = "Subscription name is empty; not starting. Please initialize with a valid subscription name.";
            } else if (C20020ed.m57232b(this.uid)) {
                str = "UID is empty; not starting. Please initialize with a valid uid.";
            } else {
                WeakReference<Application> weakReference = this.application;
                if (weakReference != null && weakReference.get() != null) {
                    if (C20014dz.m57168a()) {
                        C20014dz.m57167a(false);
                    }
                    try {
                        C19985cy.m56806a().m56814a(this);
                        return;
                    } catch (Exception unused) {
                        CriticalErrorListener criticalErrorListenerM56825k = C19985cy.m56806a().m56825k();
                        if (criticalErrorListenerM56825k != null) {
                            try {
                                criticalErrorListenerM56825k.onError("Failed to initialize Quantum Metric SDK.");
                            } catch (Exception unused2) {
                            }
                        }
                        QuantumMetric.stop();
                        return;
                    }
                }
                str = "Application is null; not starting. Please initialize with a non-null Application instance.";
            }
            Log.e("QM Native SDK", str);
        }

        public Builder withBrowserName(String str) {
            this.browserName = str;
            return this;
        }

        public /* synthetic */ Builder(byte b14) {
            this();
        }

        /* renamed from: a */
        public final Builder m56151a(Application application) {
            this.application = new WeakReference<>(application);
            return this;
        }

        /* renamed from: a */
        public final Builder m56152a(String str) {
            this.subscriptionName = str;
            return this;
        }
    }

    public enum State {
        Uninitialized,
        Running,
        Paused
    }

    private QuantumMetric() {
    }

    public static void addFrozeUIListener(EventListener<?> eventListener) {
        C19985cy.m56806a().m56811E().m57037b(eventListener);
    }

    public static void addPossibleFrustrationListener(EventListener<View> eventListener) {
        C19985cy.m56806a().m56811E().m57029a(eventListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri addQuery(android.net.Uri r4) {
        /*
            com.quantummetric.instrument.internal.cy r0 = com.quantummetric.instrument.internal.C19985cy.m56806a()
            boolean r0 = r0.m56816b()
            if (r0 == 0) goto L36
            com.quantummetric.instrument.internal.cy r0 = com.quantummetric.instrument.internal.C19985cy.m56806a()
            r0.m56819e()
            java.lang.String r0 = com.quantummetric.instrument.internal.C19998dj.f67551a
            java.lang.String r1 = com.quantummetric.instrument.internal.C19998dj.f67552b
            if (r4 == 0) goto L36
            java.lang.String[] r2 = new java.lang.String[]{r0, r1}
            boolean r2 = com.quantummetric.instrument.internal.C20020ed.m57220a(r2)
            if (r2 != 0) goto L36
            android.net.Uri$Builder r2 = r4.buildUpon()
            java.lang.String r3 = com.quantummetric.instrument.internal.C19994df.f67387a
            android.net.Uri$Builder r0 = r2.appendQueryParameter(r3, r0)
            java.lang.String r2 = com.quantummetric.instrument.internal.C19994df.f67394b
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r2, r1)
            android.net.Uri r0 = r0.build()
            goto L37
        L36:
            r0 = r4
        L37:
            if (r0 != r4) goto L40
            java.lang.String r4 = "QM Native SDK"
            java.lang.String r1 = "Session haven't been created yet; returning same uri."
            android.util.Log.w(r4, r1)
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.QuantumMetric.addQuery(android.net.Uri):android.net.Uri");
    }

    public static void addSessionCookieOnChangeListener(SessionCookieOnChangeListener sessionCookieOnChangeListener) {
        C19985cy.m56806a().m56811E().m57031a(sessionCookieOnChangeListener);
    }

    public static String enableOfflineTestingMode() {
        return C19985cy.m56806a().m56811E().m57026a();
    }

    public static void enableReplay(boolean z14) {
        C19985cy.m56806a().m56811E().m57033a(z14);
    }

    public static void enableWebViewInjection(boolean z14, String... strArr) {
        C19985cy.m56806a().m56811E().m57034a(z14, strArr);
    }

    public static void encryptView(View view) {
        C19985cy.m56806a().m56811E().m57041c(view);
    }

    public static void flutterAction(Object obj, Object obj2, Object obj3, Activity activity) {
        C19985cy.m56806a().m56833s().m57378a(obj, obj2, obj3, activity);
    }

    public static State getCurrentState() {
        return C20014dz.m57170c();
    }

    public static Interceptor getOkHttp3Interceptor() {
        return C19985cy.m56806a().m56810D();
    }

    public static String getReplay() {
        if (C19985cy.m56806a().m56816b()) {
            return C19985cy.m56806a().m56819e().m57156l();
        }
        Log.w("QM Native SDK", "Instrument is null; returning empty string.");
        return "";
    }

    public static Builder initialize(@NonNull String str, @NonNull String str2, @NonNull Activity activity) {
        if (C20020ed.m57232b(str)) {
            Log.e("QM Native SDK", "Subscription name is empty. Please initialize with a valid subscription name.");
        }
        if (C20020ed.m57232b(str2)) {
            Log.e("QM Native SDK", "UID is empty. Please initialize with a valid uid.");
        }
        if (activity == null) {
            Log.e("QM Native SDK", "Activity is null. Please initialize with a non-null Activity instance.");
        }
        return new Builder((byte) 0).m56152a(str).m56153b(str2).m56150a(activity);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.quantummetric.instrument.QuantumMetric$1] */
    public static void isUserOptIn(Context context, final QuantumMetricAsyncListener<Boolean> quantumMetricAsyncListener) {
        C20020ed.m57205a("i.QMopt", context, (InterfaceC19990db<Boolean>) new InterfaceC19990db<Boolean>() { // from class: com.quantummetric.instrument.QuantumMetric.1
            @Override // com.quantummetric.instrument.internal.InterfaceC19990db
            /* renamed from: a */
            public final /* synthetic */ void mo56149a(Boolean bool) {
                final Boolean bool2 = bool;
                C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.QuantumMetric.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        quantumMetricAsyncListener.onResult(Boolean.valueOf(!bool2.booleanValue()));
                    }
                });
            }
        });
    }

    public static void logRequest(String str, String str2, long j14, long j15, int i14, String str3, String str4, Map<String, ?> map, Map<String, ?> map2) {
        if (C19985cy.m56806a().m56816b()) {
            C19985cy.m56806a().m56819e().m57141a(str, str2, j14, j15, i14, str3, str4, map, map2);
        }
    }

    public static void maskContentOfType(QMMaskingMap qMMaskingMap) {
        C19985cy.m56806a().m56811E().m57030a(qMMaskingMap);
    }

    public static void maskText(View view) {
        C19985cy.m56806a().m56811E().m57036b(view);
    }

    public static void maskView(View view) {
        C19985cy.m56806a().m56811E().m57027a(view);
    }

    public static void optUserBackIn(Context context) {
        C20020ed.m57204a("i.QMopt", context);
    }

    public static void optUserOut(Context context) {
        C20020ed.m57206a("i.QMopt", "", context);
        if (C19985cy.m56806a().m56816b()) {
            stop();
        }
    }

    public static void pause() {
        C20014dz.m57167a(true);
    }

    public static boolean removeSessionCookieOnChangeListener(SessionCookieOnChangeListener sessionCookieOnChangeListener) {
        return C19985cy.m56806a().m56811E().m57040b(sessionCookieOnChangeListener);
    }

    public static void resetSession(boolean z14) {
        if (C19985cy.m56806a().m56816b()) {
            C19985cy.m56806a().m56819e().m57145b(z14);
        } else {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        }
    }

    public static void resume() {
        if (C19985cy.m56806a().m56816b()) {
            C19985cy.m56806a().m56819e().m57158n();
        } else {
            Log.e("QM Native SDK", "QM is not initialized, cannot call resume");
        }
    }

    public static void sendError(int i14, String str, ErrorType... errorTypeArr) {
        C20012dx.m57161a(i14, str, null, C20010dv.m57119a(errorTypeArr, C19999dk.f67601g));
    }

    public static void sendEvent(int i14, String str, JSONObject jSONObject, EventType... eventTypeArr) {
        C20012dx.m57161a(i14, str, jSONObject, C20010dv.m57119a(eventTypeArr, C19999dk.f67601g));
    }

    public static void sendNewPageNamed(String str) {
        if (C19985cy.m56806a().m56816b()) {
            C19985cy.m56806a().m56819e().m57137a(str);
        }
    }

    public static void sendOutOfBandData(String str, Object obj) {
        if (C19985cy.m56806a().m56816b()) {
            C19985cy.m56806a().m56819e().m57139a(str, obj);
        } else {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        }
    }

    public static void sendPage() {
        if (C19985cy.m56806a().m56816b()) {
            C19985cy.m56806a().m56819e().m57137a((String) null);
        }
    }

    public static void sendPageEvent(String str, String str2, String str3) {
        if (C19985cy.m56806a().m56816b()) {
            C19985cy.m56806a().m56819e().m57142a(str, str2, str3);
        } else {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        }
    }

    public static void setAPICaptureURLRegex(String... strArr) {
        maskContentOfType(new QMMaskingMap(QMMaskingMap.Type.ApiUrl).addRegexList(strArr));
    }

    public static void setCapturedPageNames(String... strArr) {
        C19985cy.m56806a().m56811E().m57035a(strArr);
    }

    public static void setCriticalErrorListener(CriticalErrorListener criticalErrorListener) {
        C19985cy.m56806a().m56811E().m57028a(criticalErrorListener);
    }

    public static void setFragmentNameAllowList(String... strArr) {
        C19985cy.m56806a().m56811E().m57039b(strArr);
    }

    public static void setUserEmailAddress(String str) {
        sendEvent(0, str, EventType.Login, EventType.EmailAddress);
    }

    public static void setWebviewBlockPage(String str) {
        C19985cy.m56806a().m56811E().m57038b(str);
    }

    public static void setWebviewScrubList(String str) {
        C19985cy.m56806a().m56811E().m57032a(str);
    }

    public static void stop() {
        if (C19985cy.m56806a().m56816b()) {
            C19985cy.m56806a().m56818d();
        } else {
            Log.e("QM Native SDK", "QM is not initialized, cannot call stop");
        }
    }

    public static Builder initialize(@NonNull String str, @NonNull String str2, @NonNull Application application) {
        if (C20020ed.m57232b(str)) {
            Log.e("QM Native SDK", "Subscription name is empty. Please initialize with a valid subscription name.");
        }
        if (C20020ed.m57232b(str2)) {
            Log.e("QM Native SDK", "UID is empty. Please initialize with a valid uid.");
        }
        if (application == null) {
            Log.e("QM Native SDK", "Application is null. Please initialize with a non-null Application instance.");
        }
        return new Builder((byte) 0).m56152a(str).m56153b(str2).m56151a(application);
    }

    public static void sendEvent(int i14, String str, EventType... eventTypeArr) {
        C20012dx.m57161a(i14, str, null, C20010dv.m57119a(eventTypeArr, C19999dk.f67601g));
    }
}

package com.google.firebase.perf.config;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.Keep;
import bp3.C6844g;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.AbstractC19333m;
import com.google.firebase.FirebaseApp;
import com.google.firebase.perf.config.RemoteConfigManager;
import ep3.C25406h;
import ep3.C25413o;
import ep3.InterfaceC25409k;
import go3.InterfaceC30523b;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import ro3.C65785d;
import ro3.C65805x;
import uo3.C76121a;

@Keep
/* loaded from: classes10.dex */
public class RemoteConfigManager {
    private static final long FETCH_NEVER_HAPPENED_TIMESTAMP_MS = 0;
    private static final String FIREPERF_FRC_NAMESPACE_NAME = "fireperf";
    private static final long MIN_APP_START_CONFIG_FETCH_DELAY_MS = 5000;
    private static final int RANDOM_APP_START_CONFIG_FETCH_DELAY_MS = 25000;
    private final ConcurrentHashMap<String, InterfaceC25409k> allRcConfigMap;
    private final long appStartConfigFetchDelayInMs;
    private final long appStartTimeInMs;
    private final C65805x cache;
    private final Executor executor;
    private C25406h firebaseRemoteConfig;
    private long firebaseRemoteConfigLastFetchTimestampMs;
    private InterfaceC30523b<C25413o> firebaseRemoteConfigProvider;
    private static final C76121a logger = C76121a.m238306e();
    private static final RemoteConfigManager instance = new RemoteConfigManager();
    private static final long TIME_AFTER_WHICH_A_FETCH_IS_CONSIDERED_STALE_MS = TimeUnit.HOURS.toMillis(12);

    @SuppressLint({"ThreadPoolCreation"})
    private RemoteConfigManager() {
        this(C65805x.m206557e(), new ThreadPoolExecutor(0, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue()), null, new Random().nextInt(RANDOM_APP_START_CONFIG_FETCH_DELAY_MS) + MIN_APP_START_CONFIG_FETCH_DELAY_MS, getInitialStartupMillis());
    }

    /* renamed from: a */
    public static /* synthetic */ void m53639a(RemoteConfigManager remoteConfigManager, Exception exc) {
        remoteConfigManager.getClass();
        logger.m238316k("Call to Remote Config failed: %s. This may cause a degraded experience with Firebase Performance. Please reach out to Firebase Support https://firebase.google.com/support/", exc);
        remoteConfigManager.firebaseRemoteConfigLastFetchTimestampMs = 0L;
    }

    public static long getInitialStartupMillis() {
        AbstractC19333m abstractC19333m;
        try {
            abstractC19333m = (AbstractC19333m) FirebaseApp.m53247m().m53255j(AbstractC19333m.class);
        } catch (IllegalStateException unused) {
            logger.m238307a("Unable to get StartupTime instance.");
            abstractC19333m = null;
        }
        return abstractC19333m != null ? abstractC19333m.mo53283c() : System.currentTimeMillis();
    }

    public static RemoteConfigManager getInstance() {
        return instance;
    }

    private InterfaceC25409k getRemoteConfigValue(String str) {
        triggerRemoteConfigFetchIfNecessary();
        if (!isFirebaseRemoteConfigAvailable() || !this.allRcConfigMap.containsKey(str)) {
            return null;
        }
        InterfaceC25409k interfaceC25409k = this.allRcConfigMap.get(str);
        if (interfaceC25409k.mo75348i() != 2) {
            return null;
        }
        logger.m238308b("Fetched value: '%s' for key: '%s' from Firebase Remote Config.", interfaceC25409k.mo75350k(), str);
        return interfaceC25409k;
    }

    public static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    private boolean hasAppStartConfigFetchDelayElapsed(long j14) {
        return j14 - this.appStartTimeInMs >= this.appStartConfigFetchDelayInMs;
    }

    private boolean hasLastFetchBecomeStale(long j14) {
        return j14 - this.firebaseRemoteConfigLastFetchTimestampMs > TIME_AFTER_WHICH_A_FETCH_IS_CONSIDERED_STALE_MS;
    }

    private boolean shouldFetchAndActivateRemoteConfigValues() {
        long currentSystemTimeMillis = getCurrentSystemTimeMillis();
        return hasAppStartConfigFetchDelayElapsed(currentSystemTimeMillis) && hasLastFetchBecomeStale(currentSystemTimeMillis);
    }

    private void triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch() {
        this.firebaseRemoteConfigLastFetchTimestampMs = getCurrentSystemTimeMillis();
        this.firebaseRemoteConfig.m75335g().addOnSuccessListener(this.executor, new OnSuccessListener() { // from class: ro3.y
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                RemoteConfigManager remoteConfigManager = this.f264273a;
                remoteConfigManager.syncConfigValues(remoteConfigManager.firebaseRemoteConfig.m75336h());
            }
        }).addOnFailureListener(this.executor, new OnFailureListener() { // from class: ro3.z
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                RemoteConfigManager.m53639a(this.f264274a, exc);
            }
        });
    }

    private void triggerRemoteConfigFetchIfNecessary() {
        if (isFirebaseRemoteConfigAvailable()) {
            if (this.allRcConfigMap.isEmpty()) {
                this.allRcConfigMap.putAll(this.firebaseRemoteConfig.m75336h());
            }
            if (shouldFetchAndActivateRemoteConfigValues()) {
                triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch();
            }
        }
    }

    public C6844g<Boolean> getBoolean(String str) {
        if (str == null) {
            logger.m238307a("The key to get Remote Config boolean value is null.");
            return C6844g.m29482a();
        }
        InterfaceC25409k remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return C6844g.m29484e(Boolean.valueOf(remoteConfigValue.mo75352m()));
            } catch (IllegalArgumentException unused) {
                if (!remoteConfigValue.mo75350k().isEmpty()) {
                    logger.m238308b("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.mo75350k(), str);
                }
            }
        }
        return C6844g.m29482a();
    }

    public long getCurrentSystemTimeMillis() {
        return System.currentTimeMillis();
    }

    public C6844g<Double> getDouble(String str) {
        if (str == null) {
            logger.m238307a("The key to get Remote Config double value is null.");
            return C6844g.m29482a();
        }
        InterfaceC25409k remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return C6844g.m29484e(Double.valueOf(remoteConfigValue.mo75351l()));
            } catch (IllegalArgumentException unused) {
                if (!remoteConfigValue.mo75350k().isEmpty()) {
                    logger.m238308b("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.mo75350k(), str);
                }
            }
        }
        return C6844g.m29482a();
    }

    public C6844g<Long> getLong(String str) {
        if (str == null) {
            logger.m238307a("The key to get Remote Config long value is null.");
            return C6844g.m29482a();
        }
        InterfaceC25409k remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return C6844g.m29484e(Long.valueOf(remoteConfigValue.mo75349j()));
            } catch (IllegalArgumentException unused) {
                if (!remoteConfigValue.mo75350k().isEmpty()) {
                    logger.m238308b("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.mo75350k(), str);
                }
            }
        }
        return C6844g.m29482a();
    }

    public <T> T getRemoteConfigValueOrDefault(String str, T t14) {
        InterfaceC25409k remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                if (t14 instanceof Boolean) {
                    return (T) Boolean.valueOf(remoteConfigValue.mo75352m());
                }
                if (t14 instanceof Double) {
                    return (T) Double.valueOf(remoteConfigValue.mo75351l());
                }
                if (!(t14 instanceof Long) && !(t14 instanceof Integer)) {
                    if (t14 instanceof String) {
                        return (T) remoteConfigValue.mo75350k();
                    }
                    T t15 = (T) remoteConfigValue.mo75350k();
                    try {
                        logger.m238308b("No matching type found for the defaultValue: '%s', using String.", t14);
                        return t15;
                    } catch (IllegalArgumentException unused) {
                        t14 = t15;
                        if (!remoteConfigValue.mo75350k().isEmpty()) {
                            logger.m238308b("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.mo75350k(), str);
                        }
                        return t14;
                    }
                }
                return (T) Long.valueOf(remoteConfigValue.mo75349j());
            } catch (IllegalArgumentException unused2) {
            }
        }
        return t14;
    }

    public C6844g<String> getString(String str) {
        if (str == null) {
            logger.m238307a("The key to get Remote Config String value is null.");
            return C6844g.m29482a();
        }
        InterfaceC25409k remoteConfigValue = getRemoteConfigValue(str);
        return remoteConfigValue != null ? C6844g.m29484e(remoteConfigValue.mo75350k()) : C6844g.m29482a();
    }

    public boolean isFirebaseRemoteConfigAvailable() {
        InterfaceC30523b<C25413o> interfaceC30523b;
        C25413o c25413o;
        if (this.firebaseRemoteConfig == null && (interfaceC30523b = this.firebaseRemoteConfigProvider) != null && (c25413o = interfaceC30523b.get()) != null) {
            this.firebaseRemoteConfig = c25413o.m75362e(FIREPERF_FRC_NAMESPACE_NAME);
        }
        return this.firebaseRemoteConfig != null;
    }

    public boolean isLastFetchFailed() {
        C25406h c25406h = this.firebaseRemoteConfig;
        return c25406h == null || c25406h.m75337i().mo53854a() == 1 || this.firebaseRemoteConfig.m75337i().mo53854a() == 2;
    }

    public void setFirebaseRemoteConfigProvider(InterfaceC30523b<C25413o> interfaceC30523b) {
        this.firebaseRemoteConfigProvider = interfaceC30523b;
    }

    public void syncConfigValues(Map<String, InterfaceC25409k> map) {
        this.allRcConfigMap.putAll(map);
        for (String str : this.allRcConfigMap.keySet()) {
            if (!map.containsKey(str)) {
                this.allRcConfigMap.remove(str);
            }
        }
        C65785d c65785dM206512e = C65785d.m206512e();
        InterfaceC25409k interfaceC25409k = this.allRcConfigMap.get(c65785dM206512e.mo206513c());
        if (interfaceC25409k == null) {
            logger.m238307a("ExperimentTTID remote config flag does not exist.");
            return;
        }
        try {
            this.cache.m206567l(c65785dM206512e.mo206511a(), interfaceC25409k.mo75352m());
        } catch (Exception unused) {
            logger.m238307a("ExperimentTTID remote config flag has invalid value, expected boolean.");
        }
    }

    public RemoteConfigManager(C65805x c65805x, Executor executor, C25406h c25406h, long j14, long j15) {
        ConcurrentHashMap<String, InterfaceC25409k> concurrentHashMap;
        this.firebaseRemoteConfigLastFetchTimestampMs = 0L;
        this.cache = c65805x;
        this.executor = executor;
        this.firebaseRemoteConfig = c25406h;
        if (c25406h == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
        } else {
            concurrentHashMap = new ConcurrentHashMap<>(c25406h.m75336h());
        }
        this.allRcConfigMap = concurrentHashMap;
        this.appStartTimeInMs = j15;
        this.appStartConfigFetchDelayInMs = j14;
    }
}

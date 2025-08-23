package com.salesforce.marketingcloud;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20109b;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.MCLogListener;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.analytics.AnalyticsManager;
import com.salesforce.marketingcloud.analytics.C20085h;
import com.salesforce.marketingcloud.behaviors.C20112c;
import com.salesforce.marketingcloud.behaviors.C20113d;
import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.events.C20125c;
import com.salesforce.marketingcloud.events.EventManager;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.internal.C20154c;
import com.salesforce.marketingcloud.internal.C20155d;
import com.salesforce.marketingcloud.internal.C20156e;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.legacycrypto.OldSdkHash;
import com.salesforce.marketingcloud.location.AbstractC20176f;
import com.salesforce.marketingcloud.media.C20194o;
import com.salesforce.marketingcloud.messages.C20213d;
import com.salesforce.marketingcloud.messages.RegionMessageManager;
import com.salesforce.marketingcloud.messages.iam.InAppMessageComponent;
import com.salesforce.marketingcloud.messages.iam.InAppMessageManager;
import com.salesforce.marketingcloud.messages.inbox.C20240a;
import com.salesforce.marketingcloud.messages.inbox.InboxMessageManager;
import com.salesforce.marketingcloud.messages.push.C20245a;
import com.salesforce.marketingcloud.messages.push.PushMessageManager;
import com.salesforce.marketingcloud.notifications.C20250a;
import com.salesforce.marketingcloud.notifications.NotificationManager;
import com.salesforce.marketingcloud.proximity.AbstractC20257e;
import com.salesforce.marketingcloud.registration.C20262d;
import com.salesforce.marketingcloud.registration.C20264f;
import com.salesforce.marketingcloud.registration.RegistrationManager;
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdkComponents;
import com.salesforce.marketingcloud.sfmcsdk.components.identity.ModuleIdentity;
import com.salesforce.marketingcloud.sfmcsdk.modules.push.PushModuleInterface;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.util.AesCrypto;
import com.salesforce.marketingcloud.util.C20345a;
import com.salesforce.marketingcloud.util.C20347c;
import com.salesforce.marketingcloud.util.C20350f;
import com.salesforce.marketingcloud.util.C20352h;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import kotlin.Deprecated;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class MarketingCloudSdk extends PushModuleInterface implements C20109b.b {

    /* renamed from: A */
    private static volatile boolean f68139A = false;

    /* renamed from: s */
    static final String f68141s = "MarketingCloudPrefs";

    /* renamed from: t */
    static final String f68142t = "InitConfig";

    /* renamed from: x */
    static MarketingCloudSdk f68146x;

    /* renamed from: y */
    private static Context f68147y;

    /* renamed from: z */
    private static volatile boolean f68148z;

    /* renamed from: a */
    private final MarketingCloudConfig f68149a;

    /* renamed from: b */
    private final List<InterfaceC20119d> f68150b = new ArrayList();

    /* renamed from: c */
    private final SFMCSdkComponents f68151c;

    /* renamed from: d */
    AbstractC20176f f68152d;

    /* renamed from: e */
    C20112c f68153e;

    /* renamed from: f */
    private C20109b f68154f;

    /* renamed from: g */
    private C20335h f68155g;

    /* renamed from: h */
    private C20148c f68156h;

    /* renamed from: i */
    private C20240a f68157i;

    /* renamed from: j */
    private C20262d f68158j;

    /* renamed from: k */
    private C20250a f68159k;

    /* renamed from: l */
    private C20245a f68160l;

    /* renamed from: m */
    private C20213d f68161m;

    /* renamed from: n */
    private C20125c f68162n;

    /* renamed from: o */
    private AnalyticsManager f68163o;

    /* renamed from: p */
    private InitializationStatus f68164p;

    /* renamed from: q */
    private InAppMessageComponent f68165q;

    /* renamed from: r */
    private C20163l f68166r;

    /* renamed from: u */
    static final String f68143u = C20144g.m57918a("MarketingCloudSdk");

    /* renamed from: v */
    private static final Object f68144v = new Object();

    /* renamed from: w */
    private static final List<AbstractC20058c> f68145w = new ArrayList();

    /* renamed from: B */
    private static volatile boolean f68140B = true;

    @MCKeep
    public interface InitializationListener {
        void complete(@NonNull InitializationStatus initializationStatus);
    }

    @MCKeep
    public interface WhenReadyListener {
        void ready(@NonNull MarketingCloudSdk marketingCloudSdk);
    }

    /* renamed from: com.salesforce.marketingcloud.MarketingCloudSdk$a */
    public class RunnableC20056a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f68167a;

        /* renamed from: b */
        final /* synthetic */ MarketingCloudConfig f68168b;

        /* renamed from: c */
        final /* synthetic */ SFMCSdkComponents f68169c;

        /* renamed from: d */
        final /* synthetic */ InitializationListener f68170d;

        public RunnableC20056a(Context context, MarketingCloudConfig marketingCloudConfig, SFMCSdkComponents sFMCSdkComponents, InitializationListener initializationListener) {
            this.f68167a = context;
            this.f68168b = marketingCloudConfig;
            this.f68169c = sFMCSdkComponents;
            this.f68170d = initializationListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            String name = Thread.currentThread().getName();
            Thread.currentThread().setName("SFMC_init");
            try {
                String str = MarketingCloudSdk.f68143u;
                C20144g.m57934d(str, "Starting init thread", new Object[0]);
                MarketingCloudSdk.m57549a(this.f68167a, this.f68168b, this.f68169c, this.f68170d);
                Thread.currentThread().setName(name);
                C20144g.m57934d(str, "~~ MarketingCloudSdk v%s init complete ~~", MarketingCloudSdk.getSdkVersionName());
            } catch (Throwable th4) {
                Thread.currentThread().setName(name);
                C20144g.m57934d(MarketingCloudSdk.f68143u, "~~ MarketingCloudSdk v%s init complete ~~", MarketingCloudSdk.getSdkVersionName());
                throw th4;
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.MarketingCloudSdk$b */
    public class C20057b extends AbstractC20058c {
        public C20057b(Looper looper, WhenReadyListener whenReadyListener) {
            super(looper, whenReadyListener);
        }

        @Override // com.salesforce.marketingcloud.MarketingCloudSdk.AbstractC20058c
        /* renamed from: a */
        public void mo57558a(WhenReadyListener whenReadyListener) {
            if (whenReadyListener != null) {
                try {
                    whenReadyListener.ready(MarketingCloudSdk.f68146x);
                } catch (Exception e14) {
                    C20144g.m57928b(MarketingCloudSdk.f68143u, e14, "Error occurred in %s", whenReadyListener.getClass().getName());
                }
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.MarketingCloudSdk$c */
    public static abstract class AbstractC20058c {

        /* renamed from: a */
        private final Handler f68171a;

        /* renamed from: b */
        WhenReadyListener f68172b;

        /* renamed from: c */
        volatile boolean f68173c;

        /* renamed from: d */
        private final Runnable f68174d = new a();

        /* renamed from: e */
        private volatile boolean f68175e;

        /* renamed from: com.salesforce.marketingcloud.MarketingCloudSdk$c$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (AbstractC20058c.this) {
                    try {
                        if (!AbstractC20058c.this.f68173c) {
                            AbstractC20058c abstractC20058c = AbstractC20058c.this;
                            abstractC20058c.mo57558a(abstractC20058c.f68172b);
                            AbstractC20058c.this.f68173c = true;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }

        public AbstractC20058c(Looper looper, WhenReadyListener whenReadyListener) {
            looper = looper == null ? Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper() : looper;
            this.f68172b = whenReadyListener;
            this.f68171a = new Handler(looper);
        }

        /* renamed from: a */
        public void m57559a() {
            synchronized (this) {
                if (!this.f68173c && !this.f68175e) {
                    this.f68175e = true;
                    this.f68171a.post(this.f68174d);
                }
            }
        }

        /* renamed from: a */
        public abstract void mo57558a(WhenReadyListener whenReadyListener);
    }

    private MarketingCloudSdk(@NonNull MarketingCloudConfig marketingCloudConfig, SFMCSdkComponents sFMCSdkComponents) {
        this.f68149a = marketingCloudConfig;
        this.f68151c = sFMCSdkComponents;
    }

    /* renamed from: c */
    public static void m57554c() {
        MarketingCloudSdk marketingCloudSdk = f68146x;
        if (marketingCloudSdk != null) {
            marketingCloudSdk.m57551a(false);
        }
        f68146x = null;
    }

    @MCKeep
    public static MarketingCloudSdk getInstance() {
        if (!f68148z && !f68139A) {
            throw new IllegalStateException("MarketingCloudSdk#init must be called before calling MarketingCloudSdk#getInstance.");
        }
        synchronized (f68144v) {
            if (f68139A) {
                return f68146x;
            }
            boolean z14 = false;
            while (!f68139A && f68148z) {
                try {
                    try {
                        f68144v.wait(0L);
                    } catch (InterruptedException unused) {
                        z14 = true;
                    }
                } finally {
                    if (z14) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            return f68146x;
        }
    }

    @MCKeep
    @MCLogListener.LogLevel
    public static int getLogLevel() {
        return C20155d.m58069a();
    }

    @MCKeep
    public static int getSdkVersionCode() {
        return C20061a.f68185d;
    }

    @NonNull
    @MCKeep
    public static String getSdkVersionName() {
        return C20061a.f68186e;
    }

    @MCKeep
    @Deprecated
    public static void init(@NonNull Context context, @NonNull MarketingCloudConfig marketingCloudConfig, InitializationListener initializationListener) {
        m57552b(context, marketingCloudConfig, null, initializationListener);
    }

    @MCKeep
    public static boolean isInitializing() {
        return f68148z;
    }

    @MCKeep
    public static boolean isReady() {
        return f68139A && f68146x != null;
    }

    @MCKeep
    public static void requestSdk(Looper looper, @NonNull WhenReadyListener whenReadyListener) {
        C20057b c20057b = new C20057b(looper, whenReadyListener);
        List<AbstractC20058c> list = f68145w;
        synchronized (list) {
            try {
                if (f68140B) {
                    list.add(c20057b);
                } else {
                    c20057b.m57559a();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @MCKeep
    public static void setLogLevel(@MCLogListener.LogLevel int i14) {
        C20155d.m58070a(i14);
    }

    @MCKeep
    public static void setLogListener(MCLogListener mCLogListener) {
        C20155d.m58071a(mCLogListener);
    }

    @MCKeep
    public static void unregisterWhenReadyListener(@NonNull WhenReadyListener whenReadyListener) {
        if (whenReadyListener == null) {
            return;
        }
        List<AbstractC20058c> list = f68145w;
        synchronized (list) {
            try {
                Iterator<AbstractC20058c> it = list.iterator();
                while (it.hasNext()) {
                    if (whenReadyListener == it.next().f68172b) {
                        it.remove();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.C20109b.b
    /* renamed from: a */
    public void mo57556a(int i14) {
        for (int size = this.f68150b.size() - 1; size >= 0; size--) {
            try {
                InterfaceC20119d interfaceC20119d = this.f68150b.get(size);
                if (interfaceC20119d instanceof InterfaceC20120e) {
                    ((InterfaceC20120e) interfaceC20119d).controlChannelInit(i14);
                }
            } catch (Exception e14) {
                C20144g.m57928b(f68143u, e14, "Error encountered during control channel init.", new Object[0]);
            }
        }
    }

    @NonNull
    /* renamed from: b */
    public C20335h m57557b() {
        return this.f68155g;
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.modules.push.PushModuleInterface
    @NonNull
    @MCKeep
    public AnalyticsManager getAnalyticsManager() {
        return this.f68163o;
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.modules.push.PushModuleInterface
    @NonNull
    @MCKeep
    public EventManager getEventManager() {
        return this.f68162n;
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.modules.push.PushModuleInterface
    @NonNull
    @MCKeep
    public InAppMessageManager getInAppMessageManager() {
        return this.f68165q;
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.modules.push.PushModuleInterface
    @NonNull
    @MCKeep
    public InboxMessageManager getInboxMessageManager() {
        return this.f68157i;
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.modules.push.PushModuleInterface
    @NonNull
    @MCKeep
    public InitializationStatus getInitializationStatus() {
        return this.f68164p;
    }

    @NonNull
    @MCKeep
    public MarketingCloudConfig getMarketingCloudConfig() {
        return this.f68149a;
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.modules.ModuleInterface
    @NonNull
    public ModuleIdentity getModuleIdentity() {
        return C20151i.m58042a(this.f68149a.applicationId(), getRegistrationManager());
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.modules.push.PushModuleInterface
    @NonNull
    @MCKeep
    public NotificationManager getNotificationManager() {
        return this.f68159k;
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.modules.push.PushModuleInterface
    @NonNull
    @MCKeep
    public PushMessageManager getPushMessageManager() {
        return this.f68160l;
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.modules.push.PushModuleInterface
    @NonNull
    @MCKeep
    public RegionMessageManager getRegionMessageManager() {
        return this.f68161m;
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.modules.push.PushModuleInterface
    @NonNull
    @MCKeep
    public RegistrationManager getRegistrationManager() {
        return this.f68158j;
    }

    @NonNull
    @MCKeep
    public JSONObject getSdkState() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("initConfig", this.f68149a.toString());
            jSONObject.put("initStatus", this.f68164p.toString());
            for (InterfaceC20119d interfaceC20119d : this.f68150b) {
                if (interfaceC20119d != null) {
                    try {
                        jSONObject.put(interfaceC20119d.componentName(), interfaceC20119d.componentState());
                    } catch (Exception e14) {
                        C20144g.m57928b(f68143u, e14, "Failed to create component state for %s", interfaceC20119d);
                    }
                }
            }
        } catch (Exception e15) {
            C20144g.m57928b(f68143u, e15, "Unable to create Sdk state json", new Object[0]);
        }
        return jSONObject;
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.modules.ModuleInterface
    @NonNull
    public JSONObject getState() {
        return getSdkState();
    }

    /* renamed from: a */
    public static void m57549a(@NonNull Context context, @NonNull MarketingCloudConfig marketingCloudConfig, SFMCSdkComponents sFMCSdkComponents, InitializationListener initializationListener) {
        String registrationId;
        boolean encryptionChanged;
        String str = f68143u;
        C20144g.m57934d(str, "executeInit %s", marketingCloudConfig);
        synchronized (f68144v) {
            try {
                MarketingCloudSdk marketingCloudSdk = f68146x;
                if (marketingCloudSdk != null) {
                    marketingCloudSdk.m57553b(C20156e.m58077a(marketingCloudConfig, marketingCloudSdk.f68149a));
                }
                f68146x = new MarketingCloudSdk(marketingCloudConfig, sFMCSdkComponents);
                if (sFMCSdkComponents != null) {
                    registrationId = sFMCSdkComponents.getRegistrationId();
                    encryptionChanged = sFMCSdkComponents.getEncryptionChanged();
                } else {
                    registrationId = null;
                    encryptionChanged = false;
                }
                InitializationStatus initializationStatusM57547a = f68146x.m57547a(registrationId, marketingCloudConfig, encryptionChanged);
                C20144g.m57923a(str, "MarketingCloudSdk init finished with status: %s", initializationStatusM57547a);
                f68139A = initializationStatusM57547a.getIsUsable();
                f68148z = false;
                if (f68139A) {
                    f68146x.m57550a(initializationStatusM57547a);
                    MarketingCloudSdk marketingCloudSdk2 = f68146x;
                    marketingCloudSdk2.f68154f.m57749a(marketingCloudSdk2);
                    List<AbstractC20058c> list = f68145w;
                    synchronized (list) {
                        try {
                            f68140B = false;
                            C20144g.m57934d(str, "Delivering queued SDK requests to %s listeners", Integer.valueOf(list.size()));
                            if (!list.isEmpty()) {
                                Iterator<AbstractC20058c> it = list.iterator();
                                while (it.hasNext()) {
                                    it.next().m57559a();
                                }
                                f68145w.clear();
                            }
                        } finally {
                        }
                    }
                } else {
                    f68146x.m57551a(false);
                    f68146x = null;
                    List<AbstractC20058c> list2 = f68145w;
                    synchronized (list2) {
                        list2.clear();
                    }
                }
                f68144v.notifyAll();
                if (initializationListener != null) {
                    initializationListener.complete(initializationStatusM57547a);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x002b, B:6:0x002f, B:25:0x0065, B:23:0x0063, B:11:0x0036, B:13:0x003a, B:15:0x0042, B:19:0x004d, B:22:0x005c), top: B:28:0x002b }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m57552b(@androidx.annotation.NonNull android.content.Context r5, @androidx.annotation.NonNull com.salesforce.marketingcloud.MarketingCloudConfig r6, com.salesforce.marketingcloud.sfmcsdk.SFMCSdkComponents r7, com.salesforce.marketingcloud.MarketingCloudSdk.InitializationListener r8) {
        /*
            java.lang.String r0 = com.salesforce.marketingcloud.MarketingCloudSdk.f68143u
            java.lang.String r1 = getSdkVersionName()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "~~ MarketingCloudSdk v%s init() ~~"
            com.salesforce.marketingcloud.C20144g.m57934d(r0, r2, r1)
            java.lang.String r1 = "Context cannot be null."
            com.salesforce.marketingcloud.util.C20351g.m59061a(r5, r1)
            java.lang.String r1 = "Config cannot be null."
            com.salesforce.marketingcloud.util.C20351g.m59061a(r6, r1)
            java.lang.String r1 = r6.applicationId()
            java.lang.String r2 = r6.accessToken()
            java.lang.String r3 = r6.senderId()
            com.salesforce.marketingcloud.internal.C20155d.m58072a(r1, r2, r3)
            java.lang.Object r1 = com.salesforce.marketingcloud.MarketingCloudSdk.f68144v
            monitor-enter(r1)
            boolean r2 = com.salesforce.marketingcloud.MarketingCloudSdk.f68139A     // Catch: java.lang.Throwable -> L34
            if (r2 != 0) goto L36
            boolean r2 = com.salesforce.marketingcloud.MarketingCloudSdk.f68148z     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L65
            goto L36
        L34:
            r5 = move-exception
            goto L88
        L36:
            com.salesforce.marketingcloud.MarketingCloudSdk r2 = com.salesforce.marketingcloud.MarketingCloudSdk.f68146x     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L65
            com.salesforce.marketingcloud.MarketingCloudConfig r2 = r2.f68149a     // Catch: java.lang.Throwable -> L34
            boolean r2 = r6.equals(r2)     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L65
            java.lang.String r5 = "MarketingCloudSdk is already %s"
            boolean r6 = com.salesforce.marketingcloud.MarketingCloudSdk.f68139A     // Catch: java.lang.Throwable -> L34
            if (r6 == 0) goto L4b
            java.lang.String r6 = "initialized"
            goto L4d
        L4b:
            java.lang.String r6 = "initializing"
        L4d:
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.Throwable -> L34
            com.salesforce.marketingcloud.C20144g.m57934d(r0, r5, r6)     // Catch: java.lang.Throwable -> L34
            boolean r5 = isReady()     // Catch: java.lang.Throwable -> L34
            if (r5 == 0) goto L63
            if (r8 == 0) goto L63
            com.salesforce.marketingcloud.MarketingCloudSdk r5 = com.salesforce.marketingcloud.MarketingCloudSdk.f68146x     // Catch: java.lang.Throwable -> L34
            com.salesforce.marketingcloud.InitializationStatus r5 = r5.f68164p     // Catch: java.lang.Throwable -> L34
            r8.complete(r5)     // Catch: java.lang.Throwable -> L34
        L63:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L34
            return
        L65:
            java.lang.String r2 = "Starting initialization"
            r3 = 0
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L34
            com.salesforce.marketingcloud.C20144g.m57934d(r0, r2, r4)     // Catch: java.lang.Throwable -> L34
            com.salesforce.marketingcloud.MarketingCloudSdk.f68139A = r3     // Catch: java.lang.Throwable -> L34
            r0 = 1
            com.salesforce.marketingcloud.MarketingCloudSdk.f68148z = r0     // Catch: java.lang.Throwable -> L34
            com.salesforce.marketingcloud.MarketingCloudSdk.f68140B = r0     // Catch: java.lang.Throwable -> L34
            android.content.Context r0 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> L34
            com.salesforce.marketingcloud.MarketingCloudSdk.f68147y = r0     // Catch: java.lang.Throwable -> L34
            java.lang.Thread r0 = new java.lang.Thread     // Catch: java.lang.Throwable -> L34
            com.salesforce.marketingcloud.MarketingCloudSdk$a r2 = new com.salesforce.marketingcloud.MarketingCloudSdk$a     // Catch: java.lang.Throwable -> L34
            r2.<init>(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L34
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L34
            r0.start()     // Catch: java.lang.Throwable -> L34
            goto L63
        L88:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L34
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.MarketingCloudSdk.m57552b(android.content.Context, com.salesforce.marketingcloud.MarketingCloudConfig, com.salesforce.marketingcloud.sfmcsdk.SFMCSdkComponents, com.salesforce.marketingcloud.MarketingCloudSdk$InitializationListener):void");
    }

    @MCKeep
    public static void requestSdk(@NonNull WhenReadyListener whenReadyListener) {
        requestSdk(null, whenReadyListener);
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: a */
    private Crypto m57548a(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull String str) {
        try {
            C20144g.m57931c(f68143u, "Checking for legacy hashing dependency", new Object[0]);
            return new AesCrypto(f68147y, marketingCloudConfig.applicationId(), marketingCloudConfig.accessToken(), str, new OldSdkHash());
        } catch (Error e14) {
            C20144g.m57927b(f68143u, "Legacy hashing is not available", e14);
            return null;
        }
    }

    /* renamed from: b */
    private void m57553b(boolean z14) {
        for (int size = this.f68150b.size() - 1; size >= 0; size--) {
            try {
                this.f68150b.get(size).tearDown(z14);
            } catch (Exception e14) {
                C20144g.m57928b(f68143u, e14, "Error encountered tearing down component.", new Object[0]);
            }
        }
        this.f68150b.clear();
        C20163l c20163l = this.f68166r;
        if (c20163l != null) {
            c20163l.m58123c();
        }
        C20335h c20335h = this.f68155g;
        if (c20335h != null) {
            try {
                c20335h.m58990s();
            } catch (Exception e15) {
                C20144g.m57928b(f68143u, e15, "Error encountered tearing down storage.", new Object[0]);
            }
            this.f68155g = null;
        }
        List<AbstractC20058c> list = f68145w;
        synchronized (list) {
            list.clear();
        }
        f68139A = false;
        f68140B = true;
    }

    @NonNull
    /* renamed from: a */
    public C20148c m57555a() {
        return this.f68156h;
    }

    /* renamed from: a */
    private InitializationStatus m57547a(String str, @NonNull MarketingCloudConfig marketingCloudConfig, boolean z14) {
        String strM59001a;
        Crypto cryptoM57548a;
        if (C20345a.m58996a()) {
            return C20154c.m58063a();
        }
        InitializationStatus.C20051a c20051aM58064b = C20154c.m58064b();
        try {
            strM59001a = C20347c.m59001a(f68147y, str);
            if (z14 || marketingCloudConfig.legacyEncryptionDependencyForciblyRemoved()) {
                cryptoM57548a = null;
            } else {
                cryptoM57548a = m57548a(marketingCloudConfig, strM59001a);
                if (cryptoM57548a == null) {
                    return C20154c.m58065c();
                }
            }
            Crypto crypto = cryptoM57548a;
            try {
                this.f68166r = new C20163l();
                C20335h c20335h = new C20335h(f68147y, new C20352h(this.f68151c.getEncryptionManager()), marketingCloudConfig.applicationId(), marketingCloudConfig.accessToken(), this.f68166r, crypto, z14);
                this.f68155g = c20335h;
                c20335h.m58973a(c20051aM58064b);
            } catch (Throwable th4) {
                C20144g.m57924a(f68143u, th4, "Unable to initialize SDK storage.", new Object[0]);
                c20051aM58064b.m57518a(th4);
            }
        } catch (Exception e14) {
            c20051aM58064b.m57518a(e14);
            C20144g.m57928b(f68143u, e14, "Something wrong with internal init", new Object[0]);
        }
        if (!c20051aM58064b.m57521b()) {
            C20262d.m58649a(marketingCloudConfig, f68147y, strM59001a, str);
            return c20051aM58064b.m57514a();
        }
        this.f68153e = new C20112c(f68147y, Executors.newSingleThreadExecutor());
        this.f68156h = new C20148c(f68147y, this.f68155g.mo58978e(), this.f68166r);
        C20063b c20063b = new C20063b(f68147y, this.f68155g, this.f68153e);
        C20085h c20085h = new C20085h(marketingCloudConfig, this.f68155g, strM59001a, c20063b, this.f68153e, this.f68156h, this.f68166r);
        this.f68163o = c20085h;
        C20167k c20167k = new C20167k(strM59001a, marketingCloudConfig, this.f68155g, this.f68156h, this.f68153e, c20063b, this.f68166r, c20085h);
        this.f68154f = new C20109b(c20167k, this.f68155g.m58982j());
        this.f68152d = AbstractC20176f.m58214a(f68147y, marketingCloudConfig);
        AbstractC20257e abstractC20257eM58637a = AbstractC20257e.m58637a(f68147y, marketingCloudConfig);
        this.f68159k = C20250a.m58580a(f68147y, this.f68155g, marketingCloudConfig.notificationCustomizationOptions(), c20085h);
        this.f68157i = new C20240a(marketingCloudConfig, this.f68155g, strM59001a, this.f68153e, c20063b, this.f68156h, this.f68166r, c20085h);
        this.f68161m = new C20213d(f68147y, marketingCloudConfig, this.f68155g, strM59001a, this.f68152d, abstractC20257eM58637a, this.f68153e, c20063b, this.f68156h, this.f68159k, this.f68166r, c20085h);
        this.f68160l = new C20245a(f68147y, this.f68155g, this.f68159k, c20063b, marketingCloudConfig.senderId());
        C20264f c20264f = new C20264f(strM59001a, marketingCloudConfig.applicationId(), C20350f.m59054a(f68147y));
        this.f68158j = new C20262d(f68147y, marketingCloudConfig, this.f68155g, c20264f, this.f68153e, c20063b, this.f68156h, this.f68160l, this.f68166r, this.f68151c);
        C20116a c20116a = new C20116a(c20167k, this.f68155g, c20085h);
        Context context = f68147y;
        C20335h c20335h2 = this.f68155g;
        this.f68165q = new InAppMessageComponent(context, c20335h2, c20063b, c20167k, this.f68153e, C20194o.m58287a(context, c20335h2), marketingCloudConfig.urlHandler(), this.f68166r, c20085h, this.f68151c, c20116a);
        this.f68162n = new C20125c(f68147y, c20264f, this.f68155g, c20167k, this.f68153e, c20085h, this.f68166r, this.f68151c, c20116a, this.f68165q);
        this.f68150b.add(this.f68153e);
        this.f68150b.add(C20113d.m57757a((Application) f68147y.getApplicationContext()));
        this.f68150b.add(this.f68156h);
        this.f68150b.add(c20063b);
        this.f68150b.add(c20085h);
        this.f68150b.add(c20167k);
        this.f68150b.add(this.f68154f);
        this.f68150b.add(this.f68152d);
        this.f68150b.add(abstractC20257eM58637a);
        this.f68150b.add(this.f68157i);
        this.f68150b.add(this.f68159k);
        this.f68150b.add(this.f68161m);
        this.f68150b.add(this.f68160l);
        this.f68150b.add(this.f68158j);
        this.f68150b.add(c20116a);
        this.f68150b.add(this.f68165q);
        this.f68150b.add(this.f68162n);
        int iM57748a = this.f68154f.m57748a();
        C20144g.m57934d(f68143u, "Initializing all components with control channel flag [%d]", Integer.valueOf(iM57748a));
        for (InterfaceC20119d interfaceC20119d : this.f68150b) {
            C20144g.m57934d(f68143u, "init called for %s", interfaceC20119d.componentName());
            if (interfaceC20119d instanceof InterfaceC20120e) {
                ((InterfaceC20120e) interfaceC20119d).init(c20051aM58064b, iM57748a);
            } else if (interfaceC20119d instanceof AbstractC20143f) {
                ((AbstractC20143f) interfaceC20119d).mo57578a(c20051aM58064b);
            }
            c20051aM58064b.m57516a(interfaceC20119d);
        }
        return c20051aM58064b.m57514a();
    }

    /* renamed from: a */
    private void m57551a(boolean z14) {
        m57553b(z14);
        f68148z = false;
    }

    /* renamed from: a */
    private void m57550a(InitializationStatus initializationStatus) {
        this.f68164p = initializationStatus;
    }
}

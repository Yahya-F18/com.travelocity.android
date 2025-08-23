package jp3;

import ao3.InterfaceC5019a;
import ao3.InterfaceC5020b;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.io.IOException;
import zn3.C88077c;
import zn3.InterfaceC88078d;
import zn3.InterfaceC88079e;

/* compiled from: AutoSessionEventEncoder.java */
/* renamed from: jp3.c */
/* loaded from: classes10.dex */
public final class C37764c implements InterfaceC5019a {

    /* renamed from: a */
    public static final InterfaceC5019a f145043a = new C37764c();

    /* compiled from: AutoSessionEventEncoder.java */
    /* renamed from: jp3.c$a */
    public static final class a implements InterfaceC88078d<AndroidApplicationInfo> {

        /* renamed from: a */
        public static final a f145044a = new a();

        /* renamed from: b */
        public static final C88077c f145045b = C88077c.m277194d("packageName");

        /* renamed from: c */
        public static final C88077c f145046c = C88077c.m277194d("versionName");

        /* renamed from: d */
        public static final C88077c f145047d = C88077c.m277194d("appBuildVersion");

        /* renamed from: e */
        public static final C88077c f145048e = C88077c.m277194d("deviceManufacturer");

        /* renamed from: f */
        public static final C88077c f145049f = C88077c.m277194d("currentProcessDetails");

        /* renamed from: g */
        public static final C88077c f145050g = C88077c.m277194d("appProcessDetails");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AndroidApplicationInfo androidApplicationInfo, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f145045b, androidApplicationInfo.getPackageName());
            interfaceC88079e.mo29344a(f145046c, androidApplicationInfo.getVersionName());
            interfaceC88079e.mo29344a(f145047d, androidApplicationInfo.getAppBuildVersion());
            interfaceC88079e.mo29344a(f145048e, androidApplicationInfo.getDeviceManufacturer());
            interfaceC88079e.mo29344a(f145049f, androidApplicationInfo.getCurrentProcessDetails());
            interfaceC88079e.mo29344a(f145050g, androidApplicationInfo.m113082b());
        }
    }

    /* compiled from: AutoSessionEventEncoder.java */
    /* renamed from: jp3.c$b */
    public static final class b implements InterfaceC88078d<ApplicationInfo> {

        /* renamed from: a */
        public static final b f145051a = new b();

        /* renamed from: b */
        public static final C88077c f145052b = C88077c.m277194d("appId");

        /* renamed from: c */
        public static final C88077c f145053c = C88077c.m277194d("deviceModel");

        /* renamed from: d */
        public static final C88077c f145054d = C88077c.m277194d("sessionSdkVersion");

        /* renamed from: e */
        public static final C88077c f145055e = C88077c.m277194d("osVersion");

        /* renamed from: f */
        public static final C88077c f145056f = C88077c.m277194d("logEnvironment");

        /* renamed from: g */
        public static final C88077c f145057g = C88077c.m277194d("androidAppInfo");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(ApplicationInfo applicationInfo, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f145052b, applicationInfo.getAppId());
            interfaceC88079e.mo29344a(f145053c, applicationInfo.getDeviceModel());
            interfaceC88079e.mo29344a(f145054d, applicationInfo.getSessionSdkVersion());
            interfaceC88079e.mo29344a(f145055e, applicationInfo.getOsVersion());
            interfaceC88079e.mo29344a(f145056f, applicationInfo.getLogEnvironment());
            interfaceC88079e.mo29344a(f145057g, applicationInfo.getAndroidAppInfo());
        }
    }

    /* compiled from: AutoSessionEventEncoder.java */
    /* renamed from: jp3.c$c */
    public static final class c implements InterfaceC88078d<DataCollectionStatus> {

        /* renamed from: a */
        public static final c f145058a = new c();

        /* renamed from: b */
        public static final C88077c f145059b = C88077c.m277194d("performance");

        /* renamed from: c */
        public static final C88077c f145060c = C88077c.m277194d("crashlytics");

        /* renamed from: d */
        public static final C88077c f145061d = C88077c.m277194d("sessionSamplingRate");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(DataCollectionStatus dataCollectionStatus, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f145059b, dataCollectionStatus.getPerformance());
            interfaceC88079e.mo29344a(f145060c, dataCollectionStatus.getCrashlytics());
            interfaceC88079e.mo29345b(f145061d, dataCollectionStatus.getSessionSamplingRate());
        }
    }

    /* compiled from: AutoSessionEventEncoder.java */
    /* renamed from: jp3.c$d */
    public static final class d implements InterfaceC88078d<ProcessDetails> {

        /* renamed from: a */
        public static final d f145062a = new d();

        /* renamed from: b */
        public static final C88077c f145063b = C88077c.m277194d("processName");

        /* renamed from: c */
        public static final C88077c f145064c = C88077c.m277194d("pid");

        /* renamed from: d */
        public static final C88077c f145065d = C88077c.m277194d("importance");

        /* renamed from: e */
        public static final C88077c f145066e = C88077c.m277194d("defaultProcess");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(ProcessDetails processDetails, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f145063b, processDetails.getProcessName());
            interfaceC88079e.mo29346c(f145064c, processDetails.getPid());
            interfaceC88079e.mo29346c(f145065d, processDetails.getImportance());
            interfaceC88079e.mo29348e(f145066e, processDetails.getIsDefaultProcess());
        }
    }

    /* compiled from: AutoSessionEventEncoder.java */
    /* renamed from: jp3.c$e */
    public static final class e implements InterfaceC88078d<SessionEvent> {

        /* renamed from: a */
        public static final e f145067a = new e();

        /* renamed from: b */
        public static final C88077c f145068b = C88077c.m277194d(ProductTemplateFailureEventKeys.EVENT_TYPE);

        /* renamed from: c */
        public static final C88077c f145069c = C88077c.m277194d("sessionData");

        /* renamed from: d */
        public static final C88077c f145070d = C88077c.m277194d("applicationInfo");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(SessionEvent sessionEvent, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f145068b, sessionEvent.getEventType());
            interfaceC88079e.mo29344a(f145069c, sessionEvent.getSessionData());
            interfaceC88079e.mo29344a(f145070d, sessionEvent.getApplicationInfo());
        }
    }

    /* compiled from: AutoSessionEventEncoder.java */
    /* renamed from: jp3.c$f */
    public static final class f implements InterfaceC88078d<SessionInfo> {

        /* renamed from: a */
        public static final f f145071a = new f();

        /* renamed from: b */
        public static final C88077c f145072b = C88077c.m277194d("sessionId");

        /* renamed from: c */
        public static final C88077c f145073c = C88077c.m277194d("firstSessionId");

        /* renamed from: d */
        public static final C88077c f145074d = C88077c.m277194d("sessionIndex");

        /* renamed from: e */
        public static final C88077c f145075e = C88077c.m277194d("eventTimestampUs");

        /* renamed from: f */
        public static final C88077c f145076f = C88077c.m277194d("dataCollectionStatus");

        /* renamed from: g */
        public static final C88077c f145077g = C88077c.m277194d("firebaseInstallationId");

        /* renamed from: h */
        public static final C88077c f145078h = C88077c.m277194d("firebaseAuthenticationToken");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(SessionInfo sessionInfo, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f145072b, sessionInfo.getSessionId());
            interfaceC88079e.mo29344a(f145073c, sessionInfo.getFirstSessionId());
            interfaceC88079e.mo29346c(f145074d, sessionInfo.getSessionIndex());
            interfaceC88079e.mo29347d(f145075e, sessionInfo.getEventTimestampUs());
            interfaceC88079e.mo29344a(f145076f, sessionInfo.getDataCollectionStatus());
            interfaceC88079e.mo29344a(f145077g, sessionInfo.getFirebaseInstallationId());
            interfaceC88079e.mo29344a(f145078h, sessionInfo.getFirebaseAuthenticationToken());
        }
    }

    @Override // ao3.InterfaceC5019a
    /* renamed from: a */
    public void mo23759a(InterfaceC5020b<?> interfaceC5020b) {
        interfaceC5020b.mo23760a(SessionEvent.class, e.f145067a);
        interfaceC5020b.mo23760a(SessionInfo.class, f.f145071a);
        interfaceC5020b.mo23760a(DataCollectionStatus.class, c.f145058a);
        interfaceC5020b.mo23760a(ApplicationInfo.class, b.f145051a);
        interfaceC5020b.mo23760a(AndroidApplicationInfo.class, a.f145044a);
        interfaceC5020b.mo23760a(ProcessDetails.class, d.f145062a);
    }
}

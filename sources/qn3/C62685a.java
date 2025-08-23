package qn3;

import ao3.InterfaceC5019a;
import ao3.InterfaceC5020b;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.io.IOException;
import qn3.AbstractC62696f0;
import zn3.C88077c;
import zn3.InterfaceC88078d;
import zn3.InterfaceC88079e;

/* compiled from: AutoCrashlyticsReportEncoder.java */
/* renamed from: qn3.a */
/* loaded from: classes10.dex */
public final class C62685a implements InterfaceC5019a {

    /* renamed from: a */
    public static final InterfaceC5019a f249630a = new C62685a();

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$a */
    public static final class a implements InterfaceC88078d<AbstractC62696f0.a.AbstractC90067a> {

        /* renamed from: a */
        public static final a f249631a = new a();

        /* renamed from: b */
        public static final C88077c f249632b = C88077c.m277194d("arch");

        /* renamed from: c */
        public static final C88077c f249633c = C88077c.m277194d("libraryName");

        /* renamed from: d */
        public static final C88077c f249634d = C88077c.m277194d("buildId");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.a.AbstractC90067a abstractC90067a, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249632b, abstractC90067a.mo195138b());
            interfaceC88079e.mo29344a(f249633c, abstractC90067a.mo195140d());
            interfaceC88079e.mo29344a(f249634d, abstractC90067a.mo195139c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$b */
    public static final class b implements InterfaceC88078d<AbstractC62696f0.a> {

        /* renamed from: a */
        public static final b f249635a = new b();

        /* renamed from: b */
        public static final C88077c f249636b = C88077c.m277194d("pid");

        /* renamed from: c */
        public static final C88077c f249637c = C88077c.m277194d("processName");

        /* renamed from: d */
        public static final C88077c f249638d = C88077c.m277194d("reasonCode");

        /* renamed from: e */
        public static final C88077c f249639e = C88077c.m277194d("importance");

        /* renamed from: f */
        public static final C88077c f249640f = C88077c.m277194d("pss");

        /* renamed from: g */
        public static final C88077c f249641g = C88077c.m277194d("rss");

        /* renamed from: h */
        public static final C88077c f249642h = C88077c.m277194d("timestamp");

        /* renamed from: i */
        public static final C88077c f249643i = C88077c.m277194d("traceFile");

        /* renamed from: j */
        public static final C88077c f249644j = C88077c.m277194d("buildIdMappingForArch");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.a aVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29346c(f249636b, aVar.mo195115d());
            interfaceC88079e.mo29344a(f249637c, aVar.mo195116e());
            interfaceC88079e.mo29346c(f249638d, aVar.mo195118g());
            interfaceC88079e.mo29346c(f249639e, aVar.mo195114c());
            interfaceC88079e.mo29347d(f249640f, aVar.mo195117f());
            interfaceC88079e.mo29347d(f249641g, aVar.mo195119h());
            interfaceC88079e.mo29347d(f249642h, aVar.mo195120i());
            interfaceC88079e.mo29344a(f249643i, aVar.mo195121j());
            interfaceC88079e.mo29344a(f249644j, aVar.mo195113b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$c */
    public static final class c implements InterfaceC88078d<AbstractC62696f0.c> {

        /* renamed from: a */
        public static final c f249645a = new c();

        /* renamed from: b */
        public static final C88077c f249646b = C88077c.m277194d(Element.JSON_PROPERTY_KEY);

        /* renamed from: c */
        public static final C88077c f249647c = C88077c.m277194d("value");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.c cVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249646b, cVar.mo195154b());
            interfaceC88079e.mo29344a(f249647c, cVar.mo195155c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$d */
    public static final class d implements InterfaceC88078d<AbstractC62696f0> {

        /* renamed from: a */
        public static final d f249648a = new d();

        /* renamed from: b */
        public static final C88077c f249649b = C88077c.m277194d("sdkVersion");

        /* renamed from: c */
        public static final C88077c f249650c = C88077c.m277194d("gmpAppId");

        /* renamed from: d */
        public static final C88077c f249651d = C88077c.m277194d(C20314k.a.f69530b);

        /* renamed from: e */
        public static final C88077c f249652e = C88077c.m277194d("installationUuid");

        /* renamed from: f */
        public static final C88077c f249653f = C88077c.m277194d("firebaseInstallationId");

        /* renamed from: g */
        public static final C88077c f249654g = C88077c.m277194d("firebaseAuthenticationToken");

        /* renamed from: h */
        public static final C88077c f249655h = C88077c.m277194d("appQualitySessionId");

        /* renamed from: i */
        public static final C88077c f249656i = C88077c.m277194d("buildVersion");

        /* renamed from: j */
        public static final C88077c f249657j = C88077c.m277194d("displayVersion");

        /* renamed from: k */
        public static final C88077c f249658k = C88077c.m277194d("session");

        /* renamed from: l */
        public static final C88077c f249659l = C88077c.m277194d("ndkPayload");

        /* renamed from: m */
        public static final C88077c f249660m = C88077c.m277194d("appExitInfo");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0 abstractC62696f0, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249649b, abstractC62696f0.mo195094m());
            interfaceC88079e.mo29344a(f249650c, abstractC62696f0.mo195090i());
            interfaceC88079e.mo29346c(f249651d, abstractC62696f0.mo195093l());
            interfaceC88079e.mo29344a(f249652e, abstractC62696f0.mo195091j());
            interfaceC88079e.mo29344a(f249653f, abstractC62696f0.mo195089h());
            interfaceC88079e.mo29344a(f249654g, abstractC62696f0.mo195088g());
            interfaceC88079e.mo29344a(f249655h, abstractC62696f0.mo195085d());
            interfaceC88079e.mo29344a(f249656i, abstractC62696f0.mo195086e());
            interfaceC88079e.mo29344a(f249657j, abstractC62696f0.mo195087f());
            interfaceC88079e.mo29344a(f249658k, abstractC62696f0.mo195095n());
            interfaceC88079e.mo29344a(f249659l, abstractC62696f0.mo195092k());
            interfaceC88079e.mo29344a(f249660m, abstractC62696f0.mo195084c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$e */
    public static final class e implements InterfaceC88078d<AbstractC62696f0.d> {

        /* renamed from: a */
        public static final e f249661a = new e();

        /* renamed from: b */
        public static final C88077c f249662b = C88077c.m277194d("files");

        /* renamed from: c */
        public static final C88077c f249663c = C88077c.m277194d("orgId");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.d dVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249662b, dVar.mo195162b());
            interfaceC88079e.mo29344a(f249663c, dVar.mo195163c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$f */
    public static final class f implements InterfaceC88078d<AbstractC62696f0.d.b> {

        /* renamed from: a */
        public static final f f249664a = new f();

        /* renamed from: b */
        public static final C88077c f249665b = C88077c.m277194d("filename");

        /* renamed from: c */
        public static final C88077c f249666c = C88077c.m277194d("contents");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.d.b bVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249665b, bVar.mo195182c());
            interfaceC88079e.mo29344a(f249666c, bVar.mo195181b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$g */
    public static final class g implements InterfaceC88078d<AbstractC62696f0.e.a> {

        /* renamed from: a */
        public static final g f249667a = new g();

        /* renamed from: b */
        public static final C88077c f249668b = C88077c.m277194d(ConditionArgument.JSON_PROPERTY_IDENTIFIER);

        /* renamed from: c */
        public static final C88077c f249669c = C88077c.m277194d("version");

        /* renamed from: d */
        public static final C88077c f249670d = C88077c.m277194d("displayVersion");

        /* renamed from: e */
        public static final C88077c f249671e = C88077c.m277194d("organization");

        /* renamed from: f */
        public static final C88077c f249672f = C88077c.m277194d("installationUuid");

        /* renamed from: g */
        public static final C88077c f249673g = C88077c.m277194d("developmentPlatform");

        /* renamed from: h */
        public static final C88077c f249674h = C88077c.m277194d("developmentPlatformVersion");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.a aVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249668b, aVar.mo195208e());
            interfaceC88079e.mo29344a(f249669c, aVar.mo195211h());
            interfaceC88079e.mo29344a(f249670d, aVar.mo195207d());
            interfaceC88079e.mo29344a(f249671e, aVar.mo195210g());
            interfaceC88079e.mo29344a(f249672f, aVar.mo195209f());
            interfaceC88079e.mo29344a(f249673g, aVar.mo195205b());
            interfaceC88079e.mo29344a(f249674h, aVar.mo195206c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$h */
    public static final class h implements InterfaceC88078d<AbstractC62696f0.e.a.b> {

        /* renamed from: a */
        public static final h f249675a = new h();

        /* renamed from: b */
        public static final C88077c f249676b = C88077c.m277194d("clsId");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.a.b bVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249676b, bVar.mo195219a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$i */
    public static final class i implements InterfaceC88078d<AbstractC62696f0.e.c> {

        /* renamed from: a */
        public static final i f249677a = new i();

        /* renamed from: b */
        public static final C88077c f249678b = C88077c.m277194d("arch");

        /* renamed from: c */
        public static final C88077c f249679c = C88077c.m277194d("model");

        /* renamed from: d */
        public static final C88077c f249680d = C88077c.m277194d("cores");

        /* renamed from: e */
        public static final C88077c f249681e = C88077c.m277194d("ram");

        /* renamed from: f */
        public static final C88077c f249682f = C88077c.m277194d("diskSpace");

        /* renamed from: g */
        public static final C88077c f249683g = C88077c.m277194d("simulator");

        /* renamed from: h */
        public static final C88077c f249684h = C88077c.m277194d("state");

        /* renamed from: i */
        public static final C88077c f249685i = C88077c.m277194d("manufacturer");

        /* renamed from: j */
        public static final C88077c f249686j = C88077c.m277194d("modelClass");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.c cVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29346c(f249678b, cVar.mo195235b());
            interfaceC88079e.mo29344a(f249679c, cVar.mo195239f());
            interfaceC88079e.mo29346c(f249680d, cVar.mo195236c());
            interfaceC88079e.mo29347d(f249681e, cVar.mo195241h());
            interfaceC88079e.mo29347d(f249682f, cVar.mo195237d());
            interfaceC88079e.mo29348e(f249683g, cVar.mo195243j());
            interfaceC88079e.mo29346c(f249684h, cVar.mo195242i());
            interfaceC88079e.mo29344a(f249685i, cVar.mo195238e());
            interfaceC88079e.mo29344a(f249686j, cVar.mo195240g());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$j */
    public static final class j implements InterfaceC88078d<AbstractC62696f0.e> {

        /* renamed from: a */
        public static final j f249687a = new j();

        /* renamed from: b */
        public static final C88077c f249688b = C88077c.m277194d("generator");

        /* renamed from: c */
        public static final C88077c f249689c = C88077c.m277194d(ConditionArgument.JSON_PROPERTY_IDENTIFIER);

        /* renamed from: d */
        public static final C88077c f249690d = C88077c.m277194d("appQualitySessionId");

        /* renamed from: e */
        public static final C88077c f249691e = C88077c.m277194d("startedAt");

        /* renamed from: f */
        public static final C88077c f249692f = C88077c.m277194d("endedAt");

        /* renamed from: g */
        public static final C88077c f249693g = C88077c.m277194d("crashed");

        /* renamed from: h */
        public static final C88077c f249694h = C88077c.m277194d("app");

        /* renamed from: i */
        public static final C88077c f249695i = C88077c.m277194d(RewardsTrackingProviderFactoryKt.USER);

        /* renamed from: j */
        public static final C88077c f249696j = C88077c.m277194d("os");

        /* renamed from: k */
        public static final C88077c f249697k = C88077c.m277194d("device");

        /* renamed from: l */
        public static final C88077c f249698l = C88077c.m277194d(Key.EVENTS);

        /* renamed from: m */
        public static final C88077c f249699m = C88077c.m277194d("generatorType");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e eVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249688b, eVar.mo195192g());
            interfaceC88079e.mo29344a(f249689c, eVar.m195195j());
            interfaceC88079e.mo29344a(f249690d, eVar.mo195188c());
            interfaceC88079e.mo29347d(f249691e, eVar.mo195197l());
            interfaceC88079e.mo29344a(f249692f, eVar.mo195190e());
            interfaceC88079e.mo29348e(f249693g, eVar.mo195199n());
            interfaceC88079e.mo29344a(f249694h, eVar.mo195187b());
            interfaceC88079e.mo29344a(f249695i, eVar.mo195198m());
            interfaceC88079e.mo29344a(f249696j, eVar.mo195196k());
            interfaceC88079e.mo29344a(f249697k, eVar.mo195189d());
            interfaceC88079e.mo29344a(f249698l, eVar.mo195191f());
            interfaceC88079e.mo29346c(f249699m, eVar.mo195193h());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$k */
    public static final class k implements InterfaceC88078d<AbstractC62696f0.e.d.a> {

        /* renamed from: a */
        public static final k f249700a = new k();

        /* renamed from: b */
        public static final C88077c f249701b = C88077c.m277194d("execution");

        /* renamed from: c */
        public static final C88077c f249702c = C88077c.m277194d("customAttributes");

        /* renamed from: d */
        public static final C88077c f249703d = C88077c.m277194d("internalKeys");

        /* renamed from: e */
        public static final C88077c f249704e = C88077c.m277194d("background");

        /* renamed from: f */
        public static final C88077c f249705f = C88077c.m277194d("currentProcessDetails");

        /* renamed from: g */
        public static final C88077c f249706g = C88077c.m277194d("appProcessDetails");

        /* renamed from: h */
        public static final C88077c f249707h = C88077c.m277194d("uiOrientation");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.a aVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249701b, aVar.mo195267f());
            interfaceC88079e.mo29344a(f249702c, aVar.mo195266e());
            interfaceC88079e.mo29344a(f249703d, aVar.mo195268g());
            interfaceC88079e.mo29344a(f249704e, aVar.mo195264c());
            interfaceC88079e.mo29344a(f249705f, aVar.mo195265d());
            interfaceC88079e.mo29344a(f249706g, aVar.mo195263b());
            interfaceC88079e.mo29346c(f249707h, aVar.mo195269h());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$l */
    public static final class l implements InterfaceC88078d<AbstractC62696f0.e.d.a.b.AbstractC90071a> {

        /* renamed from: a */
        public static final l f249708a = new l();

        /* renamed from: b */
        public static final C88077c f249709b = C88077c.m277194d("baseAddress");

        /* renamed from: c */
        public static final C88077c f249710c = C88077c.m277194d("size");

        /* renamed from: d */
        public static final C88077c f249711d = C88077c.m277194d("name");

        /* renamed from: e */
        public static final C88077c f249712e = C88077c.m277194d("uuid");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.a.b.AbstractC90071a abstractC90071a, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29347d(f249709b, abstractC90071a.mo195286b());
            interfaceC88079e.mo29347d(f249710c, abstractC90071a.mo195288d());
            interfaceC88079e.mo29344a(f249711d, abstractC90071a.mo195287c());
            interfaceC88079e.mo29344a(f249712e, abstractC90071a.m195290f());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$m */
    public static final class m implements InterfaceC88078d<AbstractC62696f0.e.d.a.b> {

        /* renamed from: a */
        public static final m f249713a = new m();

        /* renamed from: b */
        public static final C88077c f249714b = C88077c.m277194d("threads");

        /* renamed from: c */
        public static final C88077c f249715c = C88077c.m277194d("exception");

        /* renamed from: d */
        public static final C88077c f249716d = C88077c.m277194d("appExitInfo");

        /* renamed from: e */
        public static final C88077c f249717e = C88077c.m277194d("signal");

        /* renamed from: f */
        public static final C88077c f249718f = C88077c.m277194d("binaries");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.a.b bVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249714b, bVar.mo195284f());
            interfaceC88079e.mo29344a(f249715c, bVar.mo195282d());
            interfaceC88079e.mo29344a(f249716d, bVar.mo195280b());
            interfaceC88079e.mo29344a(f249717e, bVar.mo195283e());
            interfaceC88079e.mo29344a(f249718f, bVar.mo195281c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$n */
    public static final class n implements InterfaceC88078d<AbstractC62696f0.e.d.a.b.c> {

        /* renamed from: a */
        public static final n f249719a = new n();

        /* renamed from: b */
        public static final C88077c f249720b = C88077c.m277194d("type");

        /* renamed from: c */
        public static final C88077c f249721c = C88077c.m277194d("reason");

        /* renamed from: d */
        public static final C88077c f249722d = C88077c.m277194d("frames");

        /* renamed from: e */
        public static final C88077c f249723e = C88077c.m277194d("causedBy");

        /* renamed from: f */
        public static final C88077c f249724f = C88077c.m277194d("overflowCount");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.a.b.c cVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249720b, cVar.mo195308f());
            interfaceC88079e.mo29344a(f249721c, cVar.mo195307e());
            interfaceC88079e.mo29344a(f249722d, cVar.mo195305c());
            interfaceC88079e.mo29344a(f249723e, cVar.mo195304b());
            interfaceC88079e.mo29346c(f249724f, cVar.mo195306d());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$o */
    public static final class o implements InterfaceC88078d<AbstractC62696f0.e.d.a.b.AbstractC90075d> {

        /* renamed from: a */
        public static final o f249725a = new o();

        /* renamed from: b */
        public static final C88077c f249726b = C88077c.m277194d("name");

        /* renamed from: c */
        public static final C88077c f249727c = C88077c.m277194d(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE);

        /* renamed from: d */
        public static final C88077c f249728d = C88077c.m277194d(PlaceTypes.ADDRESS);

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.a.b.AbstractC90075d abstractC90075d, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249726b, abstractC90075d.mo195318d());
            interfaceC88079e.mo29344a(f249727c, abstractC90075d.mo195317c());
            interfaceC88079e.mo29347d(f249728d, abstractC90075d.mo195316b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$p */
    public static final class p implements InterfaceC88078d<AbstractC62696f0.e.d.a.b.AbstractC90077e> {

        /* renamed from: a */
        public static final p f249729a = new p();

        /* renamed from: b */
        public static final C88077c f249730b = C88077c.m277194d("name");

        /* renamed from: c */
        public static final C88077c f249731c = C88077c.m277194d("importance");

        /* renamed from: d */
        public static final C88077c f249732d = C88077c.m277194d("frames");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.a.b.AbstractC90077e abstractC90077e, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249730b, abstractC90077e.mo195326d());
            interfaceC88079e.mo29346c(f249731c, abstractC90077e.mo195325c());
            interfaceC88079e.mo29344a(f249732d, abstractC90077e.mo195324b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$q */
    public static final class q implements InterfaceC88078d<AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b> {

        /* renamed from: a */
        public static final q f249733a = new q();

        /* renamed from: b */
        public static final C88077c f249734b = C88077c.m277194d("pc");

        /* renamed from: c */
        public static final C88077c f249735c = C88077c.m277194d("symbol");

        /* renamed from: d */
        public static final C88077c f249736d = C88077c.m277194d("file");

        /* renamed from: e */
        public static final C88077c f249737e = C88077c.m277194d("offset");

        /* renamed from: f */
        public static final C88077c f249738f = C88077c.m277194d("importance");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b abstractC90079b, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29347d(f249734b, abstractC90079b.mo195335e());
            interfaceC88079e.mo29344a(f249735c, abstractC90079b.mo195336f());
            interfaceC88079e.mo29344a(f249736d, abstractC90079b.mo195332b());
            interfaceC88079e.mo29347d(f249737e, abstractC90079b.mo195334d());
            interfaceC88079e.mo29346c(f249738f, abstractC90079b.mo195333c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$r */
    public static final class r implements InterfaceC88078d<AbstractC62696f0.e.d.a.c> {

        /* renamed from: a */
        public static final r f249739a = new r();

        /* renamed from: b */
        public static final C88077c f249740b = C88077c.m277194d("processName");

        /* renamed from: c */
        public static final C88077c f249741c = C88077c.m277194d("pid");

        /* renamed from: d */
        public static final C88077c f249742d = C88077c.m277194d("importance");

        /* renamed from: e */
        public static final C88077c f249743e = C88077c.m277194d("defaultProcess");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.a.c cVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249740b, cVar.mo195346d());
            interfaceC88079e.mo29346c(f249741c, cVar.mo195345c());
            interfaceC88079e.mo29346c(f249742d, cVar.mo195344b());
            interfaceC88079e.mo29348e(f249743e, cVar.mo195347e());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$s */
    public static final class s implements InterfaceC88078d<AbstractC62696f0.e.d.c> {

        /* renamed from: a */
        public static final s f249744a = new s();

        /* renamed from: b */
        public static final C88077c f249745b = C88077c.m277194d("batteryLevel");

        /* renamed from: c */
        public static final C88077c f249746c = C88077c.m277194d("batteryVelocity");

        /* renamed from: d */
        public static final C88077c f249747d = C88077c.m277194d("proximityOn");

        /* renamed from: e */
        public static final C88077c f249748e = C88077c.m277194d(ListElement.JSON_PROPERTY_ORIENTATION);

        /* renamed from: f */
        public static final C88077c f249749f = C88077c.m277194d("ramUsed");

        /* renamed from: g */
        public static final C88077c f249750g = C88077c.m277194d("diskUsed");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.c cVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249745b, cVar.mo195361b());
            interfaceC88079e.mo29346c(f249746c, cVar.mo195362c());
            interfaceC88079e.mo29348e(f249747d, cVar.mo195366g());
            interfaceC88079e.mo29346c(f249748e, cVar.mo195364e());
            interfaceC88079e.mo29347d(f249749f, cVar.mo195365f());
            interfaceC88079e.mo29347d(f249750g, cVar.mo195363d());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$t */
    public static final class t implements InterfaceC88078d<AbstractC62696f0.e.d> {

        /* renamed from: a */
        public static final t f249751a = new t();

        /* renamed from: b */
        public static final C88077c f249752b = C88077c.m277194d("timestamp");

        /* renamed from: c */
        public static final C88077c f249753c = C88077c.m277194d("type");

        /* renamed from: d */
        public static final C88077c f249754d = C88077c.m277194d("app");

        /* renamed from: e */
        public static final C88077c f249755e = C88077c.m277194d("device");

        /* renamed from: f */
        public static final C88077c f249756f = C88077c.m277194d("log");

        /* renamed from: g */
        public static final C88077c f249757g = C88077c.m277194d("rollouts");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d dVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29347d(f249752b, dVar.mo195259f());
            interfaceC88079e.mo29344a(f249753c, dVar.mo195260g());
            interfaceC88079e.mo29344a(f249754d, dVar.mo195255b());
            interfaceC88079e.mo29344a(f249755e, dVar.mo195256c());
            interfaceC88079e.mo29344a(f249756f, dVar.mo195257d());
            interfaceC88079e.mo29344a(f249757g, dVar.mo195258e());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$u */
    public static final class u implements InterfaceC88078d<AbstractC62696f0.e.d.AbstractC90082d> {

        /* renamed from: a */
        public static final u f249758a = new u();

        /* renamed from: b */
        public static final C88077c f249759b = C88077c.m277194d("content");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.AbstractC90082d abstractC90082d, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249759b, abstractC90082d.mo195375b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$v */
    public static final class v implements InterfaceC88078d<AbstractC62696f0.e.d.AbstractC90083e> {

        /* renamed from: a */
        public static final v f249760a = new v();

        /* renamed from: b */
        public static final C88077c f249761b = C88077c.m277194d("rolloutVariant");

        /* renamed from: c */
        public static final C88077c f249762c = C88077c.m277194d("parameterKey");

        /* renamed from: d */
        public static final C88077c f249763d = C88077c.m277194d("parameterValue");

        /* renamed from: e */
        public static final C88077c f249764e = C88077c.m277194d("templateVersion");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.AbstractC90083e abstractC90083e, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249761b, abstractC90083e.mo195381d());
            interfaceC88079e.mo29344a(f249762c, abstractC90083e.mo195379b());
            interfaceC88079e.mo29344a(f249763d, abstractC90083e.mo195380c());
            interfaceC88079e.mo29347d(f249764e, abstractC90083e.mo195382e());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$w */
    public static final class w implements InterfaceC88078d<AbstractC62696f0.e.d.AbstractC90083e.b> {

        /* renamed from: a */
        public static final w f249765a = new w();

        /* renamed from: b */
        public static final C88077c f249766b = C88077c.m277194d("rolloutId");

        /* renamed from: c */
        public static final C88077c f249767c = C88077c.m277194d("variantId");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.AbstractC90083e.b bVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249766b, bVar.mo195389b());
            interfaceC88079e.mo29344a(f249767c, bVar.mo195390c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$x */
    public static final class x implements InterfaceC88078d<AbstractC62696f0.e.d.f> {

        /* renamed from: a */
        public static final x f249768a = new x();

        /* renamed from: b */
        public static final C88077c f249769b = C88077c.m277194d("assignments");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.d.f fVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249769b, fVar.mo195395b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$y */
    public static final class y implements InterfaceC88078d<AbstractC62696f0.e.AbstractC90084e> {

        /* renamed from: a */
        public static final y f249770a = new y();

        /* renamed from: b */
        public static final C88077c f249771b = C88077c.m277194d(C20314k.a.f69530b);

        /* renamed from: c */
        public static final C88077c f249772c = C88077c.m277194d("version");

        /* renamed from: d */
        public static final C88077c f249773d = C88077c.m277194d("buildVersion");

        /* renamed from: e */
        public static final C88077c f249774e = C88077c.m277194d("jailbroken");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.AbstractC90084e abstractC90084e, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29346c(f249771b, abstractC90084e.mo195400c());
            interfaceC88079e.mo29344a(f249772c, abstractC90084e.mo195401d());
            interfaceC88079e.mo29344a(f249773d, abstractC90084e.mo195399b());
            interfaceC88079e.mo29348e(f249774e, abstractC90084e.mo195402e());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: qn3.a$z */
    public static final class z implements InterfaceC88078d<AbstractC62696f0.e.f> {

        /* renamed from: a */
        public static final z f249775a = new z();

        /* renamed from: b */
        public static final C88077c f249776b = C88077c.m277194d(ConditionArgument.JSON_PROPERTY_IDENTIFIER);

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC62696f0.e.f fVar, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f249776b, fVar.mo195081b());
        }
    }

    @Override // ao3.InterfaceC5019a
    /* renamed from: a */
    public void mo23759a(InterfaceC5020b<?> interfaceC5020b) {
        d dVar = d.f249648a;
        interfaceC5020b.mo23760a(AbstractC62696f0.class, dVar);
        interfaceC5020b.mo23760a(C62687b.class, dVar);
        j jVar = j.f249687a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.class, jVar);
        interfaceC5020b.mo23760a(C62699h.class, jVar);
        g gVar = g.f249667a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.a.class, gVar);
        interfaceC5020b.mo23760a(C62700i.class, gVar);
        h hVar = h.f249675a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.a.b.class, hVar);
        interfaceC5020b.mo23760a(C62701j.class, hVar);
        z zVar = z.f249775a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.f.class, zVar);
        interfaceC5020b.mo23760a(C62686a0.class, zVar);
        y yVar = y.f249770a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.AbstractC90084e.class, yVar);
        interfaceC5020b.mo23760a(C62717z.class, yVar);
        i iVar = i.f249677a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.c.class, iVar);
        interfaceC5020b.mo23760a(C62702k.class, iVar);
        t tVar = t.f249751a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.class, tVar);
        interfaceC5020b.mo23760a(C62703l.class, tVar);
        k kVar = k.f249700a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.a.class, kVar);
        interfaceC5020b.mo23760a(C62704m.class, kVar);
        m mVar = m.f249713a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.a.b.class, mVar);
        interfaceC5020b.mo23760a(C62705n.class, mVar);
        p pVar = p.f249729a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.a.b.AbstractC90077e.class, pVar);
        interfaceC5020b.mo23760a(C62709r.class, pVar);
        q qVar = q.f249733a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.class, qVar);
        interfaceC5020b.mo23760a(C62710s.class, qVar);
        n nVar = n.f249719a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.a.b.c.class, nVar);
        interfaceC5020b.mo23760a(C62707p.class, nVar);
        b bVar = b.f249635a;
        interfaceC5020b.mo23760a(AbstractC62696f0.a.class, bVar);
        interfaceC5020b.mo23760a(C62689c.class, bVar);
        a aVar = a.f249631a;
        interfaceC5020b.mo23760a(AbstractC62696f0.a.AbstractC90067a.class, aVar);
        interfaceC5020b.mo23760a(C62691d.class, aVar);
        o oVar = o.f249725a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.a.b.AbstractC90075d.class, oVar);
        interfaceC5020b.mo23760a(C62708q.class, oVar);
        l lVar = l.f249708a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.a.b.AbstractC90071a.class, lVar);
        interfaceC5020b.mo23760a(C62706o.class, lVar);
        c cVar = c.f249645a;
        interfaceC5020b.mo23760a(AbstractC62696f0.c.class, cVar);
        interfaceC5020b.mo23760a(C62693e.class, cVar);
        r rVar = r.f249739a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.a.c.class, rVar);
        interfaceC5020b.mo23760a(C62711t.class, rVar);
        s sVar = s.f249744a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.c.class, sVar);
        interfaceC5020b.mo23760a(C62712u.class, sVar);
        u uVar = u.f249758a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.AbstractC90082d.class, uVar);
        interfaceC5020b.mo23760a(C62713v.class, uVar);
        x xVar = x.f249768a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.f.class, xVar);
        interfaceC5020b.mo23760a(C62716y.class, xVar);
        v vVar = v.f249760a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.AbstractC90083e.class, vVar);
        interfaceC5020b.mo23760a(C62714w.class, vVar);
        w wVar = w.f249765a;
        interfaceC5020b.mo23760a(AbstractC62696f0.e.d.AbstractC90083e.b.class, wVar);
        interfaceC5020b.mo23760a(C62715x.class, wVar);
        e eVar = e.f249661a;
        interfaceC5020b.mo23760a(AbstractC62696f0.d.class, eVar);
        interfaceC5020b.mo23760a(C62695f.class, eVar);
        f fVar = f.f249664a;
        interfaceC5020b.mo23760a(AbstractC62696f0.d.b.class, fVar);
        interfaceC5020b.mo23760a(C62697g.class, fVar);
    }
}

package io.branch.referral;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.app.C3731a;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import cs3.InterfaceC20623a;
import io.ably.lib.util.AgentHeaderCreator;
import io.branch.referral.AbstractC35125d0;
import io.branch.referral.AbstractC35143m0;
import io.branch.referral.C35129f0;
import io.branch.referral.C35134i;
import io.branch.referral.network.BranchRemoteInterface;
import io.branch.referral.network.C35147a;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Branch.java */
/* renamed from: io.branch.referral.c */
/* loaded from: classes11.dex */
public class C35122c {

    /* renamed from: A */
    public static boolean f133678A;

    /* renamed from: B */
    public static boolean f133679B;

    /* renamed from: C */
    public static C35122c f133680C;

    /* renamed from: D */
    public static boolean f133681D;

    /* renamed from: E */
    public static boolean f133682E;

    /* renamed from: F */
    public static final String[] f133683F;

    /* renamed from: G */
    public static String f133684G;

    /* renamed from: H */
    public static boolean f133685H;

    /* renamed from: I */
    public static String f133686I;

    /* renamed from: J */
    public static String f133687J;

    /* renamed from: t */
    public static final String f133688t;

    /* renamed from: u */
    public static final String f133689u;

    /* renamed from: v */
    public static boolean f133690v;

    /* renamed from: w */
    public static String f133691w;

    /* renamed from: x */
    public static boolean f133692x;

    /* renamed from: y */
    public static boolean f133693y;

    /* renamed from: z */
    public static boolean f133694z;

    /* renamed from: a */
    public JSONObject f133695a;

    /* renamed from: c */
    public final C35121b0 f133697c;

    /* renamed from: d */
    public final C35163z f133698d;

    /* renamed from: e */
    public final C35138k f133699e;

    /* renamed from: f */
    public final Context f133700f;

    /* renamed from: g */
    public final C35142m f133701g;

    /* renamed from: h */
    public final C35135i0 f133702h;

    /* renamed from: m */
    public WeakReference<Activity> f133707m;

    /* renamed from: q */
    public C35124d f133711q;

    /* renamed from: r */
    public final C35149o0 f133712r;

    /* renamed from: s */
    public i f133713s;

    /* renamed from: i */
    public final ConcurrentHashMap<C35132h, String> f133703i = new ConcurrentHashMap<>();

    /* renamed from: j */
    public h f133704j = h.PENDING;

    /* renamed from: k */
    public j f133705k = j.UNINITIALISED;

    /* renamed from: l */
    public boolean f133706l = false;

    /* renamed from: n */
    public CountDownLatch f133708n = null;

    /* renamed from: o */
    public CountDownLatch f133709o = null;

    /* renamed from: p */
    public boolean f133710p = false;

    /* renamed from: b */
    public BranchRemoteInterface f133696b = new C35147a(this);

    /* compiled from: Branch.java */
    /* renamed from: io.branch.referral.c$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C35122c.this.m104946r0();
        }
    }

    /* compiled from: Branch.java */
    /* renamed from: io.branch.referral.c$b */
    public class b implements AbstractC35143m0.f {

        /* renamed from: a */
        public final /* synthetic */ AbstractC35125d0 f133715a;

        public b(AbstractC35125d0 abstractC35125d0) {
            this.f133715a = abstractC35125d0;
        }

        @Override // io.branch.referral.AbstractC35143m0.f
        /* renamed from: a */
        public void mo104957a() {
            this.f133715a.m104983C(AbstractC35125d0.b.INSTALL_REFERRER_FETCH_WAIT_LOCK);
            C35122c.this.f133702h.m105106w("onInstallReferrersFinished");
        }
    }

    /* compiled from: Branch.java */
    /* renamed from: io.branch.referral.c$c */
    public class c implements AbstractC35143m0.e {
        public c() {
        }

        @Override // io.branch.referral.AbstractC35143m0.e
        /* renamed from: a */
        public void mo104958a() {
            C35122c.this.f133702h.m105084A(AbstractC35125d0.b.GAID_FETCH_WAIT_LOCK);
            C35122c.this.f133702h.m105106w("onAdsParamsFetchFinished");
        }
    }

    /* compiled from: Branch.java */
    /* renamed from: io.branch.referral.c$d */
    public interface d {
        /* renamed from: a */
        void mo41029a(String str, C35128f c35128f);
    }

    /* compiled from: Branch.java */
    /* renamed from: io.branch.referral.c$e */
    public interface e {
    }

    /* compiled from: Branch.java */
    /* renamed from: io.branch.referral.c$f */
    public interface f {
        /* renamed from: a */
        void mo37350a(JSONObject jSONObject, C35128f c35128f);
    }

    /* compiled from: Branch.java */
    /* renamed from: io.branch.referral.c$g */
    public class g extends AsyncTask<AbstractC35125d0, Void, C35141l0> {
        public g() {
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C35141l0 doInBackground(AbstractC35125d0... abstractC35125d0Arr) {
            BranchRemoteInterface branchRemoteInterface = C35122c.this.f133696b;
            JSONObject jSONObjectM105005k = abstractC35125d0Arr[0].m105005k();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(C35122c.this.f133697c.m104832d());
            EnumC35162y enumC35162y = EnumC35162y.GetURL;
            sb4.append(enumC35162y.m105257b());
            return branchRemoteInterface.m105170f(jSONObjectM105005k, sb4.toString(), enumC35162y.m105257b(), C35122c.this.f133697c.m104850n());
        }

        public /* synthetic */ g(C35122c c35122c, a aVar) {
            this();
        }
    }

    /* compiled from: Branch.java */
    /* renamed from: io.branch.referral.c$h */
    public enum h {
        PENDING,
        READY
    }

    /* compiled from: Branch.java */
    /* renamed from: io.branch.referral.c$i */
    public static class i {

        /* renamed from: a */
        public f f133722a;

        /* renamed from: b */
        public boolean f133723b;

        /* renamed from: c */
        public int f133724c;

        /* renamed from: d */
        public Uri f133725d;

        /* renamed from: e */
        public Boolean f133726e;

        /* renamed from: f */
        public boolean f133727f;

        public /* synthetic */ i(Activity activity, a aVar) {
            this(activity);
        }

        /* renamed from: a */
        public final void m104961a(i iVar) {
            C35122c.m104877S().f133713s = this;
            C35134i.m105076l("Session initialization deferred until plugin invokes notifyNativeToInit()\nCaching Session Builder " + C35122c.m104877S().f133713s + "\nuri: " + C35122c.m104877S().f133713s.f133725d + "\ncallback: " + C35122c.m104877S().f133713s.f133722a + "\nisReInitializing: " + C35122c.m104877S().f133713s.f133727f + "\ndelay: " + C35122c.m104877S().f133713s.f133724c + "\nisAutoInitialization: " + C35122c.m104877S().f133713s.f133723b + "\nignoreIntent: " + C35122c.m104877S().f133713s.f133726e);
        }

        /* renamed from: b */
        public void m104962b() throws JSONException {
            C35134i.m105076l("Beginning session initialization");
            C35134i.m105076l("Session uri is " + this.f133725d);
            C35134i.m105076l("Callback is " + this.f133722a);
            C35134i.m105076l("Is auto init " + this.f133723b);
            C35134i.m105076l("Will ignore intent " + this.f133726e);
            C35134i.m105076l("Is reinitializing " + this.f133727f);
            if (C35122c.f133682E) {
                C35134i.m105076l("Session init is deferred until signaled by plugin.");
                m104961a(this);
                return;
            }
            C35122c c35122cM104877S = C35122c.m104877S();
            if (c35122cM104877S == null) {
                C35134i.m105071e("Branch is not setup properly, make sure to call getAutoInstance in your application class or declare BranchApp in your manifest.");
                return;
            }
            Boolean bool = this.f133726e;
            if (bool != null) {
                C35122c.m104892k(bool.booleanValue());
            }
            Activity activityM104915N = c35122cM104877S.m104915N();
            Intent intent = activityM104915N != null ? activityM104915N.getIntent() : null;
            if (activityM104915N != null && intent != null && C3731a.m16205c(activityM104915N) != null) {
                C35121b0.m104788z(activityM104915N).m104864u0(C3731a.m16205c(activityM104915N).toString());
            }
            Uri uri = this.f133725d;
            if (uri != null) {
                c35122cM104877S.m104942p0(uri, activityM104915N);
            } else if (this.f133727f && c35122cM104877S.m104933k0(intent)) {
                c35122cM104877S.m104942p0(intent != null ? intent.getData() : null, activityM104915N);
            } else if (this.f133727f) {
                f fVar = this.f133722a;
                if (fVar != null) {
                    fVar.mo37350a(null, new C35128f("", -119));
                    return;
                }
                return;
            }
            C35134i.m105076l("isInstantDeepLinkPossible " + c35122cM104877S.f133710p);
            if (c35122cM104877S.f133710p) {
                c35122cM104877S.f133710p = false;
                f fVar2 = this.f133722a;
                if (fVar2 != null) {
                    fVar2.mo37350a(c35122cM104877S.m104921U(), null);
                }
                C35122c.m104877S().f133702h.m105086b(EnumC35159v.InstantDeepLinkSession.m105251b(), InterfaceC20301b.a.f69438p);
                c35122cM104877S.m104934l();
                this.f133722a = null;
            }
            if (this.f133724c > 0) {
                C35122c.m104874B(true);
            }
            AbstractC35131g0 abstractC35131g0M104919R = c35122cM104877S.m104919R(this.f133722a, this.f133723b);
            C35134i.m105067a("Creating " + abstractC35131g0M104919R + " from init on thread " + Thread.currentThread().getName());
            c35122cM104877S.m104926d0(abstractC35131g0M104919R, this.f133724c);
        }

        /* renamed from: c */
        public i m104963c(boolean z14) {
            this.f133723b = z14;
            return this;
        }

        /* renamed from: d */
        public void m104964d() throws JSONException {
            this.f133727f = true;
            m104962b();
        }

        /* renamed from: e */
        public i m104965e(f fVar) {
            C35134i.m105076l("InitSessionBuilder setting BranchReferralInitListener withCallback with " + fVar);
            this.f133722a = fVar;
            return this;
        }

        /* renamed from: f */
        public i m104966f(Uri uri) {
            C35134i.m105076l("InitSessionBuilder setting withData with " + uri);
            this.f133725d = uri;
            return this;
        }

        public i(Activity activity) {
            C35122c c35122cM104877S = C35122c.m104877S();
            if (activity != null) {
                if (c35122cM104877S.m104915N() == null || !c35122cM104877S.m104915N().getLocalClassName().equals(activity.getLocalClassName())) {
                    c35122cM104877S.f133707m = new WeakReference<>(activity);
                }
            }
        }
    }

    /* compiled from: Branch.java */
    /* renamed from: io.branch.referral.c$j */
    public enum j {
        INITIALISED,
        INITIALISING,
        UNINITIALISED
    }

    /* compiled from: Branch.java */
    /* renamed from: io.branch.referral.c$k */
    public interface k {
        /* renamed from: a */
        void m104968a(boolean z14, JSONObject jSONObject, C35128f c35128f);
    }

    static {
        String str = "io.branch.sdk.android:library:" + m104880Y();
        f133688t = str;
        f133689u = "!SDK-VERSION-STRING!:" + str;
        f133691w = "";
        f133693y = false;
        f133694z = false;
        f133679B = false;
        f133681D = false;
        f133682E = false;
        f133683F = new String[]{"extra_launch_uri", "branch_intent"};
        f133684G = null;
        f133685H = false;
        f133686I = null;
        f133687J = null;
    }

    public C35122c(@NonNull Context context) {
        this.f133700f = context;
        this.f133697c = C35121b0.m104788z(context);
        this.f133712r = new C35149o0(context);
        this.f133698d = new C35163z(context);
        this.f133699e = new C35138k(context);
        this.f133701g = new C35142m(context);
        this.f133702h = C35135i0.m105083h(context);
    }

    /* renamed from: B */
    public static void m104874B(boolean z14) {
        f133678A = z14;
    }

    /* renamed from: K */
    public static synchronized C35122c m104875K(@NonNull Context context) {
        try {
            if (f133680C == null) {
                if (C35153s.m105220c(context)) {
                    m104898y();
                }
                m104896u(C35153s.m105219b(context));
                C35153s.m105224g(context);
                C35153s.m105225h(C35153s.m105218a(context));
                C35122c c35122cM104883b0 = m104883b0(context, C35153s.m105222e(context));
                f133680C = c35122cM104883b0;
                C35140l.m105119c(c35122cM104883b0, context);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f133680C;
    }

    /* renamed from: L */
    public static C35122c m104876L(@NonNull Context context, @NonNull String str) {
        if (f133680C == null) {
            if (C35153s.m105220c(context)) {
                m104898y();
            }
            m104896u(C35153s.m105219b(context));
            C35153s.m105224g(context);
            C35153s.m105225h(C35153s.m105218a(context));
            if (!C35121b0.m104784b0(str)) {
                C35134i.m105077m("Warning, Invalid branch key passed! Branch key will be read from manifest instead!");
                str = C35153s.m105222e(context);
            }
            C35122c c35122cM104883b0 = m104883b0(context, str);
            f133680C = c35122cM104883b0;
            C35140l.m105119c(c35122cM104883b0, context);
        }
        return f133680C;
    }

    /* renamed from: S */
    public static synchronized C35122c m104877S() {
        try {
            if (f133680C == null) {
                C35134i.m105076l("Branch instance is not created yet. Make sure you call getAutoInstance(Context).");
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f133680C;
    }

    /* renamed from: V */
    public static String m104878V() {
        return f133687J;
    }

    /* renamed from: W */
    public static String m104879W() {
        return f133686I;
    }

    /* renamed from: Y */
    public static String m104880Y() {
        return "5.12.0";
    }

    /* renamed from: b0 */
    public static synchronized C35122c m104883b0(@NonNull Context context, String str) {
        if (f133680C != null) {
            C35134i.m105077m("Warning, attempted to reinitialize Branch SDK singleton!");
            return f133680C;
        }
        f133680C = new C35122c(context.getApplicationContext());
        if (TextUtils.isEmpty(str)) {
            C35134i.m105077m("Warning: Please enter your branch_key in your project's Manifest file!");
            f133680C.f133697c.m104854p0("bnc_no_value");
        } else {
            f133680C.f133697c.m104854p0(str);
        }
        if (context instanceof Application) {
            f133680C.m104949u0((Application) context);
        }
        return f133680C;
    }

    /* renamed from: f0 */
    public static boolean m104888f0() {
        return f133692x;
    }

    /* renamed from: j */
    public static boolean m104890j() {
        return f133694z;
    }

    /* renamed from: j0 */
    public static boolean m104891j0() {
        return f133679B;
    }

    /* renamed from: k */
    public static void m104892k(boolean z14) {
        f133693y = z14;
    }

    /* renamed from: m0 */
    public static boolean m104893m0() {
        return !f133693y;
    }

    /* renamed from: s0 */
    public static i m104894s0(Activity activity) {
        return new i(activity, null);
    }

    /* renamed from: t0 */
    public static void m104895t0(String str) {
        if (TextUtils.isEmpty(str)) {
            C35134i.m105077m("setAPIUrl: URL cannot be empty or null");
            return;
        }
        if (!str.endsWith(AgentHeaderCreator.AGENT_DIVIDER)) {
            str = str + AgentHeaderCreator.AGENT_DIVIDER;
        }
        C35121b0.m104786f0(str);
        C35134i.m105076l("setAPIUrl: Branch API URL was set to " + str);
    }

    /* renamed from: u */
    public static void m104896u(boolean z14) {
        C35134i.m105076l("deferInitForPluginRuntime " + z14);
        f133682E = z14;
        if (z14) {
            m104874B(z14);
        }
    }

    /* renamed from: w0 */
    public static void m104897w0(String str) {
        C35121b0.f133671k = str;
    }

    /* renamed from: y */
    public static void m104898y() {
        m104899z(null, C35134i.a.DEBUG);
    }

    /* renamed from: z */
    public static void m104899z(InterfaceC20623a interfaceC20623a, C35134i.a aVar) {
        C35134i.m105072f(interfaceC20623a);
        C35134i.m105074h(aVar);
        C35134i.m105073g(true);
        C35134i.m105071e(f133689u);
    }

    /* renamed from: A */
    public final void m104900A() {
        j jVar = this.f133705k;
        j jVar2 = j.UNINITIALISED;
        if (jVar != jVar2) {
            m104954x0(jVar2);
        }
    }

    /* renamed from: A0 */
    public C35122c m104901A0(@NonNull String str) throws JSONException {
        m104929h(EnumC35161x.campaign.m105255b(), str);
        return this;
    }

    /* renamed from: B0 */
    public C35122c m104902B0(@NonNull String str) throws JSONException {
        m104929h(EnumC35161x.partner.m105255b(), str);
        return this;
    }

    /* renamed from: C */
    public final void m104903C(Uri uri, Activity activity) {
        if (uri == null || activity == null) {
            return;
        }
        String scheme = uri.getScheme();
        Intent intent = activity.getIntent();
        if (scheme == null || intent == null) {
            return;
        }
        if ((!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase(CarSearchUrlQueryParams.SCHEME_HTTPS)) || TextUtils.isEmpty(uri.getHost()) || m104932i0(activity)) {
            return;
        }
        if (uri.toString().equalsIgnoreCase(C35151p0.m105202d(this.f133700f).m105204e(uri.toString()))) {
            this.f133697c.m104845k0(uri.toString());
        }
        intent.putExtra(EnumC35155u.BranchLinkUsed.m105229b(), true);
        activity.setIntent(intent);
    }

    /* renamed from: C0 */
    public void m104904C0(@NonNull String str, @NonNull String str2) throws JSONException {
        this.f133697c.m104804H0(str, str2);
    }

    /* renamed from: D */
    public final boolean m104905D(Activity activity) {
        C35134i.m105076l("extractBranchLinkFromIntentExtra " + activity);
        if (activity == null) {
            return false;
        }
        try {
            if (activity.getIntent() == null || activity.getIntent().getExtras() == null || m104932i0(activity)) {
                return false;
            }
            Object obj = activity.getIntent().getExtras().get(EnumC35155u.BranchURI.m105229b());
            String string = obj instanceof String ? (String) obj : obj instanceof Uri ? ((Uri) obj).toString() : null;
            if (TextUtils.isEmpty(string)) {
                return false;
            }
            this.f133697c.m104794C0(string);
            Intent intent = activity.getIntent();
            intent.putExtra(EnumC35155u.BranchLinkUsed.m105229b(), true);
            activity.setIntent(intent);
            return true;
        } catch (Exception e14) {
            C35134i.m105067a(e14.getMessage());
            return false;
        }
    }

    /* renamed from: D0 */
    public void m104906D0() {
        C35135i0 c35135i0 = this.f133702h;
        if (c35135i0 == null) {
            return;
        }
        c35135i0.m105104u();
        this.f133702h.m105084A(AbstractC35125d0.b.SDK_INIT_WAIT_LOCK);
        this.f133702h.m105106w("unlockSDKInitWaitLock");
    }

    /* renamed from: E */
    public final boolean m104907E(Uri uri, Activity activity) {
        String queryParameter;
        String str;
        if (uri != null) {
            try {
                if (!uri.isHierarchical() || (queryParameter = uri.getQueryParameter(EnumC35159v.LinkClickID.m105251b())) == null) {
                    return false;
                }
                this.f133697c.m104790A0(queryParameter);
                String str2 = "link_click_id=" + queryParameter;
                String string = uri.toString();
                if (str2.equals(uri.getQuery())) {
                    str = "\\?" + str2;
                } else if (string.length() - str2.length() == string.indexOf(str2)) {
                    str = "&" + str2;
                } else {
                    str = str2 + "&";
                }
                activity.getIntent().setData(Uri.parse(string.replaceFirst(str, "")));
                activity.getIntent().putExtra(EnumC35155u.BranchLinkUsed.m105229b(), true);
                return true;
            } catch (Exception e14) {
                C35134i.m105067a(e14.getMessage());
            }
        }
        return false;
    }

    /* renamed from: E0 */
    public void m104908E0() {
        C35151p0.m105202d(this.f133700f).m105203c(this.f133700f);
    }

    /* renamed from: F */
    public final void m104909F(Uri uri, Activity activity) throws JSONException {
        C35134i.m105076l("extractExternalUriAndIntentExtras " + uri + " " + activity);
        try {
            if (m104932i0(activity)) {
                return;
            }
            String strM105204e = C35151p0.m105202d(this.f133700f).m105204e(uri.toString());
            this.f133697c.m104860s0(strM105204e);
            if (strM105204e.equals(uri.toString())) {
                Bundle extras = activity.getIntent().getExtras();
                Set<String> setKeySet = extras.keySet();
                if (setKeySet.isEmpty()) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                for (String str : f133683F) {
                    if (setKeySet.contains(str)) {
                        jSONObject.put(str, extras.get(str));
                    }
                }
                if (jSONObject.length() > 0) {
                    this.f133697c.m104858r0(jSONObject.toString());
                }
            }
        } catch (Exception e14) {
            C35134i.m105067a(e14.getMessage());
        }
    }

    /* renamed from: G */
    public final void m104910G(Uri uri, Activity activity) throws JSONException {
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        Intent intent = activity.getIntent();
        if (uri != null) {
            try {
                if (!m104932i0(activity)) {
                    EnumC35155u enumC35155u = EnumC35155u.BranchData;
                    if (!TextUtils.isEmpty(intent.getStringExtra(enumC35155u.m105229b()))) {
                        String stringExtra = intent.getStringExtra(enumC35155u.m105229b());
                        if (stringExtra != null) {
                            JSONObject jSONObject = new JSONObject(stringExtra);
                            jSONObject.put(EnumC35159v.Clicked_Branch_Link.m105251b(), true);
                            this.f133697c.m104808J0(jSONObject.toString());
                            this.f133710p = true;
                        }
                        intent.removeExtra(enumC35155u.m105229b());
                        activity.setIntent(intent);
                        return;
                    }
                    if (uri.isHierarchical() && Boolean.valueOf(uri.getQueryParameter(EnumC35159v.Instant.m105251b())).booleanValue()) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (String str : uri.getQueryParameterNames()) {
                            jSONObject2.put(str, uri.getQueryParameter(str));
                        }
                        jSONObject2.put(EnumC35159v.Clicked_Branch_Link.m105251b(), true);
                        this.f133697c.m104808J0(jSONObject2.toString());
                        this.f133710p = true;
                        return;
                    }
                    return;
                }
            } catch (JSONException e14) {
                C35134i.m105067a(e14.getMessage());
                return;
            }
        }
        if (this.f133697c.m104871y().equals("bnc_no_value")) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(EnumC35159v.IsFirstSession.m105251b(), false);
        this.f133697c.m104808J0(jSONObject3.toString());
        this.f133710p = true;
    }

    /* renamed from: H */
    public String m104911H(C35127e0 c35127e0) {
        if (c35127e0.f133744g || c35127e0.m105026U(this.f133700f)) {
            return null;
        }
        if (this.f133703i.containsKey(c35127e0.m105023R())) {
            String str = this.f133703i.get(c35127e0.m105023R());
            c35127e0.m105029X(str);
            return str;
        }
        if (!c35127e0.m105027V()) {
            return m104912I(c35127e0);
        }
        this.f133702h.m105094k(c35127e0);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: I */
    public final String m104912I(C35127e0 c35127e0) throws ExecutionException, JSONException, InterruptedException, TimeoutException {
        C35141l0 c35141l0;
        try {
            c35141l0 = new g(this, 0 == true ? 1 : 0).execute(c35127e0).get(this.f133697c.m104822V() + 2000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e14) {
            C35134i.m105067a(e14.getMessage());
            c35141l0 = null;
        }
        String strM105024S = c35127e0.m105028W() ? c35127e0.m105024S() : null;
        if (c35141l0 != null && c35141l0.m105125d() == 200) {
            try {
                strM105024S = c35141l0.m105124c().getString("url");
                if (c35127e0.m105023R() != null) {
                    this.f133703i.put(c35127e0.m105023R(), strM105024S);
                }
            } catch (JSONException e15) {
                e15.printStackTrace();
            }
        }
        return strM105024S;
    }

    /* renamed from: J */
    public Context m104913J() {
        return this.f133700f;
    }

    /* renamed from: M */
    public BranchRemoteInterface m104914M() {
        return this.f133696b;
    }

    /* renamed from: N */
    public Activity m104915N() {
        WeakReference<Activity> weakReference = this.f133707m;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: O */
    public C35163z m104916O() {
        return this.f133698d;
    }

    /* renamed from: P */
    public JSONObject m104917P() {
        return m104931i(m104948t(this.f133697c.m104871y()));
    }

    /* renamed from: Q */
    public j m104918Q() {
        return this.f133705k;
    }

    /* renamed from: R */
    public AbstractC35131g0 m104919R(f fVar, boolean z14) {
        return this.f133702h.m105097n() ? new C35139k0(this.f133700f, fVar, z14) : new C35137j0(this.f133700f, fVar, z14);
    }

    /* renamed from: T */
    public void m104920T(C35129f0.a aVar, int i14) {
        if (this.f133700f != null) {
            this.f133702h.m105094k(new C35129f0(this.f133700f, EnumC35162y.GetLATD, aVar, i14));
        }
    }

    /* renamed from: U */
    public JSONObject m104921U() {
        return m104931i(m104948t(this.f133697c.m104819S()));
    }

    /* renamed from: X */
    public C35121b0 m104922X() {
        return this.f133697c;
    }

    /* renamed from: Z */
    public ShareLinkManager m104923Z() {
        return null;
    }

    /* renamed from: a0 */
    public C35149o0 m104924a0() {
        return this.f133712r;
    }

    /* renamed from: c0 */
    public final void m104925c0(AbstractC35125d0 abstractC35125d0, boolean z14) {
        C35134i.m105076l("initTasks " + abstractC35125d0 + " ignoreWaitLocks " + z14);
        if (!z14) {
            if (this.f133704j != h.READY && m104893m0()) {
                C35134i.m105076l("Adding INTENT_PENDING_WAIT_LOCK");
                abstractC35125d0.m104998b(AbstractC35125d0.b.INTENT_PENDING_WAIT_LOCK);
            }
            abstractC35125d0.m104998b(AbstractC35125d0.b.GAID_FETCH_WAIT_LOCK);
            if (abstractC35125d0 instanceof C35137j0) {
                abstractC35125d0.m104998b(AbstractC35125d0.b.INSTALL_REFERRER_FETCH_WAIT_LOCK);
                this.f133698d.m105264f().m105160d(this.f133700f, new b(abstractC35125d0));
            }
        }
        this.f133698d.m105264f().m105157a(this.f133700f, new c());
    }

    /* renamed from: d0 */
    public final void m104926d0(AbstractC35131g0 abstractC35131g0, int i14) {
        C35134i.m105076l("initializeSession " + abstractC35131g0 + " delay " + i14);
        if (this.f133697c.m104850n() == null || this.f133697c.m104850n().equalsIgnoreCase("bnc_no_value")) {
            m104954x0(j.UNINITIALISED);
            f fVar = abstractC35131g0.f133776k;
            if (fVar != null) {
                fVar.mo37350a(null, new C35128f("Trouble initializing Branch.", -114));
            }
            C35134i.m105077m("Warning: Please enter your branch_key in your project's manifest");
            return;
        }
        if (C35153s.m105221d()) {
            C35134i.m105077m("Warning: You are using your test app's Branch Key. Remember to change it to live Branch Key during deployment.");
        }
        if (i14 > 0) {
            abstractC35131g0.m104998b(AbstractC35125d0.b.USER_SET_WAIT_LOCK);
            new Handler().postDelayed(new a(), i14);
        }
        Intent intent = m104915N() != null ? m104915N().getIntent() : null;
        boolean zM104933k0 = m104933k0(intent);
        j jVarM104918Q = m104918Q();
        C35134i.m105076l("Intent: " + intent + " forceBranchSession: " + zM104933k0 + " initState: " + jVarM104918Q);
        if (jVarM104918Q == j.UNINITIALISED || zM104933k0) {
            if (zM104933k0 && intent != null) {
                intent.removeExtra(EnumC35155u.ForceNewBranchSession.m105229b());
            }
            m104944q0(abstractC35131g0, false, zM104933k0);
            return;
        }
        f fVar2 = abstractC35131g0.f133776k;
        if (fVar2 != null) {
            fVar2.mo37350a(null, new C35128f("Warning.", -118));
        }
    }

    /* renamed from: e0 */
    public final boolean m104927e0(Activity activity) {
        return (activity == null || activity.getIntent() == null || (activity.getIntent().getFlags() & Constants.DEFAULT_MAX_CACHE_SIZE) == 0) ? false : true;
    }

    /* renamed from: g0 */
    public boolean m104928g0() {
        return Boolean.parseBoolean(m104877S().f133702h.f133805f.get(EnumC35159v.InstantDeepLinkSession.m105251b()));
    }

    /* renamed from: h */
    public C35122c m104929h(@NonNull String str, @NonNull String str2) throws JSONException {
        this.f133697c.m104827a(str, str2);
        return this;
    }

    /* renamed from: h0 */
    public boolean m104930h0() {
        return this.f133710p;
    }

    /* renamed from: i */
    public final JSONObject m104931i(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = this.f133695a;
                if (jSONObject2 != null) {
                    if (jSONObject2.length() > 0) {
                        C35134i.m105076l("You're currently in deep link debug mode. Please comment out 'setDeepLinkDebugMode' to receive the deep link parameters from a real Branch link");
                    }
                    Iterator<String> itKeys = this.f133695a.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, this.f133695a.get(next));
                    }
                }
            } catch (Exception e14) {
                C35134i.m105067a(e14.getMessage());
            }
        }
        return jSONObject;
    }

    /* renamed from: i0 */
    public final boolean m104932i0(Activity activity) {
        boolean z14 = false;
        if (activity != null && activity.getIntent() != null && activity.getIntent().getBooleanExtra(EnumC35155u.BranchLinkUsed.m105229b(), false)) {
            z14 = true;
        }
        C35134i.m105076l("isIntentParamsAlreadyConsumed " + z14);
        return z14;
    }

    /* renamed from: k0 */
    public boolean m104933k0(Intent intent) {
        return m104939o(intent) || m104941p(intent);
    }

    /* renamed from: l */
    public void m104934l() {
        Bundle bundle;
        JSONObject jSONObjectM104921U = m104921U();
        String str = null;
        try {
            EnumC35159v enumC35159v = EnumC35159v.Clicked_Branch_Link;
            if (jSONObjectM104921U.has(enumC35159v.m105251b()) && jSONObjectM104921U.getBoolean(enumC35159v.m105251b())) {
                if (jSONObjectM104921U.length() > 0) {
                    Bundle bundle2 = this.f133700f.getPackageManager().getApplicationInfo(this.f133700f.getPackageName(), 128).metaData;
                    if (bundle2 == null || !bundle2.getBoolean("io.branch.sdk.auto_link_disable", false)) {
                        ActivityInfo[] activityInfoArr = this.f133700f.getPackageManager().getPackageInfo(this.f133700f.getPackageName(), 129).activities;
                        int i14 = 1501;
                        if (activityInfoArr != null) {
                            for (ActivityInfo activityInfo : activityInfoArr) {
                                if (activityInfo != null && (bundle = activityInfo.metaData) != null && ((bundle.getString("io.branch.sdk.auto_link_keys") != null || activityInfo.metaData.getString("io.branch.sdk.auto_link_path") != null) && (m104936m(jSONObjectM104921U, activityInfo) || m104937n(jSONObjectM104921U, activityInfo)))) {
                                    str = activityInfo.name;
                                    i14 = activityInfo.metaData.getInt("io.branch.sdk.auto_link_request_code", 1501);
                                    break;
                                }
                            }
                        }
                        if (str == null || m104915N() == null) {
                            C35134i.m105076l("No activity reference to launch deep linked activity");
                            return;
                        }
                        C35134i.m105076l("deepLinkActivity " + str + " getCurrentActivity " + m104915N());
                        Activity activityM104915N = m104915N();
                        Intent intent = new Intent(activityM104915N, Class.forName(str));
                        intent.putExtra(EnumC35155u.AutoDeepLinked.m105229b(), InterfaceC20301b.a.f69438p);
                        intent.putExtra(EnumC35159v.ReferringData.m105251b(), jSONObjectM104921U.toString());
                        Iterator<String> itKeys = jSONObjectM104921U.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            intent.putExtra(next, jSONObjectM104921U.getString(next));
                        }
                        activityM104915N.startActivityForResult(intent, i14);
                        return;
                    }
                    return;
                }
                return;
            }
            C35134i.m105076l("Does not have Clicked_Branch_Link or Clicked_Branch_Link is false, returning");
        } catch (PackageManager.NameNotFoundException unused) {
            C35134i.m105077m("Warning: Please make sure Activity names set for auto deep link are correct!");
        } catch (ClassNotFoundException unused2) {
            C35134i.m105077m("Warning: Please make sure Activity names set for auto deep link are correct! Error while looking for activity " + ((String) null));
        } catch (Exception unused3) {
        }
    }

    /* renamed from: l0 */
    public boolean m104935l0() {
        return this.f133712r.m105194c();
    }

    /* renamed from: m */
    public final boolean m104936m(JSONObject jSONObject, ActivityInfo activityInfo) {
        if (activityInfo.metaData.getString("io.branch.sdk.auto_link_keys") != null) {
            for (String str : activityInfo.metaData.getString("io.branch.sdk.auto_link_keys").split(",")) {
                if (jSONObject.has(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: n */
    public final boolean m104937n(JSONObject jSONObject, ActivityInfo activityInfo) throws JSONException {
        String string = null;
        try {
            EnumC35159v enumC35159v = EnumC35159v.AndroidDeepLinkPath;
            if (jSONObject.has(enumC35159v.m105251b())) {
                string = jSONObject.getString(enumC35159v.m105251b());
            } else {
                EnumC35159v enumC35159v2 = EnumC35159v.DeepLinkPath;
                if (jSONObject.has(enumC35159v2.m105251b())) {
                    string = jSONObject.getString(enumC35159v2.m105251b());
                }
            }
        } catch (JSONException e14) {
            C35134i.m105067a(e14.getMessage());
        }
        if (activityInfo.metaData.getString("io.branch.sdk.auto_link_path") != null && string != null) {
            for (String str : activityInfo.metaData.getString("io.branch.sdk.auto_link_path").split(",")) {
                if (m104940o0(str.trim(), string)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: n0 */
    public void m104938n0(@NonNull Activity activity) throws JSONException {
        C35134i.m105076l("onIntentReady " + activity + " removing INTENT_PENDING_WAIT_LOCK");
        m104956z0(h.READY);
        this.f133702h.m105084A(AbstractC35125d0.b.INTENT_PENDING_WAIT_LOCK);
        if (activity.getIntent() != null && m104918Q() != j.INITIALISED) {
            m104942p0(activity.getIntent().getData(), activity);
        }
        this.f133702h.m105106w("onIntentReady");
    }

    /* renamed from: o */
    public final boolean m104939o(Intent intent) {
        if (intent != null) {
            return intent.getBooleanExtra(EnumC35155u.ForceNewBranchSession.m105229b(), false);
        }
        return false;
    }

    /* renamed from: o0 */
    public final boolean m104940o0(String str, String str2) {
        String[] strArrSplit = str.split("\\?")[0].split(AgentHeaderCreator.AGENT_DIVIDER);
        String[] strArrSplit2 = str2.split("\\?")[0].split(AgentHeaderCreator.AGENT_DIVIDER);
        if (strArrSplit.length != strArrSplit2.length) {
            return false;
        }
        for (int i14 = 0; i14 < strArrSplit.length && i14 < strArrSplit2.length; i14++) {
            String str3 = strArrSplit[i14];
            if (!str3.equals(strArrSplit2[i14]) && !str3.contains("*")) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: p */
    public final boolean m104941p(Intent intent) {
        if (intent != null) {
            boolean z14 = intent.getStringExtra(EnumC35155u.BranchURI.m105229b()) != null;
            boolean booleanExtra = intent.getBooleanExtra(EnumC35155u.BranchLinkUsed.m105229b(), false);
            if (z14 && !booleanExtra) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p0 */
    public final void m104942p0(Uri uri, Activity activity) throws JSONException {
        C35134i.m105076l("Read params uri: " + uri + " bypassCurrentActivityIntentState: " + f133694z + " intent state: " + this.f133704j);
        if (f133685H) {
            boolean z14 = this.f133704j == h.READY || !this.f133711q.m104978a();
            boolean zM104933k0 = m104933k0(activity != null ? activity.getIntent() : null);
            if (z14 && !zM104933k0) {
                m104910G(uri, activity);
            }
        }
        if (f133694z) {
            this.f133704j = h.READY;
        }
        if (this.f133704j == h.READY) {
            m104909F(uri, activity);
            if (m104905D(activity) || m104927e0(activity) || m104907E(uri, activity)) {
                return;
            }
            m104903C(uri, activity);
        }
    }

    /* renamed from: q */
    public void m104943q() {
        this.f133697c.f133677f.m105116b();
    }

    /* renamed from: q0 */
    public void m104944q0(@NonNull AbstractC35131g0 abstractC35131g0, boolean z14, boolean z15) {
        C35134i.m105076l("registerAppInit " + abstractC35131g0);
        m104954x0(j.INITIALISING);
        AbstractC35131g0 abstractC35131g0M105092i = this.f133702h.m105092i();
        C35134i.m105076l("Ordering init calls");
        this.f133702h.m105105v();
        if (abstractC35131g0M105092i == null || z15) {
            C35134i.m105076l("Moving " + abstractC35131g0 + "  to front of the queue or behind network-in-progress request");
            this.f133702h.m105099p(abstractC35131g0);
        } else {
            C35134i.m105076l("Retrieved " + abstractC35131g0M105092i + " with callback " + abstractC35131g0M105092i.f133776k + " in queue currently");
            abstractC35131g0M105092i.f133776k = abstractC35131g0.f133776k;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(abstractC35131g0M105092i);
            sb4.append(" now has callback ");
            sb4.append(abstractC35131g0.f133776k);
            C35134i.m105076l(sb4.toString());
        }
        C35134i.m105076l("Finished ordering init calls");
        this.f133702h.m105105v();
        m104925c0(abstractC35131g0, z14);
        this.f133702h.m105106w("registerAppInit");
    }

    /* renamed from: r */
    public void m104945r() {
        this.f133702h.m105089e();
    }

    /* renamed from: r0 */
    public void m104946r0() {
        this.f133702h.m105084A(AbstractC35125d0.b.USER_SET_WAIT_LOCK);
        this.f133702h.m105106w("removeSessionInitializationDelay");
    }

    /* renamed from: s */
    public void m104947s() {
        m104943q();
        m104900A();
        this.f133697c.m104808J0("bnc_no_value");
        this.f133697c.m104860s0(null);
        this.f133712r.m105197g(this.f133700f);
    }

    /* renamed from: t */
    public final JSONObject m104948t(String str) {
        if (str.equals("bnc_no_value")) {
            return new JSONObject();
        }
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            try {
                return new JSONObject(new String(C35120b.m104777a(str.getBytes(), 2)));
            } catch (JSONException e14) {
                e14.printStackTrace();
                return new JSONObject();
            }
        }
    }

    /* renamed from: u0 */
    public final void m104949u0(Application application) {
        try {
            C35124d c35124d = new C35124d();
            this.f133711q = c35124d;
            application.unregisterActivityLifecycleCallbacks(c35124d);
            application.registerActivityLifecycleCallbacks(this.f133711q);
            f133681D = true;
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
            f133681D = false;
            C35134i.m105076l(new C35128f("", -108).m105031b());
        }
    }

    /* renamed from: v */
    public void m104950v(boolean z14) {
        C35121b0.m104788z(this.f133700f).m104837g0(z14);
    }

    /* renamed from: v0 */
    public void m104951v0(boolean z14, boolean z15, boolean z16) {
        this.f133697c.m104856q0(z14);
        this.f133697c.m104839h0(z15);
        this.f133697c.m104841i0(z16);
    }

    /* renamed from: w */
    public void m104952w(boolean z14) {
        m104953x(z14, null);
    }

    /* renamed from: x */
    public void m104953x(boolean z14, k kVar) {
        this.f133712r.m105193b(this.f133700f, z14, kVar);
    }

    /* renamed from: x0 */
    public void m104954x0(j jVar) {
        this.f133705k = jVar;
    }

    /* renamed from: y0 */
    public void m104955y0(boolean z14) {
        this.f133710p = z14;
    }

    /* renamed from: z0 */
    public void m104956z0(h hVar) {
        this.f133704j = hVar;
    }
}

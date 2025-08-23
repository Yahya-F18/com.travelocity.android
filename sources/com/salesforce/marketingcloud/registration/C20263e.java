package com.salesforce.marketingcloud.registration;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.collection.C1740b;
import androidx.core.app.C3747q;
import com.appsflyer.AppsFlyerProperties;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.alarms.AbstractC20062a;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.http.EnumC20146a;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20162k;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.messages.push.PushMessageManager;
import com.salesforce.marketingcloud.registration.RegistrationManager;
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdkComponents;
import com.salesforce.marketingcloud.sfmcsdk.modules.ModuleIdentifier;
import com.salesforce.marketingcloud.sfmcsdk.util.SFMCExtension;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import com.salesforce.marketingcloud.util.C20350f;
import com.salesforce.marketingcloud.util.C20354j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.registration.e */
/* loaded from: classes11.dex */
class C20263e implements RegistrationManager {

    /* renamed from: w */
    public static final String f69356w = "Android";

    /* renamed from: x */
    static final String f69357x = "previousRegistrationHash";

    /* renamed from: y */
    static final String f69358y = "lastRegistrationSendTimestamp";

    /* renamed from: d */
    final Set<String> f69359d;

    /* renamed from: e */
    private final Context f69360e;

    /* renamed from: f */
    final MarketingCloudConfig f69361f;

    /* renamed from: g */
    final C20335h f69362g;

    /* renamed from: h */
    final C20063b f69363h;

    /* renamed from: i */
    final C20148c f69364i;

    /* renamed from: j */
    final C20163l f69365j;

    /* renamed from: k */
    final SFMCSdkComponents f69366k;

    /* renamed from: l */
    private final Set<RegistrationManager.RegistrationEventListener> f69367l;

    /* renamed from: m */
    private final C20264f f69368m;

    /* renamed from: n */
    private ConcurrentHashMap<String, String> f69369n;

    /* renamed from: o */
    private ConcurrentSkipListSet<String> f69370o;

    /* renamed from: p */
    private boolean f69371p;

    /* renamed from: q */
    private boolean f69372q;

    /* renamed from: r */
    private boolean f69373r;

    /* renamed from: s */
    private boolean f69374s;

    /* renamed from: t */
    private String f69375t;

    /* renamed from: u */
    private String f69376u;

    /* renamed from: v */
    private String f69377v;

    /* renamed from: com.salesforce.marketingcloud.registration.e$a */
    public class a implements MarketingCloudSdk.WhenReadyListener {

        /* renamed from: a */
        final /* synthetic */ boolean f69378a;

        /* renamed from: com.salesforce.marketingcloud.registration.e$a$a, reason: collision with other inner class name */
        public class CountDownTimerC89609a extends e {

            /* renamed from: com.salesforce.marketingcloud.registration.e$a$a$a, reason: collision with other inner class name */
            public class C89610a extends AbstractRunnableC20158g {
                public C89610a(String str, Object... objArr) {
                    super(str, objArr);
                }

                @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
                /* renamed from: a */
                public void mo57602a() {
                    try {
                        SFMCSdkComponents sFMCSdkComponents = C20263e.this.f69366k;
                        String registrationId = sFMCSdkComponents != null ? sFMCSdkComponents.getRegistrationId() : null;
                        Registration registrationMo58895l = C20263e.this.f69362g.m58988p().mo58895l(C20263e.this.f69362g.mo58975b());
                        C20263e c20263e = C20263e.this;
                        if (C20263e.m58663a(registrationMo58895l, c20263e.f69362g, c20263e.f69361f.delayRegistrationUntilContactKeyIsSet())) {
                            C20263e.this.f69363h.m57587d(AbstractC20062a.a.f68194b);
                            C20263e c20263e2 = C20263e.this;
                            c20263e2.f69364i.m58019a(EnumC20146a.f68701o.m57971a(c20263e2.f69361f, c20263e2.f69362g.mo58976c(), C20262d.m58650a(registrationMo58895l, registrationId)));
                        }
                    } catch (Exception e14) {
                        C20144g.m57928b(RegistrationManager.f69333a, e14, "Failed to get our Registration from local storage.", new Object[0]);
                    }
                }
            }

            public CountDownTimerC89609a(int i14) {
                super(i14);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                C20263e.this.f69365j.m58122b().execute(new C89610a("registration_request", new Object[0]));
            }
        }

        public a(boolean z14) {
            this.f69378a = z14;
        }

        @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
        public void ready(@NonNull MarketingCloudSdk marketingCloudSdk) {
            new CountDownTimerC89609a(this.f69378a ? 1000 : 0).start();
        }
    }

    /* renamed from: com.salesforce.marketingcloud.registration.e$b */
    public class b extends AbstractRunnableC20158g {
        public b(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20263e.this.f69362g.m58988p().mo58894c();
        }
    }

    /* renamed from: com.salesforce.marketingcloud.registration.e$c */
    public class c extends AbstractRunnableC20158g {
        public c(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20263e c20263e = C20263e.this;
            if (C20263e.m58664a(c20263e.f69362g, c20263e.f69361f.delayRegistrationUntilContactKeyIsSet())) {
                C20263e.this.f69363h.m57584b(AbstractC20062a.a.f68194b);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.registration.e$d */
    public static class d implements RegistrationManager.Editor, InterfaceC20261c {

        /* renamed from: j */
        private static final List<String> f69384j;

        /* renamed from: a */
        private final Object f69385a = new Object();

        /* renamed from: b */
        private final Map<String, String> f69386b;

        /* renamed from: c */
        private final Set<String> f69387c;

        /* renamed from: d */
        private String f69388d;

        /* renamed from: e */
        private final f f69389e;

        /* renamed from: f */
        private String f69390f;

        /* renamed from: g */
        private final Map<String, String> f69391g;

        /* renamed from: h */
        private boolean f69392h;

        /* renamed from: i */
        private boolean f69393i;

        static {
            String[] strArr = {"addressId", "alias", "apId", "backgroundRefreshEnabled", "badge", AppsFlyerProperties.CHANNEL, "contactId", "contactKey", "createdBy", "createdDate", "customObjectKey", "device", "deviceId", "deviceType", "gcmSenderId", "hardwareId", "isHonorDst", "lastAppOpen", "lastMessageOpen", "lastSend", "locationEnabled", "messageOpenCount", "modifiedBy", "modifiedDate", "optInDate", "optInMethodId", "optInStatusId", "optOutDate", "optOutMethodId", "optOutStatusId", C20314k.a.f69530b, "platformVersion", "providerToken", "proximityEnabled", "pushAddressExtensionId", "pushApplicationId", "sdkVersion", "sendCount", "source", "sourceObjectId", "status", "systemToken", C20314k.a.f69533e, "utcOffset", "signedString", "quietPushEnabled"};
            ArrayList arrayList = new ArrayList();
            for (int i14 = 0; i14 < 46; i14++) {
                arrayList.add(strArr[i14].toLowerCase(Locale.ENGLISH));
            }
            f69384j = Collections.unmodifiableList(arrayList);
        }

        public d(f fVar, String str, String str2, ConcurrentHashMap<String, String> concurrentHashMap, ConcurrentSkipListSet<String> concurrentSkipListSet, Set<String> set) {
            Comparator comparator = String.CASE_INSENSITIVE_ORDER;
            this.f69386b = new TreeMap(comparator);
            this.f69387c = new TreeSet(comparator);
            this.f69389e = fVar;
            this.f69388d = str;
            this.f69390f = str2;
            this.f69391g = new C20260b(concurrentHashMap);
            Iterator<String> it = concurrentSkipListSet.iterator();
            while (it.hasNext()) {
                String next = it.next();
                this.f69386b.put(next, next);
            }
            this.f69387c.addAll(set);
        }

        /* renamed from: a */
        private boolean m58683a(String str) {
            if (TextUtils.isEmpty(str)) {
                C20144g.m57937e(RegistrationManager.f69333a, "The attribute you provided was null or empty.", new Object[0]);
                return false;
            }
            String strTrim = str.trim();
            if (TextUtils.isEmpty(strTrim)) {
                C20144g.m57937e(RegistrationManager.f69333a, "The attribute you provided was blank.", new Object[0]);
                return false;
            }
            if (f69384j.contains(strTrim.toLowerCase(Locale.ENGLISH))) {
                C20144g.m57937e(RegistrationManager.f69333a, "Attribute key '%s' is invalid and can not be added.  Please see documentation regarding Attributes and Reserved Words.", strTrim);
                return false;
            }
            if (strTrim.length() <= 128) {
                return true;
            }
            C20144g.m57937e(RegistrationManager.f69333a, "Your attribute key was %s characters long.  Attribute keys are restricted to %s characters.  Your attribute key will be truncated.", Integer.valueOf(strTrim.length()), 128);
            return false;
        }

        /* renamed from: b */
        private boolean m58684b(String str) {
            if (str != null) {
                return true;
            }
            C20144g.m57927b(RegistrationManager.f69333a, "Attribute value was null and will not be saved.", new Object[0]);
            return false;
        }

        /* renamed from: c */
        private boolean m58685c(String str) {
            return str == null || TextUtils.getTrimmedLength(str) > 0;
        }

        /* renamed from: d */
        private String m58686d(String str) {
            String validContactKey = SFMCExtension.getValidContactKey(str);
            if (validContactKey == null) {
                C20144g.m57937e(RegistrationManager.f69333a, "An invalid ContactKey will not be transmitted to the Marketing Cloud and was NOT updated with the provided value.", new Object[0]);
            }
            return validContactKey;
        }

        /* renamed from: e */
        private String m58687e(String str) {
            return str != null ? str.trim() : str;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor addTag(String str) {
            String strM58687e = m58687e(str);
            synchronized (this.f69385a) {
                try {
                    if (!TextUtils.isEmpty(strM58687e) && !strM58687e.equals(this.f69386b.put(strM58687e, strM58687e))) {
                        this.f69392h = true;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor addTags(Iterable<String> iterable) {
            if (iterable != null) {
                Iterator<String> it = iterable.iterator();
                while (it.hasNext()) {
                    addTag(it.next());
                }
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor clearAttribute(String str) {
            return !m58683a(str) ? this : setAttribute(str, "");
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor clearAttributes(Iterable<String> iterable) {
            Iterator<String> it = iterable.iterator();
            while (it.hasNext()) {
                clearAttribute(it.next());
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor clearTags() {
            synchronized (this.f69385a) {
                try {
                    if (this.f69386b.keySet().retainAll(this.f69387c)) {
                        this.f69392h = true;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        public boolean commit() {
            f fVar;
            synchronized (this.f69385a) {
                try {
                    if (!this.f69392h || (fVar = this.f69389e) == null) {
                        return false;
                    }
                    fVar.mo58654a(this.f69388d, this.f69390f, this.f69391g, this.f69386b.values(), this.f69393i);
                    return true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor removeTag(String str) {
            if (str == null) {
                return this;
            }
            synchronized (this.f69385a) {
                try {
                    if (!this.f69387c.contains(str) && this.f69386b.remove(str) != null) {
                        this.f69392h = true;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor removeTags(Iterable<String> iterable) {
            if (iterable != null) {
                Iterator<String> it = iterable.iterator();
                while (it.hasNext()) {
                    removeTag(it.next());
                }
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        @Deprecated
        public RegistrationManager.Editor setAttribute(@NonNull String str, @NonNull String str2) {
            return mo58645a(str, str2, true);
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        @Deprecated
        public RegistrationManager.Editor setContactKey(@NonNull String str) {
            return mo58647a(str, true);
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor setSignedString(String str) {
            synchronized (this.f69385a) {
                try {
                    if (m58685c(str)) {
                        this.f69388d = str;
                        this.f69392h = true;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.InterfaceC20261c
        @NonNull
        /* renamed from: a */
        public RegistrationManager.Editor mo58645a(@NonNull String str, @NonNull String str2, boolean z14) {
            synchronized (this.f69385a) {
                try {
                    if (m58683a(str) && m58684b(str2)) {
                        this.f69391g.put(str, str2);
                        this.f69392h = true;
                        this.f69393i = z14;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor addTags(String... strArr) {
            if (strArr != null && strArr.length != 0) {
                for (String str : strArr) {
                    addTag(str);
                }
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor clearAttributes(String... strArr) {
            if (strArr != null && strArr.length != 0) {
                for (String str : strArr) {
                    clearAttribute(str);
                }
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor removeTags(String... strArr) {
            if (strArr != null && strArr.length != 0) {
                for (String str : strArr) {
                    removeTag(str);
                }
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.InterfaceC20261c
        @NonNull
        /* renamed from: a */
        public RegistrationManager.Editor mo58647a(@NonNull String str, boolean z14) {
            String strM58686d = m58686d(str);
            if (strM58686d == null) {
                return this;
            }
            synchronized (this.f69385a) {
                this.f69392h = true;
                this.f69393i = z14;
                this.f69390f = strM58686d;
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.InterfaceC20261c
        @NonNull
        /* renamed from: a */
        public RegistrationManager.Editor mo58646a(@NonNull String str, @NonNull Map<String, String> map, boolean z14) {
            mo58647a(str, z14);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mo58645a(entry.getKey(), entry.getValue(), z14);
            }
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.InterfaceC20261c
        @NonNull
        /* renamed from: a */
        public RegistrationManager.Editor mo58648a(@NonNull Map<String, String> map, boolean z14) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mo58645a(entry.getKey(), entry.getValue(), z14);
            }
            return this;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.registration.e$e */
    public static abstract class e extends CountDownTimer {
        public e(int i14) {
            this(i14, 1000L);
        }

        private e(long j14, long j15) {
            super(j14, j15);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j14) {
        }
    }

    /* renamed from: com.salesforce.marketingcloud.registration.e$f */
    public interface f {
        /* renamed from: a */
        default void m58688a(String str, String str2, Map<String, String> map, Collection<String> collection) {
            mo58654a(str, str2, map, collection, false);
        }

        /* renamed from: a */
        void mo58654a(String str, String str2, Map<String, String> map, Collection<String> collection, boolean z14);
    }

    public C20263e(@NonNull Context context, @NonNull MarketingCloudConfig marketingCloudConfig, @NonNull C20335h c20335h, @NonNull C20264f c20264f, @NonNull C20063b c20063b, @NonNull C20148c c20148c, @NonNull PushMessageManager pushMessageManager, @NonNull C20163l c20163l) {
        this(context, marketingCloudConfig, c20335h, c20264f, c20063b, c20148c, pushMessageManager, c20163l, null);
    }

    /* renamed from: a */
    public void m58666a() {
        this.f69362g.mo58978e().edit().remove(EnumC20146a.f68701o.f68712c + "_device").apply();
        m58672a(false);
    }

    /* renamed from: b */
    public void m58674b() {
        boolean zM59057b = C20350f.m59057b(this.f69360e);
        boolean z14 = zM59057b && C20350f.m59059c(this.f69360e);
        boolean zM16421a = C3747q.m16418c(this.f69360e).m16421a();
        if (zM59057b == this.f69371p && z14 == this.f69372q && zM16421a == this.f69373r) {
            return;
        }
        this.f69371p = zM59057b;
        this.f69372q = z14;
        this.f69373r = zM16421a;
        m58681g();
    }

    /* renamed from: c */
    public void m58676c() {
        this.f69363h.m57587d(AbstractC20062a.a.f68194b);
        m58681g();
    }

    /* renamed from: d */
    public JSONObject m58678d() throws JSONException {
        String strMo58658b;
        Registration registrationM58659a = m58659a(0);
        if (registrationM58659a == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("current_registration", C20162k.m58116b(registrationM58659a));
            if (m58663a(registrationM58659a, this.f69362g, this.f69361f.delayRegistrationUntilContactKeyIsSet()) && (strMo58658b = this.f69362g.mo58976c().mo58658b(InterfaceC20301b.f69433h, null)) != null) {
                jSONObject.put("last_registration_sent", new JSONObject(strMo58658b));
            }
            long j14 = this.f69362g.mo58978e().getLong(f69358y, 0L);
            if (j14 > 0) {
                jSONObject.put("last_sent_timestamp", C20354j.m59071a(new Date(j14)));
            }
            return jSONObject;
        } catch (JSONException e14) {
            C20144g.m57928b(RegistrationManager.f69333a, e14, "Failed to build our component state JSONObject.", new Object[0]);
            return jSONObject;
        }
    }

    /* renamed from: e */
    public void m58679e() {
        m58672a(true);
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    @NonNull
    public RegistrationManager.Editor edit() {
        C20144g.m57923a(RegistrationManager.f69333a, "Changes with this editor will not be saved.", new Object[0]);
        return new d(null, this.f69377v, this.f69375t, this.f69369n, this.f69370o, this.f69359d);
    }

    /* renamed from: f */
    public boolean m58680f() {
        return this.f69374s && C3747q.m16418c(this.f69360e).m16421a();
    }

    /* renamed from: g */
    public void m58681g() {
        m58677c(false);
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    @NonNull
    public Map<String, String> getAttributes() {
        return new HashMap(this.f69369n);
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    public String getContactKey() {
        return this.f69375t;
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    @NonNull
    public String getDeviceId() {
        return this.f69368m.m58696f();
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    public String getSignedString() {
        return this.f69377v;
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    public String getSystemToken() {
        return this.f69376u;
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    @NonNull
    public Set<String> getTags() {
        return new TreeSet((SortedSet) this.f69370o);
    }

    /* renamed from: h */
    public void m58682h() {
        m58681g();
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    public void registerForRegistrationEvents(@NonNull RegistrationManager.RegistrationEventListener registrationEventListener) {
        if (registrationEventListener == null) {
            return;
        }
        synchronized (this.f69367l) {
            this.f69367l.add(registrationEventListener);
        }
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    public void unregisterForRegistrationEvents(@NonNull RegistrationManager.RegistrationEventListener registrationEventListener) {
        synchronized (this.f69367l) {
            this.f69367l.remove(registrationEventListener);
        }
    }

    public C20263e(@NonNull Context context, @NonNull MarketingCloudConfig marketingCloudConfig, @NonNull C20335h c20335h, @NonNull C20264f c20264f, @NonNull C20063b c20063b, @NonNull C20148c c20148c, @NonNull PushMessageManager pushMessageManager, @NonNull C20163l c20163l, SFMCSdkComponents sFMCSdkComponents) {
        Registration registrationM58659a;
        this.f69367l = new C1740b();
        this.f69360e = context;
        this.f69361f = marketingCloudConfig;
        this.f69362g = c20335h;
        this.f69368m = c20264f;
        this.f69363h = c20063b;
        this.f69364i = c20148c;
        this.f69365j = c20163l;
        this.f69366k = sFMCSdkComponents;
        TreeSet treeSet = new TreeSet();
        treeSet.add("ALL");
        treeSet.add("Android");
        if (C20354j.m59078a(context)) {
            treeSet.add("DEBUG");
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        this.f69359d = setUnmodifiableSet;
        this.f69374s = pushMessageManager.isPushEnabled();
        boolean zM59057b = C20350f.m59057b(context);
        this.f69371p = zM59057b;
        boolean z14 = true;
        boolean z15 = false;
        this.f69372q = zM59057b && C20350f.m59059c(context);
        this.f69373r = C3747q.m16418c(context).m16421a();
        this.f69376u = pushMessageManager.getPushToken();
        InterfaceC20301b interfaceC20301bMo58976c = c20335h.mo58976c();
        try {
            Registration registrationMo58895l = c20335h.m58988p().mo58895l(c20335h.mo58975b());
            if (registrationMo58895l == null) {
                this.f69377v = null;
                this.f69375t = interfaceC20301bMo58976c.mo58658b(InterfaceC20301b.f69429d, null);
                this.f69369n = new ConcurrentHashMap<>(C20354j.m59083c(interfaceC20301bMo58976c.mo58658b(InterfaceC20301b.f69427b, "")));
                ConcurrentSkipListSet concurrentSkipListSet = new ConcurrentSkipListSet(C20354j.m59086d(interfaceC20301bMo58976c.mo58658b(InterfaceC20301b.f69428c, "")));
                this.f69370o = concurrentSkipListSet.isEmpty() ? new ConcurrentSkipListSet<>(setUnmodifiableSet) : m58660a((ConcurrentSkipListSet<String>) concurrentSkipListSet, setUnmodifiableSet);
                registrationM58659a = m58659a(0);
                z14 = false;
            } else {
                this.f69377v = registrationMo58895l.signedString();
                this.f69375t = registrationMo58895l.contactKey();
                this.f69369n = new ConcurrentHashMap<>(registrationMo58895l.attributes());
                this.f69370o = m58660a((ConcurrentSkipListSet<String>) new ConcurrentSkipListSet(registrationMo58895l.tags()), setUnmodifiableSet);
                registrationM58659a = m58659a(C20162k.m58113a(registrationMo58895l));
            }
            m58662a(c20335h, this.f69375t);
            z15 = z14;
        } catch (Exception e14) {
            C20144g.m57928b(RegistrationManager.f69333a, e14, "Error trying to get, update or add a registration to local storage.", new Object[0]);
            this.f69370o = new ConcurrentSkipListSet<>(this.f69359d);
            this.f69369n = new ConcurrentHashMap<>();
            this.f69375t = null;
            this.f69377v = null;
            registrationM58659a = m58659a(0);
        }
        c20163l.m58122b().execute(new C20259a(c20335h.m58988p(), c20335h.mo58975b(), registrationM58659a, z15));
        if (m58663a(registrationM58659a, c20335h, marketingCloudConfig.delayRegistrationUntilContactKeyIsSet())) {
            m58679e();
        }
    }

    /* renamed from: a */
    private static ConcurrentSkipListSet<String> m58660a(ConcurrentSkipListSet<String> concurrentSkipListSet, Set<String> set) {
        if (!concurrentSkipListSet.containsAll(set)) {
            concurrentSkipListSet.addAll(set);
        }
        return concurrentSkipListSet;
    }

    /* renamed from: b */
    public InterfaceC20261c m58673b(f fVar) {
        return new d(fVar, this.f69377v, this.f69375t, this.f69369n, this.f69370o, this.f69359d);
    }

    /* renamed from: c */
    public void m58677c(boolean z14) {
        try {
            Registration registrationM58659a = m58659a(0);
            this.f69365j.m58122b().execute(new C20259a(this.f69362g.m58988p(), this.f69362g.mo58975b(), registrationM58659a, false));
            m58662a(this.f69362g, registrationM58659a.contactKey());
            if (m58663a(registrationM58659a, this.f69362g, this.f69361f.delayRegistrationUntilContactKeyIsSet())) {
                SFMCSdkComponents sFMCSdkComponents = this.f69366k;
                if (sFMCSdkComponents != null && z14) {
                    if (this.f69375t != null) {
                        sFMCSdkComponents.getIdentity().setProfile(this.f69375t, this.f69369n, ModuleIdentifier.PUSH, new ModuleIdentifier[0]);
                    } else {
                        sFMCSdkComponents.getIdentity().setProfileAttributes(this.f69369n, ModuleIdentifier.PUSH);
                    }
                }
                m58679e();
            }
        } catch (Exception e14) {
            C20144g.m57928b(RegistrationManager.f69333a, e14, "An error occurred trying to save our Registration.", new Object[0]);
        }
    }

    /* renamed from: a */
    public RegistrationManager.Editor m58665a(f fVar) {
        return new d(fVar, this.f69377v, this.f69375t, this.f69369n, this.f69370o, this.f69359d);
    }

    /* renamed from: b */
    public void m58675b(boolean z14) {
        this.f69374s = z14;
        m58681g();
    }

    /* renamed from: a */
    private Registration m58659a(int i14) {
        return new Registration(i14, this.f69377v, this.f69368m.m58696f(), this.f69376u, this.f69368m.m58700j(), this.f69368m.m58695e(), TimeZone.getDefault().inDaylightTime(new Date()), this.f69371p, this.f69372q, this.f69368m.m58699i(), m58680f(), C20354j.m59079b(), this.f69375t, this.f69368m.m58698h(), this.f69368m.m58697g(), this.f69361f.applicationId(), Locale.getDefault().toString(), this.f69370o, this.f69369n);
    }

    /* renamed from: a */
    public void m58672a(boolean z14) {
        MarketingCloudSdk.requestSdk(new a(z14));
    }

    /* renamed from: a */
    public void m58668a(@NonNull Registration registration, Map<String, List<String>> map) {
        EnumC20146a.m57962a(map, this.f69362g.mo58976c());
        this.f69363h.m57585c(AbstractC20062a.a.f68194b);
        synchronized (this.f69367l) {
            for (RegistrationManager.RegistrationEventListener registrationEventListener : this.f69367l) {
                if (registrationEventListener != null) {
                    try {
                        registrationEventListener.onRegistrationReceived(registration);
                    } catch (Exception e14) {
                        C20144g.m57928b(RegistrationManager.f69333a, e14, "%s threw an exception while processing the registration response", registrationEventListener.getClass().getName());
                    }
                }
            }
        }
        String string = C20162k.m58116b(registration).toString();
        this.f69362g.mo58976c().mo58657a(InterfaceC20301b.f69433h, string);
        this.f69362g.mo58978e().edit().putLong(f69358y, System.currentTimeMillis()).putString(f69357x, C20354j.m59081b(string)).apply();
        this.f69365j.m58122b().execute(new b("delete_old_registrations", new Object[0]));
    }

    /* renamed from: a */
    public void m58670a(String str, String str2, Map<String, String> map, Collection<String> collection) throws Exception {
        m58671a(str, str2, map, collection, false);
    }

    /* renamed from: a */
    public void m58671a(String str, String str2, Map<String, String> map, Collection<String> collection, boolean z14) throws Exception {
        this.f69377v = str;
        this.f69375t = str2;
        this.f69369n.clear();
        this.f69369n.putAll(map);
        this.f69370o.clear();
        this.f69370o.addAll(collection);
        this.f69363h.m57585c(AbstractC20062a.a.f68194b);
        m58677c(z14);
    }

    /* renamed from: a */
    public void m58667a(int i14, String str) {
        C20144g.m57923a(RegistrationManager.f69333a, "%s: %s", Integer.valueOf(i14), str);
        this.f69365j.m58122b().execute(new c("schedule_registration_retry", new Object[0]));
    }

    /* renamed from: a */
    private void m58662a(@NonNull C20335h c20335h, String str) {
        c20335h.mo58976c().mo58657a(InterfaceC20301b.f69429d, str);
    }

    /* renamed from: a */
    public static boolean m58663a(Registration registration, @NonNull C20335h c20335h, boolean z14) {
        if (registration == null) {
            return false;
        }
        if (registration.contactKey() == null && z14) {
            C20144g.m57937e(RegistrationManager.f69333a, "You have delayRegistrationUntilContactKeyIsSet set to `true.`  The SDK will not send a registration to the Marketing Cloud until a contact key has been set.", new Object[0]);
            return false;
        }
        String string = c20335h.mo58978e().getString(f69357x, null);
        return string == null || !C20354j.m59081b(C20162k.m58116b(registration).toString()).equals(string);
    }

    /* renamed from: a */
    public static boolean m58664a(@NonNull C20335h c20335h, boolean z14) {
        try {
            return m58663a(c20335h.m58988p().mo58895l(c20335h.mo58975b()), c20335h, z14);
        } catch (Exception e14) {
            C20144g.m57928b(RegistrationManager.f69333a, e14, "Failed to get Registration from local storage or we can not determine if this Registration contains any changes.", new Object[0]);
            return false;
        }
    }

    /* renamed from: a */
    public static void m58661a(C20335h c20335h, C20063b c20063b, boolean z14) {
        if (z14) {
            c20335h.m58988p().mo58896n();
            c20335h.mo58976c().mo58656a(InterfaceC20301b.f69429d);
        }
        c20063b.m57587d(AbstractC20062a.a.f68194b);
    }

    /* renamed from: a */
    public void m58669a(String str) {
        if (TextUtils.isEmpty(str) || str.equals(this.f69376u)) {
            return;
        }
        this.f69376u = str;
        m58681g();
    }
}

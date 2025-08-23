package com.salesforce.marketingcloud.registration;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20109b;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.InterfaceC20120e;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.alarms.AbstractC20062a;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.behaviors.C20112c;
import com.salesforce.marketingcloud.behaviors.EnumC20110a;
import com.salesforce.marketingcloud.behaviors.InterfaceC20111b;
import com.salesforce.marketingcloud.events.C20126d;
import com.salesforce.marketingcloud.http.C20147b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.http.C20149d;
import com.salesforce.marketingcloud.http.EnumC20146a;
import com.salesforce.marketingcloud.internal.C20162k;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.messages.push.PushMessageManager;
import com.salesforce.marketingcloud.registration.C20263e;
import com.salesforce.marketingcloud.registration.RegistrationManager;
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdkComponents;
import com.salesforce.marketingcloud.sfmcsdk.components.events.Event;
import com.salesforce.marketingcloud.sfmcsdk.components.events.EventSubscriber;
import com.salesforce.marketingcloud.sfmcsdk.modules.ModuleIdentifier;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import com.salesforce.marketingcloud.util.C20350f;
import com.salesforce.marketingcloud.util.C20354j;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.registration.d */
/* loaded from: classes11.dex */
public class C20262d implements InterfaceC20120e, RegistrationManager, InterfaceC20111b, C20063b.b, C20148c.c, C20263e.f, EventSubscriber {

    /* renamed from: o */
    private static final EnumSet<EnumC20110a> f69342o = EnumSet.of(EnumC20110a.BEHAVIOR_APP_PACKAGE_REPLACED, EnumC20110a.BEHAVIOR_DEVICE_TIME_ZONE_CHANGED, EnumC20110a.BEHAVIOR_APP_FOREGROUNDED, EnumC20110a.BEHAVIOR_CUSTOMER_FENCE_MESSAGING_TOGGLED, EnumC20110a.BEHAVIOR_CUSTOMER_PROXIMITY_MESSAGING_TOGGLED, EnumC20110a.BEHAVIOR_CUSTOMER_PUSH_MESSAGING_TOGGLED, EnumC20110a.BEHAVIOR_SDK_TOKEN_REFRESHED, EnumC20110a.BEHAVIOR_APP_BACKGROUNDED);

    /* renamed from: d */
    private final Context f69343d;

    /* renamed from: e */
    private final MarketingCloudConfig f69344e;

    /* renamed from: f */
    private final C20335h f69345f;

    /* renamed from: g */
    private final C20112c f69346g;

    /* renamed from: h */
    private final C20063b f69347h;

    /* renamed from: i */
    private final C20148c f69348i;

    /* renamed from: j */
    private final PushMessageManager f69349j;

    /* renamed from: k */
    private final C20163l f69350k;

    /* renamed from: l */
    private final SFMCSdkComponents f69351l;

    /* renamed from: m */
    private final C20264f f69352m;

    /* renamed from: n */
    private C20263e f69353n;

    /* renamed from: com.salesforce.marketingcloud.registration.d$a */
    public class a implements InterfaceC20301b {
        @Override // com.salesforce.marketingcloud.storage.InterfaceC20301b
        /* renamed from: a */
        public void mo58655a() {
        }

        @Override // com.salesforce.marketingcloud.storage.InterfaceC20301b
        /* renamed from: a */
        public void mo58656a(String str) {
        }

        @Override // com.salesforce.marketingcloud.storage.InterfaceC20301b
        /* renamed from: a */
        public void mo58657a(String str, @NonNull String str2) {
        }

        @Override // com.salesforce.marketingcloud.storage.InterfaceC20301b
        /* renamed from: b */
        public String mo58658b(String str, String str2) {
            return str2;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.registration.d$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f69354a;

        /* renamed from: b */
        static final /* synthetic */ int[] f69355b;

        static {
            int[] iArr = new int[AbstractC20062a.a.values().length];
            f69355b = iArr;
            try {
                iArr[AbstractC20062a.a.f68194b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[EnumC20110a.values().length];
            f69354a = iArr2;
            try {
                iArr2[EnumC20110a.BEHAVIOR_APP_PACKAGE_REPLACED.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69354a[EnumC20110a.BEHAVIOR_DEVICE_TIME_ZONE_CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69354a[EnumC20110a.BEHAVIOR_CUSTOMER_PUSH_MESSAGING_TOGGLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f69354a[EnumC20110a.BEHAVIOR_CUSTOMER_FENCE_MESSAGING_TOGGLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f69354a[EnumC20110a.BEHAVIOR_CUSTOMER_PROXIMITY_MESSAGING_TOGGLED.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f69354a[EnumC20110a.BEHAVIOR_APP_FOREGROUNDED.ordinal()] = 6;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f69354a[EnumC20110a.BEHAVIOR_APP_BACKGROUNDED.ordinal()] = 7;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f69354a[EnumC20110a.BEHAVIOR_SDK_TOKEN_REFRESHED.ordinal()] = 8;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.registration.d$c */
    public static class c implements RegistrationManager.Editor {
        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor addTags(Iterable<String> iterable) {
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor clearAttributes(Iterable<String> iterable) {
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        public boolean commit() {
            return false;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor removeTags(Iterable<String> iterable) {
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor addTags(String... strArr) {
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor clearAttributes(String... strArr) {
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor removeTags(String... strArr) {
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor clearTags() {
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor addTag(String str) {
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor clearAttribute(String str) {
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor removeTag(String str) {
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor setContactKey(@NonNull String str) {
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor setSignedString(@NonNull String str) {
            return this;
        }

        @Override // com.salesforce.marketingcloud.registration.RegistrationManager.Editor
        @NonNull
        public RegistrationManager.Editor setAttribute(@NonNull String str, @NonNull String str2) {
            return this;
        }
    }

    public C20262d(@NonNull Context context, @NonNull MarketingCloudConfig marketingCloudConfig, @NonNull C20335h c20335h, @NonNull C20264f c20264f, @NonNull C20112c c20112c, @NonNull C20063b c20063b, @NonNull C20148c c20148c, @NonNull PushMessageManager pushMessageManager, @NonNull C20163l c20163l) {
        this(context, marketingCloudConfig, c20335h, c20264f, c20112c, c20063b, c20148c, pushMessageManager, c20163l, (SFMCSdkComponents) null);
    }

    /* renamed from: a */
    public static String m58651a(@NonNull C20335h c20335h) {
        return c20335h.mo58976c().mo58658b(InterfaceC20301b.f69429d, null);
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public final String componentName() {
        return "RegistrationManager";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public final JSONObject componentState() {
        C20263e c20263e = this.f69353n;
        return c20263e != null ? c20263e.m58678d() : new JSONObject();
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void controlChannelInit(int i14) {
        if (!C20109b.m57744a(i14, 2)) {
            if (this.f69353n == null) {
                m58653a((InitializationStatus.C20051a) null);
                this.f69353n.m58681g();
                return;
            }
            return;
        }
        this.f69353n = null;
        C20263e.m58661a(this.f69345f, this.f69347h, C20109b.m57747c(i14, 2));
        this.f69346g.m57755a(this);
        m58652a();
        this.f69347h.m57588e(AbstractC20062a.a.f68194b);
        this.f69348i.m58017a(EnumC20146a.f68701o);
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    @NonNull
    public RegistrationManager.Editor edit() {
        C20263e c20263e = this.f69353n;
        return c20263e != null ? c20263e.m58665a(this) : new c();
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    @NonNull
    public Map<String, String> getAttributes() {
        C20263e c20263e = this.f69353n;
        return c20263e != null ? c20263e.getAttributes() : Collections.EMPTY_MAP;
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    public String getContactKey() {
        C20263e c20263e = this.f69353n;
        if (c20263e != null) {
            return c20263e.getContactKey();
        }
        return null;
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    @NonNull
    public String getDeviceId() {
        C20263e c20263e = this.f69353n;
        return c20263e != null ? c20263e.getDeviceId() : "";
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    public String getSignedString() {
        C20263e c20263e = this.f69353n;
        if (c20263e != null) {
            return c20263e.getSignedString();
        }
        return null;
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    public String getSystemToken() {
        C20263e c20263e = this.f69353n;
        if (c20263e != null) {
            return c20263e.getSystemToken();
        }
        return null;
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    @NonNull
    public Set<String> getTags() {
        C20263e c20263e = this.f69353n;
        return c20263e != null ? c20263e.getTags() : Collections.EMPTY_SET;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void init(@NonNull InitializationStatus.C20051a c20051a, int i14) {
        if (C20109b.m57746b(i14, 2)) {
            m58653a(c20051a);
        }
    }

    @Override // com.salesforce.marketingcloud.behaviors.InterfaceC20111b
    public final void onBehavior(@NonNull EnumC20110a enumC20110a, @NonNull Bundle bundle) {
        if (this.f69353n != null) {
            switch (b.f69354a[enumC20110a.ordinal()]) {
                case 1:
                    this.f69353n.m58676c();
                    break;
                case 2:
                    this.f69353n.m58682h();
                    break;
                case 3:
                    this.f69353n.m58675b(bundle.getBoolean(PushMessageManager.f69246h));
                    break;
                case 4:
                case 5:
                case 6:
                    this.f69353n.m58674b();
                    break;
                case 7:
                    this.f69353n.m58666a();
                    break;
                case 8:
                    this.f69353n.m58669a(bundle.getString(PushMessageManager.f69247i, ""));
                    break;
                default:
                    C20144g.m57923a(RegistrationManager.f69333a, "Unhandled behavior: %s", enumC20110a);
                    break;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.components.events.EventSubscriber
    public void onEventPublished(@NonNull Event... eventArr) throws JSONException {
        for (com.salesforce.marketingcloud.events.Event event : C20126d.m57855a(eventArr, (EnumSet<Event.Producer>) EnumSet.of(Event.Producer.SFMC_SDK), (EnumSet<Event.Category>) EnumSet.of(Event.Category.IDENTITY))) {
            try {
                Object obj = event.attributes().get("moduleIdentities");
                Objects.requireNonNull(obj);
                JSONObject jSONObject = (JSONObject) ((JSONObject) obj).get(ModuleIdentifier.PUSH.name().toLowerCase());
                JSONObject jSONObject2 = jSONObject.getJSONObject("customProperties").getJSONObject(C20314k.a.f69536h);
                Iterator<String> itKeys = jSONObject2.keys();
                HashMap map = new HashMap();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, (String) jSONObject2.get(next));
                }
                String strOptString = jSONObject.optString("profileId", null);
                (strOptString != null ? this.f69353n.m58673b(this).mo58646a(strOptString, (Map<String, String>) map, false) : this.f69353n.m58673b(this).mo58648a((Map<String, String>) map, false)).commit();
            } catch (Exception e14) {
                C20144g.m57938e(RegistrationManager.f69333a, e14, "Failed to parse event for identity update.", new Object[0]);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    public void registerForRegistrationEvents(@NonNull RegistrationManager.RegistrationEventListener registrationEventListener) {
        C20263e c20263e = this.f69353n;
        if (c20263e != null) {
            c20263e.registerForRegistrationEvents(registrationEventListener);
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public void tearDown(boolean z14) {
        C20063b c20063b = this.f69347h;
        AbstractC20062a.a aVar = AbstractC20062a.a.f68194b;
        c20063b.m57587d(aVar);
        this.f69347h.m57588e(aVar);
        this.f69346g.m57755a(this);
        m58652a();
    }

    @Override // com.salesforce.marketingcloud.registration.RegistrationManager
    public void unregisterForRegistrationEvents(@NonNull RegistrationManager.RegistrationEventListener registrationEventListener) {
        C20263e c20263e = this.f69353n;
        if (c20263e != null) {
            c20263e.unregisterForRegistrationEvents(registrationEventListener);
        }
    }

    public C20262d(@NonNull Context context, @NonNull MarketingCloudConfig marketingCloudConfig, @NonNull C20335h c20335h, @NonNull C20264f c20264f, @NonNull C20112c c20112c, @NonNull C20063b c20063b, @NonNull C20148c c20148c, @NonNull PushMessageManager pushMessageManager, @NonNull C20163l c20163l, SFMCSdkComponents sFMCSdkComponents) {
        this.f69343d = context;
        this.f69344e = marketingCloudConfig;
        this.f69345f = c20335h;
        this.f69352m = c20264f;
        this.f69346g = c20112c;
        this.f69347h = c20063b;
        this.f69348i = c20148c;
        this.f69349j = pushMessageManager;
        this.f69350k = c20163l;
        this.f69351l = sFMCSdkComponents;
    }

    /* renamed from: a */
    private void m58653a(InitializationStatus.C20051a c20051a) {
        this.f69346g.m57756a(this, f69342o);
        this.f69347h.m57580a(this, AbstractC20062a.a.f68194b);
        this.f69348i.m58018a(EnumC20146a.f68701o, this);
        SFMCSdkComponents sFMCSdkComponents = this.f69351l;
        if (sFMCSdkComponents != null) {
            sFMCSdkComponents.getEventManager().subscribe(this);
        }
        try {
            this.f69353n = new C20263e(this.f69343d, this.f69344e, this.f69345f, this.f69352m, this.f69347h, this.f69348i, this.f69349j, this.f69350k, this.f69351l);
        } catch (Exception e14) {
            if (c20051a != null) {
                c20051a.m57518a(e14);
            }
        }
    }

    public C20262d(C20263e c20263e, Context context, MarketingCloudConfig marketingCloudConfig, C20335h c20335h, C20264f c20264f, C20112c c20112c, C20063b c20063b, C20148c c20148c, PushMessageManager pushMessageManager, C20163l c20163l) {
        this.f69353n = c20263e;
        this.f69343d = context;
        this.f69344e = marketingCloudConfig;
        this.f69345f = c20335h;
        this.f69352m = c20264f;
        this.f69346g = c20112c;
        this.f69347h = c20063b;
        this.f69348i = c20148c;
        this.f69349j = pushMessageManager;
        this.f69350k = c20163l;
        this.f69351l = null;
    }

    @Override // com.salesforce.marketingcloud.alarms.C20063b.b
    /* renamed from: a */
    public final void mo57589a(@NonNull AbstractC20062a.a aVar) {
        C20263e c20263e;
        if (b.f69355b[aVar.ordinal()] == 1 && (c20263e = this.f69353n) != null) {
            c20263e.m58679e();
        }
    }

    @Override // com.salesforce.marketingcloud.registration.C20263e.f
    /* renamed from: a */
    public void mo58654a(String str, String str2, Map<String, String> map, Collection<String> collection, boolean z14) {
        C20263e c20263e = this.f69353n;
        if (c20263e != null) {
            try {
                c20263e.m58671a(str, str2, map, collection, z14);
            } catch (Exception e14) {
                C20144g.m57928b(RegistrationManager.f69333a, e14, "Error encountered while saving registration", new Object[0]);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.http.C20148c.c
    /* renamed from: a */
    public void mo57652a(C20147b c20147b, C20149d c20149d) {
        C20263e c20263e;
        int iM58023b;
        String strM58026e;
        if (this.f69353n != null) {
            if (c20149d.m58028g()) {
                try {
                    this.f69353n.m58668a(C20162k.m58114a(new JSONObject(c20147b.m57998o())), c20149d.m58025d());
                    return;
                } catch (Exception unused) {
                    c20263e = this.f69353n;
                    iM58023b = -1;
                    strM58026e = "Failed to convert our Response Body into a Registration.";
                }
            } else {
                c20263e = this.f69353n;
                iM58023b = c20149d.m58023b();
                strM58026e = c20149d.m58026e();
            }
            c20263e.m58667a(iM58023b, strM58026e);
        }
    }

    /* renamed from: a */
    public static C20149d m58649a(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull Context context, @NonNull String str, String str2) {
        return EnumC20146a.f68701o.m57971a(marketingCloudConfig, new a(), m58650a(new Registration(0, null, str, null, MarketingCloudSdk.getSdkVersionName(), C20350f.m59054a(context), TimeZone.getDefault().inDaylightTime(new Date()), false, false, Build.VERSION.RELEASE, false, C20354j.m59079b(), null, "Android", String.format(Locale.ENGLISH, "%s %s", Build.MANUFACTURER, Build.MODEL), marketingCloudConfig.applicationId(), Locale.getDefault().toString(), Collections.EMPTY_SET, Collections.EMPTY_MAP), str2)).m57993j();
    }

    /* renamed from: a */
    public static String m58650a(Registration registration, String str) {
        try {
            return C20162k.m58116b(registration).put("registrationDateUtc", C20354j.m59071a(new Date())).put("quietPushEnabled", false).putOpt("registrationId", str).toString();
        } catch (Exception e14) {
            C20144g.m57928b(RegistrationManager.f69333a, e14, "Unable to create registration request payload", new Object[0]);
            return null;
        }
    }

    /* renamed from: a */
    private void m58652a() {
        SFMCSdkComponents sFMCSdkComponents = this.f69351l;
        if (sFMCSdkComponents != null) {
            sFMCSdkComponents.getEventManager().unsubscribe(this);
        }
    }
}

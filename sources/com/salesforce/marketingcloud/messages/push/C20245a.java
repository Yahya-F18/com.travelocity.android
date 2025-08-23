package com.salesforce.marketingcloud.messages.push;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.collection.C1740b;
import androidx.core.app.C3747q;
import com.google.firebase.messaging.RemoteMessage;
import com.salesforce.marketingcloud.C20109b;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.C20167k;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.InterfaceC20120e;
import com.salesforce.marketingcloud.MCService;
import com.salesforce.marketingcloud.alarms.AbstractC20062a;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.behaviors.C20112c;
import com.salesforce.marketingcloud.behaviors.EnumC20110a;
import com.salesforce.marketingcloud.internal.C20159h;
import com.salesforce.marketingcloud.messages.inbox.C20240a;
import com.salesforce.marketingcloud.messages.push.PushMessageManager;
import com.salesforce.marketingcloud.notifications.C20250a;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import com.salesforce.marketingcloud.util.C20351g;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a3.C0149a;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.messages.push.a */
/* loaded from: classes11.dex */
public class C20245a extends PushMessageManager implements InterfaceC20120e, C20063b.b {

    /* renamed from: t */
    static final String f69248t = "et_push_enabled";

    /* renamed from: u */
    private static final String f69249u = "last_push_token_refresh";

    /* renamed from: v */
    private static final String f69250v = "content-available";

    /* renamed from: w */
    private static final String f69251w = "_c";

    /* renamed from: x */
    private static final String f69252x = "_p";

    /* renamed from: y */
    private static final long f69253y = TimeUnit.HOURS.toMillis(48);

    /* renamed from: j */
    private final Context f69254j;

    /* renamed from: k */
    private final C20250a f69255k;

    /* renamed from: l */
    private final C20063b f69256l;

    /* renamed from: n */
    private final C20335h f69258n;

    /* renamed from: o */
    private final String f69259o;

    /* renamed from: q */
    private int f69261q;

    /* renamed from: r */
    private BroadcastReceiver f69262r;

    /* renamed from: s */
    private boolean f69263s;

    /* renamed from: m */
    private final Set<PushMessageManager.SilentPushListener> f69257m = new C1740b();

    /* renamed from: p */
    private final Set<PushMessageManager.PushTokenRefreshListener> f69260p = new C1740b();

    /* renamed from: com.salesforce.marketingcloud.messages.push.a$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                C20144g.m57934d(PushMessageManager.f69242d, "Received null intent", new Object[0]);
                return;
            }
            String action = intent.getAction();
            if (action == null) {
                C20144g.m57934d(PushMessageManager.f69242d, "Received null action", new Object[0]);
            } else if (action.equals(PushMessageManager.f69243e)) {
                C20245a.this.m58564a(intent.getExtras());
            } else {
                C20144g.m57923a(PushMessageManager.f69242d, "Received unknown action: %s", action);
            }
        }
    }

    public C20245a(@NonNull Context context, @NonNull C20335h c20335h, @NonNull C20250a c20250a, @NonNull C20063b c20063b, String str) {
        this.f69254j = (Context) C20351g.m59061a(context, "Content is null");
        this.f69258n = (C20335h) C20351g.m59061a(c20335h, "Storage is null");
        this.f69255k = (C20250a) C20351g.m59061a(c20250a, "NotificationManager is null");
        this.f69256l = (C20063b) C20351g.m59061a(c20063b, "AlarmScheduler is null");
        this.f69259o = str;
    }

    /* renamed from: a */
    private void m58552a() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(PushMessageManager.f69246h, this.f69263s);
        C20112c.m57754a(this.f69254j, EnumC20110a.BEHAVIOR_CUSTOMER_PUSH_MESSAGING_TOGGLED, bundle);
    }

    /* renamed from: b */
    private void m58555b() {
        JSONArray jSONArrayOptJSONArray = getPushDebugInfo().optJSONArray("messagingService");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 2) {
            return;
        }
        C20144g.m57937e(PushMessageManager.f69242d, "Possible Multiple Push Provider implementation issue detected in your application. This may lead to the malfunctioning of the Push SDK.", new Object[0]);
        for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i14);
            int iOptInt = jSONObjectOptJSONObject.optInt("priority");
            String strOptString = jSONObjectOptJSONObject.optString("name");
            if (iOptInt > -1) {
                C20144g.m57934d(PushMessageManager.f69242d, strOptString + " is having higher priority than the Push SDK", new Object[0]);
            }
        }
    }

    /* renamed from: c */
    private void m58559c(Map<String, String> map) {
        map.remove(f69251w);
        map.remove(f69252x);
        m58561d(map);
    }

    /* renamed from: d */
    private void m58561d(Map<String, String> map) {
        synchronized (this.f69257m) {
            for (PushMessageManager.SilentPushListener silentPushListener : this.f69257m) {
                if (silentPushListener != null) {
                    try {
                        silentPushListener.silentPushReceived(map);
                    } catch (Exception e14) {
                        C20144g.m57928b(PushMessageManager.f69242d, e14, "%s threw an exception while processing the silent push message", silentPushListener.getClass().getName());
                    }
                }
            }
        }
    }

    /* renamed from: e */
    private void m58562e(Map<String, String> map) {
        if (map == null || m58563f(map)) {
            return;
        }
        C20112c.m57754a(this.f69254j, EnumC20110a.BEHAVIOR_SDK_PUSH_RECEIVED, m58551a(map));
        if (C20167k.m58167a(map)) {
            C20144g.m57934d(PushMessageManager.f69242d, "Sync handler push received.", new Object[0]);
            return;
        }
        if (!isPushEnabled()) {
            C20144g.m57923a(PushMessageManager.f69242d, "Push Messaging is disabled.  Ignoring message.", new Object[0]);
            return;
        }
        if (map.containsKey(f69250v)) {
            m58557b(map);
            return;
        }
        if (map.containsKey(f69251w)) {
            m58559c(map);
            return;
        }
        try {
            NotificationMessage notificationMessageM58100a = C20159h.m58100a(map);
            if (TextUtils.isEmpty(notificationMessageM58100a.alert().trim())) {
                C20144g.m57923a(PushMessageManager.f69242d, "Message (%s) was received but does not have an alert message.", notificationMessageM58100a.m58570id());
            } else {
                this.f69255k.m58585a(notificationMessageM58100a, (C20250a.b) null);
            }
        } catch (Exception e14) {
            C20144g.m57928b(PushMessageManager.f69242d, e14, "Unable to show push notification", new Object[0]);
        }
    }

    /* renamed from: f */
    private boolean m58563f(Map<String, String> map) {
        if (C20109b.m57744a(this.f69261q, 4)) {
            C20144g.m57923a(PushMessageManager.f69242d, "Blocking push message.  Received a push message when the push feature is blocked.", new Object[0]);
            return true;
        }
        if (!C20109b.m57744a(this.f69261q, 128) || !C20240a.m58524a(map)) {
            return false;
        }
        C20144g.m57923a(PushMessageManager.f69242d, "Blocking push message.  Received an inbox message when the inbox feature is blocked.", new Object[0]);
        return true;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public String componentName() {
        return "PushMessageManager";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public JSONObject componentState() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pushEnabled", this.f69263s);
            jSONObject.put("pushPermissionsAllowed", C3747q.m16418c(this.f69254j).m16421a());
            synchronized (this.f69260p) {
                try {
                    if (!this.f69260p.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        for (PushMessageManager.PushTokenRefreshListener pushTokenRefreshListener : this.f69260p) {
                            if (pushTokenRefreshListener != null) {
                                jSONArray.put(pushTokenRefreshListener.getClass().getName());
                            }
                        }
                        jSONObject.put("tokenRefreshListeners", jSONArray);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            jSONObject.put("debugInfo", getPushDebugInfo());
            return jSONObject;
        } catch (JSONException e14) {
            C20144g.m57928b(PushMessageManager.f69242d, e14, "Unable to create component state for $s", componentName());
            return jSONObject;
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void controlChannelInit(int i14) {
        if (!C20109b.m57744a(i14, 4)) {
            if (C20109b.m57744a(this.f69261q, 4)) {
                this.f69261q = i14;
                m58558c();
                this.f69256l.m57580a(this, AbstractC20062a.a.f68197e);
                enablePush();
                String str = this.f69259o;
                if (str != null) {
                    MCService.m57537b(this.f69254j, str);
                    return;
                }
                return;
            }
            return;
        }
        disablePush();
        BroadcastReceiver broadcastReceiver = this.f69262r;
        if (broadcastReceiver != null) {
            this.f69254j.unregisterReceiver(broadcastReceiver);
        }
        C20063b c20063b = this.f69256l;
        AbstractC20062a.a aVar = AbstractC20062a.a.f68197e;
        c20063b.m57588e(aVar);
        this.f69256l.m57587d(aVar);
        if (C20109b.m57747c(i14, 4)) {
            InterfaceC20301b interfaceC20301bMo58976c = this.f69258n.mo58976c();
            interfaceC20301bMo58976c.mo58656a(InterfaceC20301b.f69434i);
            interfaceC20301bMo58976c.mo58656a(InterfaceC20301b.f69430e);
        }
        this.f69261q = i14;
    }

    @Override // com.salesforce.marketingcloud.messages.push.PushMessageManager
    public synchronized void disablePush() {
        if (this.f69263s && !C20109b.m57744a(this.f69261q, 4)) {
            this.f69263s = false;
            m58552a();
            m58560d();
        }
    }

    @Override // com.salesforce.marketingcloud.messages.push.PushMessageManager
    public synchronized void enablePush() {
        if (C20109b.m57744a(this.f69261q, 4)) {
            return;
        }
        this.f69263s = true;
        m58552a();
        m58560d();
    }

    @Override // com.salesforce.marketingcloud.messages.push.PushMessageManager
    @NonNull
    public JSONObject getPushDebugInfo() {
        try {
            return C20246b.m58568a(this.f69254j, this.f69259o, this.f69258n.mo58976c().mo58658b(InterfaceC20301b.f69430e, null));
        } catch (Exception e14) {
            C20144g.m57928b(PushMessageManager.f69242d, e14, "Unable to acquire push debug info.", new Object[0]);
            return new JSONObject();
        }
    }

    @Override // com.salesforce.marketingcloud.messages.push.PushMessageManager
    public String getPushToken() {
        return this.f69258n.mo58976c().mo58658b(InterfaceC20301b.f69430e, null);
    }

    @Override // com.salesforce.marketingcloud.messages.push.PushMessageManager
    public boolean handleMessage(@NonNull RemoteMessage remoteMessage) {
        if (PushMessageManager.isMarketingCloudPush(remoteMessage)) {
            m58562e(remoteMessage.getData());
            return true;
        }
        C20144g.m57923a(PushMessageManager.f69242d, "Message was not sent from the Marketing Cloud.  Message ignored.", new Object[0]);
        return false;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void init(@NonNull InitializationStatus.C20051a c20051a, int i14) {
        this.f69261q = i14;
        if (C20109b.m57746b(i14, 4)) {
            this.f69263s = this.f69258n.mo58978e().getBoolean(f69248t, true);
            m58558c();
            C20063b c20063b = this.f69256l;
            AbstractC20062a.a aVar = AbstractC20062a.a.f68197e;
            c20063b.m57580a(this, aVar);
            if (this.f69259o == null) {
                C20144g.m57937e(PushMessageManager.f69242d, "No sender id was provided during initialization.  You will not receive push messages until a token is manually set.", new Object[0]);
                this.f69256l.m57587d(aVar);
                this.f69258n.mo58976c().mo58656a(InterfaceC20301b.f69434i);
                return;
            }
            m58555b();
            if (!this.f69259o.equals(this.f69258n.mo58976c().mo58658b(InterfaceC20301b.f69434i, null))) {
                C20144g.m57934d(PushMessageManager.f69242d, "Sender Id has changed.  Refresh system token.", new Object[0]);
                MCService.m57537b(this.f69254j, this.f69259o);
            } else if (this.f69258n.mo58978e().getLong(f69249u, 0L) + f69253y < System.currentTimeMillis()) {
                C20144g.m57934d(PushMessageManager.f69242d, "Push token refresh cool down expired.  Refresh system token.", new Object[0]);
                MCService.m57537b(this.f69254j, this.f69259o);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.push.PushMessageManager
    public synchronized boolean isPushEnabled() {
        return this.f69263s;
    }

    @Override // com.salesforce.marketingcloud.messages.push.PushMessageManager
    public void registerSilentPushListener(@NonNull PushMessageManager.SilentPushListener silentPushListener) {
        if (silentPushListener == null) {
            return;
        }
        synchronized (this.f69257m) {
            this.f69257m.add(silentPushListener);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.push.PushMessageManager
    public void registerTokenRefreshListener(@NonNull PushMessageManager.PushTokenRefreshListener pushTokenRefreshListener) {
        if (pushTokenRefreshListener == null) {
            return;
        }
        synchronized (this.f69260p) {
            this.f69260p.add(pushTokenRefreshListener);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.push.PushMessageManager
    public void setPushToken(@NonNull String str) {
        if (C20109b.m57746b(this.f69261q, 4)) {
            if (str == null) {
                C20144g.m57927b(PushMessageManager.f69242d, "Provided pushToken was null", new Object[0]);
                return;
            }
            if (this.f69259o != null) {
                C20144g.m57923a(PushMessageManager.f69242d, "Setting the SenderId during SDK initialization and setting the push token will cause conflicts in the system and could prevent the device from receiving push messages.", new Object[0]);
            }
            InterfaceC20301b interfaceC20301bMo58976c = this.f69258n.mo58976c();
            interfaceC20301bMo58976c.mo58656a(InterfaceC20301b.f69434i);
            interfaceC20301bMo58976c.mo58657a(InterfaceC20301b.f69430e, str);
            this.f69256l.m57587d(AbstractC20062a.a.f68197e);
            m58556b(str);
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public void tearDown(boolean z14) {
        BroadcastReceiver broadcastReceiver = this.f69262r;
        if (broadcastReceiver != null) {
            this.f69254j.unregisterReceiver(broadcastReceiver);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.push.PushMessageManager
    public void unregisterSilentPushListener(@NonNull PushMessageManager.SilentPushListener silentPushListener) {
        synchronized (this.f69257m) {
            this.f69257m.remove(silentPushListener);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.push.PushMessageManager
    public void unregisterTokenRefreshListener(@NonNull PushMessageManager.PushTokenRefreshListener pushTokenRefreshListener) {
        synchronized (this.f69260p) {
            this.f69260p.remove(pushTokenRefreshListener);
        }
    }

    /* renamed from: a */
    public static void m58553a(@NonNull Context context, boolean z14, String str, String str2) {
        context.sendBroadcast(new Intent(PushMessageManager.f69243e).putExtra(PushMessageManager.f69244f, z14).putExtra(PushMessageManager.f69245g, str).putExtra(PushMessageManager.f69247i, str2).setPackage(context.getPackageName()));
    }

    /* renamed from: b */
    private void m58557b(Map<String, String> map) {
        String str = map.get(f69250v);
        if (str != null) {
            try {
                if (Integer.parseInt(str) == 1) {
                    m58561d(map);
                }
            } catch (Exception e14) {
                C20144g.m57928b(PushMessageManager.f69242d, e14, "Unable to parse content available flag: %s", str);
            }
        }
    }

    /* renamed from: c */
    private void m58558c() {
        this.f69262r = new a();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(PushMessageManager.f69243e);
        C0149a.registerReceiver(this.f69254j, this.f69262r, intentFilter, 4);
    }

    /* renamed from: d */
    private void m58560d() {
        C20335h c20335h = this.f69258n;
        if (c20335h != null) {
            c20335h.mo58978e().edit().putBoolean(f69248t, this.f69263s).apply();
        }
    }

    @Override // com.salesforce.marketingcloud.messages.push.PushMessageManager
    public boolean handleMessage(@NonNull Map<String, String> map) {
        if (PushMessageManager.isMarketingCloudPush(map)) {
            m58562e(map);
            return true;
        }
        C20144g.m57923a(PushMessageManager.f69242d, "Message was not sent from the Marketing Cloud.  Message ignored.", new Object[0]);
        return false;
    }

    /* renamed from: a */
    private static Bundle m58551a(@NonNull Map<String, String> map) {
        Bundle bundle = new Bundle();
        if (!map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
        }
        return bundle;
    }

    /* renamed from: b */
    private void m58556b(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(PushMessageManager.f69247i, str);
        C20112c.m57754a(this.f69254j, EnumC20110a.BEHAVIOR_SDK_TOKEN_REFRESHED, bundle);
    }

    /* renamed from: a */
    private void m58554a(String str) {
        synchronized (this.f69260p) {
            for (PushMessageManager.PushTokenRefreshListener pushTokenRefreshListener : this.f69260p) {
                if (pushTokenRefreshListener != null) {
                    try {
                        pushTokenRefreshListener.onTokenRefreshed(str);
                    } catch (Exception e14) {
                        C20144g.m57928b(PushMessageManager.f69242d, e14, "%s threw an exception while processing the token refresh", pushTokenRefreshListener.getClass().getName());
                    }
                }
            }
        }
    }

    @Override // com.salesforce.marketingcloud.alarms.C20063b.b
    /* renamed from: a */
    public void mo57589a(@NonNull AbstractC20062a.a aVar) {
        String str;
        if (aVar != AbstractC20062a.a.f68197e || (str = this.f69259o) == null) {
            return;
        }
        MCService.m57537b(this.f69254j, str);
    }

    /* renamed from: a */
    public void m58564a(Bundle bundle) {
        InterfaceC20301b interfaceC20301bMo58976c = this.f69258n.mo58976c();
        if (!bundle.getBoolean(PushMessageManager.f69244f, false)) {
            interfaceC20301bMo58976c.mo58656a(InterfaceC20301b.f69434i);
            this.f69256l.m57584b(AbstractC20062a.a.f68197e);
            return;
        }
        String string = bundle.getString(PushMessageManager.f69247i, "");
        interfaceC20301bMo58976c.mo58657a(InterfaceC20301b.f69430e, string);
        interfaceC20301bMo58976c.mo58657a(InterfaceC20301b.f69434i, bundle.getString(PushMessageManager.f69245g, ""));
        m58556b(string);
        this.f69256l.m57587d(AbstractC20062a.a.f68197e);
        this.f69258n.mo58978e().edit().putLong(f69249u, System.currentTimeMillis()).apply();
        m58554a(string);
    }
}

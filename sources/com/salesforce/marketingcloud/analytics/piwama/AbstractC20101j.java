package com.salesforce.marketingcloud.analytics.piwama;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.analytics.C20075b;
import com.salesforce.marketingcloud.http.C20147b;
import com.salesforce.marketingcloud.http.EnumC20146a;
import com.salesforce.marketingcloud.location.LatLon;
import com.salesforce.marketingcloud.messages.RegionMessageManager;
import com.salesforce.marketingcloud.messages.push.PushMessageManager;
import com.salesforce.marketingcloud.registration.RegistrationManager;
import com.salesforce.marketingcloud.storage.C20335h;
import io.ably.lib.http.HttpConstants;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.analytics.piwama.j */
/* loaded from: classes11.dex */
abstract class AbstractC20101j {

    /* renamed from: c */
    static final String f68354c = "api_key";

    /* renamed from: d */
    static final String f68355d = "app_id";

    /* renamed from: e */
    static final String f68356e = "app_name";

    /* renamed from: f */
    static final String f68357f = "user_info";

    /* renamed from: g */
    static final String f68358g = "payload";

    /* renamed from: h */
    static final String f68359h = "849f26e2-2df6-11e4-ab12-14109fdc48df";

    /* renamed from: i */
    private static final Map<String, String> f68360i = Collections.unmodifiableMap(new a());

    /* renamed from: j */
    private static final String f68361j = "device";

    /* renamed from: k */
    private static final String f68362k = "details";

    /* renamed from: l */
    private static final String f68363l = "manufacturer";

    /* renamed from: m */
    private static final String f68364m = "device_id";

    /* renamed from: n */
    private static final String f68365n = "push_enabled";

    /* renamed from: o */
    private static final String f68366o = "location";

    /* renamed from: p */
    private static final String f68367p = "latitude";

    /* renamed from: q */
    private static final String f68368q = "longitude";

    /* renamed from: r */
    private static final String f68369r = "platform";

    /* renamed from: s */
    private static final String f68370s = "platform_version";

    /* renamed from: t */
    private static final String f68371t = "device_type";

    /* renamed from: u */
    private static final String f68372u = "email";

    /* renamed from: a */
    final C20335h f68373a;

    /* renamed from: b */
    final MarketingCloudConfig f68374b;

    /* renamed from: com.salesforce.marketingcloud.analytics.piwama.j$a */
    public class a extends C1737a {
        public a() {
            put(HttpConstants.Headers.CONTENT_TYPE, "application/json; charset=utf-8");
            put("Connection", "close");
        }
    }

    public AbstractC20101j(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull C20335h c20335h) {
        this.f68374b = marketingCloudConfig;
        this.f68373a = c20335h;
    }

    /* renamed from: a */
    public String m57698a(JSONObject jSONObject, List<C20075b> list) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(f68358g);
        String string = "{}";
        if (jSONObjectOptJSONObject != null) {
            JSONArray jSONArray = new JSONArray();
            for (C20075b c20075b : list) {
                try {
                    if (c20075b.m57618e() != null) {
                        jSONArray.put(new JSONObject(c20075b.m57618e()));
                    }
                } catch (Exception e14) {
                    C20144g.m57928b(C20100i.f68341m, e14, "Failed to add the PI AnalyticItem Event to the event list.", new Object[0]);
                }
            }
            if (jSONArray.length() > 0) {
                try {
                    jSONObjectOptJSONObject.put(Key.EVENTS, jSONArray);
                    string = jSONObject.toString();
                } catch (Exception e15) {
                    C20144g.m57928b(C20100i.f68341m, e15, "Failed to add the PI AnalyticItem Events to the payload.", new Object[0]);
                }
                jSONObjectOptJSONObject.remove(Key.EVENTS);
            }
        }
        return string;
    }

    @NonNull
    /* renamed from: a */
    public abstract JSONObject mo57672a(@NonNull JSONObject jSONObject);

    @NonNull
    /* renamed from: b */
    public abstract Object[] mo57673b();

    /* renamed from: a */
    public JSONObject m57702a(@NonNull RegistrationManager registrationManager, @NonNull PushMessageManager pushMessageManager, @NonNull RegionMessageManager regionMessageManager, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", registrationManager.getDeviceId());
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("email", str);
            }
            jSONObject.put(f68362k, m57701a(pushMessageManager));
            JSONObject jSONObjectM57700a = m57700a(regionMessageManager);
            if (jSONObjectM57700a != null) {
                jSONObject.put("location", jSONObjectM57700a);
            }
            jSONObject.put(f68361j, m57699a());
            return jSONObject;
        } catch (JSONException e14) {
            C20144g.m57928b(C20100i.f68341m, e14, "Could not create User Info object.", new Object[0]);
            return jSONObject;
        }
    }

    @NonNull
    /* renamed from: a */
    public JSONObject m57701a(@NonNull PushMessageManager pushMessageManager) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("push_enabled", pushMessageManager.isPushEnabled());
        return jSONObject;
    }

    /* renamed from: a */
    public JSONObject m57699a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(f68363l, Build.MANUFACTURER);
        jSONObject.put("platform", "Android");
        jSONObject.put("platform_version", Build.VERSION.RELEASE);
        jSONObject.put(f68371t, Build.MODEL);
        return jSONObject;
    }

    /* renamed from: a */
    public JSONObject m57700a(@NonNull RegionMessageManager regionMessageManager) throws JSONException {
        LatLon latLonMo58853f;
        if ((!regionMessageManager.isGeofenceMessagingEnabled() && !regionMessageManager.isProximityMessagingEnabled()) || (latLonMo58853f = this.f68373a.m58985m().mo58853f(this.f68373a.mo58975b())) == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("latitude", latLonMo58853f.latitude());
        jSONObject.put("longitude", latLonMo58853f.longitude());
        return jSONObject;
    }

    @NonNull
    /* renamed from: a */
    public C20147b m57697a(@NonNull RegistrationManager registrationManager, @NonNull PushMessageManager pushMessageManager, @NonNull RegionMessageManager regionMessageManager, @NonNull List<C20075b> list) {
        return EnumC20146a.f68695i.m57975a(this.f68374b, this.f68373a.mo58976c(), mo57673b(), m57698a(mo57672a(m57702a(registrationManager, pushMessageManager, regionMessageManager, list.get(0).m57619f())), list), f68360i);
    }
}

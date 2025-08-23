package com.salesforce.marketingcloud.location;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.AbstractC20143f;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.util.C20346b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.location.f */
/* loaded from: classes11.dex */
public abstract class AbstractC20176f extends AbstractC20143f {

    /* renamed from: d */
    public static final String f68865d = "NO_GPS_HARDWARE";

    /* renamed from: e */
    public static final String f68866e = "RECEIVER_NOT_DECLARED_IN_MANIFEST";

    /* renamed from: f */
    public static final int f68867f = -1;

    /* renamed from: g */
    private static final String f68868g = "LocationManager";

    /* renamed from: h */
    static final String f68869h = C20144g.m57918a(f68868g);

    /* renamed from: i */
    protected static final String f68870i = "com.salesforce.marketingcloud.location.LOCATION_UPDATE";

    /* renamed from: j */
    protected static final String f68871j = "com.salesforce.marketingcloud.location.GEOFENCE_ERROR";

    /* renamed from: k */
    protected static final String f68872k = "com.salesforce.marketingcloud.location.GEOFENCE_EVENT";

    /* renamed from: l */
    protected static final String f68873l = "extra_location";

    /* renamed from: m */
    protected static final String f68874m = "extra_transition";

    /* renamed from: n */
    protected static final String f68875n = "extra_fence_ids";

    /* renamed from: o */
    protected static final String f68876o = "extra_error_code";

    /* renamed from: p */
    protected static final String f68877p = "extra_error_message";

    /* renamed from: a */
    public abstract void mo58181a(InterfaceC20173c interfaceC20173c);

    /* renamed from: a */
    public abstract void mo58182a(InterfaceC20175e interfaceC20175e);

    /* renamed from: a */
    public abstract void mo58183a(List<String> list);

    /* renamed from: a */
    public abstract void mo58184a(C20172b... c20172bArr);

    /* renamed from: a */
    public boolean mo58218a() {
        return false;
    }

    /* renamed from: b */
    public abstract void mo58185b();

    /* renamed from: b */
    public abstract void mo58186b(InterfaceC20173c interfaceC20173c);

    /* renamed from: b */
    public abstract void mo58187b(InterfaceC20175e interfaceC20175e);

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public final String componentName() {
        return f68868g;
    }

    /* renamed from: a */
    public static AbstractC20176f m58214a(Context context, MarketingCloudConfig marketingCloudConfig) {
        Exception exc;
        boolean zM58998b = C20346b.m58998b();
        Boolean bool = null;
        Exception exc2 = null;
        if (zM58998b) {
            boolean zM58178a = LocationReceiver.m58178a(context);
            Boolean boolValueOf = Boolean.valueOf(zM58178a);
            if (zM58178a) {
                try {
                    return new C20178h(context, marketingCloudConfig);
                } catch (Exception e14) {
                    exc2 = e14;
                    C20144g.m57928b(f68869h, exc2, "Unable to create real instance of %s", f68868g);
                }
            }
            exc = exc2;
            bool = boolValueOf;
        } else {
            C20144g.m57937e(f68869h, "GooglePlayServices Location dependency missing from build.", new Object[0]);
            exc = null;
        }
        return new C20171a(marketingCloudConfig, bool, zM58998b, exc);
    }

    /* renamed from: a */
    public static Intent m58211a(int i14, String str) {
        return new Intent(f68871j).putExtra(f68876o, i14).putExtra(f68877p, str);
    }

    /* renamed from: a */
    public static Intent m58212a(int i14, @NonNull List<String> list, Location location) {
        Intent intent = new Intent(f68872k);
        intent.putExtra(f68874m, i14);
        if (list instanceof ArrayList) {
            intent.putStringArrayListExtra(f68875n, (ArrayList) list);
        } else {
            intent.putStringArrayListExtra(f68875n, new ArrayList<>(list));
        }
        if (location != null) {
            intent.putExtra(f68873l, location);
        }
        return intent;
    }

    /* renamed from: a */
    private static JSONObject m58215a(MarketingCloudConfig marketingCloudConfig) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("geofencingEnabled", marketingCloudConfig.geofencingEnabled());
            jSONObject.put("proximityEnabled", marketingCloudConfig.proximityEnabled());
            return jSONObject;
        } catch (Exception e14) {
            C20144g.m57928b(f68869h, e14, "Error creating LocationManager state.", new Object[0]);
            return jSONObject;
        }
    }

    /* renamed from: a */
    public static JSONObject m58216a(MarketingCloudConfig marketingCloudConfig, int i14, String str) throws JSONException {
        JSONObject jSONObjectM58215a = m58215a(marketingCloudConfig);
        try {
            jSONObjectM58215a.put("apiCode", i14);
            jSONObjectM58215a.put("apiMessage", str);
            return jSONObjectM58215a;
        } catch (Exception e14) {
            C20144g.m57928b(f68869h, e14, "Error creating LocationManager state.", new Object[0]);
            return jSONObjectM58215a;
        }
    }

    /* renamed from: a */
    public static JSONObject m58217a(MarketingCloudConfig marketingCloudConfig, Boolean bool, boolean z14, Exception exc) throws JSONException {
        JSONObject jSONObjectM58215a = m58215a(marketingCloudConfig);
        try {
            jSONObjectM58215a.put("serviceAvailable", bool);
            jSONObjectM58215a.put("gmsLocationDependencyAvailable", z14);
            if (exc == null) {
                return jSONObjectM58215a;
            }
            jSONObjectM58215a.put("exceptionMessage", exc.getMessage());
            return jSONObjectM58215a;
        } catch (JSONException e14) {
            C20144g.m57928b(f68869h, e14, "Error creating LocationManager state.", new Object[0]);
            return jSONObjectM58215a;
        }
    }

    /* renamed from: a */
    public static Intent m58213a(@NonNull Location location) {
        return new Intent(f68870i).putExtra(f68873l, location);
    }
}

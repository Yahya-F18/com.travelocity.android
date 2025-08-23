package com.salesforce.marketingcloud.proximity;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.AbstractC20143f;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.util.C20346b;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.proximity.e */
/* loaded from: classes11.dex */
public abstract class AbstractC20257e extends AbstractC20143f {

    /* renamed from: d */
    public static final String f69325d = "com.salesforce.marketingcloud.proximity.BEACON_REGION_ENTERED";

    /* renamed from: e */
    public static final String f69326e = "com.salesforce.marketingcloud.proximity.BEACON_REGION_EXITED";

    /* renamed from: f */
    public static final String f69327f = "beaconRegion";

    /* renamed from: g */
    private static final String f69328g = "ProximityManager";

    /* renamed from: h */
    protected static final String f69329h = C20144g.m57918a(f69328g);

    /* renamed from: com.salesforce.marketingcloud.proximity.e$a */
    public interface a {
        /* renamed from: a */
        void mo58545a(@NonNull C20255c c20255c);

        /* renamed from: b */
        void mo58546b(@NonNull C20255c c20255c);
    }

    /* renamed from: a */
    private static JSONObject m58639a(JSONObject jSONObject, boolean z14) throws JSONException {
        jSONObject.put("proximityEnabled", z14);
        return jSONObject;
    }

    /* renamed from: a */
    public abstract void mo58618a(@NonNull a aVar);

    /* renamed from: a */
    public abstract void mo58619a(List<C20255c> list);

    /* renamed from: b */
    public abstract void mo58621b(@NonNull a aVar);

    /* renamed from: b */
    public abstract void mo58622b(List<C20255c> list);

    /* renamed from: b */
    public boolean mo58623b() {
        return false;
    }

    /* renamed from: c */
    public abstract void mo58624c();

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public final String componentName() {
        return f69328g;
    }

    /* renamed from: a */
    public static AbstractC20257e m58637a(Context context, MarketingCloudConfig marketingCloudConfig) {
        String message;
        boolean zM58641a = m58641a(context);
        Boolean boolValueOf = Boolean.valueOf(zM58641a);
        Boolean bool = null;
        if (!zM58641a) {
            message = null;
        } else if (C20346b.m58997a()) {
            try {
                return new C20254b(context, marketingCloudConfig.proximityNotificationCustomizationOptions());
            } catch (IllegalStateException e14) {
                message = e14.getMessage();
                C20144g.m57928b(f69329h, e14, "Unable to create real instance of %s", f69328g);
            }
        } else {
            Boolean bool2 = Boolean.FALSE;
            C20144g.m57937e(f69329h, "If you wish to use proximity messenger then you need to add the AltBeacon dependency.", new Object[0]);
            message = null;
            bool = bool2;
        }
        return new C20256d(marketingCloudConfig.proximityEnabled(), m58640a(marketingCloudConfig.proximityEnabled(), boolValueOf, bool, message));
    }

    /* renamed from: a */
    public static JSONObject m58638a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        m58639a(jSONObject, true);
        return jSONObject;
    }

    /* renamed from: a */
    public static JSONObject m58640a(boolean z14, Boolean bool, Boolean bool2, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = m58639a(jSONObject, z14);
            jSONObject.put("hardwareAvailable", bool);
            jSONObject.put("libraryDeclared", bool2);
            if (str == null) {
                return jSONObject;
            }
            jSONObject.put("serviceMissing", str);
            return jSONObject;
        } catch (JSONException e14) {
            C20144g.m57928b(f69329h, e14, "Error creating fake ProximityManager state.", new Object[0]);
            return jSONObject;
        }
    }

    /* renamed from: a */
    public static boolean m58641a(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }
}

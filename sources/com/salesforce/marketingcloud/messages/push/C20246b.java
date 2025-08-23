package com.salesforce.marketingcloud.messages.push;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.google.firebase.FirebaseApp;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.messages.push.b */
/* loaded from: classes11.dex */
final class C20246b {

    /* renamed from: a */
    private static final String f69265a = "com.google.android.c2dm.intent.RECEIVE";

    /* renamed from: b */
    private static final String f69266b = "com.google.firebase.INSTANCE_ID_EVENT";

    /* renamed from: c */
    private static final String f69267c = "com.google.firebase.MESSAGING_EVENT";

    private C20246b() {
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    /* renamed from: a */
    public static JSONObject m58568a(Context context, String str, String str2) throws JSONException {
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        JSONObject jSONObject = new JSONObject();
        Object obj = str;
        if (str == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("senderId", obj);
        Object obj2 = str2;
        if (str2 == null) {
            obj2 = JSONObject.NULL;
        }
        jSONObject.put("deviceToken", obj2);
        jSONObject.put("firebaseApps", m58566a(context));
        jSONObject.put("c2dmReceiver", m58567a(packageName, packageManager.queryBroadcastReceivers(new Intent(f69265a), 0)));
        jSONObject.put("instanceIdService", m58567a(packageName, packageManager.queryIntentServices(new Intent(f69266b), 0)));
        jSONObject.put("messagingService", m58567a(packageName, packageManager.queryIntentServices(new Intent(f69267c), 0)));
        return jSONObject;
    }

    /* renamed from: a */
    private static JSONArray m58567a(String str, List<ResolveInfo> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            for (ResolveInfo resolveInfo : list) {
                ComponentInfo componentInfoM58565a = m58565a(resolveInfo);
                if (componentInfoM58565a != null && str.equals(componentInfoM58565a.processName)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", componentInfoM58565a.name);
                    jSONObject.put("priority", resolveInfo.priority);
                    jSONArray.put(jSONObject);
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: a */
    private static JSONArray m58566a(Context context) {
        JSONArray jSONArray = new JSONArray();
        try {
            List<FirebaseApp> listM53246l = FirebaseApp.m53246l(context);
            if (!listM53246l.isEmpty()) {
                Iterator<FirebaseApp> it = listM53246l.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().toString());
                }
            }
        } catch (Exception unused) {
        }
        return jSONArray;
    }

    /* renamed from: a */
    private static ComponentInfo m58565a(ResolveInfo resolveInfo) {
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        if (activityInfo != null) {
            return activityInfo;
        }
        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
        if (serviceInfo != null) {
            return serviceInfo;
        }
        return null;
    }
}

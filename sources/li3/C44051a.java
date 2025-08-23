package li3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.C18749v;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import java.util.Iterator;
import oi3.C57548a;
import oi3.C57569k0;
import oi3.C57571l0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;
import yh3.C85472o;

/* compiled from: AppLinkData.java */
/* renamed from: li3.a */
/* loaded from: classes7.dex */
public class C44051a {

    /* renamed from: g */
    public static final String f176693g = "li3.a";

    /* renamed from: a */
    public String f176694a;

    /* renamed from: b */
    public Uri f176695b;

    /* renamed from: c */
    public JSONObject f176696c;

    /* renamed from: d */
    public Bundle f176697d;

    /* renamed from: e */
    public String f176698e;

    /* renamed from: f */
    public JSONObject f176699f;

    /* compiled from: AppLinkData.java */
    /* renamed from: li3.a$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ Context f176700d;

        /* renamed from: e */
        public final /* synthetic */ String f176701e;

        /* renamed from: f */
        public final /* synthetic */ b f176702f;

        public a(Context context, String str, b bVar) {
            this.f176700d = context;
            this.f176701e = str;
            this.f176702f = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                C44051a.m138472e(this.f176700d, this.f176701e, this.f176702f);
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
            }
        }
    }

    /* compiled from: AppLinkData.java */
    /* renamed from: li3.a$b */
    public interface b {
        void onDeferredAppLinkDataFetched(C44051a c44051a);
    }

    /* renamed from: b */
    public static C44051a m138469b(String str) throws JSONException {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("version");
            if (jSONObject.getJSONObject("bridge_args").getString("method").equals("applink") && string.equals("2")) {
                C44051a c44051a = new C44051a();
                JSONObject jSONObject2 = jSONObject.getJSONObject("method_args");
                c44051a.f176696c = jSONObject2;
                if (jSONObject2.has("ref")) {
                    c44051a.f176694a = c44051a.f176696c.getString("ref");
                } else if (c44051a.f176696c.has("referer_data")) {
                    JSONObject jSONObject3 = c44051a.f176696c.getJSONObject("referer_data");
                    if (jSONObject3.has("fb_ref")) {
                        c44051a.f176694a = jSONObject3.getString("fb_ref");
                    }
                }
                if (c44051a.f176696c.has("target_url")) {
                    Uri uri = Uri.parse(c44051a.f176696c.getString("target_url"));
                    c44051a.f176695b = uri;
                    c44051a.f176699f = m138473f(uri);
                }
                if (c44051a.f176696c.has("extras")) {
                    JSONObject jSONObject4 = c44051a.f176696c.getJSONObject("extras");
                    if (jSONObject4.has("deeplink_context")) {
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("deeplink_context");
                        if (jSONObject5.has("promo_code")) {
                            c44051a.f176698e = jSONObject5.getString("promo_code");
                        }
                    }
                }
                c44051a.f176697d = m138474h(c44051a.f176696c);
                return c44051a;
            }
        } catch (FacebookException e14) {
            C57569k0.m179930f0(f176693g, "Unable to parse AppLink JSON", e14);
        } catch (JSONException e15) {
            C57569k0.m179930f0(f176693g, "Unable to parse AppLink JSON", e15);
        }
        return null;
    }

    /* renamed from: c */
    public static void m138470c(Context context, String str, b bVar) {
        C57571l0.m180001j(context, "context");
        C57571l0.m180001j(bVar, "completionHandler");
        if (str == null) {
            str = C57569k0.m179905F(context);
        }
        C57571l0.m180001j(str, "applicationId");
        C18749v.m49450t().execute(new a(context.getApplicationContext(), str, bVar));
    }

    /* renamed from: d */
    public static void m138471d(Context context, b bVar) {
        m138470c(context, null, bVar);
    }

    /* renamed from: e */
    public static void m138472e(Context context, String str, b bVar) throws JSONException, PackageManager.NameNotFoundException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event", "DEFERRED_APP_LINK");
            C57569k0.m179957x0(jSONObject, C57548a.m179766k(context), C85472o.m268567b(context), C18749v.m49456z(context), context);
            C57569k0.m179959y0(jSONObject, C18749v.m49442l());
            jSONObject.put("application_package_name", context.getPackageName());
            String str2 = String.format("%s/activities", str);
            C44051a c44051aM138469b = null;
            try {
                JSONObject jSONObjectM48846c = GraphRequest.m48705B(null, str2, jSONObject, null).m48725k().getGraphObject();
                if (jSONObjectM48846c != null) {
                    String strOptString = jSONObjectM48846c.optString("applink_args");
                    long jOptLong = jSONObjectM48846c.optLong("click_time", -1L);
                    String strOptString2 = jSONObjectM48846c.optString("applink_class");
                    String strOptString3 = jSONObjectM48846c.optString("applink_url");
                    if (!TextUtils.isEmpty(strOptString) && (c44051aM138469b = m138469b(strOptString)) != null) {
                        if (jOptLong != -1) {
                            try {
                                JSONObject jSONObject2 = c44051aM138469b.f176696c;
                                if (jSONObject2 != null) {
                                    jSONObject2.put("com.facebook.platform.APPLINK_TAP_TIME_UTC", jOptLong);
                                }
                                Bundle bundle = c44051aM138469b.f176697d;
                                if (bundle != null) {
                                    bundle.putString("com.facebook.platform.APPLINK_TAP_TIME_UTC", Long.toString(jOptLong));
                                }
                            } catch (JSONException unused) {
                                C57569k0.m179928e0(f176693g, "Unable to put tap time in AppLinkData.arguments");
                            }
                        }
                        if (strOptString2 != null) {
                            try {
                                JSONObject jSONObject3 = c44051aM138469b.f176696c;
                                if (jSONObject3 != null) {
                                    jSONObject3.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                }
                                Bundle bundle2 = c44051aM138469b.f176697d;
                                if (bundle2 != null) {
                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                }
                            } catch (JSONException unused2) {
                                C57569k0.m179928e0(f176693g, "Unable to put app link class name in AppLinkData.arguments");
                            }
                        }
                        if (strOptString3 != null) {
                            try {
                                JSONObject jSONObject4 = c44051aM138469b.f176696c;
                                if (jSONObject4 != null) {
                                    jSONObject4.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                                Bundle bundle3 = c44051aM138469b.f176697d;
                                if (bundle3 != null) {
                                    bundle3.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                            } catch (JSONException unused3) {
                                C57569k0.m179928e0(f176693g, "Unable to put app link URL in AppLinkData.arguments");
                            }
                        }
                    }
                }
            } catch (Exception unused4) {
                C57569k0.m179928e0(f176693g, "Unable to fetch deferred applink from server");
            }
            bVar.onDeferredAppLinkDataFetched(c44051aM138469b);
        } catch (JSONException e14) {
            throw new FacebookException("An error occurred while preparing deferred app link", e14);
        }
    }

    /* renamed from: f */
    public static JSONObject m138473f(Uri uri) {
        if (C72602a.m228783d(C44051a.class) || uri == null) {
            return null;
        }
        try {
            String queryParameter = uri.getQueryParameter("al_applink_data");
            if (queryParameter == null) {
                return null;
            }
            try {
                return new JSONObject(queryParameter);
            } catch (JSONException unused) {
                return null;
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C44051a.class);
            return null;
        }
    }

    /* renamed from: h */
    public static Bundle m138474h(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                bundle.putBundle(next, m138474h((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int i14 = 0;
                if (jSONArray.length() == 0) {
                    bundle.putStringArray(next, new String[0]);
                } else {
                    Object obj2 = jSONArray.get(0);
                    if (obj2 instanceof JSONObject) {
                        Bundle[] bundleArr = new Bundle[jSONArray.length()];
                        while (i14 < jSONArray.length()) {
                            bundleArr[i14] = m138474h(jSONArray.getJSONObject(i14));
                            i14++;
                        }
                        bundle.putParcelableArray(next, bundleArr);
                    } else {
                        if (obj2 instanceof JSONArray) {
                            throw new FacebookException("Nested arrays are not supported.");
                        }
                        String[] strArr = new String[jSONArray.length()];
                        while (i14 < jSONArray.length()) {
                            strArr[i14] = jSONArray.get(i14).toString();
                            i14++;
                        }
                        bundle.putStringArray(next, strArr);
                    }
                }
            } else {
                bundle.putString(next, obj.toString());
            }
        }
        return bundle;
    }

    /* renamed from: g */
    public Uri m138475g() {
        return this.f176695b;
    }
}

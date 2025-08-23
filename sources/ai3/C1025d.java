package ai3;

import android.content.SharedPreferences;
import au3.C5427b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18593b0;
import com.facebook.C18749v;
import com.facebook.EnumC18597c0;
import com.facebook.EnumC18603e0;
import com.facebook.GraphRequest;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oi3.C57549a0;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: AppEventsCAPIManager.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\r\u001a\n \u000b*\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R@\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00162\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00168A@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lai3/d;", "", "<init>", "()V", "", "b", "Lcom/facebook/b0;", ReqResponseLog.KEY_RESPONSE, "d", "(Lcom/facebook/b0;)V", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", PhoneLaunchActivity.TAG, "()Z", "setEnabled$facebook_core_release", "(Z)V", "isEnabled", "", "valuesToSave", "e", "()Ljava/util/Map;", "g", "(Ljava/util/Map;)V", "savedCloudBridgeCredentials", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ai3.d */
/* loaded from: classes7.dex */
public final class C1025d {

    /* renamed from: a */
    @NotNull
    public static final C1025d f5427a = new C1025d();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C1025d.class.getCanonicalName();

    /* renamed from: c, reason: from kotlin metadata */
    public static boolean isEnabled;

    @JvmStatic
    /* renamed from: b */
    public static final void m3338b() {
        try {
            GraphRequest graphRequest = new GraphRequest(null, Intrinsics.m123821p(C18749v.m49443m(), "/cloudbridge_settings"), null, EnumC18597c0.GET, new GraphRequest.InterfaceC18579b() { // from class: ai3.c
                @Override // com.facebook.GraphRequest.InterfaceC18579b
                /* renamed from: a */
                public final void mo3336a(C18593b0 c18593b0) {
                    C1025d.m3339c(c18593b0);
                }
            }, null, 32, null);
            C57549a0.Companion companion = C57549a0.INSTANCE;
            EnumC18603e0 enumC18603e0 = EnumC18603e0.APP_EVENTS;
            String str = TAG;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            companion.m179791c(enumC18603e0, str, " \n\nCreating Graph Request: \n=============\n%s\n\n ", graphRequest);
            graphRequest.m48726l();
        } catch (JSONException e14) {
            C57549a0.Companion companion2 = C57549a0.INSTANCE;
            EnumC18603e0 enumC18603e02 = EnumC18603e0.APP_EVENTS;
            String str2 = TAG;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            companion2.m179791c(enumC18603e02, str2, " \n\nGraph Request Exception: \n=============\n%s\n\n ", C5427b.m25158c(e14));
        }
    }

    /* renamed from: c */
    public static final void m3339c(C18593b0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        f5427a.m3341d(response);
    }

    @JvmStatic
    /* renamed from: e */
    public static final Map<String, Object> m3340e() {
        if (C72602a.m228783d(C1025d.class)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = C18749v.m49442l().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
            if (sharedPreferences == null) {
                return null;
            }
            EnumC1036o enumC1036o = EnumC1036o.DATASETID;
            String string = sharedPreferences.getString(enumC1036o.getRawValue(), null);
            EnumC1036o enumC1036o2 = EnumC1036o.URL;
            String string2 = sharedPreferences.getString(enumC1036o2.getRawValue(), null);
            EnumC1036o enumC1036o3 = EnumC1036o.ACCESSKEY;
            String string3 = sharedPreferences.getString(enumC1036o3.getRawValue(), null);
            if (string != null && !StringsKt.m130339n0(string) && string2 != null && !StringsKt.m130339n0(string2) && string3 != null && !StringsKt.m130339n0(string3)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(enumC1036o2.getRawValue(), string2);
                linkedHashMap.put(enumC1036o.getRawValue(), string);
                linkedHashMap.put(enumC1036o3.getRawValue(), string3);
                C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, TAG.toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", string, string2, string3);
                return linkedHashMap;
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C1025d.class);
            return null;
        }
    }

    /* renamed from: d */
    public final void m3341d(@NotNull C18593b0 response) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getError() != null) {
            C57549a0.Companion companion = C57549a0.INSTANCE;
            EnumC18603e0 enumC18603e0 = EnumC18603e0.APP_EVENTS;
            String str = TAG;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            companion.m179791c(enumC18603e0, str, " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", response.getError().toString(), String.valueOf(response.getError().getException()));
            Map<String, Object> mapM3340e = m3340e();
            if (mapM3340e != null) {
                URL url = new URL(String.valueOf(mapM3340e.get(EnumC1036o.URL.getRawValue())));
                C1028g c1028g = C1028g.f5453a;
                C1028g.m3367d(String.valueOf(mapM3340e.get(EnumC1036o.DATASETID.getRawValue())), url.getProtocol() + "://" + ((Object) url.getHost()), String.valueOf(mapM3340e.get(EnumC1036o.ACCESSKEY.getRawValue())));
                isEnabled = true;
                return;
            }
            return;
        }
        C57549a0.Companion companion2 = C57549a0.INSTANCE;
        EnumC18603e0 enumC18603e02 = EnumC18603e0.APP_EVENTS;
        String TAG2 = TAG;
        if (TAG2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        companion2.m179791c(enumC18603e02, TAG2, " \n\nGraph Response Received: \n================\n%s\n\n ", response);
        JSONObject graphObject = response.getGraphObject();
        try {
            C57569k0 c57569k0 = C57569k0.f228819a;
            Object obj = graphObject == null ? null : graphObject.get("data");
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
            }
            Map<String, ? extends Object> mapM179943n = C57569k0.m179943n(new JSONObject((String) CollectionsKt.firstOrNull(C57569k0.m179941m((JSONArray) obj))));
            String str2 = (String) mapM179943n.get(EnumC1036o.URL.getRawValue());
            String str3 = (String) mapM179943n.get(EnumC1036o.DATASETID.getRawValue());
            String str4 = (String) mapM179943n.get(EnumC1036o.ACCESSKEY.getRawValue());
            if (str2 == null || str3 == null || str4 == null) {
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                companion2.m179790b(enumC18603e02, TAG2, "CloudBridge Settings API response doesn't have valid data");
                return;
            }
            try {
                C1028g.m3367d(str3, str2, str4);
                m3343g(mapM179943n);
                EnumC1036o enumC1036o = EnumC1036o.ENABLED;
                if (mapM179943n.get(enumC1036o.getRawValue()) != null) {
                    Object obj2 = mapM179943n.get(enumC1036o.getRawValue());
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                    zBooleanValue = ((Boolean) obj2).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                isEnabled = zBooleanValue;
            } catch (MalformedURLException e14) {
                C57549a0.Companion companion3 = C57549a0.INSTANCE;
                EnumC18603e0 enumC18603e03 = EnumC18603e0.APP_EVENTS;
                String TAG3 = TAG;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                companion3.m179791c(enumC18603e03, TAG3, "CloudBridge Settings API response doesn't have valid url\n %s ", C5427b.m25158c(e14));
            }
        } catch (NullPointerException e15) {
            C57549a0.Companion companion4 = C57549a0.INSTANCE;
            EnumC18603e0 enumC18603e04 = EnumC18603e0.APP_EVENTS;
            String TAG4 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            companion4.m179791c(enumC18603e04, TAG4, "CloudBridge Settings API response is not a valid json: \n%s ", C5427b.m25158c(e15));
        } catch (JSONException e16) {
            C57549a0.Companion companion5 = C57549a0.INSTANCE;
            EnumC18603e0 enumC18603e05 = EnumC18603e0.APP_EVENTS;
            String TAG5 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
            companion5.m179791c(enumC18603e05, TAG5, "CloudBridge Settings API response is not a valid json: \n%s ", C5427b.m25158c(e16));
        }
    }

    /* renamed from: f */
    public final boolean m3342f() {
        return isEnabled;
    }

    /* renamed from: g */
    public final void m3343g(Map<String, ? extends Object> map) {
        SharedPreferences sharedPreferences = C18749v.m49442l().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        if (map == null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.apply();
            return;
        }
        EnumC1036o enumC1036o = EnumC1036o.DATASETID;
        Object obj = map.get(enumC1036o.getRawValue());
        EnumC1036o enumC1036o2 = EnumC1036o.URL;
        Object obj2 = map.get(enumC1036o2.getRawValue());
        EnumC1036o enumC1036o3 = EnumC1036o.ACCESSKEY;
        Object obj3 = map.get(enumC1036o3.getRawValue());
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putString(enumC1036o.getRawValue(), obj.toString());
        editorEdit2.putString(enumC1036o2.getRawValue(), obj2.toString());
        editorEdit2.putString(enumC1036o3.getRawValue(), obj3.toString());
        editorEdit2.apply();
        C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, TAG.toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }
}

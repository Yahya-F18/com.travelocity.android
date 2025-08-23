package gp3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.internal.C19410b;
import fp3.C27816e;
import ip3.AbstractC35305d;
import ip3.AbstractC35306e;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RolloutsStateFactory.java */
/* renamed from: gp3.a */
/* loaded from: classes10.dex */
public class C30548a {

    /* renamed from: a */
    public C27816e f114069a;

    /* renamed from: b */
    public C27816e f114070b;

    public C30548a(C27816e c27816e, C27816e c27816e2) {
        this.f114069a = c27816e;
        this.f114070b = c27816e2;
    }

    @NonNull
    /* renamed from: a */
    public static C30548a m91178a(@NonNull C27816e c27816e, @NonNull C27816e c27816e2) {
        return new C30548a(c27816e, c27816e2);
    }

    /* renamed from: d */
    public static String m91179d(@NonNull C27816e c27816e, @NonNull String str) {
        C19410b c19410bM82917f = c27816e.m82917f();
        if (c19410bM82917f == null) {
            return null;
        }
        try {
            return c19410bM82917f.m53757g().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    @NonNull
    /* renamed from: b */
    public AbstractC35306e m91180b(@NonNull C19410b c19410b) throws JSONException, FirebaseRemoteConfigClientException {
        JSONArray jSONArrayM53760j = c19410b.m53760j();
        long jM53761k = c19410b.m53761k();
        HashSet hashSet = new HashSet();
        for (int i14 = 0; i14 < jSONArrayM53760j.length(); i14++) {
            try {
                JSONObject jSONObject = jSONArrayM53760j.getJSONObject(i14);
                String string = jSONObject.getString("rolloutId");
                JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
                if (jSONArray.length() > 1) {
                    Log.w("FirebaseRemoteConfig", String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", string, jSONArray));
                }
                String strOptString = jSONArray.optString(0, "");
                hashSet.add(AbstractC35305d.m105556a().mo105552d(string).mo105554f(jSONObject.getString("variantId")).mo105550b(strOptString).mo105551c(m91181c(strOptString)).mo105553e(jM53761k).mo105549a());
            } catch (JSONException e14) {
                throw new FirebaseRemoteConfigClientException("Exception parsing rollouts metadata to create RolloutsState.", e14);
            }
        }
        return AbstractC35306e.m105557a(hashSet);
    }

    @NonNull
    /* renamed from: c */
    public final String m91181c(@NonNull String str) {
        String strM91179d = m91179d(this.f114069a, str);
        if (strM91179d != null) {
            return strM91179d;
        }
        String strM91179d2 = m91179d(this.f114070b, str);
        return strM91179d2 != null ? strM91179d2 : "";
    }
}

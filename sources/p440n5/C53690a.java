package p440n5;

import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ClearKeyUtil.java */
/* renamed from: n5.a */
/* loaded from: classes.dex */
public final class C53690a {
    /* renamed from: a */
    public static byte[] m168365a(byte[] bArr) {
        return C4197k0.f23020a >= 27 ? bArr : C4197k0.m19303w0(m168367c(C4197k0.m19198H(bArr)));
    }

    /* renamed from: b */
    public static byte[] m168366b(byte[] bArr) throws JSONException {
        if (C4197k0.f23020a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(C4197k0.m19198H(bArr));
            StringBuilder sb4 = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray(C20312i.a.f69511n);
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                if (i14 != 0) {
                    sb4.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                sb4.append("{\"k\":\"");
                sb4.append(m168368d(jSONObject2.getString("k")));
                sb4.append("\",\"kid\":\"");
                sb4.append(m168368d(jSONObject2.getString("kid")));
                sb4.append("\",\"kty\":\"");
                sb4.append(jSONObject2.getString("kty"));
                sb4.append("\"}");
            }
            sb4.append("]}");
            return C4197k0.m19303w0(sb4.toString());
        } catch (JSONException e14) {
            C4203p.m19338d("ClearKeyUtil", "Failed to adjust response data: " + C4197k0.m19198H(bArr), e14);
            return bArr;
        }
    }

    /* renamed from: c */
    public static String m168367c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* renamed from: d */
    public static String m168368d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}

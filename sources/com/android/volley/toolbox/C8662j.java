package com.android.volley.toolbox;

import com.android.volley.ParseError;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;
import p376ka.C38987h;
import p376ka.C38990k;

/* compiled from: JsonObjectRequest.java */
/* renamed from: com.android.volley.toolbox.j */
/* loaded from: classes12.dex */
public class C8662j extends AbstractC8663k<JSONObject> {
    public C8662j(String str, C38990k.b<JSONObject> bVar, C38990k.a aVar) {
        super(0, str, null, bVar, aVar);
    }

    @Override // com.android.volley.toolbox.AbstractC8663k, p376ka.AbstractC38988i
    public C38990k<JSONObject> parseNetworkResponse(C38987h c38987h) {
        try {
            return C38990k.m116488c(new JSONObject(new String(c38987h.f151084b, C8657e.m34969f(c38987h.f151085c, "utf-8"))), C8657e.m34968e(c38987h));
        } catch (UnsupportedEncodingException e14) {
            return C38990k.m116487a(new ParseError(e14));
        } catch (JSONException e15) {
            return C38990k.m116487a(new ParseError(e15));
        }
    }

    @Deprecated
    public C8662j(String str, JSONObject jSONObject, C38990k.b<JSONObject> bVar, C38990k.a aVar) {
        super(jSONObject == null ? 0 : 1, str, jSONObject != null ? jSONObject.toString() : null, bVar, aVar);
    }

    public C8662j(int i14, String str, JSONObject jSONObject, C38990k.b<JSONObject> bVar, C38990k.a aVar) {
        super(i14, str, jSONObject != null ? jSONObject.toString() : null, bVar, aVar);
    }
}

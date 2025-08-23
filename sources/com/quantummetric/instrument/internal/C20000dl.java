package com.quantummetric.instrument.internal;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.quantummetric.instrument.internal.C20008dt;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.dl */
/* loaded from: classes11.dex */
public final class C20000dl {

    /* renamed from: a */
    private final List<String> f67603a = Collections.unmodifiableList(Arrays.asList("^(query|mutation)\\s+?([\\w\\d]+)", "^(query|mutation).*?\\{\\s*?([\\w\\d]+)", "^(?!query|mutation)\\{\\s+?([\\w\\d]+)[\\s{(]+"));

    /* renamed from: b */
    private final List<String> f67604b = Collections.unmodifiableList(Arrays.asList("error", "errors"));

    /* renamed from: c */
    private final List<String> f67605c = Collections.unmodifiableList(Arrays.asList("status", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "errorCode"));

    /* renamed from: a */
    private static Object m57004a(JSONObject jSONObject, List<String> list) {
        Iterator<String> it = list.iterator();
        Object objOpt = null;
        while (it.hasNext() && (objOpt = jSONObject.opt(it.next())) == null) {
        }
        return objOpt;
    }

    /* renamed from: a */
    public final void m57005a(C20008dt.c cVar, String str, String str2) {
        Object objM57004a;
        try {
            String strOptString = new JSONObject(str).optString("query");
            if (!C20020ed.m57232b(strOptString)) {
                List<String> arrayList = new ArrayList<>(1);
                Iterator<String> it = this.f67603a.iterator();
                while (it.hasNext()) {
                    arrayList = C20020ed.m57239c(strOptString, it.next());
                    if (!arrayList.isEmpty()) {
                        break;
                    }
                }
                String str3 = cVar.f67687a;
                if (!arrayList.isEmpty()) {
                    String[] strArrSplit = str3.split("\\?");
                    String str4 = strArrSplit[0] + AgentHeaderCreator.AGENT_DIVIDER + String.join(AgentHeaderCreator.AGENT_DIVIDER, arrayList);
                    str3 = strArrSplit.length > 1 ? str4 + "?" + strArrSplit[1] : str4;
                }
                cVar.f67687a = str3;
            }
            Object objM57004a2 = m57004a(new JSONObject(str2), this.f67604b);
            if (objM57004a2 instanceof JSONObject) {
                objM57004a = m57004a((JSONObject) objM57004a2, this.f67605c);
            } else {
                Object objM57004a3 = null;
                if (objM57004a2 instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objM57004a2;
                    for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                        Object objOpt = jSONArray.opt(i14);
                        if (objOpt instanceof JSONObject) {
                            objM57004a3 = m57004a((JSONObject) objOpt, this.f67605c);
                        }
                        if (objM57004a3 != null) {
                            break;
                        }
                    }
                }
                objM57004a = objM57004a3;
            }
            int i15 = ((objM57004a instanceof String) && C20020ed.m57249e((String) objM57004a)) ? Integer.parseInt((String) objM57004a) : -1;
            if (i15 > 0) {
                cVar.f67691e = i15;
            }
        } catch (Exception unused) {
        }
    }
}

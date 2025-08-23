package com.quantummetric.instrument.internal;

import java.util.Iterator;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.ec */
/* loaded from: classes11.dex */
public final class C20019ec {
    /* renamed from: a */
    private static int m57176a(Object obj) {
        return obj instanceof JSONObject ? m57178a((JSONObject) obj) : obj instanceof JSONArray ? m57177a((JSONArray) obj) : obj.hashCode();
    }

    /* renamed from: a */
    private static int m57177a(JSONArray jSONArray) {
        int iM57176a = 1;
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            iM57176a = (iM57176a * 31) + m57176a(jSONArray.opt(i14));
        }
        return iM57176a;
    }

    /* renamed from: a */
    public static int m57178a(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        int iHashCode = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            iHashCode += next.hashCode() ^ m57176a(jSONObject.opt(next));
        }
        return iHashCode;
    }

    /* renamed from: a */
    private static boolean m57179a(Object obj, Object obj2) {
        return ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) ? m57181a((JSONObject) obj, (JSONObject) obj2) : ((obj instanceof JSONArray) && (obj2 instanceof JSONArray)) ? m57180a((JSONArray) obj, (JSONArray) obj2) : Objects.equals(obj, obj2);
    }

    /* renamed from: a */
    private static boolean m57180a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        if (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) {
            return false;
        }
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            if (!m57179a(jSONArray.opt(i14), jSONArray2.opt(i14))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m57181a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        if (jSONObject == null || jSONObject2 == null || jSONObject.length() != jSONObject2.length()) {
            return false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject2.has(next) || !m57179a(jSONObject.opt(next), jSONObject2.opt(next))) {
                return false;
            }
        }
        return true;
    }
}

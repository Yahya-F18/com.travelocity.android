package com.expedia.bookings.platformfeatures.json;

import com.expedia.bookings.platformfeatures.Log;
import com.expedia.bookings.platformfeatures.utils.TextUtils;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class JSONUtils {
    public static <T extends JSONable> T clone(T t14, Class<T> cls) throws IllegalAccessException, InstantiationException {
        if (t14 == null) {
            return null;
        }
        try {
            T tNewInstance = cls.newInstance();
            tNewInstance.fromJson(t14.toJson());
            return tNewInstance;
        } catch (Exception e14) {
            Log.m41493w("Could not clone jsonable of class " + cls, e14);
            return null;
        }
    }

    public static <T extends JSONable> List<T> cloneList(List<T> list, Class<T> cls) throws IllegalAccessException, InstantiationException {
        if (list == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (T t14 : list) {
                T tNewInstance = cls.newInstance();
                tNewInstance.fromJson(t14.toJson());
                arrayList.add(tNewInstance);
            }
            return arrayList;
        } catch (Exception e14) {
            Log.m41493w("Could not clone jsonable list of class " + cls, e14);
            return null;
        }
    }

    public static <T extends JSONable> List<T> convertJSONArrayToJSONableList(JSONArray jSONArray, Class<T> cls) throws IllegalAccessException, InstantiationException {
        if (jSONArray != null) {
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i14 = 0; i14 < length; i14++) {
                try {
                    T tNewInstance = cls.newInstance();
                    if (jSONArray.isNull(i14)) {
                        arrayList.add(null);
                    } else if (tNewInstance.fromJson(jSONArray.optJSONObject(i14))) {
                        arrayList.add(cls.cast(tNewInstance));
                    }
                } catch (Exception e14) {
                    Log.m41491e("Could not convert JSONArray to JSONable list of type \"" + cls + "\".", e14);
                }
            }
            return arrayList;
        }
        return null;
    }

    public static <T extends JSONable> T convertJSONObjectToJSONable(JSONObject jSONObject, Class<T> cls) throws IllegalAccessException, InstantiationException {
        if (jSONObject == null) {
            return null;
        }
        try {
            T tNewInstance = cls.newInstance();
            if (tNewInstance.fromJson(jSONObject)) {
                return cls.cast(tNewInstance);
            }
            return null;
        } catch (Exception e14) {
            Log.m41491e("Could not convert JSONObject to JSONable of type \"" + cls + "\".", e14);
            return null;
        }
    }

    public static <T extends Enum<T>> T convertNameToEnum(String str, Class<T> cls) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (T) Enum.valueOf(cls, str);
    }

    public static void dump(JSONObject jSONObject) {
        for (String str : safeToString(jSONObject, 2).split("\\r?\\n")) {
            Log.m41492v("JSON dump: " + str);
        }
    }

    public static <T extends Enum<T>> T getEnum(JSONObject jSONObject, String str, Class<T> cls) {
        if (jSONObject == null || TextUtils.isEmpty(str) || !jSONObject.has(str)) {
            return null;
        }
        return (T) convertNameToEnum(jSONObject.optString(str), cls);
    }

    public static List<Integer> getIntList(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        int length = jSONArrayOptJSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i14 = 0; i14 < length; i14++) {
            arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i14)));
        }
        return arrayList;
    }

    public static <T extends JSONable> T getJSONable(JSONObject jSONObject, String str, Class<T> cls) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return (T) convertJSONObjectToJSONable(jSONObject.optJSONObject(str), cls);
    }

    public static <T extends JSONable> List<T> getJSONableList(JSONObject jSONObject, String str, Class<T> cls) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return null;
        }
        return convertJSONArrayToJSONableList(jSONObject.optJSONArray(str), cls);
    }

    public static <T extends JSONable> Map<String, T> getJSONableStringMap(JSONObject jSONObject, String str, Class<T> cls, Map<String, T> map) throws JSONException, IllegalAccessException, InstantiationException {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            HashMap map2 = new HashMap();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                T tNewInstance = cls.newInstance();
                tNewInstance.fromJson(jSONObject2.getJSONObject(next));
                map2.put(next, tNewInstance);
            }
            return map2;
        } catch (Exception unused) {
            return map;
        }
    }

    public static String getNormalizedString(JSONObject jSONObject, String str) throws JSONException {
        return Normalizer.normalize(jSONObject.getString(str), Normalizer.Form.NFC);
    }

    public static JSONArray getOrWrapJSONArray(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject == null || !jSONObject.has(str)) {
            return null;
        }
        try {
            return jSONObject.getJSONArray(str);
        } catch (JSONException unused) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            return jSONArray;
        }
    }

    public static List<String> getStringList(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i14 = 0; i14 < length; i14++) {
            arrayList.add(jSONArrayOptJSONArray.optString(i14));
        }
        return arrayList;
    }

    public static Map<String, String> getStringMap(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return null;
        }
        List<String> stringList = getStringList(jSONObject, str);
        int size = stringList.size();
        HashMap map = new HashMap(size / 2);
        for (int i14 = 0; i14 < size; i14 += 2) {
            map.put(stringList.get(i14), stringList.get(i14 + 1));
        }
        return map;
    }

    public static String optNormalizedString(JSONObject jSONObject, String str, String str2) {
        String strOptString = jSONObject.optString(str, str2);
        if (strOptString == null) {
            return null;
        }
        return Normalizer.normalize(strOptString, Normalizer.Form.NFC);
    }

    public static void putEnum(JSONObject jSONObject, String str, Enum<?> r34) throws JSONException {
        if (jSONObject == null || TextUtils.isEmpty(str) || r34 == null) {
            return;
        }
        jSONObject.put(str, r34.name());
    }

    public static void putIntList(JSONObject jSONObject, String str, List<Integer> list) throws JSONException {
        if (jSONObject == null || TextUtils.isEmpty(str) || list == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().intValue());
        }
        jSONObject.putOpt(str, jSONArray);
    }

    public static void putJSONable(JSONObject jSONObject, String str, JSONable jSONable) throws JSONException {
        if (jSONObject == null || TextUtils.isEmpty(str) || jSONable == null) {
            return;
        }
        jSONObject.putOpt(str, jSONable.toJson());
    }

    public static void putJSONableStringMap(JSONObject jSONObject, String str, Map<String, ? extends JSONable> map) throws JSONException {
        if (map != null) {
            JSONObject jSONObject2 = new JSONObject();
            for (String str2 : map.keySet()) {
                jSONObject2.putOpt(str2, map.get(str2).toJson());
            }
            jSONObject.putOpt(str, jSONObject2);
        }
    }

    public static void putStringList(JSONObject jSONObject, String str, Collection<String> collection) throws JSONException {
        if (jSONObject == null || TextUtils.isEmpty(str) || collection == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.putOpt(str, jSONArray);
    }

    public static void putStringMap(JSONObject jSONObject, String str, Map<String, String> map) throws JSONException {
        if (jSONObject == null || TextUtils.isEmpty(str) || map == null || map.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(map.size() * 2);
        for (String str2 : map.keySet()) {
            arrayList.add(str2);
            arrayList.add(map.get(str2));
        }
        putStringList(jSONObject, str, arrayList);
    }

    public static String safeToString(JSONObject jSONObject, int i14) {
        try {
            return jSONObject.toString(i14);
        } catch (JSONException unused) {
            return jSONObject.toString();
        }
    }

    public static String toString(JSONable jSONable) {
        return toString(jSONable, 0);
    }

    public static String toString(JSONable jSONable, int i14) {
        JSONObject json = jSONable.toJson();
        if (json == null) {
            return null;
        }
        try {
            return json.toString(i14);
        } catch (JSONException e14) {
            return e14.toString();
        }
    }

    public static <T extends Enum<T>> T getEnum(JSONArray jSONArray, int i14, Class<T> cls) {
        if (jSONArray == null || i14 < 0 || i14 >= jSONArray.length()) {
            return null;
        }
        return (T) convertNameToEnum(jSONArray.optString(i14), cls);
    }

    public static void putEnum(JSONArray jSONArray, Enum<?> r14) {
        if (jSONArray == null || r14 == null) {
            return;
        }
        jSONArray.put(r14.name());
    }

    public static void putJSONable(JSONArray jSONArray, JSONable jSONable) throws JSONException {
        if (jSONArray == null || jSONable == null) {
            return;
        }
        jSONArray.put(jSONable.toJson());
    }

    public static <T extends JSONable> T getJSONable(JSONArray jSONArray, int i14, Class<T> cls) {
        if (jSONArray != null) {
            return (T) convertJSONObjectToJSONable(jSONArray.optJSONObject(i14), cls);
        }
        return null;
    }

    public static <T extends JSONable> List<T> getJSONableList(JSONArray jSONArray, int i14, Class<T> cls) {
        if (jSONArray != null) {
            return convertJSONArrayToJSONableList(jSONArray.optJSONArray(i14), cls);
        }
        return null;
    }

    public static <T extends JSONable> T getJSONable(String str, Class<T> cls) {
        try {
            return (T) convertJSONObjectToJSONable(new JSONObject(str), cls);
        } catch (JSONException e14) {
            Log.m41491e("Could not convert string to JSONable of type \"" + cls + "\".", e14);
            return null;
        }
    }
}

package com.salesforce.marketingcloud.internal;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.C20144g;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SourceDebugExtension
/* renamed from: com.salesforce.marketingcloud.internal.m */
/* loaded from: classes11.dex */
public final class C20164m {

    /* renamed from: a */
    @NotNull
    private static final String f68791a = C20144g.m57918a("GeneralUtils");

    /* renamed from: b */
    @NotNull
    private static final String f68792b = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";

    /* renamed from: c */
    @NotNull
    private static final TimeZone f68793c;

    /* renamed from: d */
    @NotNull
    private static final Charset f68794d;

    /* renamed from: com.salesforce.marketingcloud.internal.m$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68795a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.f68795a = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Unable to parse " + this.f68795a + " as a Date.";
        }
    }

    static {
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        Intrinsics.checkNotNullExpressionValue(timeZone, "getTimeZone(...)");
        f68793c = timeZone;
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        f68794d = charsetForName;
    }

    /* renamed from: a */
    public static final Date m58127a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f68792b, Locale.US);
            simpleDateFormat.setTimeZone(f68793c);
            return simpleDateFormat.parse(str);
        } catch (ParseException e14) {
            C20144g.f68663a.m57944b(f68791a, e14, new a(str));
            return null;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Map<String, String> m58134b(@NotNull JSONArray jSONArray) throws JSONException {
        Object string;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        IntRange intRangeM123966D = C41123b.m123966D(0, jSONArray.length());
        ArrayList<JSONObject> arrayList = new ArrayList(C41064g.m123540y(intRangeM123966D, 10));
        Iterator<Integer> it = intRangeM123966D.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            KClass kClassM123839c = Reflection.m123839c(JSONObject.class);
            if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(JSONObject.class))) {
                jSONObject = jSONArray.getJSONObject(iNextInt);
                if (jSONObject == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
            } else {
                if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Integer.TYPE))) {
                    string = Integer.valueOf(jSONArray.getInt(iNextInt));
                } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Double.TYPE))) {
                    string = Double.valueOf(jSONArray.getDouble(iNextInt));
                } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Long.TYPE))) {
                    string = Long.valueOf(jSONArray.getLong(iNextInt));
                } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Boolean.TYPE))) {
                    string = Boolean.valueOf(jSONArray.getBoolean(iNextInt));
                } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(String.class))) {
                    string = jSONArray.getString(iNextInt);
                    if (string == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                } else {
                    string = jSONArray.get(iNextInt);
                    if (string == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                }
                jSONObject = (JSONObject) string;
            }
            arrayList.add(jSONObject);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(arrayList, 10)), 16));
        for (JSONObject jSONObject2 : arrayList) {
            Pair pairM122991a = TuplesKt.m122991a(jSONObject2.optString(Element.JSON_PROPERTY_KEY), jSONObject2.optString("value"));
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: a */
    public static final String m58126a(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f68792b, Locale.US);
        simpleDateFormat.setTimeZone(f68793c);
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    /* renamed from: b */
    public static final Charset m58133b() {
        return f68794d;
    }

    @NotNull
    /* renamed from: a */
    public static final JSONArray m58130a(@NotNull Map<String, String> map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "<this>");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Element.JSON_PROPERTY_KEY, key);
            jSONObject.put("value", value);
            arrayList.add(jSONObject);
        }
        return new JSONArray((Collection) arrayList);
    }

    /* renamed from: b */
    public static final boolean m58135b(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        boolean z14 = false;
        int i14 = 0;
        while (true) {
            if (i14 >= charSequence.length()) {
                z14 = true;
                break;
            }
            char cCharAt = charSequence.charAt(i14);
            if (!Character.isWhitespace(cCharAt) && cCharAt != 160 && cCharAt != 8199 && cCharAt != 8239) {
                break;
            }
            i14++;
        }
        return !z14;
    }

    /* renamed from: a */
    public static final /* synthetic */ <T> List<T> m58128a(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        IntRange intRangeM123966D = C41123b.m123966D(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(C41064g.m123540y(intRangeM123966D, 10));
        Iterator<Integer> it = intRangeM123966D.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            Intrinsics.m123818m(4, "T");
            KClass kClassM123839c = Reflection.m123839c(Object.class);
            Object jSONObject = Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(JSONObject.class)) ? jSONArray.getJSONObject(iNextInt) : Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Integer.TYPE)) ? Integer.valueOf(jSONArray.getInt(iNextInt)) : Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Double.TYPE)) ? Double.valueOf(jSONArray.getDouble(iNextInt)) : Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Long.TYPE)) ? Long.valueOf(jSONArray.getLong(iNextInt)) : Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Boolean.TYPE)) ? Boolean.valueOf(jSONArray.getBoolean(iNextInt)) : Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(String.class)) ? jSONArray.getString(iNextInt) : jSONArray.get(iNextInt);
            Intrinsics.m123818m(1, "T");
            arrayList.add(jSONObject);
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final String m58132b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            return null;
        }
        return str;
    }

    /* renamed from: a */
    public static final boolean m58131a(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        for (int i14 = 0; i14 < charSequence.length(); i14++) {
            char cCharAt = charSequence.charAt(i14);
            if (!Character.isWhitespace(cCharAt) && cCharAt != 160 && cCharAt != 8199 && cCharAt != 8239) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static final /* synthetic */ <T extends Enum<T>> T m58124a(JSONObject jSONObject, String name) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        String string = jSONObject.getString(name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Intrinsics.m123818m(5, "T");
        return (T) Enum.valueOf(null, string);
    }

    @NotNull
    /* renamed from: a */
    public static final TimeZone m58129a() {
        return f68793c;
    }

    /* renamed from: a */
    public static final /* synthetic */ <T extends Enum<T>> T m58125a(JSONObject jSONObject, String name, T t14) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(t14, "default");
        String strOptString = jSONObject.optString(name);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strM58132b = m58132b(strOptString);
        if (strM58132b == null) {
            return t14;
        }
        Intrinsics.m123818m(5, "T");
        return (T) Enum.valueOf(null, strM58132b);
    }
}

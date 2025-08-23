package com.salesforce.marketingcloud.extensions;

import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MCKeep;
import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.config.C20117b;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001a\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b*\u00020\u0007H\u0007\u001a\u0018\u0010\f\u001a\u00020\u0007*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\nH\u0007¨\u0006\r"}, m122960d2 = {"Lorg/json/JSONObject;", "", "name", "getStringOrNull", "", "getIntOrNull", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Integer;", "Lorg/json/JSONArray;", "", "toMap", "", "Lcom/salesforce/marketingcloud/config/b;", "toJSONArray", "sdk_release"}, m122961k = 2, m122962mv = {1, 9, 0})
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class PushExtensionsKt {

    /* renamed from: com.salesforce.marketingcloud.extensions.PushExtensionsKt$a */
    public static final class C20141a extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final C20141a f68662a = new C20141a();

        public C20141a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Could not add event to active events map.";
        }
    }

    @MCKeep
    public static final Integer getIntOrNull(@NotNull JSONObject jSONObject, String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str == null) {
            return null;
        }
        try {
            return Integer.valueOf(jSONObject.getInt(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    @MCKeep
    public static final String getStringOrNull(@NotNull JSONObject jSONObject, String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str == null) {
            return null;
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    @MCKeep
    @NotNull
    public static final JSONArray toJSONArray(@NotNull Map<String, C20117b> map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "<this>");
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<String, C20117b> entry : map.entrySet()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C20116a.f68531i, entry.getKey());
            String strM57821f = entry.getValue().m57821f();
            if (strM57821f != null) {
                jSONObject.put("path", strM57821f);
            }
            jSONObject.put(C20116a.f68533k, entry.getValue().m57820e());
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    @MCKeep
    @NotNull
    public static final Map<String, String> toMap(@NotNull JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONArray.length() != 0) {
            int length = jSONArray.length();
            for (int i14 = 0; i14 < length; i14++) {
                try {
                    Object obj = jSONArray.get(i14);
                    Intrinsics.m123813h(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jSONObject = (JSONObject) obj;
                    String stringOrNull = getStringOrNull(jSONObject, "eventName");
                    if (stringOrNull != null) {
                        String lowerCase = stringOrNull.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        linkedHashMap.put(lowerCase, getStringOrNull(jSONObject, C20116a.f68527e));
                    }
                } catch (Exception e14) {
                    C20144g.f68663a.m57947e("~!toMap", e14, C20141a.f68662a);
                }
            }
        }
        return linkedHashMap;
    }
}

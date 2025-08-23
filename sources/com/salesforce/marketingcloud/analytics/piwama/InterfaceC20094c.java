package com.salesforce.marketingcloud.analytics.piwama;

import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.internal.C20164m;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.analytics.piwama.c */
/* loaded from: classes11.dex */
public interface InterfaceC20094c {
    @NotNull
    /* renamed from: a */
    String mo57674a();

    /* renamed from: a */
    default void m57680a(@NotNull JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        jSONObject.put("analyticType", mo57675b());
        jSONObject.put("api_endpoint", mo57677d());
        if (mo57674a().length() > 0) {
            jSONObject.put(Key.EVENT_NAME, mo57674a());
        }
        jSONObject.put("timestamp", C20164m.m58126a(mo57678e()));
    }

    /* renamed from: b */
    int mo57675b();

    @NotNull
    /* renamed from: c */
    JSONObject mo57676c();

    @NotNull
    /* renamed from: d */
    String mo57677d();

    @NotNull
    /* renamed from: e */
    Date mo57678e();

    @NotNull
    /* renamed from: a */
    default String m57679a(@NotNull String str, @NotNull String fieldName, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        String string = StringsKt.m130352t1(str).toString();
        int length = string.length();
        if (length != 0) {
            if (length <= 1024) {
                return string;
            }
            String strSubstring = string.substring(0, 1024);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return StringsKt.m130352t1(strSubstring).toString();
        }
        throw new IllegalArgumentException("PiEvent must contain a " + fieldName + TypeaheadConstants.DOT_VALUE);
    }
}

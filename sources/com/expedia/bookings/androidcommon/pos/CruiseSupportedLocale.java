package com.expedia.bookings.androidcommon.pos;

import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CruiseSupportedLocale.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/pos/CruiseSupportedLocale;", "", "data", "Lorg/json/JSONObject;", "<init>", "(Lorg/json/JSONObject;)V", "getData", "()Lorg/json/JSONObject;", "has", "", C20314k.a.f69542n, "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CruiseSupportedLocale {
    public static final int $stable = 8;
    private final JSONObject data;

    public CruiseSupportedLocale(JSONObject jSONObject) {
        this.data = jSONObject;
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final boolean has(@NotNull String locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        try {
            JSONObject jSONObject = this.data;
            if (BoolExtensionsKt.orFalse(jSONObject != null ? Boolean.valueOf(jSONObject.has(locale)) : null)) {
                JSONObject jSONObject2 = this.data;
                if (BoolExtensionsKt.orFalse(jSONObject2 != null ? Boolean.valueOf(jSONObject2.getBoolean(locale)) : null)) {
                    return true;
                }
            }
        } catch (JSONException unused) {
        }
        return false;
    }
}

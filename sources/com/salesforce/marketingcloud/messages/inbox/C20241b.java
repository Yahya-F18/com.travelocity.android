package com.salesforce.marketingcloud.messages.inbox;

import com.salesforce.marketingcloud.internal.C20164m;
import com.salesforce.marketingcloud.messages.inbox.InboxMessage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.messages.inbox.b */
/* loaded from: classes11.dex */
public final class C20241b {
    /* renamed from: a */
    public static final InboxMessage.Media m58525a(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        String strOptString = jSONObject.optString("androidUrl");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strM58132b = C20164m.m58132b(strOptString);
        String strOptString2 = jSONObject.optString("alt");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strM58132b2 = C20164m.m58132b(strOptString2);
        if (strM58132b == null && strM58132b2 == null) {
            return null;
        }
        if (strM58132b == null) {
            strM58132b = "";
        }
        return new InboxMessage.Media(strM58132b, strM58132b2);
    }

    @NotNull
    /* renamed from: a */
    public static final JSONObject m58526a(@NotNull InboxMessage.Media media) throws JSONException {
        Intrinsics.checkNotNullParameter(media, "<this>");
        JSONObject jSONObject = new JSONObject();
        if (media.getUrl() != null) {
            jSONObject.put("androidUrl", media.getUrl());
        }
        if (media.getAltText() != null) {
            jSONObject.put("alt", media.getAltText());
        }
        return jSONObject;
    }
}

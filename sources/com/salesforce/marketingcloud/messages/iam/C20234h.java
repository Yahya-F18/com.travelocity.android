package com.salesforce.marketingcloud.messages.iam;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.internal.C20164m;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@SourceDebugExtension
/* renamed from: com.salesforce.marketingcloud.messages.iam.h */
/* loaded from: classes11.dex */
public final class C20234h {
    /* JADX WARN: Removed duplicated region for block: B:64:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a1 A[SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.salesforce.marketingcloud.messages.iam.InAppMessage.Button> m58477a(@org.jetbrains.annotations.NotNull org.json.JSONArray r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.messages.iam.C20234h.m58477a(org.json.JSONArray):java.util.List");
    }

    @NotNull
    /* renamed from: b */
    public static final InAppMessage.Media m58478b(@NotNull JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        String string = jSONObject.getString("url");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        InAppMessage.Media.ImageSize imageSizeValueOf = InAppMessage.Media.ImageSize.e2e;
        String strOptString = jSONObject.optString("size");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strM58132b = C20164m.m58132b(strOptString);
        if (strM58132b != null) {
            imageSizeValueOf = InAppMessage.Media.ImageSize.valueOf(strM58132b);
        }
        InAppMessage.Media.ImageSize imageSize = imageSizeValueOf;
        String strOptString2 = jSONObject.optString("altText");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strM58132b2 = C20164m.m58132b(strOptString2);
        InAppMessage.Size sizeValueOf = InAppMessage.Size.f69098s;
        String strOptString3 = jSONObject.optString(OTUXParamsKeys.OT_UX_BORDER_WIDTH);
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strM58132b3 = C20164m.m58132b(strOptString3);
        InAppMessage.Size sizeValueOf2 = strM58132b3 != null ? InAppMessage.Size.valueOf(strM58132b3) : sizeValueOf;
        String strOptString4 = jSONObject.optString(OTUXParamsKeys.OT_UX_BORDER_COLOR);
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String strM58132b4 = C20164m.m58132b(strOptString4);
        String strOptString5 = jSONObject.optString("cornerRadius");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        String strM58132b5 = C20164m.m58132b(strOptString5);
        if (strM58132b5 != null) {
            sizeValueOf = InAppMessage.Size.valueOf(strM58132b5);
        }
        return new InAppMessage.Media(string, imageSize, strM58132b2, sizeValueOf2, strM58132b4, sizeValueOf);
    }

    @NotNull
    /* renamed from: c */
    public static final InAppMessage.TextField m58479c(@NotNull JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        String string = jSONObject.getString(TextNodeElement.JSON_PROPERTY_TEXT);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        InAppMessage.Size sizeValueOf = InAppMessage.Size.f69098s;
        String strOptString = jSONObject.optString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strM58132b = C20164m.m58132b(strOptString);
        if (strM58132b != null) {
            sizeValueOf = InAppMessage.Size.valueOf(strM58132b);
        }
        String strOptString2 = jSONObject.optString("fontColor");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strM58132b2 = C20164m.m58132b(strOptString2);
        InAppMessage.Alignment alignmentValueOf = InAppMessage.Alignment.center;
        String strOptString3 = jSONObject.optString("alignment");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strM58132b3 = C20164m.m58132b(strOptString3);
        if (strM58132b3 != null) {
            alignmentValueOf = InAppMessage.Alignment.valueOf(strM58132b3);
        }
        return new InAppMessage.TextField(string, sizeValueOf, strM58132b2, alignmentValueOf);
    }

    @NotNull
    /* renamed from: a */
    public static final InAppMessage.CloseButton m58476a(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        InAppMessage.Alignment alignmentValueOf = InAppMessage.Alignment.end;
        String strOptString = jSONObject.optString("alignment");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strM58132b = C20164m.m58132b(strOptString);
        if (strM58132b != null) {
            alignmentValueOf = InAppMessage.Alignment.valueOf(strM58132b);
        }
        return new InAppMessage.CloseButton(alignmentValueOf);
    }
}

package com.expedia.cars.utils;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: StringExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0001\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0001\u001a'\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001¢\u0006\u0002\u0010\u0007\u001a\f\u0010\b\u001a\u00020\t*\u0004\u0018\u00010\u0001\u001a\u0014\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001¨\u0006\f"}, m122960d2 = {"encode", "", "decode", "getOrNull", "removeFieldFromJsonString", "args", "", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "isDetailUrl", "", "parseQueryParamFromNonValidURL", "queryParam", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class StringExtensionsKt {
    @NotNull
    public static final String decode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strDecode = Uri.decode(str);
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        return strDecode;
    }

    @NotNull
    public static final String encode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strEncode = Uri.encode(str);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }

    public static final String getOrNull(String str) {
        if (str == null || StringsKt.m130339n0(str)) {
            return null;
        }
        return str;
    }

    public static final boolean isDetailUrl(String str) {
        return (str == null || StringsKt.m130339n0(str) || !StringsKt.m130297S(str, CarConstants.CARS_PDP_URL_PATH, true)) ? false : true;
    }

    public static final String parseQueryParamFromNonValidURL(@NotNull String str, @NotNull String queryParam) {
        MatchGroupCollection groups;
        MatchGroup matchGroup;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(queryParam, "queryParam");
        try {
            MatchResult matchResultM130247d = Regex.m130247d(new Regex(queryParam + "=([^&]+)"), str, 0, 2, null);
            if (matchResultM130247d != null && (groups = matchResultM130247d.getGroups()) != null && (matchGroup = groups.get(1)) != null) {
                return matchGroup.getValue();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static final String removeFieldFromJsonString(String str, @NotNull String... args) {
        Object objM122974b;
        Intrinsics.checkNotNullParameter(args, "args");
        if (str == null || StringsKt.m130339n0(str)) {
            return str;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(str);
            for (String str2 : args) {
                jSONObject.remove(str2);
            }
            objM122974b = Result.m122974b(jSONObject.toString());
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (Result.m122979g(objM122974b)) {
            objM122974b = null;
        }
        return (String) objM122974b;
    }
}

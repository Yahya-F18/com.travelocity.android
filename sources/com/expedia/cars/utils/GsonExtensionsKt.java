package com.expedia.cars.utils;

import android.net.Uri;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import tp3.C73923a;

/* compiled from: GsonExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001a\u0010\u0000\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\u0086\b¢\u0006\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0001*\u0002H\u0001¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"toDataClass", "T", "", "(Ljava/lang/String;)Ljava/lang/Object;", "toJsonString", "(Ljava/lang/Object;)Ljava/lang/String;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GsonExtensionsKt {
    public static final /* synthetic */ <T> T toDataClass(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        C19428f c19428fM53937e = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
        Intrinsics.checkNotNullExpressionValue(c19428fM53937e, "registerTypeAdapter(...)");
        C19427e c19427eM53935c = c19428fM53937e.m53935c();
        Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
        Intrinsics.m123817l();
        return (T) c19427eM53935c.m53907m(str, new C73923a<T>() { // from class: com.expedia.cars.utils.GsonExtensionsKt.toDataClass.1
        }.getType());
    }

    @NotNull
    public static final <T> String toJsonString(T t14) {
        C19428f c19428fM53937e = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
        Intrinsics.checkNotNullExpressionValue(c19428fM53937e, "registerTypeAdapter(...)");
        C19427e c19427eM53935c = c19428fM53937e.m53935c();
        Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
        String strM53917x = c19427eM53935c.m53917x(t14);
        Intrinsics.checkNotNullExpressionValue(strM53917x, "toJson(...)");
        return strM53917x;
    }
}

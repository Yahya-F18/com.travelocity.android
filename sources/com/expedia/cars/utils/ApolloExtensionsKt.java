package com.expedia.cars.utils;

import java.io.IOException;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46466c0;
import ma.C46469e;
import ma.C46504v0;
import ma.InterfaceC46502u0;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import qa.C62141c;

/* compiled from: ApolloExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0007\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\t\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lma/u0$a;", "D", "Lma/u0;", "", "parseRequest", "(Lma/u0;)Ljava/lang/String;", "Lma/e;", "parseResponse", "(Lma/e;)Ljava/lang/String;", "parseTraceId", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ApolloExtensionsKt {
    @NotNull
    public static final <D extends InterfaceC46502u0.a> String parseRequest(@NotNull InterfaceC46502u0<D> interfaceC46502u0) throws IOException {
        Intrinsics.checkNotNullParameter(interfaceC46502u0, "<this>");
        Buffer buffer = new Buffer();
        C46504v0.m146503a(interfaceC46502u0, new C62141c(buffer, null), C46466c0.f186428i);
        String strRemoveFieldFromJsonString = StringExtensionsKt.removeFieldFromJsonString(buffer.readUtf8(), "query");
        return strRemoveFieldFromJsonString == null ? "" : strRemoveFieldFromJsonString;
    }

    @NotNull
    public static final <D extends InterfaceC46502u0.a> String parseResponse(@NotNull C46469e<D> c46469e) throws Throwable {
        Intrinsics.checkNotNullParameter(c46469e, "<this>");
        D d14 = c46469e.data;
        String utf8 = null;
        if (d14 != null) {
            Buffer buffer = new Buffer();
            C46504v0.m146506d(c46469e.operation, new C62141c(buffer, null), d14, null, 4, null);
            utf8 = buffer.readUtf8();
        }
        return utf8 == null ? "" : utf8;
    }

    @NotNull
    public static final <D extends InterfaceC46502u0.a> String parseTraceId(@NotNull C46469e<D> c46469e) {
        Intrinsics.checkNotNullParameter(c46469e, "<this>");
        Object obj = c46469e.extensions.get(Extensions.KEY_TRACE);
        HashMap map = obj instanceof HashMap ? (HashMap) obj : null;
        Object orDefault = map != null ? map.getOrDefault(Extensions.KEY_TRACE_ID, "") : null;
        String str = orDefault instanceof String ? (String) orDefault : null;
        return str == null ? "" : str;
    }
}

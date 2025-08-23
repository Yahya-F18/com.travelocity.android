package com.expedia.trips.legacy;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import rw3.C66271q2;
import rw3.C66302x2;
import sw3.AbstractC70099b;

/* compiled from: LegacyTripsTemplateExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\u0003\")\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"segments", "", "", "", "getSegments", "(Ljava/util/Map;)Ljava/util/List;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LegacyTripsTemplateExtensionsKt {
    @NotNull
    public static final List<String> getSegments(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        String str = map.get("segments");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        if (str == null) {
            str = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        companion.getSerializersModule();
        return ArraysKt___ArraysKt.m123250c1((Object[]) companion.mo175548b(new C66271q2(Reflection.m123839c(String.class), C66302x2.f265857a), str));
    }
}

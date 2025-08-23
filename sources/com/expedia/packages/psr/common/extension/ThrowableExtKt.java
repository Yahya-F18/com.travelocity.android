package com.expedia.packages.psr.common.extension;

import au3.C5427b;
import com.expedia.bookings.utils.RetrofitUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThrowableExt.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"ifNoConnectivity", "", "", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ThrowableExtKt {
    public static final boolean ifNoConnectivity(@NotNull Throwable th4) {
        Intrinsics.checkNotNullParameter(th4, "<this>");
        if (RetrofitUtils.isNetworkError(th4)) {
            return true;
        }
        List<Throwable> listM25157b = C5427b.m25157b(th4);
        if ((listM25157b instanceof Collection) && listM25157b.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM25157b.iterator();
        while (it.hasNext()) {
            if (RetrofitUtils.isNetworkError((Throwable) it.next())) {
                return true;
            }
        }
        return false;
    }
}

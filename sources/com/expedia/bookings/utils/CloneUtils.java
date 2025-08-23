package com.expedia.bookings.utils;

import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CloneUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0002H\u0005\"\u0006\b\u0000\u0010\u0005\u0018\u00012\u0006\u0010\u0006\u001a\u0002H\u0005H\u0086\b¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/utils/CloneUtils;", "", "<init>", "()V", "deepCloneObject", "T", "instance", "(Ljava/lang/Object;)Ljava/lang/Object;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CloneUtils {
    public static final int $stable = 0;

    @NotNull
    public static final CloneUtils INSTANCE = new CloneUtils();

    private CloneUtils() {
    }

    public final /* synthetic */ <T> T deepCloneObject(T instance) {
        String strM53917x = new C19427e().m53917x(instance);
        C19427e c19427e = new C19427e();
        Intrinsics.m123818m(4, "T");
        return (T) c19427e.m53906l(strM53917x, Object.class);
    }
}

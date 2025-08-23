package com.expedia.bookings.androidcommon.ads;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: AdvertisingIdInitHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R0\u0010\t\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\u0005\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdInitHelper;", "", "<init>", "()V", "", "setInitialized", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "isInitialized", "Lvt3/b;", "()Lvt3/b;", "(Lvt3/b;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AdvertisingIdInitHelper {
    public static final int $stable = 8;

    @NotNull
    private C78332b<Boolean> isInitialized;

    public AdvertisingIdInitHelper() {
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.isInitialized = c78332bM246056c;
    }

    @NotNull
    public final C78332b<Boolean> isInitialized() {
        return this.isInitialized;
    }

    public final void setInitialized(@NotNull C78332b<Boolean> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.isInitialized = c78332b;
    }

    public final void setInitialized() {
        this.isInitialized.onNext(Boolean.TRUE);
    }
}

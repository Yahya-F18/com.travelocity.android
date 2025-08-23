package com.expedia.bookings.androidcommon.dagger;

import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import vs3.C78305b;
import ws3.AbstractC80857y;

/* compiled from: SchedulersModule.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/dagger/SchedulersModule;", "", "<init>", "()V", "Lws3/y;", "provideMainScheduler", "()Lws3/y;", "provideIoScheduler", "provideSingleScheduler", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SchedulersModule {
    public static final int $stable = 0;

    @NotNull
    public static final SchedulersModule INSTANCE = new SchedulersModule();

    private SchedulersModule() {
    }

    @RxScheduler(RxSchedulers.f48984IO)
    @NotNull
    public final AbstractC80857y provideIoScheduler() {
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return abstractC80857yM239500d;
    }

    @RxScheduler(RxSchedulers.MAIN)
    @NotNull
    public final AbstractC80857y provideMainScheduler() {
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        return abstractC80857yM245982b;
    }

    @RxScheduler(RxSchedulers.SINGLE)
    @NotNull
    public final AbstractC80857y provideSingleScheduler() {
        AbstractC80857y abstractC80857yM239501e = C76443a.m239501e();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239501e, "single(...)");
        return abstractC80857yM239501e;
    }
}

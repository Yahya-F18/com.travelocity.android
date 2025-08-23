package com.expedia.bookings.launch.p080vm;

import com.expedia.bookings.launch.displaylogic.DiscoverTabAnimationStateHolder;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchDiscoverTabViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/launch/vm/LaunchDiscoverTabViewModel;", "Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "tabText", "", "tabIcon", "", "animationStateHolder", "Lcom/expedia/bookings/launch/displaylogic/DiscoverTabAnimationStateHolder;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "<init>", "(Ljava/lang/String;ILcom/expedia/bookings/launch/displaylogic/DiscoverTabAnimationStateHolder;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "getAnimationStateHolder", "()Lcom/expedia/bookings/launch/displaylogic/DiscoverTabAnimationStateHolder;", "getSystemEventLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logAnimationFailedTelemetry", "", "throwable", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchDiscoverTabViewModel extends LaunchTabViewModel {
    public static final int $stable = 8;

    @NotNull
    private final DiscoverTabAnimationStateHolder animationStateHolder;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchDiscoverTabViewModel(@NotNull String tabText, int i14, @NotNull DiscoverTabAnimationStateHolder animationStateHolder, @NotNull SystemEventLogger systemEventLogger) {
        super(tabText, i14);
        Intrinsics.checkNotNullParameter(tabText, "tabText");
        Intrinsics.checkNotNullParameter(animationStateHolder, "animationStateHolder");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.animationStateHolder = animationStateHolder;
        this.systemEventLogger = systemEventLogger;
    }

    @NotNull
    public final DiscoverTabAnimationStateHolder getAnimationStateHolder() {
        return this.animationStateHolder;
    }

    @NotNull
    public final SystemEventLogger getSystemEventLogger() {
        return this.systemEventLogger;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logAnimationFailedTelemetry(java.lang.Throwable r5) {
        /*
            r4 = this;
            com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger r4 = r4.systemEventLogger
            com.expedia.bookings.launch.vm.LaunchDiscoverTabViewModel$logAnimationFailedTelemetry$1 r0 = new com.expedia.bookings.launch.vm.LaunchDiscoverTabViewModel$logAnimationFailedTelemetry$1
            r0.<init>()
            if (r5 == 0) goto L2b
            java.lang.String r1 = r5.getMessage()
            if (r1 != 0) goto L11
            java.lang.String r1 = ""
        L11:
            java.lang.String r2 = "message"
            kotlin.Pair r1 = kotlin.TuplesKt.m122991a(r2, r1)
            java.lang.String r2 = "stackTrace"
            java.lang.String r3 = au3.C5427b.m25158c(r5)
            kotlin.Pair r2 = kotlin.TuplesKt.m122991a(r2, r3)
            kotlin.Pair[] r1 = new kotlin.Pair[]{r1, r2}
            java.util.Map r1 = kotlin.collections.C41077t.m123594n(r1)
            if (r1 != 0) goto L2f
        L2b:
            java.util.Map r1 = kotlin.collections.C41077t.m123590j()
        L2f:
            r4.log(r0, r1, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.p080vm.LaunchDiscoverTabViewModel.logAnimationFailedTelemetry(java.lang.Throwable):void");
    }
}

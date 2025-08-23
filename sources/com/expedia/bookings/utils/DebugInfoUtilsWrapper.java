package com.expedia.bookings.utils;

import android.content.Context;
import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DebugInfoUtilsWrapper.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00060\tj\u0002`\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/utils/DebugInfoUtilsWrapper;", "", "firebaseTokenKeeper", "Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "duaIdProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "<init>", "(Lcom/expedia/bookings/notification/FirebaseTokenKeeper;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;)V", "generateEmailBody", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DebugInfoUtilsWrapper {
    public static final int $stable = 8;

    @NotNull
    private final DeviceUserAgentIdProvider duaIdProvider;

    @NotNull
    private final FirebaseTokenKeeper firebaseTokenKeeper;

    public DebugInfoUtilsWrapper(@NotNull FirebaseTokenKeeper firebaseTokenKeeper, @NotNull DeviceUserAgentIdProvider duaIdProvider) {
        Intrinsics.checkNotNullParameter(firebaseTokenKeeper, "firebaseTokenKeeper");
        Intrinsics.checkNotNullParameter(duaIdProvider, "duaIdProvider");
        this.firebaseTokenKeeper = firebaseTokenKeeper;
        this.duaIdProvider = duaIdProvider;
    }

    @NotNull
    public final StringBuilder generateEmailBody(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sbGenerateEmailBody = DebugInfoUtils.generateEmailBody(context, this.firebaseTokenKeeper.getTokenValue(), this.duaIdProvider.getGuid());
        Intrinsics.checkNotNullExpressionValue(sbGenerateEmailBody, "generateEmailBody(...)");
        return sbGenerateEmailBody;
    }
}

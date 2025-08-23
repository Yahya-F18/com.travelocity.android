package com.expedia.bookings.utils;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.utils.SocialUtils;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.net.URISyntaxException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialUtilsWrapper.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\n\u0010\u000b\u001a\u00060\fj\u0002`\rJ&\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\t¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/utils/SocialUtilsWrapper;", "", "<init>", "()V", "getEmailIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", UrlParamsAndKeys.destinationKey, "", "subject", "generateEmailBody", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "email", "", "body", "", "openApp", "url", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SocialUtilsWrapper {
    public static final int $stable = 0;

    public final void email(@NotNull Context context, @NotNull String to4, @NotNull String subject, @NotNull CharSequence body) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(to4, "to");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(body, "body");
        SocialUtils.email(context, to4, subject, body);
    }

    @NotNull
    public final Intent getEmailIntent(@NotNull Context context, @NotNull String to4, @NotNull String subject, @NotNull StringBuilder generateEmailBody) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(to4, "to");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(generateEmailBody, "generateEmailBody");
        Intent emailIntent = SocialUtils.getEmailIntent(context, to4, subject, generateEmailBody);
        Intrinsics.checkNotNullExpressionValue(emailIntent, "getEmailIntent(...)");
        return emailIntent;
    }

    public final void openApp(@NotNull Context context, @NotNull String url) throws URISyntaxException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        SocialUtils.openApp(context, url);
    }
}

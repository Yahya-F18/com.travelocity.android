package com.expedia.bookings.marketing.salesforce;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.engagement.google.GoogleEngageRepository;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SalesforceContentIntentBuilder.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/marketing/salesforce/SalesforceContentIntentBuilder;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "getNotificationPendingIntent", "Landroid/app/PendingIntent;", "context", "Landroid/content/Context;", "url", "", "data", "", "requestCode", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SalesforceContentIntentBuilder {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public SalesforceContentIntentBuilder(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    public static /* synthetic */ PendingIntent getNotificationPendingIntent$default(SalesforceContentIntentBuilder salesforceContentIntentBuilder, Context context, String str, Map map, int i14, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            i14 = 0;
        }
        return salesforceContentIntentBuilder.getNotificationPendingIntent(context, str, map, i14);
    }

    @NotNull
    public final PendingIntent getNotificationPendingIntent(@NotNull Context context, String url, Map<String, String> data, int requestCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (url == null || StringsKt.m130339n0(url)) {
            url = this.stringSource.fetchWithPhrase(C9869R.string.deeplink_all_brand_home_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a(GoogleEngageRepository.BRAND_SCHEME, "tvly")));
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        if (data != null) {
            intent.putExtras(SalesforceContentIntentBuilderKt.toBundle(data));
        }
        intent.putExtra("from_notification", true);
        PendingIntent activity = PendingIntent.getActivity(context, requestCode, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }
}

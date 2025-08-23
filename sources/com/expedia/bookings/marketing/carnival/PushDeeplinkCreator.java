package com.expedia.bookings.marketing.carnival;

import android.net.Uri;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.engagement.google.GoogleEngageRepository;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushDeeplinkCreator.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0012\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/marketing/carnival/PushDeeplinkCreator;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "getDeeplinkToUseOnClick", "Landroid/net/Uri;", "deeplink", "", "getDeeplinkUri", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PushDeeplinkCreator {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public PushDeeplinkCreator(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    private final Uri getDeeplinkUri(String deeplink) {
        String strFetchWithPhrase = this.stringSource.fetchWithPhrase(C9869R.string.deeplink_all_brand_home_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a(GoogleEngageRepository.BRAND_SCHEME, "tvly")));
        if (deeplink == null || StringsKt.m130339n0(deeplink)) {
            deeplink = strFetchWithPhrase;
        }
        Uri uri = Uri.parse(deeplink);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    @NotNull
    public final Uri getDeeplinkToUseOnClick(String deeplink) {
        return getDeeplinkUri(deeplink);
    }
}

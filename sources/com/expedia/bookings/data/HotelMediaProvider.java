package com.expedia.bookings.data;

import android.content.Context;
import com.expedia.bookings.androidcommon.bitmaps.HotelMedia;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelMediaProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/HotelMediaProvider;", "Lcom/expedia/bookings/data/HotelMediaSource;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getBestResolutionUrlsForGivenUrl", "", "", "url", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelMediaProvider implements HotelMediaSource {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public HotelMediaProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.data.HotelMediaSource
    @NotNull
    public List<String> getBestResolutionUrlsForGivenUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        List<String> bestUrls = new HotelMedia(url).getBestUrls(C10637Ui.getScreenSize(this.context).x / 2);
        Intrinsics.checkNotNullExpressionValue(bestUrls, "getBestUrls(...)");
        return bestUrls;
    }
}

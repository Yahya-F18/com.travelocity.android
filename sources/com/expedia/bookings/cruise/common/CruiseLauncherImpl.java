package com.expedia.bookings.cruise.common;

import android.content.Context;
import android.os.Bundle;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.navigation.CruiseLauncher;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.navigation.CruiseNavUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CruiseLauncherImpl.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/cruise/common/CruiseLauncherImpl;", "Lcom/expedia/bookings/androidcommon/navigation/CruiseLauncher;", "cruiseNavUtils", "Lcom/expedia/bookings/utils/navigation/CruiseNavUtils;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "<init>", "(Lcom/expedia/bookings/utils/navigation/CruiseNavUtils;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;)V", "cruise", "", "openCruiseInWebView", "", "context", "Landroid/content/Context;", "animOptions", "Landroid/os/Bundle;", "url", "getCruiseWebURI", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CruiseLauncherImpl implements CruiseLauncher {
    public static final int $stable = 8;

    @NotNull
    private final String cruise;

    @NotNull
    private final CruiseNavUtils cruiseNavUtils;

    @NotNull
    private final IPointOfSale pointOfSale;

    public CruiseLauncherImpl(@NotNull CruiseNavUtils cruiseNavUtils, @NotNull StringSource stringSource, @NotNull IPointOfSale pointOfSale) {
        Intrinsics.checkNotNullParameter(cruiseNavUtils, "cruiseNavUtils");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        this.cruiseNavUtils = cruiseNavUtils;
        this.pointOfSale = pointOfSale;
        this.cruise = stringSource.fetch(C9869R.string.nav_cruise);
    }

    private final String getCruiseWebURI() {
        return Constants.HTTPS_PREFIX + this.pointOfSale.getUrl() + "/Cruises?mcicid=App.LS.Cruise.LinkOff";
    }

    @Override // com.expedia.bookings.androidcommon.navigation.CruiseLauncher
    public void openCruiseInWebView(@NotNull Context context, Bundle animOptions, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (url == null) {
            url = getCruiseWebURI();
        }
        this.cruiseNavUtils.startCruiseWebViewActivity(context, this.cruise, url);
    }
}

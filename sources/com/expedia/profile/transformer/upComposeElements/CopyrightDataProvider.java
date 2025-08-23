package com.expedia.profile.transformer.upComposeElements;

import android.content.pm.PackageInfo;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CopyrightDataProvider.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u0017\u001a\u00020\u0007J\u0006\u0010\u0018\u001a\u00020\u0007J\b\u0010\u0019\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\n \u0012*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0001X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/profile/transformer/upComposeElements/CopyrightDataProvider;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "copyrightTemplateId", "", "legalEntity", "", "icp", "Lcom/expedia/profile/transformer/upComposeElements/IcpInformation;", "appName", "calendar", "Ljava/util/Calendar;", "packageInfo", "Landroid/content/pm/PackageInfo;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;ILjava/lang/String;Lcom/expedia/profile/transformer/upComposeElements/IcpInformation;Ljava/lang/String;Ljava/util/Calendar;Landroid/content/pm/PackageInfo;)V", "versionName", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "versionCode", "getVersionCode$annotations", "()V", "getCopyrightString", "getVersion", "getICPInformation", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CopyrightDataProvider {
    public static final int $stable = 8;

    @NotNull
    private final String appName;

    @NotNull
    private final Calendar calendar;
    private final int copyrightTemplateId;
    private final IcpInformation icp;

    @NotNull
    private final String legalEntity;

    @NotNull
    private final PackageInfo packageInfo;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final Object versionCode;
    private final String versionName;

    public CopyrightDataProvider(@NotNull StringSource stringSource, int i14, @NotNull String legalEntity, IcpInformation icpInformation, @NotNull String appName, @NotNull Calendar calendar, @NotNull PackageInfo packageInfo) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(legalEntity, "legalEntity");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
        this.stringSource = stringSource;
        this.copyrightTemplateId = i14;
        this.legalEntity = legalEntity;
        this.icp = icpInformation;
        this.appName = appName;
        this.calendar = calendar;
        this.packageInfo = packageInfo;
        this.versionName = packageInfo.versionName;
        this.versionCode = Long.valueOf(packageInfo.getLongVersionCode());
    }

    @NotNull
    public final String getCopyrightString() {
        return this.stringSource.fetchWithPhrase(this.copyrightTemplateId, C41077t.m123594n(TuplesKt.m122991a("legal_entity", this.legalEntity), TuplesKt.m122991a("year", String.valueOf(this.calendar.get(1)))));
    }

    /* renamed from: getICPInformation, reason: from getter */
    public final IcpInformation getIcp() {
        return this.icp;
    }

    @NotNull
    public final String getVersion() {
        return this.appName + " " + this.versionName + " (" + this.versionCode + ")";
    }

    private static /* synthetic */ void getVersionCode$annotations() {
    }
}

package com.expedia.bookings.survey;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.androidcommon.cookiemanagement.util.PlatformDeviceCookieUtil;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthConstants;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.profile.settings.SettingsBaseActionHandlerImpl;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: QualtricsConfig.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/survey/QualtricsProperty;", "", Element.JSON_PROPERTY_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", PlatformDeviceCookieUtil.DUAID, "LOCALE", SettingsBaseActionHandlerImpl.LANGUAGE, SettingsBaseActionHandlerImpl.COUNTRY, "APP_ID", "OS", "APP_VERSION", "SURVEY", "VIEW", "LOB", "PAGE", "LOYALTY", "GUID", GrowthConstants.APP_SHARE_PREFIX, "USER_STATE", "ZONE_ID", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class QualtricsProperty {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ QualtricsProperty[] $VALUES;

    @NotNull
    private final String key;
    public static final QualtricsProperty DUAID = new QualtricsProperty(PlatformDeviceCookieUtil.DUAID, 0, CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID);
    public static final QualtricsProperty LOCALE = new QualtricsProperty("LOCALE", 1, C20314k.a.f69542n);
    public static final QualtricsProperty LANGUAGE = new QualtricsProperty(SettingsBaseActionHandlerImpl.LANGUAGE, 2, "language");
    public static final QualtricsProperty COUNTRY = new QualtricsProperty(SettingsBaseActionHandlerImpl.COUNTRY, 3, "country");
    public static final QualtricsProperty APP_ID = new QualtricsProperty("APP_ID", 4, "appId");

    /* renamed from: OS */
    public static final QualtricsProperty f49412OS = new QualtricsProperty("OS", 5, "os");
    public static final QualtricsProperty APP_VERSION = new QualtricsProperty("APP_VERSION", 6, Constants.APP_VERSION_COOKIE);
    public static final QualtricsProperty SURVEY = new QualtricsProperty("SURVEY", 7, "survey");
    public static final QualtricsProperty VIEW = new QualtricsProperty("VIEW", 8, "view");
    public static final QualtricsProperty LOB = new QualtricsProperty("LOB", 9, "lob");
    public static final QualtricsProperty PAGE = new QualtricsProperty("PAGE", 10, ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE);
    public static final QualtricsProperty LOYALTY = new QualtricsProperty("LOYALTY", 11, "loyalty");
    public static final QualtricsProperty GUID = new QualtricsProperty("GUID", 12, "guid");
    public static final QualtricsProperty APP = new QualtricsProperty(GrowthConstants.APP_SHARE_PREFIX, 13, "app");
    public static final QualtricsProperty USER_STATE = new QualtricsProperty("USER_STATE", 14, "userState");
    public static final QualtricsProperty ZONE_ID = new QualtricsProperty("ZONE_ID", 15, "zoneId");

    private static final /* synthetic */ QualtricsProperty[] $values() {
        return new QualtricsProperty[]{DUAID, LOCALE, LANGUAGE, COUNTRY, APP_ID, f49412OS, APP_VERSION, SURVEY, VIEW, LOB, PAGE, LOYALTY, GUID, APP, USER_STATE, ZONE_ID};
    }

    static {
        QualtricsProperty[] qualtricsPropertyArr$values = $values();
        $VALUES = qualtricsPropertyArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(qualtricsPropertyArr$values);
    }

    private QualtricsProperty(String str, int i14, String str2) {
        this.key = str2;
    }

    @NotNull
    public static EnumEntries<QualtricsProperty> getEntries() {
        return $ENTRIES;
    }

    public static QualtricsProperty valueOf(String str) {
        return (QualtricsProperty) Enum.valueOf(QualtricsProperty.class, str);
    }

    public static QualtricsProperty[] values() {
        return (QualtricsProperty[]) $VALUES.clone();
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}

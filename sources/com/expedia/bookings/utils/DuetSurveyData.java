package com.expedia.bookings.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: DuetSurveyData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB!\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/utils/DuetSurveyData;", "", "surveyId", "", "interceptId", "zoneId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSurveyId", "()Ljava/lang/String;", "getInterceptId", "getZoneId", "HomeExpedia", "HomeVrBo", "HomeHcom", "Lcom/expedia/bookings/utils/DuetSurveyData$HomeExpedia;", "Lcom/expedia/bookings/utils/DuetSurveyData$HomeHcom;", "Lcom/expedia/bookings/utils/DuetSurveyData$HomeVrBo;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class DuetSurveyData {
    public static final int $stable = 0;

    @NotNull
    private final String interceptId;

    @NotNull
    private final String surveyId;

    @NotNull
    private final String zoneId;

    /* compiled from: DuetSurveyData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/utils/DuetSurveyData$HomeExpedia;", "Lcom/expedia/bookings/utils/DuetSurveyData;", "<init>", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class HomeExpedia extends DuetSurveyData {
        public static final int $stable = 0;

        public HomeExpedia() {
            super("SV_b104btf0eoOsNg2", "SI_6G7nvCV1jwPMFAq", Constants.CARS_SRP_ZONE_ID, null);
        }
    }

    /* compiled from: DuetSurveyData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/utils/DuetSurveyData$HomeHcom;", "Lcom/expedia/bookings/utils/DuetSurveyData;", "<init>", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class HomeHcom extends DuetSurveyData {
        public static final int $stable = 0;

        public HomeHcom() {
            super("SV_cx0nRFntHS5BoXk", "SI_bNRXYVXZpydeHsi", "ZN_6tdjWLL9Zj2jzfM", null);
        }
    }

    /* compiled from: DuetSurveyData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/utils/DuetSurveyData$HomeVrBo;", "Lcom/expedia/bookings/utils/DuetSurveyData;", "<init>", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class HomeVrBo extends DuetSurveyData {
        public static final int $stable = 0;

        public HomeVrBo() {
            super("SI_8tSyUy5vFmUmXYy", "ZN_d7lfDtcG0VurK2W", "SV_9mhDMr5xzpnE8ce", null);
        }
    }

    public /* synthetic */ DuetSurveyData(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3);
    }

    @NotNull
    public final String getInterceptId() {
        return this.interceptId;
    }

    @NotNull
    public final String getSurveyId() {
        return this.surveyId;
    }

    @NotNull
    public final String getZoneId() {
        return this.zoneId;
    }

    private DuetSurveyData(String str, String str2, String str3) {
        this.surveyId = str;
        this.interceptId = str2;
        this.zoneId = str3;
    }
}

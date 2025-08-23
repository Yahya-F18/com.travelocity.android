package com.expedia.bookings.sdui.qualtrics;

import android.content.Context;
import com.expedia.bookings.data.sdui.SDUIPageInfo;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.survey.QualtricsInitializer;
import com.expedia.bookings.survey.QualtricsProperty;
import com.expedia.bookings.survey.SurveyAdapter;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import com.qualtrics.digital.Properties;
import com.qualtrics.digital.Qualtrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SurveyAdapterProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/sdui/qualtrics/SurveyAdapterProviderImpl;", "Lcom/expedia/bookings/sdui/qualtrics/SurveyAdapterProvider;", "localeProvider", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "<init>", "(Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "create", "Lcom/expedia/bookings/survey/SurveyAdapter;", "context", "Landroid/content/Context;", "surveyInputData", "Lcom/expedia/bookings/data/sdui/SDUIPageInfo;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SurveyAdapterProviderImpl implements SurveyAdapterProvider {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final LocaleProvider localeProvider;

    @NotNull
    private final UserState userState;

    public SurveyAdapterProviderImpl(@NotNull LocaleProvider localeProvider, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull BuildConfigProvider buildConfigProvider, @NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(localeProvider, "localeProvider");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(userState, "userState");
        this.localeProvider = localeProvider;
        this.duaidProvider = duaidProvider;
        this.buildConfigProvider = buildConfigProvider;
        this.userState = userState;
    }

    @Override // com.expedia.bookings.sdui.qualtrics.SurveyAdapterProvider
    @NotNull
    public SurveyAdapter create(@NotNull Context context, @NotNull SDUIPageInfo surveyInputData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(surveyInputData, "surveyInputData");
        Qualtrics qualtricsInstance = Qualtrics.instance();
        String brand = Intrinsics.m123810e(surveyInputData.getBrand(), HotelErrorTrackingConstantsKt.HOTELV2_LOB) ? "hcom" : surveyInputData.getBrand();
        Properties properties = qualtricsInstance.properties;
        properties.setString(QualtricsProperty.LOCALE.getKey(), this.localeProvider.getLocale().getLanguage() + "_" + this.localeProvider.getLocale().getCountry());
        properties.setString(QualtricsProperty.COUNTRY.getKey(), this.localeProvider.getLocale().getCountry());
        properties.setString(QualtricsProperty.LANGUAGE.getKey(), this.localeProvider.getLocale().getLanguage());
        properties.setString(QualtricsProperty.DUAID.getKey(), this.duaidProvider.getDuaid());
        properties.setString(QualtricsProperty.SURVEY.getKey(), "trips_" + brand + "_" + surveyInputData.getSiteCountryCode());
        properties.setString(QualtricsProperty.VIEW.getKey(), "trips");
        properties.setString(QualtricsProperty.LOB.getKey(), surveyInputData.getLobDomain());
        properties.setString(QualtricsProperty.PAGE.getKey(), surveyInputData.getPageName());
        properties.setString(QualtricsProperty.LOYALTY.getKey(), this.userState.getLoyaltyTierName());
        properties.setString(QualtricsProperty.GUID.getKey(), this.duaidProvider.getGuid());
        properties.setString(QualtricsProperty.f49412OS.getKey(), "android");
        properties.setString(QualtricsProperty.APP.getKey(), brand);
        Intrinsics.m123812g(qualtricsInstance);
        return new SurveyAdapter(qualtricsInstance, context, this.duaidProvider, new QualtricsInitializer(qualtricsInstance, this.buildConfigProvider));
    }
}

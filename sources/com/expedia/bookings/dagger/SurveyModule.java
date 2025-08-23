package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.survey.QualtricsInitializer;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.survey.QualtricsSurveyImpl;
import com.expedia.bookings.survey.SurveyAdapter;
import com.qualtrics.digital.Qualtrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SurveyModule.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\b\u0010\u000e\u001a\u00020\u000bH\u0007J(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0005H\u0007¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/dagger/SurveyModule;", "", "<init>", "()V", "provideFeedbackSDK", "Lcom/expedia/bookings/survey/SurveyAdapter;", "context", "Landroid/content/Context;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "qualtrics", "Lcom/qualtrics/digital/Qualtrics;", "qualtricsInitializer", "Lcom/expedia/bookings/survey/QualtricsInitializer;", "provideQualtrics", "provideQualtricsSurvey", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "localeProvider", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "surveyAdapter", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SurveyModule {
    public static final int $stable = 0;

    @NotNull
    public final SurveyAdapter provideFeedbackSDK(@NotNull Context context, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull Qualtrics qualtrics, @NotNull QualtricsInitializer qualtricsInitializer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(qualtrics, "qualtrics");
        Intrinsics.checkNotNullParameter(qualtricsInitializer, "qualtricsInitializer");
        return new SurveyAdapter(qualtrics, context, duaidProvider, qualtricsInitializer);
    }

    @NotNull
    public final Qualtrics provideQualtrics() {
        Qualtrics qualtricsInstance = Qualtrics.instance();
        Intrinsics.checkNotNullExpressionValue(qualtricsInstance, "instance(...)");
        return qualtricsInstance;
    }

    @NotNull
    public final QualtricsSurvey provideQualtricsSurvey(@NotNull LocaleProvider localeProvider, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull Qualtrics qualtrics, @NotNull SurveyAdapter surveyAdapter) {
        Intrinsics.checkNotNullParameter(localeProvider, "localeProvider");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(qualtrics, "qualtrics");
        Intrinsics.checkNotNullParameter(surveyAdapter, "surveyAdapter");
        return new QualtricsSurveyImpl(localeProvider, duaidProvider, qualtrics, surveyAdapter);
    }
}

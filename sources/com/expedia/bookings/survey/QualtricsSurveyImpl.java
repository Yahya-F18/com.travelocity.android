package com.expedia.bookings.survey;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.survey.QualtricsSurveyImpl;
import com.qualtrics.digital.Properties;
import com.qualtrics.digital.Qualtrics;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: QualtricsSurvey.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J*\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0018\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u001a0\u0019H\u0016J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000fH\u0016J\u0010\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/survey/QualtricsSurveyImpl;", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "localeProvider", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "qualtrics", "Lcom/qualtrics/digital/Qualtrics;", "survey", "Lcom/expedia/bookings/survey/SurveyAdapter;", "<init>", "(Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/qualtrics/digital/Qualtrics;Lcom/expedia/bookings/survey/SurveyAdapter;)V", "shouldShowSurvey", "", "initializationDelay", "", "showSurvey", "", "context", "Landroid/content/Context;", "surveyID", "", "interceptId", "addQualtricsProperties", "properties", "", "Lkotlin/Pair;", "changeInitializationDelay", "delay", "addEmbeddedData", "isSurveyTaken", "launchSurvey", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class QualtricsSurveyImpl implements QualtricsSurvey {
    public static final long SURVEY_NOT_TAKEN = 0;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;
    private long initializationDelay;

    @NotNull
    private final LocaleProvider localeProvider;

    @NotNull
    private final Qualtrics qualtrics;
    private boolean shouldShowSurvey;

    @NotNull
    private final SurveyAdapter survey;
    public static final int $stable = 8;

    public QualtricsSurveyImpl(@NotNull LocaleProvider localeProvider, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull Qualtrics qualtrics, @NotNull SurveyAdapter survey) {
        Intrinsics.checkNotNullParameter(localeProvider, "localeProvider");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(qualtrics, "qualtrics");
        Intrinsics.checkNotNullParameter(survey, "survey");
        this.localeProvider = localeProvider;
        this.duaidProvider = duaidProvider;
        this.qualtrics = qualtrics;
        this.survey = survey;
        this.shouldShowSurvey = true;
    }

    private final void addEmbeddedData(Context context) {
        String str = this.localeProvider.getLocale().getLanguage() + "_" + this.localeProvider.getLocale().getCountry();
        Properties properties = this.qualtrics.properties;
        properties.setContext(context);
        properties.setString(QualtricsProperty.LOCALE.getKey(), str);
        properties.setString(QualtricsProperty.GUID.getKey(), this.duaidProvider.getGuid());
        properties.setString(QualtricsProperty.f49412OS.getKey(), "android");
    }

    private final boolean isSurveyTaken(Context context, String surveyID) {
        this.qualtrics.properties.setContext(context);
        return this.qualtrics.properties.getSurveyHasBeenTaken(surveyID) != 0;
    }

    private final void launchSurvey(final String interceptId, final Context context) {
        this.shouldShowSurvey = false;
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: z63.a
            @Override // java.lang.Runnable
            public final void run() {
                QualtricsSurveyImpl.launchSurvey$lambda$4(this.f358774d, context, interceptId);
            }
        }, this.initializationDelay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchSurvey$lambda$4(QualtricsSurveyImpl qualtricsSurveyImpl, Context context, String str) {
        qualtricsSurveyImpl.survey.showSurvey(context, str);
    }

    @Override // com.expedia.bookings.survey.QualtricsSurvey
    public void addQualtricsProperties(@NotNull Context context, @NotNull List<Pair<String, String>> properties) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Properties properties2 = this.qualtrics.properties;
        properties2.setContext(context);
        Iterator<T> it = properties.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            properties2.setString((String) pair.m122970e(), (String) pair.m122971f());
        }
    }

    @Override // com.expedia.bookings.survey.QualtricsSurvey
    public void changeInitializationDelay(long delay) {
        if (delay < 0) {
            return;
        }
        this.initializationDelay = delay;
    }

    @Override // com.expedia.bookings.survey.QualtricsSurvey
    public boolean shouldShowSurvey(@NotNull Context context, @NotNull String surveyID) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(surveyID, "surveyID");
        return !isSurveyTaken(context, surveyID) || this.shouldShowSurvey;
    }

    @Override // com.expedia.bookings.survey.QualtricsSurvey
    public void showSurvey(@NotNull Context context, @NotNull String surveyID, @NotNull String interceptId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(surveyID, "surveyID");
        Intrinsics.checkNotNullParameter(interceptId, "interceptId");
        if (shouldShowSurvey(context, surveyID)) {
            addEmbeddedData(context);
            launchSurvey(interceptId, context);
        }
    }

    @Override // com.expedia.bookings.survey.QualtricsSurvey
    public void showSurvey(@NotNull Context context, @NotNull String interceptId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interceptId, "interceptId");
        addEmbeddedData(context);
        launchSurvey(interceptId, context);
    }
}

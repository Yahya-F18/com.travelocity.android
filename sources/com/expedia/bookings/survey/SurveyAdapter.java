package com.expedia.bookings.survey;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.survey.SurveyAdapter;
import com.qualtrics.digital.IQualtricsCallback;
import com.qualtrics.digital.Properties;
import com.qualtrics.digital.Qualtrics;
import com.qualtrics.digital.TargetingResult;
import com.qualtrics.digital.TargetingResultStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SurveyAdapter.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/survey/SurveyAdapter;", "", "qualtrics", "Lcom/qualtrics/digital/Qualtrics;", "context", "Landroid/content/Context;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "qualtricsInitializer", "Lcom/expedia/bookings/survey/QualtricsInitializer;", "<init>", "(Lcom/qualtrics/digital/Qualtrics;Landroid/content/Context;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/survey/QualtricsInitializer;)V", "getQualtrics", "()Lcom/qualtrics/digital/Qualtrics;", "getDuaidProvider", "()Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "surveyProvider", "showSurvey", "", "id", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SurveyAdapter {
    public static final int $stable = 8;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final Qualtrics qualtrics;

    @NotNull
    private final Qualtrics surveyProvider;

    public SurveyAdapter(@NotNull Qualtrics qualtrics, @NotNull Context context, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull QualtricsInitializer qualtricsInitializer) {
        Intrinsics.checkNotNullParameter(qualtrics, "qualtrics");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(qualtricsInitializer, "qualtricsInitializer");
        this.qualtrics = qualtrics;
        this.duaidProvider = duaidProvider;
        this.surveyProvider = qualtrics;
        qualtricsInitializer.initForCurrentFlavour(context);
        Properties properties = qualtrics.properties;
        properties.setString(QualtricsProperty.f49412OS.getKey(), QualtricsProjectInfo.EXPEDIA.getOs());
        properties.setString(QualtricsProperty.APP_VERSION.getKey(), "337");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSurvey$lambda$2$lambda$1(SurveyAdapter surveyAdapter, Context context, String str, TargetingResult targetingResult) {
        if (targetingResult.passed()) {
            surveyAdapter.surveyProvider.displayIntercept(context, str);
            return;
        }
        Exception error = targetingResult.getError();
        String message = error != null ? error.getMessage() : null;
        TargetingResultStatus targetingResultStatus = targetingResult.getTargetingResultStatus();
        Log.m40564v("Qualtrics " + message + "::" + str + "::" + (targetingResultStatus != null ? targetingResultStatus.toString() : null));
    }

    @NotNull
    public final DeviceUserAgentIdProvider getDuaidProvider() {
        return this.duaidProvider;
    }

    @NotNull
    public final Qualtrics getQualtrics() {
        return this.qualtrics;
    }

    public final void showSurvey(@NotNull final Context context, final String id4) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (id4 != null) {
            this.surveyProvider.evaluateIntercept(id4, new IQualtricsCallback() { // from class: z63.b
                @Override // com.qualtrics.digital.IQualtricsCallback
                public final void run(TargetingResult targetingResult) {
                    SurveyAdapter.showSurvey$lambda$2$lambda$1(this.f358777a, context, id4, targetingResult);
                }
            });
        } else {
            this.surveyProvider.display(context);
        }
    }
}

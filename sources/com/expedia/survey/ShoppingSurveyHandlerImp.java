package com.expedia.survey;

import android.content.Context;
import com.expedia.bookings.survey.QualtricsSurvey;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSurveyHandlerImp.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J@\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/survey/ShoppingSurveyHandlerImp;", "Lcom/expedia/survey/ShoppingSurveyHandler;", "context", "Landroid/content/Context;", "qualtricsSurvey", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/survey/QualtricsSurvey;)V", "duetSurveyTriggered", "", "triggerSurvey", "", "surveyID", "", "interceptID", "surveyProperties", "", "Lkotlin/Pair;", "shouldTriggerSurvey", "Lkotlin/Function0;", "resetSurveyTrigger", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ShoppingSurveyHandlerImp implements ShoppingSurveyHandler {
    public static final int $stable = 8;

    @NotNull
    private final Context context;
    private boolean duetSurveyTriggered;

    @NotNull
    private final QualtricsSurvey qualtricsSurvey;

    public ShoppingSurveyHandlerImp(@NotNull Context context, @NotNull QualtricsSurvey qualtricsSurvey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qualtricsSurvey, "qualtricsSurvey");
        this.context = context;
        this.qualtricsSurvey = qualtricsSurvey;
    }

    @Override // com.expedia.survey.ShoppingSurveyHandler
    public void resetSurveyTrigger() {
        this.duetSurveyTriggered = false;
    }

    @Override // com.expedia.survey.ShoppingSurveyHandler
    public void triggerSurvey(@NotNull String surveyID, @NotNull String interceptID, @NotNull List<Pair<String, String>> surveyProperties, @NotNull Function0<Boolean> shouldTriggerSurvey) {
        Intrinsics.checkNotNullParameter(surveyID, "surveyID");
        Intrinsics.checkNotNullParameter(interceptID, "interceptID");
        Intrinsics.checkNotNullParameter(surveyProperties, "surveyProperties");
        Intrinsics.checkNotNullParameter(shouldTriggerSurvey, "shouldTriggerSurvey");
        if (this.duetSurveyTriggered || !shouldTriggerSurvey.invoke().booleanValue()) {
            return;
        }
        this.duetSurveyTriggered = true;
        this.qualtricsSurvey.changeInitializationDelay(0L);
        this.qualtricsSurvey.addQualtricsProperties(this.context, surveyProperties);
        this.qualtricsSurvey.showSurvey(this.context, surveyID, interceptID);
    }
}

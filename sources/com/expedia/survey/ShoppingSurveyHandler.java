package com.expedia.survey;

import com.expedia.survey.ShoppingSurveyHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSurveyHandler.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JB\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/survey/ShoppingSurveyHandler;", "", "triggerSurvey", "", "surveyID", "", "interceptID", "surveyProperties", "", "Lkotlin/Pair;", "shouldTriggerSurvey", "Lkotlin/Function0;", "", "resetSurveyTrigger", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ShoppingSurveyHandler {

    /* compiled from: ShoppingSurveyHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void triggerSurvey$default(ShoppingSurveyHandler shoppingSurveyHandler, String str, String str2, List list, Function0 function0, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: triggerSurvey");
            }
            if ((i14 & 8) != 0) {
                function0 = new Function0() { // from class: e93.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ShoppingSurveyHandler.DefaultImpls.triggerSurvey$lambda$0());
                    }
                };
            }
            shoppingSurveyHandler.triggerSurvey(str, str2, list, function0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean triggerSurvey$lambda$0() {
            return true;
        }
    }

    void resetSurveyTrigger();

    void triggerSurvey(@NotNull String surveyID, @NotNull String interceptID, @NotNull List<Pair<String, String>> surveyProperties, @NotNull Function0<Boolean> shouldTriggerSurvey);
}

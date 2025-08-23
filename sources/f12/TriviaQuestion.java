package f12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TriviaQuestion.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\\\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b!\u0010'R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b%\u0010\u0013R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b \u0010(\u001a\u0004\b\u001f\u0010)¨\u0006*"}, m122960d2 = {"Lf12/d;", "", "", "questionId", "questionText", "questionHeading", "", "Lf12/b;", UrlParamsAndKeys.optionsParam, "Lf12/a;", "button", "correctAnswer", "Lf12/e;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lf12/a;Ljava/lang/String;Lf12/e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lf12/a;Ljava/lang/String;Lf12/e;)Lf12/d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "h", "b", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "d", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "e", "Lf12/a;", "()Lf12/a;", "Lf12/e;", "()Lf12/e;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f12.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TriviaQuestion {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String questionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String questionText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String questionHeading;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Option> options;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Button button;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String correctAnswer;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final TriviaQuestionAnalytics analytics;

    public TriviaQuestion(@NotNull String questionId, @NotNull String questionText, @NotNull String questionHeading, @NotNull List<Option> options, @NotNull Button button, @NotNull String correctAnswer, @NotNull TriviaQuestionAnalytics analytics) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        Intrinsics.checkNotNullParameter(questionHeading, "questionHeading");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(correctAnswer, "correctAnswer");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.questionId = questionId;
        this.questionText = questionText;
        this.questionHeading = questionHeading;
        this.options = options;
        this.button = button;
        this.correctAnswer = correctAnswer;
        this.analytics = analytics;
    }

    /* renamed from: b */
    public static /* synthetic */ TriviaQuestion m77932b(TriviaQuestion triviaQuestion, String str, String str2, String str3, List list, Button button, String str4, TriviaQuestionAnalytics triviaQuestionAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = triviaQuestion.questionId;
        }
        if ((i14 & 2) != 0) {
            str2 = triviaQuestion.questionText;
        }
        if ((i14 & 4) != 0) {
            str3 = triviaQuestion.questionHeading;
        }
        if ((i14 & 8) != 0) {
            list = triviaQuestion.options;
        }
        if ((i14 & 16) != 0) {
            button = triviaQuestion.button;
        }
        if ((i14 & 32) != 0) {
            str4 = triviaQuestion.correctAnswer;
        }
        if ((i14 & 64) != 0) {
            triviaQuestionAnalytics = triviaQuestion.analytics;
        }
        String str5 = str4;
        TriviaQuestionAnalytics triviaQuestionAnalytics2 = triviaQuestionAnalytics;
        Button button2 = button;
        String str6 = str3;
        return triviaQuestion.m77933a(str, str2, str6, list, button2, str5, triviaQuestionAnalytics2);
    }

    @NotNull
    /* renamed from: a */
    public final TriviaQuestion m77933a(@NotNull String questionId, @NotNull String questionText, @NotNull String questionHeading, @NotNull List<Option> options, @NotNull Button button, @NotNull String correctAnswer, @NotNull TriviaQuestionAnalytics analytics) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        Intrinsics.checkNotNullParameter(questionHeading, "questionHeading");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(correctAnswer, "correctAnswer");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new TriviaQuestion(questionId, questionText, questionHeading, options, button, correctAnswer, analytics);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TriviaQuestionAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getCorrectAnswer() {
        return this.correctAnswer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriviaQuestion)) {
            return false;
        }
        TriviaQuestion triviaQuestion = (TriviaQuestion) other;
        return Intrinsics.m123810e(this.questionId, triviaQuestion.questionId) && Intrinsics.m123810e(this.questionText, triviaQuestion.questionText) && Intrinsics.m123810e(this.questionHeading, triviaQuestion.questionHeading) && Intrinsics.m123810e(this.options, triviaQuestion.options) && Intrinsics.m123810e(this.button, triviaQuestion.button) && Intrinsics.m123810e(this.correctAnswer, triviaQuestion.correctAnswer) && Intrinsics.m123810e(this.analytics, triviaQuestion.analytics);
    }

    @NotNull
    /* renamed from: f */
    public final List<Option> m77937f() {
        return this.options;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getQuestionHeading() {
        return this.questionHeading;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    public int hashCode() {
        return (((((((((((this.questionId.hashCode() * 31) + this.questionText.hashCode()) * 31) + this.questionHeading.hashCode()) * 31) + this.options.hashCode()) * 31) + this.button.hashCode()) * 31) + this.correctAnswer.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    @NotNull
    public String toString() {
        return "TriviaQuestion(questionId=" + this.questionId + ", questionText=" + this.questionText + ", questionHeading=" + this.questionHeading + ", options=" + this.options + ", button=" + this.button + ", correctAnswer=" + this.correctAnswer + ", analytics=" + this.analytics + ")";
    }
}

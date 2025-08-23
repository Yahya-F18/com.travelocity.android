package com.expedia.cars.data.feedback;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.data.details.CarActionableItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserFeedback.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/cars/data/feedback/UserFeedback;", "", UrlParamsAndKeys.optionsParam, "", "Lcom/expedia/cars/data/feedback/Option;", "submit", "Lcom/expedia/cars/data/details/CarActionableItem;", "submitConfirmation", "", "userSurveyTitle", "<init>", "(Ljava/util/List;Lcom/expedia/cars/data/details/CarActionableItem;Ljava/lang/String;Ljava/lang/String;)V", "getOptions", "()Ljava/util/List;", "getSubmit", "()Lcom/expedia/cars/data/details/CarActionableItem;", "getSubmitConfirmation", "()Ljava/lang/String;", "getUserSurveyTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UserFeedback {
    public static final int $stable = 8;

    @NotNull
    private final List<Option> options;

    @NotNull
    private final CarActionableItem submit;

    @NotNull
    private final String submitConfirmation;

    @NotNull
    private final String userSurveyTitle;

    public UserFeedback(@NotNull List<Option> options, @NotNull CarActionableItem submit, @NotNull String submitConfirmation, @NotNull String userSurveyTitle) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(submit, "submit");
        Intrinsics.checkNotNullParameter(submitConfirmation, "submitConfirmation");
        Intrinsics.checkNotNullParameter(userSurveyTitle, "userSurveyTitle");
        this.options = options;
        this.submit = submit;
        this.submitConfirmation = submitConfirmation;
        this.userSurveyTitle = userSurveyTitle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserFeedback copy$default(UserFeedback userFeedback, List list, CarActionableItem carActionableItem, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = userFeedback.options;
        }
        if ((i14 & 2) != 0) {
            carActionableItem = userFeedback.submit;
        }
        if ((i14 & 4) != 0) {
            str = userFeedback.submitConfirmation;
        }
        if ((i14 & 8) != 0) {
            str2 = userFeedback.userSurveyTitle;
        }
        return userFeedback.copy(list, carActionableItem, str, str2);
    }

    @NotNull
    public final List<Option> component1() {
        return this.options;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CarActionableItem getSubmit() {
        return this.submit;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSubmitConfirmation() {
        return this.submitConfirmation;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getUserSurveyTitle() {
        return this.userSurveyTitle;
    }

    @NotNull
    public final UserFeedback copy(@NotNull List<Option> options, @NotNull CarActionableItem submit, @NotNull String submitConfirmation, @NotNull String userSurveyTitle) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(submit, "submit");
        Intrinsics.checkNotNullParameter(submitConfirmation, "submitConfirmation");
        Intrinsics.checkNotNullParameter(userSurveyTitle, "userSurveyTitle");
        return new UserFeedback(options, submit, submitConfirmation, userSurveyTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserFeedback)) {
            return false;
        }
        UserFeedback userFeedback = (UserFeedback) other;
        return Intrinsics.m123810e(this.options, userFeedback.options) && Intrinsics.m123810e(this.submit, userFeedback.submit) && Intrinsics.m123810e(this.submitConfirmation, userFeedback.submitConfirmation) && Intrinsics.m123810e(this.userSurveyTitle, userFeedback.userSurveyTitle);
    }

    @NotNull
    public final List<Option> getOptions() {
        return this.options;
    }

    @NotNull
    public final CarActionableItem getSubmit() {
        return this.submit;
    }

    @NotNull
    public final String getSubmitConfirmation() {
        return this.submitConfirmation;
    }

    @NotNull
    public final String getUserSurveyTitle() {
        return this.userSurveyTitle;
    }

    public int hashCode() {
        return (((((this.options.hashCode() * 31) + this.submit.hashCode()) * 31) + this.submitConfirmation.hashCode()) * 31) + this.userSurveyTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserFeedback(options=" + this.options + ", submit=" + this.submit + ", submitConfirmation=" + this.submitConfirmation + ", userSurveyTitle=" + this.userSurveyTitle + ")";
    }
}

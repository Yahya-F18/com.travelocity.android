package com.expedia.bookings.reviews.viewmodel;

import com.expedia.bookings.data.hotels.DialogButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ReviewDisclaimerPopUpViewModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR1\u0010\u000e\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\f \r*\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u000b0\n8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R%\u0010\u0012\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00040\u00040\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R%\u0010\u0014\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00040\u00040\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/reviews/viewmodel/ReviewDisclaimerPopUpViewModel;", "", "<init>", "()V", "", "clickAction", "", "onDialogButtonClick$AndroidCommon_release", "(Ljava/lang/String;)V", "onDialogButtonClick", "Lvt3/b;", "", "Lcom/expedia/bookings/data/hotels/DialogButton;", "kotlin.jvm.PlatformType", "reviewDisclaimerButtonStream", "Lvt3/b;", "getReviewDisclaimerButtonStream", "()Lvt3/b;", "reviewDisclaimerMessageStream", "getReviewDisclaimerMessageStream", "reviewDialogButtonClickStream", "getReviewDialogButtonClickStream", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class ReviewDisclaimerPopUpViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> reviewDialogButtonClickStream;

    @NotNull
    private final C78332b<List<DialogButton>> reviewDisclaimerButtonStream;

    @NotNull
    private final C78332b<String> reviewDisclaimerMessageStream;

    public ReviewDisclaimerPopUpViewModel() {
        C78332b<List<DialogButton>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.reviewDisclaimerButtonStream = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.reviewDisclaimerMessageStream = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.reviewDialogButtonClickStream = c78332bM246056c3;
    }

    @NotNull
    public final C78332b<String> getReviewDialogButtonClickStream() {
        return this.reviewDialogButtonClickStream;
    }

    @NotNull
    public final C78332b<List<DialogButton>> getReviewDisclaimerButtonStream() {
        return this.reviewDisclaimerButtonStream;
    }

    @NotNull
    public final C78332b<String> getReviewDisclaimerMessageStream() {
        return this.reviewDisclaimerMessageStream;
    }

    public final void onDialogButtonClick$AndroidCommon_release(@NotNull String clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.reviewDialogButtonClickStream.onNext(clickAction);
    }
}

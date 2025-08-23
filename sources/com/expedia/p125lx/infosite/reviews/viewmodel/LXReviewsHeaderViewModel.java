package com.expedia.p125lx.infosite.reviews.viewmodel;

import com.expedia.android.design.C9671R;
import com.expedia.bookings.analytics.ClickAnalytics;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel;
import com.expedia.bookings.reviews.viewmodel.ReviewDisclaimerPopUpViewModel;
import com.expedia.p125lx.infosite.reviews.tracking.LXReviewsTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsHeaderViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/viewmodel/LXReviewsHeaderViewModel;", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewModel;", "lxReviewsTracking", "Lcom/expedia/lx/infosite/reviews/tracking/LXReviewsTracking;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/lx/infosite/reviews/tracking/LXReviewsTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "reviewDisclaimerPopUpViewModel", "Lcom/expedia/bookings/reviews/viewmodel/ReviewDisclaimerPopUpViewModel;", "getReviewDisclaimerPopUpViewModel", "()Lcom/expedia/bookings/reviews/viewmodel/ReviewDisclaimerPopUpViewModel;", "reviewDisclaimerPopUpViewModel$delegate", "Lkotlin/Lazy;", "trackClickEvent", "", "analytics", "Lcom/expedia/bookings/analytics/ClickAnalytics;", "getMoreInfoTriggerAccessibilityText", "", PillElement.JSON_PROPERTY_LABEL, "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXReviewsHeaderViewModel implements ReviewsHeaderViewModel {
    public static final int $stable = 8;

    @NotNull
    private final LXReviewsTracking lxReviewsTracking;

    /* renamed from: reviewDisclaimerPopUpViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy reviewDisclaimerPopUpViewModel;

    @NotNull
    private final StringSource stringSource;

    public LXReviewsHeaderViewModel(@NotNull LXReviewsTracking lxReviewsTracking, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(lxReviewsTracking, "lxReviewsTracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.lxReviewsTracking = lxReviewsTracking;
        this.stringSource = stringSource;
        this.reviewDisclaimerPopUpViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.reviews.viewmodel.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXReviewsHeaderViewModel.reviewDisclaimerPopUpViewModel_delegate$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReviewDisclaimerPopUpViewModel reviewDisclaimerPopUpViewModel_delegate$lambda$0() {
        return new ReviewDisclaimerPopUpViewModel();
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel
    @NotNull
    public String getMoreInfoTriggerAccessibilityText(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return this.stringSource.fetchWithPhrase(C9671R.string.accessibility_cont_desc_role_button_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("button_label", label)));
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel
    @NotNull
    public ReviewDisclaimerPopUpViewModel getReviewDisclaimerPopUpViewModel() {
        return (ReviewDisclaimerPopUpViewModel) this.reviewDisclaimerPopUpViewModel.getValue();
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel
    public void trackClickEvent(ClickAnalytics analytics) {
        this.lxReviewsTracking.trackClickEvent(analytics);
    }
}

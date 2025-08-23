package com.expedia.bookings.reviews.view;

import com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes2.dex */
public final class ReviewsActivity_MembersInjector implements InterfaceC53110b<ReviewsActivity> {
    private final InterfaceC83974a<ReviewsActivityViewModel> reviewsActivityVMProvider;

    public ReviewsActivity_MembersInjector(InterfaceC83974a<ReviewsActivityViewModel> interfaceC83974a) {
        this.reviewsActivityVMProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<ReviewsActivity> create(InterfaceC83974a<ReviewsActivityViewModel> interfaceC83974a) {
        return new ReviewsActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectReviewsActivityVM(ReviewsActivity reviewsActivity, ReviewsActivityViewModel reviewsActivityViewModel) {
        reviewsActivity.reviewsActivityVM = reviewsActivityViewModel;
    }

    public void injectMembers(ReviewsActivity reviewsActivity) {
        injectReviewsActivityVM(reviewsActivity, this.reviewsActivityVMProvider.get());
    }
}

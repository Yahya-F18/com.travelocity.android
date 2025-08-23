package com.expedia.bookings.androidcommon.fragments;

import androidx.view.C4095g1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class UserReviewRatingDialogFragment_MembersInjector implements InterfaceC53110b<UserReviewRatingDialogFragment> {
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public UserReviewRatingDialogFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        this.viewModelFactoryProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<UserReviewRatingDialogFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        return new UserReviewRatingDialogFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelFactory(UserReviewRatingDialogFragment userReviewRatingDialogFragment, C4095g1.c cVar) {
        userReviewRatingDialogFragment.viewModelFactory = cVar;
    }

    public void injectMembers(UserReviewRatingDialogFragment userReviewRatingDialogFragment) {
        injectViewModelFactory(userReviewRatingDialogFragment, this.viewModelFactoryProvider.get());
    }
}

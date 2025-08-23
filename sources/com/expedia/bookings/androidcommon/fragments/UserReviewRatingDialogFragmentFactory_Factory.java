package com.expedia.bookings.androidcommon.fragments;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UserReviewRatingDialogFragmentFactory_Factory implements InterfaceC86007c<UserReviewRatingDialogFragmentFactory> {

    public static final class InstanceHolder {
        private static final UserReviewRatingDialogFragmentFactory_Factory INSTANCE = new UserReviewRatingDialogFragmentFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static UserReviewRatingDialogFragmentFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UserReviewRatingDialogFragmentFactory newInstance() {
        return new UserReviewRatingDialogFragmentFactory();
    }

    @Override // xt3.InterfaceC83974a
    public UserReviewRatingDialogFragmentFactory get() {
        return newInstance();
    }
}

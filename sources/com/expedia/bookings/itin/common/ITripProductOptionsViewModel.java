package com.expedia.bookings.itin.common;

import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: ITripProductOptionsViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0010R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0010R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0010¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/ITripProductOptionsViewModel;", "", "Lvt3/a;", "", "getRateYourHotelLinkSubject", "()Lvt3/a;", "rateYourHotelLinkSubject", "getViewReceiptLinkSubject", "viewReceiptLinkSubject", "getViewReceiptTitleSubject", "viewReceiptTitleSubject", "getBookAgainLinkSubject", "bookAgainLinkSubject", "Lvt3/b;", "", "getRateYourHotelVisibilitySubject", "()Lvt3/b;", "rateYourHotelVisibilitySubject", "getViewReceiptVisibilitySubject", "viewReceiptVisibilitySubject", "getBookAgainVisibilitySubject", "bookAgainVisibilitySubject", "", "getViewReceiptClickSubject", "viewReceiptClickSubject", "getBookAgainClickSubject", "bookAgainClickSubject", "getReviewSubmissionClickSubject", "reviewSubmissionClickSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ITripProductOptionsViewModel {
    @NotNull
    C78332b<Unit> getBookAgainClickSubject();

    @NotNull
    C78331a<String> getBookAgainLinkSubject();

    @NotNull
    C78332b<Boolean> getBookAgainVisibilitySubject();

    @NotNull
    C78331a<String> getRateYourHotelLinkSubject();

    @NotNull
    C78332b<Boolean> getRateYourHotelVisibilitySubject();

    @NotNull
    C78332b<Unit> getReviewSubmissionClickSubject();

    @NotNull
    C78332b<Unit> getViewReceiptClickSubject();

    @NotNull
    C78331a<String> getViewReceiptLinkSubject();

    @NotNull
    C78331a<String> getViewReceiptTitleSubject();

    @NotNull
    C78332b<Boolean> getViewReceiptVisibilitySubject();
}

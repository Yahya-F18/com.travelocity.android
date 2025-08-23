package com.expedia.bookings.itin.triplist.tripfolderlistitems;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.ITripProductOptionsViewModel;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: TripProductOptionsViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR \u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001cR \u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u001cR \u0010&\u001a\b\u0012\u0004\u0012\u00020!0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u001c¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/itin/triplist/tripfolderlistitems/TripProductOptionsViewModel;", "Lcom/expedia/bookings/itin/common/ITripProductOptionsViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringProvider", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "tripsTracking", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "webViewLauncher", "", "isProductGuestOrShared", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;Z)V", "Lvt3/a;", "", "rateYourHotelLinkSubject", "Lvt3/a;", "getRateYourHotelLinkSubject", "()Lvt3/a;", "viewReceiptLinkSubject", "getViewReceiptLinkSubject", "viewReceiptTitleSubject", "getViewReceiptTitleSubject", "bookAgainLinkSubject", "getBookAgainLinkSubject", "Lvt3/b;", "viewReceiptVisibilitySubject", "Lvt3/b;", "getViewReceiptVisibilitySubject", "()Lvt3/b;", "rateYourHotelVisibilitySubject", "getRateYourHotelVisibilitySubject", "bookAgainVisibilitySubject", "getBookAgainVisibilitySubject", "", "viewReceiptClickSubject", "getViewReceiptClickSubject", "bookAgainClickSubject", "getBookAgainClickSubject", "reviewSubmissionClickSubject", "getReviewSubmissionClickSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripProductOptionsViewModel implements ITripProductOptionsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> bookAgainClickSubject;

    @NotNull
    private final C78331a<String> bookAgainLinkSubject;

    @NotNull
    private final C78332b<Boolean> bookAgainVisibilitySubject;

    @NotNull
    private final C78331a<String> rateYourHotelLinkSubject;

    @NotNull
    private final C78332b<Boolean> rateYourHotelVisibilitySubject;

    @NotNull
    private final C78332b<Unit> reviewSubmissionClickSubject;

    @NotNull
    private final C78332b<Unit> viewReceiptClickSubject;

    @NotNull
    private final C78331a<String> viewReceiptLinkSubject;

    @NotNull
    private final C78331a<String> viewReceiptTitleSubject;

    @NotNull
    private final C78332b<Boolean> viewReceiptVisibilitySubject;

    public TripProductOptionsViewModel(@NotNull final StringSource stringProvider, @NotNull final ITripsTracking tripsTracking, @NotNull final WebViewLauncher webViewLauncher, final boolean z14) {
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(tripsTracking, "tripsTracking");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        C78331a<String> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.rateYourHotelLinkSubject = c78331aM246046c;
        C78331a<String> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.viewReceiptLinkSubject = c78331aM246046c2;
        C78331a<String> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.viewReceiptTitleSubject = c78331aM246046c3;
        C78331a<String> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.bookAgainLinkSubject = c78331aM246046c4;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.viewReceiptVisibilitySubject = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.rateYourHotelVisibilitySubject = c78332bM246056c2;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.bookAgainVisibilitySubject = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.viewReceiptClickSubject = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.bookAgainClickSubject = c78332bM246056c5;
        C78332b<Unit> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.reviewSubmissionClickSubject = c78332bM246056c6;
        getRateYourHotelLinkSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.triplist.tripfolderlistitems.TripProductOptionsViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                C78332b<Boolean> rateYourHotelVisibilitySubject = TripProductOptionsViewModel.this.getRateYourHotelVisibilitySubject();
                Intrinsics.m123812g(str);
                rateYourHotelVisibilitySubject.onNext(Boolean.valueOf(str.length() > 0));
            }
        });
        getViewReceiptLinkSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.triplist.tripfolderlistitems.TripProductOptionsViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                C78332b<Boolean> viewReceiptVisibilitySubject = TripProductOptionsViewModel.this.getViewReceiptVisibilitySubject();
                Intrinsics.m123812g(str);
                viewReceiptVisibilitySubject.onNext(Boolean.valueOf(str.length() > 0));
            }
        });
        getBookAgainLinkSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.triplist.tripfolderlistitems.TripProductOptionsViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                C78332b<Boolean> bookAgainVisibilitySubject = TripProductOptionsViewModel.this.getBookAgainVisibilitySubject();
                Intrinsics.m123812g(str);
                bookAgainVisibilitySubject.onNext(Boolean.valueOf(str.length() > 0));
            }
        });
        getReviewSubmissionClickSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.triplist.tripfolderlistitems.TripProductOptionsViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                String strM246049e = TripProductOptionsViewModel.this.getRateYourHotelLinkSubject().m246049e();
                if (strM246049e != null) {
                    ITripsTracking iTripsTracking = tripsTracking;
                    WebViewLauncher webViewLauncher2 = webViewLauncher;
                    StringSource stringSource = stringProvider;
                    boolean z15 = z14;
                    iTripsTracking.trackTripFolderReviewSubmission();
                    WebViewLauncher.DefaultImpls.launchWebViewSharableActivity$default(webViewLauncher2, stringSource.fetch(C9867R.string.trip_folder_overview_rate_your_hotel), strM246049e, null, z15, false, 16, null);
                }
            }
        });
        getViewReceiptClickSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.triplist.tripfolderlistitems.TripProductOptionsViewModel.5
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                String strM246049e = TripProductOptionsViewModel.this.getViewReceiptLinkSubject().m246049e();
                String strM246049e2 = TripProductOptionsViewModel.this.getViewReceiptTitleSubject().m246049e();
                if (strM246049e == null || strM246049e2 == null) {
                    return;
                }
                tripsTracking.trackTripFolderViewReceipt();
                WebViewLauncher.DefaultImpls.launchWebViewSharableActivity$default(webViewLauncher, stringProvider.fetchWithPhrase(C9867R.string.itin_view_receipt_title_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a(UrlParamsAndKeys.tripParam, strM246049e2))), strM246049e, null, z14, false, 16, null);
            }
        });
        getBookAgainClickSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.triplist.tripfolderlistitems.TripProductOptionsViewModel.6
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                String strM246049e = TripProductOptionsViewModel.this.getBookAgainLinkSubject().m246049e();
                if (strM246049e != null) {
                    ITripsTracking iTripsTracking = tripsTracking;
                    WebViewLauncher webViewLauncher2 = webViewLauncher;
                    iTripsTracking.trackTripFolderBookAgain();
                    webViewLauncher2.launchBrowserWithURL(strM246049e);
                }
            }
        });
    }

    @Override // com.expedia.bookings.itin.common.ITripProductOptionsViewModel
    @NotNull
    public C78332b<Unit> getBookAgainClickSubject() {
        return this.bookAgainClickSubject;
    }

    @Override // com.expedia.bookings.itin.common.ITripProductOptionsViewModel
    @NotNull
    public C78331a<String> getBookAgainLinkSubject() {
        return this.bookAgainLinkSubject;
    }

    @Override // com.expedia.bookings.itin.common.ITripProductOptionsViewModel
    @NotNull
    public C78332b<Boolean> getBookAgainVisibilitySubject() {
        return this.bookAgainVisibilitySubject;
    }

    @Override // com.expedia.bookings.itin.common.ITripProductOptionsViewModel
    @NotNull
    public C78331a<String> getRateYourHotelLinkSubject() {
        return this.rateYourHotelLinkSubject;
    }

    @Override // com.expedia.bookings.itin.common.ITripProductOptionsViewModel
    @NotNull
    public C78332b<Boolean> getRateYourHotelVisibilitySubject() {
        return this.rateYourHotelVisibilitySubject;
    }

    @Override // com.expedia.bookings.itin.common.ITripProductOptionsViewModel
    @NotNull
    public C78332b<Unit> getReviewSubmissionClickSubject() {
        return this.reviewSubmissionClickSubject;
    }

    @Override // com.expedia.bookings.itin.common.ITripProductOptionsViewModel
    @NotNull
    public C78332b<Unit> getViewReceiptClickSubject() {
        return this.viewReceiptClickSubject;
    }

    @Override // com.expedia.bookings.itin.common.ITripProductOptionsViewModel
    @NotNull
    public C78331a<String> getViewReceiptLinkSubject() {
        return this.viewReceiptLinkSubject;
    }

    @Override // com.expedia.bookings.itin.common.ITripProductOptionsViewModel
    @NotNull
    public C78331a<String> getViewReceiptTitleSubject() {
        return this.viewReceiptTitleSubject;
    }

    @Override // com.expedia.bookings.itin.common.ITripProductOptionsViewModel
    @NotNull
    public C78332b<Boolean> getViewReceiptVisibilitySubject() {
        return this.viewReceiptVisibilitySubject;
    }
}

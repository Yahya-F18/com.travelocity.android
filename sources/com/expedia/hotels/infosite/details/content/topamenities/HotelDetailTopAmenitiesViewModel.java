package com.expedia.hotels.infosite.details.content.topamenities;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.extensions.HotelNoCreditCardExtensionsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: HotelDetailTopAmenitiesViewModel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\b\u0010\u001bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\t\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\"\u0010\u001f\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R%\u0010%\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00190\u00190#8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R%\u0010)\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00160\u00160#8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\"\u0010+\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"R\"\u0010-\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\"R\"\u0010/\u001a\r\u0012\t\u0012\u00070\u0010¢\u0006\u0002\b\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b0\u0010\"R\"\u00101\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b2\u0010\"R\"\u00103\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b3\u0010 \u001a\u0004\b4\u0010\"R\"\u00105\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b5\u0010 \u001a\u0004\b6\u0010\"R\"\u00107\u001a\r\u0012\t\u0012\u00070\u0010¢\u0006\u0002\b\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b7\u0010 \u001a\u0004\b8\u0010\"R\"\u00109\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b9\u0010 \u001a\u0004\b:\u0010\"R\"\u0010;\u001a\r\u0012\t\u0012\u00070\u0013¢\u0006\u0002\b\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b;\u0010 \u001a\u0004\b<\u0010\"R\"\u0010=\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b=\u0010 \u001a\u0004\b>\u0010\"R\"\u0010?\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b?\u0010 \u001a\u0004\b@\u0010\"R \u0010B\u001a\u00020A8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010C\u0012\u0004\bF\u0010\u0018\u001a\u0004\bD\u0010E¨\u0006G"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/content/topamenities/HotelDetailTopAmenitiesViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", "hasNoCCBooking", "hasEtp", "hasFreeCancel", "isShowingBothLeftAndRightTextViews", "(ZZZ)Z", "soldOut", "getWholeViewVisibility", "(ZZZZ)Z", "isShowingTwoTextViews", "", "getGravity", "(Z)I", "", "getEtpString", "()Ljava/lang/String;", "", "onDestroy", "()V", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "offer", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse;)Z", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lvt3/a;", "Lkotlin/jvm/internal/EnhancedNullability;", "soldOutObserver", "Lvt3/a;", "getSoldOutObserver", "()Lvt3/a;", "Lvt3/b;", "kotlin.jvm.PlatformType", "hotelOffersObserver", "Lvt3/b;", "getHotelOffersObserver", "()Lvt3/b;", "etpClickedObserver", "getEtpClickedObserver", "wholeViewVisibilitySubject", "getWholeViewVisibilitySubject", "leftContainerVisibilitySubject", "getLeftContainerVisibilitySubject", "leftContainerGravitySubject", "getLeftContainerGravitySubject", "leftFreeCancelTextViewVisibilitySubject", "getLeftFreeCancelTextViewVisibilitySubject", "dividerVisibilitySubject", "getDividerVisibilitySubject", "rightContainerVisibilitySubject", "getRightContainerVisibilitySubject", "rightContainerGravitySubject", "getRightContainerGravitySubject", "rightNoCCTextViewVisibilitySubject", "getRightNoCCTextViewVisibilitySubject", "rightEtpTextViewStringSubject", "getRightEtpTextViewStringSubject", "rightEtpTextViewVisibilitySubject", "getRightEtpTextViewVisibilitySubject", "rightInfoIconVisibilitySubject", "getRightInfoIconVisibilitySubject", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "getCompositeDisposable$annotations", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelDetailTopAmenitiesViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78331a<Boolean> dividerVisibilitySubject;

    @NotNull
    private final C78332b<Unit> etpClickedObserver;

    @NotNull
    private final C78332b<HotelOffersResponse> hotelOffersObserver;

    @NotNull
    private final C78331a<Integer> leftContainerGravitySubject;

    @NotNull
    private final C78331a<Boolean> leftContainerVisibilitySubject;

    @NotNull
    private final C78331a<Boolean> leftFreeCancelTextViewVisibilitySubject;

    @NotNull
    private final C78331a<Integer> rightContainerGravitySubject;

    @NotNull
    private final C78331a<Boolean> rightContainerVisibilitySubject;

    @NotNull
    private final C78331a<String> rightEtpTextViewStringSubject;

    @NotNull
    private final C78331a<Boolean> rightEtpTextViewVisibilitySubject;

    @NotNull
    private final C78331a<Boolean> rightInfoIconVisibilitySubject;

    @NotNull
    private final C78331a<Boolean> rightNoCCTextViewVisibilitySubject;

    @NotNull
    private final C78331a<Boolean> soldOutObserver;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78331a<Boolean> wholeViewVisibilitySubject;

    public HotelDetailTopAmenitiesViewModel(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
        Boolean bool = Boolean.FALSE;
        C78331a<Boolean> c78331aM246047d = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.soldOutObserver = c78331aM246047d;
        C78332b<HotelOffersResponse> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.hotelOffersObserver = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.etpClickedObserver = c78332bM246056c2;
        C78331a<Boolean> c78331aM246047d2 = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d2, "createDefault(...)");
        this.wholeViewVisibilitySubject = c78331aM246047d2;
        Boolean bool2 = Boolean.TRUE;
        C78331a<Boolean> c78331aM246047d3 = C78331a.m246047d(bool2);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d3, "createDefault(...)");
        this.leftContainerVisibilitySubject = c78331aM246047d3;
        C78331a<Integer> c78331aM246047d4 = C78331a.m246047d(17);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d4, "createDefault(...)");
        this.leftContainerGravitySubject = c78331aM246047d4;
        C78331a<Boolean> c78331aM246047d5 = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d5, "createDefault(...)");
        this.leftFreeCancelTextViewVisibilitySubject = c78331aM246047d5;
        C78331a<Boolean> c78331aM246047d6 = C78331a.m246047d(bool2);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d6, "createDefault(...)");
        this.dividerVisibilitySubject = c78331aM246047d6;
        C78331a<Boolean> c78331aM246047d7 = C78331a.m246047d(bool2);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d7, "createDefault(...)");
        this.rightContainerVisibilitySubject = c78331aM246047d7;
        C78331a<Integer> c78331aM246047d8 = C78331a.m246047d(17);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d8, "createDefault(...)");
        this.rightContainerGravitySubject = c78331aM246047d8;
        C78331a<Boolean> c78331aM246047d9 = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d9, "createDefault(...)");
        this.rightNoCCTextViewVisibilitySubject = c78331aM246047d9;
        C78331a<String> c78331aM246047d10 = C78331a.m246047d(getEtpString());
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d10, "createDefault(...)");
        this.rightEtpTextViewStringSubject = c78331aM246047d10;
        C78331a<Boolean> c78331aM246047d11 = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d11, "createDefault(...)");
        this.rightEtpTextViewVisibilitySubject = c78331aM246047d11;
        C78331a<Boolean> c78331aM246047d12 = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d12, "createDefault(...)");
        this.rightInfoIconVisibilitySubject = c78331aM246047d12;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.topamenities.HotelDetailTopAmenitiesViewModel$disposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse hotelOffersResponse) {
                Boolean boolM246049e = this.this$0.getSoldOutObserver().m246049e();
                boolean zBooleanValue = boolM246049e != null ? boolM246049e.booleanValue() : false;
                HotelDetailTopAmenitiesViewModel hotelDetailTopAmenitiesViewModel = this.this$0;
                Intrinsics.m123812g(hotelOffersResponse);
                boolean zHasFreeCancel = hotelDetailTopAmenitiesViewModel.hasFreeCancel(hotelOffersResponse);
                boolean zHasEtp = this.this$0.hasEtp(hotelOffersResponse);
                boolean zHasNoCreditCardBooking = HotelNoCreditCardExtensionsKt.hasNoCreditCardBooking(hotelOffersResponse);
                boolean zIsShowingBothLeftAndRightTextViews = this.this$0.isShowingBothLeftAndRightTextViews(zHasNoCreditCardBooking, zHasEtp, zHasFreeCancel);
                this.this$0.getWholeViewVisibilitySubject().onNext(Boolean.valueOf(this.this$0.getWholeViewVisibility(zBooleanValue, zHasNoCreditCardBooking, zHasFreeCancel, zHasEtp)));
                this.this$0.getLeftContainerVisibilitySubject().onNext(Boolean.valueOf(zHasFreeCancel));
                this.this$0.getLeftContainerGravitySubject().onNext(Integer.valueOf(this.this$0.getGravity(zIsShowingBothLeftAndRightTextViews)));
                this.this$0.getLeftFreeCancelTextViewVisibilitySubject().onNext(Boolean.valueOf(zHasFreeCancel));
                this.this$0.getDividerVisibilitySubject().onNext(Boolean.valueOf(zIsShowingBothLeftAndRightTextViews));
                this.this$0.getRightContainerVisibilitySubject().onNext(Boolean.valueOf(zHasNoCreditCardBooking || zHasEtp));
                this.this$0.getRightContainerGravitySubject().onNext(Integer.valueOf(this.this$0.getGravity(zIsShowingBothLeftAndRightTextViews)));
                this.this$0.getRightNoCCTextViewVisibilitySubject().onNext(Boolean.valueOf(zHasNoCreditCardBooking));
                this.this$0.getRightEtpTextViewVisibilitySubject().onNext(Boolean.valueOf(zHasEtp && !zHasNoCreditCardBooking));
                this.this$0.getRightEtpTextViewStringSubject().onNext(this.this$0.getEtpString());
                this.this$0.getRightInfoIconVisibilitySubject().onNext(Boolean.valueOf(zHasNoCreditCardBooking || zHasEtp));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        c83961b.mo25118a(interfaceC83962cSubscribe);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getEtpString() {
        return this.stringSource.fetch(C15181R.string.book_now_pay_later_info_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getGravity(boolean isShowingTwoTextViews) {
        return isShowingTwoTextViews ? 17 : 19;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getWholeViewVisibility(boolean soldOut, boolean hasNoCCBooking, boolean hasFreeCancel, boolean hasEtp) {
        if (soldOut) {
            return false;
        }
        return hasNoCCBooking || hasFreeCancel || hasEtp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isShowingBothLeftAndRightTextViews(boolean hasNoCCBooking, boolean hasEtp, boolean hasFreeCancel) {
        if (hasEtp && hasFreeCancel) {
            return true;
        }
        return hasNoCCBooking && hasFreeCancel;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final C78331a<Boolean> getDividerVisibilitySubject() {
        return this.dividerVisibilitySubject;
    }

    @NotNull
    public final C78332b<Unit> getEtpClickedObserver() {
        return this.etpClickedObserver;
    }

    @NotNull
    public final C78332b<HotelOffersResponse> getHotelOffersObserver() {
        return this.hotelOffersObserver;
    }

    @NotNull
    public final C78331a<Integer> getLeftContainerGravitySubject() {
        return this.leftContainerGravitySubject;
    }

    @NotNull
    public final C78331a<Boolean> getLeftContainerVisibilitySubject() {
        return this.leftContainerVisibilitySubject;
    }

    @NotNull
    public final C78331a<Boolean> getLeftFreeCancelTextViewVisibilitySubject() {
        return this.leftFreeCancelTextViewVisibilitySubject;
    }

    @NotNull
    public final C78331a<Integer> getRightContainerGravitySubject() {
        return this.rightContainerGravitySubject;
    }

    @NotNull
    public final C78331a<Boolean> getRightContainerVisibilitySubject() {
        return this.rightContainerVisibilitySubject;
    }

    @NotNull
    public final C78331a<String> getRightEtpTextViewStringSubject() {
        return this.rightEtpTextViewStringSubject;
    }

    @NotNull
    public final C78331a<Boolean> getRightEtpTextViewVisibilitySubject() {
        return this.rightEtpTextViewVisibilitySubject;
    }

    @NotNull
    public final C78331a<Boolean> getRightInfoIconVisibilitySubject() {
        return this.rightInfoIconVisibilitySubject;
    }

    @NotNull
    public final C78331a<Boolean> getRightNoCCTextViewVisibilitySubject() {
        return this.rightNoCCTextViewVisibilitySubject;
    }

    @NotNull
    public final C78331a<Boolean> getSoldOutObserver() {
        return this.soldOutObserver;
    }

    @NotNull
    public final C78331a<Boolean> getWholeViewVisibilitySubject() {
        return this.wholeViewVisibilitySubject;
    }

    public final boolean hasEtp(@NotNull HotelOffersResponse offer) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        List<HotelOffersResponse.HotelRoomResponse> list = offer.hotelRoomResponse;
        if (list != null) {
            List<HotelOffersResponse.HotelRoomResponse> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (HotelOffersResponse.HotelRoomResponse hotelRoomResponse : list2) {
                if (hotelRoomResponse.isPayLater || hotelRoomResponse.payLaterOffer != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean hasFreeCancel(@NotNull HotelOffersResponse offer) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        List<HotelOffersResponse.HotelRoomResponse> list = offer.hotelRoomResponse;
        if (list != null) {
            List<HotelOffersResponse.HotelRoomResponse> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((HotelOffersResponse.HotelRoomResponse) it.next()).hasFreeCancellation) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void onDestroy() {
        this.compositeDisposable.dispose();
    }

    public static /* synthetic */ void getCompositeDisposable$annotations() {
    }
}

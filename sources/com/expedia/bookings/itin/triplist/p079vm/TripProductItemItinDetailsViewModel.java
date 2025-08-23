package com.expedia.bookings.itin.triplist.p079vm;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader;
import com.expedia.bookings.androidcommon.utils.imageloader.PicassoTransformation;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.ITripProductOptionsViewModel;
import com.expedia.bookings.itin.common.TripProductItemViewModel;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.triplist.tripfolderlistitems.TripProductOptionsViewModel;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookings.utils.DateTimeSource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.squareup.picasso.InterfaceC20368e;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.ReadableInstant;
import vt3.C78331a;
import zs3.InterfaceC88517g;

/* compiled from: TripProductItemItinDetailsViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B[\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ#\u0010\u001f\u001a\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010!\u001a\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b!\u0010 J#\u0010\"\u001a\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b\"\u0010 J#\u0010#\u001a\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b#\u0010 J#\u0010$\u001a\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b$\u0010 J#\u0010%\u001a\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b%\u0010 J+\u0010+\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010*\u001a\u00020\u0010¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0018H\u0016¢\u0006\u0004\b/\u0010.J#\u00100\u001a\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b0\u0010 J#\u00101\u001a\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b1\u0010 J7\u00104\u001a\u00020\u00182&\u0010\u001e\u001a\"\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u001202\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b4\u0010 J#\u00105\u001a\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b5\u0010 J#\u00106\u001a\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b6\u0010 J#\u00107\u001a\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b7\u0010 J*\u0010=\u001a\u00020\u00182\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u00122\b\u0010<\u001a\u0004\u0018\u00010;H\u0096\u0001¢\u0006\u0004\b=\u0010>J>\u0010C\u001a\u00020\u00182\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u00122\b\u0010<\u001a\u0004\u0018\u00010;2\b\u0010@\u001a\u0004\u0018\u00010?2\b\u0010B\u001a\u0004\u0018\u00010AH\u0096\u0001¢\u0006\u0004\bC\u0010DJ \u0010F\u001a\u00020\u00182\u0006\u00109\u001a\u0002082\u0006\u0010E\u001a\u000203H\u0096\u0001¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010HR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010IR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010JR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010KR\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010LR\u001a\u0010N\u001a\u00020M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\"\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\"\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010SR\"\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010SR\"\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010SR\"\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010SR\"\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010S¨\u0006Y"}, m122960d2 = {"Lcom/expedia/bookings/itin/triplist/vm/TripProductItemItinDetailsViewModel;", "Lcom/expedia/bookings/itin/common/TripProductItemViewModel;", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "strings", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "tripsTracking", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "webViewLauncher", "Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;", "guestAndSharedHelper", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "", "type", "imageLoader", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lvt3/a;Lcom/expedia/bookings/utils/DateTimeSource;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;)V", "itin", "", "setPastTripLabelsAndLinks", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)V", "setWidgetAndProductDescriptionVisibility", "Lkotlin/Function1;", "", "completion", "setWidgetVisibilityCompletion", "(Lkotlin/jvm/functions/Function1;)V", "setProductDescriptionVisibilityCompletion", "setBannerTextCompletion", "setRateYourHotelLinkCompletion", "setViewReceiptLinkCompletion", "setViewReceiptTitleCompletion", "Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;", "bookingStatus", "Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "endItinTime", "dateTime", "shouldShowPastWidget", "(Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;Lcom/expedia/bookings/itin/tripstore/data/ItinTime;Lcom/expedia/bookings/utils/DateTimeSource;)Z", "bindProductDataToViews", "()V", "onTripFolderProductClick", "setTitleCompletion", "setSubtitleCompletion", "Lkotlin/Triple;", "", "setIconCompletion", "setIconVisibilityCompletion", "setProductContentDescriptionCompletion", "setBookAgainURLCompletion", "Landroid/widget/ImageView;", "view", "url", "Landroid/graphics/drawable/Drawable;", "placeholder", "setImageFromUrlCenterCrop", "(Landroid/widget/ImageView;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "Lcom/squareup/picasso/e;", "callback", "Lcom/expedia/bookings/androidcommon/utils/imageloader/PicassoTransformation;", "picassoTransformation", "setImageFromUrlCenterInside", "(Landroid/widget/ImageView;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/squareup/picasso/e;Lcom/expedia/bookings/androidcommon/utils/imageloader/PicassoTransformation;)V", "resId", "setImageFromResIdCenterCrop", "(Landroid/widget/ImageView;I)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "Lcom/expedia/bookings/itin/common/ITripProductOptionsViewModel;", "tripProductOptionsViewModel", "Lcom/expedia/bookings/itin/common/ITripProductOptionsViewModel;", "getTripProductOptionsViewModel", "()Lcom/expedia/bookings/itin/common/ITripProductOptionsViewModel;", "widgetVisibilityCompletion", "Lkotlin/jvm/functions/Function1;", "productDescriptionVisibilityCompletion", "bannerTextCompletion", "viewReceiptLinkCompletion", "viewReceiptTitleCompletion", "rateYourHotelLinkCompletion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripProductItemItinDetailsViewModel implements TripProductItemViewModel, ImageLoader {
    public static final int $stable = 8;
    private Function1<? super String, Unit> bannerTextCompletion;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final ItinIdentifier identifier;

    @NotNull
    private final ImageLoader imageLoader;
    private Function1<? super Boolean, Unit> productDescriptionVisibilityCompletion;
    private Function1<? super String, Unit> rateYourHotelLinkCompletion;

    @NotNull
    private final StringSource strings;

    @NotNull
    private final ITripProductOptionsViewModel tripProductOptionsViewModel;

    @NotNull
    private final String type;
    private Function1<? super String, Unit> viewReceiptLinkCompletion;
    private Function1<? super String, Unit> viewReceiptTitleCompletion;
    private Function1<? super Boolean, Unit> widgetVisibilityCompletion;

    public TripProductItemItinDetailsViewModel(@NotNull StringSource strings, @NotNull ITripsTracking tripsTracking, @NotNull WebViewLauncher webViewLauncher, @NotNull GuestAndSharedHelper guestAndSharedHelper, @NotNull ItinIdentifier identifier, @NotNull C78331a<Itin> itinSubject, @NotNull DateTimeSource dateTimeSource, @NotNull String type, @NotNull ImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(tripsTracking, "tripsTracking");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(guestAndSharedHelper, "guestAndSharedHelper");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        this.strings = strings;
        this.identifier = identifier;
        this.dateTimeSource = dateTimeSource;
        this.type = type;
        this.imageLoader = imageLoader;
        this.tripProductOptionsViewModel = new TripProductOptionsViewModel(strings, tripsTracking, webViewLauncher, guestAndSharedHelper.isProductGuestOrShared(identifier));
        itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.triplist.vm.TripProductItemItinDetailsViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                TripProductItemItinDetailsViewModel tripProductItemItinDetailsViewModel = TripProductItemItinDetailsViewModel.this;
                Intrinsics.m123812g(itin);
                tripProductItemItinDetailsViewModel.setWidgetAndProductDescriptionVisibility(itin);
                TripProductItemItinDetailsViewModel.this.setPastTripLabelsAndLinks(itin);
            }
        });
        setRateYourHotelLinkCompletion(new Function1() { // from class: com.expedia.bookings.itin.triplist.vm.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripProductItemItinDetailsViewModel._init_$lambda$0(this.f48571d, (String) obj);
            }
        });
        setViewReceiptLinkCompletion(new Function1() { // from class: com.expedia.bookings.itin.triplist.vm.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripProductItemItinDetailsViewModel._init_$lambda$1(this.f48572d, (String) obj);
            }
        });
        setViewReceiptTitleCompletion(new Function1() { // from class: com.expedia.bookings.itin.triplist.vm.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripProductItemItinDetailsViewModel._init_$lambda$2(this.f48573d, (String) obj);
            }
        });
        setBookAgainURLCompletion(new Function1() { // from class: com.expedia.bookings.itin.triplist.vm.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripProductItemItinDetailsViewModel._init_$lambda$3(this.f48574d, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(TripProductItemItinDetailsViewModel tripProductItemItinDetailsViewModel, String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        tripProductItemItinDetailsViewModel.getTripProductOptionsViewModel().getRateYourHotelLinkSubject().onNext(link);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(TripProductItemItinDetailsViewModel tripProductItemItinDetailsViewModel, String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        tripProductItemItinDetailsViewModel.getTripProductOptionsViewModel().getViewReceiptLinkSubject().onNext(link);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(TripProductItemItinDetailsViewModel tripProductItemItinDetailsViewModel, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        tripProductItemItinDetailsViewModel.getTripProductOptionsViewModel().getViewReceiptTitleSubject().onNext(title);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(TripProductItemItinDetailsViewModel tripProductItemItinDetailsViewModel, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        tripProductItemItinDetailsViewModel.getTripProductOptionsViewModel().getBookAgainLinkSubject().onNext(url);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPastTripLabelsAndLinks(com.expedia.bookings.itin.tripstore.data.Itin r7) {
        /*
            r6 = this;
            java.lang.String r0 = r6.type
            java.lang.String r1 = "HOTEL"
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r1)
            java.lang.String r1 = ""
            r2 = 0
            if (r0 == 0) goto L21
            com.expedia.bookings.itin.utils.navigation.ItinIdentifier r0 = r6.identifier
            java.lang.String r0 = r0.getUniqueId()
            com.expedia.bookings.itin.tripstore.data.ItinHotel r0 = com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt.getHotelMatchingUniqueIdOrFirstHotelIfPresent(r7, r0)
            if (r0 == 0) goto L1e
            java.lang.String r0 = r0.getReviewSubmissionURL()
            goto L1f
        L1e:
            r0 = r2
        L1f:
            if (r0 != 0) goto L22
        L21:
            r0 = r1
        L22:
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r3 = r6.bannerTextCompletion
            if (r3 != 0) goto L2c
            java.lang.String r3 = "bannerTextCompletion"
            kotlin.jvm.internal.Intrinsics.m123828w(r3)
            r3 = r2
        L2c:
            com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource r4 = r6.strings
            int r5 = com.expedia.android.trips.C9867R.string.trip_product_banner_text_title
            java.lang.String r4 = r4.fetch(r5)
            r3.invoke(r4)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r3 = r6.viewReceiptLinkCompletion
            if (r3 != 0) goto L41
            java.lang.String r3 = "viewReceiptLinkCompletion"
            kotlin.jvm.internal.Intrinsics.m123828w(r3)
            r3 = r2
        L41:
            java.lang.String r4 = r7.getItineraryReceiptURL()
            if (r4 != 0) goto L48
            r4 = r1
        L48:
            r3.invoke(r4)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r3 = r6.viewReceiptTitleCompletion
            if (r3 != 0) goto L55
            java.lang.String r3 = "viewReceiptTitleCompletion"
            kotlin.jvm.internal.Intrinsics.m123828w(r3)
            r3 = r2
        L55:
            java.lang.String r7 = r7.getTitle()
            if (r7 != 0) goto L5c
            goto L5d
        L5c:
            r1 = r7
        L5d:
            r3.invoke(r1)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r6 = r6.rateYourHotelLinkCompletion
            if (r6 != 0) goto L6a
            java.lang.String r6 = "rateYourHotelLinkCompletion"
            kotlin.jvm.internal.Intrinsics.m123828w(r6)
            goto L6b
        L6a:
            r2 = r6
        L6b:
            r2.invoke(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.triplist.p079vm.TripProductItemItinDetailsViewModel.setPastTripLabelsAndLinks(com.expedia.bookings.itin.tripstore.data.Itin):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setWidgetAndProductDescriptionVisibility(Itin itin) {
        String str = this.type;
        String uniqueId = this.identifier.getUniqueId();
        if (uniqueId == null) {
            uniqueId = "";
        }
        BookingStatus productBookingStatus = TripExtensionsKt.getProductBookingStatus(itin, str, uniqueId);
        String str2 = this.type;
        String uniqueId2 = this.identifier.getUniqueId();
        if (uniqueId2 == null) {
            uniqueId2 = "";
        }
        String legNumber = this.identifier.getLegNumber();
        boolean zShouldShowPastWidget$default = shouldShowPastWidget$default(this, productBookingStatus, TripExtensionsKt.getProductEndTime(itin, str2, uniqueId2, legNumber != null ? legNumber : ""), null, 4, null);
        Function1<? super Boolean, Unit> function1 = this.widgetVisibilityCompletion;
        Function1<? super Boolean, Unit> function12 = null;
        if (function1 == null) {
            Intrinsics.m123828w("widgetVisibilityCompletion");
            function1 = null;
        }
        function1.invoke(Boolean.valueOf(zShouldShowPastWidget$default));
        Function1<? super Boolean, Unit> function13 = this.productDescriptionVisibilityCompletion;
        if (function13 == null) {
            Intrinsics.m123828w("productDescriptionVisibilityCompletion");
        } else {
            function12 = function13;
        }
        function12.invoke(Boolean.valueOf(!zShouldShowPastWidget$default));
    }

    public static /* synthetic */ boolean shouldShowPastWidget$default(TripProductItemItinDetailsViewModel tripProductItemItinDetailsViewModel, BookingStatus bookingStatus, ItinTime itinTime, DateTimeSource dateTimeSource, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            dateTimeSource = tripProductItemItinDetailsViewModel.dateTimeSource;
        }
        return tripProductItemItinDetailsViewModel.shouldShowPastWidget(bookingStatus, itinTime, dateTimeSource);
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    @NotNull
    public ITripProductOptionsViewModel getTripProductOptionsViewModel() {
        return this.tripProductOptionsViewModel;
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void setBannerTextCompletion(@NotNull Function1<? super String, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.bannerTextCompletion = completion;
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void setBookAgainURLCompletion(@NotNull Function1<? super String, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void setIconCompletion(@NotNull Function1<? super Triple<String, Integer, String>, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void setIconVisibilityCompletion(@NotNull Function1<? super Boolean, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
    }

    @Override // com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader
    public void setImageFromResIdCenterCrop(@NotNull ImageView view, int resId) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.imageLoader.setImageFromResIdCenterCrop(view, resId);
    }

    @Override // com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader
    public void setImageFromUrlCenterCrop(@NotNull ImageView view, @NotNull String url, Drawable placeholder) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        this.imageLoader.setImageFromUrlCenterCrop(view, url, placeholder);
    }

    @Override // com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader
    public void setImageFromUrlCenterInside(@NotNull ImageView view, @NotNull String url, Drawable placeholder, InterfaceC20368e callback, PicassoTransformation picassoTransformation) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        this.imageLoader.setImageFromUrlCenterInside(view, url, placeholder, callback, picassoTransformation);
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void setProductContentDescriptionCompletion(@NotNull Function1<? super String, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void setProductDescriptionVisibilityCompletion(@NotNull Function1<? super Boolean, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.productDescriptionVisibilityCompletion = completion;
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void setRateYourHotelLinkCompletion(@NotNull Function1<? super String, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.rateYourHotelLinkCompletion = completion;
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void setSubtitleCompletion(@NotNull Function1<? super String, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void setTitleCompletion(@NotNull Function1<? super String, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void setViewReceiptLinkCompletion(@NotNull Function1<? super String, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.viewReceiptLinkCompletion = completion;
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void setViewReceiptTitleCompletion(@NotNull Function1<? super String, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.viewReceiptTitleCompletion = completion;
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void setWidgetVisibilityCompletion(@NotNull Function1<? super Boolean, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.widgetVisibilityCompletion = completion;
    }

    public final boolean shouldShowPastWidget(BookingStatus bookingStatus, ItinTime endItinTime, @NotNull DateTimeSource dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        DateTime dateTime2 = endItinTime != null ? endItinTime.getDateTime() : null;
        return (bookingStatus == null || dateTime2 == null || bookingStatus == BookingStatus.CANCELLED || dateTime2.compareTo((ReadableInstant) dateTime.now()) >= 0) ? false : true;
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void bindProductDataToViews() {
    }

    @Override // com.expedia.bookings.itin.common.TripProductItemViewModel
    public void onTripFolderProductClick() {
    }
}

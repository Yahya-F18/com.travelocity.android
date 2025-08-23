package com.expedia.bookings.itin.confirmation.bundle;

import android.graphics.drawable.Drawable;
import com.expedia.android.design.component.typography.UDSTypographyViewModel;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.UDSTypographyAttrs;
import com.expedia.bookings.enums.UDSTypographyHeadingStyle;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationFactoryUtil;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.triplist.tripfolderoverview.rightchevronbutton.RightChevronButtonViewModel;
import com.expedia.bookings.itin.tripstore.data.Destination;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsCrossSellCardViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/bundle/CarsCrossSellCardViewModelImpl;", "Lcom/expedia/bookings/itin/triplist/tripfolderoverview/rightchevronbutton/RightChevronButtonViewModel;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "resources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "confirmationTracking", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "repository", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "itinConfirmationUtil", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationFactoryUtil;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationFactoryUtil;Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;)V", "contentDescription", "", "getContentDescription", "()Ljava/lang/String;", IconElement.JSON_PROPERTY_ICON, "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", TextNodeElement.JSON_PROPERTY_TEXT, "getText", "titleViewModel", "Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", "getTitleViewModel", "()Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", "handleClickAction", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarsCrossSellCardViewModelImpl implements RightChevronButtonViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinConfirmationTracking confirmationTracking;

    @NotNull
    private final String contentDescription;
    private final Drawable icon;

    @NotNull
    private final ItinConfirmationFactoryUtil itinConfirmationUtil;

    @NotNull
    private final ItinConfirmationRepository repository;
    private final String text;

    @NotNull
    private final UDSTypographyViewModel titleViewModel;

    @NotNull
    private final WebViewLauncher webViewLauncher;

    public CarsCrossSellCardViewModelImpl(@NotNull StringSource stringSource, @NotNull IFetchResources resources, @NotNull ItinConfirmationTracking confirmationTracking, @NotNull ItinConfirmationRepository repository, @NotNull ItinConfirmationFactoryUtil itinConfirmationUtil, @NotNull WebViewLauncher webViewLauncher) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(confirmationTracking, "confirmationTracking");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(itinConfirmationUtil, "itinConfirmationUtil");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        this.confirmationTracking = confirmationTracking;
        this.repository = repository;
        this.itinConfirmationUtil = itinConfirmationUtil;
        this.webViewLauncher = webViewLauncher;
        this.contentDescription = stringSource.fetch(C9867R.string.rental_car_button_content_description);
        this.icon = resources.drawable(C18515R.drawable.icon__lob_cars);
        this.text = stringSource.fetch(C9867R.string.rental_car_message_desc);
        UDSTypographyAttrs heading300 = UDSTypographyHeadingStyle.INSTANCE.getHeading300();
        this.titleViewModel = new UDSTypographyViewModel(heading300.copy((49103 & 1) != 0 ? heading300.text : stringSource.fetch(C9867R.string.rental_car_message), (49103 & 2) != 0 ? heading300.contentDescription : null, (49103 & 4) != 0 ? heading300.style : 0, (49103 & 8) != 0 ? heading300.color : 0, (49103 & 16) != 0 ? heading300.paddingTop : null, (49103 & 32) != 0 ? heading300.maxLines : null, (49103 & 64) != 0 ? heading300.icon : null, (49103 & 128) != 0 ? heading300.iconSize : null, (49103 & 256) != 0 ? heading300.listContentType : null, (49103 & 512) != 0 ? heading300.iconRightPadding : null, (49103 & 1024) != 0 ? heading300.lineHeight : null, (49103 & 2048) != 0 ? heading300.listPosition : null, (49103 & 4096) != 0 ? heading300.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? heading300.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? heading300.accessibilityHeading : false, (49103 & 32768) != 0 ? heading300.textSelectable : false), null, 2, null);
    }

    @Override // com.expedia.bookings.itin.triplist.tripfolderoverview.rightchevronbutton.RightChevronButtonViewModel
    @NotNull
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.expedia.bookings.itin.triplist.tripfolderoverview.rightchevronbutton.RightChevronButtonViewModel
    public Drawable getIcon() {
        return this.icon;
    }

    @Override // com.expedia.bookings.itin.triplist.tripfolderoverview.rightchevronbutton.RightChevronButtonViewModel
    public String getText() {
        return this.text;
    }

    @Override // com.expedia.bookings.itin.triplist.tripfolderoverview.rightchevronbutton.RightChevronButtonViewModel
    @NotNull
    public UDSTypographyViewModel getTitleViewModel() {
        return this.titleViewModel;
    }

    @Override // com.expedia.bookings.itin.triplist.tripfolderoverview.rightchevronbutton.RightChevronButtonViewModel
    public void handleClickAction() {
        Destination destination;
        Itin itin = this.repository.getItin();
        if (itin != null) {
            ItinConfirmationFactoryUtil itinConfirmationFactoryUtil = this.itinConfirmationUtil;
            TripFolder folder = this.repository.getFolder();
            String carSearchDeepLinkUrl = itinConfirmationFactoryUtil.getCarSearchDeepLinkUrl(itin, (folder == null || (destination = folder.getDestination()) == null) ? null : destination.getDestinationName());
            if (carSearchDeepLinkUrl == null || carSearchDeepLinkUrl.length() == 0) {
                return;
            }
            this.webViewLauncher.launchCarWebViewActivity(carSearchDeepLinkUrl);
            this.confirmationTracking.trackCarsCrossSellCardClick();
        }
    }
}

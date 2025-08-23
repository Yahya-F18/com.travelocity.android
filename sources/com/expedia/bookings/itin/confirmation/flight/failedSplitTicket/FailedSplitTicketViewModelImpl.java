package com.expedia.bookings.itin.confirmation.flight.failedSplitTicket;

import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.deeplink.DeepLinkHandlerUtil;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.tripstore.data.Itin;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: FailedSplitTicketViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001a\u001a\u00020\u000fH\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/flight/failedSplitTicket/FailedSplitTicketViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/flight/failedSplitTicket/FailedSplitTicketViewModel;", "repository", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "deepLinkHandlerUtil", "Lcom/expedia/bookings/deeplink/DeepLinkHandlerUtil;", "uriProvider", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/deeplink/DeepLinkHandlerUtil;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "setBannerText", "Lkotlin/Function1;", "", "", "getSetBannerText", "()Lkotlin/jvm/functions/Function1;", "setSetBannerText", "(Lkotlin/jvm/functions/Function1;)V", "showRebookLink", "Lkotlin/Function0;", "getShowRebookLink", "()Lkotlin/jvm/functions/Function0;", "setShowRebookLink", "(Lkotlin/jvm/functions/Function0;)V", "onRebookLinkClicked", "bindView", "getRebookLink", "", "link", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FailedSplitTicketViewModelImpl implements FailedSplitTicketViewModel {
    public static final int $stable = 8;

    @NotNull
    private final DeepLinkHandlerUtil deepLinkHandlerUtil;

    @NotNull
    private final ItinConfirmationRepository repository;

    @NotNull
    private Function1<? super CharSequence, Unit> setBannerText;

    @NotNull
    private Function0<Unit> showRebookLink;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final UriProvider uriProvider;

    public FailedSplitTicketViewModelImpl(@NotNull ItinConfirmationRepository repository, @NotNull DeepLinkHandlerUtil deepLinkHandlerUtil, @NotNull UriProvider uriProvider, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(deepLinkHandlerUtil, "deepLinkHandlerUtil");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.repository = repository;
        this.deepLinkHandlerUtil = deepLinkHandlerUtil;
        this.uriProvider = uriProvider;
        this.stringSource = stringSource;
        this.setBannerText = new Function1() { // from class: com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FailedSplitTicketViewModelImpl.setBannerText$lambda$0((CharSequence) obj);
            }
        };
        this.showRebookLink = new Function0() { // from class: com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
    }

    private final String getRebookLink(String link) {
        return StringsKt.m130338m1(StringsKt.m130322e1(link, "href=", null, 2, null), " ", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setBannerText$lambda$0(CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketViewModel
    public void bindView() {
        Itin itin = this.repository.getItin();
        String bookingStatusMessage = itin != null ? itin.getBookingStatusMessage() : null;
        if (bookingStatusMessage != null) {
            if (getRebookLink(bookingStatusMessage).length() > 0) {
                getShowRebookLink().invoke();
            }
            getSetBannerText().invoke(StringsKt.m130356v1(this.stringSource.fromHtml(bookingStatusMessage)));
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketViewModel
    @NotNull
    public Function1<CharSequence, Unit> getSetBannerText() {
        return this.setBannerText;
    }

    @Override // com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketViewModel
    @NotNull
    public Function0<Unit> getShowRebookLink() {
        return this.showRebookLink;
    }

    @Override // com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketViewModel
    public void onRebookLinkClicked() {
        String bookingStatusMessage;
        Itin itin = this.repository.getItin();
        if (itin == null || (bookingStatusMessage = itin.getBookingStatusMessage()) == null) {
            return;
        }
        String rebookLink = getRebookLink(bookingStatusMessage);
        DeepLinkHandlerUtil.parseAndRouteDeeplink$default(this.deepLinkHandlerUtil, this.uriProvider.parse(rebookLink).getScheme(), rebookLink, null, false, null, false, 44, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketViewModel
    public void setSetBannerText(@NotNull Function1<? super CharSequence, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setBannerText = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketViewModel
    public void setShowRebookLink(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.showRebookLink = function0;
    }
}

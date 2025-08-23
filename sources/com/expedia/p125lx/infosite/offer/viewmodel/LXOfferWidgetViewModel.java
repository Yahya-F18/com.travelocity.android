package com.expedia.p125lx.infosite.offer.viewmodel;

import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.error.LXErrorViewModel;
import com.expedia.p125lx.infosite.offer.viewholder.ticket.data.TicketCheckoutInfo;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p707wk.ActivityOffer;
import sk.AndroidActivityDetailsActivityInfoQuery;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: LXOfferWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\nR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/lx/infosite/offer/viewmodel/LXOfferWidgetViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lvt3/b;", "", "Lwk/f5;", "getOffersOnSelectedDate", "()Lvt3/b;", "offersOnSelectedDate", "Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TicketCheckoutInfo;", "getTicketInfoForCheckout", "ticketInfoForCheckout", "Lvt3/a;", "Lorg/joda/time/LocalDate;", "getDateChangePublishSubject", "()Lvt3/a;", "dateChangePublishSubject", "Lsk/i$e0;", "getActivityPresentation", "()Lsk/i$e0;", "setActivityPresentation", "(Lsk/i$e0;)V", "activityPresentation", "Lcom/expedia/lx/error/LXErrorViewModel;", "getErrorViewModel", "()Lcom/expedia/lx/error/LXErrorViewModel;", "errorViewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXOfferWidgetViewModel {
    AndroidActivityDetailsActivityInfoQuery.Presentation getActivityPresentation();

    @NotNull
    C78331a<LocalDate> getDateChangePublishSubject();

    @NotNull
    LXErrorViewModel getErrorViewModel();

    @NotNull
    LXDependencySource getLxDependencySource();

    @NotNull
    C78332b<List<ActivityOffer>> getOffersOnSelectedDate();

    @NotNull
    C78332b<TicketCheckoutInfo> getTicketInfoForCheckout();

    void setActivityPresentation(AndroidActivityDetailsActivityInfoQuery.Presentation presentation);
}

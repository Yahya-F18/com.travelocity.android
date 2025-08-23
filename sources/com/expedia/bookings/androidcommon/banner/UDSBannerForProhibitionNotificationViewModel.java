package com.expedia.bookings.androidcommon.banner;

import bg.InlineNotification;
import bg.NotificationAction;
import bg.NotificationPhrase;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.bookings.tracking.ShoppingCustomerNotificationTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.google.gson.C19427e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import md0.NotificationOptionalContextInput;
import md0.af2;
import md0.sf2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p809zf.InlineNotificationQuery;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: UDSBannerForProhibitionNotificationViewModel.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010#R \u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/banner/UDSBannerForProhibitionNotificationViewModel;", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;", "notificationTracking", "Lbg/a;", "notificationParts", "Lvt3/a;", "Lmd0/ef2;", "customerNotificationOptionalContextSubject", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "notificationSpinnerService", "Lcom/google/gson/e;", "gson", "<init>", "(Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;Lbg/a;Lvt3/a;Lcom/expedia/bookings/services/NotificationSpinnerService;Lcom/google/gson/e;)V", "Lcom/expedia/bookings/androidcommon/banner/CoVidDataItem;", "getFormattedCovidDataItem", "()Lcom/expedia/bookings/androidcommon/banner/CoVidDataItem;", "getCovidData", "Lmd0/xx1;", "lob", "", "setLOB", "(Lmd0/xx1;)V", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "trackReferrerId", "(Ljava/lang/String;)V", "fetchPopupCustomerNotification", "()V", "Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;", "Lbg/a;", "Lvt3/a;", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "Lcom/google/gson/e;", "Lmd0/xx1;", "Lvt3/b;", "notificationPartsJsonSubject", "Lvt3/b;", "getNotificationPartsJsonSubject", "()Lvt3/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSBannerForProhibitionNotificationViewModel implements UDSBannerWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<NotificationOptionalContextInput> customerNotificationOptionalContextSubject;

    @NotNull
    private final C19427e gson;

    @NotNull
    private xx1 lob;

    @NotNull
    private final InlineNotification notificationParts;

    @NotNull
    private final C78332b<String> notificationPartsJsonSubject;

    @NotNull
    private final NotificationSpinnerService notificationSpinnerService;

    @NotNull
    private final ShoppingCustomerNotificationTracking notificationTracking;

    public UDSBannerForProhibitionNotificationViewModel(@NotNull ShoppingCustomerNotificationTracking notificationTracking, @NotNull InlineNotification notificationParts, @NotNull C78331a<NotificationOptionalContextInput> customerNotificationOptionalContextSubject, @NotNull NotificationSpinnerService notificationSpinnerService, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(notificationTracking, "notificationTracking");
        Intrinsics.checkNotNullParameter(notificationParts, "notificationParts");
        Intrinsics.checkNotNullParameter(customerNotificationOptionalContextSubject, "customerNotificationOptionalContextSubject");
        Intrinsics.checkNotNullParameter(notificationSpinnerService, "notificationSpinnerService");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.notificationTracking = notificationTracking;
        this.notificationParts = notificationParts;
        this.customerNotificationOptionalContextSubject = customerNotificationOptionalContextSubject;
        this.notificationSpinnerService = notificationSpinnerService;
        this.gson = gson;
        this.lob = xx1.f206411o;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.notificationPartsJsonSubject = c78332bM246056c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final CoVidDataItem getFormattedCovidDataItem() {
        CoVidLink[] coVidLinkArr;
        List<InlineNotification.Action1> listM28225a;
        InlineNotification.Action1 action1;
        NotificationAction notificationAction;
        NotificationAction.OnNotificationAnalytics onNotificationAnalytics;
        List<InlineNotification.Action1> listM28225a2;
        InlineNotification.Action1 action12;
        NotificationAction notificationAction2;
        NotificationAction.OnNotificationAnalytics onNotificationAnalytics2;
        List<InlineNotification.Action1> listM28225a3;
        InlineNotification.Action1 action13;
        NotificationAction notificationAction3;
        NotificationAction.OnNotificationAnalytics onNotificationAnalytics3;
        List<InlineNotification.Action1> listM28225a4;
        InlineNotification.Action1 action14;
        NotificationAction notificationAction4;
        NotificationAction.OnNotificationAnalytics onNotificationAnalytics4;
        InlineNotification.RevealAction revealAction;
        NotificationAction notificationAction5;
        NotificationAction.OnNotificationAnalytics onNotificationAnalytics5;
        InlineNotification.Body body;
        NotificationPhrase notificationPhrase;
        NotificationPhrase notificationPhrase2;
        CoVidLink coVidLink = null;
        if (this.notificationParts.getType() != sf2.f200739F) {
            return null;
        }
        InlineNotification.Title title = this.notificationParts.getTitle();
        String completeText = (title == null || (notificationPhrase2 = title.getNotificationPhrase()) == null) ? null : notificationPhrase2.getCompleteText();
        if (completeText == null) {
            completeText = "";
        }
        List<InlineNotification.Body> listM28205a = this.notificationParts.m28205a();
        String completeText2 = (listM28205a == null || (body = (InlineNotification.Body) CollectionsKt.firstOrNull(listM28205a)) == null || (notificationPhrase = body.getNotificationPhrase()) == null) ? null : notificationPhrase.getCompleteText();
        if (completeText2 == null) {
            completeText2 = "";
        }
        List<InlineNotification.RevealAction> listM28209e = this.notificationParts.m28209e();
        String referrerId = (listM28209e == null || (revealAction = (InlineNotification.RevealAction) CollectionsKt.firstOrNull(listM28209e)) == null || (notificationAction5 = revealAction.getNotificationAction()) == null || (onNotificationAnalytics5 = notificationAction5.getOnNotificationAnalytics()) == null) ? null : onNotificationAnalytics5.getReferrerId();
        List<InlineNotification.Link> listM28208d = this.notificationParts.m28208d();
        InlineNotification.Link link = listM28208d != null ? (InlineNotification.Link) CollectionsKt.firstOrNull(listM28208d) : null;
        String text = link != null ? link.getText() : null;
        if (text == null) {
            text = "";
        }
        CoVidLink coVidLink2 = new CoVidLink(text, String.valueOf(link != null ? link.getUri() : null), (link == null || (listM28225a4 = link.m28225a()) == null || (action14 = (InlineNotification.Action1) CollectionsKt.firstOrNull(listM28225a4)) == null || (notificationAction4 = action14.getNotificationAction()) == null || (onNotificationAnalytics4 = notificationAction4.getOnNotificationAnalytics()) == null) ? null : onNotificationAnalytics4.getReferrerId(), (link == null || (listM28225a3 = link.m28225a()) == null || (action13 = (InlineNotification.Action1) CollectionsKt.firstOrNull(listM28225a3)) == null || (notificationAction3 = action13.getNotificationAction()) == null || (onNotificationAnalytics3 = notificationAction3.getOnNotificationAnalytics()) == null) ? null : onNotificationAnalytics3.getDescription(), link != null ? link.getId() : null);
        List<InlineNotification.Link> listM28208d2 = this.notificationParts.m28208d();
        if ((listM28208d2 != null ? listM28208d2.size() : 0) > 1) {
            List<InlineNotification.Link> listM28208d3 = this.notificationParts.m28208d();
            InlineNotification.Link link2 = listM28208d3 != null ? listM28208d3.get(1) : null;
            String text2 = link2 != null ? link2.getText() : null;
            coVidLink = new CoVidLink(text2 == null ? "" : text2, String.valueOf(link2 != null ? link2.getUri() : null), (link2 == null || (listM28225a2 = link2.m28225a()) == null || (action12 = (InlineNotification.Action1) CollectionsKt.firstOrNull(listM28225a2)) == null || (notificationAction2 = action12.getNotificationAction()) == null || (onNotificationAnalytics2 = notificationAction2.getOnNotificationAnalytics()) == null) ? null : onNotificationAnalytics2.getReferrerId(), (link2 == null || (listM28225a = link2.m28225a()) == null || (action1 = (InlineNotification.Action1) CollectionsKt.firstOrNull(listM28225a)) == null || (notificationAction = action1.getNotificationAction()) == null || (onNotificationAnalytics = notificationAction.getOnNotificationAnalytics()) == null) ? null : onNotificationAnalytics.getDescription(), link2 != null ? link2.getId() : null);
        }
        if ((coVidLink2.getText().length() > 0) == true) {
            coVidLinkArr = new CoVidLink[]{coVidLink2};
            if (coVidLink != null) {
                if ((coVidLink.getText().length() > 0) != false) {
                    coVidLinkArr = new CoVidLink[]{coVidLink2, coVidLink};
                }
            }
        } else {
            coVidLinkArr = new CoVidLink[0];
        }
        return new CoVidDataItem(completeText, completeText2, referrerId, coVidLinkArr);
    }

    @Override // com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel
    public void fetchPopupCustomerNotification() {
        NotificationOptionalContextInput notificationOptionalContextInputM246049e = this.customerNotificationOptionalContextSubject.m246049e();
        if (notificationOptionalContextInputM246049e != null) {
            this.notificationSpinnerService.inlineNotification(xx1.f206408l, zl2.f207722r, notificationOptionalContextInputM246049e, af2.f187804q).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.banner.UDSBannerForProhibitionNotificationViewModel$fetchPopupCustomerNotification$1$1
                @Override // zs3.InterfaceC88517g
                public final void accept(C46469e<InlineNotificationQuery.Data> response) {
                    InlineNotificationQuery.Notification notification;
                    InlineNotificationQuery.InlineNotification inlineNotification;
                    InlineNotification inlineNotification2;
                    Intrinsics.checkNotNullParameter(response, "response");
                    InlineNotificationQuery.Data data = (InlineNotificationQuery.Data) response.data;
                    if (data == null || (notification = data.getNotification()) == null || (inlineNotification = notification.getInlineNotification()) == null || (inlineNotification2 = inlineNotification.getInlineNotification()) == null) {
                        return;
                    }
                    UDSBannerForProhibitionNotificationViewModel uDSBannerForProhibitionNotificationViewModel = this.this$0;
                    uDSBannerForProhibitionNotificationViewModel.getNotificationPartsJsonSubject().onNext(uDSBannerForProhibitionNotificationViewModel.gson.m53917x(inlineNotification2));
                }
            }, new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.banner.UDSBannerForProhibitionNotificationViewModel$fetchPopupCustomerNotification$1$2
                @Override // zs3.InterfaceC88517g
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }
            });
        }
    }

    @Override // com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel
    public CoVidDataItem getCovidData() {
        return getFormattedCovidDataItem();
    }

    @Override // com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel
    @NotNull
    public C78332b<String> getNotificationPartsJsonSubject() {
        return this.notificationPartsJsonSubject;
    }

    @Override // com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel
    public void setLOB(@NotNull xx1 lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        this.lob = lob;
    }

    @Override // com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel
    public void trackReferrerId(@NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        this.notificationTracking.trackReferrerId(referrerId);
    }
}

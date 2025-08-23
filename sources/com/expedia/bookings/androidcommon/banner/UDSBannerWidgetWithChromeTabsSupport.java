package com.expedia.bookings.androidcommon.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.expedia.android.design.component.UDSBanner;
import com.expedia.bookings.androidcommon.banner.notificationsPopup.LinkId;
import com.expedia.bookings.androidcommon.banner.notificationsPopup.NotificationsPopupActivityUtil;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: UDSBannerWidgetWithChromeTabsSupport.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001a\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0017H\u0002R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetWithChromeTabsSupport;", "Lcom/expedia/android/design/component/UDSBanner;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "setupWidget", "", "coVidDataItem", "Lcom/expedia/bookings/androidcommon/banner/CoVidDataItem;", "setUpLinks", "primaryLink", "Lcom/expedia/bookings/androidcommon/banner/CoVidLink;", "secondaryLink", "setLinkClickAction", "link", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UDSBannerWidgetWithChromeTabsSupport extends UDSBanner {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(UDSBannerWidgetWithChromeTabsSupport.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSBannerWidgetWithChromeTabsSupport(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewModel = new NotNullObservableProperty<UDSBannerWidgetViewModel>() { // from class: com.expedia.bookings.androidcommon.banner.UDSBannerWidgetWithChromeTabsSupport$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(UDSBannerWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                UDSBannerWidgetViewModel uDSBannerWidgetViewModel = newValue;
                CoVidDataItem covidData = this.this$0.getViewModel().getCovidData();
                if (covidData == null) {
                    this.this$0.setVisibility(8);
                } else {
                    this.this$0.setupWidget(covidData);
                    this.this$0.setVisibility(0);
                    String revealReferrerId = covidData.getRevealReferrerId();
                    if (revealReferrerId != null) {
                        this.this$0.getViewModel().trackReferrerId(revealReferrerId);
                    }
                }
                C78332b<String> notificationPartsJsonSubject = uDSBannerWidgetViewModel.getNotificationPartsJsonSubject();
                final Context context2 = context;
                notificationPartsJsonSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.banner.UDSBannerWidgetWithChromeTabsSupport$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        NotificationsPopupActivityUtil notificationsPopupActivityUtil = NotificationsPopupActivityUtil.INSTANCE;
                        Intrinsics.m123812g(str);
                        notificationsPopupActivityUtil.launchActivity(str, context2);
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLinkClickAction(CoVidLink link) {
        if (Intrinsics.m123810e(link.getId(), LinkId.POPUP.getString())) {
            getViewModel().fetchPopupCustomerNotification();
        } else {
            ChromeTabsHelper chromeTabsHelper = new ChromeTabsHelper(link.getUrl());
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            chromeTabsHelper.showInfoInChromeTab(context);
        }
        String referrerId = link.getReferrerId();
        if (referrerId != null) {
            getViewModel().trackReferrerId(referrerId);
        }
    }

    public static /* synthetic */ void setUpLinks$default(UDSBannerWidgetWithChromeTabsSupport uDSBannerWidgetWithChromeTabsSupport, CoVidLink coVidLink, CoVidLink coVidLink2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            coVidLink2 = null;
        }
        uDSBannerWidgetWithChromeTabsSupport.setUpLinks(coVidLink, coVidLink2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupWidget(CoVidDataItem coVidDataItem) {
        setHeading(coVidDataItem.getTitle());
        setBody(coVidDataItem.getDescription());
        if (coVidDataItem.getCtaLink().length == 0) {
            setBottomLink("");
            setBottomLinkSecondary("");
        } else {
            setBottomLink(coVidDataItem.getCtaLink()[0].getText());
            setBottomLinkSecondary(coVidDataItem.getCtaLink().length > 1 ? coVidDataItem.getCtaLink()[1].getText() : "");
            setUpLinks(coVidDataItem.getCtaLink()[0], coVidDataItem.getCtaLink().length > 1 ? coVidDataItem.getCtaLink()[1] : null);
        }
    }

    @NotNull
    public final UDSBannerWidgetViewModel getViewModel() {
        return (UDSBannerWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setUpLinks(@NotNull final CoVidLink primaryLink, final CoVidLink secondaryLink) {
        Intrinsics.checkNotNullParameter(primaryLink, "primaryLink");
        setBottomLinkClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.banner.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47388d.setLinkClickAction(primaryLink);
            }
        });
        if (secondaryLink != null) {
            setBottomLinkSecondaryClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.banner.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f47390d.setLinkClickAction(secondaryLink);
                }
            });
        }
    }

    public final void setViewModel(@NotNull UDSBannerWidgetViewModel uDSBannerWidgetViewModel) {
        Intrinsics.checkNotNullParameter(uDSBannerWidgetViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], uDSBannerWidgetViewModel);
    }
}

package com.expedia.bookings.androidcommon.banner.notificationsPopup;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.design.component.UDSLink;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.banner.travelAlerts.TravelAlertViewModel;
import com.expedia.bookings.androidcommon.extensions.TextViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationsPopupTravelAlertView.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\tR\u001b\u0010\u000f\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012R+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupTravelAlertView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "heading", "Lcom/eg/android/ui/components/TextView;", "getHeading", "()Lcom/eg/android/ui/components/TextView;", "heading$delegate", "Lkotlin/properties/ReadOnlyProperty;", "description", "getDescription", "description$delegate", "link", "Lcom/expedia/android/design/component/UDSLink;", "getLink", "()Lcom/expedia/android/design/component/UDSLink;", "link$delegate", "<set-?>", "Lcom/expedia/bookings/androidcommon/banner/travelAlerts/TravelAlertViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/androidcommon/banner/travelAlerts/TravelAlertViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/banner/travelAlerts/TravelAlertViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class NotificationsPopupTravelAlertView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(NotificationsPopupTravelAlertView.class, "heading", "getHeading()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(NotificationsPopupTravelAlertView.class, "description", "getDescription()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(NotificationsPopupTravelAlertView.class, "link", "getLink()Lcom/expedia/android/design/component/UDSLink;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(NotificationsPopupTravelAlertView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/banner/travelAlerts/TravelAlertViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: description$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty description;

    /* renamed from: heading$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty heading;

    /* renamed from: link$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty link;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsPopupTravelAlertView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.heading = KotterKnifeKt.bindView(this, C10001R.id.heading);
        this.description = KotterKnifeKt.bindView(this, C10001R.id.description);
        this.link = KotterKnifeKt.bindView(this, C10001R.id.link);
        this.viewModel = new NotNullObservableProperty<TravelAlertViewModel>() { // from class: com.expedia.bookings.androidcommon.banner.notificationsPopup.NotificationsPopupTravelAlertView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(TravelAlertViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final TravelAlertViewModel travelAlertViewModel = newValue;
                TextViewExtensionsKt.setTextAndVisibility(this.this$0.getHeading(), travelAlertViewModel.getAlertHeadingText());
                TextViewExtensionsKt.setTextAndVisibility(this.this$0.getDescription(), travelAlertViewModel.getAlertDescriptionText());
                this.this$0.getLink().setTextAndVisibility(travelAlertViewModel.getAlertButtonText());
                this.this$0.getLink().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.banner.notificationsPopup.NotificationsPopupTravelAlertView$viewModel$2$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        travelAlertViewModel.onButtonClick();
                    }
                });
            }
        };
        View.inflate(context, C10001R.layout.notifications_popup_travel_alert, this);
    }

    @NotNull
    public final TextView getDescription() {
        return (TextView) this.description.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getHeading() {
        return (TextView) this.heading.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final UDSLink getLink() {
        return (UDSLink) this.link.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TravelAlertViewModel getViewModel() {
        return (TravelAlertViewModel) this.viewModel.getValue(this, $$delegatedProperties[3]);
    }

    public final void setViewModel(@NotNull TravelAlertViewModel travelAlertViewModel) {
        Intrinsics.checkNotNullParameter(travelAlertViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[3], travelAlertViewModel);
    }
}

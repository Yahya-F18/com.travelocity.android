package com.expedia.hotels.infosite.details.content.topamenities;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: HotelDetailTopAmenitiesView.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR!\u0010\u0014\u001a\u00020\u00018FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R!\u0010\u001a\u001a\u00020\u00158FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u0012\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018R!\u0010 \u001a\u00020\u001b8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0010\u0012\u0004\b\u001f\u0010\u000e\u001a\u0004\b\u001d\u0010\u001eR!\u0010$\u001a\u00020\u00018FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b!\u0010\u0010\u0012\u0004\b#\u0010\u000e\u001a\u0004\b\"\u0010\u0012R!\u0010(\u001a\u00020\u00158FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0010\u0012\u0004\b'\u0010\u000e\u001a\u0004\b&\u0010\u0018R!\u0010,\u001a\u00020\u00158FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b)\u0010\u0010\u0012\u0004\b+\u0010\u000e\u001a\u0004\b*\u0010\u0018R!\u00102\u001a\u00020-8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b.\u0010\u0010\u0012\u0004\b1\u0010\u000e\u001a\u0004\b/\u00100R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0010\u001a\u0004\b5\u00106R \u00109\u001a\u0002088\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u0010:\u0012\u0004\b=\u0010\u000e\u001a\u0004\b;\u0010<¨\u0006>"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/content/topamenities/HotelDetailTopAmenitiesView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/hotels/infosite/details/content/topamenities/HotelDetailTopAmenitiesViewModel;", "viewModel", "", "bindViewModel", "(Lcom/expedia/hotels/infosite/details/content/topamenities/HotelDetailTopAmenitiesViewModel;)V", "onDestroy", "()V", "leftContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getLeftContainer", "()Landroid/widget/LinearLayout;", "getLeftContainer$annotations", "leftContainer", "Lcom/eg/android/ui/components/TextView;", "leftFreeCancelTextView$delegate", "getLeftFreeCancelTextView", "()Lcom/eg/android/ui/components/TextView;", "getLeftFreeCancelTextView$annotations", "leftFreeCancelTextView", "Landroid/view/View;", "leftRightHorizontalDivider$delegate", "getLeftRightHorizontalDivider", "()Landroid/view/View;", "getLeftRightHorizontalDivider$annotations", "leftRightHorizontalDivider", "rightContainer$delegate", "getRightContainer", "getRightContainer$annotations", "rightContainer", "rightEtpTextView$delegate", "getRightEtpTextView", "getRightEtpTextView$annotations", "rightEtpTextView", "rightNoCCTextView$delegate", "getRightNoCCTextView", "getRightNoCCTextView$annotations", "rightNoCCTextView", "Landroid/widget/ImageView;", "rightInfoIcon$delegate", "getRightInfoIcon", "()Landroid/widget/ImageView;", "getRightInfoIcon$annotations", "rightInfoIcon", "Landroidx/constraintlayout/widget/ConstraintLayout;", "etpContainer$delegate", "getEtpContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "etpContainer", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "getCompositeDisposable$annotations", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelDetailTopAmenitiesView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelDetailTopAmenitiesView.class, "leftContainer", "getLeftContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailTopAmenitiesView.class, "leftFreeCancelTextView", "getLeftFreeCancelTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailTopAmenitiesView.class, "leftRightHorizontalDivider", "getLeftRightHorizontalDivider()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailTopAmenitiesView.class, "rightContainer", "getRightContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailTopAmenitiesView.class, "rightEtpTextView", "getRightEtpTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailTopAmenitiesView.class, "rightNoCCTextView", "getRightNoCCTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailTopAmenitiesView.class, "rightInfoIcon", "getRightInfoIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailTopAmenitiesView.class, "etpContainer", "getEtpContainer()Landroidx/constraintlayout/widget/ConstraintLayout;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: etpContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty etpContainer;

    /* renamed from: leftContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty leftContainer;

    /* renamed from: leftFreeCancelTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty leftFreeCancelTextView;

    /* renamed from: leftRightHorizontalDivider$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty leftRightHorizontalDivider;

    /* renamed from: rightContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rightContainer;

    /* renamed from: rightEtpTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rightEtpTextView;

    /* renamed from: rightInfoIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rightInfoIcon;

    /* renamed from: rightNoCCTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rightNoCCTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelDetailTopAmenitiesView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.leftContainer = KotterKnifeKt.bindView(this, C15181R.id.left_container);
        this.leftFreeCancelTextView = KotterKnifeKt.bindView(this, C15181R.id.left_free_cancel_text_view);
        this.leftRightHorizontalDivider = KotterKnifeKt.bindView(this, C15181R.id.left_right_horizontal_divider);
        this.rightContainer = KotterKnifeKt.bindView(this, C15181R.id.right_container);
        this.rightEtpTextView = KotterKnifeKt.bindView(this, C15181R.id.etp_text_view);
        this.rightNoCCTextView = KotterKnifeKt.bindView(this, C15181R.id.no_cc_text_view);
        this.rightInfoIcon = KotterKnifeKt.bindView(this, C15181R.id.right_info_icon);
        this.etpContainer = KotterKnifeKt.bindView(this, C15181R.id.etp_container);
        this.compositeDisposable = new C83961b();
        View.inflate(context, C15181R.layout.hotel_detail_top_amenities_view, this);
    }

    private final ConstraintLayout getEtpContainer() {
        return (ConstraintLayout) this.etpContainer.getValue(this, $$delegatedProperties[7]);
    }

    public final void bindViewModel(@NotNull HotelDetailTopAmenitiesViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.compositeDisposable.m264282e();
        ViewExtensionsKt.setVisibility(this, true);
        InterfaceC83962c interfaceC83962cSubscribeVisibility = ObservableViewExtensionsKt.subscribeVisibility(viewModel.getWholeViewVisibilitySubject(), this);
        InterfaceC83962c interfaceC83962cSubscribeVisibility2 = ObservableViewExtensionsKt.subscribeVisibility(viewModel.getLeftContainerVisibilitySubject(), getLeftContainer());
        InterfaceC83962c interfaceC83962cSubscribe = viewModel.getLeftContainerGravitySubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.topamenities.HotelDetailTopAmenitiesView$bindViewModel$leftContainerGravityDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                this.this$0.getLeftContainer().setGravity(num.intValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribeVisibility3 = ObservableViewExtensionsKt.subscribeVisibility(viewModel.getLeftFreeCancelTextViewVisibilitySubject(), getLeftFreeCancelTextView());
        InterfaceC83962c interfaceC83962cSubscribeVisibility4 = ObservableViewExtensionsKt.subscribeVisibility(viewModel.getDividerVisibilitySubject(), getLeftRightHorizontalDivider());
        InterfaceC83962c interfaceC83962cSubscribeVisibility5 = ObservableViewExtensionsKt.subscribeVisibility(viewModel.getRightContainerVisibilitySubject(), getRightContainer());
        InterfaceC83962c interfaceC83962cSubscribe2 = viewModel.getRightContainerGravitySubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.topamenities.HotelDetailTopAmenitiesView$bindViewModel$rightContainerGravityDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                this.this$0.getRightContainer().setGravity(num.intValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribeVisibility6 = ObservableViewExtensionsKt.subscribeVisibility(viewModel.getRightNoCCTextViewVisibilitySubject(), getRightNoCCTextView());
        InterfaceC83962c interfaceC83962cSubscribeVisibility7 = ObservableViewExtensionsKt.subscribeVisibility(viewModel.getRightEtpTextViewVisibilitySubject(), getRightEtpTextView());
        InterfaceC83962c interfaceC83962cSubscribeVisibility8 = ObservableViewExtensionsKt.subscribeVisibility(viewModel.getRightInfoIconVisibilitySubject(), getRightInfoIcon());
        InterfaceC83962c interfaceC83962cSubscribeText = ObservableViewExtensionsKt.subscribeText(viewModel.getRightEtpTextViewStringSubject(), getRightEtpTextView());
        ViewOnClickExtensionsKt.subscribeOnClick(getEtpContainer(), viewModel.getEtpClickedObserver());
        this.compositeDisposable.m264281d(interfaceC83962cSubscribeVisibility, interfaceC83962cSubscribeVisibility2, interfaceC83962cSubscribe, interfaceC83962cSubscribeVisibility3, interfaceC83962cSubscribeVisibility4, interfaceC83962cSubscribeVisibility6, interfaceC83962cSubscribeVisibility5, interfaceC83962cSubscribe2, interfaceC83962cSubscribeVisibility7, interfaceC83962cSubscribeVisibility8, interfaceC83962cSubscribeText);
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final LinearLayout getLeftContainer() {
        return (LinearLayout) this.leftContainer.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TextView getLeftFreeCancelTextView() {
        return (TextView) this.leftFreeCancelTextView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final View getLeftRightHorizontalDivider() {
        return (View) this.leftRightHorizontalDivider.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final LinearLayout getRightContainer() {
        return (LinearLayout) this.rightContainer.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getRightEtpTextView() {
        return (TextView) this.rightEtpTextView.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final ImageView getRightInfoIcon() {
        return (ImageView) this.rightInfoIcon.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final TextView getRightNoCCTextView() {
        return (TextView) this.rightNoCCTextView.getValue(this, $$delegatedProperties[5]);
    }

    public final void onDestroy() {
        this.compositeDisposable.dispose();
    }

    public static /* synthetic */ void getCompositeDisposable$annotations() {
    }

    public static /* synthetic */ void getLeftContainer$annotations() {
    }

    public static /* synthetic */ void getLeftFreeCancelTextView$annotations() {
    }

    public static /* synthetic */ void getLeftRightHorizontalDivider$annotations() {
    }

    public static /* synthetic */ void getRightContainer$annotations() {
    }

    public static /* synthetic */ void getRightEtpTextView$annotations() {
    }

    public static /* synthetic */ void getRightInfoIcon$annotations() {
    }

    public static /* synthetic */ void getRightNoCCTextView$annotations() {
    }
}

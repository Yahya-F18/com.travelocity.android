package com.expedia.bookings.reviews.recycler.adapter;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.DialogInterfaceC1561c;
import com.expedia.android.design.component.UDSMoreInfoTrigger;
import com.expedia.android.design.component.UDSProgressBar;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.recycler.viewHolder.EGViewHolder;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.data.hotels.DialogButton;
import com.expedia.bookings.data.hotels.HeaderData;
import com.expedia.bookings.data.hotels.MoreInfo;
import com.expedia.bookings.data.hotels.ProgressBarData;
import com.expedia.bookings.data.hotels.ViewHolderData;
import com.expedia.bookings.reviews.view.ReviewDisclaimerPopUp;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.p063eg.android.p064ui.components.TextView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: ReviewsHeaderViewHolder.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R\u001b\u0010%\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u001cR\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010)R\u001b\u0010-\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u001a\u001a\u0004\b,\u0010\u0014R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewHolder;", "Lcom/expedia/bookings/androidcommon/recycler/viewHolder/EGViewHolder;", "Landroid/view/View;", "root", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewModel;", "viewModel", "<init>", "(Landroid/view/View;Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewModel;)V", "Lcom/expedia/bookings/data/hotels/MoreInfo;", "moreInfo", "", "setReviewCount", "(Lcom/expedia/bookings/data/hotels/MoreInfo;)V", "showAlertDialogWithMessage", "Lcom/expedia/bookings/data/hotels/ViewHolderData;", "viewHolderData", "bindData", "(Lcom/expedia/bookings/data/hotels/ViewHolderData;)V", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewModel;", "getViewModel", "()Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewModel;", "Lcom/eg/android/ui/components/TextView;", "headingTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getHeadingTextView", "()Lcom/eg/android/ui/components/TextView;", "headingTextView", "Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", "moreInfoTrigger$delegate", "getMoreInfoTrigger", "()Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", "moreInfoTrigger", "reviewCountTextView$delegate", "getReviewCountTextView", "reviewCountTextView", "Landroid/widget/LinearLayout;", "progressBarContainer$delegate", "getProgressBarContainer", "()Landroid/widget/LinearLayout;", "progressBarContainer", "headerSectionDivider$delegate", "getHeaderSectionDivider", "headerSectionDivider", "Lcom/expedia/bookings/reviews/view/ReviewDisclaimerPopUp;", "reviewDisclaimerPopUpView$delegate", "Lkotlin/Lazy;", "getReviewDisclaimerPopUpView", "()Lcom/expedia/bookings/reviews/view/ReviewDisclaimerPopUp;", "reviewDisclaimerPopUpView", "Landroidx/appcompat/app/c;", "reviewDisclaimerAlert$delegate", "getReviewDisclaimerAlert", "()Landroidx/appcompat/app/c;", "reviewDisclaimerAlert", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class ReviewsHeaderViewHolder extends EGViewHolder {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ReviewsHeaderViewHolder.class, "headingTextView", "getHeadingTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ReviewsHeaderViewHolder.class, "moreInfoTrigger", "getMoreInfoTrigger()Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", 0)), Reflection.m123848l(new PropertyReference1Impl(ReviewsHeaderViewHolder.class, "reviewCountTextView", "getReviewCountTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ReviewsHeaderViewHolder.class, "progressBarContainer", "getProgressBarContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(ReviewsHeaderViewHolder.class, "headerSectionDivider", "getHeaderSectionDivider()Landroid/view/View;", 0))};
    public static final int $stable = 8;

    /* renamed from: headerSectionDivider$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty headerSectionDivider;

    /* renamed from: headingTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty headingTextView;

    /* renamed from: moreInfoTrigger$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty moreInfoTrigger;

    /* renamed from: progressBarContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty progressBarContainer;

    /* renamed from: reviewCountTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty reviewCountTextView;

    /* renamed from: reviewDisclaimerAlert$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy reviewDisclaimerAlert;

    /* renamed from: reviewDisclaimerPopUpView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy reviewDisclaimerPopUpView;

    @NotNull
    private final View root;

    @NotNull
    private final ReviewsHeaderViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewsHeaderViewHolder(@NotNull View root, @NotNull ReviewsHeaderViewModel viewModel) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.root = root;
        this.viewModel = viewModel;
        this.headingTextView = KotterKnifeKt.bindView(this, C10001R.id.guest_rating_text_view);
        this.moreInfoTrigger = KotterKnifeKt.bindView(this, C10001R.id.review_count_and_disclaimer_container);
        this.reviewCountTextView = KotterKnifeKt.bindView(this, C10001R.id.review_count_without_disclaimer);
        this.progressBarContainer = KotterKnifeKt.bindView(this, C10001R.id.reviews_bar_rating_view);
        this.headerSectionDivider = KotterKnifeKt.bindView(this, C10001R.id.header_section_divider);
        this.reviewDisclaimerPopUpView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.reviews.recycler.adapter.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewsHeaderViewHolder.reviewDisclaimerPopUpView_delegate$lambda$0(this.f48969d);
            }
        });
        this.reviewDisclaimerAlert = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.reviews.recycler.adapter.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewsHeaderViewHolder.reviewDisclaimerAlert_delegate$lambda$1(this.f48970d);
            }
        });
    }

    private final View getHeaderSectionDivider() {
        return (View) this.headerSectionDivider.getValue(this, $$delegatedProperties[4]);
    }

    private final TextView getHeadingTextView() {
        return (TextView) this.headingTextView.getValue(this, $$delegatedProperties[0]);
    }

    private final UDSMoreInfoTrigger getMoreInfoTrigger() {
        return (UDSMoreInfoTrigger) this.moreInfoTrigger.getValue(this, $$delegatedProperties[1]);
    }

    private final LinearLayout getProgressBarContainer() {
        return (LinearLayout) this.progressBarContainer.getValue(this, $$delegatedProperties[3]);
    }

    private final TextView getReviewCountTextView() {
        return (TextView) this.reviewCountTextView.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DialogInterfaceC1561c getReviewDisclaimerAlert() {
        return (DialogInterfaceC1561c) this.reviewDisclaimerAlert.getValue();
    }

    private final ReviewDisclaimerPopUp getReviewDisclaimerPopUpView() {
        return (ReviewDisclaimerPopUp) this.reviewDisclaimerPopUpView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DialogInterfaceC1561c reviewDisclaimerAlert_delegate$lambda$1(ReviewsHeaderViewHolder reviewsHeaderViewHolder) {
        Context context = reviewsHeaderViewHolder.root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setView((View) reviewsHeaderViewHolder.getReviewDisclaimerPopUpView());
        uDSAlertDialogBuilder.setCancelable(true);
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        return dialogInterfaceC1561cCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReviewDisclaimerPopUp reviewDisclaimerPopUpView_delegate$lambda$0(ReviewsHeaderViewHolder reviewsHeaderViewHolder) {
        Context context = reviewsHeaderViewHolder.root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ReviewDisclaimerPopUp reviewDisclaimerPopUp = new ReviewDisclaimerPopUp(context, null);
        reviewDisclaimerPopUp.setViewModel(reviewsHeaderViewHolder.viewModel.getReviewDisclaimerPopUpViewModel());
        return reviewDisclaimerPopUp;
    }

    private final void setReviewCount(final MoreInfo moreInfo) {
        getMoreInfoTrigger().setVisibility(8);
        getReviewCountTextView().setVisibility(8);
        String disclaimerText = moreInfo.getDisclaimerText();
        if (disclaimerText == null || StringsKt.m130339n0(disclaimerText)) {
            TextViewExtensionsKt.setTextAndVisibility(getReviewCountTextView(), moreInfo.getText());
            return;
        }
        UDSMoreInfoTrigger moreInfoTrigger = getMoreInfoTrigger();
        moreInfoTrigger.setVisibility(0);
        moreInfoTrigger.setText(moreInfo.getText());
        String accessibilityText = moreInfo.getAccessibilityText();
        if (accessibilityText != null) {
            moreInfoTrigger.setContentDescription(this.viewModel.getMoreInfoTriggerAccessibilityText(accessibilityText));
        }
        C78332b<List<DialogButton>> reviewDisclaimerButtonStream = getReviewDisclaimerPopUpView().getViewModel().getReviewDisclaimerButtonStream();
        List<DialogButton> disclaimerDialogButtons = moreInfo.getDisclaimerDialogButtons();
        if (disclaimerDialogButtons == null) {
            disclaimerDialogButtons = C41063f.m123527n();
        }
        reviewDisclaimerButtonStream.onNext(disclaimerDialogButtons);
        C78332b<String> reviewDisclaimerMessageStream = getReviewDisclaimerPopUpView().getViewModel().getReviewDisclaimerMessageStream();
        String disclaimerText2 = moreInfo.getDisclaimerText();
        if (disclaimerText2 == null) {
            disclaimerText2 = "";
        }
        reviewDisclaimerMessageStream.onNext(disclaimerText2);
        moreInfoTrigger.setMoreInfoTriggerClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.reviews.recycler.adapter.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewsHeaderViewHolder.setReviewCount$lambda$6$lambda$5(this.f48971d, moreInfo, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setReviewCount$lambda$6$lambda$5(ReviewsHeaderViewHolder reviewsHeaderViewHolder, MoreInfo moreInfo, View view) {
        reviewsHeaderViewHolder.viewModel.trackClickEvent(moreInfo.getTriggerClickAnalytics());
        reviewsHeaderViewHolder.showAlertDialogWithMessage(moreInfo);
    }

    private final void showAlertDialogWithMessage(final MoreInfo moreInfo) {
        getReviewDisclaimerAlert().show();
        getReviewDisclaimerPopUpView().getViewModel().getReviewDialogButtonClickStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewHolder.showAlertDialogWithMessage.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                Intrinsics.m123812g(str);
                if (str.length() == 0) {
                    ReviewsHeaderViewHolder.this.getViewModel().trackClickEvent(moreInfo.getDialogCloseAnalytics());
                } else {
                    ChromeTabsHelper chromeTabsHelper = new ChromeTabsHelper(str);
                    Context context = ReviewsHeaderViewHolder.this.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    chromeTabsHelper.showInfoInChromeTab(context);
                }
                ReviewsHeaderViewHolder.this.getReviewDisclaimerAlert().dismiss();
            }
        });
    }

    @Override // com.expedia.bookings.androidcommon.recycler.viewHolder.EGViewHolder
    public void bindData(ViewHolderData viewHolderData) {
        if (viewHolderData instanceof HeaderData) {
            HeaderData headerData = (HeaderData) viewHolderData;
            TextViewExtensionsKt.setTextAndVisibility(getHeadingTextView(), headerData.getHeading());
            setReviewCount(headerData.getMoreInfo());
            getProgressBarContainer().removeAllViews();
            getHeaderSectionDivider().setVisibility(headerData.getProgressBars() != null ? 0 : 8);
            List<ProgressBarData> progressBars = headerData.getProgressBars();
            if (progressBars != null) {
                for (ProgressBarData progressBarData : progressBars) {
                    LinearLayout progressBarContainer = getProgressBarContainer();
                    Context context = this.root.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    UDSProgressBar uDSProgressBar = new UDSProgressBar(context, null);
                    uDSProgressBar.setLabel(progressBarData.getLabel());
                    uDSProgressBar.setValue(progressBarData.getValue());
                    uDSProgressBar.setPercentage(progressBarData.getPercentage());
                    progressBarContainer.addView(uDSProgressBar);
                }
            }
        }
    }

    @NotNull
    public final View getRoot() {
        return this.root;
    }

    @NotNull
    public final ReviewsHeaderViewModel getViewModel() {
        return this.viewModel;
    }
}

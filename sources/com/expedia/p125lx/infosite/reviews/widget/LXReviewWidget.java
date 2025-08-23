package com.expedia.p125lx.infosite.reviews.widget;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.component.UDSMoreInfoTrigger;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.data.UDSLinkAttrs;
import com.expedia.bookings.data.hotels.DialogButton;
import com.expedia.bookings.data.hotels.MoreInfo;
import com.expedia.bookings.reviews.view.ReviewDisclaimerPopUp;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.p125lx.C16007R;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXReviewWidget.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R+\u0010.\u001a\u00020&2\u0006\u0010'\u001a\u00020&8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/widget/LXReviewWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "showAlertDialogueWithDisclaimerContent", "()V", "Lcom/eg/android/ui/components/TextView;", "recommendationScoreTextView3pEnabled$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getRecommendationScoreTextView3pEnabled", "()Lcom/eg/android/ui/components/TextView;", "recommendationScoreTextView3pEnabled", "Lcom/expedia/android/design/component/UDSLink;", "seeAllReviewText3pEnabled$delegate", "getSeeAllReviewText3pEnabled", "()Lcom/expedia/android/design/component/UDSLink;", "seeAllReviewText3pEnabled", "Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", "reviewCountAndDisclaimer3pEnabled$delegate", "getReviewCountAndDisclaimer3pEnabled", "()Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", "reviewCountAndDisclaimer3pEnabled", "Lcom/expedia/bookings/reviews/view/ReviewDisclaimerPopUp;", "lxReviewDisclaimerPopUpView$delegate", "Lkotlin/Lazy;", "getLxReviewDisclaimerPopUpView", "()Lcom/expedia/bookings/reviews/view/ReviewDisclaimerPopUp;", "lxReviewDisclaimerPopUpView", "Landroidx/appcompat/app/c;", "lxReviewDisclaimerAlert$delegate", "getLxReviewDisclaimerAlert", "()Landroidx/appcompat/app/c;", "lxReviewDisclaimerAlert", "Lcom/expedia/lx/infosite/reviews/widget/ILXReviewWidgetViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/infosite/reviews/widget/ILXReviewWidgetViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/reviews/widget/ILXReviewWidgetViewModel;)V", "viewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXReviewWidget extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXReviewWidget.class, "recommendationScoreTextView3pEnabled", "getRecommendationScoreTextView3pEnabled()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXReviewWidget.class, "seeAllReviewText3pEnabled", "getSeeAllReviewText3pEnabled()Lcom/expedia/android/design/component/UDSLink;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXReviewWidget.class, "reviewCountAndDisclaimer3pEnabled", "getReviewCountAndDisclaimer3pEnabled()Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXReviewWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/reviews/widget/ILXReviewWidgetViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: lxReviewDisclaimerAlert$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxReviewDisclaimerAlert;

    /* renamed from: lxReviewDisclaimerPopUpView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxReviewDisclaimerPopUpView;

    /* renamed from: recommendationScoreTextView3pEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recommendationScoreTextView3pEnabled;

    /* renamed from: reviewCountAndDisclaimer3pEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty reviewCountAndDisclaimer3pEnabled;

    /* renamed from: seeAllReviewText3pEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty seeAllReviewText3pEnabled;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXReviewWidget(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.recommendationScoreTextView3pEnabled = KotterKnifeKt.bindView(this, C16007R.id.recommendation_score_3p_enabled);
        this.seeAllReviewText3pEnabled = KotterKnifeKt.bindView(this, C16007R.id.see_all_reviews_link_3p_enabled);
        this.reviewCountAndDisclaimer3pEnabled = KotterKnifeKt.bindView(this, C16007R.id.review_count_and_disclaimer_3p_enabled);
        this.lxReviewDisclaimerPopUpView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.reviews.widget.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXReviewWidget.lxReviewDisclaimerPopUpView_delegate$lambda$0(context, this);
            }
        });
        this.lxReviewDisclaimerAlert = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.reviews.widget.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXReviewWidget.lxReviewDisclaimerAlert_delegate$lambda$1(context, this);
            }
        });
        View.inflate(context, C16007R.layout.lx_review_widget, this);
        this.viewModel = new NotNullObservableProperty<ILXReviewWidgetViewModel>() { // from class: com.expedia.lx.infosite.reviews.widget.LXReviewWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ILXReviewWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                ILXReviewWidgetViewModel iLXReviewWidgetViewModel = newValue;
                this.this$0.getRecommendationScoreTextView3pEnabled().setVisibility(8);
                this.this$0.getSeeAllReviewText3pEnabled().setVisibility(8);
                this.this$0.getReviewCountAndDisclaimer3pEnabled().setVisibility(8);
                ObservableViewExtensionsKt.subscribeTextAndVisibility(iLXReviewWidgetViewModel.getRecommendationScoreTextStream(), this.this$0.getRecommendationScoreTextView3pEnabled());
                ObservableViewExtensionsKt.subscribeContentDescription(iLXReviewWidgetViewModel.getRecommendatiionRating3pContentDescription(), this.this$0.getRecommendationScoreTextView3pEnabled());
                C78332b<MoreInfo> reviewCountAndDisclaimerStream = iLXReviewWidgetViewModel.getReviewCountAndDisclaimerStream();
                final LXReviewWidget lXReviewWidget = this.this$0;
                reviewCountAndDisclaimerStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.reviews.widget.LXReviewWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(MoreInfo moreInfo) {
                        UDSMoreInfoTrigger reviewCountAndDisclaimer3pEnabled = lXReviewWidget.getReviewCountAndDisclaimer3pEnabled();
                        final LXReviewWidget lXReviewWidget2 = lXReviewWidget;
                        reviewCountAndDisclaimer3pEnabled.setVisibility(0);
                        reviewCountAndDisclaimer3pEnabled.setText(moreInfo.getText());
                        ViewExtensionsKt.setButtonContentDescription(reviewCountAndDisclaimer3pEnabled, String.valueOf(moreInfo.getAccessibilityText()));
                        reviewCountAndDisclaimer3pEnabled.setMoreInfoTriggerClickListener(new View.OnClickListener() { // from class: com.expedia.lx.infosite.reviews.widget.LXReviewWidget$viewModel$2$1$1$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                lXReviewWidget2.showAlertDialogueWithDisclaimerContent();
                            }
                        });
                        C78332b<List<DialogButton>> reviewDisclaimerButtonStream = lXReviewWidget.getLxReviewDisclaimerPopUpView().getViewModel().getReviewDisclaimerButtonStream();
                        List<DialogButton> disclaimerDialogButtons = moreInfo.getDisclaimerDialogButtons();
                        if (disclaimerDialogButtons == null) {
                            disclaimerDialogButtons = C41063f.m123527n();
                        }
                        reviewDisclaimerButtonStream.onNext(disclaimerDialogButtons);
                        C78332b<String> reviewDisclaimerMessageStream = lXReviewWidget.getLxReviewDisclaimerPopUpView().getViewModel().getReviewDisclaimerMessageStream();
                        String disclaimerText = moreInfo.getDisclaimerText();
                        if (disclaimerText == null) {
                            disclaimerText = "";
                        }
                        reviewDisclaimerMessageStream.onNext(disclaimerText);
                    }
                });
                this.this$0.getSeeAllReviewText3pEnabled().styleLinkByAttributes(new UDSLinkAttrs(null, Integer.valueOf(C18515R.drawable.icon__chevron_right), C18515R.dimen.link__type_300__icon__sizing, iLXReviewWidgetViewModel.getStringSource().fetch(C16007R.string.see_all_reviews_button), C18515R.dimen.link__type_300__font_size, null, 33, null));
                ObservableViewExtensionsKt.subscribeContentDescription(iLXReviewWidgetViewModel.getSeeAllReviewContDesc(), this.this$0.getSeeAllReviewText3pEnabled());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(iLXReviewWidgetViewModel.getSeeAllReviewTextStream(), this.this$0.getSeeAllReviewText3pEnabled());
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getSeeAllReviewText3pEnabled(), iLXReviewWidgetViewModel.getReviewsClickObserver());
                ObservableViewExtensionsKt.subscribeVisibility(iLXReviewWidgetViewModel.getReviewSectionVisibility(), this.this$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DialogInterfaceC1561c getLxReviewDisclaimerAlert() {
        return (DialogInterfaceC1561c) this.lxReviewDisclaimerAlert.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReviewDisclaimerPopUp getLxReviewDisclaimerPopUpView() {
        return (ReviewDisclaimerPopUp) this.lxReviewDisclaimerPopUpView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DialogInterfaceC1561c lxReviewDisclaimerAlert_delegate$lambda$1(Context context, LXReviewWidget lXReviewWidget) {
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setView((View) lXReviewWidget.getLxReviewDisclaimerPopUpView());
        uDSAlertDialogBuilder.setCancelable(true);
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        return dialogInterfaceC1561cCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReviewDisclaimerPopUp lxReviewDisclaimerPopUpView_delegate$lambda$0(final Context context, final LXReviewWidget lXReviewWidget) {
        ReviewDisclaimerPopUp reviewDisclaimerPopUp = new ReviewDisclaimerPopUp(context, null);
        reviewDisclaimerPopUp.setViewModel(lXReviewWidget.getViewModel().getReviewDisclaimerPopUpViewModel());
        reviewDisclaimerPopUp.getViewModel().getReviewDialogButtonClickStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.reviews.widget.LXReviewWidget$lxReviewDisclaimerPopUpView$2$1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                Intrinsics.m123812g(str);
                if (str.length() == 0) {
                    this.this$0.getViewModel().lxReviewInfoIconDialogClickedClose();
                } else {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                }
                this.this$0.getLxReviewDisclaimerAlert().dismiss();
            }
        });
        return reviewDisclaimerPopUp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAlertDialogueWithDisclaimerContent() {
        getViewModel().lxReviewInfoIconDialogClickedOpen();
        getLxReviewDisclaimerAlert().show();
    }

    @NotNull
    public final TextView getRecommendationScoreTextView3pEnabled() {
        return (TextView) this.recommendationScoreTextView3pEnabled.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final UDSMoreInfoTrigger getReviewCountAndDisclaimer3pEnabled() {
        return (UDSMoreInfoTrigger) this.reviewCountAndDisclaimer3pEnabled.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final UDSLink getSeeAllReviewText3pEnabled() {
        return (UDSLink) this.seeAllReviewText3pEnabled.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final ILXReviewWidgetViewModel getViewModel() {
        return (ILXReviewWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[3]);
    }

    public final void setViewModel(@NotNull ILXReviewWidgetViewModel iLXReviewWidgetViewModel) {
        Intrinsics.checkNotNullParameter(iLXReviewWidgetViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[3], iLXReviewWidgetViewModel);
    }
}

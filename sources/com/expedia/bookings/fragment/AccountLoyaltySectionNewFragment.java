package com.expedia.bookings.fragment;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.user.Traveler;
import com.expedia.bookings.platformfeatures.user.UserLoyaltyMembershipInfo;
import com.expedia.bookings.services.loyalty.LoyaltyManualAdjustmentSummary;
import com.expedia.bookings.tracking.AccountLoyaltySectionNewTracking;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.expedia.bookings.utils.navigation.BaseNavUtils;
import com.expedia.bookings.widget.ExpansionPanel;
import com.expedia.p148vm.AccountLoyaltySectionNewViewModel;
import com.expedia.p148vm.NightsStayedAndLoyaltyInfo;
import com.expedia.p148vm.POSViewModel;
import com.expediagroup.egds.tokens.C18515R;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: AccountLoyaltySectionNewFragment.kt */
@Metadata(m122959d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J%\u0010\"\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J-\u0010*\u001a\u0004\u0018\u00010 2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J=\u00107\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\f\u00102\u001a\b\u0012\u0004\u0012\u000201002\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010\u0003J\u0015\u0010:\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b:\u0010\bJ\u0015\u0010;\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b;\u0010\bJ\u0015\u0010<\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b<\u0010\bJ\u001d\u0010=\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b?\u0010\bJ\u001d\u0010@\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b@\u0010>J\u001d\u0010A\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bA\u0010>J\u0015\u0010B\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bB\u0010\bJ\u0019\u0010E\u001a\u00020\u00062\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ'\u0010I\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u0010H\u001a\u00020G2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\u00062\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001b\u0010X\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010Q\u001a\u0004\bV\u0010WR\u001b\u0010[\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Q\u001a\u0004\bZ\u0010SR\u001b\u0010^\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010Q\u001a\u0004\b]\u0010SR\u001b\u0010a\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010Q\u001a\u0004\b`\u0010SR\u001b\u0010d\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010Q\u001a\u0004\bc\u0010SR\u001b\u0010g\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010Q\u001a\u0004\bf\u0010SR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010Q\u001a\u0004\bj\u0010kR\u001b\u0010o\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010Q\u001a\u0004\bn\u0010SR\u001b\u0010r\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010Q\u001a\u0004\bq\u0010WR\u001b\u0010u\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010Q\u001a\u0004\bt\u0010SR\u001b\u0010x\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010Q\u001a\u0004\bw\u0010SR\u001b\u0010{\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010Q\u001a\u0004\bz\u0010SR\u001b\u0010~\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b|\u0010Q\u001a\u0004\b}\u0010SR\u001d\u0010\u0081\u0001\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\b\u007f\u0010Q\u001a\u0005\b\u0080\u0001\u0010SR\u001e\u0010\u0084\u0001\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010Q\u001a\u0005\b\u0083\u0001\u0010SR \u0010\u0089\u0001\u001a\u00030\u0085\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0086\u0001\u0010Q\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R \u0010\u008e\u0001\u001a\u00030\u008a\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008b\u0001\u0010Q\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R&\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R&\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0090\u0001\u001a\u0006\b\u0095\u0001\u0010\u0092\u0001R&\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0090\u0001\u001a\u0006\b\u0098\u0001\u0010\u0092\u0001R&\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u0090\u0001\u001a\u0006\b\u009b\u0001\u0010\u0092\u0001R&\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u0090\u0001\u001a\u0006\b\u009e\u0001\u0010\u0092\u0001R&\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b \u0001\u0010\u0090\u0001\u001a\u0006\b¡\u0001\u0010\u0092\u0001R\u0018\u0010¤\u0001\u001a\u00030£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001¨\u0006¦\u0001"}, m122960d2 = {"Lcom/expedia/bookings/fragment/AccountLoyaltySectionNewFragment;", "Lcom/expedia/bookings/fragment/AccountLoyaltySectionFragment;", "<init>", "()V", "Lcom/expedia/vm/AccountLoyaltySectionNewViewModel;", "viewModel", "", "setupBalanceRowWithPoints", "(Lcom/expedia/vm/AccountLoyaltySectionNewViewModel;)V", "setupBalanceRowWithMoney", "Landroid/content/Context;", "context", "", "url", "", "requestCode", "goToWebViewPage", "(Landroid/content/Context;Ljava/lang/String;I)V", "hideBalanceRow", "showBalanceRow", "showExpiringSection", "hideExpiringSection", "showLoyaltyBadge", "hideLoyaltyBadge", "hideNightsStayedRow", "showNightsStayedRow", "hideMemberSinceSection", "showMemberSinceSection", "hideLifetimeEarningsSection", "showLifetimeEarningsSection", "visibility", "", "Landroid/view/View;", "listOfViewsToChangeVisibilityOn", "changeViewListVisibility", "(ILjava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/expedia/bookings/platformfeatures/user/UserLoyaltyMembershipInfo;", "userLoyaltyInfo", "Lcom/expedia/vm/POSViewModel;", "posViewModel", "Lvt3/b;", "Lcom/expedia/bookings/services/loyalty/LoyaltyManualAdjustmentSummary;", "loyaltyManualAdjustmentSummarySubject", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "featureConfiguration", "setupLoyalty", "(Lcom/expedia/bookings/platformfeatures/user/UserLoyaltyMembershipInfo;Lcom/expedia/vm/POSViewModel;Lvt3/b;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "onDestroyView", "setupBalanceRow", "setupExpiringNextSection", "setupLoyaltyBadge", "setupNightsStayedRow", "(Lcom/expedia/vm/AccountLoyaltySectionNewViewModel;Landroid/content/Context;)V", "setupLifetimeEarningsAndMemberSinceRow", "setupLoyaltyHistoryRow", "setupLearnMoreAboutLoyaltyRow", "setupExpansionPanelListener", "Lcom/expedia/bookings/platformfeatures/user/Traveler;", "member", "setMemberNameAndEmail", "(Lcom/expedia/bookings/platformfeatures/user/Traveler;)V", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "currencyCodeProvider", "hideLoyaltyAndShowCurrencyAndPOS", "(Lcom/expedia/vm/POSViewModel;Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "Landroid/view/View$OnClickListener;", "countryChangeListener", "setupClickListeners", "(Landroid/view/View$OnClickListener;)V", "Landroid/widget/TextView;", "pointsMonetaryValueExpiringNextDateTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getPointsMonetaryValueExpiringNextDateTextView", "()Landroid/widget/TextView;", "pointsMonetaryValueExpiringNextDateTextView", "rowDividerForLoyaltyBalance$delegate", "getRowDividerForLoyaltyBalance", "()Landroid/view/View;", "rowDividerForLoyaltyBalance", "memberTierLabelView$delegate", "getMemberTierLabelView", "memberTierLabelView", "nightsStayedLabel$delegate", "getNightsStayedLabel", "nightsStayedLabel", "nightsStayedOnCurrentTierTextView$delegate", "getNightsStayedOnCurrentTierTextView", "nightsStayedOnCurrentTierTextView", "slashTextView$delegate", "getSlashTextView", "slashTextView", "nightsNeededForNextTierTextView$delegate", "getNightsNeededForNextTierTextView", "nightsNeededForNextTierTextView", "Landroid/widget/ProgressBar;", "loyaltyProgressBar$delegate", "getLoyaltyProgressBar", "()Landroid/widget/ProgressBar;", "loyaltyProgressBar", "nightsAwayMessageTextView$delegate", "getNightsAwayMessageTextView", "nightsAwayMessageTextView", "nightsAwayDivider$delegate", "getNightsAwayDivider", "nightsAwayDivider", "lifetimeEarningsLabelTextView$delegate", "getLifetimeEarningsLabelTextView", "lifetimeEarningsLabelTextView", "lifetimeEarningsTextView$delegate", "getLifetimeEarningsTextView", "lifetimeEarningsTextView", "memberSinceLabelTextView$delegate", "getMemberSinceLabelTextView", "memberSinceLabelTextView", "memberSinceTextView$delegate", "getMemberSinceTextView", "memberSinceTextView", "loyaltyHistoryTextView$delegate", "getLoyaltyHistoryTextView", "loyaltyHistoryTextView", "learnMoreAboutLoyaltyTextView$delegate", "getLearnMoreAboutLoyaltyTextView", "learnMoreAboutLoyaltyTextView", "Lcom/expedia/bookings/widget/ExpansionPanel;", "showMoreExpansionPanel$delegate", "getShowMoreExpansionPanel", "()Lcom/expedia/bookings/widget/ExpansionPanel;", "showMoreExpansionPanel", "Lcom/eg/android/ui/components/TextView;", "loyaltyExtensionTextView$delegate", "getLoyaltyExtensionTextView", "()Lcom/eg/android/ui/components/TextView;", "loyaltyExtensionTextView", "balanceRowViewList$delegate", "Lkotlin/Lazy;", "getBalanceRowViewList", "()Ljava/util/List;", "balanceRowViewList", "expiringNextSectionViewList$delegate", "getExpiringNextSectionViewList", "expiringNextSectionViewList", "loyaltyBadgeSectionViewList$delegate", "getLoyaltyBadgeSectionViewList", "loyaltyBadgeSectionViewList", "nightsStayedViewList$delegate", "getNightsStayedViewList", "nightsStayedViewList", "lifetimeEarningsViewList$delegate", "getLifetimeEarningsViewList", "lifetimeEarningsViewList", "memberSinceViewList$delegate", "getMemberSinceViewList", "memberSinceViewList", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AccountLoyaltySectionNewFragment extends AccountLoyaltySectionFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "pointsMonetaryValueExpiringNextDateTextView", "getPointsMonetaryValueExpiringNextDateTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "rowDividerForLoyaltyBalance", "getRowDividerForLoyaltyBalance()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "memberTierLabelView", "getMemberTierLabelView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "nightsStayedLabel", "getNightsStayedLabel()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "nightsStayedOnCurrentTierTextView", "getNightsStayedOnCurrentTierTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "slashTextView", "getSlashTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "nightsNeededForNextTierTextView", "getNightsNeededForNextTierTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "loyaltyProgressBar", "getLoyaltyProgressBar()Landroid/widget/ProgressBar;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "nightsAwayMessageTextView", "getNightsAwayMessageTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "nightsAwayDivider", "getNightsAwayDivider()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "lifetimeEarningsLabelTextView", "getLifetimeEarningsLabelTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "lifetimeEarningsTextView", "getLifetimeEarningsTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "memberSinceLabelTextView", "getMemberSinceLabelTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "memberSinceTextView", "getMemberSinceTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "loyaltyHistoryTextView", "getLoyaltyHistoryTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "learnMoreAboutLoyaltyTextView", "getLearnMoreAboutLoyaltyTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "showMoreExpansionPanel", "getShowMoreExpansionPanel()Lcom/expedia/bookings/widget/ExpansionPanel;", 0)), Reflection.m123848l(new PropertyReference1Impl(AccountLoyaltySectionNewFragment.class, "loyaltyExtensionTextView", "getLoyaltyExtensionTextView()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: pointsMonetaryValueExpiringNextDateTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pointsMonetaryValueExpiringNextDateTextView = KotterKnifeKt.bindView(this, C9869R.id.points_expiring_next_date);

    /* renamed from: rowDividerForLoyaltyBalance$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rowDividerForLoyaltyBalance = KotterKnifeKt.bindView(this, C9869R.id.row_divider_for_loyalty_balance);

    /* renamed from: memberTierLabelView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty memberTierLabelView = KotterKnifeKt.bindView(this, C9869R.id.status_value_label);

    /* renamed from: nightsStayedLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty nightsStayedLabel = KotterKnifeKt.bindView(this, C9869R.id.nights_stayed_label);

    /* renamed from: nightsStayedOnCurrentTierTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty nightsStayedOnCurrentTierTextView = KotterKnifeKt.bindView(this, C9869R.id.nights_stayed);

    /* renamed from: slashTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty slashTextView = KotterKnifeKt.bindView(this, C9869R.id.nights_stayed_slash);

    /* renamed from: nightsNeededForNextTierTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty nightsNeededForNextTierTextView = KotterKnifeKt.bindView(this, C9869R.id.nights_stayed_total);

    /* renamed from: loyaltyProgressBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loyaltyProgressBar = KotterKnifeKt.bindView(this, C9869R.id.loyalty_status_progress_bar);

    /* renamed from: nightsAwayMessageTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty nightsAwayMessageTextView = KotterKnifeKt.bindView(this, C9869R.id.nights_away_from_new_tier_text);

    /* renamed from: nightsAwayDivider$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty nightsAwayDivider = KotterKnifeKt.bindView(this, C9869R.id.row_divider_for_nights_stayed);

    /* renamed from: lifetimeEarningsLabelTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty lifetimeEarningsLabelTextView = KotterKnifeKt.bindView(this, C9869R.id.lifetime_earnings_label);

    /* renamed from: lifetimeEarningsTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty lifetimeEarningsTextView = KotterKnifeKt.bindView(this, C9869R.id.lifetime_earnings_value);

    /* renamed from: memberSinceLabelTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty memberSinceLabelTextView = KotterKnifeKt.bindView(this, C9869R.id.member_since_label);

    /* renamed from: memberSinceTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty memberSinceTextView = KotterKnifeKt.bindView(this, C9869R.id.member_since_value);

    /* renamed from: loyaltyHistoryTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loyaltyHistoryTextView = KotterKnifeKt.bindView(this, C9869R.id.loyalty_history_text);

    /* renamed from: learnMoreAboutLoyaltyTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty learnMoreAboutLoyaltyTextView = KotterKnifeKt.bindView(this, C9869R.id.learn_more_text);

    /* renamed from: showMoreExpansionPanel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty showMoreExpansionPanel = KotterKnifeKt.bindView(this, C9869R.id.show_more_expansion_panel);

    /* renamed from: loyaltyExtensionTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loyaltyExtensionTextView = KotterKnifeKt.bindView(this, C9869R.id.loyalty_ext_text);

    /* renamed from: balanceRowViewList$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy balanceRowViewList = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.fragment.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AccountLoyaltySectionNewFragment.balanceRowViewList_delegate$lambda$0(this.f48392d);
        }
    });

    /* renamed from: expiringNextSectionViewList$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy expiringNextSectionViewList = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.fragment.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AccountLoyaltySectionNewFragment.expiringNextSectionViewList_delegate$lambda$1(this.f48393d);
        }
    });

    /* renamed from: loyaltyBadgeSectionViewList$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy loyaltyBadgeSectionViewList = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.fragment.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AccountLoyaltySectionNewFragment.loyaltyBadgeSectionViewList_delegate$lambda$2(this.f48394d);
        }
    });

    /* renamed from: nightsStayedViewList$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy nightsStayedViewList = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.fragment.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AccountLoyaltySectionNewFragment.nightsStayedViewList_delegate$lambda$3(this.f48395d);
        }
    });

    /* renamed from: lifetimeEarningsViewList$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lifetimeEarningsViewList = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.fragment.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AccountLoyaltySectionNewFragment.lifetimeEarningsViewList_delegate$lambda$4(this.f48396d);
        }
    });

    /* renamed from: memberSinceViewList$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy memberSinceViewList = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.fragment.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AccountLoyaltySectionNewFragment.memberSinceViewList_delegate$lambda$5(this.f48397d);
        }
    });

    @NotNull
    private final C83961b compositeDisposable = new C83961b();

    /* JADX INFO: Access modifiers changed from: private */
    public static final List balanceRowViewList_delegate$lambda$0(AccountLoyaltySectionNewFragment accountLoyaltySectionNewFragment) {
        return C41063f.m123533t(accountLoyaltySectionNewFragment.getFirstRowContainer(), accountLoyaltySectionNewFragment.getRowDividerForLoyaltyBalance());
    }

    private final void changeViewListVisibility(int visibility, List<View> listOfViewsToChangeVisibilityOn) {
        Iterator<View> it = listOfViewsToChangeVisibilityOn.iterator();
        while (it.hasNext()) {
            it.next().setVisibility(visibility);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List expiringNextSectionViewList_delegate$lambda$1(AccountLoyaltySectionNewFragment accountLoyaltySectionNewFragment) {
        return C41063f.m123533t(accountLoyaltySectionNewFragment.getPointsMonetaryValueLabel(), accountLoyaltySectionNewFragment.getPointsMonetaryValueTextView(), accountLoyaltySectionNewFragment.getPointsMonetaryValueExpiringNextDateTextView());
    }

    private final TextView getLearnMoreAboutLoyaltyTextView() {
        return (TextView) this.learnMoreAboutLoyaltyTextView.getValue(this, $$delegatedProperties[15]);
    }

    private final TextView getLifetimeEarningsLabelTextView() {
        return (TextView) this.lifetimeEarningsLabelTextView.getValue(this, $$delegatedProperties[10]);
    }

    private final TextView getLifetimeEarningsTextView() {
        return (TextView) this.lifetimeEarningsTextView.getValue(this, $$delegatedProperties[11]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.p063eg.android.p064ui.components.TextView getLoyaltyExtensionTextView() {
        return (com.p063eg.android.p064ui.components.TextView) this.loyaltyExtensionTextView.getValue(this, $$delegatedProperties[17]);
    }

    private final TextView getLoyaltyHistoryTextView() {
        return (TextView) this.loyaltyHistoryTextView.getValue(this, $$delegatedProperties[14]);
    }

    private final ProgressBar getLoyaltyProgressBar() {
        return (ProgressBar) this.loyaltyProgressBar.getValue(this, $$delegatedProperties[7]);
    }

    private final TextView getMemberSinceLabelTextView() {
        return (TextView) this.memberSinceLabelTextView.getValue(this, $$delegatedProperties[12]);
    }

    private final TextView getMemberSinceTextView() {
        return (TextView) this.memberSinceTextView.getValue(this, $$delegatedProperties[13]);
    }

    private final TextView getMemberTierLabelView() {
        return (TextView) this.memberTierLabelView.getValue(this, $$delegatedProperties[2]);
    }

    private final View getNightsAwayDivider() {
        return (View) this.nightsAwayDivider.getValue(this, $$delegatedProperties[9]);
    }

    private final TextView getNightsAwayMessageTextView() {
        return (TextView) this.nightsAwayMessageTextView.getValue(this, $$delegatedProperties[8]);
    }

    private final TextView getNightsNeededForNextTierTextView() {
        return (TextView) this.nightsNeededForNextTierTextView.getValue(this, $$delegatedProperties[6]);
    }

    private final TextView getNightsStayedLabel() {
        return (TextView) this.nightsStayedLabel.getValue(this, $$delegatedProperties[3]);
    }

    private final TextView getNightsStayedOnCurrentTierTextView() {
        return (TextView) this.nightsStayedOnCurrentTierTextView.getValue(this, $$delegatedProperties[4]);
    }

    private final TextView getPointsMonetaryValueExpiringNextDateTextView() {
        return (TextView) this.pointsMonetaryValueExpiringNextDateTextView.getValue(this, $$delegatedProperties[0]);
    }

    private final View getRowDividerForLoyaltyBalance() {
        return (View) this.rowDividerForLoyaltyBalance.getValue(this, $$delegatedProperties[1]);
    }

    private final ExpansionPanel getShowMoreExpansionPanel() {
        return (ExpansionPanel) this.showMoreExpansionPanel.getValue(this, $$delegatedProperties[16]);
    }

    private final TextView getSlashTextView() {
        return (TextView) this.slashTextView.getValue(this, $$delegatedProperties[5]);
    }

    private final void goToWebViewPage(Context context, String url, int requestCode) {
        BaseNavUtils.startActivityForResult(context, new WebViewActivity.IntentBuilder(context).setUrl(url).setTitle(context.getString(C9869R.string.brand_name)).setHandleBack(true).setRetryOnFailure(true).getIntent(), null, requestCode);
    }

    private final void hideBalanceRow() {
        changeViewListVisibility(8, getBalanceRowViewList());
    }

    private final void hideExpiringSection() {
        changeViewListVisibility(4, getExpiringNextSectionViewList());
    }

    private final void hideLifetimeEarningsSection() {
        changeViewListVisibility(4, getLifetimeEarningsViewList());
    }

    private final void hideLoyaltyBadge() {
        changeViewListVisibility(4, getLoyaltyBadgeSectionViewList());
    }

    private final void hideMemberSinceSection() {
        changeViewListVisibility(4, getMemberSinceViewList());
    }

    private final void hideNightsStayedRow() {
        changeViewListVisibility(8, getNightsStayedViewList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List lifetimeEarningsViewList_delegate$lambda$4(AccountLoyaltySectionNewFragment accountLoyaltySectionNewFragment) {
        return C41063f.m123533t(accountLoyaltySectionNewFragment.getLifetimeEarningsLabelTextView(), accountLoyaltySectionNewFragment.getLifetimeEarningsTextView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List loyaltyBadgeSectionViewList_delegate$lambda$2(AccountLoyaltySectionNewFragment accountLoyaltySectionNewFragment) {
        return C41063f.m123533t(accountLoyaltySectionNewFragment.getMemberTierLabelView(), accountLoyaltySectionNewFragment.getMemberTierBadge());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List memberSinceViewList_delegate$lambda$5(AccountLoyaltySectionNewFragment accountLoyaltySectionNewFragment) {
        return C41063f.m123533t(accountLoyaltySectionNewFragment.getMemberSinceLabelTextView(), accountLoyaltySectionNewFragment.getMemberSinceTextView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List nightsStayedViewList_delegate$lambda$3(AccountLoyaltySectionNewFragment accountLoyaltySectionNewFragment) {
        return C41063f.m123533t(accountLoyaltySectionNewFragment.getNightsStayedLabel(), accountLoyaltySectionNewFragment.getNightsStayedOnCurrentTierTextView(), accountLoyaltySectionNewFragment.getSlashTextView(), accountLoyaltySectionNewFragment.getNightsNeededForNextTierTextView(), accountLoyaltySectionNewFragment.getLoyaltyProgressBar(), accountLoyaltySectionNewFragment.getNightsAwayMessageTextView(), accountLoyaltySectionNewFragment.getNightsAwayDivider());
    }

    private final void setupBalanceRowWithMoney(AccountLoyaltySectionNewViewModel viewModel) {
        if (!viewModel.doesUserHaveLoyaltyMoney()) {
            hideBalanceRow();
            return;
        }
        showBalanceRow();
        getAvailablePointsTextView().setText(viewModel.getFormattedLoyaltyMoney());
        setupExpiringNextSection(viewModel);
    }

    private final void setupBalanceRowWithPoints(AccountLoyaltySectionNewViewModel viewModel) {
        if (viewModel.doesUserHaveLoyaltyPoints()) {
            return;
        }
        hideBalanceRow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLearnMoreAboutLoyaltyRow$lambda$9(AccountLoyaltySectionNewViewModel accountLoyaltySectionNewViewModel, AccountLoyaltySectionNewFragment accountLoyaltySectionNewFragment, Context context, View view) {
        accountLoyaltySectionNewViewModel.trackLearnMoreAboutLoyalty();
        accountLoyaltySectionNewFragment.goToWebViewPage(context, accountLoyaltySectionNewViewModel.getLearnMoreURL(), PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLoyaltyHistoryRow$lambda$8(AccountLoyaltySectionNewViewModel accountLoyaltySectionNewViewModel, AccountLoyaltySectionNewFragment accountLoyaltySectionNewFragment, Context context, View view) {
        accountLoyaltySectionNewViewModel.trackLoyaltyHistory();
        accountLoyaltySectionNewFragment.goToWebViewPage(context, accountLoyaltySectionNewViewModel.getLoyaltyHistoryURL(), PhoneLaunchActivity.RequestCodeConstants.LOYALTY_HISTORY_REQUEST_CODE);
    }

    private final void showBalanceRow() {
        changeViewListVisibility(0, getBalanceRowViewList());
    }

    private final void showExpiringSection() {
        changeViewListVisibility(0, getExpiringNextSectionViewList());
    }

    private final void showLifetimeEarningsSection() {
        changeViewListVisibility(0, getLifetimeEarningsViewList());
    }

    private final void showLoyaltyBadge() {
        changeViewListVisibility(0, getLoyaltyBadgeSectionViewList());
    }

    private final void showMemberSinceSection() {
        changeViewListVisibility(0, getMemberSinceViewList());
    }

    private final void showNightsStayedRow() {
        changeViewListVisibility(0, getNightsStayedViewList());
    }

    @NotNull
    public final List<View> getBalanceRowViewList() {
        return (List) this.balanceRowViewList.getValue();
    }

    @NotNull
    public final List<View> getExpiringNextSectionViewList() {
        return (List) this.expiringNextSectionViewList.getValue();
    }

    @NotNull
    public final List<View> getLifetimeEarningsViewList() {
        return (List) this.lifetimeEarningsViewList.getValue();
    }

    @NotNull
    public final List<View> getLoyaltyBadgeSectionViewList() {
        return (List) this.loyaltyBadgeSectionViewList.getValue();
    }

    @NotNull
    public final List<View> getMemberSinceViewList() {
        return (List) this.memberSinceViewList.getValue();
    }

    @NotNull
    public final List<View> getNightsStayedViewList() {
        return (List) this.nightsStayedViewList.getValue();
    }

    @Override // com.expedia.bookings.fragment.AccountLoyaltySectionFragment
    public void hideLoyaltyAndShowCurrencyAndPOS(@NotNull POSViewModel posViewModel, @NotNull CurrencyCodeProvider currencyCodeProvider, @NotNull ProductFlavourFeatureConfig featureConfiguration) {
        Intrinsics.checkNotNullParameter(posViewModel, "posViewModel");
        Intrinsics.checkNotNullParameter(currencyCodeProvider, "currencyCodeProvider");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
    }

    @Override // com.expedia.bookings.fragment.AccountLoyaltySectionFragment, androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(C9869R.layout.account_loyalty_section_new, container, false);
    }

    @Override // com.expedia.bookings.fragment.AccountLoyaltySectionFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.compositeDisposable.m264282e();
    }

    public final void setupBalanceRow(@NotNull AccountLoyaltySectionNewViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (viewModel.isPointsRewardsType()) {
            setupBalanceRowWithPoints(viewModel);
        } else {
            setupBalanceRowWithMoney(viewModel);
        }
    }

    @Override // com.expedia.bookings.fragment.AccountLoyaltySectionFragment
    public void setupClickListeners(@NotNull View.OnClickListener countryChangeListener) {
        Intrinsics.checkNotNullParameter(countryChangeListener, "countryChangeListener");
    }

    public final void setupExpansionPanelListener(@NotNull final AccountLoyaltySectionNewViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        getShowMoreExpansionPanel().setExpandingListener(new ExpansionPanel.ExpandingListener() { // from class: com.expedia.bookings.fragment.AccountLoyaltySectionNewFragment.setupExpansionPanelListener.1
            @Override // com.expedia.bookings.widget.ExpansionPanel.ExpandingListener
            public void onCollapseClick() {
                viewModel.trackExpansionPanelCollapse();
            }

            @Override // com.expedia.bookings.widget.ExpansionPanel.ExpandingListener
            public void onCollapsed() {
                ExpansionPanel.ExpandingListener.DefaultImpls.onCollapsed(this);
            }

            @Override // com.expedia.bookings.widget.ExpansionPanel.ExpandingListener
            public void onExpandClick() {
                viewModel.trackExpansionPanelExpand();
            }

            @Override // com.expedia.bookings.widget.ExpansionPanel.ExpandingListener
            public void onExpanded() {
                ExpansionPanel.ExpandingListener.DefaultImpls.onExpanded(this);
            }

            @Override // com.expedia.bookings.widget.ExpansionPanel.ExpandingListener
            public void onUpdate(float f14) {
                ExpansionPanel.ExpandingListener.DefaultImpls.onUpdate(this, f14);
            }
        });
    }

    public final void setupExpiringNextSection(@NotNull AccountLoyaltySectionNewViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String expiringNextFormattedLoyaltyMoney = viewModel.getExpiringNextFormattedLoyaltyMoney();
        String expiringNextBalanceDateText = viewModel.getExpiringNextBalanceDateText();
        if (expiringNextFormattedLoyaltyMoney == null || expiringNextBalanceDateText == null) {
            hideExpiringSection();
            return;
        }
        showExpiringSection();
        getPointsMonetaryValueTextView().setText(expiringNextFormattedLoyaltyMoney);
        getPointsMonetaryValueExpiringNextDateTextView().setText(expiringNextBalanceDateText);
    }

    public final void setupLearnMoreAboutLoyaltyRow(@NotNull final AccountLoyaltySectionNewViewModel viewModel, @NotNull final Context context) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        getLearnMoreAboutLoyaltyTextView().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.fragment.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountLoyaltySectionNewFragment.setupLearnMoreAboutLoyaltyRow$lambda$9(viewModel, this, context, view);
            }
        });
    }

    public final void setupLifetimeEarningsAndMemberSinceRow(@NotNull AccountLoyaltySectionNewViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String lifetimeRewardsEarnings = viewModel.getLifetimeRewardsEarnings();
        if (lifetimeRewardsEarnings == null) {
            hideLifetimeEarningsSection();
        } else {
            showLifetimeEarningsSection();
            getLifetimeEarningsTextView().setText(lifetimeRewardsEarnings);
        }
        String rewardsEnrollmentDate = viewModel.getRewardsEnrollmentDate();
        if (rewardsEnrollmentDate == null) {
            hideMemberSinceSection();
        } else {
            showMemberSinceSection();
            getMemberSinceTextView().setText(rewardsEnrollmentDate);
        }
    }

    @Override // com.expedia.bookings.fragment.AccountLoyaltySectionFragment
    public void setupLoyalty(@NotNull UserLoyaltyMembershipInfo userLoyaltyInfo, @NotNull POSViewModel posViewModel, @NotNull C78332b<LoyaltyManualAdjustmentSummary> loyaltyManualAdjustmentSummarySubject, @NotNull FeatureSource featureSource, @NotNull ProductFlavourFeatureConfig featureConfiguration) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(userLoyaltyInfo, "userLoyaltyInfo");
        Intrinsics.checkNotNullParameter(posViewModel, "posViewModel");
        Intrinsics.checkNotNullParameter(loyaltyManualAdjustmentSummarySubject, "loyaltyManualAdjustmentSummarySubject");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        Context context = getContext();
        if (context != null) {
            StringProvider stringProvider = new StringProvider(context);
            BaseFeatureConfiguration productFlavorFeatureConfiguration = ProductFlavorFeatureConfiguration.getInstance();
            Intrinsics.checkNotNullExpressionValue(productFlavorFeatureConfiguration, "getInstance(...)");
            String string = context.getString(C9869R.string.brand_reward_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            final AccountLoyaltySectionNewViewModel accountLoyaltySectionNewViewModel = new AccountLoyaltySectionNewViewModel(stringProvider, userLoyaltyInfo, productFlavorFeatureConfiguration, new AccountLoyaltySectionNewTracking(string), posViewModel.getPointOfSale());
            setupBalanceRow(accountLoyaltySectionNewViewModel);
            if (accountLoyaltySectionNewViewModel.shouldShowMemberTier()) {
                setupLoyaltyBadge(accountLoyaltySectionNewViewModel);
            }
            setupNightsStayedRow(accountLoyaltySectionNewViewModel, context);
            setupLifetimeEarningsAndMemberSinceRow(accountLoyaltySectionNewViewModel);
            setupLoyaltyHistoryRow(accountLoyaltySectionNewViewModel, context);
            setupLearnMoreAboutLoyaltyRow(accountLoyaltySectionNewViewModel, context);
            setupExpansionPanelListener(accountLoyaltySectionNewViewModel);
            getShowMoreExpansionPanel().resizeAndLayoutViews();
            InterfaceC83962c interfaceC83962cSubscribe = loyaltyManualAdjustmentSummarySubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.fragment.AccountLoyaltySectionNewFragment$setupLoyalty$1$1
                @Override // zs3.InterfaceC88517g
                public final void accept(LoyaltyManualAdjustmentSummary loyaltyManualAdjustmentSummary) {
                    TextViewExtensionsKt.setTextAndVisibility(this.getLoyaltyExtensionTextView(), accountLoyaltySectionNewViewModel.getLoyaltyExtensionText(loyaltyManualAdjustmentSummary.getTierUpgraded(), loyaltyManualAdjustmentSummary.getRewardsSeeded()));
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        }
    }

    public final void setupLoyaltyBadge(@NotNull AccountLoyaltySectionNewViewModel viewModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Integer loyaltyBadgeStyle = viewModel.getLoyaltyBadgeStyle();
        String loyaltyText = viewModel.getLoyaltyText();
        if (loyaltyBadgeStyle == null || loyaltyText == null) {
            hideLoyaltyBadge();
            return;
        }
        showLoyaltyBadge();
        getMemberTierBadge().updateStyle(loyaltyBadgeStyle.intValue());
        getMemberTierBadge().setText(loyaltyText);
    }

    public final void setupLoyaltyHistoryRow(@NotNull final AccountLoyaltySectionNewViewModel viewModel, @NotNull final Context context) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        getLoyaltyHistoryTextView().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.fragment.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountLoyaltySectionNewFragment.setupLoyaltyHistoryRow$lambda$8(viewModel, this, context, view);
            }
        });
    }

    public final void setupNightsStayedRow(@NotNull AccountLoyaltySectionNewViewModel viewModel, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        NightsStayedAndLoyaltyInfo nightsStayedAndLoyaltyInfo = viewModel.getNightsStayedAndLoyaltyInfo();
        if (nightsStayedAndLoyaltyInfo == null) {
            hideNightsStayedRow();
            return;
        }
        showNightsStayedRow();
        getNightsStayedOnCurrentTierTextView().setText(String.valueOf(nightsStayedAndLoyaltyInfo.getNightsStayedOnCurrentTier()));
        getNightsNeededForNextTierTextView().setText(String.valueOf(nightsStayedAndLoyaltyInfo.getTotalNightsRequiredForNextTier()));
        if (viewModel.getLoyaltyBadgeStyle() != null) {
            getLoyaltyProgressBar().setProgressTintList(ColorStateList.valueOf(C0149a.getColor(context, C18515R.color.progress_bar__fill__background_color)));
        }
        getLoyaltyProgressBar().setProgress(nightsStayedAndLoyaltyInfo.getLoyaltyProgress());
        getNightsAwayMessageTextView().setText(nightsStayedAndLoyaltyInfo.getNightsAwayText());
    }

    @Override // com.expedia.bookings.fragment.AccountLoyaltySectionFragment
    public void setMemberNameAndEmail(Traveler member) {
    }
}

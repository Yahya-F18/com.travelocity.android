package com.expedia.p125lx.searchresults;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSImageMissingDrawable;
import com.expedia.android.design.component.UDSMoreInfoTrigger;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.androidcommon.bitmaps.PicassoTarget;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.TextThemeExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.TextWeightExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.data.hotels.DialogButton;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.reviews.view.ReviewDisclaimerPopUp;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.Strings;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.searchresults.viewmodel.ActivityViewHolderViewModel;
import com.expedia.util.NotNullObservableProperty;
import com.expedia.util.Optional;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.TextView;
import com.squareup.picasso.C20383s;
import ge.EgdsStylizedText;
import hz2.C33416e;
import java.util.Iterator;
import java.util.List;
import jh1.LXBadgeRating;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import lh1.C44007y;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p475of.Activity;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: ActivityViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0004*\u0002\u009c\u0001\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010\u001bR\u001b\u0010,\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b+\u0010%R\u001b\u00101\u001a\u00020-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b/\u00100R\u001b\u00104\u001a\u00020-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u001e\u001a\u0004\b3\u00100R\u001b\u00107\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\u001e\u001a\u0004\b6\u0010%R\u001b\u0010:\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\u001e\u001a\u0004\b9\u0010%R\u001b\u0010=\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\u001e\u001a\u0004\b<\u0010%R\u001b\u0010@\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u001e\u001a\u0004\b?\u0010%R\u001b\u0010E\u001a\u00020A8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\u001e\u001a\u0004\bC\u0010DR\u001b\u0010H\u001a\u00020A8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\u001e\u001a\u0004\bG\u0010DR\u001b\u0010K\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\u001e\u001a\u0004\bJ\u0010\u001bR\u001b\u0010N\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\u001e\u001a\u0004\bM\u0010 R\u001b\u0010Q\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\u001e\u001a\u0004\bP\u0010%R\u001b\u0010V\u001a\u00020R8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bS\u0010\u001e\u001a\u0004\bT\u0010UR\u001b\u0010Y\u001a\u00020R8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010\u001e\u001a\u0004\bX\u0010UR\u001b\u0010^\u001a\u00020Z8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\u001e\u001a\u0004\b\\\u0010]R\u001b\u0010a\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b_\u0010\u001e\u001a\u0004\b`\u0010%R\u001b\u0010f\u001a\u00020b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bc\u0010\u001e\u001a\u0004\bd\u0010eR\u001b\u0010i\u001a\u00020b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bg\u0010\u001e\u001a\u0004\bh\u0010eR\u001b\u0010l\u001a\u00020b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bj\u0010\u001e\u001a\u0004\bk\u0010eR\u001b\u0010q\u001a\u00020m8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bn\u0010\u001e\u001a\u0004\bo\u0010pR\u001b\u0010t\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\br\u0010\u001e\u001a\u0004\bs\u0010%R\u001b\u0010w\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bu\u0010\u001e\u001a\u0004\bv\u0010\u001bR\u001b\u0010z\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bx\u0010\u001e\u001a\u0004\by\u0010\u001bR\u001b\u0010}\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b{\u0010\u001e\u001a\u0004\b|\u0010\u001bR'\u0010~\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0005\b\u0082\u0001\u0010\u000eR\u001d\u0010\u0083\u0001\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u007f\u0012\u0005\b\u0084\u0001\u0010\bR\u0018\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R!\u0010\u008d\u0001\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R!\u0010\u0092\u0001\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u008a\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R5\u0010\u009b\u0001\u001a\u00030\u0093\u00012\b\u0010\u0094\u0001\u001a\u00030\u0093\u00018F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001¨\u0006\u009f\u0001"}, m122960d2 = {"Lcom/expedia/lx/searchresults/ActivityViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "showBottomReviewCountTextView", "()V", "showBottomReviewContainerWithDisclaimer", "showReviewInfoIconDialog", "", "dialogText", "showPriceContainerWithDisclaimer", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", TextNodeElement.JSON_PROPERTY_TEXT, "showPriceInfoIconDialog", "(Landroid/content/Context;Ljava/lang/String;)V", "url", "loadActivityImage", "setPriceTextSize", "scalePriceSize", "cleanUp", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Landroid/widget/ImageView;", "activityImage$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getActivityImage", "()Landroid/widget/ImageView;", "activityImage", "Lcom/eg/android/ui/components/TextView;", "activityTitle$delegate", "getActivityTitle", "()Lcom/eg/android/ui/components/TextView;", "activityTitle", "activityDurationSection$delegate", "getActivityDurationSection", "activityDurationSection", "duration$delegate", "getDuration", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "Landroidx/compose/ui/platform/ComposeView;", "rating$delegate", "getRating", "()Landroidx/compose/ui/platform/ComposeView;", "rating", "highlightedReview$delegate", "getHighlightedReview", "highlightedReview", "vbpLowestPrice$delegate", "getVbpLowestPrice", "vbpLowestPrice", "strikeOutPrice$delegate", "getStrikeOutPrice", "strikeOutPrice", "activityPrice$delegate", "getActivityPrice", "activityPrice", "ticketType$delegate", "getTicketType", "ticketType", "Lcom/egcomponents/badge/BadgeWidget;", "primaryBadge$delegate", "getPrimaryBadge", "()Lcom/egcomponents/badge/BadgeWidget;", "primaryBadge", "secondaryBadge$delegate", "getSecondaryBadge", "secondaryBadge", "distanceSectionView$delegate", "getDistanceSectionView", "distanceSectionView", "distanceIcon$delegate", "getDistanceIcon", "distanceIcon", "distanceText$delegate", "getDistanceText", "distanceText", "Landroid/widget/LinearLayout;", "activityPriceContainer$delegate", "getActivityPriceContainer", "()Landroid/widget/LinearLayout;", "activityPriceContainer", "strikeThroughPriceContainer$delegate", "getStrikeThroughPriceContainer", "strikeThroughPriceContainer", "Landroidx/constraintlayout/widget/Guideline;", "priceGuideline$delegate", "getPriceGuideline", "()Landroidx/constraintlayout/widget/Guideline;", "priceGuideline", "reviewCountTextView$delegate", "getReviewCountTextView", "reviewCountTextView", "Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", "moreInfoTriggerBottom$delegate", "getMoreInfoTriggerBottom", "()Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", "moreInfoTriggerBottom", "moreInfoTriggerUpper$delegate", "getMoreInfoTriggerUpper", "moreInfoTriggerUpper", "priceMoreInfoTrigger$delegate", "getPriceMoreInfoTrigger", "priceMoreInfoTrigger", "Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "tripsFavouriteIcon$delegate", "getTripsFavouriteIcon", "()Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "tripsFavouriteIcon", "freeCancellationLabel$delegate", "getFreeCancellationLabel", "freeCancellationLabel", "cardRoleDescView$delegate", "getCardRoleDescView", "cardRoleDescView", "activityReviewScoreSection$delegate", "getActivityReviewScoreSection", "activityReviewScoreSection", "activityReviewCountContainer$delegate", "getActivityReviewCountContainer", "activityReviewCountContainer", "approvedReviewsCount", "Ljava/lang/String;", "getApprovedReviewsCount", "()Ljava/lang/String;", "setApprovedReviewsCount", "ROW_PICASSO_TAG", "getROW_PICASSO_TAG$annotations", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/bookings/reviews/view/ReviewDisclaimerPopUp;", "lxReviewDisclaimerPopUpView$delegate", "Lkotlin/Lazy;", "getLxReviewDisclaimerPopUpView", "()Lcom/expedia/bookings/reviews/view/ReviewDisclaimerPopUp;", "lxReviewDisclaimerPopUpView", "Landroidx/appcompat/app/c;", "lxReviewDisclaimerAlert$delegate", "getLxReviewDisclaimerAlert", "()Landroidx/appcompat/app/c;", "lxReviewDisclaimerAlert", "Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel;", "setViewModel", "(Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel;)V", "viewModel", "com/expedia/lx/searchresults/ActivityViewHolder$target$1", "target", "Lcom/expedia/lx/searchresults/ActivityViewHolder$target$1;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"UseCompatLoadingForDrawables"})
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ActivityViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "activityImage", "getActivityImage()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "activityTitle", "getActivityTitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "activityDurationSection", "getActivityDurationSection()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "getDuration()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "rating", "getRating()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "highlightedReview", "getHighlightedReview()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "vbpLowestPrice", "getVbpLowestPrice()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "strikeOutPrice", "getStrikeOutPrice()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "activityPrice", "getActivityPrice()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "ticketType", "getTicketType()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "primaryBadge", "getPrimaryBadge()Lcom/egcomponents/badge/BadgeWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "secondaryBadge", "getSecondaryBadge()Lcom/egcomponents/badge/BadgeWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "distanceSectionView", "getDistanceSectionView()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "distanceIcon", "getDistanceIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "distanceText", "getDistanceText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "activityPriceContainer", "getActivityPriceContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "strikeThroughPriceContainer", "getStrikeThroughPriceContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "priceGuideline", "getPriceGuideline()Landroidx/constraintlayout/widget/Guideline;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "reviewCountTextView", "getReviewCountTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "moreInfoTriggerBottom", "getMoreInfoTriggerBottom()Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "moreInfoTriggerUpper", "getMoreInfoTriggerUpper()Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "priceMoreInfoTrigger", "getPriceMoreInfoTrigger()Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "tripsFavouriteIcon", "getTripsFavouriteIcon()Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "freeCancellationLabel", "getFreeCancellationLabel()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "cardRoleDescView", "getCardRoleDescView()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "activityReviewScoreSection", "getActivityReviewScoreSection()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(ActivityViewHolder.class, "activityReviewCountContainer", "getActivityReviewCountContainer()Landroid/view/View;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(ActivityViewHolder.class, "viewModel", "getViewModel()Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final String ROW_PICASSO_TAG;

    /* renamed from: activityDurationSection$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty activityDurationSection;

    /* renamed from: activityImage$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty activityImage;

    /* renamed from: activityPrice$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty activityPrice;

    /* renamed from: activityPriceContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty activityPriceContainer;

    /* renamed from: activityReviewCountContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty activityReviewCountContainer;

    /* renamed from: activityReviewScoreSection$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty activityReviewScoreSection;

    /* renamed from: activityTitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty activityTitle;
    private String approvedReviewsCount;

    /* renamed from: cardRoleDescView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty cardRoleDescView;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: distanceIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty distanceIcon;

    /* renamed from: distanceSectionView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty distanceSectionView;

    /* renamed from: distanceText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty distanceText;

    /* renamed from: duration$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty duration;

    /* renamed from: freeCancellationLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty freeCancellationLabel;

    /* renamed from: highlightedReview$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty highlightedReview;

    /* renamed from: lxReviewDisclaimerAlert$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxReviewDisclaimerAlert;

    /* renamed from: lxReviewDisclaimerPopUpView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxReviewDisclaimerPopUpView;

    /* renamed from: moreInfoTriggerBottom$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty moreInfoTriggerBottom;

    /* renamed from: moreInfoTriggerUpper$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty moreInfoTriggerUpper;

    /* renamed from: priceGuideline$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceGuideline;

    /* renamed from: priceMoreInfoTrigger$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceMoreInfoTrigger;

    /* renamed from: primaryBadge$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty primaryBadge;

    /* renamed from: rating$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rating;

    /* renamed from: reviewCountTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty reviewCountTextView;

    /* renamed from: secondaryBadge$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty secondaryBadge;

    /* renamed from: strikeOutPrice$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty strikeOutPrice;

    /* renamed from: strikeThroughPriceContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty strikeThroughPriceContainer;

    @NotNull
    private final ActivityViewHolder$target$1 target;

    /* renamed from: ticketType$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty ticketType;

    /* renamed from: tripsFavouriteIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tripsFavouriteIcon;

    /* renamed from: vbpLowestPrice$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty vbpLowestPrice;

    @NotNull
    private final View view;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.expedia.lx.searchresults.ActivityViewHolder$target$1] */
    public ActivityViewHolder(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.activityImage = KotterKnifeKt.bindView(this, C16007R.id.activity_image);
        this.activityTitle = KotterKnifeKt.bindView(this, C16007R.id.activity_title);
        this.activityDurationSection = KotterKnifeKt.bindView(this, C16007R.id.activity_duration_section);
        this.duration = KotterKnifeKt.bindView(this, C16007R.id.activity_duration);
        this.rating = KotterKnifeKt.bindView(this, C16007R.id.activity_recommendation_rating);
        this.highlightedReview = KotterKnifeKt.bindView(this, C16007R.id.activity_highlighted_review);
        this.vbpLowestPrice = KotterKnifeKt.bindView(this, C16007R.id.activity_vbp_lowest_price_text);
        this.strikeOutPrice = KotterKnifeKt.bindView(this, C16007R.id.activity_original_price);
        this.activityPrice = KotterKnifeKt.bindView(this, C16007R.id.activity_price);
        this.ticketType = KotterKnifeKt.bindView(this, C16007R.id.activity_from_price_ticket_type);
        this.primaryBadge = KotterKnifeKt.bindView(this, C16007R.id.primary_badge);
        this.secondaryBadge = KotterKnifeKt.bindView(this, C16007R.id.secondary_badge);
        this.distanceSectionView = KotterKnifeKt.bindView(this, C16007R.id.activity_distance_section);
        this.distanceIcon = KotterKnifeKt.bindView(this, C16007R.id.activity_distance_icon);
        this.distanceText = KotterKnifeKt.bindView(this, C16007R.id.activity_distance);
        this.activityPriceContainer = KotterKnifeKt.bindView(this, C16007R.id.activity_price_container);
        this.strikeThroughPriceContainer = KotterKnifeKt.bindView(this, C16007R.id.stp_price_container);
        this.priceGuideline = KotterKnifeKt.bindView(this, C16007R.id.gl_activity_price);
        this.reviewCountTextView = KotterKnifeKt.bindView(this, C16007R.id.lx_review_count_without_disclaimer_bottom);
        this.moreInfoTriggerBottom = KotterKnifeKt.bindView(this, C16007R.id.lx_review_count_and_disclaimer_container_bottom);
        this.moreInfoTriggerUpper = KotterKnifeKt.bindView(this, C16007R.id.lx_review_count_and_disclaimer_container_upper);
        this.priceMoreInfoTrigger = KotterKnifeKt.bindView(this, C16007R.id.price_disclaimer);
        this.tripsFavouriteIcon = KotterKnifeKt.bindView(this, C16007R.id.trips_favorite_icon);
        this.freeCancellationLabel = KotterKnifeKt.bindView(this, C16007R.id.activity_free_cancellation_label);
        this.cardRoleDescView = KotterKnifeKt.bindView(this, C16007R.id.activity_card_role_desc);
        this.activityReviewScoreSection = KotterKnifeKt.bindView(this, C16007R.id.activity_review_score_section);
        this.activityReviewCountContainer = KotterKnifeKt.bindView(this, C16007R.id.lx_review_count_text_container);
        this.ROW_PICASSO_TAG = "lx_row";
        this.compositeDisposable = new C83961b();
        this.lxReviewDisclaimerPopUpView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ActivityViewHolder.lxReviewDisclaimerPopUpView_delegate$lambda$0(this.f53286d);
            }
        });
        getTripsFavouriteIcon().setViewCompositionStrategy(InterfaceC3552y2.b.f19884b);
        getCardRoleDescView().setContentDescription(view.getContext().getResources().getString(C9671R.string.accessibility_cont_desc_role_button));
        this.lxReviewDisclaimerAlert = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ActivityViewHolder.lxReviewDisclaimerAlert_delegate$lambda$1(this.f53287d);
            }
        });
        this.viewModel = new NotNullObservableProperty<ActivityViewHolderViewModel>() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ActivityViewHolderViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final ActivityViewHolderViewModel activityViewHolderViewModel = newValue;
                this.this$0.getLxReviewDisclaimerPopUpView().setViewModel(activityViewHolderViewModel.getReviewDisclaimerPopUpViewModel());
                C78332b<String> reviewDialogButtonClickStream = this.this$0.getLxReviewDisclaimerPopUpView().getViewModel().getReviewDialogButtonClickStream();
                final ActivityViewHolder activityViewHolder = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = reviewDialogButtonClickStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        Intrinsics.m123812g(str);
                        if (str.length() == 0) {
                            activityViewHolderViewModel.lxReviewInfoIconDialogClosed();
                        } else {
                            ChromeTabsHelper chromeTabsHelper = new ChromeTabsHelper(str);
                            Context context = activityViewHolder.getView().getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            chromeTabsHelper.showInfoInChromeTab(context);
                        }
                        activityViewHolder.getLxReviewDisclaimerAlert().dismiss();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.compositeDisposable);
                this.this$0.getPrimaryBadge().setViewModel(activityViewHolderViewModel.getPrimaryBadgeViewModel());
                this.this$0.getSecondaryBadge().setViewModel(activityViewHolderViewModel.getSecondaryBadgeViewModel());
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeTextAndVisibility(activityViewHolderViewModel.getActivityTitleStream(), this.this$0.getActivityTitle()), this.this$0.compositeDisposable);
                C78332b<String> activityImageStream = activityViewHolderViewModel.getActivityImageStream();
                final ActivityViewHolder activityViewHolder2 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe2 = activityImageStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        ActivityViewHolder activityViewHolder3 = activityViewHolder2;
                        Intrinsics.m123812g(str);
                        activityViewHolder3.loadActivityImage(str);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.compositeDisposable);
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeText(activityViewHolderViewModel.getDurationStream(), this.this$0.getDuration()), this.this$0.compositeDisposable);
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeVisibility(activityViewHolderViewModel.getDurationSectionVisibilityStream(), this.this$0.getActivityDurationSection()), this.this$0.compositeDisposable);
                if (activityViewHolderViewModel.isHighlightedReviewsEnabled()) {
                    this.this$0.getHighlightedReview().setVisibility(0);
                    C78332b<LXBadgeRating> highLightedReviewStream = activityViewHolderViewModel.getHighLightedReviewStream();
                    final ActivityViewHolder activityViewHolder3 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe3 = highLightedReviewStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$3
                        @Override // zs3.InterfaceC88517g
                        public final void accept(final LXBadgeRating lXBadgeRating) {
                            activityViewHolder3.getHighlightedReview().setContent(C76975c.m241306c(-1358138742, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$3.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                                    invoke(interfaceC3048a, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                        interfaceC3048a.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-1358138742, i14, -1, "com.expedia.lx.searchresults.ActivityViewHolder.viewModel$delegate.<anonymous>.<anonymous>.<anonymous> (ActivityViewHolder.kt:125)");
                                    }
                                    C33416e c33416e = C33416e.f126056a;
                                    final LXBadgeRating lXBadgeRating2 = lXBadgeRating;
                                    c33416e.m99020b(C76975c.m241308e(293417442, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.ActivityViewHolder.viewModel.2.3.1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                            invoke(interfaceC3048a2, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                            if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                                interfaceC3048a2.mo12256p();
                                                return;
                                            }
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(293417442, i15, -1, "com.expedia.lx.searchresults.ActivityViewHolder.viewModel$delegate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivityViewHolder.kt:126)");
                                            }
                                            final LXBadgeRating lXBadgeRating3 = lXBadgeRating2;
                                            kotlin.Function0.m31514c(C76975c.m241308e(149136343, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.ActivityViewHolder.viewModel.2.3.1.1.1
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                                    invoke(interfaceC3048a3, num.intValue());
                                                    return Unit.f159932a;
                                                }

                                                public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                                    if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                                        interfaceC3048a3.mo12256p();
                                                        return;
                                                    }
                                                    if (C3049b.m12463J()) {
                                                        C3049b.m12472S(149136343, i16, -1, "com.expedia.lx.searchresults.ActivityViewHolder.viewModel$delegate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivityViewHolder.kt:127)");
                                                    }
                                                    LXBadgeRating lXBadgeRating4 = lXBadgeRating3;
                                                    Intrinsics.m123812g(lXBadgeRating4);
                                                    C44007y.m138384h(lXBadgeRating4, false, null, interfaceC3048a3, LXBadgeRating.f140708g, 6);
                                                    if (C3049b.m12463J()) {
                                                        C3049b.m12471R();
                                                    }
                                                }
                                            }, interfaceC3048a2, 54), interfaceC3048a2, 6);
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }));
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.this$0.compositeDisposable);
                } else {
                    this.this$0.getActivityReviewCountContainer().setVisibility(0);
                    this.this$0.getActivityReviewScoreSection().setVisibility(0);
                    C78332b<List<Activity.AverageScorePhrasePart>> ratingStream = activityViewHolderViewModel.getRatingStream();
                    final ActivityViewHolder activityViewHolder4 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe4 = ratingStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$4
                        @Override // zs3.InterfaceC88517g
                        public final void accept(final List<Activity.AverageScorePhrasePart> list) {
                            activityViewHolder4.getRating().setContent(C76975c.m241306c(-1694221077, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$4.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                                    invoke(interfaceC3048a, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                        interfaceC3048a.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-1694221077, i14, -1, "com.expedia.lx.searchresults.ActivityViewHolder.viewModel$delegate.<anonymous>.<anonymous>.<anonymous> (ActivityViewHolder.kt:139)");
                                    }
                                    C33416e c33416e = C33416e.f126056a;
                                    final List<Activity.AverageScorePhrasePart> list2 = list;
                                    c33416e.m99020b(C76975c.m241308e(881960083, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.ActivityViewHolder.viewModel.2.4.1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                            invoke(interfaceC3048a2, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                            if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                                interfaceC3048a2.mo12256p();
                                                return;
                                            }
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(881960083, i15, -1, "com.expedia.lx.searchresults.ActivityViewHolder.viewModel$delegate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivityViewHolder.kt:140)");
                                            }
                                            final List<Activity.AverageScorePhrasePart> list3 = list2;
                                            kotlin.Function0.m31514c(C76975c.m241308e(1696520638, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.ActivityViewHolder.viewModel.2.4.1.1.1
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                                    invoke(interfaceC3048a3, num.intValue());
                                                    return Unit.f159932a;
                                                }

                                                public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                                    if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                                        interfaceC3048a3.mo12256p();
                                                        return;
                                                    }
                                                    if (C3049b.m12463J()) {
                                                        C3049b.m12472S(1696520638, i16, -1, "com.expedia.lx.searchresults.ActivityViewHolder.viewModel$delegate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivityViewHolder.kt:141)");
                                                    }
                                                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "RatingView");
                                                    interfaceC3048a3.mo12271u(-574512523);
                                                    Object objMo12199O = interfaceC3048a3.mo12199O();
                                                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                                        objMo12199O = new Function1<InterfaceC77038w, Unit>() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$4$1$1$1$1$1
                                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                            public final void invoke2(InterfaceC77038w clearAndSetSemantics) {
                                                                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                                                            }

                                                            @Override // kotlin.jvm.functions.Function1
                                                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                                                                invoke2(interfaceC77038w);
                                                                return Unit.f159932a;
                                                            }
                                                        };
                                                        interfaceC3048a3.mo12187I(objMo12199O);
                                                    }
                                                    interfaceC3048a3.mo12262r();
                                                    Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
                                                    List<Activity.AverageScorePhrasePart> list4 = list3;
                                                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a3, 0);
                                                    int iM167445a = C53447i.m167445a(interfaceC3048a3, 0);
                                                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a3.mo12239i();
                                                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a3, modifierM241495c);
                                                    InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                                                    Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                                                    if (interfaceC3048a3.mo12178E() == null) {
                                                        C53447i.m167447c();
                                                    }
                                                    interfaceC3048a3.mo12250n();
                                                    if (interfaceC3048a3.getInserting()) {
                                                        interfaceC3048a3.mo12213V(function0M14357a);
                                                    } else {
                                                        interfaceC3048a3.mo12241j();
                                                    }
                                                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a3);
                                                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                                                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                                                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                                                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                                                    }
                                                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                                                    C2038p1 c2038p1 = C2038p1.f10238a;
                                                    interfaceC3048a3.mo12271u(-1497204848);
                                                    Intrinsics.m123812g(list4);
                                                    Iterator<T> it = list4.iterator();
                                                    while (it.hasNext()) {
                                                        EgdsStylizedText egdsStylizedText = ((Activity.AverageScorePhrasePart) it.next()).getEgdsStylizedText();
                                                        C18465v0.m46468a(egdsStylizedText.getText(), new AbstractC52073a.b(TextWeightExtensionsKt.getEGDSTextWeight(egdsStylizedText.getWeight()), TextThemeExtensionsKt.getEGDSTextTheme(egdsStylizedText.getTheme()), 0, null, 12, null), null, 0, 0, null, interfaceC3048a3, AbstractC52073a.b.f208126f << 3, 60);
                                                    }
                                                    interfaceC3048a3.mo12262r();
                                                    interfaceC3048a3.mo12244l();
                                                    if (C3049b.m12463J()) {
                                                        C3049b.m12471R();
                                                    }
                                                }
                                            }, interfaceC3048a2, 54), interfaceC3048a2, 6);
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }));
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.this$0.compositeDisposable);
                    C78332b<String> reviewInfoIconText = activityViewHolderViewModel.getReviewInfoIconText();
                    final ActivityViewHolder activityViewHolder5 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe5 = reviewInfoIconText.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$5
                        @Override // zs3.InterfaceC88517g
                        public final void accept(String str) {
                            activityViewHolder5.getLxReviewDisclaimerPopUpView().getViewModel().getReviewDisclaimerMessageStream().onNext(str);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, this.this$0.compositeDisposable);
                    C78332b<List<DialogButton>> reviewActionDialogButtonsStream = activityViewHolderViewModel.getReviewActionDialogButtonsStream();
                    final ActivityViewHolder activityViewHolder6 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe6 = reviewActionDialogButtonsStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$6
                        @Override // zs3.InterfaceC88517g
                        public final void accept(List<DialogButton> list) {
                            activityViewHolder6.getLxReviewDisclaimerPopUpView().getViewModel().getReviewDisclaimerButtonStream().onNext(list);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, this.this$0.compositeDisposable);
                }
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeTextAndVisibility(activityViewHolderViewModel.getVbpLowestPriceStream(), this.this$0.getVbpLowestPrice()), this.this$0.compositeDisposable);
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeTextAndVisibility(activityViewHolderViewModel.getStrikeOutPriceStream(), this.this$0.getStrikeOutPrice()), this.this$0.compositeDisposable);
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeTextAndVisibility(activityViewHolderViewModel.getActivityPriceStream(), this.this$0.getActivityPrice()), this.this$0.compositeDisposable);
                C78332b<List<String>> ticketTypeStream = activityViewHolderViewModel.getTicketTypeStream();
                final ActivityViewHolder activityViewHolder7 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe7 = ticketTypeStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<String> list) {
                        TextView ticketType = activityViewHolder7.getTicketType();
                        List<String> list2 = list;
                        ticketType.setVisibility((list2 == null || list2.isEmpty()) ? 8 : 0);
                        if (list != null) {
                            ticketType.setText(CollectionsKt.m123302E0(list, "\n", null, null, 0, null, null, 62, null));
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe7, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe7, this.this$0.compositeDisposable);
                C78332b<String> bottomContainerRatingStream = activityViewHolderViewModel.getBottomContainerRatingStream();
                final ActivityViewHolder activityViewHolder8 = this.this$0;
                bottomContainerRatingStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$8
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        activityViewHolder8.setApprovedReviewsCount(str);
                    }
                });
                C78332b<Boolean> showBottomReviewContainerWithDisclaimer = activityViewHolderViewModel.getShowBottomReviewContainerWithDisclaimer();
                final ActivityViewHolder activityViewHolder9 = this.this$0;
                showBottomReviewContainerWithDisclaimer.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$9
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        if (bool.booleanValue()) {
                            activityViewHolder9.showBottomReviewContainerWithDisclaimer();
                        } else {
                            activityViewHolder9.getMoreInfoTriggerBottom().setVisibility(8);
                        }
                    }
                });
                C78332b<Boolean> showBottomReviewContainerWithoutDisclaimer = activityViewHolderViewModel.getShowBottomReviewContainerWithoutDisclaimer();
                final ActivityViewHolder activityViewHolder10 = this.this$0;
                showBottomReviewContainerWithoutDisclaimer.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$10
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        if (bool.booleanValue()) {
                            activityViewHolder10.showBottomReviewCountTextView();
                            return;
                        }
                        activityViewHolder10.getMoreInfoTriggerBottom().setVisibility(8);
                        activityViewHolder10.getMoreInfoTriggerUpper().setVisibility(8);
                        activityViewHolder10.getReviewCountTextView().setVisibility(8);
                    }
                });
                C78332b<Optional<String>> showStrikeThroughPriceInfoTrigger = activityViewHolderViewModel.getShowStrikeThroughPriceInfoTrigger();
                final ActivityViewHolder activityViewHolder11 = this.this$0;
                showStrikeThroughPriceInfoTrigger.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$11
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Optional<String> optional) {
                        String value = optional.getValue();
                        if (value == null || value.length() == 0) {
                            activityViewHolder11.getPriceMoreInfoTrigger().setVisibility(8);
                        } else {
                            activityViewHolder11.showPriceContainerWithDisclaimer(optional.getValue());
                        }
                    }
                });
                ViewOnClickExtensionsKt.setOnClickListenerWithDebounce(this.this$0.getView(), new Function1<View, Unit>() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$12
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view2) {
                        invoke2(view2);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(View view2) {
                        activityViewHolderViewModel.getItemViewClickStream().onNext(Unit.f159932a);
                    }
                });
                C78332b<Integer> distanceIconStream = activityViewHolderViewModel.getDistanceIconStream();
                final ActivityViewHolder activityViewHolder12 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe8 = distanceIconStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$13
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        ImageView distanceIcon = activityViewHolder12.getDistanceIcon();
                        Context context = activityViewHolder12.itemView.getContext();
                        Intrinsics.m123812g(num);
                        distanceIcon.setImageDrawable(context.getDrawable(num.intValue()));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe8, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe8, this.this$0.compositeDisposable);
                C78332b<String> distanceTextStream = activityViewHolderViewModel.getDistanceTextStream();
                final ActivityViewHolder activityViewHolder13 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe9 = distanceTextStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$14
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        activityViewHolder13.getDistanceText().setText(str);
                        activityViewHolder13.getDistanceSectionView().setVisibility(Strings.isEmpty(str) ? 8 : 0);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe9, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe9, this.this$0.compositeDisposable);
                C78332b<Unit> textPriceSubject = activityViewHolderViewModel.getTextPriceSubject();
                final ActivityViewHolder activityViewHolder14 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe10 = textPriceSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$15
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        activityViewHolder14.setPriceTextSize();
                        LinearLayout activityPriceContainer = activityViewHolder14.getActivityPriceContainer();
                        final ActivityViewHolder activityViewHolder15 = activityViewHolder14;
                        activityPriceContainer.post(new Runnable() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$15.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                activityViewHolder15.scalePriceSize();
                            }
                        });
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe10, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe10, this.this$0.compositeDisposable);
                C78332b<String> activityPriceContentDesc = activityViewHolderViewModel.getActivityPriceContentDesc();
                final ActivityViewHolder activityViewHolder15 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe11 = activityPriceContentDesc.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$16
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        activityViewHolder15.getActivityPriceContainer().setContentDescription(str);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe11, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe11, this.this$0.compositeDisposable);
                C78332b<String> activityRatingContentDesc = activityViewHolderViewModel.getActivityRatingContentDesc();
                final ActivityViewHolder activityViewHolder16 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe12 = activityRatingContentDesc.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$17
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        activityViewHolder16.getRating().setContentDescription(str);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe12, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe12, this.this$0.compositeDisposable);
                C78332b<TripsSaveItemVM> activitySaveItemStream = activityViewHolderViewModel.getActivitySaveItemStream();
                final ActivityViewHolder activityViewHolder17 = this.this$0;
                activitySaveItemStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$18
                    @Override // zs3.InterfaceC88517g
                    public final void accept(TripsSaveItemVM tripsSaveItemVM) {
                        activityViewHolder17.getTripsFavouriteIcon().setSaveItem(tripsSaveItemVM);
                        activityViewHolder17.getTripsFavouriteIcon().setVisibility(0);
                        TripsFavouriteIcon tripsFavouriteIcon = activityViewHolder17.getTripsFavouriteIcon();
                        final ActivityViewHolderViewModel activityViewHolderViewModel2 = activityViewHolderViewModel;
                        tripsFavouriteIcon.setShowSnackBar(new Function1<TripsViewData, Unit>() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$18.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TripsViewData tripsViewData) {
                                invoke2(tripsViewData);
                                return Unit.f159932a;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TripsViewData tripsViewData) {
                                Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
                                activityViewHolderViewModel2.getShowSnackbarSubject().onNext(tripsViewData);
                            }
                        });
                        TripsFavouriteIcon tripsFavouriteIcon2 = activityViewHolder17.getTripsFavouriteIcon();
                        final ActivityViewHolderViewModel activityViewHolderViewModel3 = activityViewHolderViewModel;
                        tripsFavouriteIcon2.setShowLoader(new Function1<Boolean, Unit>() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$18.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                invoke(bool.booleanValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(boolean z14) {
                                activityViewHolderViewModel3.getShowLoaderSubject().onNext(Boolean.valueOf(z14));
                            }
                        });
                    }
                });
                C78332b<Pair<Integer, Integer>> freeCancellationStyle = activityViewHolderViewModel.getFreeCancellationStyle();
                final ActivityViewHolder activityViewHolder18 = this.this$0;
                freeCancellationStyle.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$viewModel$2$19
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Pair<Integer, Integer> pair) {
                        activityViewHolder18.getFreeCancellationLabel().setTextColor(pair.m122970e().intValue());
                        activityViewHolder18.getFreeCancellationLabel().setTypefaceByStyle(pair.m122971f().intValue());
                    }
                });
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeTextAndVisibility(activityViewHolderViewModel.getFreeCancellationStream(), this.this$0.getFreeCancellationLabel()), this.this$0.compositeDisposable);
            }
        };
        this.target = new PicassoTarget() { // from class: com.expedia.lx.searchresults.ActivityViewHolder$target$1
            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapFailed(Drawable errorDrawable) {
                super.onBitmapFailed(errorDrawable);
                if (errorDrawable != null) {
                    this.this$0.getActivityImage().setImageDrawable(errorDrawable);
                }
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapLoaded(Bitmap bitmap, C20383s.e from) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(from, "from");
                super.onBitmapLoaded(bitmap, from);
                this.this$0.getActivityImage().setImageBitmap(bitmap);
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onPrepareLoad(Drawable placeHolderDrawable) {
                super.onPrepareLoad(placeHolderDrawable);
                this.this$0.getActivityImage().setImageDrawable(placeHolderDrawable);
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
    public final void loadActivityImage(String url) {
        PicassoHelper.Builder builder = new PicassoHelper.Builder(this.itemView.getContext());
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.setPlaceholder(new UDSImageMissingDrawable(context)).fade().setTag(this.ROW_PICASSO_TAG).setTarget(this.target).build().load(url);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DialogInterfaceC1561c lxReviewDisclaimerAlert_delegate$lambda$1(ActivityViewHolder activityViewHolder) {
        Context context = activityViewHolder.view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setView((View) activityViewHolder.getLxReviewDisclaimerPopUpView());
        uDSAlertDialogBuilder.setCancelable(true);
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        return dialogInterfaceC1561cCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReviewDisclaimerPopUp lxReviewDisclaimerPopUpView_delegate$lambda$0(ActivityViewHolder activityViewHolder) {
        Context context = activityViewHolder.view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ReviewDisclaimerPopUp(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scalePriceSize() {
        getPriceGuideline().setGuidelinePercent(0.4f);
        if (TextViewExtensionsKt.setTextSizeToMatchWidth(C41063f.m123533t(getActivityPrice()), getActivityPriceContainer().getMeasuredWidth() - (getStrikeThroughPriceContainer().getMeasuredWidth() + getActivityPrice().getPaddingStart()), 0.2f)) {
            getActivityPriceContainer().setOrientation(0);
        } else {
            getActivityPriceContainer().setOrientation(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPriceTextSize() {
        getStrikeOutPrice().setIncludeFontPadding(false);
        getActivityPrice().setIncludeFontPadding(false);
        getActivityPrice().setTypefaceByStyle(getViewModel().getTypeFaceByStyle());
        getStrikeOutPrice().setTextSize(0, getViewModel().getStpTextSize());
        getActivityPrice().setTextAppearance(C10001R.style.Core_Text_600_Bold);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBottomReviewContainerWithDisclaimer() {
        getReviewCountTextView().setVisibility(8);
        getMoreInfoTriggerUpper().setVisibility(8);
        getMoreInfoTriggerBottom().setVisibility(8);
        String str = this.approvedReviewsCount;
        if (str != null && !StringsKt.m130339n0(str)) {
            UDSMoreInfoTrigger moreInfoTriggerBottom = getMoreInfoTriggerBottom();
            moreInfoTriggerBottom.setVisibility(0);
            moreInfoTriggerBottom.setText(this.approvedReviewsCount);
            moreInfoTriggerBottom.setContentDescription(getViewModel().setReviewInfoIconContDesc());
            moreInfoTriggerBottom.setMoreInfoTriggerClickListener(new View.OnClickListener() { // from class: com.expedia.lx.searchresults.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f53282d.showReviewInfoIconDialog();
                }
            });
            return;
        }
        if (getRating().getVisibility() != 8) {
            UDSMoreInfoTrigger moreInfoTriggerUpper = getMoreInfoTriggerUpper();
            moreInfoTriggerUpper.setVisibility(0);
            moreInfoTriggerUpper.setText(this.approvedReviewsCount);
            moreInfoTriggerUpper.setContentDescription(getViewModel().setReviewInfoIconContDesc());
            moreInfoTriggerUpper.setMoreInfoTriggerClickListener(new View.OnClickListener() { // from class: com.expedia.lx.searchresults.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f53283d.showReviewInfoIconDialog();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBottomReviewCountTextView() {
        getMoreInfoTriggerBottom().setVisibility(8);
        getMoreInfoTriggerUpper().setVisibility(8);
        com.expedia.android.design.extensions.TextViewExtensionsKt.setTextAndVisibility(getReviewCountTextView(), this.approvedReviewsCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPriceContainerWithDisclaimer(final String dialogText) {
        UDSMoreInfoTrigger priceMoreInfoTrigger = getPriceMoreInfoTrigger();
        priceMoreInfoTrigger.setVisibility(0);
        priceMoreInfoTrigger.setContentDescription(getViewModel().setPriceInfoIconContDesc());
        priceMoreInfoTrigger.setMoreInfoTriggerClickListener(new View.OnClickListener() { // from class: com.expedia.lx.searchresults.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityViewHolder.showPriceContainerWithDisclaimer$lambda$8$lambda$7(this.f53284d, dialogText, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPriceContainerWithDisclaimer$lambda$8$lambda$7(ActivityViewHolder activityViewHolder, String str, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        activityViewHolder.showPriceInfoIconDialog(context, str);
    }

    private final void showPriceInfoIconDialog(Context context, String text) {
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setMessage((CharSequence) text);
        uDSAlertDialogBuilder.setCancelable(true);
        uDSAlertDialogBuilder.setNegativeButton(C10001R.string.close_dialog, new DialogInterface.OnClickListener() { // from class: com.expedia.lx.searchresults.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                ActivityViewHolder.showPriceInfoIconDialog$lambda$9(this.f53281d, dialogInterface, i14);
            }
        });
        getViewModel().lxPriceInfoIconClickedOpen();
        uDSAlertDialogBuilder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPriceInfoIconDialog$lambda$9(ActivityViewHolder activityViewHolder, DialogInterface dialogInterface, int i14) {
        activityViewHolder.getViewModel().lxPriceInfoIconDialogClosed();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showReviewInfoIconDialog() {
        getViewModel().lxReviewInfoIconClicked();
        getLxReviewDisclaimerAlert().show();
    }

    public final void cleanUp() {
        this.compositeDisposable.m264282e();
        getTripsFavouriteIcon().disposeComposition();
        getActivityImage().setImageDrawable(null);
    }

    @NotNull
    public final View getActivityDurationSection() {
        return (View) this.activityDurationSection.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final ImageView getActivityImage() {
        return (ImageView) this.activityImage.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TextView getActivityPrice() {
        return (TextView) this.activityPrice.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final LinearLayout getActivityPriceContainer() {
        return (LinearLayout) this.activityPriceContainer.getValue(this, $$delegatedProperties[15]);
    }

    @NotNull
    public final View getActivityReviewCountContainer() {
        return (View) this.activityReviewCountContainer.getValue(this, $$delegatedProperties[26]);
    }

    @NotNull
    public final View getActivityReviewScoreSection() {
        return (View) this.activityReviewScoreSection.getValue(this, $$delegatedProperties[25]);
    }

    @NotNull
    public final TextView getActivityTitle() {
        return (TextView) this.activityTitle.getValue(this, $$delegatedProperties[1]);
    }

    public final String getApprovedReviewsCount() {
        return this.approvedReviewsCount;
    }

    @NotNull
    public final View getCardRoleDescView() {
        return (View) this.cardRoleDescView.getValue(this, $$delegatedProperties[24]);
    }

    @NotNull
    public final ImageView getDistanceIcon() {
        return (ImageView) this.distanceIcon.getValue(this, $$delegatedProperties[13]);
    }

    @NotNull
    public final View getDistanceSectionView() {
        return (View) this.distanceSectionView.getValue(this, $$delegatedProperties[12]);
    }

    @NotNull
    public final TextView getDistanceText() {
        return (TextView) this.distanceText.getValue(this, $$delegatedProperties[14]);
    }

    @NotNull
    public final TextView getDuration() {
        return (TextView) this.duration.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getFreeCancellationLabel() {
        return (TextView) this.freeCancellationLabel.getValue(this, $$delegatedProperties[23]);
    }

    @NotNull
    public final ComposeView getHighlightedReview() {
        return (ComposeView) this.highlightedReview.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final UDSMoreInfoTrigger getMoreInfoTriggerBottom() {
        return (UDSMoreInfoTrigger) this.moreInfoTriggerBottom.getValue(this, $$delegatedProperties[19]);
    }

    @NotNull
    public final UDSMoreInfoTrigger getMoreInfoTriggerUpper() {
        return (UDSMoreInfoTrigger) this.moreInfoTriggerUpper.getValue(this, $$delegatedProperties[20]);
    }

    @NotNull
    public final Guideline getPriceGuideline() {
        return (Guideline) this.priceGuideline.getValue(this, $$delegatedProperties[17]);
    }

    @NotNull
    public final UDSMoreInfoTrigger getPriceMoreInfoTrigger() {
        return (UDSMoreInfoTrigger) this.priceMoreInfoTrigger.getValue(this, $$delegatedProperties[21]);
    }

    @NotNull
    public final BadgeWidget getPrimaryBadge() {
        return (BadgeWidget) this.primaryBadge.getValue(this, $$delegatedProperties[10]);
    }

    @NotNull
    public final ComposeView getRating() {
        return (ComposeView) this.rating.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TextView getReviewCountTextView() {
        return (TextView) this.reviewCountTextView.getValue(this, $$delegatedProperties[18]);
    }

    @NotNull
    public final BadgeWidget getSecondaryBadge() {
        return (BadgeWidget) this.secondaryBadge.getValue(this, $$delegatedProperties[11]);
    }

    @NotNull
    public final TextView getStrikeOutPrice() {
        return (TextView) this.strikeOutPrice.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final LinearLayout getStrikeThroughPriceContainer() {
        return (LinearLayout) this.strikeThroughPriceContainer.getValue(this, $$delegatedProperties[16]);
    }

    @NotNull
    public final TextView getTicketType() {
        return (TextView) this.ticketType.getValue(this, $$delegatedProperties[9]);
    }

    @NotNull
    public final TripsFavouriteIcon getTripsFavouriteIcon() {
        return (TripsFavouriteIcon) this.tripsFavouriteIcon.getValue(this, $$delegatedProperties[22]);
    }

    @NotNull
    public final TextView getVbpLowestPrice() {
        return (TextView) this.vbpLowestPrice.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final View getView() {
        return this.view;
    }

    @NotNull
    public final ActivityViewHolderViewModel getViewModel() {
        return (ActivityViewHolderViewModel) this.viewModel.getValue(this, $$delegatedProperties[27]);
    }

    public final void setApprovedReviewsCount(String str) {
        this.approvedReviewsCount = str;
    }

    public final void setViewModel(@NotNull ActivityViewHolderViewModel activityViewHolderViewModel) {
        Intrinsics.checkNotNullParameter(activityViewHolderViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[27], activityViewHolderViewModel);
    }

    private static /* synthetic */ void getROW_PICASSO_TAG$annotations() {
    }
}

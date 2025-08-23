package com.expedia.hotels.infosite.details.content.roomOffers.detail;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.android.design.component.UDSLink;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.apollographql.type.LodgingMessageTheme;
import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.extensions.HotelMessageThemeExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.StrUtils;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.data.HotelValueAdd;
import com.expedia.hotels.infosite.details.content.roomOffers.detail.rateactionbutton.HotelRoomRateActionButton;
import com.expedia.hotels.infosite.pricebreakdown.PriceSummaryWrapper;
import com.expedia.hotels.utils.HotelUiUtil;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.UDSBadge;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import ol3.C57927b;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: HotelRoomDetailView.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0011\u001a\u00020\b2\u001a\u0010\u0010\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\nJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\nJ\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\nJ\u001d\u0010&\u001a\u00020\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u000eH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\nJ\u0015\u0010)\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b)\u0010\fJ\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00106\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u00102R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00100\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00100\u001a\u0004\b>\u0010?R\u001b\u0010C\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00100\u001a\u0004\bB\u00102R\u001b\u0010F\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00100\u001a\u0004\bE\u0010?R\u001b\u0010I\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u00100\u001a\u0004\bH\u00102R\u001b\u0010L\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u00100\u001a\u0004\bK\u00102R\u001b\u0010P\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u00100\u001a\u0004\bN\u0010OR\u001b\u0010S\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u00100\u001a\u0004\bR\u00102R\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u00100\u001a\u0004\bY\u0010ZR\u001b\u0010^\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u00100\u001a\u0004\b]\u00102R\u001b\u0010a\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u00100\u001a\u0004\b`\u00102R\u001b\u0010d\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u00100\u001a\u0004\bc\u00102R\u001b\u0010g\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u00100\u001a\u0004\bf\u00102R\u001b\u0010j\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u00100\u001a\u0004\bi\u0010:R\u001b\u0010o\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u00100\u001a\u0004\bm\u0010nR\u001b\u0010r\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u00100\u001a\u0004\bq\u00102R\u001b\u0010w\u001a\u00020s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u00100\u001a\u0004\bu\u0010vR\u001b\u0010z\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u00100\u001a\u0004\by\u00102R\u001b\u0010}\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u00100\u001a\u0004\b|\u00102R\u001c\u0010\u0080\u0001\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b~\u00100\u001a\u0004\b\u007f\u0010?R\u001e\u0010\u0083\u0001\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0001\u00100\u001a\u0005\b\u0082\u0001\u00102R\u001e\u0010\u0086\u0001\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0084\u0001\u00100\u001a\u0005\b\u0085\u0001\u00102R \u0010\u008b\u0001\u001a\u00030\u0087\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0088\u0001\u00100\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001e\u0010\u008e\u0001\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u008c\u0001\u00100\u001a\u0005\b\u008d\u0001\u0010?R\u001e\u0010\u0091\u0001\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u008f\u0001\u00100\u001a\u0005\b\u0090\u0001\u0010:R\u001e\u0010\u0094\u0001\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0092\u0001\u00100\u001a\u0005\b\u0093\u0001\u00102R\u001e\u0010\u0097\u0001\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0095\u0001\u00100\u001a\u0005\b\u0096\u0001\u00102R \u0010\u009c\u0001\u001a\u00030\u0098\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0099\u0001\u00100\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R \u0010¡\u0001\u001a\u00030\u009d\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u009e\u0001\u00100\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001e\u0010¤\u0001\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b¢\u0001\u00100\u001a\u0005\b£\u0001\u0010nR,\u0010§\u0001\u001a\u0012\u0012\r\u0012\u000b ¦\u0001*\u0004\u0018\u00010\b0\b0¥\u00018\u0006¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001RT\u0010«\u0001\u001a:\u00125\u00123\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f ¦\u0001*\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r0\r0¥\u00018\u0006¢\u0006\u0010\n\u0006\b«\u0001\u0010¨\u0001\u001a\u0006\b¬\u0001\u0010ª\u0001RD\u0010\u00ad\u0001\u001a*\u0012%\u0012#\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f ¦\u0001*\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r0\r0¥\u00018\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010¨\u0001\u001a\u0006\b®\u0001\u0010ª\u0001¨\u0006¯\u0001"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/HotelRoomDetailView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/HotelRoomDetailViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/HotelRoomDetailViewModel;)V", "", "setupPrice", "()V", "setPriceDetailsLink", "(Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/HotelRoomDetailViewModel;)V", "Lkotlin/Pair;", "", "", "popupInfo", "showCancellationPoliciesDialog", "(Lkotlin/Pair;)V", "valueAddsDescription", "valueAddsAdditionalInfo", "showAdditionalInfoDialog", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/hotels/data/HotelValueAdd;", "valueAdd", "Landroid/graphics/ColorFilter;", "filter", "Landroid/view/ViewGroup;", "viewGroup", "createValueAddTextView", "(Lcom/expedia/hotels/data/HotelValueAdd;Landroid/graphics/ColorFilter;Landroid/view/ViewGroup;)V", "initPriceInfoClickListener", "resizePriceTextViews", "stackPriceTextViews", "setRoomTotalPriceMessageBottomMargin", "setInfoIconWidthHeight", "Lcom/expedia/bookings/data/hotels/HotelRate$LodgingMessage;", C20312i.f69494e, "addPriceMessages", "(Ljava/util/List;)V", "setupPriceSummaryViewsVisibility", "bindViewModel", "showNonRefundableDialog", "Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/HotelRoomDetailViewModel;", "getViewModel", "()Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/HotelRoomDetailViewModel;", "Lcom/eg/android/ui/components/TextView;", "optionTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getOptionTextView", "()Lcom/eg/android/ui/components/TextView;", "optionTextView", "cancellationTextView$delegate", "getCancellationTextView", "cancellationTextView", "Landroid/widget/ImageView;", "cancellationDisclaimerIcon$delegate", "getCancellationDisclaimerIcon", "()Landroid/widget/ImageView;", "cancellationDisclaimerIcon", "Landroid/widget/LinearLayout;", "cancellationDisclaimerContainer$delegate", "getCancellationDisclaimerContainer", "()Landroid/widget/LinearLayout;", "cancellationDisclaimerContainer", "cancellationTimeTextView$delegate", "getCancellationTimeTextView", "cancellationTimeTextView", "valueAddsContainer$delegate", "getValueAddsContainer", "valueAddsContainer", "earnMessageTextView$delegate", "getEarnMessageTextView", "earnMessageTextView", "loyaltyMessageTextView$delegate", "getLoyaltyMessageTextView", "loyaltyMessageTextView", "loyaltyMessageContainer$delegate", "getLoyaltyMessageContainer", "()Landroid/view/ViewGroup;", "loyaltyMessageContainer", "mandatoryFeeTextView$delegate", "getMandatoryFeeTextView", "mandatoryFeeTextView", "Lcom/eg/android/ui/components/UDSBadge;", "roomOfferBadge", "Lcom/eg/android/ui/components/UDSBadge;", "Lcom/egcomponents/badge/BadgeWidget;", "secondaryBadge$delegate", "getSecondaryBadge", "()Lcom/egcomponents/badge/BadgeWidget;", "secondaryBadge", "payLaterPriceTextView$delegate", "getPayLaterPriceTextView", "payLaterPriceTextView", "payLaterPriceDescriptorTextView$delegate", "getPayLaterPriceDescriptorTextView", "payLaterPriceDescriptorTextView", "payLaterRoomTotalPriceMessageTextView$delegate", "getPayLaterRoomTotalPriceMessageTextView", "payLaterRoomTotalPriceMessageTextView", "strikeThroughTextView$delegate", "getStrikeThroughTextView", "strikeThroughTextView", "priceInfoIcon$delegate", "getPriceInfoIcon", "priceInfoIcon", "Landroid/view/View;", "priceInfoIconContainer$delegate", "getPriceInfoIconContainer", "()Landroid/view/View;", "priceInfoIconContainer", "priceTextView$delegate", "getPriceTextView", "priceTextView", "Lcom/expedia/android/design/component/UDSLink;", "roomPriceDetail$delegate", "getRoomPriceDetail", "()Lcom/expedia/android/design/component/UDSLink;", "roomPriceDetail", "payLaterAmountDueTextView$delegate", "getPayLaterAmountDueTextView", "payLaterAmountDueTextView", "pricePerPersonPerRoomMessageTextView$delegate", "getPricePerPersonPerRoomMessageTextView", "pricePerPersonPerRoomMessageTextView", "priceMessageContainer$delegate", "getPriceMessageContainer", "priceMessageContainer", "roomTotalPriceMessageTextView$delegate", "getRoomTotalPriceMessageTextView", "roomTotalPriceMessageTextView", "detailedRoomPriceTypeTextView$delegate", "getDetailedRoomPriceTypeTextView", "detailedRoomPriceTypeTextView", "Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/rateactionbutton/HotelRoomRateActionButton;", "hotelRoomRowButton$delegate", "getHotelRoomRowButton", "()Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/rateactionbutton/HotelRoomRateActionButton;", "hotelRoomRowButton", "roomLeftContainer$delegate", "getRoomLeftContainer", "roomLeftContainer", "urgencyIcon$delegate", "getUrgencyIcon", "urgencyIcon", "roomLeftTextView$delegate", "getRoomLeftTextView", "roomLeftTextView", "confidenceMessageTextView$delegate", "getConfidenceMessageTextView", "confidenceMessageTextView", "Landroid/view/ViewStub;", "dealContainerViewStub$delegate", "getDealContainerViewStub", "()Landroid/view/ViewStub;", "dealContainerViewStub", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceSummaryWrapper;", "priceSummary$delegate", "getPriceSummary", "()Lcom/expedia/hotels/infosite/pricebreakdown/PriceSummaryWrapper;", "priceSummary", "roomOptionDivider$delegate", "getRoomOptionDivider", "roomOptionDivider", "Lvt3/b;", "kotlin.jvm.PlatformType", "nonRefundableLabelClickSubject", "Lvt3/b;", "getNonRefundableLabelClickSubject", "()Lvt3/b;", "cancellationInfoTextClickStream", "getCancellationInfoTextClickStream", "additionalinfoIconClickStream", "getAdditionalinfoIconClickStream", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelRoomDetailView extends RelativeLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "optionTextView", "getOptionTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "cancellationTextView", "getCancellationTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "cancellationDisclaimerIcon", "getCancellationDisclaimerIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "cancellationDisclaimerContainer", "getCancellationDisclaimerContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "cancellationTimeTextView", "getCancellationTimeTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "valueAddsContainer", "getValueAddsContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "earnMessageTextView", "getEarnMessageTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "loyaltyMessageTextView", "getLoyaltyMessageTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "loyaltyMessageContainer", "getLoyaltyMessageContainer()Landroid/view/ViewGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "mandatoryFeeTextView", "getMandatoryFeeTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "secondaryBadge", "getSecondaryBadge()Lcom/egcomponents/badge/BadgeWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "payLaterPriceTextView", "getPayLaterPriceTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "payLaterPriceDescriptorTextView", "getPayLaterPriceDescriptorTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "payLaterRoomTotalPriceMessageTextView", "getPayLaterRoomTotalPriceMessageTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "strikeThroughTextView", "getStrikeThroughTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "priceInfoIcon", "getPriceInfoIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "priceInfoIconContainer", "getPriceInfoIconContainer()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "priceTextView", "getPriceTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "roomPriceDetail", "getRoomPriceDetail()Lcom/expedia/android/design/component/UDSLink;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "payLaterAmountDueTextView", "getPayLaterAmountDueTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "pricePerPersonPerRoomMessageTextView", "getPricePerPersonPerRoomMessageTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "priceMessageContainer", "getPriceMessageContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "roomTotalPriceMessageTextView", "getRoomTotalPriceMessageTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "detailedRoomPriceTypeTextView", "getDetailedRoomPriceTypeTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "hotelRoomRowButton", "getHotelRoomRowButton()Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/rateactionbutton/HotelRoomRateActionButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "roomLeftContainer", "getRoomLeftContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "urgencyIcon", "getUrgencyIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "roomLeftTextView", "getRoomLeftTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "confidenceMessageTextView", "getConfidenceMessageTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "dealContainerViewStub", "getDealContainerViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "priceSummary", "getPriceSummary()Lcom/expedia/hotels/infosite/pricebreakdown/PriceSummaryWrapper;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomDetailView.class, "roomOptionDivider", "getRoomOptionDivider()Landroid/view/View;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Pair<String, String>> additionalinfoIconClickStream;

    /* renamed from: cancellationDisclaimerContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty cancellationDisclaimerContainer;

    /* renamed from: cancellationDisclaimerIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty cancellationDisclaimerIcon;

    @NotNull
    private final C78332b<Pair<List<String>, String>> cancellationInfoTextClickStream;

    /* renamed from: cancellationTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty cancellationTextView;

    /* renamed from: cancellationTimeTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty cancellationTimeTextView;

    /* renamed from: confidenceMessageTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty confidenceMessageTextView;

    /* renamed from: dealContainerViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty dealContainerViewStub;

    /* renamed from: detailedRoomPriceTypeTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty detailedRoomPriceTypeTextView;

    /* renamed from: earnMessageTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty earnMessageTextView;

    /* renamed from: hotelRoomRowButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelRoomRowButton;

    /* renamed from: loyaltyMessageContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loyaltyMessageContainer;

    /* renamed from: loyaltyMessageTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loyaltyMessageTextView;

    /* renamed from: mandatoryFeeTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty mandatoryFeeTextView;

    @NotNull
    private final C78332b<Unit> nonRefundableLabelClickSubject;

    /* renamed from: optionTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty optionTextView;

    /* renamed from: payLaterAmountDueTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payLaterAmountDueTextView;

    /* renamed from: payLaterPriceDescriptorTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payLaterPriceDescriptorTextView;

    /* renamed from: payLaterPriceTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payLaterPriceTextView;

    /* renamed from: payLaterRoomTotalPriceMessageTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payLaterRoomTotalPriceMessageTextView;

    /* renamed from: priceInfoIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceInfoIcon;

    /* renamed from: priceInfoIconContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceInfoIconContainer;

    /* renamed from: priceMessageContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceMessageContainer;

    /* renamed from: pricePerPersonPerRoomMessageTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pricePerPersonPerRoomMessageTextView;

    /* renamed from: priceSummary$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceSummary;

    /* renamed from: priceTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceTextView;

    /* renamed from: roomLeftContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomLeftContainer;

    /* renamed from: roomLeftTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomLeftTextView;
    private UDSBadge roomOfferBadge;

    /* renamed from: roomOptionDivider$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomOptionDivider;

    /* renamed from: roomPriceDetail$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomPriceDetail;

    /* renamed from: roomTotalPriceMessageTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomTotalPriceMessageTextView;

    /* renamed from: secondaryBadge$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty secondaryBadge;

    /* renamed from: strikeThroughTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty strikeThroughTextView;

    /* renamed from: urgencyIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty urgencyIcon;

    /* renamed from: valueAddsContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty valueAddsContainer;

    @NotNull
    private final HotelRoomDetailViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelRoomDetailView(@NotNull Context context, @NotNull HotelRoomDetailViewModel viewModel) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.optionTextView = KotterKnifeKt.bindView(this, C15181R.id.option_text_view);
        this.cancellationTextView = KotterKnifeKt.bindView(this, C15181R.id.cancellation_text_view);
        this.cancellationDisclaimerIcon = KotterKnifeKt.bindView(this, C15181R.id.cancellation_disclaimer);
        this.cancellationDisclaimerContainer = KotterKnifeKt.bindView(this, C15181R.id.cancellation_label_container);
        this.cancellationTimeTextView = KotterKnifeKt.bindView(this, C15181R.id.cancellation_time_text_view);
        this.valueAddsContainer = KotterKnifeKt.bindView(this, C15181R.id.value_adds_container);
        this.earnMessageTextView = KotterKnifeKt.bindView(this, C15181R.id.earn_message_text_view);
        this.loyaltyMessageTextView = KotterKnifeKt.bindView(this, C15181R.id.loyalty_message_text_view);
        this.loyaltyMessageContainer = KotterKnifeKt.bindView(this, C15181R.id.loyalty_message_container);
        this.mandatoryFeeTextView = KotterKnifeKt.bindView(this, C15181R.id.mandatory_fee_text_view);
        this.secondaryBadge = KotterKnifeKt.bindView(this, C15181R.id.secondary_badge);
        this.payLaterPriceTextView = KotterKnifeKt.bindView(this, C15181R.id.pay_later_price_text_view);
        this.payLaterPriceDescriptorTextView = KotterKnifeKt.bindView(this, C15181R.id.pay_later_price_descriptor_text_view);
        this.payLaterRoomTotalPriceMessageTextView = KotterKnifeKt.bindView(this, C15181R.id.pay_later_room_total_price_message);
        this.strikeThroughTextView = KotterKnifeKt.bindView(this, C15181R.id.strike_through_price_text_view);
        this.priceInfoIcon = KotterKnifeKt.bindView(this, C15181R.id.price_info_icon);
        this.priceInfoIconContainer = KotterKnifeKt.bindView(this, C15181R.id.price_info_icon_container);
        this.priceTextView = KotterKnifeKt.bindView(this, C15181R.id.price_text_view);
        this.roomPriceDetail = KotterKnifeKt.bindView(this, C15181R.id.room_rate_price_detail);
        this.payLaterAmountDueTextView = KotterKnifeKt.bindView(this, C15181R.id.pay_later_amount_due_text_view);
        this.pricePerPersonPerRoomMessageTextView = KotterKnifeKt.bindView(this, C15181R.id.price_per_person_per_room_message);
        this.priceMessageContainer = KotterKnifeKt.bindView(this, C15181R.id.price_message_container);
        this.roomTotalPriceMessageTextView = KotterKnifeKt.bindView(this, C15181R.id.room_total_price_message);
        this.detailedRoomPriceTypeTextView = KotterKnifeKt.bindView(this, C15181R.id.detailed_room_price_type);
        this.hotelRoomRowButton = KotterKnifeKt.bindView(this, C15181R.id.hotel_room_row_button);
        this.roomLeftContainer = KotterKnifeKt.bindView(this, C15181R.id.room_left_container);
        this.urgencyIcon = KotterKnifeKt.bindView(this, C15181R.id.urgency_icon);
        this.roomLeftTextView = KotterKnifeKt.bindView(this, C15181R.id.room_left_text_view);
        this.confidenceMessageTextView = KotterKnifeKt.bindView(this, C15181R.id.confidence_message_text_view);
        this.dealContainerViewStub = KotterKnifeKt.bindView(this, C15181R.id.deal_container);
        this.priceSummary = KotterKnifeKt.bindView(this, C15181R.id.price_summary);
        this.roomOptionDivider = KotterKnifeKt.bindView(this, C15181R.id.room_detail_divider);
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.nonRefundableLabelClickSubject = c78332bM246056c;
        C78332b<Pair<List<String>, String>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.cancellationInfoTextClickStream = c78332bM246056c2;
        C78332b<Pair<String, String>> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.additionalinfoIconClickStream = c78332bM246056c3;
        View.inflate(context, viewModel.getLayoutResource(), this);
        getHotelRoomRowButton().showBookButton();
        getStrikeThroughTextView().setPaintFlags(getStrikeThroughTextView().getPaintFlags() | 16);
        Drawable drawable = C0149a.getDrawable(context, C10001R.drawable.urgency);
        Intrinsics.m123812g(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        drawableMutate.setColorFilter(new PorterDuffColorFilter(C0149a.getColor(context, C10001R.color.hotel_urgency_icon_color), PorterDuff.Mode.SRC_IN));
        getUrgencyIcon().setImageDrawable(drawableMutate);
        bindViewModel(viewModel);
    }

    private final void addPriceMessages(List<? extends HotelRate.LodgingMessage> messages) {
        getPriceMessageContainer().removeAllViews();
        for (HotelRate.LodgingMessage lodgingMessage : messages) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(C15181R.layout.price_message_row, (ViewGroup) getPriceMessageContainer(), false);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.eg.android.ui.components.TextView");
            TextView textView = (TextView) viewInflate;
            textView.setText(lodgingMessage.value);
            HotelUiUtil hotelUiUtil = HotelUiUtil.INSTANCE;
            LodgingMessageTheme lodgingMessageTheme = lodgingMessage.theme;
            hotelUiUtil.applyThemeToTextView(textView, lodgingMessageTheme != null ? HotelMessageThemeExtensionsKt.toBexMessageTheme(lodgingMessageTheme) : null);
            getPriceMessageContainer().addView(textView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindViewModel$lambda$0(HotelRoomDetailView hotelRoomDetailView, HotelRoomDetailViewModel hotelRoomDetailViewModel, View view) {
        hotelRoomDetailView.cancellationInfoTextClickStream.onNext(hotelRoomDetailViewModel.getCancellationPopupInfo());
    }

    private final void createValueAddTextView(HotelValueAdd valueAdd, ColorFilter filter, ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) C10637Ui.inflate(C15181R.layout.room_value_add_row, viewGroup, false);
        android.widget.TextView textView = (android.widget.TextView) linearLayout.findViewById(C15181R.id.value_add_label);
        ImageView imageView = (ImageView) linearLayout.findViewById(C15181R.id.value_add_icon);
        ImageView imageView2 = (ImageView) linearLayout.findViewById(C15181R.id.value_add_info_icon);
        Drawable drawable = C0149a.getDrawable(getContext(), valueAdd.getIconId());
        if (drawable != null) {
            drawable.setColorFilter(filter);
        }
        final String apiDescription = valueAdd.getApiDescription();
        textView.setText(apiDescription);
        imageView.setImageDrawable(drawable);
        String additionalInfo = valueAdd.getAdditionalInfo();
        if (additionalInfo != null && additionalInfo.length() != 0) {
            imageView2.setVisibility(0);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final String strStripHtml = HtmlCompat.INSTANCE.stripHtml(StrUtils.INSTANCE.removeLineBreaker(StrUtils.getFormattedContent(context, additionalInfo)));
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HotelRoomDetailView.createValueAddTextView$lambda$6(this.f52542d, apiDescription, strStripHtml, view);
                }
            });
        }
        viewGroup.addView(linearLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createValueAddTextView$lambda$6(HotelRoomDetailView hotelRoomDetailView, String str, String str2, View view) {
        hotelRoomDetailView.additionalinfoIconClickStream.onNext(new Pair<>(str, str2));
    }

    private final LinearLayout getCancellationDisclaimerContainer() {
        return (LinearLayout) this.cancellationDisclaimerContainer.getValue(this, $$delegatedProperties[3]);
    }

    private final ImageView getCancellationDisclaimerIcon() {
        return (ImageView) this.cancellationDisclaimerIcon.getValue(this, $$delegatedProperties[2]);
    }

    private final TextView getCancellationTextView() {
        return (TextView) this.cancellationTextView.getValue(this, $$delegatedProperties[1]);
    }

    private final TextView getCancellationTimeTextView() {
        return (TextView) this.cancellationTimeTextView.getValue(this, $$delegatedProperties[4]);
    }

    private final TextView getConfidenceMessageTextView() {
        return (TextView) this.confidenceMessageTextView.getValue(this, $$delegatedProperties[28]);
    }

    private final ViewStub getDealContainerViewStub() {
        return (ViewStub) this.dealContainerViewStub.getValue(this, $$delegatedProperties[29]);
    }

    private final TextView getDetailedRoomPriceTypeTextView() {
        return (TextView) this.detailedRoomPriceTypeTextView.getValue(this, $$delegatedProperties[23]);
    }

    private final TextView getEarnMessageTextView() {
        return (TextView) this.earnMessageTextView.getValue(this, $$delegatedProperties[6]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HotelRoomRateActionButton getHotelRoomRowButton() {
        return (HotelRoomRateActionButton) this.hotelRoomRowButton.getValue(this, $$delegatedProperties[24]);
    }

    private final ViewGroup getLoyaltyMessageContainer() {
        return (ViewGroup) this.loyaltyMessageContainer.getValue(this, $$delegatedProperties[8]);
    }

    private final TextView getLoyaltyMessageTextView() {
        return (TextView) this.loyaltyMessageTextView.getValue(this, $$delegatedProperties[7]);
    }

    private final TextView getMandatoryFeeTextView() {
        return (TextView) this.mandatoryFeeTextView.getValue(this, $$delegatedProperties[9]);
    }

    private final TextView getOptionTextView() {
        return (TextView) this.optionTextView.getValue(this, $$delegatedProperties[0]);
    }

    private final TextView getPayLaterAmountDueTextView() {
        return (TextView) this.payLaterAmountDueTextView.getValue(this, $$delegatedProperties[19]);
    }

    private final TextView getPayLaterPriceDescriptorTextView() {
        return (TextView) this.payLaterPriceDescriptorTextView.getValue(this, $$delegatedProperties[12]);
    }

    private final TextView getPayLaterPriceTextView() {
        return (TextView) this.payLaterPriceTextView.getValue(this, $$delegatedProperties[11]);
    }

    private final TextView getPayLaterRoomTotalPriceMessageTextView() {
        return (TextView) this.payLaterRoomTotalPriceMessageTextView.getValue(this, $$delegatedProperties[13]);
    }

    private final ImageView getPriceInfoIcon() {
        return (ImageView) this.priceInfoIcon.getValue(this, $$delegatedProperties[15]);
    }

    private final View getPriceInfoIconContainer() {
        return (View) this.priceInfoIconContainer.getValue(this, $$delegatedProperties[16]);
    }

    private final LinearLayout getPriceMessageContainer() {
        return (LinearLayout) this.priceMessageContainer.getValue(this, $$delegatedProperties[21]);
    }

    private final TextView getPricePerPersonPerRoomMessageTextView() {
        return (TextView) this.pricePerPersonPerRoomMessageTextView.getValue(this, $$delegatedProperties[20]);
    }

    private final PriceSummaryWrapper getPriceSummary() {
        return (PriceSummaryWrapper) this.priceSummary.getValue(this, $$delegatedProperties[30]);
    }

    private final TextView getPriceTextView() {
        return (TextView) this.priceTextView.getValue(this, $$delegatedProperties[17]);
    }

    private final LinearLayout getRoomLeftContainer() {
        return (LinearLayout) this.roomLeftContainer.getValue(this, $$delegatedProperties[25]);
    }

    private final TextView getRoomLeftTextView() {
        return (TextView) this.roomLeftTextView.getValue(this, $$delegatedProperties[27]);
    }

    private final View getRoomOptionDivider() {
        return (View) this.roomOptionDivider.getValue(this, $$delegatedProperties[31]);
    }

    private final UDSLink getRoomPriceDetail() {
        return (UDSLink) this.roomPriceDetail.getValue(this, $$delegatedProperties[18]);
    }

    private final TextView getRoomTotalPriceMessageTextView() {
        return (TextView) this.roomTotalPriceMessageTextView.getValue(this, $$delegatedProperties[22]);
    }

    private final BadgeWidget getSecondaryBadge() {
        return (BadgeWidget) this.secondaryBadge.getValue(this, $$delegatedProperties[10]);
    }

    private final TextView getStrikeThroughTextView() {
        return (TextView) this.strikeThroughTextView.getValue(this, $$delegatedProperties[14]);
    }

    private final ImageView getUrgencyIcon() {
        return (ImageView) this.urgencyIcon.getValue(this, $$delegatedProperties[26]);
    }

    private final LinearLayout getValueAddsContainer() {
        return (LinearLayout) this.valueAddsContainer.getValue(this, $$delegatedProperties[5]);
    }

    private final void initPriceInfoClickListener() {
        getPriceInfoIconContainer().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HotelRoomDetailView.initPriceInfoClickListener$lambda$7(this.f52547d, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initPriceInfoClickListener$lambda$7(HotelRoomDetailView hotelRoomDetailView, View view) {
        hotelRoomDetailView.viewModel.getHotelStpInfoClickedSubject().onNext(hotelRoomDetailView.viewModel.getRoomPriceInfo());
    }

    private final void resizePriceTextViews() {
        final ViewGroup viewGroup = (ViewGroup) findViewById(C15181R.id.price_container);
        getPriceTextView().post(new Runnable() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.c
            @Override // java.lang.Runnable
            public final void run() {
                HotelRoomDetailView.resizePriceTextViews$lambda$8(viewGroup, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resizePriceTextViews$lambda$8(ViewGroup viewGroup, HotelRoomDetailView hotelRoomDetailView) {
        float width = viewGroup.getWidth();
        int width2 = hotelRoomDetailView.getPriceInfoIcon().getWidth();
        new TextPaint().setTextSize(hotelRoomDetailView.getStrikeThroughTextView().getTextSize());
        if (TextViewExtensionsKt.setTextSizeToMatchWidth(C41062e.m123518e(hotelRoomDetailView.getPriceTextView()), (width - width2) - ((float) (r1.measureText(hotelRoomDetailView.getStrikeThroughTextView().getText().toString()) + (hotelRoomDetailView.getStrikeThroughTextView().getTextSize() / 2))), 0.2f)) {
            return;
        }
        hotelRoomDetailView.stackPriceTextViews();
    }

    private final void setInfoIconWidthHeight() {
        getPriceInfoIcon().setLayoutParams(new LinearLayout.LayoutParams(this.viewModel.getInfoIconWidthHeight(), this.viewModel.getInfoIconWidthHeight()));
    }

    private final void setPriceDetailsLink(HotelRoomDetailViewModel viewModel) {
        if (viewModel.shouldShowPricePresentation()) {
            getRoomPriceDetail().setTextAndVisibility(viewModel.getHotelRoomResponse().priceDetails.getPriceLinkTitle());
        }
        getRoomPriceDetail().setContentDescription(viewModel.getPriceDetailsContentDescription());
        ViewOnClickExtensionsKt.subscribeOnClick(getRoomPriceDetail(), viewModel.getHotelRoomPriceDetailClickSubject());
    }

    private final void setRoomTotalPriceMessageBottomMargin() {
        ViewGroup.LayoutParams layoutParams = getRoomTotalPriceMessageTextView().getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).bottomMargin = this.viewModel.getRoomTotalPriceMessageBottomMargin();
    }

    private final void setupPrice() {
        setupPriceSummaryViewsVisibility();
        if (this.viewModel.isPriceAvailable()) {
            if (getSecondaryBadge().getVisibility() != 8 || this.viewModel.shouldShowDealBadge()) {
                ViewExtensionsKt.setVisibility(getDealContainerViewStub(), true);
            } else {
                ViewExtensionsKt.setVisibility(getDealContainerViewStub(), false);
            }
            PriceSummaryData priceSummary = this.viewModel.getPriceSummary();
            if (priceSummary != null) {
                PriceSummaryWrapper.setContent$default(getPriceSummary(), priceSummary, 0, false, 4, null);
                return;
            }
            return;
        }
        TextViewExtensionsKt.setTextAndVisibility(getStrikeThroughTextView(), this.viewModel.getStrikeThroughString());
        ViewExtensionsKt.setVisibility(getPriceInfoIcon(), this.viewModel.canShowHotelPriceInfo());
        TextViewExtensionsKt.setTextAndVisibility(getPriceTextView(), this.viewModel.getPriceString());
        setInfoIconWidthHeight();
        addPriceMessages(this.viewModel.getPriceMessages());
        if (this.viewModel.canShowHotelPriceInfo()) {
            initPriceInfoClickListener();
        }
        resizePriceTextViews();
        setRoomTotalPriceMessageBottomMargin();
    }

    private final void setupPriceSummaryViewsVisibility() {
        String roomTotalPayLaterPriceString;
        boolean zIsPriceAvailable = this.viewModel.isPriceAvailable();
        ViewExtensionsKt.setVisibility(getPriceSummary(), zIsPriceAvailable);
        ViewExtensionsKt.setVisibility(getPriceMessageContainer(), !zIsPriceAvailable);
        ViewExtensionsKt.setVisibility(getPriceInfoIcon(), !zIsPriceAvailable);
        ViewExtensionsKt.setVisibility(getStrikeThroughTextView(), !zIsPriceAvailable);
        ViewExtensionsKt.setVisibility(getPriceTextView(), !zIsPriceAvailable);
        ViewExtensionsKt.setVisibility(getPayLaterPriceTextView(), !zIsPriceAvailable);
        boolean z14 = false;
        if (zIsPriceAvailable) {
            ViewExtensionsKt.setVisibility(getPricePerPersonPerRoomMessageTextView(), false);
        }
        ViewExtensionsKt.setVisibility(getPayLaterPriceDescriptorTextView(), !zIsPriceAvailable && this.viewModel.getShowPayLaterPerNightPerRoomText());
        TextView payLaterRoomTotalPriceMessageTextView = getPayLaterRoomTotalPriceMessageTextView();
        if (!zIsPriceAvailable && (roomTotalPayLaterPriceString = this.viewModel.getRoomTotalPayLaterPriceString()) != null && roomTotalPayLaterPriceString.length() != 0) {
            z14 = true;
        }
        ViewExtensionsKt.setVisibility(payLaterRoomTotalPriceMessageTextView, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAdditionalInfoDialog(String valueAddsDescription, String valueAddsAdditionalInfo) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        new UDSAlertDialogBuilder(context).setMessage(valueAddsAdditionalInfo, 0, valueAddsDescription.length() + 1).setPositiveButton((CharSequence) getResources().getString(C15181R.string.got_it), new DialogInterface.OnClickListener() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        }).setCancelable(true).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCancellationPoliciesDialog(Pair<? extends List<String>, String> popupInfo) throws Resources.NotFoundException {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C57927b message = new UDSAlertDialogBuilder(context).setMessage((CharSequence) CollectionsKt.m123302E0(popupInfo.m122970e(), "\n\n", null, null, 0, null, null, 62, null));
        String strM122971f = popupInfo.m122971f();
        if (strM122971f == null) {
            strM122971f = getResources().getString(C15181R.string.got_it);
            Intrinsics.checkNotNullExpressionValue(strM122971f, "getString(...)");
        }
        message.setPositiveButton((CharSequence) strM122971f, new DialogInterface.OnClickListener() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        }).setCancelable(true).show();
    }

    private final void stackPriceTextViews() {
        View viewFindViewById = findViewById(C15181R.id.price_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((LinearLayout) viewFindViewById).setOrientation(1);
    }

    public final void bindViewModel(@NotNull final HotelRoomDetailViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ViewExtensionsKt.setVisibility(getRoomOptionDivider(), viewModel.inflateOptionDivider());
        TextViewExtensionsKt.setTextAndVisibility(getOptionTextView(), viewModel.getOptionString());
        TextViewExtensionsKt.setTextAndVisibility(getCancellationTextView(), viewModel.getCancellationString());
        TextViewExtensionsKt.setTextAndVisibility(getCancellationTimeTextView(), viewModel.getCancellationTimeString());
        getCancellationTextView().setTextColor(getContext().getColor(viewModel.getFreeCancellationTextColor()));
        if (viewModel.getShowDisclaimer()) {
            getCancellationDisclaimerIcon().setVisibility(0);
            ViewExtensionsKt.setVisibility(getCancellationDisclaimerContainer(), viewModel.getShouldShowCancellationContainer());
            getCancellationDisclaimerIcon().getDrawable().setTint(getContext().getColor(viewModel.getFreeCancellationTextColor()));
            if (viewModel.getShouldShowUserFriendlyCancellation()) {
                AccessibilityUtil.appendRoleContDesc(getCancellationDisclaimerContainer(), getCancellationTextView().getText().toString(), C10001R.string.accessibility_cont_desc_role_button);
                getCancellationDisclaimerContainer().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HotelRoomDetailView.bindViewModel$lambda$0(this.f52545d, viewModel, view);
                    }
                });
            } else {
                ViewOnClickExtensionsKt.subscribeOnClick(getCancellationDisclaimerContainer(), this.nonRefundableLabelClickSubject);
            }
        } else {
            getCancellationDisclaimerIcon().setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = getHotelRoomRowButton().getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = viewModel.getBookNowButtonTopMargin();
        getDealContainerViewStub().inflate().findViewById(C15181R.id.deal_container);
        getSecondaryBadge().setViewModel(viewModel.getSecondaryBadgeViewModel());
        viewModel.setBadge();
        if (viewModel.shouldShowDealBadge()) {
            UDSBadge uDSBadge = (UDSBadge) findViewById(C15181R.id.room_offer_deal_badge);
            this.roomOfferBadge = uDSBadge;
            UDSBadge uDSBadge2 = null;
            if (uDSBadge == null) {
                Intrinsics.m123828w("roomOfferBadge");
                uDSBadge = null;
            }
            ViewExtensionsKt.setVisibility(uDSBadge, viewModel.shouldShowDealBadge());
            UDSBadge uDSBadge3 = this.roomOfferBadge;
            if (uDSBadge3 == null) {
                Intrinsics.m123828w("roomOfferBadge");
                uDSBadge3 = null;
            }
            uDSBadge3.setBackgroundResource(viewModel.getDiscountPercentageBackground());
            UDSBadge uDSBadge4 = this.roomOfferBadge;
            if (uDSBadge4 == null) {
                Intrinsics.m123828w("roomOfferBadge");
                uDSBadge4 = null;
            }
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(viewModel.getDiscountPercentageTextColor());
            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
            uDSBadge4.setTextColor(colorStateListValueOf);
            if (viewModel.getBadgeIconResource() > 0) {
                UDSBadge uDSBadge5 = this.roomOfferBadge;
                if (uDSBadge5 == null) {
                    Intrinsics.m123828w("roomOfferBadge");
                    uDSBadge5 = null;
                }
                Drawable drawable = C0149a.getDrawable(getContext(), viewModel.getBadgeIconResource());
                Intrinsics.m123812g(drawable);
                uDSBadge5.setIconDrawable(drawable);
            }
            String discountPercentageString = viewModel.getDiscountPercentageString();
            if (discountPercentageString == null || StringsKt.m130339n0(discountPercentageString)) {
                UDSBadge uDSBadge6 = this.roomOfferBadge;
                if (uDSBadge6 == null) {
                    Intrinsics.m123828w("roomOfferBadge");
                    uDSBadge6 = null;
                }
                ((TextView) uDSBadge6.findViewById(C8877R.id.udsBadgeText)).setVisibility(8);
                UDSBadge uDSBadge7 = this.roomOfferBadge;
                if (uDSBadge7 == null) {
                    Intrinsics.m123828w("roomOfferBadge");
                    uDSBadge7 = null;
                }
                ViewGroup.LayoutParams layoutParams2 = uDSBadge7.findViewById(C8877R.id.udsBadgeIcon).getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = 0;
                    UDSBadge uDSBadge8 = this.roomOfferBadge;
                    if (uDSBadge8 == null) {
                        Intrinsics.m123828w("roomOfferBadge");
                        uDSBadge8 = null;
                    }
                    uDSBadge8.requestLayout();
                }
            } else {
                UDSBadge uDSBadge9 = this.roomOfferBadge;
                if (uDSBadge9 == null) {
                    Intrinsics.m123828w("roomOfferBadge");
                    uDSBadge9 = null;
                }
                ((TextView) uDSBadge9.findViewById(C8877R.id.udsBadgeText)).setVisibility(0);
                UDSBadge uDSBadge10 = this.roomOfferBadge;
                if (uDSBadge10 == null) {
                    Intrinsics.m123828w("roomOfferBadge");
                    uDSBadge10 = null;
                }
                uDSBadge10.setText(String.valueOf(viewModel.getDiscountPercentageString()));
            }
            UDSBadge uDSBadge11 = this.roomOfferBadge;
            if (uDSBadge11 == null) {
                Intrinsics.m123828w("roomOfferBadge");
            } else {
                uDSBadge2 = uDSBadge11;
            }
            ViewExtensionsKt.setVisibility(uDSBadge2, viewModel.shouldShowDealBadge());
        }
        List<HotelValueAdd> valueAdds = viewModel.getValueAdds();
        if (valueAdds.size() >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(C0149a.getColor(getContext(), C15181R.color.hotelsv2_amenity_icon_color), PorterDuff.Mode.SRC_ATOP);
            getValueAddsContainer().setVisibility(0);
            Iterator<T> it = valueAdds.iterator();
            while (it.hasNext()) {
                createValueAddTextView((HotelValueAdd) it.next(), porterDuffColorFilter, getValueAddsContainer());
            }
        } else {
            getValueAddsContainer().setVisibility(8);
        }
        TextViewExtensionsKt.setTextAndVisibility(getEarnMessageTextView(), viewModel.getEarnMessageString());
        TextViewExtensionsKt.setTextAndVisibility(getLoyaltyMessageTextView(), viewModel.getLoyaltyMessagingString());
        getLoyaltyMessageContainer().setVisibility(viewModel.getShowLoyaltyMessage() ? 0 : 8);
        TextViewExtensionsKt.setTextAndVisibility(getMandatoryFeeTextView(), viewModel.getMandatoryFeeString());
        TextViewExtensionsKt.setTextAndVisibility(getPayLaterPriceTextView(), viewModel.getPayLaterPriceString());
        getPayLaterRoomTotalPriceMessageTextView().setText(viewModel.getRoomTotalPriceMessage());
        TextViewExtensionsKt.setTextAndVisibility(getPayLaterAmountDueTextView(), viewModel.getPayLaterAmountString());
        ViewExtensionsKt.setVisibility(getDetailedRoomPriceTypeTextView(), viewModel.getShowDetailedRoomPriceType());
        setPriceDetailsLink(viewModel);
        getPriceTextView().setContentDescription(viewModel.getRoomPriceContentDescription());
        TextViewExtensionsKt.setTextAndVisibility(getPricePerPersonPerRoomMessageTextView(), viewModel.getPricePerPersonPerRoomString());
        if (!viewModel.shouldShowRoomPriceString() || viewModel.isPriceAvailable()) {
            ViewExtensionsKt.setVisibility(getRoomTotalPriceMessageTextView(), false);
        } else {
            ViewExtensionsKt.setVisibility(getRoomTotalPriceMessageTextView(), true);
            getRoomTotalPriceMessageTextView().setText(viewModel.getRoomTotalPriceMessage());
        }
        TextViewExtensionsKt.setTextAndVisibility(getConfidenceMessageTextView(), viewModel.getConfidenceMessageString());
        getHotelRoomRowButton().getBookButtonClickedSubject().subscribe(viewModel.getHotelRoomRowClickedSubject());
        setupPrice();
        getHotelRoomRowButton().setBookButtonText(viewModel.getHotelRoomRowButtonString());
        getHotelRoomRowButton().getBookButton().setContentDescription(viewModel.getBookButtonContentDescriptionString());
        viewModel.getRoomSoldOut().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.HotelRoomDetailView.bindViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    HotelRoomDetailView.this.getHotelRoomRowButton().showSoldOutButton();
                } else {
                    HotelRoomDetailView.this.getHotelRoomRowButton().hideSoldOutButton();
                }
            }
        });
        this.nonRefundableLabelClickSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.HotelRoomDetailView.bindViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelRoomDetailView.this.showNonRefundableDialog();
            }
        });
        this.cancellationInfoTextClickStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.HotelRoomDetailView.bindViewModel.5
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<? extends List<String>, String> pair) throws Resources.NotFoundException {
                HotelRoomDetailView hotelRoomDetailView = HotelRoomDetailView.this;
                Intrinsics.m123812g(pair);
                hotelRoomDetailView.showCancellationPoliciesDialog(pair);
            }
        });
        this.additionalinfoIconClickStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.HotelRoomDetailView.bindViewModel.6
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<String, String> pair) {
                HotelRoomDetailView.this.showAdditionalInfoDialog(pair.m122970e(), pair.m122971f());
            }
        });
        LinearLayout roomLeftContainer = getRoomLeftContainer();
        String roomLeftString = viewModel.getRoomLeftString();
        ViewExtensionsKt.setInverseVisibility(roomLeftContainer, roomLeftString == null || StringsKt.m130339n0(roomLeftString));
        TextViewExtensionsKt.setTextAndVisibility(getRoomLeftTextView(), viewModel.getRoomLeftString());
    }

    @NotNull
    public final C78332b<Pair<String, String>> getAdditionalinfoIconClickStream() {
        return this.additionalinfoIconClickStream;
    }

    @NotNull
    public final C78332b<Pair<List<String>, String>> getCancellationInfoTextClickStream() {
        return this.cancellationInfoTextClickStream;
    }

    @NotNull
    public final C78332b<Unit> getNonRefundableLabelClickSubject() {
        return this.nonRefundableLabelClickSubject;
    }

    @NotNull
    public final HotelRoomDetailViewModel getViewModel() {
        return this.viewModel;
    }

    public final void showNonRefundableDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        new UDSAlertDialogBuilder(context).setMessage((CharSequence) getResources().getString(C15181R.string.non_refundable_dislaimer_dialog_main_text)).setPositiveButton((CharSequence) getResources().getString(C15181R.string.got_it), new DialogInterface.OnClickListener() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        }).setCancelable(true).show();
    }
}

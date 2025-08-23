package com.egcomponents.stepIndicator.price;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.egcomponents.C9494R;
import com.egcomponents.badge.BadgeWidget;
import com.egcomponents.stepIndicator.price.StepIndicatorPriceItem;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import e30.AndroidMultiItemStepIndicatorQuery;
import java.util.List;
import kotlin.C7550o;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p43.PriceLockUp;
import x23.BadgeInfo;
import x23.IconInfo;

/* compiled from: StepIndicatorPriceItem.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001b\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\"R\u001b\u0010'\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Lcom/egcomponents/stepIndicator/price/StepIndicatorPriceItem;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "priceInfoMsg", "", "k", "(Ljava/lang/String;)V", "Lp43/a;", "priceLockUp", "", "badgeIconId", "i", "(Lp43/a;Ljava/lang/Integer;)V", "Landroid/widget/TextView;", "d", "Lkotlin/Lazy;", "getPriceStrikeThrough", "()Landroid/widget/TextView;", "priceStrikeThrough", "e", "getPrice", AppsFlyerConstants.PRICE, PhoneLaunchActivity.TAG, "getPriceSubtext", "priceSubtext", "Landroid/widget/ImageView;", "g", "getPriceStrikeThroughIcon", "()Landroid/widget/ImageView;", "priceStrikeThroughIcon", "h", "getPriceStrikeThroughContainer", "()Landroid/widget/LinearLayout;", "priceStrikeThroughContainer", "Lcom/egcomponents/badge/BadgeWidget;", "getPriceSecondaryBadge", "()Lcom/egcomponents/badge/BadgeWidget;", "priceSecondaryBadge", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class StepIndicatorPriceItem extends LinearLayout {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy priceStrikeThrough;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy price;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy priceSubtext;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy priceStrikeThroughIcon;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy priceStrikeThroughContainer;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy priceSecondaryBadge;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepIndicatorPriceItem(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.priceStrikeThrough = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: q43.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepIndicatorPriceItem.m37166p(this.f246288d);
            }
        });
        this.price = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: q43.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepIndicatorPriceItem.m37168r(this.f246289d);
            }
        });
        this.priceSubtext = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: q43.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepIndicatorPriceItem.m37167q(this.f246290d);
            }
        });
        this.priceStrikeThroughIcon = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: q43.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepIndicatorPriceItem.m37165o(this.f246291d);
            }
        });
        this.priceStrikeThroughContainer = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: q43.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepIndicatorPriceItem.m37164n(this.f246292d);
            }
        });
        this.priceSecondaryBadge = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: q43.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepIndicatorPriceItem.m37163m(this.f246293d);
            }
        });
        View.inflate(context, C9494R.layout.step_indicator_price_content, this);
    }

    private final TextView getPrice() {
        Object value = this.price.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final BadgeWidget getPriceSecondaryBadge() {
        Object value = this.priceSecondaryBadge.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BadgeWidget) value;
    }

    private final TextView getPriceStrikeThrough() {
        Object value = this.priceStrikeThrough.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final LinearLayout getPriceStrikeThroughContainer() {
        Object value = this.priceStrikeThroughContainer.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final ImageView getPriceStrikeThroughIcon() {
        Object value = this.priceStrikeThroughIcon.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final TextView getPriceSubtext() {
        Object value = this.priceSubtext.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* renamed from: j */
    public static final void m37161j(PriceLockUp priceLockUp, StepIndicatorPriceItem stepIndicatorPriceItem, View view) {
        String strikeThroughDialogText = priceLockUp.getStrikeThroughDialogText();
        if (strikeThroughDialogText != null) {
            stepIndicatorPriceItem.m37170k(strikeThroughDialogText);
        }
    }

    /* renamed from: l */
    public static final void m37162l(DialogInterface dialogInterface, int i14) {
        dialogInterface.dismiss();
    }

    /* renamed from: m */
    public static final BadgeWidget m37163m(StepIndicatorPriceItem stepIndicatorPriceItem) {
        return (BadgeWidget) stepIndicatorPriceItem.findViewById(C9494R.id.primary_badge);
    }

    /* renamed from: n */
    public static final LinearLayout m37164n(StepIndicatorPriceItem stepIndicatorPriceItem) {
        return (LinearLayout) stepIndicatorPriceItem.findViewById(C9494R.id.strike_through_container);
    }

    /* renamed from: o */
    public static final ImageView m37165o(StepIndicatorPriceItem stepIndicatorPriceItem) {
        return (ImageView) stepIndicatorPriceItem.findViewById(C9494R.id.strike_through_icon);
    }

    /* renamed from: p */
    public static final TextView m37166p(StepIndicatorPriceItem stepIndicatorPriceItem) {
        return (TextView) stepIndicatorPriceItem.findViewById(C9494R.id.lockup_price_strike_through);
    }

    /* renamed from: q */
    public static final TextView m37167q(StepIndicatorPriceItem stepIndicatorPriceItem) {
        return (TextView) stepIndicatorPriceItem.findViewById(C9494R.id.lockup_price_subtext);
    }

    /* renamed from: r */
    public static final TextView m37168r(StepIndicatorPriceItem stepIndicatorPriceItem) {
        return (TextView) stepIndicatorPriceItem.findViewById(C9494R.id.lockup_price);
    }

    /* renamed from: i */
    public final void m37169i(@NotNull final PriceLockUp priceLockUp, Integer badgeIconId) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(priceLockUp, "priceLockUp");
        getPrice().setText(priceLockUp.getLockupPrice());
        BadgeInfo badgeInfo = null;
        IconInfo iconInfo = (badgeIconId == null || badgeIconId.intValue() == 0) ? null : new IconInfo(badgeIconId, null, 2, null);
        AndroidMultiItemStepIndicatorQuery.Badge1 badge = priceLockUp.getBadge();
        if (badge != null) {
            BadgeWidget priceSecondaryBadge = getPriceSecondaryBadge();
            String text = badge.getText();
            if (text != null) {
                getPriceSecondaryBadge().setVisibility(0);
                badgeInfo = new BadgeInfo(C7550o.m31535d(badge.getTheme()), null, iconInfo, text, badge.getAccessibility(), 2, null);
            }
            priceSecondaryBadge.m37127i(badgeInfo);
        }
        String strikeThroughPrice = priceLockUp.getStrikeThroughPrice();
        if (strikeThroughPrice == null || strikeThroughPrice.length() == 0) {
            getPriceStrikeThrough().setVisibility(8);
            getPriceStrikeThroughIcon().setVisibility(8);
        } else {
            getPriceStrikeThrough().setText(priceLockUp.getStrikeThroughPrice());
            getPriceStrikeThrough().setVisibility(0);
            getPriceStrikeThroughIcon().setVisibility(0);
            getPriceStrikeThroughContainer().setOnClickListener(new View.OnClickListener() { // from class: q43.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StepIndicatorPriceItem.m37161j(priceLockUp, this, view);
                }
            });
        }
        List<String> listM186016e = priceLockUp.m186016e();
        if (listM186016e == null || listM186016e.isEmpty()) {
            getPriceSubtext().setVisibility(8);
        } else {
            getPriceSubtext().setText(CollectionsKt.m123302E0(priceLockUp.m186016e(), "\n", null, null, 0, null, null, 62, null));
            getPriceSubtext().setVisibility(0);
        }
    }

    /* renamed from: k */
    public final void m37170k(@NotNull String priceInfoMsg) {
        Intrinsics.checkNotNullParameter(priceInfoMsg, "priceInfoMsg");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setMessage((CharSequence) priceInfoMsg);
        uDSAlertDialogBuilder.setCancelable(true);
        uDSAlertDialogBuilder.setNegativeButton(C9671R.string.button_text_ok, new DialogInterface.OnClickListener() { // from class: q43.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                StepIndicatorPriceItem.m37162l(dialogInterface, i14);
            }
        });
        uDSAlertDialogBuilder.create().show();
    }
}

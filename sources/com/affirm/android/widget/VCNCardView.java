package com.affirm.android.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.affirm.android.C8555R;
import com.affirm.android.CardBrand;
import com.affirm.android.model.CardDetails;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: VCNCardView.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 '2\u00020\u0001:\u0001'B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\fH\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014J\u0018\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001aH\u0002J\u0018\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006("}, m122960d2 = {"Lcom/affirm/android/widget/VCNCardView;", "Lcom/affirm/android/widget/FixedAspectRatioFrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "oldElevation", "", "scaled", "", "<set-?>", "Lcom/affirm/android/model/CardDetails;", "vcn", "getVcn", "()Lcom/affirm/android/model/CardDetails;", "setVcn", "(Lcom/affirm/android/model/CardDetails;)V", "vcn$delegate", "Lkotlin/properties/ReadWriteProperty;", "afterSetVcn", "", "card", "createFlipInAnimator", "Landroid/animation/Animator;", "view", "Landroid/view/View;", "createFlipOutAnimator", "onMeasure", "widthMeasureSpec", "", "heightMeasureSpec", "setUpFlipAnimation", "visaFrontView", "visaBackView", "updateChildLayoutParams", "viewGroup", "Landroid/view/ViewGroup;", "scale", "Companion", "affirm_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class VCNCardView extends FixedAspectRatioFrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(VCNCardView.class, "vcn", "getVcn()Lcom/affirm/android/model/CardDetails;", 0))};
    public static final long FLIP_ANIM_DURATION = 1000;
    private float oldElevation;
    private boolean scaled;

    /* renamed from: vcn$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty vcn;

    /* compiled from: VCNCardView.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CardBrand.values().length];
            iArr[CardBrand.Visa.ordinal()] = 1;
            iArr[CardBrand.MasterCard.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VCNCardView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Delegates delegates = Delegates.f160366a;
        final Object obj = null;
        this.vcn = new ObservableProperty<CardDetails>(obj) { // from class: com.affirm.android.widget.VCNCardView$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            public void afterChange(@NotNull KProperty<?> property, CardDetails oldValue, CardDetails newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                CardDetails cardDetails = newValue;
                if (cardDetails == null) {
                    return;
                }
                this.afterSetVcn(cardDetails);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void afterSetVcn(CardDetails card) {
        String strNumber = card.number();
        if (strNumber == null) {
            return;
        }
        CardBrand cardBrandFromCardNumber$affirm_release = CardBrand.INSTANCE.fromCardNumber$affirm_release(strNumber);
        int i14 = cardBrandFromCardNumber$affirm_release == null ? -1 : WhenMappings.$EnumSwitchMapping$0[cardBrandFromCardNumber$affirm_release.ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                return;
            }
            ((CardView) findViewById(C8555R.id.cardViewInVCNCardView)).setBackground(C0149a.getDrawable(getContext(), C8555R.drawable.affirm_vcn_bg_card));
            ((CardView) findViewById(C8555R.id.cardViewInVCNCardView)).addView(View.inflate(getContext(), C8555R.layout.vcn_card_mastercard, null), 0);
            ((TextView) findViewById(C8555R.id.vcnDisplayCardNumberMastercard)).setText(new Regex(".{4}(?!$)").replace(strNumber, "$0 "));
            ((TextView) findViewById(C8555R.id.vcnDisplayCardCvvMastercard)).setText(card.cvv());
            ((TextView) findViewById(C8555R.id.vcnDisplayCardExpirationMastercard)).setText(card.expiration());
            return;
        }
        View visaFrontView = View.inflate(getContext(), C8555R.layout.vcn_card_visa, null);
        View visaBackView = View.inflate(getContext(), C8555R.layout.vcn_card_visa_back, null);
        ((CardView) findViewById(C8555R.id.cardViewInVCNCardView)).addView(visaBackView, 0);
        ((CardView) findViewById(C8555R.id.cardViewInVCNCardView)).addView(visaFrontView, 1);
        ((TextView) visaFrontView.findViewById(C8555R.id.vcnDisplayCardCvvVisa)).setText(card.cvv());
        String strExpiration = card.expiration();
        if (strExpiration != null) {
            TextView textView = (TextView) visaFrontView.findViewById(C8555R.id.vcnDisplayCardExpirationVisa);
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String strSubstring = strExpiration.substring(0, 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String strSubstring2 = strExpiration.substring(2, strExpiration.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String str = String.format("%s/%s", Arrays.copyOf(new Object[]{strSubstring, strSubstring2}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            textView.setText(str);
        }
        ((TextView) visaFrontView.findViewById(C8555R.id.vcnDisplayCardNumberVisa)).setText(new Regex(".{4}(?!$)").replace(strNumber, "$0 "));
        ((TextView) visaBackView.findViewById(C8555R.id.authorizedCardholderVisaBack)).setText(getContext().getString(C8555R.string.authorized_cardholder, card.cardholderName()));
        Intrinsics.checkNotNullExpressionValue(visaFrontView, "visaFrontView");
        Intrinsics.checkNotNullExpressionValue(visaBackView, "visaBackView");
        setUpFlipAnimation(visaFrontView, visaBackView);
    }

    private final Animator createFlipInAnimator(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        animatorSet.play(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 1.0f, 0.0f).setDuration(0L));
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ROTATION_Y, -180.0f, 0.0f).setDuration(1000L);
        duration.setRepeatMode(2);
        animatorSet.play(duration);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, 1.0f).setDuration(1L);
        duration2.setStartDelay(500L);
        animatorSet.play(duration2);
        return animatorSet;
    }

    private final Animator createFlipOutAnimator(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ROTATION_Y, 0.0f, 180.0f).setDuration(1000L));
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f).setDuration(0L);
        duration.setStartDelay(500L);
        animatorSet.play(duration);
        return animatorSet;
    }

    private final void setUpFlipAnimation(View visaFrontView, View visaBackView) {
        float f14 = getResources().getDisplayMetrics().density * 100000;
        visaFrontView.setCameraDistance(f14);
        visaBackView.setCameraDistance(f14);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: com.affirm.android.widget.VCNCardView$setUpFlipAnimation$clearShadowOnStartListener$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                VCNCardView vCNCardView = this.this$0;
                vCNCardView.oldElevation = ((CardView) vCNCardView.findViewById(C8555R.id.cardViewInVCNCardView)).getCardElevation();
                ((CardView) this.this$0.findViewById(C8555R.id.cardViewInVCNCardView)).setCardElevation(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        };
        Animator.AnimatorListener animatorListener2 = new Animator.AnimatorListener() { // from class: com.affirm.android.widget.VCNCardView$setUpFlipAnimation$returnShadowOnEndListener$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                ((CardView) this.this$0.findViewById(C8555R.id.cardViewInVCNCardView)).setCardElevation(this.this$0.oldElevation);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
            }
        };
        final Animator animatorCreateFlipInAnimator = createFlipInAnimator(visaFrontView);
        animatorCreateFlipInAnimator.addListener(animatorListener2);
        final Animator animatorCreateFlipInAnimator2 = createFlipInAnimator(visaBackView);
        animatorCreateFlipInAnimator2.addListener(animatorListener2);
        final Animator animatorCreateFlipOutAnimator = createFlipOutAnimator(visaFrontView);
        animatorCreateFlipOutAnimator.addListener(animatorListener);
        final Animator animatorCreateFlipOutAnimator2 = createFlipOutAnimator(visaBackView);
        animatorCreateFlipOutAnimator2.addListener(animatorListener);
        ((ImageView) visaFrontView.findViewById(C8555R.id.informationButton)).setOnClickListener(new View.OnClickListener() { // from class: com.affirm.android.widget.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VCNCardView.m279808setUpFlipAnimation$lambda3(animatorCreateFlipOutAnimator, animatorCreateFlipInAnimator2, view);
            }
        });
        ((ImageView) visaBackView.findViewById(C8555R.id.backButton)).setOnClickListener(new View.OnClickListener() { // from class: com.affirm.android.widget.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VCNCardView.m279809setUpFlipAnimation$lambda4(animatorCreateFlipOutAnimator2, animatorCreateFlipInAnimator, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setUpFlipAnimation$lambda-3, reason: not valid java name */
    public static final void m279808setUpFlipAnimation$lambda3(Animator outAnimatorFront, Animator inAnimatorBack, View view) {
        Intrinsics.checkNotNullParameter(outAnimatorFront, "$outAnimatorFront");
        Intrinsics.checkNotNullParameter(inAnimatorBack, "$inAnimatorBack");
        outAnimatorFront.start();
        inAnimatorBack.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setUpFlipAnimation$lambda-4, reason: not valid java name */
    public static final void m279809setUpFlipAnimation$lambda4(Animator outAnimatorBack, Animator inAnimatorFront, View view) {
        Intrinsics.checkNotNullParameter(outAnimatorBack, "$outAnimatorBack");
        Intrinsics.checkNotNullParameter(inAnimatorFront, "$inAnimatorFront");
        outAnimatorBack.start();
        inAnimatorFront.start();
    }

    private final void updateChildLayoutParams(ViewGroup viewGroup, float scale) {
        int childCount = viewGroup.getChildCount();
        if (childCount <= 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            int i15 = i14 + 1;
            View child = viewGroup.getChildAt(i14);
            if (child instanceof TextView) {
                TextView textView = (TextView) child;
                textView.setTextSize(0, textView.getTextSize() * scale);
            } else if (child instanceof CardView) {
                Intrinsics.checkNotNullExpressionValue(child, "child");
                CardView cardView = (CardView) child;
                cardView.setRadius(cardView.getRadius() * scale);
                updateChildLayoutParams((ViewGroup) child, scale);
            } else if (child instanceof ViewGroup) {
                Intrinsics.checkNotNullExpressionValue(child, "child");
                updateChildLayoutParams((ViewGroup) child, scale);
            }
            child.setPadding((int) (child.getPaddingLeft() * scale), (int) (child.getPaddingTop() * scale), (int) (child.getPaddingRight() * scale), (int) (child.getPaddingBottom() * scale));
            updateLayoutParams(child.getLayoutParams(), scale);
            if (i15 >= childCount) {
                return;
            } else {
                i14 = i15;
            }
        }
    }

    public final CardDetails getVcn() {
        return (CardDetails) this.vcn.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.affirm.android.widget.FixedAspectRatioFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (!this.scaled) {
            this.scaled = true;
            updateChildLayoutParams(this, View.MeasureSpec.getSize(widthMeasureSpec) / (getResources().getDisplayMetrics().density * getAspectRatioWidth()));
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public final void setVcn(CardDetails cardDetails) {
        this.vcn.setValue(this, $$delegatedProperties[0], cardDetails);
    }

    @Override // com.affirm.android.widget.FixedAspectRatioFrameLayout
    public void _$_clearFindViewByIdCache() {
    }
}

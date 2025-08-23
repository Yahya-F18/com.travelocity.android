package com.expedia.flights.results.loyaltymessage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.flights.C14424R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyEarnMessageWidget.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u0016\u001a\u00020\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/results/loyaltymessage/LoyaltyEarnMessageWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "spannableTextView", "Lcom/eg/android/ui/components/TextView;", "getSpannableTextView", "()Lcom/eg/android/ui/components/TextView;", "spannableTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "bind", "", PillElement.JSON_PROPERTY_LABEL, "", "subLabel", "markName", "getSpannableImageTextView", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LoyaltyEarnMessageWidget extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LoyaltyEarnMessageWidget.class, "spannableTextView", "getSpannableTextView()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;
    private final AttributeSet attrs;

    /* renamed from: spannableTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty spannableTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoyaltyEarnMessageWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.spannableTextView = KotterKnifeKt.bindView(this, C14424R.id.spannableText);
        View.inflate(getContext(), C14424R.layout.loyalty_earn_message, this);
    }

    private final TextView getSpannableTextView() {
        return (TextView) this.spannableTextView.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
            if (r9 == 0) goto L47
            com.expedia.bookings.androidcommon.utils.NamedDrawableFinder r2 = new com.expedia.bookings.androidcommon.utils.NamedDrawableFinder
            android.content.Context r3 = r6.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            r2.<init>(r3)
            java.lang.Integer r9 = r2.getMarkDrawableIdFromName(r9)
            if (r9 == 0) goto L1d
            int r9 = r9.intValue()
            goto L1e
        L1d:
            r9 = r1
        L1e:
            android.content.Context r2 = r6.getContext()
            android.graphics.drawable.Drawable r9 = p005a3.C0149a.getDrawable(r2, r9)
            if (r9 == 0) goto L2d
            android.graphics.drawable.Drawable r9 = r9.mutate()
            goto L2e
        L2d:
            r9 = r0
        L2e:
            if (r9 == 0) goto L47
            android.content.Context r2 = r6.getContext()
            android.content.res.Resources r2 = r2.getResources()
            int r3 = com.expediagroup.egds.tokens.C18515R.dimen.sizing__4x
            int r2 = r2.getDimensionPixelSize(r3)
            r9.setBounds(r1, r1, r2, r2)
            android.text.style.ImageSpan r2 = new android.text.style.ImageSpan
            r2.<init>(r9)
            goto L48
        L47:
            r2 = r0
        L48:
            if (r2 == 0) goto L8d
            if (r8 != 0) goto L65
            android.text.SpannableString r8 = new android.text.SpannableString
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "   "
            r9.append(r0)
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            r8.<init>(r7)
            r7 = 1
            r9 = r1
            goto L89
        L65:
            android.text.SpannableString r9 = new android.text.SpannableString
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r3 = "     "
            r0.append(r3)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r9.<init>(r7)
            int r7 = r8.length()
            int r8 = r7 + 2
            int r7 = r7 + 3
            r5 = r9
            r9 = r8
            r8 = r5
        L89:
            r8.setSpan(r2, r9, r7, r1)
            goto Lbb
        L8d:
            if (r8 != 0) goto L9a
            if (r7 == 0) goto Lb6
            java.lang.CharSequence r7 = kotlin.text.StringsKt.m130352t1(r7)
            java.lang.String r0 = r7.toString()
            goto Lb6
        L9a:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r8)
            java.lang.String r8 = " "
            r9.append(r8)
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            java.lang.CharSequence r7 = kotlin.text.StringsKt.m130352t1(r7)
            java.lang.String r0 = r7.toString()
        Lb6:
            android.text.SpannableString r8 = new android.text.SpannableString
            r8.<init>(r0)
        Lbb:
            com.eg.android.ui.components.TextView r7 = r6.getSpannableTextView()
            r7.setText(r8)
            com.eg.android.ui.components.TextView r6 = r6.getSpannableTextView()
            r6.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.loyaltymessage.LoyaltyEarnMessageWidget.bind(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @NotNull
    public final TextView getSpannableImageTextView() {
        return getSpannableTextView();
    }
}

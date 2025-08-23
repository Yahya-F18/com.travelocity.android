package com.expedia.bookings.widget.shared;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import vt3.C78332b;

/* compiled from: TravelerCountSelector.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000fR%\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\r0\r0\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R%\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\r0\r0\u00118\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001b\u0010\u001e\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010!\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR\u001b\u0010&\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010%R\u0017\u0010*\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010.\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/widget/shared/TravelerCountSelector;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "enabled", "", "getColorFilter", "(Z)I", "", "enablePlus", "(Z)V", "enableMinus", "Lvt3/b;", "kotlin.jvm.PlatformType", "minusClickedSubject", "Lvt3/b;", "getMinusClickedSubject", "()Lvt3/b;", "plusClickedSubject", "getPlusClickedSubject", "Lcom/eg/android/ui/components/TextView;", "travelerText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getTravelerText", "()Lcom/eg/android/ui/components/TextView;", "travelerText", "travelerAgeLabel$delegate", "getTravelerAgeLabel", "travelerAgeLabel", "Landroid/widget/ImageButton;", "travelerPlus$delegate", "getTravelerPlus", "()Landroid/widget/ImageButton;", "travelerPlus", "travelerMinus$delegate", "getTravelerMinus", "travelerMinus", "enabledColor", "I", "getEnabledColor", "()I", "disabledColor", "getDisabledColor", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelerCountSelector extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(TravelerCountSelector.class, "travelerText", "getTravelerText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TravelerCountSelector.class, "travelerAgeLabel", "getTravelerAgeLabel()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TravelerCountSelector.class, "travelerPlus", "getTravelerPlus()Landroid/widget/ImageButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(TravelerCountSelector.class, "travelerMinus", "getTravelerMinus()Landroid/widget/ImageButton;", 0))};
    public static final int $stable = 8;
    private final int disabledColor;
    private final int enabledColor;

    @NotNull
    private final C78332b<Unit> minusClickedSubject;

    @NotNull
    private final C78332b<Unit> plusClickedSubject;

    /* renamed from: travelerAgeLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty travelerAgeLabel;

    /* renamed from: travelerMinus$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty travelerMinus;

    /* renamed from: travelerPlus$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty travelerPlus;

    /* renamed from: travelerText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty travelerText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TravelerCountSelector(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.minusClickedSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.plusClickedSubject = c78332bM246056c2;
        this.travelerText = KotterKnifeKt.bindView(this, C9869R.id.traveler_type);
        this.travelerAgeLabel = KotterKnifeKt.bindView(this, C9869R.id.traveler_age_label);
        this.travelerPlus = KotterKnifeKt.bindView(this, C9869R.id.traveler_plus);
        this.travelerMinus = KotterKnifeKt.bindView(this, C9869R.id.traveler_minus);
        this.enabledColor = C0149a.getColor(context, C9869R.color.hotel_guest_selector_enabled_color);
        this.disabledColor = C0149a.getColor(context, C9869R.color.hotel_guest_selector_disabled_color);
        View.inflate(context, C9869R.layout.traveler_count_selector, this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C9869R.styleable.TravelerCountSelector, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                getTravelerMinus().setContentDescription(typedArrayObtainStyledAttributes.getString(C9869R.styleable.TravelerCountSelector_traveler_minus));
                getTravelerPlus().setContentDescription(typedArrayObtainStyledAttributes.getString(C9869R.styleable.TravelerCountSelector_traveler_plus));
                getTravelerAgeLabel().setText(typedArrayObtainStyledAttributes.getString(C9869R.styleable.TravelerCountSelector_traveler_age_label));
                getTravelerAgeLabel().setContentDescription(typedArrayObtainStyledAttributes.getString(C9869R.styleable.TravelerCountSelector_traveler_age_label_desc));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        ViewOnClickExtensionsKt.subscribeOnClick(getTravelerPlus(), c78332bM246056c2);
        ViewOnClickExtensionsKt.subscribeOnClick(getTravelerMinus(), c78332bM246056c);
    }

    private final int getColorFilter(boolean enabled) {
        return enabled ? this.enabledColor : this.disabledColor;
    }

    public final void enableMinus(boolean enabled) {
        getTravelerMinus().setEnabled(enabled);
        getTravelerMinus().setColorFilter(getColorFilter(enabled), PorterDuff.Mode.SRC_IN);
    }

    public final void enablePlus(boolean enabled) {
        getTravelerPlus().setEnabled(enabled);
        getTravelerPlus().setColorFilter(getColorFilter(enabled), PorterDuff.Mode.SRC_IN);
    }

    public final int getDisabledColor() {
        return this.disabledColor;
    }

    public final int getEnabledColor() {
        return this.enabledColor;
    }

    @NotNull
    public final C78332b<Unit> getMinusClickedSubject() {
        return this.minusClickedSubject;
    }

    @NotNull
    public final C78332b<Unit> getPlusClickedSubject() {
        return this.plusClickedSubject;
    }

    @NotNull
    public final TextView getTravelerAgeLabel() {
        return (TextView) this.travelerAgeLabel.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final ImageButton getTravelerMinus() {
        return (ImageButton) this.travelerMinus.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final ImageButton getTravelerPlus() {
        return (ImageButton) this.travelerPlus.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getTravelerText() {
        return (TextView) this.travelerText.getValue(this, $$delegatedProperties[0]);
    }
}

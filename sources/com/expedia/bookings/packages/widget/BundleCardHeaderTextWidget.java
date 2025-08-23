package com.expedia.bookings.packages.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: BundleCardHeaderTextWidget.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/packages/widget/BundleCardHeaderTextWidget;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "stepText", "Lcom/eg/android/ui/components/TextView;", "getStepText", "()Lcom/eg/android/ui/components/TextView;", "stepText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "changeButton", "Lcom/expedia/android/design/component/UDSButton;", "getChangeButton", "()Lcom/expedia/android/design/component/UDSButton;", "changeButton$delegate", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BundleCardHeaderTextWidget extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(BundleCardHeaderTextWidget.class, "stepText", "getStepText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(BundleCardHeaderTextWidget.class, "changeButton", "getChangeButton()Lcom/expedia/android/design/component/UDSButton;", 0))};
    public static final int $stable = 8;

    /* renamed from: changeButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty changeButton;

    /* renamed from: stepText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty stepText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleCardHeaderTextWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.stepText = KotterKnifeKt.bindView(this, C9869R.id.step_text);
        this.changeButton = KotterKnifeKt.bindView(this, C9869R.id.change_button);
        View.inflate(getContext(), C9869R.layout.bundle_card_header_text_widget, this);
    }

    @NotNull
    public final UDSButton getChangeButton() {
        return (UDSButton) this.changeButton.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getStepText() {
        return (TextView) this.stepText.getValue(this, $$delegatedProperties[0]);
    }
}

package com.expedia.android.design.component.typography;

import android.content.Context;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.data.UDSTypographyAttrs;
import com.expedia.bookings.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSTypographyView.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/android/design/component/typography/UDSTypographyView;", "Lcom/eg/android/ui/components/TextView;", "context", "Landroid/content/Context;", C20314k.a.f69536h, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", "setViewModel", "(Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UDSTypographyView extends TextView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(UDSTypographyView.class, "viewModel", "getViewModel()Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", 0))};

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSTypographyView(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewModel = new NotNullObservableProperty<UDSTypographyViewModel>() { // from class: com.expedia.android.design.component.typography.UDSTypographyView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.bookings.util.NotNullObservableProperty
            public void afterChange(UDSTypographyViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                UDSTypographyViewModel uDSTypographyViewModel = newValue;
                UDSTypographyAttrs typographyAttributes = uDSTypographyViewModel.getTypographyAttributes();
                Integer paddingTop = typographyAttributes.getPaddingTop();
                if (paddingTop != null) {
                    int iIntValue = paddingTop.intValue();
                    UDSTypographyView uDSTypographyView = this.this$0;
                    uDSTypographyView.setPadding(0, (int) uDSTypographyView.getResources().getDimension(iIntValue), 0, 0);
                }
                this.this$0.setTextAppearance(typographyAttributes.getStyle());
                UDSTypographyView uDSTypographyView2 = this.this$0;
                uDSTypographyView2.setTextColor(uDSTypographyView2.getResources().getColor(typographyAttributes.getColor(), context.getTheme()));
                this.this$0.setMovementMethod(LinkMovementMethod.getInstance());
                this.this$0.setAutoLinkMask(1);
                CharSequence text = typographyAttributes.getText();
                if (text != null) {
                    this.this$0.setText(text);
                }
                CharSequence contentDescription = typographyAttributes.getContentDescription();
                if (contentDescription != null) {
                    this.this$0.setContentDescription(contentDescription);
                }
                Integer maxLines = typographyAttributes.getMaxLines();
                if (maxLines != null) {
                    this.this$0.setMaxLines(maxLines.intValue());
                    this.this$0.setEllipsize(TextUtils.TruncateAt.END);
                }
                Integer lineHeight = typographyAttributes.getLineHeight();
                if (lineHeight != null) {
                    int iIntValue2 = lineHeight.intValue();
                    UDSTypographyView uDSTypographyView3 = this.this$0;
                    uDSTypographyView3.setLineHeight((int) uDSTypographyView3.getResources().getDimension(iIntValue2));
                }
                if (typographyAttributes.getAccessibilityHeading()) {
                    this.this$0.setContentDescription(C37921a.m113651c(context, C9671R.string.accessibility_cont_desc_role_heading_TEMPLATE).m113662l("headingtext", this.this$0.getText()).m113657b());
                }
                if (typographyAttributes.getTextSelectable()) {
                    this.this$0.setTextIsSelectable(true);
                    this.this$0.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.expedia.android.design.component.typography.UDSTypographyView$viewModel$2$6
                        @Override // android.view.View.AccessibilityDelegate
                        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            info.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                            info.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK);
                            info.setClickable(false);
                            info.setLongClickable(false);
                        }
                    });
                }
                if (uDSTypographyViewModel.getClickListener() != null) {
                    this.this$0.setOnClickListener(uDSTypographyViewModel.getClickListener());
                }
            }
        };
        setHorizontallyScrolling(false);
    }

    @NotNull
    public final UDSTypographyViewModel getViewModel() {
        return (UDSTypographyViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewModel(@NotNull UDSTypographyViewModel uDSTypographyViewModel) {
        Intrinsics.checkNotNullParameter(uDSTypographyViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], uDSTypographyViewModel);
    }
}

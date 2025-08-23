package com.expedia.android.design.component.typography;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.data.UDSTypographyAttrs;
import com.expedia.bookings.enums.ListContentType;
import com.expedia.bookings.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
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

/* compiled from: UDSTypographyListItemView.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR+\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/android/design/component/typography/UDSTypographyListItemView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", C20314k.a.f69536h, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttributes", "()Landroid/util/AttributeSet;", "<set-?>", "Lcom/expedia/android/design/component/typography/UDSTypographyListItemViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/android/design/component/typography/UDSTypographyListItemViewModel;", "setViewModel", "(Lcom/expedia/android/design/component/typography/UDSTypographyListItemViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "addNumberView", "", "typographyAttributes", "Lcom/expedia/bookings/data/UDSTypographyAttrs;", "addImageView", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UDSTypographyListItemView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(UDSTypographyListItemView.class, "viewModel", "getViewModel()Lcom/expedia/android/design/component/typography/UDSTypographyListItemViewModel;", 0))};
    private final AttributeSet attributes;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSTypographyListItemView(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attributes = attributeSet;
        this.viewModel = new NotNullObservableProperty<UDSTypographyListItemViewModel>() { // from class: com.expedia.android.design.component.typography.UDSTypographyListItemView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.bookings.util.NotNullObservableProperty
            public void afterChange(UDSTypographyListItemViewModel newValue) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                UDSTypographyListItemViewModel uDSTypographyListItemViewModel = newValue;
                this.this$0.removeAllViews();
                this.this$0.setPadding(0, 0, 0, 0);
                UDSTypographyAttrs typographyAttributes = uDSTypographyListItemViewModel.getTypographyAttributes();
                Integer paddingTop = typographyAttributes.getPaddingTop();
                if (paddingTop != null) {
                    int iIntValue = paddingTop.intValue();
                    UDSTypographyListItemView uDSTypographyListItemView = this.this$0;
                    uDSTypographyListItemView.setPadding(0, (int) uDSTypographyListItemView.getResources().getDimension(iIntValue), 0, 0);
                }
                if (typographyAttributes.getListContentType() == ListContentType.ICON) {
                    this.this$0.addImageView(typographyAttributes);
                }
                if (typographyAttributes.getListContentType() == ListContentType.BULLETS) {
                    UDSTypographyListItemHelper.INSTANCE.addBulletView(typographyAttributes.getColor(), this.this$0);
                }
                if (typographyAttributes.getListContentType() == ListContentType.NUMBERS) {
                    this.this$0.addNumberView(typographyAttributes);
                }
                UDSTypographyListItemView uDSTypographyListItemView2 = this.this$0;
                UDSTypographyView uDSTypographyView = new UDSTypographyView(context, this.this$0.getAttributes());
                uDSTypographyView.setViewModel(uDSTypographyListItemViewModel.getTypographyViewModel());
                uDSTypographyListItemView2.addView(uDSTypographyView);
                Integer gravity = typographyAttributes.getGravity();
                if (gravity != null) {
                    this.this$0.setGravity(gravity.intValue());
                }
            }
        };
        setOrientation(0);
        setGravity(48);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addImageView(UDSTypographyAttrs typographyAttributes) throws Resources.NotFoundException {
        Integer icon = typographyAttributes.getIcon();
        if (icon != null) {
            int iIntValue = icon.intValue();
            ImageView imageView = new ImageView(getContext(), null);
            imageView.setImageDrawable(imageView.getResources().getDrawable(iIntValue, imageView.getContext().getTheme()));
            imageView.setColorFilter(imageView.getResources().getColor(typographyAttributes.getColor(), imageView.getContext().getTheme()));
            Integer iconSize = typographyAttributes.getIconSize();
            if (iconSize != null) {
                int dimensionPixelSize = imageView.getResources().getDimensionPixelSize(iconSize.intValue());
                imageView.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
            }
            Integer iconRightPadding = typographyAttributes.getIconRightPadding();
            imageView.setPadding(0, 0, iconRightPadding != null ? iconRightPadding.intValue() : (int) imageView.getResources().getDimension(C18515R.dimen.spacing__2x), 0);
            CharSequence iconContentDescription = typographyAttributes.getIconContentDescription();
            if (iconContentDescription != null) {
                imageView.setContentDescription(iconContentDescription);
            }
            addView(imageView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addNumberView(UDSTypographyAttrs typographyAttributes) throws Resources.NotFoundException {
        if (typographyAttributes.getListPosition() == null) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(C18515R.dimen.typography__list__index_reserved_space__sizing_width);
        TextView textView = new TextView(getContext());
        textView.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize, -2));
        textView.setTextColor(textView.getResources().getColor(typographyAttributes.getColor(), textView.getContext().getTheme()));
        textView.setTextAppearance(typographyAttributes.getStyle());
        textView.setText(C37921a.m113651c(textView.getContext(), C9671R.string.uds_typography_numbered_list_position_TEMPLATE).m113661k("list_position", typographyAttributes.getListPosition().intValue()).m113657b());
        textView.setIncludeFontPadding(false);
        addView(textView);
    }

    public final AttributeSet getAttributes() {
        return this.attributes;
    }

    @NotNull
    public final UDSTypographyListItemViewModel getViewModel() {
        return (UDSTypographyListItemViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewModel(@NotNull UDSTypographyListItemViewModel uDSTypographyListItemViewModel) {
        Intrinsics.checkNotNullParameter(uDSTypographyListItemViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], uDSTypographyListItemViewModel);
    }
}

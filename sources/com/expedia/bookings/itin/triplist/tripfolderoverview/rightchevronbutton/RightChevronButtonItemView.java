package com.expedia.bookings.itin.triplist.tripfolderoverview.rightchevronbutton;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.android.design.component.typography.UDSTypographyView;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: RightChevronButtonItemView.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/itin/triplist/tripfolderoverview/rightchevronbutton/RightChevronButtonItemView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "title", "Lcom/expedia/android/design/component/typography/UDSTypographyView;", "getTitle", "()Lcom/expedia/android/design/component/typography/UDSTypographyView;", "title$delegate", "Lkotlin/properties/ReadOnlyProperty;", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/eg/android/ui/components/TextView;", "getText", "()Lcom/eg/android/ui/components/TextView;", "text$delegate", "cardView", "Lcom/expedia/android/design/component/UDSCardView;", "getCardView", "()Lcom/expedia/android/design/component/UDSCardView;", "cardView$delegate", "<set-?>", "Lcom/expedia/bookings/itin/triplist/tripfolderoverview/rightchevronbutton/RightChevronButtonViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/triplist/tripfolderoverview/rightchevronbutton/RightChevronButtonViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/triplist/tripfolderoverview/rightchevronbutton/RightChevronButtonViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class RightChevronButtonItemView extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(RightChevronButtonItemView.class, "title", "getTitle()Lcom/expedia/android/design/component/typography/UDSTypographyView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RightChevronButtonItemView.class, TextNodeElement.JSON_PROPERTY_TEXT, "getText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RightChevronButtonItemView.class, "cardView", "getCardView()Lcom/expedia/android/design/component/UDSCardView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(RightChevronButtonItemView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/triplist/tripfolderoverview/rightchevronbutton/RightChevronButtonViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: cardView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty cardView;

    /* renamed from: text$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty text;

    /* renamed from: title$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty title;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RightChevronButtonItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.title = KotterKnifeKt.bindView(this, C9867R.id.title);
        this.text = KotterKnifeKt.bindView(this, C9867R.id.subtitle);
        this.cardView = KotterKnifeKt.bindView(this, C9867R.id.card_view);
        this.viewModel = new NotNullObservableProperty<RightChevronButtonViewModel>() { // from class: com.expedia.bookings.itin.triplist.tripfolderoverview.rightchevronbutton.RightChevronButtonItemView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(RightChevronButtonViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final RightChevronButtonViewModel rightChevronButtonViewModel = newValue;
                this.this$0.getTitle().setViewModel(rightChevronButtonViewModel.getTitleViewModel());
                TextViewExtensionsKt.setTextAndVisibility(this.this$0.getText(), rightChevronButtonViewModel.getText());
                this.this$0.getCardView().setContentDescription(rightChevronButtonViewModel.getContentDescription());
                Drawable icon = rightChevronButtonViewModel.getIcon();
                if (icon != null) {
                    this.this$0.getCardView().getIconLeftView().setImageDrawable(icon);
                    this.this$0.getCardView().getIconLeftView().setVisibility(0);
                }
                this.this$0.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.itin.triplist.tripfolderoverview.rightchevronbutton.RightChevronButtonItemView$viewModel$2$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        rightChevronButtonViewModel.handleClickAction();
                    }
                });
            }
        };
        View.inflate(context, C9867R.layout.right_chevron_list_item, this);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
    }

    @NotNull
    public final UDSCardView getCardView() {
        return (UDSCardView) this.cardView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getText() {
        return (TextView) this.text.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final UDSTypographyView getTitle() {
        return (UDSTypographyView) this.title.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final RightChevronButtonViewModel getViewModel() {
        return (RightChevronButtonViewModel) this.viewModel.getValue(this, $$delegatedProperties[3]);
    }

    public final void setViewModel(@NotNull RightChevronButtonViewModel rightChevronButtonViewModel) {
        Intrinsics.checkNotNullParameter(rightChevronButtonViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[3], rightChevronButtonViewModel);
    }
}

package com.expedia.bookings.launch.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.launch.p080vm.LaunchTabViewModel;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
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

/* compiled from: LaunchTabView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/launch/widget/LaunchTabView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "tabIcon", "Landroid/widget/ImageView;", "getTabIcon", "()Landroid/widget/ImageView;", "tabIcon$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tabText", "Landroid/widget/TextView;", "getTabText", "()Landroid/widget/TextView;", "tabText$delegate", "<set-?>", "Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "setViewModel", "(Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "inflate", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public class LaunchTabView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LaunchTabView.class, "tabIcon", "getTabIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LaunchTabView.class, "tabText", "getTabText()Landroid/widget/TextView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LaunchTabView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: tabIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tabIcon;

    /* renamed from: tabText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tabText;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchTabView(@NotNull final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tabIcon = KotterKnifeKt.bindView(this, C9869R.id.tab_icon);
        this.tabText = KotterKnifeKt.bindView(this, C9869R.id.tab_text);
        this.viewModel = new NotNullObservableProperty<LaunchTabViewModel>() { // from class: com.expedia.bookings.launch.widget.LaunchTabView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LaunchTabViewModel newValue) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LaunchTabViewModel launchTabViewModel = newValue;
                int dimensionPixelSize = this.this$0.getResources().getDimensionPixelSize(C18515R.dimen.icon__m__sizing);
                ImageView tabIcon = this.this$0.getTabIcon();
                tabIcon.setImageDrawable(context.getDrawable(launchTabViewModel.getIconDrawable()));
                ViewGroup.LayoutParams layoutParams = tabIcon.getLayoutParams();
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = dimensionPixelSize;
                tabIcon.requestLayout();
                this.this$0.getTabText().setText(launchTabViewModel.getTabText());
                AccessibilityUtil.appendRoleContDesc(this.this$0.getTabText(), C10001R.string.accessibility_cont_desc_role_button);
            }
        };
        inflate();
    }

    @NotNull
    public final ImageView getTabIcon() {
        return (ImageView) this.tabIcon.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TextView getTabText() {
        return (TextView) this.tabText.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public LaunchTabViewModel getViewModel() {
        return (LaunchTabViewModel) this.viewModel.getValue(this, $$delegatedProperties[2]);
    }

    public void inflate() {
        View.inflate(getContext(), C9869R.layout.launch_tab_view, this);
    }

    public void setViewModel(@NotNull LaunchTabViewModel launchTabViewModel) {
        Intrinsics.checkNotNullParameter(launchTabViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[2], launchTabViewModel);
    }
}

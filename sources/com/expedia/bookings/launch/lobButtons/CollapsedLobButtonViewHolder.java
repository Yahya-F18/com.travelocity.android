package com.expedia.bookings.launch.lobButtons;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.utils.KotterKnifeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollapsedLobButtonViewHolder.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/launch/lobButtons/CollapsedLobButtonViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "itemView", "Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;", "launchLobWidgetViewModel", "<init>", "(Landroid/view/View;Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;)V", "Lcom/expedia/bookings/launch/lobButtons/CollapsedLobButtonViewModel;", "viewModel", "", "setupIcon", "(Lcom/expedia/bookings/launch/lobButtons/CollapsedLobButtonViewModel;)V", "collapsedLobButtonViewModel", "bind", "view", "onClick", "(Landroid/view/View;)V", "Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;", "Landroid/widget/ImageView;", "lobIcon$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getLobIcon", "()Landroid/widget/ImageView;", "lobIcon", "", "isLobEnabled", "Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CollapsedLobButtonViewHolder extends RecyclerView.AbstractC4667e0 implements View.OnClickListener {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(CollapsedLobButtonViewHolder.class, "lobIcon", "getLobIcon()Landroid/widget/ImageView;", 0))};
    public static final int $stable = 8;
    private boolean isLobEnabled;

    @NotNull
    private final LaunchLobWidgetViewModel launchLobWidgetViewModel;

    /* renamed from: lobIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty lobIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollapsedLobButtonViewHolder(@NotNull View itemView, @NotNull LaunchLobWidgetViewModel launchLobWidgetViewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(launchLobWidgetViewModel, "launchLobWidgetViewModel");
        this.launchLobWidgetViewModel = launchLobWidgetViewModel;
        this.lobIcon = KotterKnifeKt.bindView(this, C9869R.id.lob_icon);
        this.isLobEnabled = true;
        itemView.setOnClickListener(this);
    }

    private final ImageView getLobIcon() {
        return (ImageView) this.lobIcon.getValue(this, $$delegatedProperties[0]);
    }

    private final void setupIcon(CollapsedLobButtonViewModel viewModel) {
        Drawable drawable = this.itemView.getContext().getDrawable(viewModel.getIconRes());
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.itemView.getContext().getColor(viewModel.getIconColorRes()), PorterDuff.Mode.SRC_ATOP));
        }
        getLobIcon().setImageDrawable(drawable);
        getLobIcon().setAlpha(viewModel.getIconAlpha());
    }

    public final void bind(@NotNull CollapsedLobButtonViewModel collapsedLobButtonViewModel) {
        Intrinsics.checkNotNullParameter(collapsedLobButtonViewModel, "collapsedLobButtonViewModel");
        setupIcon(collapsedLobButtonViewModel);
        this.isLobEnabled = collapsedLobButtonViewModel.getIsLobEnabled();
        String string = this.itemView.getContext().getString(collapsedLobButtonViewModel.getLabelRes());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        AccessibilityUtil.appendRoleContDesc(itemView, string, C10001R.string.accessibility_cont_desc_role_button);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.isLobEnabled) {
            this.launchLobWidgetViewModel.onLobLick(getAdapterPosition(), view);
        }
    }
}

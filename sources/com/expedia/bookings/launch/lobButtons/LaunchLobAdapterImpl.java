package com.expedia.bookings.launch.lobButtons;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.data.LobInfo;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: LaunchLobAdapterImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/launch/lobButtons/LaunchLobAdapterImpl;", "Lcom/expedia/bookings/launch/lobButtons/LaunchLobAdapter;", "Lcom/expedia/bookings/launch/lobButtons/LaunchLobAdapterImpl$LobViewHolder;", "launchLobWidgetViewModel", "Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;", "<init>", "(Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;)V", "onCreateViewHolder", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "LobViewHolder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchLobAdapterImpl extends LaunchLobAdapter<LobViewHolder> {
    public static final int $stable = 0;

    /* compiled from: LaunchLobAdapterImpl.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/launch/lobButtons/LaunchLobAdapterImpl$LobViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "itemView", "Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;", "viewModel", "<init>", "(Landroid/view/View;Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;)V", "Lcom/expedia/bookings/data/LobInfo;", "info", "", "spansMultipleColumns", "lobEnabled", "", "bind", "(Lcom/expedia/bookings/data/LobInfo;ZZ)V", "view", "onClick", "(Landroid/view/View;)V", "Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;", "getViewModel", "()Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;", "Lcom/eg/android/ui/components/TextView;", "lobText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getLobText", "()Lcom/eg/android/ui/components/TextView;", "lobText", "lobInfo", "Lcom/expedia/bookings/data/LobInfo;", "isLobEnabled", "Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LobViewHolder extends RecyclerView.AbstractC4667e0 implements View.OnClickListener {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LobViewHolder.class, "lobText", "getLobText()Lcom/eg/android/ui/components/TextView;", 0))};
        public static final int $stable = 8;
        private boolean isLobEnabled;
        private LobInfo lobInfo;

        /* renamed from: lobText$delegate, reason: from kotlin metadata */
        @NotNull
        private final ReadOnlyProperty lobText;

        @NotNull
        private final LaunchLobWidgetViewModel viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LobViewHolder(@NotNull View itemView, @NotNull LaunchLobWidgetViewModel viewModel) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
            this.lobText = KotterKnifeKt.bindView(this, C9869R.id.lob_cell_text);
            this.isLobEnabled = true;
            itemView.setOnClickListener(this);
            itemView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.expedia.bookings.launch.lobButtons.LaunchLobAdapterImpl.LobViewHolder.1
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName("");
                }
            });
        }

        private final TextView getLobText() {
            return (TextView) this.lobText.getValue(this, $$delegatedProperties[0]);
        }

        public final void bind(@NotNull LobInfo info, boolean spansMultipleColumns, boolean lobEnabled) {
            Intrinsics.checkNotNullParameter(info, "info");
            this.lobInfo = info;
            this.isLobEnabled = lobEnabled;
            int labelRes = info.getLabelRes(this.viewModel.getPackageTitleProvider());
            Context context = this.itemView.getContext();
            getLobText().setText(labelRes);
            TextView lobText = getLobText();
            String string = context.getString(labelRes);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AccessibilityUtil.appendRoleContDesc(lobText, string, C10001R.string.accessibility_cont_desc_role_button);
            LobInfo lobInfo = this.lobInfo;
            if (lobInfo == null) {
                Intrinsics.m123828w("lobInfo");
                lobInfo = null;
            }
            Drawable drawable = C0149a.getDrawable(context, lobInfo.getIconRes());
            Intrinsics.m123812g(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            if (this.isLobEnabled) {
                drawableMutate.setColorFilter(new PorterDuffColorFilter(C0149a.getColor(context, C18515R.color.global_navigation__app_nav__icon__fill_color), PorterDuff.Mode.SRC_IN));
                getLobText().setAlpha(1.0f);
            } else {
                drawableMutate.setColorFilter(new PorterDuffColorFilter(C0149a.getColor(context, LobInfo.INSTANCE.getDisabledColorRes()), PorterDuff.Mode.SRC_IN));
                getLobText().setAlpha(0.25f);
            }
            getLobText().setCompoundDrawablesWithIntrinsicBounds(drawableMutate, (Drawable) null, (Drawable) null, (Drawable) null);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLobText().getLayoutParams();
            if (spansMultipleColumns) {
                if (layoutParams != null) {
                    layoutParams.gravity = 17;
                }
            } else if (layoutParams != null) {
                layoutParams.gravity = 8388627;
            }
        }

        @NotNull
        public final LaunchLobWidgetViewModel getViewModel() {
            return this.viewModel;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (this.isLobEnabled) {
                this.viewModel.onLobLick(getAdapterPosition(), view);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchLobAdapterImpl(@NotNull LaunchLobWidgetViewModel launchLobWidgetViewModel) {
        super(launchLobWidgetViewModel);
        Intrinsics.checkNotNullParameter(launchLobWidgetViewModel, "launchLobWidgetViewModel");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull LobViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(getLobInfos().get(position), getSpanSize(position) != 1, getEnableLobs());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public LobViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C9869R.layout.cell_lob_button, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new LobViewHolder(viewInflate, getLaunchLobWidgetViewModel());
    }
}

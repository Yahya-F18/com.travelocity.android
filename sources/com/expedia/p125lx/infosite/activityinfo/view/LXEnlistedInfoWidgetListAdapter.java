package com.expedia.p125lx.infosite.activityinfo.view;

import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.activityinfo.Content;
import com.expedia.p125lx.infosite.activityinfo.viewmodel.LXEnlistedInfoWidgetViewModel;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: LXEnlistedInfoWidget.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/lx/infosite/activityinfo/view/LXEnlistedInfoWidgetListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/lx/infosite/activityinfo/view/LXEnlistedInfoWidgetListAdapter$InfoWidgetViewHolder;", "Lcom/expedia/lx/infosite/activityinfo/Content$EnlistedInfo;", "content", "Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;", "viewModel", "<init>", "(Lcom/expedia/lx/infosite/activityinfo/Content$EnlistedInfo;Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;)V", "holder", "", "position", "", "onBindViewHolder", "(Lcom/expedia/lx/infosite/activityinfo/view/LXEnlistedInfoWidgetListAdapter$InfoWidgetViewHolder;I)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/lx/infosite/activityinfo/view/LXEnlistedInfoWidgetListAdapter$InfoWidgetViewHolder;", "Landroid/text/Spanned;", "formatInfoAt", "(I)Landroid/text/Spanned;", "getItemCount", "()I", "Lcom/expedia/lx/infosite/activityinfo/Content$EnlistedInfo;", "getContent", "()Lcom/expedia/lx/infosite/activityinfo/Content$EnlistedInfo;", "Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;", "getViewModel", "()Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;", "InfoWidgetViewHolder", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXEnlistedInfoWidgetListAdapter extends RecyclerView.AbstractC4670h<InfoWidgetViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final Content.EnlistedInfo content;

    @NotNull
    private final LXEnlistedInfoWidgetViewModel viewModel;

    /* compiled from: LXEnlistedInfoWidget.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/lx/infosite/activityinfo/view/LXEnlistedInfoWidgetListAdapter$InfoWidgetViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/view/View;", "getItemView", "()Landroid/view/View;", "Landroid/widget/LinearLayout;", LocalState.JSON_PROPERTY_PARENT, "Landroid/widget/LinearLayout;", "getParent", "()Landroid/widget/LinearLayout;", "Lcom/eg/android/ui/components/TextView;", "textView", "Lcom/eg/android/ui/components/TextView;", "getTextView", "()Lcom/eg/android/ui/components/TextView;", "Landroid/widget/ImageView;", "textIcon", "Landroid/widget/ImageView;", "getTextIcon", "()Landroid/widget/ImageView;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class InfoWidgetViewHolder extends RecyclerView.AbstractC4667e0 {
        public static final int $stable = 8;

        @NotNull
        private final View itemView;

        @NotNull
        private final LinearLayout parent;

        @NotNull
        private final ImageView textIcon;

        @NotNull
        private final TextView textView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InfoWidgetViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.itemView = itemView;
            View viewFindViewById = itemView.findViewById(C16007R.id.information_parent);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.parent = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(C16007R.id.information_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.textView = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(C16007R.id.information_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.textIcon = (ImageView) viewFindViewById3;
        }

        @NotNull
        public final View getItemView() {
            return this.itemView;
        }

        @NotNull
        public final LinearLayout getParent() {
            return this.parent;
        }

        @NotNull
        public final ImageView getTextIcon() {
            return this.textIcon;
        }

        @NotNull
        public final TextView getTextView() {
            return this.textView;
        }
    }

    public LXEnlistedInfoWidgetListAdapter(@NotNull Content.EnlistedInfo content, @NotNull LXEnlistedInfoWidgetViewModel viewModel) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.content = content;
        this.viewModel = viewModel;
    }

    @NotNull
    public final Spanned formatInfoAt(int position) {
        return HtmlCompat.INSTANCE.fromHtml(this.viewModel.removeParagraphTags(this.content.getInfoList().get(position)));
    }

    @NotNull
    public final Content.EnlistedInfo getContent() {
        return this.content;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.content.getInfoList().size();
    }

    @NotNull
    public final LXEnlistedInfoWidgetViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull InfoWidgetViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Spanned infoAt = formatInfoAt(position);
        holder.getTextView().setText(infoAt);
        holder.getTextIcon().setImageResource(this.content.getInfoIcon().getIcon());
        holder.getTextIcon().setColorFilter(C0149a.getColor(holder.getParent().getContext(), this.content.getInfoIcon().getIconTint()));
        holder.getParent().setContentDescription(C37921a.m113651c(holder.getParent().getContext(), C16007R.string.lx_bullet_point_list_content_description_TEMPLATE).m113662l("item_type", holder.getParent().getContext().getString(this.content.getInfoIcon().getContentDescriptionId())).m113662l("item_name", infoAt).m113661k("item_position", position + 1).m113661k("item_count", this.content.getInfoList().size()).m113657b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public InfoWidgetViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C16007R.layout.lx_enlisted_info_item, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new InfoWidgetViewHolder(viewInflate);
    }
}

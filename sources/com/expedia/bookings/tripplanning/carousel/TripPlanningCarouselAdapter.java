package com.expedia.bookings.tripplanning.carousel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC4708n;
import com.expedia.android.design.component.UDSImageMissingDrawable;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.extensions.ImageViewExtKt;
import com.expedia.bookings.androidcommon.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader;
import com.expedia.bookings.shared.CarouselItemDiffUtil;
import com.expedia.bookings.shared.data.BadgeDataItem;
import com.expedia.bookings.shared.data.ColorResource;
import com.expedia.bookings.shared.p088vm.CarouselItemViewModel;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.bookings.widget.shared.CarouselItemRecyclerViewHolder;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.google.android.material.card.MaterialCardView;
import com.p063eg.android.p064ui.components.UDSBadge;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningCarouselAdapter.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselAdapter;", "Landroidx/recyclerview/widget/n;", "Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;", "Lcom/expedia/bookings/widget/shared/CarouselItemRecyclerViewHolder;", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "imageLoader", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "inflater", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/bookings/widget/shared/CarouselItemRecyclerViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/expedia/bookings/widget/shared/CarouselItemRecyclerViewHolder;I)V", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "ViewHolder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripPlanningCarouselAdapter extends AbstractC4708n<CarouselItemViewModel, CarouselItemRecyclerViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final ImageLoader imageLoader;

    @NotNull
    private final EGLayoutInflater inflater;

    /* compiled from: TripPlanningCarouselAdapter.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/carousel/TripPlanningCarouselAdapter$ViewHolder;", "Lcom/expedia/bookings/widget/shared/CarouselItemRecyclerViewHolder;", "view", "Landroid/view/View;", "imageView", "Landroid/widget/ImageView;", "title", "Landroid/widget/TextView;", NotificationMessage.NOTIF_KEY_SUB_TITLE, "badge", "Lcom/eg/android/ui/components/UDSBadge;", "cardView", "Lcom/google/android/material/card/MaterialCardView;", "imageLoader", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "placeHolder", "Landroid/graphics/drawable/Drawable;", "<init>", "(Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/TextView;Lcom/eg/android/ui/components/UDSBadge;Lcom/google/android/material/card/MaterialCardView;Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;Landroid/graphics/drawable/Drawable;)V", "bind", "", "viewModel", "Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class ViewHolder extends CarouselItemRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final UDSBadge badge;

        @NotNull
        private final MaterialCardView cardView;

        @NotNull
        private final ImageLoader imageLoader;

        @NotNull
        private final ImageView imageView;

        @NotNull
        private final Drawable placeHolder;

        @NotNull
        private final TextView subtitle;

        @NotNull
        private final TextView title;

        @NotNull
        private final View view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View view, @NotNull ImageView imageView, @NotNull TextView title, @NotNull TextView subtitle, @NotNull UDSBadge badge, @NotNull MaterialCardView cardView, @NotNull ImageLoader imageLoader, @NotNull Drawable placeHolder) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(badge, "badge");
            Intrinsics.checkNotNullParameter(cardView, "cardView");
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            Intrinsics.checkNotNullParameter(placeHolder, "placeHolder");
            this.view = view;
            this.imageView = imageView;
            this.title = title;
            this.subtitle = subtitle;
            this.badge = badge;
            this.cardView = cardView;
            this.imageLoader = imageLoader;
            this.placeHolder = placeHolder;
        }

        @Override // com.expedia.bookings.widget.shared.CarouselItemRecyclerViewHolder
        public void bind(@NotNull CarouselItemViewModel viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            ImageViewExtKt.setDrawableProvider(this.imageView, this.imageLoader, viewModel.getCarouselDataItem().getImage(), this.placeHolder);
            TextViewExtensionsKt.setTextAndVisibility(this.title, viewModel.getCarouselDataItem().getTitle());
            TextViewExtensionsKt.setTextAndVisibility(this.subtitle, viewModel.getCarouselDataItem().getSubtitle());
            this.view.setContentDescription(viewModel.getCarouselDataItem().getContentDescription());
            this.cardView.setStrokeWidth(viewModel.getCarouselDataItem().getHasImageBorder() ? this.view.getContext().getResources().getDimensionPixelSize(C18515R.dimen.card__bordered__border_width) : 0);
            this.view.setOnClickListener(viewModel);
            BadgeDataItem badge = viewModel.getCarouselDataItem().getBadge();
            if (badge != null) {
                this.badge.setBackgroundResource(badge.getBackground());
                UDSBadge uDSBadge = this.badge;
                ColorResource textColorResource = badge.getTextColorResource();
                Context context = this.view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                uDSBadge.setTextColor(textColorResource.colorInt(context));
                this.badge.setText(badge.getText());
                Integer icon = badge.getIcon();
                if (icon != null) {
                    this.badge.setIconResource(icon.intValue());
                }
                ViewExtensionsKt.setInverseVisibility(this.badge, false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripPlanningCarouselAdapter(@NotNull ImageLoader imageLoader, @NotNull EGLayoutInflater inflater) {
        super(CarouselItemDiffUtil.INSTANCE);
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.imageLoader = imageLoader;
        this.inflater = inflater;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull CarouselItemRecyclerViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        CarouselItemViewModel item = getItem(position);
        CarouselItemViewModel carouselItemViewModel = item;
        carouselItemViewModel.setPosition(position);
        Intrinsics.checkNotNullExpressionValue(item, "apply(...)");
        holder.bind(carouselItemViewModel);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public CarouselItemRecyclerViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = this.inflater.inflate(C9869R.layout.carousel_item, parent, false);
        View viewFindViewById = viewInflate.findViewById(C9869R.id.carousel_item_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(C9869R.id.carousel_item_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(C9869R.id.carousel_item_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(C9869R.id.carousel_item_badge);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        UDSBadge uDSBadge = (UDSBadge) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(C9869R.id.carousel_card_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        ImageLoader imageLoader = this.imageLoader;
        Context context = viewInflate.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(viewInflate, imageView, textView, textView2, uDSBadge, (MaterialCardView) viewFindViewById5, imageLoader, new UDSImageMissingDrawable(context));
    }
}

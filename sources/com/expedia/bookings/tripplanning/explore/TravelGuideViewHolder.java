package com.expedia.bookings.tripplanning.explore;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSImageMissingDrawable;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.extensions.ImageViewExtKt;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelGuideViewHolder.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/explore/TravelGuideViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "view", "Lcom/eg/android/ui/components/TextView;", "titleTextView", "subtitleTextView", "Landroid/widget/ImageView;", "imageView", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "imageLoader", "Landroid/graphics/drawable/Drawable;", "placeHolder", "<init>", "(Landroid/view/View;Lcom/eg/android/ui/components/TextView;Lcom/eg/android/ui/components/TextView;Landroid/widget/ImageView;Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;Landroid/graphics/drawable/Drawable;)V", "Lcom/expedia/bookings/tripplanning/explore/TravelGuideViewModel;", "viewModel", "", "bind", "(Lcom/expedia/bookings/tripplanning/explore/TravelGuideViewModel;)V", "Landroid/view/View;", "Lcom/eg/android/ui/components/TextView;", "Landroid/widget/ImageView;", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "Landroid/graphics/drawable/Drawable;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelGuideViewHolder extends RecyclerView.AbstractC4667e0 {

    @NotNull
    private final ImageLoader imageLoader;

    @NotNull
    private final ImageView imageView;
    private final Drawable placeHolder;

    @NotNull
    private final TextView subtitleTextView;

    @NotNull
    private final TextView titleTextView;

    @NotNull
    private final View view;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TravelGuideViewHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/explore/TravelGuideViewHolder$Companion;", "", "<init>", "()V", "create", "Lcom/expedia/bookings/tripplanning/explore/TravelGuideViewHolder;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/ViewGroup;", "imageLoader", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TravelGuideViewHolder create(@NotNull ViewGroup parent, @NotNull ImageLoader imageLoader) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            View viewInflate = C10637Ui.inflate(C9867R.layout.explore_destination_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            View viewFindViewById = viewInflate.findViewById(C9867R.id.your_destination_guide_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(C9867R.id.your_destination_guide_subtitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            TextView textView2 = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(C9867R.id.explore_destination_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            ImageView imageView = (ImageView) viewFindViewById3;
            Context context = viewInflate.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new TravelGuideViewHolder(viewInflate, textView, textView2, imageView, imageLoader, new UDSImageMissingDrawable(context));
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TravelGuideViewHolder(@NotNull View view, @NotNull TextView titleTextView, @NotNull TextView subtitleTextView, @NotNull ImageView imageView, @NotNull ImageLoader imageLoader, Drawable drawable) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(titleTextView, "titleTextView");
        Intrinsics.checkNotNullParameter(subtitleTextView, "subtitleTextView");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        this.view = view;
        this.titleTextView = titleTextView;
        this.subtitleTextView = subtitleTextView;
        this.imageView = imageView;
        this.imageLoader = imageLoader;
        this.placeHolder = drawable;
    }

    public final void bind(@NotNull TravelGuideViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.titleTextView.setText(viewModel.getTitle());
        this.subtitleTextView.setText(viewModel.getSubtitle());
        ImageViewExtKt.setDrawableProvider(this.imageView, this.imageLoader, viewModel.getDrawableProvider(), this.placeHolder);
        this.view.setOnClickListener(viewModel);
        this.view.setContentDescription(viewModel.getContentDescription());
    }
}

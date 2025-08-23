package com.expedia.hotels.infosite.gallery.content.recycler;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSImageMissingDrawable;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.bitmaps.IMedia;
import com.expedia.bookings.androidcommon.bitmaps.PicassoTarget;
import com.expedia.bookings.androidcommon.extensions.IMediaExtensionsKt;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.gallery.data.ImageDownloadStatus;
import com.squareup.picasso.C20383s;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: HotelDetailGalleryViewHolder.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0010R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR%\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u001d0\u001d0\u001c8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R)\u0010*\u001a\n \u001e*\u0004\u0018\u00010#0#8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R)\u00100\u001a\n \u001e*\u0004\u0018\u00010+0+8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b,\u0010%\u0012\u0004\b/\u0010)\u001a\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0017\u00108\u001a\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006<"}, m122960d2 = {"Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "root", "<init>", "(Landroid/view/View;)V", "Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;", "media", "", "totalItemCount", "", "bind", "(Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;I)V", "", "useSimpleDescription", "updateContDesc", "(Z)V", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "readAsButtonA11y", "Z", "getReadAsButtonA11y", "()Z", "setReadAsButtonA11y", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "imageLoadTimeTracker", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lvt3/b;", "Lcom/expedia/hotels/infosite/gallery/data/ImageDownloadStatus;", "kotlin.jvm.PlatformType", "imageDownloadStatusSubject", "Lvt3/b;", "getImageDownloadStatusSubject", "()Lvt3/b;", "Lcom/expedia/android/design/component/UDSLoader;", "udsLoader$delegate", "Lkotlin/Lazy;", "getUdsLoader", "()Lcom/expedia/android/design/component/UDSLoader;", "getUdsLoader$annotations", "()V", "udsLoader", "Landroid/widget/ImageView;", "imageView$delegate", "getImageView", "()Landroid/widget/ImageView;", "getImageView$annotations", "imageView", "mediaItem", "Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;", "I", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/bitmaps/PicassoTarget;", "callback", "Lcom/expedia/bookings/androidcommon/bitmaps/PicassoTarget;", "getCallback", "()Lcom/expedia/bookings/androidcommon/bitmaps/PicassoTarget;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelDetailGalleryViewHolder extends RecyclerView.AbstractC4667e0 {
    public static final int $stable = 8;

    @NotNull
    private final PicassoTarget callback;

    @NotNull
    private final C78332b<ImageDownloadStatus> imageDownloadStatusSubject;

    @NotNull
    private final PageUsableData imageLoadTimeTracker;

    /* renamed from: imageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy imageView;
    private IMedia mediaItem;
    private boolean readAsButtonA11y;

    @NotNull
    private final View root;

    @NotNull
    private final StringSource stringSource;
    private int totalItemCount;

    /* renamed from: udsLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy udsLoader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelDetailGalleryViewHolder(@NotNull View root) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
        this.readAsButtonA11y = true;
        this.imageLoadTimeTracker = new PageUsableData();
        C78332b<ImageDownloadStatus> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.imageDownloadStatusSubject = c78332bM246056c;
        this.udsLoader = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.infosite.gallery.content.recycler.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelDetailGalleryViewHolder.udsLoader_delegate$lambda$0(this.f52695d);
            }
        });
        this.imageView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.infosite.gallery.content.recycler.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelDetailGalleryViewHolder.imageView_delegate$lambda$1(this.f52696d);
            }
        });
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.stringSource = new StringProvider(context);
        this.callback = new PicassoTarget() { // from class: com.expedia.hotels.infosite.gallery.content.recycler.HotelDetailGalleryViewHolder$callback$1
            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapFailed(Drawable errorDrawable) {
                super.onBitmapFailed(errorDrawable);
                this.this$0.getImageView().setImageDrawable(errorDrawable);
                this.this$0.getUdsLoader().setVisibility(8);
                PageUsableData.markAllViewsLoaded$default(this.this$0.imageLoadTimeTracker, 0L, 1, null);
                this.this$0.getImageDownloadStatusSubject().onNext(new ImageDownloadStatus(false, this.this$0.imageLoadTimeTracker.getLoadTimeInSeconds()));
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapLoaded(Bitmap bitmap, C20383s.e from) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(from, "from");
                super.onBitmapLoaded(bitmap, from);
                this.this$0.getImageView().setScaleType(ImageView.ScaleType.CENTER_CROP);
                this.this$0.getImageView().setBackgroundColor(0);
                this.this$0.getUdsLoader().setVisibility(8);
                this.this$0.getImageView().setImageBitmap(bitmap);
                PageUsableData.markAllViewsLoaded$default(this.this$0.imageLoadTimeTracker, 0L, 1, null);
                this.this$0.getImageDownloadStatusSubject().onNext(new ImageDownloadStatus(true, this.this$0.imageLoadTimeTracker.getLoadTimeInSeconds()));
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onPrepareLoad(Drawable placeHolderDrawable) {
                super.onPrepareLoad(placeHolderDrawable);
                this.this$0.getImageView().setImageBitmap(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$2(IMedia iMedia, HotelDetailGalleryViewHolder hotelDetailGalleryViewHolder) {
        iMedia.loadImage(hotelDetailGalleryViewHolder.getImageView().getContext(), hotelDetailGalleryViewHolder.getImageView().getWidth() / 2, hotelDetailGalleryViewHolder.callback, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView imageView_delegate$lambda$1(HotelDetailGalleryViewHolder hotelDetailGalleryViewHolder) {
        return (ImageView) hotelDetailGalleryViewHolder.root.findViewById(C15181R.id.gallery_item_image_view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UDSLoader udsLoader_delegate$lambda$0(HotelDetailGalleryViewHolder hotelDetailGalleryViewHolder) {
        return (UDSLoader) hotelDetailGalleryViewHolder.root.findViewById(C15181R.id.gallery_item_loader);
    }

    public final void bind(@NotNull final IMedia media, int totalItemCount) {
        Intrinsics.checkNotNullParameter(media, "media");
        this.mediaItem = media;
        this.totalItemCount = totalItemCount;
        getUdsLoader().setVisibility(0);
        PageUsableData.markPageLoadStarted$default(this.imageLoadTimeTracker, 0L, 1, null);
        if (media.getIsPlaceHolder()) {
            PicassoTarget picassoTarget = this.callback;
            Context context = getImageView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            picassoTarget.onBitmapFailed(new UDSImageMissingDrawable(context));
        } else {
            getImageView().post(new Runnable() { // from class: com.expedia.hotels.infosite.gallery.content.recycler.b
                @Override // java.lang.Runnable
                public final void run() {
                    HotelDetailGalleryViewHolder.bind$lambda$2(media, this);
                }
            });
        }
        updateContDesc(false);
    }

    @NotNull
    public final PicassoTarget getCallback() {
        return this.callback;
    }

    @NotNull
    public final C78332b<ImageDownloadStatus> getImageDownloadStatusSubject() {
        return this.imageDownloadStatusSubject;
    }

    public final ImageView getImageView() {
        return (ImageView) this.imageView.getValue();
    }

    public final boolean getReadAsButtonA11y() {
        return this.readAsButtonA11y;
    }

    @NotNull
    public final View getRoot() {
        return this.root;
    }

    public final UDSLoader getUdsLoader() {
        return (UDSLoader) this.udsLoader.getValue();
    }

    public final void setReadAsButtonA11y(boolean z14) {
        this.readAsButtonA11y = z14;
    }

    public final void updateContDesc(boolean useSimpleDescription) {
        if (useSimpleDescription) {
            this.itemView.setContentDescription(this.stringSource.fetch(C10001R.string.gallery_cont_desc));
        } else {
            IMedia iMedia = this.mediaItem;
            if (iMedia == null) {
                Intrinsics.m123828w("mediaItem");
                iMedia = null;
            }
            this.itemView.setContentDescription(IMediaExtensionsKt.getHotelContentDescriptionInGallery(iMedia, this.stringSource, getBindingAdapterPosition(), this.totalItemCount));
        }
        if (this.readAsButtonA11y) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            AccessibilityUtil.appendRoleContDesc(itemView, this.itemView.getContentDescription().toString(), C10001R.string.accessibility_cont_desc_role_button);
        }
    }

    public static /* synthetic */ void getImageView$annotations() {
    }

    public static /* synthetic */ void getUdsLoader$annotations() {
    }
}

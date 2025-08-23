package com.expedia.hotels.infosite.details.gallery.grid;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.bitmaps.HotelMedia;
import com.expedia.bookings.androidcommon.extensions.IMediaExtensionsKt;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.squareup.picasso.C20383s;
import com.squareup.picasso.InterfaceC20368e;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;

/* compiled from: HotelGalleryGridViewHolder.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R)\u0010\u001f\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR0\u0010!\u001a\n \u0018*\u0004\u0018\u00010 0 8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b'\u0010\u001e\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/gallery/grid/HotelGalleryGridViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "root", "Lws3/x;", "", "loadFailureCallback", "<init>", "(Landroid/view/View;Lws3/x;)V", "Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;", "media", "", "totalItemCount", "updateContDesc", "(Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;I)V", "", "lowMemoryMode", "bind", "(Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;IZ)V", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "Lws3/x;", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "imageView$delegate", "Lkotlin/Lazy;", "getImageView", "()Landroid/widget/ImageView;", "getImageView$annotations", "()V", "imageView", "Lcom/squareup/picasso/s;", "picasso", "Lcom/squareup/picasso/s;", "getPicasso", "()Lcom/squareup/picasso/s;", "setPicasso", "(Lcom/squareup/picasso/s;)V", "getPicasso$annotations", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/squareup/picasso/e;", "callback", "Lcom/squareup/picasso/e;", "getCallback", "()Lcom/squareup/picasso/e;", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelGalleryGridViewHolder extends RecyclerView.AbstractC4667e0 {

    @NotNull
    private final InterfaceC20368e callback;

    /* renamed from: imageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy imageView;

    @NotNull
    private final InterfaceC80856x<Unit> loadFailureCallback;
    private C20383s picasso;

    @NotNull
    private final View root;

    @NotNull
    private final StringSource stringSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: HotelGalleryGridViewHolder.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/gallery/grid/HotelGalleryGridViewHolder$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Lws3/x;", "", "loadFailureCallback", "Lcom/expedia/hotels/infosite/details/gallery/grid/HotelGalleryGridViewHolder;", "create", "(Landroid/view/ViewGroup;Lws3/x;)Lcom/expedia/hotels/infosite/details/gallery/grid/HotelGalleryGridViewHolder;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HotelGalleryGridViewHolder create(@NotNull ViewGroup parent, @NotNull InterfaceC80856x<Unit> loadFailureCallback) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(loadFailureCallback, "loadFailureCallback");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C15181R.layout.hotel_gallery_grid_item, parent, false);
            Intrinsics.m123812g(viewInflate);
            return new HotelGalleryGridViewHolder(viewInflate, loadFailureCallback);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelGalleryGridViewHolder(@NotNull View root, @NotNull InterfaceC80856x<Unit> loadFailureCallback) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(loadFailureCallback, "loadFailureCallback");
        this.root = root;
        this.loadFailureCallback = loadFailureCallback;
        this.imageView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.infosite.details.gallery.grid.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelGalleryGridViewHolder.imageView_delegate$lambda$0(this.f52604d);
            }
        });
        this.picasso = C20383s.m59227y(root.getContext());
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.stringSource = new StringProvider(context);
        this.callback = new InterfaceC20368e() { // from class: com.expedia.hotels.infosite.details.gallery.grid.HotelGalleryGridViewHolder$callback$1
            @Override // com.squareup.picasso.InterfaceC20368e
            public void onError() {
                this.this$0.getPicasso().m59229c(this.this$0.getImageView());
                this.this$0.loadFailureCallback.onNext(Unit.f159932a);
            }

            @Override // com.squareup.picasso.InterfaceC20368e
            public void onSuccess() {
                this.this$0.getPicasso().m59229c(this.this$0.getImageView());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView imageView_delegate$lambda$0(HotelGalleryGridViewHolder hotelGalleryGridViewHolder) {
        return (ImageView) hotelGalleryGridViewHolder.root.findViewById(C15181R.id.hotel_gallery_grid_imageview);
    }

    private final void updateContDesc(HotelMedia media, int totalItemCount) {
        this.itemView.setContentDescription(IMediaExtensionsKt.getHotelContentDescriptionInGallery(media, this.stringSource, getBindingAdapterPosition(), totalItemCount));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        AccessibilityUtil.appendRoleContDesc(itemView, this.itemView.getContentDescription().toString(), C10001R.string.accessibility_cont_desc_role_button);
    }

    public final void bind(@NotNull HotelMedia media, int totalItemCount, boolean lowMemoryMode) {
        Intrinsics.checkNotNullParameter(media, "media");
        this.picasso.m59242p(media.getUrl(lowMemoryMode ? HotelMedia.Size.SMALL : HotelMedia.Size.getIdealGridSize())).m59282l(C15181R.color.gallery_grid_placeholder_color).m59278h(getImageView(), this.callback);
        updateContDesc(media, totalItemCount);
    }

    @NotNull
    public final InterfaceC20368e getCallback() {
        return this.callback;
    }

    public final ImageView getImageView() {
        return (ImageView) this.imageView.getValue();
    }

    public final C20383s getPicasso() {
        return this.picasso;
    }

    @NotNull
    public final View getRoot() {
        return this.root;
    }

    public final void setPicasso(C20383s c20383s) {
        this.picasso = c20383s;
    }

    public static /* synthetic */ void getImageView$annotations() {
    }

    public static /* synthetic */ void getPicasso$annotations() {
    }
}

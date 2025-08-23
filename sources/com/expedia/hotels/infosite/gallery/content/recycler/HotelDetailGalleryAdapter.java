package com.expedia.hotels.infosite.gallery.content.recycler;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.bitmaps.IMedia;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.gallery.data.ImageDownloadStatus;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: HotelDetailGalleryAdapter.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R%\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\b0\b0\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R%\u0010%\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010$0$0\u00178\u0006¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u001cR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryViewHolder;", "<init>", "()V", "", "Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;", "mediaList", "", "setMedia", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/expedia/hotels/infosite/gallery/content/recycler/HotelDetailGalleryViewHolder;I)V", "getItemCount", "()I", "Lvt3/b;", "kotlin.jvm.PlatformType", "galleryItemClickedSubject", "Lvt3/b;", "getGalleryItemClickedSubject", "()Lvt3/b;", "", "readAsButtonA11y", "Z", "getReadAsButtonA11y", "()Z", "setReadAsButtonA11y", "(Z)V", "Lcom/expedia/hotels/infosite/gallery/data/ImageDownloadStatus;", "imageDownloadStatusSubject", "getImageDownloadStatusSubject", "Ljava/util/List;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelDetailGalleryAdapter extends RecyclerView.AbstractC4670h<HotelDetailGalleryViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> galleryItemClickedSubject;

    @NotNull
    private final C78332b<ImageDownloadStatus> imageDownloadStatusSubject;

    @NotNull
    private List<? extends IMedia> mediaList;
    private boolean readAsButtonA11y;

    public HotelDetailGalleryAdapter() {
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.galleryItemClickedSubject = c78332bM246056c;
        this.readAsButtonA11y = true;
        C78332b<ImageDownloadStatus> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.imageDownloadStatusSubject = c78332bM246056c2;
        this.mediaList = C41063f.m123527n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateViewHolder$lambda$0(HotelDetailGalleryAdapter hotelDetailGalleryAdapter, View view) {
        hotelDetailGalleryAdapter.galleryItemClickedSubject.onNext(Unit.f159932a);
    }

    @NotNull
    public final C78332b<Unit> getGalleryItemClickedSubject() {
        return this.galleryItemClickedSubject;
    }

    @NotNull
    public final C78332b<ImageDownloadStatus> getImageDownloadStatusSubject() {
        return this.imageDownloadStatusSubject;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.mediaList.size();
    }

    public final boolean getReadAsButtonA11y() {
        return this.readAsButtonA11y;
    }

    public final void setMedia(@NotNull List<? extends IMedia> mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        this.mediaList = mediaList;
        notifyDataSetChanged();
    }

    public final void setReadAsButtonA11y(boolean z14) {
        this.readAsButtonA11y = z14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull HotelDetailGalleryViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getImageDownloadStatusSubject().subscribe(this.imageDownloadStatusSubject);
        holder.bind(this.mediaList.get(position), getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public HotelDetailGalleryViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C15181R.layout.hotel_detail_gallery_view_holder, parent, false);
        Intrinsics.m123812g(viewInflate);
        HotelDetailGalleryViewHolder hotelDetailGalleryViewHolder = new HotelDetailGalleryViewHolder(viewInflate);
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.infosite.gallery.content.recycler.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HotelDetailGalleryAdapter.onCreateViewHolder$lambda$0(this.f52692d, view);
            }
        });
        hotelDetailGalleryViewHolder.setReadAsButtonA11y(this.readAsButtonA11y);
        return hotelDetailGalleryViewHolder;
    }
}

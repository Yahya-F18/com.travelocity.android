package com.expedia.hotels.infosite.details.gallery.grid;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.bitmaps.HotelMedia;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: HotelGalleryGridAdapter.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0006R%\u0010!\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u00110\u00110\u001f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R%\u0010%\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\n0\n0\u001f8\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/gallery/grid/HotelGalleryGridAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/hotels/infosite/details/gallery/grid/HotelGalleryGridViewHolder;", "", "lowMemoryMode", "<init>", "(Z)V", "", "Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;", "mediaList", "", "setMedia", "(Ljava/util/List;)V", "forceLowMemory", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/hotels/infosite/details/gallery/grid/HotelGalleryGridViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/expedia/hotels/infosite/details/gallery/grid/HotelGalleryGridViewHolder;I)V", "getItemCount", "()I", "Z", "getLowMemoryMode", "()Z", "setLowMemoryMode", "Lvt3/b;", "kotlin.jvm.PlatformType", "selectedImagePosition", "Lvt3/b;", "getSelectedImagePosition", "()Lvt3/b;", "loadFailureCallback", "getLoadFailureCallback", "Ljava/util/List;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelGalleryGridAdapter extends RecyclerView.AbstractC4670h<HotelGalleryGridViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> loadFailureCallback;
    private boolean lowMemoryMode;

    @NotNull
    private List<? extends HotelMedia> mediaList;

    @NotNull
    private final C78332b<Integer> selectedImagePosition;

    public HotelGalleryGridAdapter() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(HotelGalleryGridAdapter hotelGalleryGridAdapter, int i14, View view) {
        hotelGalleryGridAdapter.selectedImagePosition.onNext(Integer.valueOf(i14));
    }

    public final void forceLowMemory() {
        this.lowMemoryMode = true;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.mediaList.size();
    }

    @NotNull
    public final C78332b<Unit> getLoadFailureCallback() {
        return this.loadFailureCallback;
    }

    public final boolean getLowMemoryMode() {
        return this.lowMemoryMode;
    }

    @NotNull
    public final C78332b<Integer> getSelectedImagePosition() {
        return this.selectedImagePosition;
    }

    public final void setLowMemoryMode(boolean z14) {
        this.lowMemoryMode = z14;
    }

    public final void setMedia(@NotNull List<? extends HotelMedia> mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        this.mediaList = mediaList;
        notifyDataSetChanged();
    }

    public HotelGalleryGridAdapter(boolean z14) {
        this.lowMemoryMode = z14;
        C78332b<Integer> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.selectedImagePosition = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.loadFailureCallback = c78332bM246056c2;
        this.mediaList = C41063f.m123527n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull HotelGalleryGridViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.mediaList.get(position), getItemCount(), this.lowMemoryMode);
        holder.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.infosite.details.gallery.grid.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HotelGalleryGridAdapter.onBindViewHolder$lambda$0(this.f52602d, position, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public HotelGalleryGridViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return HotelGalleryGridViewHolder.INSTANCE.create(parent, this.loadFailureCallback);
    }

    public /* synthetic */ HotelGalleryGridAdapter(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14);
    }
}

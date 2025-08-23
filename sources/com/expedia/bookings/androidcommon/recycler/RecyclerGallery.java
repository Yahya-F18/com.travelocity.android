package com.expedia.bookings.androidcommon.recycler;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSImageMissingDrawable;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.bitmaps.IMedia;
import com.expedia.bookings.androidcommon.bitmaps.PicassoTarget;
import com.expedia.bookings.androidcommon.bitmaps.VideoMedia;
import com.expedia.bookings.androidcommon.recycler.util.ComposeViewManager;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.android.p064ui.components.TextView;
import com.squareup.picasso.C20383s;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import jr3.C37921a;

/* loaded from: classes3.dex */
public class RecyclerGallery extends RecyclerView {
    public boolean canScroll;
    private boolean enableProgressBarOnImageViews;
    private IImageViewBitmapLoadedListener imageViewBitmapLoadedListener;
    private RecyclerAdapter mAdapter;
    private ColorFilter mColorFilter;
    private SpaceDecoration mDecoration;
    private A11yLinearLayoutManager mLayoutManager;
    private GalleryItemListener mListener;
    private GalleryItemScrollListener mScrollListener;
    public boolean showPhotoCount;

    public class A11yLinearLayoutManager extends LinearLayoutManager {
        private boolean canA11yScroll;

        public A11yLinearLayoutManager(Context context) {
            super(context);
            this.canA11yScroll = false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
        public boolean canScrollHorizontally() {
            return AccessibilityUtil.isTalkBackEnabled(RecyclerGallery.this.getContext()) ? this.canA11yScroll : RecyclerGallery.this.canScroll && super.canScrollHorizontally();
        }

        public void setCanA11yScroll(boolean z14) {
            this.canA11yScroll = z14;
        }
    }

    public interface GalleryItemListener {
        void onGalleryItemClicked(int i14, Object obj);
    }

    public interface GalleryItemScrollListener {
        void onGalleryItemScrolled(int i14);
    }

    public interface IImageViewBitmapLoadedListener {
        void onImageViewBitmapLoaded(int i14);
    }

    public class RecyclerAdapter extends RecyclerView.AbstractC4670h<RecyclerView.AbstractC4667e0> {
        private static final int IMAGE_TYPE = 0;
        private static final int VIDEO_TYPE = 1;
        private FrameLayout.LayoutParams mLayoutParams;
        private List<? extends IMedia> mMedia;

        public class GalleryVideoViewHolder extends RecyclerView.AbstractC4667e0 implements View.OnClickListener {
            public ComposeView mVideoView;

            public GalleryVideoViewHolder(View view) {
                super(view);
                this.mVideoView = (ComposeView) this.itemView.findViewById(C10001R.id.gallery_item_video_view);
                this.itemView.setOnClickListener(this);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RecyclerGallery.this.mListener != null) {
                    RecyclerGallery.this.mListener.onGalleryItemClicked(getAdapterPosition(), RecyclerAdapter.this.mMedia.get(getAdapterPosition()));
                }
            }
        }

        public class GalleryViewHolder extends RecyclerView.AbstractC4667e0 implements View.OnClickListener {
            public PicassoTarget callback;
            public RecyclerGalleryImageView mImageView;
            public TextView photoCountTextView;
            public UDSLoader udsLoader;

            public GalleryViewHolder(View view) {
                super(view);
                this.callback = new PicassoTarget() { // from class: com.expedia.bookings.androidcommon.recycler.RecyclerGallery.RecyclerAdapter.GalleryViewHolder.1
                    @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
                    public void onBitmapFailed(Drawable drawable) {
                        super.onBitmapFailed(drawable);
                        GalleryViewHolder.this.mImageView.setImageDrawable(drawable);
                        if (RecyclerGallery.this.enableProgressBarOnImageViews) {
                            GalleryViewHolder.this.udsLoader.setVisibility(8);
                        }
                    }

                    @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
                    public void onBitmapLoaded(Bitmap bitmap, C20383s.e eVar) {
                        super.onBitmapLoaded(bitmap, eVar);
                        if (RecyclerGallery.this.imageViewBitmapLoadedListener != null) {
                            RecyclerGallery.this.imageViewBitmapLoadedListener.onImageViewBitmapLoaded(GalleryViewHolder.this.getAdapterPosition());
                        }
                        GalleryViewHolder.this.mImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        GalleryViewHolder.this.mImageView.setBackgroundColor(0);
                        if (RecyclerGallery.this.enableProgressBarOnImageViews) {
                            GalleryViewHolder.this.udsLoader.setVisibility(8);
                        }
                        GalleryViewHolder.this.mImageView.setImageBitmap(bitmap);
                        GalleryViewHolder galleryViewHolder = GalleryViewHolder.this;
                        galleryViewHolder.mImageView.setColorFilter(RecyclerGallery.this.mColorFilter);
                    }

                    @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
                    public void onPrepareLoad(Drawable drawable) {
                        super.onPrepareLoad(drawable);
                        GalleryViewHolder.this.mImageView.setImageBitmap(null);
                    }
                };
                this.udsLoader = (UDSLoader) this.itemView.findViewById(C10001R.id.gallery_item_loader);
                this.photoCountTextView = (TextView) this.itemView.findViewById(C10001R.id.photo_count_textview);
                RecyclerGalleryImageView recyclerGalleryImageView = (RecyclerGalleryImageView) this.itemView.findViewById(C10001R.id.gallery_item_image_view);
                this.mImageView = recyclerGalleryImageView;
                recyclerGalleryImageView.setLayoutParams(RecyclerAdapter.this.mLayoutParams);
                this.mImageView.setTag(this.callback);
                this.mImageView.setOnClickListener(this);
            }

            public void bind() {
                if (RecyclerGallery.this.showPhotoCount) {
                    this.photoCountTextView.setVisibility(0);
                    this.photoCountTextView.setText(C37921a.m113651c(RecyclerGallery.this.getContext(), C10001R.string.gallery_photo_count_TEMPLATE).m113662l(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, String.valueOf(getAdapterPosition() + 1)).m113662l("count", String.valueOf(RecyclerAdapter.this.getItemCount())).m113657b().toString());
                } else {
                    this.photoCountTextView.setVisibility(8);
                }
                updateContDesc();
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RecyclerGallery.this.mListener != null) {
                    RecyclerGallery.this.mListener.onGalleryItemClicked(getAdapterPosition(), RecyclerAdapter.this.mMedia.get(getAdapterPosition()));
                }
            }

            public void updateContDesc() {
                if (RecyclerGallery.this.useCollapsedGalleryContDesc()) {
                    this.itemView.setContentDescription(RecyclerGallery.this.getContext().getString(C10001R.string.gallery_cont_desc));
                } else {
                    String description = ((IMedia) RecyclerAdapter.this.mMedia.get(getAdapterPosition())).getDescription();
                    this.itemView.setContentDescription(description != null ? C37921a.m113651c(RecyclerGallery.this.getContext(), C10001R.string.gallery_photo_count_plus_description_cont_desc_TEMPLATE).m113662l(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, String.valueOf(getAdapterPosition() + 1)).m113662l("count", String.valueOf(RecyclerAdapter.this.getItemCount())).m113662l("api_description", description).m113657b().toString() : C37921a.m113651c(RecyclerGallery.this.getContext(), C10001R.string.gallery_photo_count_cont_desc_TEMPLATE).m113662l(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, String.valueOf(getAdapterPosition() + 1)).m113662l("count", String.valueOf(RecyclerAdapter.this.getItemCount())).m113657b().toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void replaceWith(List<? extends IMedia> list) {
            this.mMedia = list;
            notifyDataSetChanged();
        }

        private void setWidth() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Point displaySize = DeviceUtils.getDisplaySize(RecyclerGallery.this.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
            this.mLayoutParams = layoutParams;
            layoutParams.width = displaySize.x;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        public int getItemCount() {
            return this.mMedia.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        public int getItemViewType(int i14) {
            IMedia iMedia = this.mMedia.get(i14);
            return ((iMedia instanceof VideoMedia) && ((VideoMedia) iMedia).isVideo()) ? 1 : 0;
        }

        public void onBindImageViewHolder(GalleryViewHolder galleryViewHolder, int i14) {
            IMedia iMedia = this.mMedia.get(i14);
            if (RecyclerGallery.this.enableProgressBarOnImageViews) {
                galleryViewHolder.udsLoader.setVisibility(0);
            }
            if (iMedia.getIsPlaceHolder()) {
                galleryViewHolder.callback.onBitmapFailed(new UDSImageMissingDrawable(galleryViewHolder.mImageView.getContext()));
            } else {
                iMedia.loadImage(galleryViewHolder.mImageView, galleryViewHolder.callback, null);
            }
            galleryViewHolder.bind();
        }

        public void onBindVideoViewHolder(GalleryVideoViewHolder galleryVideoViewHolder, int i14) {
            IMedia iMedia = this.mMedia.get(i14);
            galleryVideoViewHolder.mVideoView.setVisibility(0);
            galleryVideoViewHolder.mVideoView.setContentDescription(iMedia.getDescription());
            ComposeViewManager.INSTANCE.setComposableContent(galleryVideoViewHolder.mVideoView, ((VideoMedia) iMedia).loadVideo());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        public void onBindViewHolder(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) {
            if (abstractC4667e0 instanceof GalleryVideoViewHolder) {
                onBindVideoViewHolder((GalleryVideoViewHolder) abstractC4667e0, i14);
            } else {
                onBindImageViewHolder((GalleryViewHolder) abstractC4667e0, i14);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup viewGroup, int i14) {
            if (i14 == 1) {
                return new GalleryVideoViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C10001R.layout.gallery_video, viewGroup, false));
            }
            GalleryViewHolder galleryViewHolder = new GalleryViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C10001R.layout.gallery_image, viewGroup, false));
            galleryViewHolder.itemView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.expedia.bookings.androidcommon.recycler.RecyclerGallery.RecyclerAdapter.1
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    if (RecyclerGallery.this.useCollapsedGalleryContDesc()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, RecyclerGallery.this.getContext().getString(C10001R.string.collapsed_gallery_photo_click_cont_desc)));
                    }
                }
            });
            return galleryViewHolder;
        }

        private RecyclerAdapter(List<? extends IMedia> list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.mMedia = list;
            setWidth();
        }
    }

    public class SpaceDecoration extends RecyclerView.AbstractC4677o {
        private int mPadding = 0;

        public SpaceDecoration() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C4659a0 c4659a0) {
            int i14 = this.mPadding;
            rect.left = i14;
            rect.right = i14;
            rect.top = 0;
            rect.bottom = 0;
            if (recyclerView.getChildAdapterPosition(view) == 0) {
                rect.left = 0;
            } else if (recyclerView.getChildAdapterPosition(view) == recyclerView.getAdapter().getItemCount() - 1) {
                rect.right = 0;
            }
        }
    }

    public RecyclerGallery(Context context) {
        super(context);
        this.showPhotoCount = true;
        this.canScroll = true;
        this.enableProgressBarOnImageViews = false;
        this.mColorFilter = null;
    }

    private int getScrollDistance(View view, int i14) {
        return view.getLeft();
    }

    private void initViews() {
        SpaceDecoration spaceDecoration = new SpaceDecoration();
        this.mDecoration = spaceDecoration;
        addItemDecoration(spaceDecoration);
        if ("robolectric".equals(Build.FINGERPRINT)) {
            this.mLayoutManager = new A11yLinearLayoutManager(getContext());
        } else {
            this.mLayoutManager = new A11yLinearLayoutManager(getContext()) { // from class: com.expedia.bookings.androidcommon.recycler.RecyclerGallery.1
                @Override // androidx.recyclerview.widget.LinearLayoutManager
                public int getExtraLayoutSpace(RecyclerView.C4659a0 c4659a0) {
                    if (c4659a0.m22201d()) {
                        return DeviceUtils.getScreenSize(RecyclerGallery.this.getContext()).x;
                    }
                    return 0;
                }
            };
        }
        this.mLayoutManager.setOrientation(0);
        setLayoutManager(this.mLayoutManager);
        RecyclerAdapter recyclerAdapter = new RecyclerAdapter(new ArrayList());
        this.mAdapter = recyclerAdapter;
        setAdapter(recyclerAdapter);
    }

    private void snapTo(int i14) {
        int iFindLastVisibleItemPosition;
        View viewFindViewByPosition;
        int leftDecorationWidth;
        if (i14 < 0) {
            iFindLastVisibleItemPosition = this.mLayoutManager.findFirstVisibleItemPosition();
            viewFindViewByPosition = this.mLayoutManager.findViewByPosition(iFindLastVisibleItemPosition);
            if (viewFindViewByPosition == null) {
                return;
            }
            viewFindViewByPosition.sendAccessibilityEvent(8);
            leftDecorationWidth = this.mLayoutManager.getRightDecorationWidth(viewFindViewByPosition);
        } else {
            iFindLastVisibleItemPosition = this.mLayoutManager.findLastVisibleItemPosition();
            viewFindViewByPosition = this.mLayoutManager.findViewByPosition(iFindLastVisibleItemPosition);
            if (viewFindViewByPosition == null) {
                return;
            }
            viewFindViewByPosition.sendAccessibilityEvent(8);
            leftDecorationWidth = this.mLayoutManager.getLeftDecorationWidth(viewFindViewByPosition);
        }
        GalleryItemScrollListener galleryItemScrollListener = this.mScrollListener;
        if (galleryItemScrollListener != null) {
            galleryItemScrollListener.onGalleryItemScrolled(iFindLastVisibleItemPosition);
        }
        smoothScrollBy(getScrollDistance(viewFindViewByPosition, leftDecorationWidth), 0);
    }

    public void addImageViewCreatedListener(IImageViewBitmapLoadedListener iImageViewBitmapLoadedListener) {
        this.imageViewBitmapLoadedListener = iImageViewBitmapLoadedListener;
    }

    public boolean canA11yScroll() {
        return this.mLayoutManager.canA11yScroll;
    }

    public void enableProgressBarOnImageViews(boolean z14) {
        this.enableProgressBarOnImageViews = z14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int i14, int i15) {
        snapTo(i14);
        return true;
    }

    public int getSelectedItem() {
        if (this.mLayoutManager == null || getChildCount() <= 0) {
            return -1;
        }
        int iFindFirstCompletelyVisibleItemPosition = this.mLayoutManager.findFirstCompletelyVisibleItemPosition();
        return iFindFirstCompletelyVisibleItemPosition == -1 ? this.mLayoutManager.findFirstVisibleItemPosition() : iFindFirstCompletelyVisibleItemPosition;
    }

    public RecyclerAdapter.GalleryViewHolder getSelectedViewHolder() {
        RecyclerView.AbstractC4667e0 abstractC4667e0FindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(getSelectedItem());
        if (abstractC4667e0FindViewHolderForAdapterPosition != null) {
            return (RecyclerAdapter.GalleryViewHolder) abstractC4667e0FindViewHolderForAdapterPosition;
        }
        return null;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        initViews();
    }

    public void setCanA11yScroll(boolean z14) {
        this.mLayoutManager.setCanA11yScroll(z14);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.mColorFilter = colorFilter;
    }

    public void setDataSource(List<? extends IMedia> list) {
        this.mAdapter.replaceWith(list);
    }

    public void setOnItemChangeListener(GalleryItemScrollListener galleryItemScrollListener) {
        this.mScrollListener = galleryItemScrollListener;
    }

    public void setOnItemClickListener(GalleryItemListener galleryItemListener) {
        this.mListener = galleryItemListener;
    }

    public boolean useCollapsedGalleryContDesc() {
        return false;
    }

    public RecyclerGallery(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.showPhotoCount = true;
        this.canScroll = true;
        this.enableProgressBarOnImageViews = false;
        this.mColorFilter = null;
    }

    public RecyclerGallery(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.showPhotoCount = true;
        this.canScroll = true;
        this.enableProgressBarOnImageViews = false;
        this.mColorFilter = null;
    }
}

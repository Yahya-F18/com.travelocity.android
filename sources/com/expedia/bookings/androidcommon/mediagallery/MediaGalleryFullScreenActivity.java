package com.expedia.bookings.androidcommon.mediagallery;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.databinding.ActivityMediaGalleryFullScreenBinding;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogDisplayState;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expediagroup.egds.components.core.views.EGDSButton;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import j23.AbstractC36062d;
import j23.C36070l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
import k33.InterfaceC38668f;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;

/* compiled from: MediaGalleryFullScreenActivity.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010&¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryFullScreenActivity;", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogActivity;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryData;", "getMediaData", "()Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryData;", "", "getCarouselHeight", "()I", "mediaGalleryData", "Lj23/d$f0;", "getCarousel", "(Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryData;)Lj23/d$f0;", "pos", "", "description", "totalImages", "", "setImagePositionAndDescription", "(ILjava/lang/String;I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/expedia/bookings/androidcommon/databinding/ActivityMediaGalleryFullScreenBinding;", "binding", "Lcom/expedia/bookings/androidcommon/databinding/ActivityMediaGalleryFullScreenBinding;", "Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryViewModel;", "viewModel", "Lj23/l;", "egComponentsRecyclerViewAdapter", "Lj23/l;", "prevButtonAccessibilityText", "Ljava/lang/String;", "nextButtonAccessibilityText", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MediaGalleryFullScreenActivity extends UDSFullScreenDialogActivity {

    @NotNull
    public static final String IMAGES_LIST = "IMAGES_LIST";

    @NotNull
    public static final String NEXT_BUTTON_TEXT = "NEXT_BUTTON_TEXT";

    @NotNull
    public static final String PREV_BUTTON_TEXT = "PREV_BUTTON_TEXT";

    @NotNull
    public static final String START_INDEX = "START_INDEX";
    private ActivityMediaGalleryFullScreenBinding binding;

    @NotNull
    private final C36070l egComponentsRecyclerViewAdapter = new C36070l(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    private String nextButtonAccessibilityText;
    private String prevButtonAccessibilityText;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: MediaGalleryFullScreenActivity.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryFullScreenActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "mediaGalleryData", "Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryData;", MediaGalleryFullScreenActivity.IMAGES_LIST, "", MediaGalleryFullScreenActivity.START_INDEX, MediaGalleryFullScreenActivity.PREV_BUTTON_TEXT, MediaGalleryFullScreenActivity.NEXT_BUTTON_TEXT, "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull MediaGalleryData mediaGalleryData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mediaGalleryData, "mediaGalleryData");
            Intent intent = new Intent(context, (Class<?>) MediaGalleryFullScreenActivity.class);
            intent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.DARK_WITH_INLINED_TOOLBAR);
            intent.putParcelableArrayListExtra(MediaGalleryFullScreenActivity.IMAGES_LIST, (ArrayList) CollectionsKt.m123344m1(mediaGalleryData.getImages(), new ArrayList()));
            intent.putExtra(MediaGalleryFullScreenActivity.START_INDEX, mediaGalleryData.getStartIndex());
            intent.putExtra(MediaGalleryFullScreenActivity.PREV_BUTTON_TEXT, mediaGalleryData.getPrevButtonAccessibilityText());
            intent.putExtra(MediaGalleryFullScreenActivity.NEXT_BUTTON_TEXT, mediaGalleryData.getNextButtonAccessibilityText());
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaGalleryFullScreenActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(MediaGalleryViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.androidcommon.mediagallery.MediaGalleryFullScreenActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.bookings.androidcommon.mediagallery.MediaGalleryFullScreenActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.androidcommon.mediagallery.MediaGalleryFullScreenActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    private final AbstractC36062d.GalleryCarousel getCarousel(final MediaGalleryData mediaGalleryData) throws Resources.NotFoundException {
        List<MediaGalleryImage> images = mediaGalleryData.getImages();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(images, 10));
        Iterator<T> it = images.iterator();
        while (it.hasNext()) {
            arrayList.add(((MediaGalleryImage) it.next()).getEgcImage());
        }
        int carouselHeight = getCarouselHeight();
        InterfaceC38668f interfaceC38668f = new InterfaceC38668f() { // from class: com.expedia.bookings.androidcommon.mediagallery.MediaGalleryFullScreenActivity.getCarousel.2
            @Override // k33.InterfaceC38668f
            public void onPageScrolled(int pos) {
                if (1 > pos || pos > mediaGalleryData.getImages().size()) {
                    if (mediaGalleryData.getImages().size() == 1) {
                        this.setImagePositionAndDescription(1, mediaGalleryData.getImages().get(0).getDescription(), mediaGalleryData.getImages().size());
                    }
                } else {
                    int i14 = pos - 1;
                    this.setImagePositionAndDescription(pos, mediaGalleryData.getImages().get(i14).getDescription(), mediaGalleryData.getImages().size());
                    this.getViewModel().updateCurrentPos(i14);
                }
            }
        };
        ActivityMediaGalleryFullScreenBinding activityMediaGalleryFullScreenBinding = this.binding;
        ActivityMediaGalleryFullScreenBinding activityMediaGalleryFullScreenBinding2 = null;
        if (activityMediaGalleryFullScreenBinding == null) {
            Intrinsics.m123828w("binding");
            activityMediaGalleryFullScreenBinding = null;
        }
        EGDSButton eGDSButton = activityMediaGalleryFullScreenBinding.mediaGalleryPreviousButton;
        ActivityMediaGalleryFullScreenBinding activityMediaGalleryFullScreenBinding3 = this.binding;
        if (activityMediaGalleryFullScreenBinding3 == null) {
            Intrinsics.m123828w("binding");
        } else {
            activityMediaGalleryFullScreenBinding2 = activityMediaGalleryFullScreenBinding3;
        }
        return new AbstractC36062d.GalleryCarousel(new MediaGalleryCarouselViewModel(arrayList, Integer.valueOf(carouselHeight), activityMediaGalleryFullScreenBinding2.mediaGalleryNextButton, eGDSButton, mediaGalleryData.getStartIndex(), interfaceC38668f, this.nextButtonAccessibilityText, this.prevButtonAccessibilityText));
    }

    private final int getCarouselHeight() throws Resources.NotFoundException {
        int statusBarHeight;
        int statusBarHeight2;
        if (getResources().getConfiguration().orientation == 1) {
            statusBarHeight = (((DeviceUtils.getScreenSize(this).y - C10637Ui.getStatusBarHeight(this)) - getResources().getDimensionPixelSize(C18515R.dimen.button__paging__sizing_height)) - getResources().getDimensionPixelSize(C10001R.dimen.bottom_guideline_end_distance)) - getResources().getDimensionPixelSize(C18515R.dimen.toolbar__sizing_height);
            statusBarHeight2 = getResources().getDimensionPixelSize(C10001R.dimen.media_gallery_image_margin);
        } else {
            statusBarHeight = DeviceUtils.getScreenSize(this).y;
            statusBarHeight2 = C10637Ui.getStatusBarHeight(this);
        }
        return statusBarHeight - statusBarHeight2;
    }

    private final MediaGalleryData getMediaData() {
        if (!getViewModel().getMediaDataInitialized()) {
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            ArrayList parcelableArrayListExtra = Build.VERSION.SDK_INT >= 33 ? intent.getParcelableArrayListExtra(IMAGES_LIST, MediaGalleryImage.class) : intent.getParcelableArrayListExtra(IMAGES_LIST);
            List listQ1 = parcelableArrayListExtra != null ? CollectionsKt.m123352q1(parcelableArrayListExtra) : null;
            if (listQ1 == null) {
                listQ1 = C41063f.m123527n();
            }
            getViewModel().setMediaGalleryData(new MediaGalleryData(listQ1, getIntent().getIntExtra(START_INDEX, 0), getIntent().getStringExtra(PREV_BUTTON_TEXT), getIntent().getStringExtra(NEXT_BUTTON_TEXT)));
        }
        return getViewModel().getMediaData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaGalleryViewModel getViewModel() {
        return (MediaGalleryViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setImagePositionAndDescription(int pos, String description, int totalImages) {
        ActivityMediaGalleryFullScreenBinding activityMediaGalleryFullScreenBinding = this.binding;
        ActivityMediaGalleryFullScreenBinding activityMediaGalleryFullScreenBinding2 = null;
        if (activityMediaGalleryFullScreenBinding == null) {
            Intrinsics.m123828w("binding");
            activityMediaGalleryFullScreenBinding = null;
        }
        activityMediaGalleryFullScreenBinding.mediaGalleryImagePosition.setText(C37921a.m113651c(this, C10001R.string.gallery_photo_count_TEMPLATE).m113662l(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, String.valueOf(pos)).m113661k("count", totalImages).m113657b().toString());
        ActivityMediaGalleryFullScreenBinding activityMediaGalleryFullScreenBinding3 = this.binding;
        if (activityMediaGalleryFullScreenBinding3 == null) {
            Intrinsics.m123828w("binding");
        } else {
            activityMediaGalleryFullScreenBinding2 = activityMediaGalleryFullScreenBinding3;
        }
        activityMediaGalleryFullScreenBinding2.mediaGalleryImageDescription.setText(description);
    }

    @Override // com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMediaGalleryFullScreenBinding activityMediaGalleryFullScreenBindingInflate = ActivityMediaGalleryFullScreenBinding.inflate(getLayoutInflater());
        this.binding = activityMediaGalleryFullScreenBindingInflate;
        ActivityMediaGalleryFullScreenBinding activityMediaGalleryFullScreenBinding = null;
        if (activityMediaGalleryFullScreenBindingInflate == null) {
            Intrinsics.m123828w("binding");
            activityMediaGalleryFullScreenBindingInflate = null;
        }
        ConstraintLayout root = activityMediaGalleryFullScreenBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        ActivityMediaGalleryFullScreenBinding activityMediaGalleryFullScreenBinding2 = this.binding;
        if (activityMediaGalleryFullScreenBinding2 == null) {
            Intrinsics.m123828w("binding");
            activityMediaGalleryFullScreenBinding2 = null;
        }
        activityMediaGalleryFullScreenBinding2.mediaGalleryImages.setLayoutManager(new LinearLayoutManager(this) { // from class: com.expedia.bookings.androidcommon.mediagallery.MediaGalleryFullScreenActivity.onCreate.1
            {
                super(this);
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
            public boolean canScrollVertically() {
                return false;
            }
        });
        ActivityMediaGalleryFullScreenBinding activityMediaGalleryFullScreenBinding3 = this.binding;
        if (activityMediaGalleryFullScreenBinding3 == null) {
            Intrinsics.m123828w("binding");
        } else {
            activityMediaGalleryFullScreenBinding = activityMediaGalleryFullScreenBinding3;
        }
        activityMediaGalleryFullScreenBinding.mediaGalleryImages.setAdapter(this.egComponentsRecyclerViewAdapter);
        this.prevButtonAccessibilityText = getIntent().getStringExtra(PREV_BUTTON_TEXT);
        this.nextButtonAccessibilityText = getIntent().getStringExtra(NEXT_BUTTON_TEXT);
        this.egComponentsRecyclerViewAdapter.submitList(C41062e.m123518e(getCarousel(getMediaData())));
    }
}

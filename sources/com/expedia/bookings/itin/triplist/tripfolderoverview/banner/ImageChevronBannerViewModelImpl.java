package com.expedia.bookings.itin.triplist.tripfolderoverview.banner;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.expedia.android.design.C9671R;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.deeplink.DeepLinkHandlerUtil;
import com.expedia.bookings.itin.tripstore.data.AttachCardAction;
import com.expedia.bookings.itin.tripstore.data.AttachCardContent;
import com.expedia.bookings.itin.tripstore.data.AttachCardTemplate;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageChevronBannerViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010$\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020 8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b!\u0010\"¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerViewModelImpl;", "Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerViewModel;", "attachCardContent", "Lcom/expedia/bookings/itin/tripstore/data/AttachCardContent;", "action", "Lcom/expedia/bookings/itin/tripstore/data/AttachCardAction;", "dependencySource", "Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerDependencySource;", "trackingCompletion", "Lkotlin/Function0;", "", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/AttachCardContent;Lcom/expedia/bookings/itin/tripstore/data/AttachCardAction;Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerDependencySource;Lkotlin/jvm/functions/Function0;)V", "getAttachCardContent", "()Lcom/expedia/bookings/itin/tripstore/data/AttachCardContent;", "bannerType", "Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplate;", "getBannerType", "()Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplate;", "leftIconDrawable", "Landroid/graphics/drawable/Drawable;", "getLeftIconDrawable", "()Landroid/graphics/drawable/Drawable;", "fallbackDrawable", "getFallbackDrawable", "shouldUseFallbackImage", "", "getShouldUseFallbackImage", "()Z", "shouldUseFallbackImage$delegate", "Lkotlin/Lazy;", "contentDescription", "", "getContentDescription", "()Ljava/lang/String;", "contentDescription$delegate", "handleClick", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ImageChevronBannerViewModelImpl implements ImageChevronBannerViewModel {
    public static final int $stable = 8;

    @NotNull
    private final AttachCardAction action;

    @NotNull
    private final AttachCardContent attachCardContent;

    @NotNull
    private final AttachCardTemplate bannerType;

    /* renamed from: contentDescription$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy contentDescription;

    @NotNull
    private final ImageChevronBannerDependencySource dependencySource;
    private final Drawable fallbackDrawable;
    private final Drawable leftIconDrawable;

    /* renamed from: shouldUseFallbackImage$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shouldUseFallbackImage;

    @NotNull
    private final Function0<Unit> trackingCompletion;

    public ImageChevronBannerViewModelImpl(@NotNull AttachCardContent attachCardContent, @NotNull AttachCardAction action, @NotNull ImageChevronBannerDependencySource dependencySource, @NotNull Function0<Unit> trackingCompletion) {
        Intrinsics.checkNotNullParameter(attachCardContent, "attachCardContent");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dependencySource, "dependencySource");
        Intrinsics.checkNotNullParameter(trackingCompletion, "trackingCompletion");
        this.attachCardContent = attachCardContent;
        this.action = action;
        this.dependencySource = dependencySource;
        this.trackingCompletion = trackingCompletion;
        this.bannerType = AttachCardTemplate.IMG_CHEVRON;
        this.leftIconDrawable = dependencySource.getResourceFetcher().drawable(C9867R.drawable.icon_add_on_xl);
        this.fallbackDrawable = dependencySource.getNamedDrawableFinder().getIconDrawableFromName(getAttachCardContent().getIconToken());
        this.shouldUseFallbackImage = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.itin.triplist.tripfolderoverview.banner.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ImageChevronBannerViewModelImpl.shouldUseFallbackImage_delegate$lambda$0(this.f48569d));
            }
        });
        this.contentDescription = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.itin.triplist.tripfolderoverview.banner.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ImageChevronBannerViewModelImpl.contentDescription_delegate$lambda$1(this.f48570d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String contentDescription_delegate$lambda$1(ImageChevronBannerViewModelImpl imageChevronBannerViewModelImpl) {
        return imageChevronBannerViewModelImpl.dependencySource.getStringSource().fetchWithPhrase(C9671R.string.accessibility_cont_desc_role_button_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("button_label", imageChevronBannerViewModelImpl.getAttachCardContent().getTitle() + " " + imageChevronBannerViewModelImpl.getAttachCardContent().getText() + TypeaheadConstants.DOT_VALUE)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldUseFallbackImage_delegate$lambda$0(ImageChevronBannerViewModelImpl imageChevronBannerViewModelImpl) {
        return imageChevronBannerViewModelImpl.getLeftIconDrawable() == null || !imageChevronBannerViewModelImpl.dependencySource.getBaseFeatureConfigurationInterface().getShouldShowMIPIcon();
    }

    @Override // com.expedia.bookings.itin.triplist.tripfolderoverview.banner.BannerViewModel
    @NotNull
    public AttachCardContent getAttachCardContent() {
        return this.attachCardContent;
    }

    @Override // com.expedia.bookings.itin.triplist.tripfolderoverview.banner.BannerViewModel
    @NotNull
    public AttachCardTemplate getBannerType() {
        return this.bannerType;
    }

    @Override // com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerViewModel
    @NotNull
    public String getContentDescription() {
        return (String) this.contentDescription.getValue();
    }

    @Override // com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerViewModel
    public Drawable getFallbackDrawable() {
        return this.fallbackDrawable;
    }

    @Override // com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerViewModel
    public Drawable getLeftIconDrawable() {
        return this.leftIconDrawable;
    }

    @Override // com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerViewModel
    public boolean getShouldUseFallbackImage() {
        return ((Boolean) this.shouldUseFallbackImage.getValue()).booleanValue();
    }

    @Override // com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerViewModel
    public void handleClick() {
        this.trackingCompletion.invoke();
        Uri uri = this.dependencySource.getUriProvider().parse(this.action.getUrl());
        DeepLinkHandlerUtil deepLinkHandler = this.dependencySource.getDeepLinkHandler();
        String scheme = uri.getScheme();
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        DeepLinkHandlerUtil.parseAndRouteDeeplink$default(deepLinkHandler, scheme, string, null, false, null, false, 44, null);
    }
}

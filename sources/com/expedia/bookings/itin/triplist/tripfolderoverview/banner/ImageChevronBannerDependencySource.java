package com.expedia.bookings.itin.triplist.tripfolderoverview.banner;

import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.deeplink.DeepLinkHandlerUtil;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageChevronBannerDependencySource.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerDependencySource;", "", "namedDrawableFinder", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "resourceFetcher", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "baseFeatureConfigurationInterface", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "uriProvider", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "deepLinkHandler", "Lcom/expedia/bookings/deeplink/DeepLinkHandlerUtil;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/deeplink/DeepLinkHandlerUtil;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "getNamedDrawableFinder", "()Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "getResourceFetcher", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "getBaseFeatureConfigurationInterface", "()Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "getUriProvider", "()Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "getDeepLinkHandler", "()Lcom/expedia/bookings/deeplink/DeepLinkHandlerUtil;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ImageChevronBannerDependencySource {
    public static final int $stable = 8;

    @NotNull
    private final BaseFeatureConfigurationInterface baseFeatureConfigurationInterface;

    @NotNull
    private final DeepLinkHandlerUtil deepLinkHandler;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;

    @NotNull
    private final IFetchResources resourceFetcher;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final UriProvider uriProvider;

    public ImageChevronBannerDependencySource(@NotNull NamedDrawableFinder namedDrawableFinder, @NotNull IFetchResources resourceFetcher, @NotNull BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, @NotNull UriProvider uriProvider, @NotNull DeepLinkHandlerUtil deepLinkHandler, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(resourceFetcher, "resourceFetcher");
        Intrinsics.checkNotNullParameter(baseFeatureConfigurationInterface, "baseFeatureConfigurationInterface");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(deepLinkHandler, "deepLinkHandler");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.namedDrawableFinder = namedDrawableFinder;
        this.resourceFetcher = resourceFetcher;
        this.baseFeatureConfigurationInterface = baseFeatureConfigurationInterface;
        this.uriProvider = uriProvider;
        this.deepLinkHandler = deepLinkHandler;
        this.stringSource = stringSource;
    }

    public static /* synthetic */ ImageChevronBannerDependencySource copy$default(ImageChevronBannerDependencySource imageChevronBannerDependencySource, NamedDrawableFinder namedDrawableFinder, IFetchResources iFetchResources, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, UriProvider uriProvider, DeepLinkHandlerUtil deepLinkHandlerUtil, StringSource stringSource, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            namedDrawableFinder = imageChevronBannerDependencySource.namedDrawableFinder;
        }
        if ((i14 & 2) != 0) {
            iFetchResources = imageChevronBannerDependencySource.resourceFetcher;
        }
        if ((i14 & 4) != 0) {
            baseFeatureConfigurationInterface = imageChevronBannerDependencySource.baseFeatureConfigurationInterface;
        }
        if ((i14 & 8) != 0) {
            uriProvider = imageChevronBannerDependencySource.uriProvider;
        }
        if ((i14 & 16) != 0) {
            deepLinkHandlerUtil = imageChevronBannerDependencySource.deepLinkHandler;
        }
        if ((i14 & 32) != 0) {
            stringSource = imageChevronBannerDependencySource.stringSource;
        }
        DeepLinkHandlerUtil deepLinkHandlerUtil2 = deepLinkHandlerUtil;
        StringSource stringSource2 = stringSource;
        return imageChevronBannerDependencySource.copy(namedDrawableFinder, iFetchResources, baseFeatureConfigurationInterface, uriProvider, deepLinkHandlerUtil2, stringSource2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final NamedDrawableFinder getNamedDrawableFinder() {
        return this.namedDrawableFinder;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final IFetchResources getResourceFetcher() {
        return this.resourceFetcher;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final BaseFeatureConfigurationInterface getBaseFeatureConfigurationInterface() {
        return this.baseFeatureConfigurationInterface;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final UriProvider getUriProvider() {
        return this.uriProvider;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final DeepLinkHandlerUtil getDeepLinkHandler() {
        return this.deepLinkHandler;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final ImageChevronBannerDependencySource copy(@NotNull NamedDrawableFinder namedDrawableFinder, @NotNull IFetchResources resourceFetcher, @NotNull BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, @NotNull UriProvider uriProvider, @NotNull DeepLinkHandlerUtil deepLinkHandler, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(resourceFetcher, "resourceFetcher");
        Intrinsics.checkNotNullParameter(baseFeatureConfigurationInterface, "baseFeatureConfigurationInterface");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(deepLinkHandler, "deepLinkHandler");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return new ImageChevronBannerDependencySource(namedDrawableFinder, resourceFetcher, baseFeatureConfigurationInterface, uriProvider, deepLinkHandler, stringSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageChevronBannerDependencySource)) {
            return false;
        }
        ImageChevronBannerDependencySource imageChevronBannerDependencySource = (ImageChevronBannerDependencySource) other;
        return Intrinsics.m123810e(this.namedDrawableFinder, imageChevronBannerDependencySource.namedDrawableFinder) && Intrinsics.m123810e(this.resourceFetcher, imageChevronBannerDependencySource.resourceFetcher) && Intrinsics.m123810e(this.baseFeatureConfigurationInterface, imageChevronBannerDependencySource.baseFeatureConfigurationInterface) && Intrinsics.m123810e(this.uriProvider, imageChevronBannerDependencySource.uriProvider) && Intrinsics.m123810e(this.deepLinkHandler, imageChevronBannerDependencySource.deepLinkHandler) && Intrinsics.m123810e(this.stringSource, imageChevronBannerDependencySource.stringSource);
    }

    @NotNull
    public final BaseFeatureConfigurationInterface getBaseFeatureConfigurationInterface() {
        return this.baseFeatureConfigurationInterface;
    }

    @NotNull
    public final DeepLinkHandlerUtil getDeepLinkHandler() {
        return this.deepLinkHandler;
    }

    @NotNull
    public final NamedDrawableFinder getNamedDrawableFinder() {
        return this.namedDrawableFinder;
    }

    @NotNull
    public final IFetchResources getResourceFetcher() {
        return this.resourceFetcher;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final UriProvider getUriProvider() {
        return this.uriProvider;
    }

    public int hashCode() {
        return (((((((((this.namedDrawableFinder.hashCode() * 31) + this.resourceFetcher.hashCode()) * 31) + this.baseFeatureConfigurationInterface.hashCode()) * 31) + this.uriProvider.hashCode()) * 31) + this.deepLinkHandler.hashCode()) * 31) + this.stringSource.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageChevronBannerDependencySource(namedDrawableFinder=" + this.namedDrawableFinder + ", resourceFetcher=" + this.resourceFetcher + ", baseFeatureConfigurationInterface=" + this.baseFeatureConfigurationInterface + ", uriProvider=" + this.uriProvider + ", deepLinkHandler=" + this.deepLinkHandler + ", stringSource=" + this.stringSource + ")";
    }
}

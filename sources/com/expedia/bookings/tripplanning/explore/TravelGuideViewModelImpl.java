package com.expedia.bookings.tripplanning.explore;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.shared.data.DrawableProvider;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelGuideViewModel.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÂ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\bHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/explore/TravelGuideViewModelImpl;", "Lcom/expedia/bookings/tripplanning/explore/TravelGuideViewModel;", "title", "", NotificationMessage.NOTIF_KEY_SUB_TITLE, "drawableProvider", "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "contentDescription", "", "url", "deepLinkIntentFactory", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;)V", "getTitle", "()Ljava/lang/CharSequence;", "getSubtitle", "getDrawableProvider", "()Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "getContentDescription", "()Ljava/lang/String;", "getUrl", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final /* data */ class TravelGuideViewModelImpl implements TravelGuideViewModel {
    public static final int $stable = 8;

    @NotNull
    private final String contentDescription;

    @NotNull
    private final DeepLinkIntentFactory deepLinkIntentFactory;

    @NotNull
    private final DrawableProvider drawableProvider;

    @NotNull
    private final CharSequence subtitle;

    @NotNull
    private final CharSequence title;

    @NotNull
    private final String url;

    public TravelGuideViewModelImpl(@NotNull CharSequence title, @NotNull CharSequence subtitle, @NotNull DrawableProvider drawableProvider, @NotNull String contentDescription, @NotNull String url, @NotNull DeepLinkIntentFactory deepLinkIntentFactory) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(drawableProvider, "drawableProvider");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        this.title = title;
        this.subtitle = subtitle;
        this.drawableProvider = drawableProvider;
        this.contentDescription = contentDescription;
        this.url = url;
        this.deepLinkIntentFactory = deepLinkIntentFactory;
    }

    /* renamed from: component6, reason: from getter */
    private final DeepLinkIntentFactory getDeepLinkIntentFactory() {
        return this.deepLinkIntentFactory;
    }

    public static /* synthetic */ TravelGuideViewModelImpl copy$default(TravelGuideViewModelImpl travelGuideViewModelImpl, CharSequence charSequence, CharSequence charSequence2, DrawableProvider drawableProvider, String str, String str2, DeepLinkIntentFactory deepLinkIntentFactory, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charSequence = travelGuideViewModelImpl.title;
        }
        if ((i14 & 2) != 0) {
            charSequence2 = travelGuideViewModelImpl.subtitle;
        }
        if ((i14 & 4) != 0) {
            drawableProvider = travelGuideViewModelImpl.drawableProvider;
        }
        if ((i14 & 8) != 0) {
            str = travelGuideViewModelImpl.contentDescription;
        }
        if ((i14 & 16) != 0) {
            str2 = travelGuideViewModelImpl.url;
        }
        if ((i14 & 32) != 0) {
            deepLinkIntentFactory = travelGuideViewModelImpl.deepLinkIntentFactory;
        }
        String str3 = str2;
        DeepLinkIntentFactory deepLinkIntentFactory2 = deepLinkIntentFactory;
        return travelGuideViewModelImpl.copy(charSequence, charSequence2, drawableProvider, str, str3, deepLinkIntentFactory2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CharSequence getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final DrawableProvider getDrawableProvider() {
        return this.drawableProvider;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final TravelGuideViewModelImpl copy(@NotNull CharSequence title, @NotNull CharSequence subtitle, @NotNull DrawableProvider drawableProvider, @NotNull String contentDescription, @NotNull String url, @NotNull DeepLinkIntentFactory deepLinkIntentFactory) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(drawableProvider, "drawableProvider");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        return new TravelGuideViewModelImpl(title, subtitle, drawableProvider, contentDescription, url, deepLinkIntentFactory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelGuideViewModelImpl)) {
            return false;
        }
        TravelGuideViewModelImpl travelGuideViewModelImpl = (TravelGuideViewModelImpl) other;
        return Intrinsics.m123810e(this.title, travelGuideViewModelImpl.title) && Intrinsics.m123810e(this.subtitle, travelGuideViewModelImpl.subtitle) && Intrinsics.m123810e(this.drawableProvider, travelGuideViewModelImpl.drawableProvider) && Intrinsics.m123810e(this.contentDescription, travelGuideViewModelImpl.contentDescription) && Intrinsics.m123810e(this.url, travelGuideViewModelImpl.url) && Intrinsics.m123810e(this.deepLinkIntentFactory, travelGuideViewModelImpl.deepLinkIntentFactory);
    }

    @Override // com.expedia.bookings.tripplanning.explore.TravelGuideViewModel
    @NotNull
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.expedia.bookings.tripplanning.explore.TravelGuideViewModel
    @NotNull
    public DrawableProvider getDrawableProvider() {
        return this.drawableProvider;
    }

    @Override // com.expedia.bookings.tripplanning.explore.TravelGuideViewModel
    @NotNull
    public CharSequence getSubtitle() {
        return this.subtitle;
    }

    @Override // com.expedia.bookings.tripplanning.explore.TravelGuideViewModel
    @NotNull
    public CharSequence getTitle() {
        return this.title;
    }

    @Override // com.expedia.bookings.tripplanning.explore.TravelGuideViewModel
    @NotNull
    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.drawableProvider.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.url.hashCode()) * 31) + this.deepLinkIntentFactory.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        Context context = v14.getContext();
        DeepLinkIntentFactory deepLinkIntentFactory = this.deepLinkIntentFactory;
        Intrinsics.m123812g(context);
        context.startActivity(DeepLinkIntentFactory.DefaultImpls.create$default(deepLinkIntentFactory, context, Uri.parse(getUrl()), false, false, false, false, 24, null));
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.subtitle;
        return "TravelGuideViewModelImpl(title=" + ((Object) charSequence) + ", subtitle=" + ((Object) charSequence2) + ", drawableProvider=" + this.drawableProvider + ", contentDescription=" + this.contentDescription + ", url=" + this.url + ", deepLinkIntentFactory=" + this.deepLinkIntentFactory + ")";
    }
}

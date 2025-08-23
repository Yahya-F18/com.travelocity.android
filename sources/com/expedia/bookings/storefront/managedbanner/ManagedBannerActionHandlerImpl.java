package com.expedia.bookings.storefront.managedbanner;

import android.content.Context;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ManagedBannerActionHandler.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001a\u0010\f\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/storefront/managedbanner/ManagedBannerActionHandlerImpl;", "Lcom/expedia/bookings/storefront/managedbanner/ManagedBannerActionHandler;", "deepLinkActionHandler", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "<init>", "(Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;)V", "onButtonClicked", "", "uri", "", "context", "Landroid/content/Context;", "onLinkClicked", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ManagedBannerActionHandlerImpl implements ManagedBannerActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final DeepLinkActionHandler deepLinkActionHandler;

    public ManagedBannerActionHandlerImpl(@NotNull DeepLinkActionHandler deepLinkActionHandler) {
        Intrinsics.checkNotNullParameter(deepLinkActionHandler, "deepLinkActionHandler");
        this.deepLinkActionHandler = deepLinkActionHandler;
    }

    @Override // com.expedia.bookings.storefront.managedbanner.ManagedBannerActionHandler
    public void onButtonClicked(String uri, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (uri != null) {
            DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deepLinkActionHandler, uri, context, false, 4, null);
        }
    }

    @Override // com.expedia.bookings.storefront.managedbanner.ManagedBannerActionHandler
    public void onLinkClicked(String uri, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (uri != null) {
            DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deepLinkActionHandler, uri, context, false, 4, null);
        }
    }
}

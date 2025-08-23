package com.expedia.bookings.androidcommon.onetrust;

import android.content.Context;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneTrustModule.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/onetrust/OneTrustModule;", "", "<init>", "()V", "providesOTPublishersHeadlessSDK", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "context", "Landroid/content/Context;", "provideOneTrustSdkLoader", "Lcom/expedia/bookings/androidcommon/onetrust/OneTrustSdkLoader;", "impl", "Lcom/expedia/bookings/androidcommon/onetrust/OneTrustSdkLoaderImpl;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class OneTrustModule {
    public static final int $stable = 0;

    @NotNull
    public final OneTrustSdkLoader provideOneTrustSdkLoader(@NotNull OneTrustSdkLoaderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final OTPublishersHeadlessSDK providesOTPublishersHeadlessSDK(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new OTPublishersHeadlessSDK(context);
    }
}

package com.expedia.bookings.androidcommon.utils.imageloader;

import android.view.View;
import com.bumptech.glide.ComponentCallbacks2C8789j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommonGlideRequestManagerFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/imageloader/DefaultCommonGlideRequestManagerFactory;", "Lcom/expedia/bookings/androidcommon/utils/imageloader/CommonGlideRequestManagerFactory;", "<init>", "()V", "Landroid/view/View;", "view", "Lcom/bumptech/glide/j;", "create", "(Landroid/view/View;)Lcom/bumptech/glide/j;", "factory", "", "setDelegate", "(Lcom/expedia/bookings/androidcommon/utils/imageloader/CommonGlideRequestManagerFactory;)V", "delegate", "Lcom/expedia/bookings/androidcommon/utils/imageloader/CommonGlideRequestManagerFactory;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultCommonGlideRequestManagerFactory implements CommonGlideRequestManagerFactory {

    @NotNull
    public static final DefaultCommonGlideRequestManagerFactory INSTANCE = new DefaultCommonGlideRequestManagerFactory();

    @NotNull
    private static CommonGlideRequestManagerFactory delegate = CommonGlideRequestManagerFactoryImpl.INSTANCE;
    public static final int $stable = 8;

    private DefaultCommonGlideRequestManagerFactory() {
    }

    @Override // com.expedia.bookings.androidcommon.utils.imageloader.CommonGlideRequestManagerFactory
    @NotNull
    public ComponentCallbacks2C8789j create(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return delegate.create(view);
    }

    public final void setDelegate(@NotNull CommonGlideRequestManagerFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        delegate = factory;
    }
}

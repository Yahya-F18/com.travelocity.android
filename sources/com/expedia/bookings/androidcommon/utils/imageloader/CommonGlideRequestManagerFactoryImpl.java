package com.expedia.bookings.androidcommon.utils.imageloader;

import android.view.View;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.bumptech.glide.ComponentCallbacks2C8789j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommonGlideRequestManagerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/imageloader/CommonGlideRequestManagerFactoryImpl;", "Lcom/expedia/bookings/androidcommon/utils/imageloader/CommonGlideRequestManagerFactory;", "<init>", "()V", "Landroid/view/View;", "view", "Lcom/bumptech/glide/j;", "create", "(Landroid/view/View;)Lcom/bumptech/glide/j;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CommonGlideRequestManagerFactoryImpl implements CommonGlideRequestManagerFactory {
    public static final int $stable = 0;

    @NotNull
    public static final CommonGlideRequestManagerFactoryImpl INSTANCE = new CommonGlideRequestManagerFactoryImpl();

    private CommonGlideRequestManagerFactoryImpl() {
    }

    @Override // com.expedia.bookings.androidcommon.utils.imageloader.CommonGlideRequestManagerFactory
    @NotNull
    public ComponentCallbacks2C8789j create(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ComponentCallbacks2C8789j componentCallbacks2C8789jM35163u = ComponentCallbacks2C8780b.m35163u(view);
        Intrinsics.checkNotNullExpressionValue(componentCallbacks2C8789jM35163u, "with(...)");
        return componentCallbacks2C8789jM35163u;
    }
}

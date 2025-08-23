package com.expedia.bookings.sdui.factory;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.data.sdui.SDUIUri;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIUriIntentFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/SDUIUriIntentFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/SDUIUriIntentFactory;", "deepLinkIntentFactory", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "<init>", "(Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;)V", "create", "Landroid/content/Intent;", "uri", "Lcom/expedia/bookings/data/sdui/SDUIUri;", "context", "Landroid/content/Context;", "openExternally", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SDUIUriIntentFactoryImpl implements SDUIUriIntentFactory {
    public static final int $stable = 8;

    @NotNull
    private final DeepLinkIntentFactory deepLinkIntentFactory;

    public SDUIUriIntentFactoryImpl(@NotNull DeepLinkIntentFactory deepLinkIntentFactory) {
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        this.deepLinkIntentFactory = deepLinkIntentFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.SDUIUriIntentFactory
    @NotNull
    public Intent create(@NotNull SDUIUri uri, @NotNull Context context, boolean openExternally) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        if (uri instanceof SDUIUri.Tel) {
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse(((SDUIUri.Tel) uri).getValue()));
            return intent;
        }
        if (uri instanceof SDUIUri.Email) {
            Intent intent2 = new Intent("android.intent.action.SENDTO");
            intent2.setData(Uri.parse(((SDUIUri.Email) uri).getValue()));
            return intent2;
        }
        if (uri instanceof SDUIUri.Http) {
            return DeepLinkIntentFactory.DefaultImpls.create$default(this.deepLinkIntentFactory, context, Uri.parse(((SDUIUri.Http) uri).getValue()), openExternally, false, false, false, 24, null);
        }
        if (!(uri instanceof SDUIUri.Geo)) {
            throw new NoWhenBranchMatchedException();
        }
        Intent intent3 = new Intent("android.intent.action.VIEW");
        intent3.setData(Uri.parse(((SDUIUri.Geo) uri).getValue()));
        return intent3;
    }
}

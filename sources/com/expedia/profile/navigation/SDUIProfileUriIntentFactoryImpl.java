package com.expedia.profile.navigation;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.data.sdui.profile.SDUIProfileUri;
import com.expedia.profile.navigation.ProfileDeeplinkIntentFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIProfileUriIntentFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/profile/navigation/SDUIProfileUriIntentFactoryImpl;", "Lcom/expedia/profile/navigation/SDUIProfileUriIntentFactory;", "deeplinkIntentFactory", "Lcom/expedia/profile/navigation/ProfileDeeplinkIntentFactory;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "uriProvider", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "<init>", "(Lcom/expedia/profile/navigation/ProfileDeeplinkIntentFactory;Landroidx/appcompat/app/AppCompatActivity;Lcom/expedia/bookings/androidcommon/utils/UriProvider;)V", "create", "Landroid/content/Intent;", "uri", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileUri;", "openExternally", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SDUIProfileUriIntentFactoryImpl implements SDUIProfileUriIntentFactory {
    public static final int $stable = 8;

    @NotNull
    private final AppCompatActivity activity;

    @NotNull
    private final ProfileDeeplinkIntentFactory deeplinkIntentFactory;

    @NotNull
    private final UriProvider uriProvider;

    public SDUIProfileUriIntentFactoryImpl(@NotNull ProfileDeeplinkIntentFactory deeplinkIntentFactory, @NotNull AppCompatActivity activity, @NotNull UriProvider uriProvider) {
        Intrinsics.checkNotNullParameter(deeplinkIntentFactory, "deeplinkIntentFactory");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        this.deeplinkIntentFactory = deeplinkIntentFactory;
        this.activity = activity;
        this.uriProvider = uriProvider;
    }

    @Override // com.expedia.profile.navigation.SDUIProfileUriIntentFactory
    public Intent create(@NotNull SDUIProfileUri uri, boolean openExternally) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String uri2 = uri.getUri();
        if (uri2 != null) {
            return ProfileDeeplinkIntentFactory.DefaultImpls.create$default(this.deeplinkIntentFactory, this.activity, this.uriProvider.parse(uri2), openExternally, false, false, 24, null);
        }
        return null;
    }
}

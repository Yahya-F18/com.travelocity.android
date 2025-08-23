package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import android.content.res.Resources;
import androidx.core.app.C3747q;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.process.ProcessImportanceProvider;
import com.expedia.bookings.androidcommon.process.ProcessImportanceProviderImpl;
import com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder;
import com.expedia.bookings.androidcommon.startup.DefaultAppStartupTimeRecorder;
import com.expedia.bookings.androidcommon.startup.DefaultEntryPointTracker;
import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.squareup.picasso.C20383s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidCommonHelperModule.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/dagger/AndroidCommonHelperModule;", "", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/data/Db;", "provideDb", "()Lcom/expedia/bookings/androidcommon/data/Db;", "Landroid/content/Context;", "context", "Lcom/squareup/picasso/s;", "providePicasso", "(Landroid/content/Context;)Lcom/squareup/picasso/s;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "provideGoogleQueryParams", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "", "providePackageName", "(Landroid/content/Context;)Ljava/lang/String;", "Landroidx/core/app/q;", "provideNotificationManagerCompat", "(Landroid/content/Context;)Landroidx/core/app/q;", "Landroid/content/res/Resources;", "provideResource", "(Landroid/content/Context;)Landroid/content/res/Resources;", "Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorder;", "providesAppStartupTimeRecorder", "()Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorder;", "Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;", "providesStartupInfoTracker", "()Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;", "Lcom/expedia/bookings/androidcommon/process/ProcessImportanceProvider;", "providesProcessImportanceProvider", "()Lcom/expedia/bookings/androidcommon/process/ProcessImportanceProvider;", "Lkotlin/random/Random;", "providesRandom", "()Lkotlin/random/Random;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AndroidCommonHelperModule {
    public static final int $stable = 0;

    @NotNull
    public static final AndroidCommonHelperModule INSTANCE = new AndroidCommonHelperModule();

    private AndroidCommonHelperModule() {
    }

    @NotNull
    public final C10185Db provideDb() {
        C10185Db sharedInstance = C10185Db.sharedInstance;
        Intrinsics.checkNotNullExpressionValue(sharedInstance, "sharedInstance");
        return sharedInstance;
    }

    @NotNull
    public final GooglePlacesApiQueryParams provideGoogleQueryParams(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        String strFetch = stringSource.fetch(C10001R.string.mapsv2_key);
        AutocompleteSessionToken autocompleteSessionTokenNewInstance = AutocompleteSessionToken.newInstance();
        Intrinsics.checkNotNullExpressionValue(autocompleteSessionTokenNewInstance, "newInstance(...)");
        return new GooglePlacesApiQueryParams(strFetch, autocompleteSessionTokenNewInstance, null, "500000");
    }

    @NotNull
    public final C3747q provideNotificationManagerCompat(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C3747q c3747qM16418c = C3747q.m16418c(context);
        Intrinsics.checkNotNullExpressionValue(c3747qM16418c, "from(...)");
        return c3747qM16418c;
    }

    @NotNull
    public final String providePackageName(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return packageName;
    }

    @NotNull
    public final C20383s providePicasso(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C20383s c20383sM59227y = C20383s.m59227y(context);
        Intrinsics.checkNotNullExpressionValue(c20383sM59227y, "with(...)");
        return c20383sM59227y;
    }

    @NotNull
    public final Resources provideResource(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }

    @NotNull
    public final AppStartupTimeRecorder providesAppStartupTimeRecorder() {
        return DefaultAppStartupTimeRecorder.INSTANCE;
    }

    @NotNull
    public final ProcessImportanceProvider providesProcessImportanceProvider() {
        return ProcessImportanceProviderImpl.INSTANCE;
    }

    @NotNull
    public final Random providesRandom() {
        return Random.INSTANCE;
    }

    @NotNull
    public final EntryPointTracker providesStartupInfoTracker() {
        return DefaultEntryPointTracker.INSTANCE;
    }
}

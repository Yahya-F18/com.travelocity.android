package com.expedia.bookings.dagger;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.itin.tripstore.TripsStorageManager;
import com.expedia.bookings.itin.tripstore.TripsStorageManagerImpl;
import com.expedia.bookings.itin.tripstore.utils.FolderProvider;
import com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils;
import com.expedia.bookings.itin.tripstore.utils.JsonToFoldersUtil;
import com.expedia.bookings.itin.tripstore.utils.JsonToItinUtil;
import com.expedia.bookings.itin.tripstore.utils.TripFixedThreadPoolSchedulerFactory;
import com.expedia.bookings.itin.tripstore.utils.TripFixedThreadPoolSchedulerFactoryImpl;
import com.expedia.bookings.itin.tripstore.utils.TripFolderOrphanHelper;
import com.expedia.bookings.itin.tripstore.utils.TripFolderOrphanHelperImpl;
import com.expedia.bookings.itin.tripstore.utils.TripFoldersLastUpdatedTimeUtil;
import com.expedia.bookings.itin.tripstore.utils.TripFoldersLastUpdatedTimeUtilImpl;
import com.expedia.bookings.itin.tripstore.utils.TripsHasher;
import com.expedia.bookings.itin.tripstore.utils.TripsJsonFileUtils;
import com.expedia.bookings.itin.tripstore.utils.TripsRepository;
import com.expedia.bookings.itin.tripstore.utils.TripsRepositoryImpl;
import com.expedia.bookings.sdui.triplist.ScreenShotProviderTripsImpl;
import com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider;
import com.google.gson.C19427e;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripRepositoryModule.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0016\u001a\u00020\u00132\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b)\u0010(J\u0019\u0010-\u001a\u00020,2\b\b\u0001\u0010+\u001a\u00020\u000fH\u0007¢\u0006\u0004\b-\u0010.J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020/H\u0007¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0007¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u0002082\u0006\u0010\u0005\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:¨\u0006;"}, m122960d2 = {"Lcom/expedia/bookings/dagger/TripRepositoryModule;", "", "<init>", "()V", "Lcom/expedia/bookings/itin/tripstore/utils/TripsRepositoryImpl;", "impl", "Lcom/expedia/bookings/itin/tripstore/utils/TripsRepository;", "provideTripsRepository$trips_release", "(Lcom/expedia/bookings/itin/tripstore/utils/TripsRepositoryImpl;)Lcom/expedia/bookings/itin/tripstore/utils/TripsRepository;", "provideTripsRepository", "Lcom/expedia/bookings/itin/tripstore/TripsStorageManagerImpl;", "Lcom/expedia/bookings/itin/tripstore/TripsStorageManager;", "provideTripsStorageManager$trips_release", "(Lcom/expedia/bookings/itin/tripstore/TripsStorageManagerImpl;)Lcom/expedia/bookings/itin/tripstore/TripsStorageManager;", "provideTripsStorageManager", "Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "jsonFileUtils", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "provideJsonToFoldersUtil$trips_release", "(Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;Lcom/google/gson/e;)Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "provideJsonToFoldersUtil", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOrphanHelperImpl;", "helper", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOrphanHelper;", "provideTripFolderOrphanHelper", "(Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOrphanHelperImpl;)Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOrphanHelper;", "Landroid/content/Context;", "context", "Lkotlin/Function2;", "", "Ljava/io/File;", "Landroid/net/Uri;", "provideFileProvider$trips_release", "(Landroid/content/Context;)Lkotlin/jvm/functions/Function2;", "provideFileProvider", "Lcom/expedia/bookings/itin/tripstore/utils/TripsHasher;", "tripsHasher", "provideTripsJsonFileUtils", "(Landroid/content/Context;Lcom/expedia/bookings/itin/tripstore/utils/TripsHasher;)Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "provideTripFoldersJsonFileUtils$trips_release", "provideTripFoldersJsonFileUtils", "tripsJsonFileUtils", "Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "provideReadJsonUtil", "(Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;)Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFoldersLastUpdatedTimeUtilImpl;", "util", "Lcom/expedia/bookings/itin/tripstore/utils/TripFoldersLastUpdatedTimeUtil;", "provideTripDateUtil", "(Lcom/expedia/bookings/itin/tripstore/utils/TripFoldersLastUpdatedTimeUtilImpl;)Lcom/expedia/bookings/itin/tripstore/utils/TripFoldersLastUpdatedTimeUtil;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFixedThreadPoolSchedulerFactory;", "providesThreadPoolExecutorFactory", "()Lcom/expedia/bookings/itin/tripstore/utils/TripFixedThreadPoolSchedulerFactory;", "Lcom/expedia/bookings/sdui/triplist/ScreenShotProviderTripsImpl;", "Lcom/expedia/bookings/sdui/triplist/ScreenShotTripsProvider;", "screenShotProviderTripsImpl", "(Lcom/expedia/bookings/sdui/triplist/ScreenShotProviderTripsImpl;)Lcom/expedia/bookings/sdui/triplist/ScreenShotTripsProvider;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripRepositoryModule {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri provideFileProvider$lambda$0(Context context, String application, File file) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(file, "file");
        return FileProvider.getUriForFile(context, application, file);
    }

    @NotNull
    public final Function2<String, File, Uri> provideFileProvider$trips_release(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Function2() { // from class: com.expedia.bookings.dagger.z
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TripRepositoryModule.provideFileProvider$lambda$0(context, (String) obj, (File) obj2);
            }
        };
    }

    @NotNull
    public final FolderProvider provideJsonToFoldersUtil$trips_release(@NotNull ITripsJsonFileUtils jsonFileUtils, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(jsonFileUtils, "jsonFileUtils");
        Intrinsics.checkNotNullParameter(gson, "gson");
        return new JsonToFoldersUtil(jsonFileUtils, gson);
    }

    @NotNull
    public final ItinSource provideReadJsonUtil(@NotNull ITripsJsonFileUtils tripsJsonFileUtils) {
        Intrinsics.checkNotNullParameter(tripsJsonFileUtils, "tripsJsonFileUtils");
        return new JsonToItinUtil(tripsJsonFileUtils);
    }

    @NotNull
    public final TripFoldersLastUpdatedTimeUtil provideTripDateUtil(@NotNull TripFoldersLastUpdatedTimeUtilImpl util) {
        Intrinsics.checkNotNullParameter(util, "util");
        return util;
    }

    @NotNull
    public final TripFolderOrphanHelper provideTripFolderOrphanHelper(@NotNull TripFolderOrphanHelperImpl helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return helper;
    }

    @NotNull
    public final ITripsJsonFileUtils provideTripFoldersJsonFileUtils$trips_release(@NotNull Context context, @NotNull TripsHasher tripsHasher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripsHasher, "tripsHasher");
        File dir = context.getDir("TRIP_FOLDERS_JSON_STORE", 0);
        Intrinsics.m123812g(dir);
        return new TripsJsonFileUtils(dir, tripsHasher);
    }

    @NotNull
    public final ITripsJsonFileUtils provideTripsJsonFileUtils(@NotNull Context context, @NotNull TripsHasher tripsHasher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripsHasher, "tripsHasher");
        File dir = context.getDir("TRIPS_JSON_STORE", 0);
        Intrinsics.m123812g(dir);
        return new TripsJsonFileUtils(dir, tripsHasher);
    }

    @NotNull
    public final TripsRepository provideTripsRepository$trips_release(@NotNull TripsRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TripsStorageManager provideTripsStorageManager$trips_release(@NotNull TripsStorageManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TripFixedThreadPoolSchedulerFactory providesThreadPoolExecutorFactory() {
        return new TripFixedThreadPoolSchedulerFactoryImpl(10, 60000L);
    }

    @NotNull
    public final ScreenShotTripsProvider screenShotProviderTripsImpl(@NotNull ScreenShotProviderTripsImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}

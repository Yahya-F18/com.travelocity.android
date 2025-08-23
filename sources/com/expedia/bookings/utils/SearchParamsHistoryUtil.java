package com.expedia.bookings.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.IoUtils;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.cars.CarSearchParams;
import com.expedia.bookings.data.cars.CarSearchParamsForSaving;
import com.expedia.cars.utils.Navigation;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchParamsHistoryUtil.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000eJ\b\u0010\u000f\u001a\u00020\u0005H\u0002J(\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\b\u0018\u00010\u000eJ\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/utils/SearchParamsHistoryUtil;", "", "<init>", "()V", "PACKAGE_SEARCH_PARAMS_HISTORY_FILE", "", "CAR_SEARCH_PARAMS_HISTORY_FILE", "saveCarParams", "", "context", "Landroid/content/Context;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/data/cars/CarSearchParams;", "saveSuccess", "Lkotlin/Function1;", "getCarSearchHistoryParamsFileName", "loadPreviousCarSearchParams", "loadSuccess", "deleteCachedSearchParams", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SearchParamsHistoryUtil {
    public static final int $stable = 0;

    @NotNull
    private static final String CAR_SEARCH_PARAMS_HISTORY_FILE = "car-search-params-history.dat";

    @NotNull
    public static final SearchParamsHistoryUtil INSTANCE = new SearchParamsHistoryUtil();

    @NotNull
    private static final String PACKAGE_SEARCH_PARAMS_HISTORY_FILE = "package-search-params-history-v2.dat";

    private SearchParamsHistoryUtil() {
    }

    @JvmStatic
    public static final void deleteCachedSearchParams(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] strArr = {PACKAGE_SEARCH_PARAMS_HISTORY_FILE, CAR_SEARCH_PARAMS_HISTORY_FILE};
        for (int i14 = 0; i14 < 2; i14++) {
            String str = strArr[i14];
            File fileStreamPath = context.getFileStreamPath(str);
            boolean zExists = fileStreamPath.exists();
            boolean zDelete = fileStreamPath.delete();
            if (zExists && !zDelete) {
                Log.m40555e("Unable to delete flight search params history in " + str);
            }
        }
    }

    private final String getCarSearchHistoryParamsFileName() {
        return CAR_SEARCH_PARAMS_HISTORY_FILE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadPreviousCarSearchParams$default(SearchParamsHistoryUtil searchParamsHistoryUtil, Context context, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function1 = null;
        }
        searchParamsHistoryUtil.loadPreviousCarSearchParams(context, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadPreviousCarSearchParams$lambda$1(Context context, Function1 function1) {
        try {
            CarSearchParamsForSaving carSearchParamsForSaving = (CarSearchParamsForSaving) CarDataUtils.generateGson().m53906l(IoUtils.readStringFromFile(INSTANCE.getCarSearchHistoryParamsFileName(), context), CarSearchParamsForSaving.class);
            CarSearchParams carSearchParams = new CarSearchParams(carSearchParamsForSaving.getPickUpLocation(), carSearchParamsForSaving.getDropOffLocation(), carSearchParamsForSaving.getPickUpDate(), carSearchParamsForSaving.getDropOffDate(), carSearchParamsForSaving.getPickUpTime(), carSearchParamsForSaving.getDropOffTime(), carSearchParamsForSaving.getDropOffLocationIsSameAsPickup(), carSearchParamsForSaving.getLocale(), carSearchParamsForSaving.getDriverCheckboxEnabled(), carSearchParamsForSaving.getDriverAge());
            if (function1 != null) {
                function1.invoke(carSearchParams);
            }
        } catch (IOException e14) {
            Log.m40558e("Error reading car search params history", e14);
            if (function1 != null) {
                function1.invoke(null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void saveCarParams$default(SearchParamsHistoryUtil searchParamsHistoryUtil, Context context, CarSearchParams carSearchParams, Function1 function1, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function1 = null;
        }
        searchParamsHistoryUtil.saveCarParams(context, carSearchParams, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveCarParams$lambda$0(CarSearchParams carSearchParams, Context context, Function1 function1) {
        try {
            IoUtils.writeStringToFile(INSTANCE.getCarSearchHistoryParamsFileName(), CarDataUtils.generateGson().m53917x(new CarSearchParamsForSaving(carSearchParams.getPickUpLocation(), carSearchParams.getDropOffLocation(), carSearchParams.getPickUpDate(), carSearchParams.getDropOffDate(), carSearchParams.getPickUpTime(), carSearchParams.getDropOffTime(), carSearchParams.getDropOffLocationIsSameAsPickup(), carSearchParams.getLocale(), carSearchParams.getDriverCheckboxEnabled(), carSearchParams.getDriverAge())), context);
            if (function1 != null) {
                function1.invoke(Unit.f159932a);
            }
        } catch (IOException e14) {
            Log.m40558e("Save Car search params error: ", e14);
        }
    }

    public final void loadPreviousCarSearchParams(@NotNull final Context context, final Function1<? super CarSearchParams, Unit> loadSuccess) {
        Intrinsics.checkNotNullParameter(context, "context");
        new Thread(new Runnable() { // from class: com.expedia.bookings.utils.h0
            @Override // java.lang.Runnable
            public final void run() {
                SearchParamsHistoryUtil.loadPreviousCarSearchParams$lambda$1(context, loadSuccess);
            }
        }).start();
    }

    public final void saveCarParams(@NotNull final Context context, @NotNull final CarSearchParams params, final Function1<? super Unit, Unit> saveSuccess) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        new Thread(new Runnable() { // from class: com.expedia.bookings.utils.i0
            @Override // java.lang.Runnable
            public final void run() {
                SearchParamsHistoryUtil.saveCarParams$lambda$0(params, context, saveSuccess);
            }
        }).start();
    }
}

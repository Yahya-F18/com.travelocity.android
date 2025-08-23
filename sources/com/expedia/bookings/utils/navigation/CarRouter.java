package com.expedia.bookings.utils.navigation;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarRouter.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/CarRouter;", "", "goToCarsSearch", "", "context", "Landroid/content/Context;", "url", "", "expediaFlags", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CarRouter {

    /* compiled from: CarRouter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void goToCarsSearch$default(CarRouter carRouter, Context context, String str, int i14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToCarsSearch");
            }
            if ((i15 & 4) != 0) {
                i14 = 0;
            }
            carRouter.goToCarsSearch(context, str, i14);
        }
    }

    void goToCarsSearch(@NotNull Context context, @NotNull String url, int expediaFlags);
}

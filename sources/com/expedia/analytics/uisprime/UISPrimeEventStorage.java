package com.expedia.analytics.uisprime;

import com.expedia.analytics.tracking.uisPrime.UISPrimePayload;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeEventStorage.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH¦@¢\u0006\u0002\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;", "", PlaceTypes.STORE, "", "data", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimePayload;", "pageId", "", "viewId", "getAllCachedFiles", "", "Ljava/io/File;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UISPrimeEventStorage {

    /* compiled from: UISPrimeEventStorage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void store$default(UISPrimeEventStorage uISPrimeEventStorage, UISPrimePayload uISPrimePayload, String str, String str2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: store");
            }
            if ((i14 & 2) != 0) {
                str = null;
            }
            if ((i14 & 4) != 0) {
                str2 = null;
            }
            uISPrimeEventStorage.store(uISPrimePayload, str, str2);
        }
    }

    Object getAllCachedFiles(@NotNull Continuation<? super List<? extends File>> continuation);

    void store(@NotNull UISPrimePayload data, String pageId, String viewId);
}

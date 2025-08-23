package com.expedia.bookings.androidcommon.abacus;

import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.data.abacus.AbacusAndFeatureConfigResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FeatureConfigCacher.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/abacus/FeatureConfigCacher;", "", "featureConfigPreferences", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "cacheFeatureConfig", "", "abacusAndFeatureConfigResponse", "Lcom/expedia/bookings/data/abacus/AbacusAndFeatureConfigResponse;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class FeatureConfigCacher {
    public static final int $stable = 8;

    @NotNull
    private final PersistenceProvider featureConfigPreferences;

    public FeatureConfigCacher(@NotNull PersistenceProvider featureConfigPreferences) {
        Intrinsics.checkNotNullParameter(featureConfigPreferences, "featureConfigPreferences");
        this.featureConfigPreferences = featureConfigPreferences;
    }

    public final void cacheFeatureConfig(@NotNull AbacusAndFeatureConfigResponse abacusAndFeatureConfigResponse) {
        Collection collectionM123527n;
        Set setKeySet;
        Intrinsics.checkNotNullParameter(abacusAndFeatureConfigResponse, "abacusAndFeatureConfigResponse");
        List listQ1 = CollectionsKt.m123352q1(abacusAndFeatureConfigResponse.getFlags());
        HashMap map = (HashMap) CollectionsKt.firstOrNull(abacusAndFeatureConfigResponse.getAbTest());
        if (map == null || (setKeySet = map.keySet()) == null) {
            collectionM123527n = C41063f.m123527n();
        } else {
            Set set = setKeySet;
            collectionM123527n = new ArrayList(C41064g.m123540y(set, 10));
            Iterator it = set.iterator();
            while (it.hasNext()) {
                collectionM123527n.add(String.valueOf(((Integer) it.next()).intValue()));
            }
        }
        List listV0 = CollectionsKt.m123319V0(listQ1, collectionM123527n);
        Log.m40552d("ABACUS_DOWNLOAD", "featureConfig to save flags and tests " + listV0.size());
        this.featureConfigPreferences.putStringSet(SatelliteFeatureConfigManager.PREFS_SUPPORTED_FEATURE_SET, CollectionsKt.m123360u1(listV0));
    }
}

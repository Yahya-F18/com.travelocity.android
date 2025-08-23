package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.SubDestination;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u0005"}, m122960d2 = {"subDestination", "Lcom/google/android/libraries/places/api/model/SubDestination;", "id", "", "name", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class SubDestinationKt {
    @NotNull
    public static final SubDestination subDestination(@RecentlyNonNull String id4, @RecentlyNonNull String name) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        SubDestination subDestinationNewInstance = SubDestination.newInstance(id4, name);
        Intrinsics.checkNotNullExpressionValue(subDestinationNewInstance, "newInstance(...)");
        return subDestinationNewInstance;
    }
}

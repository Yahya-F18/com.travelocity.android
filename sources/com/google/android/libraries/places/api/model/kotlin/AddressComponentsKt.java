package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.AddressComponent;
import com.google.android.libraries.places.api.model.AddressComponents;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u00012\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, m122960d2 = {"addressComponents", "Lcom/google/android/libraries/places/api/model/AddressComponents;", "", "Lcom/google/android/libraries/places/api/model/AddressComponent;", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class AddressComponentsKt {
    @NotNull
    public static final AddressComponents addressComponents(@RecentlyNonNull List<? extends AddressComponent> addressComponents) {
        Intrinsics.checkNotNullParameter(addressComponents, "addressComponents");
        AddressComponents addressComponentsNewInstance = AddressComponents.newInstance(addressComponents);
        Intrinsics.checkNotNullExpressionValue(addressComponentsNewInstance, "newInstance(...)");
        return addressComponentsNewInstance;
    }
}

package gk0;

import android.content.res.Resources;
import android.util.TypedValue;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResourcesExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Landroid/content/res/Resources;", "", "resource", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/res/Resources;I)F", "uds-components_expediaRelease"}, m122961k = 2, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: gk0.a */
/* loaded from: classes17.dex */
public final class C30305a {
    /* renamed from: a */
    public static final float m90560a(@NotNull Resources resources, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        TypedValue typedValue = new TypedValue();
        resources.getValue(i14, typedValue, true);
        return typedValue.getFloat();
    }
}

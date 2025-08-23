package w72;

import android.content.Context;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: getResourceFromString.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Landroid/content/Context;", "", "resourceName", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w72.a */
/* loaded from: classes19.dex */
public final class C78974a {
    /* renamed from: a */
    public static final Integer m247925a(@NotNull Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return Integer.valueOf(context.getResources().getIdentifier(str, CarConstants.KEY_DRAWABLE, context.getPackageName()));
    }
}

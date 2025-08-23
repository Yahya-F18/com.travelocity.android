package kotlin;

import android.content.Context;
import android.content.res.Resources;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesObservableObjects.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroid/content/Context;", "context", "", "drawableName", "type", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.g4 */
/* loaded from: classes18.dex */
public final class C36783g4 {
    /* renamed from: a */
    public static final boolean m110185a(@NotNull Context context, String str, @NotNull String type) {
        Resources resources;
        StringBuilder sb4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            resources = context.getResources();
            sb4 = new StringBuilder();
            sb4.append(type);
            sb4.append("__");
            sb4.append(str);
        } catch (Resources.NotFoundException unused) {
        }
        return resources.getIdentifier(sb4.toString(), CarConstants.KEY_DRAWABLE, context.getPackageName()) != 0;
    }
}

package v43;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.util.TypedValue;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Extensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Landroid/content/res/Resources;", "", "dimen", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/res/Resources;I)I", "egcomponents_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v43.a */
/* loaded from: classes3.dex */
public final class C77262a {
    @SuppressLint({"ResourceType"})
    /* renamed from: a */
    public static final int m242521a(@NotNull Resources resources, int i14) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return (int) TypedValue.applyDimension(0, resources.getDimension(i14), resources.getDisplayMetrics());
    }
}

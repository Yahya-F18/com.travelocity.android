package p396l2;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p422m2.C45972b;
import p422m2.InterfaceC45971a;

/* compiled from: AndroidDensity.android.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Landroid/content/Context;", "context", "Ll2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Ll2/d;", "ui-unit_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l2.a */
/* loaded from: classes.dex */
public final class C42752a {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC42755d m134715a(@NotNull Context context) {
        float f14 = context.getResources().getConfiguration().fontScale;
        float f15 = context.getResources().getDisplayMetrics().density;
        InterfaceC45971a interfaceC45971aM144833b = C45972b.f184829a.m144833b(f14);
        if (interfaceC45971aM144833b == null) {
            interfaceC45971aM144833b = new LinearFontScaleConverter(f14);
        }
        return new DensityWithConverter(f15, f14, interfaceC45971aM144833b);
    }
}

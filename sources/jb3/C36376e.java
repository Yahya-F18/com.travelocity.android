package jb3;

import android.content.res.Resources;
import android.util.TypedValue;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResourceExtension.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u0007*\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\r\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ljb3/e;", "", "<init>", "()V", "Landroid/content/res/Resources;", "", "resource", "", "d", "(Landroid/content/res/Resources;I)F", OTUXParamsKeys.OT_UX_FONT_SIZE, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dp", "b", "(Landroid/content/res/Resources;I)I", "", "isEnabled", "disabledResource", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/res/Resources;ZI)F", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jb3.e */
/* loaded from: classes7.dex */
public final class C36376e {

    /* renamed from: a */
    @NotNull
    public static final C36376e f139663a = new C36376e();

    /* renamed from: a */
    public final float m108766a(@NotNull Resources resources, int i14) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return resources.getDimension(i14) / resources.getDisplayMetrics().scaledDensity;
    }

    /* renamed from: b */
    public final int m108767b(@NotNull Resources resources, int i14) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return C38171b.m114355d(i14 * resources.getDisplayMetrics().density);
    }

    /* renamed from: c */
    public final float m108768c(@NotNull Resources resources, boolean z14, int i14) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        if (z14) {
            i14 = C18376R.fraction.opacity__100;
        }
        return m108769d(resources, i14);
    }

    /* renamed from: d */
    public final float m108769d(@NotNull Resources resources, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        TypedValue typedValue = new TypedValue();
        resources.getValue(i14, typedValue, true);
        return typedValue.getFloat();
    }
}

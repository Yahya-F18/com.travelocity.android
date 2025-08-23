package ot2;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: TripsLocationPermissionChecker.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroid/content/Context;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Ljava/lang/String;", "fineLocationGranted", "backgroundLocationGranted", "b", "(ZLjava/lang/Boolean;)Ljava/lang/String;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ot2.p */
/* loaded from: classes2.dex */
public final class C58350p {
    @NotNull
    /* renamed from: a */
    public static final String m182602a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m182603b(C0149a.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0, Boolean.valueOf(C0149a.checkSelfPermission(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0));
    }

    @NotNull
    /* renamed from: b */
    public static final String m182603b(boolean z14, Boolean bool) {
        return (z14 && Intrinsics.m123810e(bool, Boolean.TRUE)) ? EnumC58337c.f232166g.getCom.expediagroup.ui.platform.mojo.protocol.model.TabElement.JSON_PROPERTY_DISPLAY_NAME java.lang.String() : z14 ? EnumC58337c.f232165f.getCom.expediagroup.ui.platform.mojo.protocol.model.TabElement.JSON_PROPERTY_DISPLAY_NAME java.lang.String() : EnumC58337c.f232164e.getCom.expediagroup.ui.platform.mojo.protocol.model.TabElement.JSON_PROPERTY_DISPLAY_NAME java.lang.String();
    }

    /* renamed from: c */
    public static final boolean m182604c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C0149a.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || C0149a.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }
}

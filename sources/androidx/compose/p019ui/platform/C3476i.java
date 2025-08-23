package androidx.compose.p019ui.platform;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidAccessibilityManager.android.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/platform/i;", "Landroidx/compose/ui/platform/h;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "originalTimeoutMillis", "", "containsIcons", "containsText", "containsControls", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JZZZ)J", "Landroid/view/accessibility/AccessibilityManager;", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.i */
/* loaded from: classes.dex */
public final class C3476i implements InterfaceC3471h {

    /* renamed from: c */
    public static final int f19551c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AccessibilityManager accessibilityManager;

    public C3476i(@NotNull Context context) {
        Object systemService = context.getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = (AccessibilityManager) systemService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.p019ui.platform.InterfaceC3471h
    /* renamed from: a */
    public long mo15050a(long originalTimeoutMillis, boolean containsIcons, boolean containsText, boolean containsControls) {
        int i14 = containsIcons;
        if (originalTimeoutMillis >= 2147483647L) {
            return originalTimeoutMillis;
        }
        if (containsText) {
            i14 = (containsIcons ? 1 : 0) | 2;
        }
        if (containsControls) {
            i14 = (i14 == true ? 1 : 0) | 4;
        }
        int iM15224a = C3534u0.f19748a.m15224a(this.accessibilityManager, (int) originalTimeoutMillis, i14);
        if (iM15224a == Integer.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        return iM15224a;
    }
}

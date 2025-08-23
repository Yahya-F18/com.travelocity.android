package androidx.view;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewTreeFullyLoadedReporterOwner.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Landroid/view/View;", "Landroidx/activity/q;", "fullyDrawnReporterOwner", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;Landroidx/activity/q;)V", "activity_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: androidx.activity.y, reason: from Kotlin metadata */
/* loaded from: classes.dex */
public final class View {
    @JvmName
    /* renamed from: a */
    public static final void m4832a(@NotNull android.view.View view, @NotNull InterfaceC1519q fullyDrawnReporterOwner) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(fullyDrawnReporterOwner, "fullyDrawnReporterOwner");
        view.setTag(C1500R.id.report_drawn, fullyDrawnReporterOwner);
    }
}

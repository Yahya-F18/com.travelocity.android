package gr2;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fr2.AttachMarketingCoachMarkContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AttachMarketingCoachMarkUtil.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u0004\u001a\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroid/content/Context;", "appContext", "", "b", "(Landroid/content/Context;)V", "Lfr2/a;", "content", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Lfr2/a;)Z", "e", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)I", "count", "d", "(Landroid/content/Context;I)V", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gr2.a */
/* loaded from: classes2.dex */
public final class C30612a {
    /* renamed from: a */
    public static final int m91415a(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return C30613b.INSTANCE.m91420a(appContext, "attach_marketing_coach_mark_count", 0);
    }

    /* renamed from: b */
    public static final void m91416b(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        m91418d(appContext, m91415a(appContext) + 1);
    }

    /* renamed from: c */
    public static final boolean m91417c(@NotNull Context appContext, AttachMarketingCoachMarkContent attachMarketingCoachMarkContent) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return attachMarketingCoachMarkContent != null && m91415a(appContext) < 1;
    }

    /* renamed from: d */
    public static final void m91418d(Context context, int i14) {
        C30613b.INSTANCE.m91421b(context, "attach_marketing_coach_mark_count", i14);
    }

    /* renamed from: e */
    public static final void m91419e(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        m91418d(appContext, 1);
    }
}

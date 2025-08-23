package z13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o03.CheckBox;
import o03.ClientSideAnalytics;
import org.jetbrains.annotations.NotNull;
import r03.C63528a;
import v03.EventData;

/* compiled from: CheckBoxExtension.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lo03/i;", "Lv03/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/i;)Lv03/l;", "checkedAnalyticsData", "b", "uncheckedAnalyticsData", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: z13.a */
/* loaded from: classes3.dex */
public final class C86523a {
    /* renamed from: a */
    public static final EventData m271534a(@NotNull CheckBox checkBox) {
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(checkBox, "<this>");
        CheckBox.CheckedAnalytics checkedAnalytics = checkBox.getCheckedAnalytics();
        if (checkedAnalytics == null || (clientSideAnalytics = checkedAnalytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return C63528a.m197810a(clientSideAnalytics);
    }

    /* renamed from: b */
    public static final EventData m271535b(@NotNull CheckBox checkBox) {
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(checkBox, "<this>");
        CheckBox.UncheckedAnalytics uncheckedAnalytics = checkBox.getUncheckedAnalytics();
        if (uncheckedAnalytics == null || (clientSideAnalytics = uncheckedAnalytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return C63528a.m197810a(clientSideAnalytics);
    }
}

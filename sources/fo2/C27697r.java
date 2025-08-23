package fo2;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicSelect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import sb3.IconData;

/* compiled from: RewardsActivityFilter.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lge/v0$b;", "Landroid/content/Context;", "context", "Lsb3/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lge/v0$b;Landroid/content/Context;)Lsb3/s;", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fo2.r */
/* loaded from: classes2.dex */
public final class C27697r {
    @NotNull
    /* renamed from: a */
    public static final IconData m82542a(@NotNull EgdsBasicSelect.Icon icon, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numM195973n = C62963h.m195973n(icon.getIconFragment().getToken(), context, null, 2, null);
        return new IconData(numM195973n != null ? numM195973n.intValue() : 0, icon.getIconFragment().getDescription(), null, 4, null);
    }
}

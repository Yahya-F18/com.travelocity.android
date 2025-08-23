package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsEgdsBadge;
import vb3.EnumC77608b;
import vb3.EnumC77609c;

/* compiled from: TripsBadgeVM.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ls30/d9;", "Lkb2/j0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/d9;)Lkb2/j0;", "", "Lvb3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lvb3/c;", "Lvb3/b;", "b", "(Ljava/lang/String;)Lvb3/b;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.k0 */
/* loaded from: classes19.dex */
public final class C39083k0 {
    @NotNull
    /* renamed from: a */
    public static final TripsBadgeVM m116722a(@NotNull TripsEgdsBadge tripsEgdsBadge) {
        Intrinsics.checkNotNullParameter(tripsEgdsBadge, "<this>");
        String text = tripsEgdsBadge.getText();
        String accessibility = tripsEgdsBadge.getAccessibility();
        String badgeTheme = tripsEgdsBadge.getBadgeTheme();
        return new TripsBadgeVM(text, accessibility, badgeTheme != null ? m116724c(badgeTheme) : null, m116723b(tripsEgdsBadge.getSize()));
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC77608b m116723b(String str) {
        return Intrinsics.m123810e(str, "large") ? EnumC77608b.f316457k : Intrinsics.m123810e(str, "small") ? EnumC77608b.f316456j : EnumC77608b.f316456j;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @NotNull
    /* renamed from: c */
    public static final EnumC77609c m116724c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        switch (str.hashCode()) {
            case -1685257564:
                if (str.equals("highTier")) {
                    return EnumC77609c.f316483o;
                }
                break;
            case -1633558776:
                if (str.equals("utilityEmphasis")) {
                    return EnumC77609c.f316476h;
                }
                break;
            case -1029575980:
                if (str.equals("extraHighTier")) {
                    return EnumC77609c.f316482n;
                }
                break;
            case -290659282:
                if (str.equals("featured")) {
                    return EnumC77609c.f316478j;
                }
                break;
            case 116765:
                if (str.equals("vip")) {
                    return EnumC77609c.f316490v;
                }
                break;
            case 3237038:
                if (str.equals("info")) {
                    return EnumC77609c.f316477i;
                }
                break;
            case 93997959:
                if (str.equals("brand")) {
                    return EnumC77609c.f316479k;
                }
                break;
            case 356491094:
                if (str.equals("lowTier")) {
                    return EnumC77609c.f316485q;
                }
                break;
            case 747805177:
                if (str.equals("positive")) {
                    return EnumC77609c.f316481m;
                }
                break;
            case 1054672970:
                if (str.equals("midTier")) {
                    return EnumC77609c.f316484p;
                }
                break;
            case 1124446108:
                if (str.equals("warning")) {
                    return EnumC77609c.f316480l;
                }
                break;
            case 1312628413:
                if (str.equals("standard")) {
                    return EnumC77609c.f316475g;
                }
                break;
        }
        return EnumC77609c.f316475g;
    }
}

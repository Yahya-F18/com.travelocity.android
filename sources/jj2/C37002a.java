package jj2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vb3.EnumC77615i;

/* compiled from: BadgeUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"", "Lvb3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvb3/i;", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj2.a */
/* loaded from: classes2.dex */
public final class C37002a {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: a */
    public static final EnumC77615i m110540a(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -290659282:
                    if (str.equals("featured")) {
                        return EnumC77615i.f316547h;
                    }
                    break;
                case 3237038:
                    if (str.equals("info")) {
                        return EnumC77615i.f316546g;
                    }
                    break;
                case 93997959:
                    if (str.equals("brand")) {
                        return EnumC77615i.f316548i;
                    }
                    break;
                case 747805177:
                    if (str.equals("positive")) {
                        return EnumC77615i.f316550k;
                    }
                    break;
                case 1124446108:
                    if (str.equals("warning")) {
                        return EnumC77615i.f316549j;
                    }
                    break;
                case 1189352828:
                    if (str.equals("emphasis")) {
                        return EnumC77615i.f316545f;
                    }
                    break;
                case 1312628413:
                    if (str.equals("standard")) {
                        return EnumC77615i.f316544e;
                    }
                    break;
            }
        }
        return EnumC77615i.f316544e;
    }
}

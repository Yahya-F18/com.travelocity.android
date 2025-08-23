package ot2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vb3.EnumC77615i;

/* compiled from: EGDSExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"", "Lvb3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvb3/i;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ot2.b */
/* loaded from: classes2.dex */
public final class C58336b {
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
    /* renamed from: a */
    public static final EnumC77615i m182572a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -290659282:
                if (lowerCase.equals("featured")) {
                    return EnumC77615i.f316547h;
                }
                break;
            case 3237038:
                if (lowerCase.equals("info")) {
                    return EnumC77615i.f316546g;
                }
                break;
            case 93997959:
                if (lowerCase.equals("brand")) {
                    return EnumC77615i.f316548i;
                }
                break;
            case 747805177:
                if (lowerCase.equals("positive")) {
                    return EnumC77615i.f316550k;
                }
                break;
            case 1124446108:
                if (lowerCase.equals("warning")) {
                    return EnumC77615i.f316549j;
                }
                break;
            case 1189352828:
                if (lowerCase.equals("emphasis")) {
                    return EnumC77615i.f316545f;
                }
                break;
            case 1312628413:
                if (lowerCase.equals("standard")) {
                    return EnumC77615i.f316544e;
                }
                break;
        }
        return EnumC77615i.f316544e;
    }
}

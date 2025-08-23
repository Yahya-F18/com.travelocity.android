package k32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import md0.um0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsHeadingSizeExtension.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"", "Lmd0/um0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/um0;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k32.b */
/* loaded from: classes19.dex */
public final class C38661b {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: a */
    public static final um0 m115584a(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case 78406:
                    if (str.equals("ONE")) {
                        return um0.f202300g;
                    }
                    break;
                case 82114:
                    if (str.equals("SIX")) {
                        return um0.f202305l;
                    }
                    break;
                case 83500:
                    if (str.equals("TWO")) {
                        return um0.f202301h;
                    }
                    break;
                case 2158258:
                    if (str.equals("FIVE")) {
                        return um0.f202304k;
                    }
                    break;
                case 2164006:
                    if (str.equals("FOUR")) {
                        return um0.f202303j;
                    }
                    break;
                case 65968239:
                    if (str.equals("EIGHT")) {
                        return um0.f202307n;
                    }
                    break;
                case 78792685:
                    if (str.equals("SEVEN")) {
                        return um0.f202306m;
                    }
                    break;
                case 79801726:
                    if (str.equals("THREE")) {
                        return um0.f202302i;
                    }
                    break;
            }
        }
        return um0.f202308o;
    }
}

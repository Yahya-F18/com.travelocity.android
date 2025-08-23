package k32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68177b;

/* compiled from: CardExtension.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"", "Lsb3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lsb3/b;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k32.a */
/* loaded from: classes19.dex */
public final class C38660a {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: a */
    public static final EnumC68177b m115583a(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1597441136:
                    if (str.equals("placeholder-dark")) {
                        return EnumC68177b.f272716h;
                    }
                    break;
                case -817598092:
                    if (str.equals("secondary")) {
                        return EnumC68177b.f272714f;
                    }
                    break;
                case -681210700:
                    if (str.equals("highlight")) {
                        return EnumC68177b.f272722n;
                    }
                    break;
                case -314765822:
                    if (str.equals("primary")) {
                        return EnumC68177b.f272713e;
                    }
                    break;
                case 2026548284:
                    if (str.equals("placeholder-light")) {
                        return EnumC68177b.f272715g;
                    }
                    break;
            }
        }
        return EnumC68177b.f272714f;
    }
}

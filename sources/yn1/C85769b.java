package yn1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z93.EnumC86966b;
import z93.EnumC86967c;

/* compiled from: NewMessageModuleUtility.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "Lz93/b;", "b", "(Ljava/lang/String;)Lz93/b;", "Lz93/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lz93/c;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yn1.b */
/* loaded from: classes18.dex */
public final class C85769b {
    @NotNull
    /* renamed from: a */
    public static final EnumC86967c m269312a(String str) {
        return Intrinsics.m123810e(str, "BORDERED") ? EnumC86967c.f359240e : EnumC86967c.f359239d;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: b */
    public static final EnumC86966b m269313b(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1597441136:
                    if (str.equals("placeholder-dark")) {
                        return EnumC86966b.f359227h;
                    }
                    break;
                case -817598092:
                    if (str.equals("secondary")) {
                        return EnumC86966b.f359225f;
                    }
                    break;
                case -681210700:
                    if (str.equals("highlight")) {
                        return EnumC86966b.f359233n;
                    }
                    break;
                case -314765822:
                    if (str.equals("primary")) {
                        return EnumC86966b.f359224e;
                    }
                    break;
                case 747805177:
                    if (str.equals("positive")) {
                        return EnumC86966b.f359234o;
                    }
                    break;
                case 2026548284:
                    if (str.equals("placeholder-light")) {
                        return EnumC86966b.f359226g;
                    }
                    break;
            }
        }
        return EnumC86966b.f359224e;
    }
}

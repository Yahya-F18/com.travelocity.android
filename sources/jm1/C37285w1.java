package jm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignalMapping.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"", "Ljm1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljm1/d;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.w1 */
/* loaded from: classes18.dex */
public final class C37285w1 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: a */
    public static final EnumC37216d m111468a(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1532445807:
                    if (str.equals("OFFER_CHANGED")) {
                        return EnumC37216d.f143024j;
                    }
                    break;
                case -1405860308:
                    if (str.equals("SESSION_TOKEN_UPDATED")) {
                        return EnumC37216d.f143034t;
                    }
                    break;
                case -227917116:
                    if (str.equals("PRICE_ADJUSTED")) {
                        return EnumC37216d.f143028n;
                    }
                    break;
                case -205622731:
                    if (str.equals("OPERATION_FAILED")) {
                        return EnumC37216d.f143033s;
                    }
                    break;
                case -101750263:
                    if (str.equals("SIGNAL_TYPE_INVALID")) {
                        return EnumC37216d.f143035u;
                    }
                    break;
                case 1559168990:
                    if (str.equals("GENERIC_TECHNICAL_ERROR")) {
                        return EnumC37216d.f143036v;
                    }
                    break;
            }
        }
        return EnumC37216d.f143030p;
    }
}

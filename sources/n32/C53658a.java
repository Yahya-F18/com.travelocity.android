package n32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cl0;
import org.jetbrains.annotations.NotNull;
import p32.FlightsSelectedJourneySection;
import p32.Pill;
import vb3.EnumC77615i;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: FlightDetailExtensions.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"", "Lvb3/i;", "b", "(Ljava/lang/String;)Lvb3/i;", "Lmd0/cl0;", "Lxb3/h;", "size", "Lxb3/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/cl0;Lxb3/h;)Lxb3/k;", "Lp32/q;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp32/q;)I", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n32.a */
/* loaded from: classes19.dex */
public final class C53658a {

    /* compiled from: FlightDetailExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n32.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f214980a;

        static {
            int[] iArr = new int[cl0.values().length];
            try {
                iArr[cl0.f189243h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[cl0.f189244i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f214980a = iArr;
        }
    }

    /* renamed from: a */
    public static final int m168272a(@NotNull FlightsSelectedJourneySection flightsSelectedJourneySection) {
        Intrinsics.checkNotNullParameter(flightsSelectedJourneySection, "<this>");
        if (flightsSelectedJourneySection.m185928c().size() <= 1) {
            return 0;
        }
        Iterator<Pill> it = flightsSelectedJourneySection.m185928c().iterator();
        int i14 = 0;
        while (true) {
            if (!it.hasNext()) {
                i14 = -1;
                break;
            }
            if (Intrinsics.m123810e(it.next().getPillId(), flightsSelectedJourneySection.getSelectedId())) {
                break;
            }
            i14++;
        }
        Integer numValueOf = Integer.valueOf(i14);
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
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
    public static final EnumC77615i m168273b(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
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
            }
        }
        return EnumC77615i.f316544e;
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC82441k m168274c(@NotNull cl0 cl0Var, @NotNull EnumC82438h size) {
        Intrinsics.checkNotNullParameter(cl0Var, "<this>");
        Intrinsics.checkNotNullParameter(size, "size");
        int i14 = a.f214980a[cl0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? new AbstractC82441k.Primary(size) : new AbstractC82441k.Tertiary(size, null, 2, null) : new AbstractC82441k.Secondary(size);
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC82441k m168275d(cl0 cl0Var, EnumC82438h enumC82438h, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC82438h = EnumC82438h.f340253g;
        }
        return m168274c(cl0Var, enumC82438h);
    }
}

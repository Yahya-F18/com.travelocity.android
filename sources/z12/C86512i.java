package z12;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kd3.AbstractC40124b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.cl0;
import md0.hn0;
import md0.ln3;
import org.jetbrains.annotations.NotNull;
import tc3.EnumC72105i;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import y12.ExperimentalPadding;
import y12.TabsConfig;

/* compiled from: EGDSMappers.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd0/hn0;", "Ltc3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/hn0;)Ltc3/i;", "Lmd0/cl0;", "Lxb3/h;", "size", "Lxb3/k;", "b", "(Lmd0/cl0;Lxb3/h;)Lxb3/k;", "", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)F", "Ly12/s;", "Landroidx/compose/foundation/layout/f1;", "e", "(Ly12/s;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "Ly12/t0;", "Lkd3/b;", "d", "(Ly12/t0;)Lkd3/b;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z12.i */
/* loaded from: classes19.dex */
public final class C86512i {

    /* compiled from: EGDSMappers.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z12.i$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f357006a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f357007b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f357008c;

        static {
            int[] iArr = new int[hn0.values().length];
            try {
                iArr[hn0.f192393i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[hn0.f192392h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[hn0.f192391g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f357006a = iArr;
            int[] iArr2 = new int[cl0.values().length];
            try {
                iArr2[cl0.f189242g.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[cl0.f189243h.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f357007b = iArr2;
            int[] iArr3 = new int[ln3.values().length];
            try {
                iArr3[ln3.f195112g.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[ln3.f195113h.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[ln3.f195114i.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            f357008c = iArr3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float m271482a(@org.jetbrains.annotations.NotNull java.lang.String r3, androidx.compose.runtime.InterfaceC3048a r4, int r5) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z12.C86512i.m271482a(java.lang.String, androidx.compose.runtime.a, int):float");
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC82441k m271483b(@NotNull cl0 cl0Var, @NotNull EnumC82438h size) {
        Intrinsics.checkNotNullParameter(cl0Var, "<this>");
        Intrinsics.checkNotNullParameter(size, "size");
        int i14 = a.f357007b[cl0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? new AbstractC82441k.Tertiary(size, null, 2, null) : new AbstractC82441k.Secondary(size) : new AbstractC82441k.Primary(size);
    }

    @NotNull
    /* renamed from: c */
    public static final EnumC72105i m271484c(hn0 hn0Var) {
        int i14 = hn0Var == null ? -1 : a.f357006a[hn0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC72105i.f289075f : EnumC72105i.f289077h : EnumC72105i.f289076g : EnumC72105i.f289075f;
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC40124b m271485d(@NotNull TabsConfig tabsConfig) {
        Intrinsics.checkNotNullParameter(tabsConfig, "<this>");
        int i14 = a.f357008c[tabsConfig.getType().ordinal()];
        if (i14 == 1) {
            return tabsConfig.getBorder() ? AbstractC40124b.c.f156113f : AbstractC40124b.d.f156116f;
        }
        if (i14 == 2) {
            return tabsConfig.getBorder() ? AbstractC40124b.e.f156120f : AbstractC40124b.f.f156122f;
        }
        if (i14 == 3) {
            return AbstractC40124b.c.f156113f;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC2006f1 m271486e(@NotNull ExperimentalPadding experimentalPadding, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(experimentalPadding, "<this>");
        interfaceC3048a.mo12271u(-1705798686);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1705798686, i14, -1, "com.eg.shareduicomponents.fastTrack.domain.mappers.toPaddingValues (EGDSMappers.kt:47)");
        }
        InterfaceC2006f1 interfaceC2006f1M7341d = C1998d1.m7341d(m271482a(experimentalPadding.getStart().getRawValue(), interfaceC3048a, 0), m271482a(experimentalPadding.getTop().getRawValue(), interfaceC3048a, 0), m271482a(experimentalPadding.getEnd().getRawValue(), interfaceC3048a, 0), m271482a(experimentalPadding.getBottom().getRawValue(), interfaceC3048a, 0));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7341d;
    }
}

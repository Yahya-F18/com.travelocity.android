package androidx.compose.foundation.layout;

import androidx.compose.p019ui.layout.InterfaceC3338r;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RowColumnImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ+\u0010\u000e\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000bJ+\u0010\u000f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u000bJ+\u0010\u0010\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u000bJ+\u0010\u0012\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/foundation/layout/s0;", "", "<init>", "()V", "", "Landroidx/compose/ui/layout/r;", "measurables", "", "availableHeight", "mainAxisSpacing", "d", "(Ljava/util/List;II)I", "h", "availableWidth", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.s0 */
/* loaded from: classes.dex */
public final class C2045s0 {

    /* renamed from: a */
    @NotNull
    public static final C2045s0 f10281a = new C2045s0();

    /* renamed from: a */
    public final int m7592a(@NotNull List<? extends InterfaceC3338r> measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableWidth);
        int size = measurables.size();
        int iMax = 0;
        float f14 = 0.0f;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC3338r interfaceC3338r = measurables.get(i14);
            float fM7506e = C2020j1.m7506e(C2020j1.m7504c(interfaceC3338r));
            if (fM7506e == 0.0f) {
                int iMin2 = Math.min(interfaceC3338r.mo14134W0(Integer.MAX_VALUE), availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableWidth - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC3338r.mo14136o0(iMin2));
            } else if (fM7506e > 0.0f) {
                f14 += fM7506e;
            }
        }
        int iRound = f14 == 0.0f ? 0 : availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableWidth - iMin, 0) / f14);
        int size2 = measurables.size();
        for (int i15 = 0; i15 < size2; i15++) {
            InterfaceC3338r interfaceC3338r2 = measurables.get(i15);
            float fM7506e2 = C2020j1.m7506e(C2020j1.m7504c(interfaceC3338r2));
            if (fM7506e2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC3338r2.mo14136o0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM7506e2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    /* renamed from: b */
    public final int m7593b(@NotNull List<? extends InterfaceC3338r> measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i14 = 0;
        float f14 = 0.0f;
        for (int i15 = 0; i15 < size; i15++) {
            InterfaceC3338r interfaceC3338r = measurables.get(i15);
            float fM7506e = C2020j1.m7506e(C2020j1.m7504c(interfaceC3338r));
            int iMo14134W0 = interfaceC3338r.mo14134W0(availableHeight);
            if (fM7506e == 0.0f) {
                i14 += iMo14134W0;
            } else if (fM7506e > 0.0f) {
                f14 += fM7506e;
                iMax = Math.max(iMax, Math.round(iMo14134W0 / fM7506e));
            }
        }
        return Math.round(iMax * f14) + i14 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    /* renamed from: c */
    public final int m7594c(@NotNull List<? extends InterfaceC3338r> measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableWidth);
        int size = measurables.size();
        int iMax = 0;
        float f14 = 0.0f;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC3338r interfaceC3338r = measurables.get(i14);
            float fM7506e = C2020j1.m7506e(C2020j1.m7504c(interfaceC3338r));
            if (fM7506e == 0.0f) {
                int iMin2 = Math.min(interfaceC3338r.mo14134W0(Integer.MAX_VALUE), availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableWidth - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC3338r.mo14132I0(iMin2));
            } else if (fM7506e > 0.0f) {
                f14 += fM7506e;
            }
        }
        int iRound = f14 == 0.0f ? 0 : availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableWidth - iMin, 0) / f14);
        int size2 = measurables.size();
        for (int i15 = 0; i15 < size2; i15++) {
            InterfaceC3338r interfaceC3338r2 = measurables.get(i15);
            float fM7506e2 = C2020j1.m7506e(C2020j1.m7504c(interfaceC3338r2));
            if (fM7506e2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC3338r2.mo14132I0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM7506e2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    /* renamed from: d */
    public final int m7595d(@NotNull List<? extends InterfaceC3338r> measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i14 = 0;
        float f14 = 0.0f;
        for (int i15 = 0; i15 < size; i15++) {
            InterfaceC3338r interfaceC3338r = measurables.get(i15);
            float fM7506e = C2020j1.m7506e(C2020j1.m7504c(interfaceC3338r));
            int iMo14133R0 = interfaceC3338r.mo14133R0(availableHeight);
            if (fM7506e == 0.0f) {
                i14 += iMo14133R0;
            } else if (fM7506e > 0.0f) {
                f14 += fM7506e;
                iMax = Math.max(iMax, Math.round(iMo14133R0 / fM7506e));
            }
        }
        return Math.round(iMax * f14) + i14 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    /* renamed from: e */
    public final int m7596e(@NotNull List<? extends InterfaceC3338r> measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i14 = 0;
        float f14 = 0.0f;
        for (int i15 = 0; i15 < size; i15++) {
            InterfaceC3338r interfaceC3338r = measurables.get(i15);
            float fM7506e = C2020j1.m7506e(C2020j1.m7504c(interfaceC3338r));
            int iMo14136o0 = interfaceC3338r.mo14136o0(availableWidth);
            if (fM7506e == 0.0f) {
                i14 += iMo14136o0;
            } else if (fM7506e > 0.0f) {
                f14 += fM7506e;
                iMax = Math.max(iMax, Math.round(iMo14136o0 / fM7506e));
            }
        }
        return Math.round(iMax * f14) + i14 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    /* renamed from: f */
    public final int m7597f(@NotNull List<? extends InterfaceC3338r> measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableHeight);
        int size = measurables.size();
        int iMax = 0;
        float f14 = 0.0f;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC3338r interfaceC3338r = measurables.get(i14);
            float fM7506e = C2020j1.m7506e(C2020j1.m7504c(interfaceC3338r));
            if (fM7506e == 0.0f) {
                int iMin2 = Math.min(interfaceC3338r.mo14136o0(Integer.MAX_VALUE), availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableHeight - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC3338r.mo14134W0(iMin2));
            } else if (fM7506e > 0.0f) {
                f14 += fM7506e;
            }
        }
        int iRound = f14 == 0.0f ? 0 : availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableHeight - iMin, 0) / f14);
        int size2 = measurables.size();
        for (int i15 = 0; i15 < size2; i15++) {
            InterfaceC3338r interfaceC3338r2 = measurables.get(i15);
            float fM7506e2 = C2020j1.m7506e(C2020j1.m7504c(interfaceC3338r2));
            if (fM7506e2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC3338r2.mo14134W0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM7506e2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    /* renamed from: g */
    public final int m7598g(@NotNull List<? extends InterfaceC3338r> measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i14 = 0;
        float f14 = 0.0f;
        for (int i15 = 0; i15 < size; i15++) {
            InterfaceC3338r interfaceC3338r = measurables.get(i15);
            float fM7506e = C2020j1.m7506e(C2020j1.m7504c(interfaceC3338r));
            int iMo14132I0 = interfaceC3338r.mo14132I0(availableWidth);
            if (fM7506e == 0.0f) {
                i14 += iMo14132I0;
            } else if (fM7506e > 0.0f) {
                f14 += fM7506e;
                iMax = Math.max(iMax, Math.round(iMo14132I0 / fM7506e));
            }
        }
        return Math.round(iMax * f14) + i14 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    /* renamed from: h */
    public final int m7599h(@NotNull List<? extends InterfaceC3338r> measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableHeight);
        int size = measurables.size();
        int iMax = 0;
        float f14 = 0.0f;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC3338r interfaceC3338r = measurables.get(i14);
            float fM7506e = C2020j1.m7506e(C2020j1.m7504c(interfaceC3338r));
            if (fM7506e == 0.0f) {
                int iMin2 = Math.min(interfaceC3338r.mo14136o0(Integer.MAX_VALUE), availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableHeight - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC3338r.mo14133R0(iMin2));
            } else if (fM7506e > 0.0f) {
                f14 += fM7506e;
            }
        }
        int iRound = f14 == 0.0f ? 0 : availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableHeight - iMin, 0) / f14);
        int size2 = measurables.size();
        for (int i15 = 0; i15 < size2; i15++) {
            InterfaceC3338r interfaceC3338r2 = measurables.get(i15);
            float fM7506e2 = C2020j1.m7506e(C2020j1.m7504c(interfaceC3338r2));
            if (fM7506e2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC3338r2.mo14133R0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM7506e2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }
}

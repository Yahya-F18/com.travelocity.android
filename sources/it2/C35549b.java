package it2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kb2.EnumC39121w;
import kb2.TripsSaveItemVM;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77835d;

/* compiled from: CoachMarkData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\n\"&\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"", "pageName", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)V", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Lvj0/d;", "signalProvider", "e", "(Ljava/lang/String;Lvj0/d;)V", "d", "", "Lit2/a;", "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Map;", "pageNameToCoachMarkDataMap", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: it2.b */
/* loaded from: classes2.dex */
public final class C35549b {

    /* renamed from: a */
    @NotNull
    public static final Map<String, CoachMarkData> f135805a = new LinkedHashMap();

    /* renamed from: a */
    public static final void m106119a(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        f135805a.remove(pageName);
    }

    /* renamed from: b */
    public static final String m106120b(@NotNull String pageName) {
        TripsSaveItemVM tripSaveItemVM;
        EnumC39121w source;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        CoachMarkData coachMarkData = f135805a.get(pageName);
        if (coachMarkData == null || (tripSaveItemVM = coachMarkData.getTripSaveItemVM()) == null || (source = tripSaveItemVM.getSource()) == null) {
            return null;
        }
        return source.name();
    }

    @NotNull
    /* renamed from: c */
    public static final Map<String, CoachMarkData> m106121c() {
        return f135805a;
    }

    /* renamed from: d */
    public static final void m106122d(@NotNull String pageName, @NotNull InterfaceC77835d signalProvider) {
        ShowCoachMarkData showCoachMarkData;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        CoachMarkData coachMarkData = f135805a.get(pageName);
        if (coachMarkData == null || (showCoachMarkData = coachMarkData.getShowCoachMarkData()) == null) {
            return;
        }
        signalProvider.publish(new C35553e(new HideCoachMarkData(pageName, showCoachMarkData.getTripsCoachMark())));
    }

    /* renamed from: e */
    public static final void m106123e(@NotNull String pageName, @NotNull InterfaceC77835d signalProvider) {
        ShowCoachMarkData showCoachMarkData;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        CoachMarkData coachMarkData = f135805a.get(pageName);
        if (coachMarkData == null || (showCoachMarkData = coachMarkData.getShowCoachMarkData()) == null) {
            return;
        }
        signalProvider.publish(new C35557i(showCoachMarkData));
    }
}

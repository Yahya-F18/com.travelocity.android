package rw1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.C88643b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import rw1.InterfaceC66098b0;
import tm.UniversalProfilePreferences;
import tm.UniversalProfileRedirectAction;
import tz2.InterfaceC74590v;

/* compiled from: SettingPreferences.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a=\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Ltm/lb;", "preferences", "Lrw1/c0;", "handler", "", "Lmd0/ox4;", "", "cardMap", "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltm/lb;Lrw1/c0;Ljava/util/Map;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw1.z */
/* loaded from: classes18.dex */
public final class C66145z {
    /* JADX WARN: Removed duplicated region for block: B:140:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0260  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m207429c(@org.jetbrains.annotations.NotNull final tm.UniversalProfilePreferences r34, @org.jetbrains.annotations.NotNull final rw1.InterfaceC66100c0 r35, @org.jetbrains.annotations.NotNull final java.util.Map<md0.ox4, java.lang.String> r36, androidx.compose.p019ui.Modifier r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 927
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rw1.C66145z.m207429c(tm.lb, rw1.c0, java.util.Map, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m207430d(CardData cardData, InterfaceC74590v interfaceC74590v, InterfaceC66100c0 interfaceC66100c0) {
        UniversalProfileRedirectAction action = cardData.getAction();
        C88643b.m278525a(action != null ? C66144y0.m207423c(action) : null, interfaceC74590v);
        interfaceC66100c0.handle(new InterfaceC66098b0.Redirect(cardData.getLink()));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m207431e(UniversalProfilePreferences universalProfilePreferences, InterfaceC66100c0 interfaceC66100c0, Map map, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m207429c(universalProfilePreferences, interfaceC66100c0, map, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

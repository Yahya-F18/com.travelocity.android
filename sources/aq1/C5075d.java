package aq1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zz2.C89025f;

/* compiled from: AttachTelemetryLogger.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\f\u0010\rJ5\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013²\u0006\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Laq1/d;", "", "<init>", "()V", "Laq1/a;", "componentName", "Lke/l;", "impressionAnalytics", "", "", "additionalData", "", "e", "(Laq1/a;Lke/l;Ljava/util/Map;Landroidx/compose/runtime/a;II)V", "reason", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Laq1/a;Ljava/lang/String;Ljava/util/Map;Landroidx/compose/runtime/a;II)V", "", "startTimeMillis", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aq1.d */
/* loaded from: classes18.dex */
public final class C5075d {

    /* renamed from: a */
    @NotNull
    public static final C5075d f27558a = new C5075d();

    /* renamed from: b */
    public static final int f27559b = 0;

    /* renamed from: d */
    public static final Unit m23995d(C5075d c5075d, EnumC5072a enumC5072a, String str, Map map, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c5075d.m23997c(enumC5072a, str, map, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m23996f(C5075d c5075d, EnumC5072a enumC5072a, ClientSideAnalytics clientSideAnalytics, Map map, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        c5075d.m23998e(enumC5072a, clientSideAnalytics, map, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: c */
    public final void m23997c(@NotNull final EnumC5072a componentName, @NotNull String reason, Map<String, String> map, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final String str;
        final Map<String, String> map2;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1254285553);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(componentName) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(reason) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(map) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            map2 = map;
            str = reason;
        } else {
            if (i17 != 0) {
                map = C41077t.m123590j();
            }
            Map<String, String> map3 = map;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1254285553, i16, -1, "com.eg.shareduicomponents.common.commonforpackage.attachLogging.AttachTelemetryLogger.LogAttachComponentHiddenState (AttachTelemetryLogger.kt:37)");
            }
            C89025f.m279687j("Attach_Android_" + componentName.name(), reason, map3, null, interfaceC3048aMo12172C, i16 & 1008, 8);
            str = reason;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            map2 = map3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aq1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5075d.m23995d(this.f27552d, componentName, str, map2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public final void m23998e(@NotNull final EnumC5072a componentName, ClientSideAnalytics clientSideAnalytics, Map<String, String> map, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Map<String, String> map2;
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-73043440);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(componentName) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(map) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            map2 = map;
        } else {
            if (i17 != 0) {
                clientSideAnalytics = null;
            }
            Map<String, String> mapM123590j = i18 != 0 ? C41077t.m123590j() : map;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-73043440, i16, -1, "com.eg.shareduicomponents.common.commonforpackage.attachLogging.AttachTelemetryLogger.LogAttachComponentVisibleState (AttachTelemetryLogger.kt:25)");
            }
            C89025f.m279691n("Attach_Android_" + componentName.name(), C41077t.m123598r(mapM123590j, TuplesKt.m122991a(clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null, clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null)), null, interfaceC3048aMo12172C, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            map2 = mapM123590j;
        }
        final ClientSideAnalytics clientSideAnalytics2 = clientSideAnalytics;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aq1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5075d.m23996f(this.f27546d, componentName, clientSideAnalytics2, map2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

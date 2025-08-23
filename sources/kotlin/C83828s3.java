package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsHeading;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.um0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qq1.C62931l;

/* compiled from: NotificationsTabHeading.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Ll2/h;", "elevation", "", "b", "(Ljava/lang/String;FLandroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr1.s3 */
/* loaded from: classes18.dex */
public final class C83828s3 {

    /* compiled from: NotificationsTabHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.s3$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f345902d;

        public a(String str) {
            this.f345902d = str;
        }

        /* renamed from: a */
        public final void m263959a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(592168715, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.NotificationsTabHeading.<anonymous> (NotificationsTabHeading.kt:24)");
            }
            EgdsHeading egdsHeading = new EgdsHeading(this.f345902d, um0.f202302i);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "NotificationsTabHeading");
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C62931l.m195906b(C2043r1.m7573h(C1998d1.m7351n(modifierM15206a, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48136D5(interfaceC3048a, i15)), 0.0f, 1, null), egdsHeading, null, null, 0, interfaceC3048a, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m263959a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m263957b(@NotNull final String text, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1738888505);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1738888505, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.NotificationsTabHeading (NotificationsTabHeading.kt:19)");
            }
            C2774l3.m10993a(null, null, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, f14, C76975c.m241308e(592168715, true, new a(text), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 12) & 458752) | 1572864, 27);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.r3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83828s3.m263958c(text, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m263958c(String str, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263957b(str, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

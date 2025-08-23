package p667v9;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2711a4;
import androidx.compose.material.SnackbarKt;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;

/* compiled from: ShowkaseErrorScreen.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "errorText", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "showkase_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v9.p */
/* loaded from: classes12.dex */
public final class C77432p {

    /* compiled from: ShowkaseErrorScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.p$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f314844d;

        /* renamed from: e */
        public final /* synthetic */ int f314845e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, int i14) {
            super(2);
            this.f314844d = str;
            this.f314845e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(419974943, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseErrorScreen.<anonymous>.<anonymous> (ShowkaseErrorScreen.kt:17)");
            }
            C2711a4.m10603b(this.f314844d, C1998d1.m7348k(Modifier.INSTANCE, C77422f.m242882a()), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a, (this.f314845e & 14) | 48, 0, 131068);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ShowkaseErrorScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.p$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f314846d;

        /* renamed from: e */
        public final /* synthetic */ int f314847e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, int i14) {
            super(2);
            this.f314846d = str;
            this.f314847e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77432p.m242976a(this.f314846d, interfaceC3048a, C53512x1.m167679a(this.f314847e | 1));
        }
    }

    /* renamed from: a */
    public static final void m242976a(@NotNull String errorText, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(594388046);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(errorText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(594388046, i15, -1, "com.airbnb.android.showkase.ui.ShowkaseErrorScreen (ShowkaseErrorScreen.kt:13)");
            }
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7569d = C2043r1.m7569d(companion, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12197N(-483455358);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m());
            InterfaceC3450c3 interfaceC3450c3 = (InterfaceC3450c3) interfaceC3048aMo12172C.mo12231e(C3448c1.m14939t());
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13980c = C3297c0.m13980c(modifierM7569d);
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            interfaceC3048aMo12172C.mo12211U();
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC42755d, companion2.m14359c());
            C53451i3.m167457c(interfaceC3048aM167455a, enumC42771t, companion2.m14360d());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3450c3, companion2.m14364h());
            interfaceC3048aMo12172C.mo12280x();
            function3M13980c.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2044s c2044s = C2044s.f10280a;
            SnackbarKt.m10556c(C1998d1.m7348k(companion, C77422f.m242884c()), null, false, null, 0L, 0L, 0.0f, C76975c.m241305b(interfaceC3048aMo12172C, 419974943, true, new a(errorText, i15)), interfaceC3048aMo12172C, 12582918, WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new b(errorText, i14));
    }
}

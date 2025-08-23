package ys1;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC33731g0;
import kotlin.C33721b0;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.C33744n;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.SocialConnectionsClientContextInput;
import md0.SocialConnectionsProfileDetailsRequestInput;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p658v0.C76975c;
import xs1.C83945v0;
import ys1.AbstractC86032e;
import ys1.C86044i;

/* compiled from: ConnectionHubNavHost.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"", "startDestination", "", "d", "(Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lmd0/zh3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/zh3;", "h", "()Lmd0/zh3;", "clientContextInput", "connections_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ys1.i */
/* loaded from: classes18.dex */
public final class C86044i {

    /* renamed from: a */
    @NotNull
    public static final SocialConnectionsClientContextInput f354947a = new SocialConnectionsClientContextInput(xx1.f206411o, null, zl2.f207715k, 2, null);

    /* compiled from: ConnectionHubNavHost.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ys1.i$a */
    public static final class a implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f354948d;

        public a(C33721b0 c33721b0) {
            this.f354948d = c33721b0;
        }

        /* renamed from: a */
        public final void m270201a(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
            String string;
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (C3049b.m12463J()) {
                C3049b.m12472S(14016630, i14, -1, "com.eg.shareduicomponents.connections.socialconnections.ConnectionHubNavigation.<anonymous>.<anonymous>.<anonymous> (ConnectionHubNavHost.kt:35)");
            }
            Bundle arguments = backStackEntry.getArguments();
            if (arguments == null || (string = arguments.getString("userToken")) == null) {
                string = "";
            }
            C86046i1.m270207b(null, C86044i.m270200h(), new SocialConnectionsProfileDetailsRequestInput(!StringsKt.m130339n0(string) ? new AbstractC46506w0.Present(string) : AbstractC46506w0.a.f186573b), null, null, null, false, null, null, null, this.f354948d, interfaceC3048a, 0, 0, 1017);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m270201a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConnectionHubNavHost.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ys1.i$b */
    public static final class b implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f354949d;

        public b(C33721b0 c33721b0) {
            this.f354949d = c33721b0;
        }

        /* renamed from: a */
        public final void m270202a(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(508420461, i14, -1, "com.eg.shareduicomponents.connections.socialconnections.ConnectionHubNavigation.<anonymous>.<anonymous>.<anonymous> (ConnectionHubNavHost.kt:47)");
            }
            C86052k1.m270211b(null, C86044i.m270200h(), null, null, null, false, null, null, null, new C86053l(), this.f354949d, interfaceC3048a, 0, 0, 509);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m270202a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConnectionHubNavHost.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ys1.i$c */
    public static final class c implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f354950d;

        public c(C33721b0 c33721b0) {
            this.f354950d = c33721b0;
        }

        /* renamed from: h */
        public static final Unit m270204h(C33721b0 c33721b0) {
            c33721b0.m100283f0();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m270205g(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1187602898, i14, -1, "com.eg.shareduicomponents.connections.socialconnections.ConnectionHubNavigation.<anonymous>.<anonymous>.<anonymous> (ConnectionHubNavHost.kt:55)");
            }
            SocialConnectionsClientContextInput socialConnectionsClientContextInputM270139B = C86022a1.m270139B();
            interfaceC3048a.mo12271u(-937577879);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f354950d);
            final C33721b0 c33721b0 = this.f354950d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ys1.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86044i.c.m270204h(c33721b0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C83945v0.m264248b(null, socialConnectionsClientContextInputM270139B, null, null, null, false, null, null, null, (Function0) objMo12199O, C86022a1.m270139B(), this.f354950d, interfaceC3048a, 0, 0, 509);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m270205g(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270196d(final java.lang.String r9, androidx.compose.runtime.InterfaceC3048a r10, final int r11, final int r12) {
        /*
            r0 = 1286880561(0x4cb43d31, float:9.449716E7)
            androidx.compose.runtime.a r6 = r10.mo12172C(r0)
            r10 = r11 & 6
            r1 = 2
            if (r10 != 0) goto L1b
            r10 = r12 & 1
            if (r10 != 0) goto L18
            boolean r10 = r6.mo12268t(r9)
            if (r10 == 0) goto L18
            r10 = 4
            goto L19
        L18:
            r10 = r1
        L19:
            r10 = r10 | r11
            goto L1c
        L1b:
            r10 = r11
        L1c:
            r2 = r10 & 3
            if (r2 != r1) goto L2c
            boolean r1 = r6.mo12229d()
            if (r1 != 0) goto L27
            goto L2c
        L27:
            r6.mo12256p()
            goto La1
        L2c:
            r6.mo12207S()
            r1 = r11 & 1
            if (r1 == 0) goto L45
            boolean r1 = r6.mo12259q()
            if (r1 == 0) goto L3a
            goto L45
        L3a:
            r6.mo12256p()
            r1 = r12 & 1
            if (r1 == 0) goto L43
        L41:
            r10 = r10 & (-15)
        L43:
            r2 = r9
            goto L50
        L45:
            r1 = r12 & 1
            if (r1 == 0) goto L43
            ys1.e$a r9 = ys1.AbstractC86032e.a.f354902b
            java.lang.String r9 = r9.getRoute()
            goto L41
        L50:
            r6.mo12189J()
            boolean r9 = androidx.compose.runtime.C3049b.m12463J()
            if (r9 == 0) goto L5f
            r9 = -1
            java.lang.String r1 = "com.eg.shareduicomponents.connections.socialconnections.ConnectionHubNavigation (ConnectionHubNavHost.kt:22)"
            androidx.compose.runtime.C3049b.m12472S(r0, r10, r9, r1)
        L5f:
            r9 = 0
            i7.j0[] r0 = new kotlin.AbstractC33737j0[r9]
            i7.b0 r1 = p338j7.C36208j.m108295e(r0, r6, r9)
            r9 = -928016225(0xffffffffc8af989f, float:-359620.97)
            r6.mo12271u(r9)
            boolean r9 = r6.mo12203Q(r1)
            java.lang.Object r0 = r6.mo12199O()
            if (r9 != 0) goto L7e
            androidx.compose.runtime.a$a r9 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r9 = r9.m12453a()
            if (r0 != r9) goto L86
        L7e:
            ys1.f r0 = new ys1.f
            r0.<init>()
            r6.mo12187I(r0)
        L86:
            r5 = r0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6.mo12262r()
            int r9 = r10 << 3
            r7 = r9 & 112(0x70, float:1.57E-43)
            r8 = 12
            r3 = 0
            r4 = 0
            p338j7.C36209k.m108300b(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r9 = androidx.compose.runtime.C3049b.m12463J()
            if (r9 == 0) goto La0
            androidx.compose.runtime.C3049b.m12471R()
        La0:
            r9 = r2
        La1:
            n0.i2 r10 = r6.mo12181F()
            if (r10 == 0) goto Laf
            ys1.g r0 = new ys1.g
            r0.<init>()
            r10.mo12535a(r0)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ys1.C86044i.m270196d(java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m270197e(C33721b0 c33721b0, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        C36207i.m108290b(NavHost, AbstractC86032e.b.f354903b.getRoute() + "?userToken={userToken}", C41062e.m123518e(C33730g.m100094a("userToken", new Function1() { // from class: ys1.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C86044i.m270198f((C33742m) obj);
            }
        })), null, C76975c.m241306c(14016630, true, new a(c33721b0)), 4, null);
        C36207i.m108290b(NavHost, AbstractC86032e.c.f354904b.getRoute(), null, null, C76975c.m241306c(508420461, true, new b(c33721b0)), 6, null);
        C36207i.m108290b(NavHost, AbstractC86032e.a.f354902b.getRoute(), null, null, C76975c.m241306c(-1187602898, true, new c(c33721b0)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m270198f(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        navArgument.m100203b(null);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m270199g(String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270196d(str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: h */
    public static final SocialConnectionsClientContextInput m270200h() {
        return f354947a;
    }
}

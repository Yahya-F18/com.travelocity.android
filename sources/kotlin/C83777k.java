package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import ge.EgdsParagraph;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.io0;
import md0.um0;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import os1.PushOptInReminderModel;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qq1.C62931l;
import qq1.C62940u;
import sz2.InterfaceC71247a;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tr1.C74043a;
import ur1.C76279z;

/* compiled from: AppShellPushOptInReminder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\u001aQ\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001ac\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001aK\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Los1/c;", "model", "Lsz2/a;", "notificationPermissionRequester", "Ltr1/a;", "tracking", "Lkotlin/Function0;", "", "onDismissClick", "onEnableClick", "o", "(Landroidx/compose/ui/Modifier;Los1/c;Lsz2/a;Ltr1/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "heading", "body", "action01Text", "action02Text", "imageUrl", "notificationPermission", "s", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsz2/a;Ltr1/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "w", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "u", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "k", "(Ljava/lang/String;Ljava/lang/String;Lsz2/a;Ltr1/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.k */
/* loaded from: classes18.dex */
public final class C83777k {

    /* compiled from: AppShellPushOptInReminder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PushOptInReminderModel f345540d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC71247a f345541e;

        /* renamed from: f */
        public final /* synthetic */ C74043a f345542f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f345543g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f345544h;

        public a(PushOptInReminderModel pushOptInReminderModel, InterfaceC71247a interfaceC71247a, C74043a c74043a, Function0<Unit> function0, Function0<Unit> function02) {
            this.f345540d = pushOptInReminderModel;
            this.f345541e = interfaceC71247a;
            this.f345542f = c74043a;
            this.f345543g = function0;
            this.f345544h = function02;
        }

        /* renamed from: a */
        public final void m263779a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1464589442, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.AppShellPushOptInReminder.<anonymous> (AppShellPushOptInReminder.kt:56)");
            }
            PushOptInReminderModel pushOptInReminderModel = this.f345540d;
            C83777k.m263771s(pushOptInReminderModel.getHeading(), pushOptInReminderModel.getBody(), pushOptInReminderModel.getAction01(), pushOptInReminderModel.getAction02(), pushOptInReminderModel.getImageUrl(), this.f345541e, this.f345542f, this.f345543g, this.f345544h, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m263779a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NoTestCoverageGenerated
    /* renamed from: k */
    public static final void m263763k(final String str, final String str2, final InterfaceC71247a interfaceC71247a, final C74043a c74043a, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(416671243);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC71247a) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c74043a) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function03 = function0;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(416671243, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.Actions (AppShellPushOptInReminder.kt:166)");
            }
            interfaceC3048aMo12172C.mo12271u(-447357635);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC71247a.a aVar = InterfaceC71247a.a.f285453f;
            interfaceC3048aMo12172C.mo12271u(-447350202);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c74043a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: xr1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83777k.m263764l(c74043a, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C76279z.m238969c(interfaceC53449i1, interfaceC71247a, aVar, (Function1) objMo12199O2, interfaceC3048aMo12172C, ((i15 >> 3) & 112) | 390);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            int i17 = i15;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(companion2, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "Action01");
            EnumC72105i enumC72105i = EnumC72105i.f289077h;
            AbstractC72106j.c cVar = new AbstractC72106j.c(str, enumC72105i, false, false, 0.0f, 0, null, 124, null);
            int i18 = AbstractC72106j.c.f289105k;
            C18409b0.m45711a(cVar, modifierM15206a, function03, false, interfaceC3048aMo12172C, i18 | 48 | ((i17 >> 6) & 896), 8);
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(companion2, "Action02"), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null);
            AbstractC72106j.c cVar2 = new AbstractC72106j.c(str2, enumC72105i, false, false, 0.0f, 0, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(-289488063);
            boolean z14 = (i17 & 458752) == 131072;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: xr1.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83777k.m263765m(interfaceC53449i1, function02);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar2, modifierM7352o, (Function0) objMo12199O3, false, interfaceC3048aMo12172C, i18, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83777k.m263766n(str, str2, interfaceC71247a, c74043a, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m263764l(C74043a c74043a, boolean z14) {
        if (z14) {
            c74043a.m233472h();
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m263765m(InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m263766n(String str, String str2, InterfaceC71247a interfaceC71247a, C74043a c74043a, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263763k(str, str2, interfaceC71247a, c74043a, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263767o(androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final os1.PushOptInReminderModel r26, @org.jetbrains.annotations.NotNull final sz2.InterfaceC71247a r27, @org.jetbrains.annotations.NotNull final tr1.C74043a r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C83777k.m263767o(androidx.compose.ui.Modifier, os1.c, sz2.a, tr1.a, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m263768p() {
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m263769q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m263770r(Modifier modifier, PushOptInReminderModel pushOptInReminderModel, InterfaceC71247a interfaceC71247a, C74043a c74043a, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263767o(modifier, pushOptInReminderModel, interfaceC71247a, c74043a, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    /* renamed from: s */
    public static final void m263771s(final String str, final String str2, final String str3, final String str4, final String str5, final InterfaceC71247a interfaceC71247a, final C74043a c74043a, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function03;
        Function0<Unit> function04;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2111138442);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str5) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC71247a) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c74043a) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 8388608 : 4194304;
        } else {
            function03 = function0;
        }
        if ((100663296 & i14) == 0) {
            function04 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function04) ? 67108864 : 33554432;
        } else {
            function04 = function02;
        }
        if ((38347923 & i15) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2111138442, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CardContent (AppShellPushOptInReminder.kt:89)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            int i17 = i15;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i16)), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m263775w(str5, interfaceC3048aMo12172C, (i17 >> 12) & 14);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m263773u(str, str2, interfaceC3048aMo12172C, i17 & WebSocketProtocol.PAYLOAD_SHORT);
            int i18 = i17 >> 9;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            m263763k(str3, str4, interfaceC71247a, c74043a, function03, function04, interfaceC3048a2, ((i17 >> 6) & WebSocketProtocol.PAYLOAD_SHORT) | (i18 & 896) | (i18 & 7168) | (57344 & i18) | (i18 & 458752));
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83777k.m263772t(str, str2, str3, str4, str5, interfaceC71247a, c74043a, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m263772t(String str, String str2, String str3, String str4, String str5, InterfaceC71247a interfaceC71247a, C74043a c74043a, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263771s(str, str2, str3, str4, str5, interfaceC71247a, c74043a, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    /* renamed from: u */
    public static final void m263773u(final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-955450961);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-955450961, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.Description (AppShellPushOptInReminder.kt:136)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C62931l.m195906b(C3519q2.m15206a(companion, "Heading"), new EgdsHeading(str, um0.f202305l), null, null, 0, interfaceC3048aMo12172C, 6, 28);
            C62940u.m195924b(C1998d1.m7352o(C3519q2.m15206a(companion, "Body"), 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), null, true, null, null, 0, new EgdsParagraph(str2, io0.f193082h), interfaceC3048aMo12172C, 384, 58);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83777k.m263774v(str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m263774v(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263773u(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    /* renamed from: w */
    public static final void m263775w(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2020239439);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2020239439, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.Icon (AppShellPushOptInReminder.kt:115)");
            }
            float fM48444q4 = C18518c.f60317a.m48444q4(interfaceC3048aMo12172C, C18518c.f60318b);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Image");
            interfaceC3048aMo12172C.mo12271u(2047585397);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: xr1.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83777k.m263777y((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(str, false, null, false, 14, null), C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), null, new AbstractC62205g.SizeValue(fM48444q4, fM48444q4, null), EnumC62199a.f247572i, null, null, 0, false, null, null, null, null, interfaceC3048a2, 24576, 0, 8164);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83777k.m263776x(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m263776x(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263775w(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m263777y(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }
}

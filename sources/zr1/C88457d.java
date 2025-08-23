package zr1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.eg.sharedui.NoTestCoverageGenerated;
import cs1.C20608r;
import gs1.ConversationTopBarDto;
import kotlin.C53512x1;
import kotlin.C83826s1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.OptionalContextInput;
import sz2.InterfaceC71247a;
import ur1.C76257d;
import ur1.CommunicationCenterAppContext;
import zr1.InterfaceC88459f;

/* compiled from: CommunicationCenterScreen.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u00ad\u0001\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\t2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lur1/d;", "clickProvider", "Lsz2/a;", "pushNotificationHelper", "Lur1/e;", "communicationCenterAppContext", "Lma/w0;", "Lmd0/cj2;", "optionalContextInput", "", "shouldDisplayPushOptInReminder", "Lzr1/f;", "uiState", "refreshNotificationList", "Lkotlin/Function1;", "Lgs1/a;", "", "onConversationClick", "Lzr1/e;", "sharedData", "Lkotlin/Function0;", "onTabSwipeChange", "onTabChange", "Lkotlin/Function2;", "Landroidx/compose/ui/Modifier;", "portraitDetailContent", "d", "(Lur1/d;Lsz2/a;Lur1/e;Lma/w0;ZLzr1/f;ZLkotlin/jvm/functions/Function1;Lzr1/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zr1.d */
/* loaded from: classes18.dex */
public final class C88457d {

    /* compiled from: CommunicationCenterScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zr1.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC88459f f366150d;

        /* renamed from: e */
        public final /* synthetic */ boolean f366151e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<OptionalContextInput> f366152f;

        /* renamed from: g */
        public final /* synthetic */ C76257d f366153g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC71247a f366154h;

        /* renamed from: i */
        public final /* synthetic */ CommunicationCenterAppContext f366155i;

        /* renamed from: j */
        public final /* synthetic */ boolean f366156j;

        /* renamed from: k */
        public final /* synthetic */ CommunicationCenterSharedData f366157k;

        /* renamed from: l */
        public final /* synthetic */ Function1<ConversationTopBarDto, Unit> f366158l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f366159m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f366160n;

        /* renamed from: o */
        public final /* synthetic */ Function4<ConversationTopBarDto, Modifier, InterfaceC3048a, Integer, Unit> f366161o;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC88459f interfaceC88459f, boolean z14, AbstractC46506w0<OptionalContextInput> abstractC46506w0, C76257d c76257d, InterfaceC71247a interfaceC71247a, CommunicationCenterAppContext communicationCenterAppContext, boolean z15, CommunicationCenterSharedData communicationCenterSharedData, Function1<? super ConversationTopBarDto, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, Function4<? super ConversationTopBarDto, ? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
            this.f366150d = interfaceC88459f;
            this.f366151e = z14;
            this.f366152f = abstractC46506w0;
            this.f366153g = c76257d;
            this.f366154h = interfaceC71247a;
            this.f366155i = communicationCenterAppContext;
            this.f366156j = z15;
            this.f366157k = communicationCenterSharedData;
            this.f366158l = function1;
            this.f366159m = function0;
            this.f366160n = function02;
            this.f366161o = function4;
        }

        /* renamed from: a */
        public final void m278250a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(772774421, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.CommunicationCenterScreen.<anonymous> (CommunicationCenterScreen.kt:36)");
            }
            InterfaceC88459f interfaceC88459f = this.f366150d;
            if (Intrinsics.m123810e(interfaceC88459f, InterfaceC88459f.b.f366166a)) {
                interfaceC3048a.mo12271u(850740346);
                interfaceC3048a.mo12209T(-942387544, Boolean.valueOf(this.f366151e));
                C83826s1.m263945q(null, this.f366152f, false, this.f366153g, this.f366154h, this.f366155i, this.f366156j, true, null, interfaceC3048a, 12582912, 261);
                interfaceC3048a.mo12219Y();
                interfaceC3048a.mo12262r();
            } else {
                if (!Intrinsics.m123810e(interfaceC88459f, InterfaceC88459f.a.f366165a)) {
                    interfaceC3048a.mo12271u(-942389516);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(851365585);
                C20608r.m60414v(this.f366153g, this.f366156j, this.f366154h, this.f366155i, this.f366152f, this.f366151e, this.f366157k, this.f366158l, this.f366159m, this.f366160n, null, this.f366161o, interfaceC3048a, 0, 0, 1024);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m278250a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0119  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278246d(@org.jetbrains.annotations.NotNull final ur1.C76257d r24, @org.jetbrains.annotations.NotNull final sz2.InterfaceC71247a r25, @org.jetbrains.annotations.NotNull final ur1.CommunicationCenterAppContext r26, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.OptionalContextInput> r27, final boolean r28, @org.jetbrains.annotations.NotNull final zr1.InterfaceC88459f r29, final boolean r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super gs1.ConversationTopBarDto, kotlin.Unit> r31, zr1.CommunicationCenterSharedData r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, kotlin.jvm.functions.Function4<? super gs1.ConversationTopBarDto, ? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zr1.C88457d.m278246d(ur1.d, sz2.a, ur1.e, ma.w0, boolean, zr1.f, boolean, kotlin.jvm.functions.Function1, zr1.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m278247e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m278248f() {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m278249g(C76257d c76257d, InterfaceC71247a interfaceC71247a, CommunicationCenterAppContext communicationCenterAppContext, AbstractC46506w0 abstractC46506w0, boolean z14, InterfaceC88459f interfaceC88459f, boolean z15, Function1 function1, CommunicationCenterSharedData communicationCenterSharedData, Function0 function0, Function0 function02, Function4 function4, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m278246d(c76257d, interfaceC71247a, communicationCenterAppContext, abstractC46506w0, z14, interfaceC88459f, z15, function1, communicationCenterSharedData, function0, function02, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}

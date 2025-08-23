package kotlin;

import a03.C0083j;
import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import bs1.C6982b;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jg1.CommunicationCenterQuery;
import jg1.CommunicationCenterUpdateNotificationsStateMutation;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.ActionCards;
import lg1.Banner;
import lg1.CommunicationCenterNotifications;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.f30;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC63015x;
import rz2.C66892f0;
import sz2.InterfaceC71247a;
import tr1.C74043a;
import tr1.C74047e;
import tz2.InterfaceC74590v;
import ur1.C76257d;
import ur1.C76271r;
import ur1.CommunicationCenterAppContext;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationCenter.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aq\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001ao\u0010\u001c\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001e\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a)\u0010\"\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\"\u0010#\u001a/\u0010%\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b%\u0010&\u001aa\u0010-\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u00182\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0003¢\u0006\u0004\b-\u0010.¨\u00060²\u0006\u000e\u0010/\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "contextInput", "Lma/w0;", "Lmd0/cj2;", "optionalContextInput", "", "enableAutoPersistedQueries", "Lur1/d;", "clickProvider", "Lsz2/a;", "notificationPermissionHelper", "Lur1/e;", "communicationCenterAppContext", "shouldDisplayPushOptInReminder", "shouldDisplayHeader", "Lkotlin/Function0;", "", "onAllNotificationsRead", "q", "(Lmd0/u40;Lma/w0;ZLur1/d;Lsz2/a;Lur1/e;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Ljg1/e$d;", "state", "La03/j;", "mutationViewModel", "Ltr1/a;", "tracking", "r", "(Ln0/d3;La03/j;Lur1/d;Lsz2/a;Lur1/e;Ltr1/a;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "D", "(Landroidx/compose/runtime/a;I)V", "Llg1/h;", "banner", "A", "(Lur1/e;Llg1/h;Lur1/d;Landroidx/compose/runtime/a;I)V", "tryAgainAction", "y", "(Lur1/e;Llg1/h;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Llg1/x2;", "notificationsTab", "notificationPermission", "sharedUIMutationsViewModel", "Llg1/a;", "pushOptInReminder", "F", "(Llg1/x2;Lur1/d;Lsz2/a;La03/j;Llg1/a;Ltr1/a;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "scrollStateValue", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.s1 */
/* loaded from: classes18.dex */
public final class C83826s1 {

    /* compiled from: CommunicationCenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterKt$CommunicationCenter$2$1", m123675f = "CommunicationCenter.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xr1.s1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f345887d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<CommunicationCenterQuery.Data> f345888e;

        /* renamed from: f */
        public final /* synthetic */ CommunicationCenterQuery f345889f;

        /* renamed from: g */
        public final /* synthetic */ ViewMetadata f345890g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<CommunicationCenterQuery.Data> interfaceC0087n, CommunicationCenterQuery communicationCenterQuery, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f345888e = interfaceC0087n;
            this.f345889f = communicationCenterQuery;
            this.f345890g = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f345888e, this.f345889f, this.f345890g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f345887d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f345888e.mo242w(this.f345889f, EnumC81214a.f335354d, EnumC76865f.f311913e, true, this.f345890g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommunicationCenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.s1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<CommunicationCenterQuery.Data>> f345891d;

        /* renamed from: e */
        public final /* synthetic */ C76257d f345892e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC71247a f345893f;

        /* renamed from: g */
        public final /* synthetic */ CommunicationCenterAppContext f345894g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f345895h;

        /* renamed from: i */
        public final /* synthetic */ boolean f345896i;

        /* renamed from: j */
        public final /* synthetic */ boolean f345897j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f345898k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<CommunicationCenterQuery.Data>> interfaceC53426d3, C76257d c76257d, InterfaceC71247a interfaceC71247a, CommunicationCenterAppContext communicationCenterAppContext, InterfaceC74590v interfaceC74590v, boolean z14, boolean z15, Function0<Unit> function0) {
            this.f345891d = interfaceC53426d3;
            this.f345892e = c76257d;
            this.f345893f = interfaceC71247a;
            this.f345894g = communicationCenterAppContext;
            this.f345895h = interfaceC74590v;
            this.f345896i = z14;
            this.f345897j = z15;
            this.f345898k = function0;
        }

        /* renamed from: a */
        public final void m263955a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-171937883, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenter.<anonymous> (CommunicationCenter.kt:101)");
            }
            C83826s1.m263946r(this.f345891d, C66892f0.m209696u(interfaceC3048a, 0), this.f345892e, this.f345893f, this.f345894g, new C74043a(this.f345895h, C74047e.f299171a), this.f345896i, this.f345897j, this.f345898k, interfaceC3048a, C0083j.f360e << 3, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m263955a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m263915A(final CommunicationCenterAppContext communicationCenterAppContext, final Banner banner, final C76257d c76257d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(227849093);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(communicationCenterAppContext) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(banner) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c76257d) : interfaceC3048aMo12172C.mo12203Q(c76257d) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(227849093, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterErrorView (CommunicationCenter.kt:187)");
            }
            interfaceC3048aMo12172C.mo12271u(-1951471501);
            boolean z14 = (i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(c76257d));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xr1.q1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83826s1.m263916B(c76257d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m263953y(communicationCenterAppContext, banner, (Function0) objMo12199O, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.r1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83826s1.m263917C(communicationCenterAppContext, banner, c76257d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m263916B(C76257d c76257d) {
        c76257d.m238896k();
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m263917C(CommunicationCenterAppContext communicationCenterAppContext, Banner banner, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263915A(communicationCenterAppContext, banner, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m263918D(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(878657491);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(878657491, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterLoadingView (CommunicationCenter.kt:178)");
            }
            C6982b.m29803b(interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83826s1.m263919E(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m263919E(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263918D(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fd  */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263920F(final lg1.CommunicationCenterNotifications r25, final ur1.C76257d r26, final sz2.InterfaceC71247a r27, final a03.C0083j r28, final lg1.ActionCards r29, final tr1.C74043a r30, boolean r31, final boolean r32, final kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C83826s1.m263920F(lg1.x2, ur1.d, sz2.a, a03.j, lg1.a, tr1.a, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final Unit m263921G(InterfaceC53449i1 interfaceC53449i1, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m263922H(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final boolean m263923I(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: J */
    public static final void m263924J(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: K */
    public static final Unit m263925K(List list, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata, C74043a c74043a, CommunicationCenterNotifications communicationCenterNotifications, final C76257d c76257d, final Function0 function0) {
        if (!list.isEmpty()) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC63015x) it.next()).getCardId());
            }
            C0083j.m232r3(c0083j, new CommunicationCenterUpdateNotificationsStateMutation(contextInput, arrayList, f30.f190818h), null, viewMetadata, new Function1() { // from class: xr1.i1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C83826s1.m263926L(c76257d, function0, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
        c74043a.m233487y(communicationCenterNotifications);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m263926L(C76257d c76257d, Function0 function0, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Success) {
            c76257d.m238891f();
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m263927M(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m263924J(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m263928N(CommunicationCenterNotifications communicationCenterNotifications, C76257d c76257d, InterfaceC71247a interfaceC71247a, C0083j c0083j, ActionCards actionCards, C74043a c74043a, boolean z14, boolean z15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263920F(communicationCenterNotifications, c76257d, interfaceC71247a, c0083j, actionCards, c74043a, z14, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0105  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263945q(md0.ContextInput r26, ma.AbstractC46506w0<md0.OptionalContextInput> r27, boolean r28, @org.jetbrains.annotations.NotNull final ur1.C76257d r29, @org.jetbrains.annotations.NotNull final sz2.InterfaceC71247a r30, @org.jetbrains.annotations.NotNull final ur1.CommunicationCenterAppContext r31, boolean r32, boolean r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 775
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C83826s1.m263945q(md0.u40, ma.w0, boolean, ur1.d, sz2.a, ur1.e, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263946r(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<jg1.CommunicationCenterQuery.Data>> r18, @org.jetbrains.annotations.NotNull final a03.C0083j r19, @org.jetbrains.annotations.NotNull final ur1.C76257d r20, @org.jetbrains.annotations.NotNull final sz2.InterfaceC71247a r21, @org.jetbrains.annotations.NotNull final ur1.CommunicationCenterAppContext r22, @org.jetbrains.annotations.NotNull final tr1.C74043a r23, boolean r24, boolean r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C83826s1.m263946r(n0.d3, a03.j, ur1.d, sz2.a, ur1.e, tr1.a, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m263947s() {
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m263948t(InterfaceC53426d3 interfaceC53426d3, C0083j c0083j, C76257d c76257d, InterfaceC71247a interfaceC71247a, CommunicationCenterAppContext communicationCenterAppContext, C74043a c74043a, boolean z14, boolean z15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263946r(interfaceC53426d3, c0083j, c76257d, interfaceC71247a, communicationCenterAppContext, c74043a, z14, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m263949u(InterfaceC53426d3 interfaceC53426d3, C0083j c0083j, C76257d c76257d, InterfaceC71247a interfaceC71247a, CommunicationCenterAppContext communicationCenterAppContext, C74043a c74043a, boolean z14, boolean z15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263946r(interfaceC53426d3, c0083j, c76257d, interfaceC71247a, communicationCenterAppContext, c74043a, z14, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final String m263950v() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: w */
    public static final Unit m263951w(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, boolean z14, C76257d c76257d, InterfaceC71247a interfaceC71247a, CommunicationCenterAppContext communicationCenterAppContext, boolean z15, boolean z16, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263945q(contextInput, abstractC46506w0, z14, c76257d, interfaceC71247a, communicationCenterAppContext, z15, z16, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m263952x() {
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m263953y(@NotNull final CommunicationCenterAppContext communicationCenterAppContext, final Banner banner, @NotNull final Function0<Unit> tryAgainAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(communicationCenterAppContext, "communicationCenterAppContext");
        Intrinsics.checkNotNullParameter(tryAgainAction, "tryAgainAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-477032005);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(communicationCenterAppContext) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(banner) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tryAgainAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-477032005, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterErrorBanner (CommunicationCenter.kt:204)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (communicationCenterAppContext.getIsInternetAvailable()) {
                interfaceC3048aMo12172C.mo12271u(1324173151);
                C90460h2.m263737g(null, C76271r.m238952a(banner, tryAgainAction), interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1324358872);
                C90460h2.m263734d(tryAgainAction, interfaceC3048aMo12172C, (i15 >> 6) & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83826s1.m263954z(communicationCenterAppContext, banner, tryAgainAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m263954z(CommunicationCenterAppContext communicationCenterAppContext, Banner banner, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263953y(communicationCenterAppContext, banner, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

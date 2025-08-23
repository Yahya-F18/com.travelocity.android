package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import lg1.EmptyState;
import md0.ss0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import sz2.InterfaceC71247a;
import tr1.C74043a;
import ur1.C76257d;
import ur1.C76259f;
import ur1.C76269p;
import vr1.C78266c;

/* compiled from: CommunicationCenterEmptyState.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0010\u0010\u000e\u001a7\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Llg1/s3;", "emptyState", "Lur1/d;", "clickProvider", "Lsz2/a;", "notificationHelper", "Ltr1/a;", "tracking", "", "m", "(Llg1/s3;Lur1/d;Lsz2/a;Ltr1/a;Landroidx/compose/runtime/a;I)V", "n", "(Llg1/s3;Lur1/d;Ltr1/a;Landroidx/compose/runtime/a;I)V", "x", "(Llg1/s3;Landroidx/compose/runtime/a;I)V", "A", "r", "helper", "t", "(Llg1/s3;Lur1/d;Lsz2/a;Ltr1/a;Landroidx/compose/runtime/a;II)V", "C", "(Llg1/s3;Ltr1/a;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "Ln0/i1;", "", "actionButtonClicked", "F", "(Llg1/s3;Ltr1/a;Landroid/content/Context;Lur1/d;Ln0/i1;)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.b1 */
/* loaded from: classes18.dex */
public final class C83725b1 {

    /* compiled from: CommunicationCenterEmptyState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.b1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f345347a;

        static {
            int[] iArr = new int[ss0.values().length];
            try {
                iArr[ss0.f201014g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ss0.f201015h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ss0.f201016i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f345347a = iArr;
        }
    }

    /* renamed from: A */
    public static final void m263665A(final EmptyState emptyState, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(439273598);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(emptyState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(439273598, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterEmptyStateTitle (CommunicationCenterEmptyState.kt:146)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            C18400a1.m45686b(C78266c.m245852q(emptyState), AbstractC52077e.g.f208213b, C76259f.f309382a.m238909c(C3519q2.m15206a(companion, "Title")), null, false, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0, interfaceC3048aMo12172C, AbstractC52077e.g.f208222k << 3, 184);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83725b1.m263666B(emptyState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m263666B(EmptyState emptyState, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m263665A(emptyState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m263667C(final EmptyState emptyState, final C74043a c74043a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2046382781);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(emptyState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c74043a) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2046382781, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.HandleEmptyStateButtonImpression (CommunicationCenterEmptyState.kt:224)");
            }
            interfaceC3048aMo12172C.mo12271u(602189122);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(emptyState) | interfaceC3048aMo12172C.mo12203Q(c74043a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xr1.a1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83725b1.m263668D(emptyState, c74043a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C76269p.m238936j(false, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83725b1.m263669E(emptyState, c74043a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m263668D(EmptyState emptyState, C74043a c74043a) {
        ss0 emptyStateType = emptyState.getEmptyStateType();
        int i14 = emptyStateType == null ? -1 : a.f345347a[emptyStateType.ordinal()];
        if (i14 == 1) {
            c74043a.m233476l(emptyState);
        } else if (i14 == 2) {
            c74043a.m233482t(emptyState);
        } else if (i14 == 3) {
            c74043a.m233468D(emptyState);
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m263669E(EmptyState emptyState, C74043a c74043a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263667C(emptyState, c74043a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m263670F(EmptyState emptyState, C74043a c74043a, Context context, C76257d c76257d, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        ss0 emptyStateType = emptyState.getEmptyStateType();
        int i14 = emptyStateType == null ? -1 : a.f345347a[emptyStateType.ordinal()];
        if (i14 == 1) {
            if (c74043a != null) {
                c74043a.m233475k(emptyState);
            }
            c76257d.m238900o(InterfaceC71247a.a.f285451d);
            interfaceC53449i1.setValue(Boolean.TRUE);
            return;
        }
        if (i14 == 2) {
            if (c74043a != null) {
                c74043a.m233481s(emptyState);
            }
            c76257d.m238897l(context, C78266c.m245838c(emptyState), C78266c.m245840e(emptyState));
        } else {
            if (i14 != 3) {
                return;
            }
            if (c74043a != null) {
                c74043a.m233467C(emptyState);
            }
            c76257d.m238902q(context);
        }
    }

    /* renamed from: m */
    public static final void m263683m(@NotNull EmptyState emptyState, @NotNull C76257d clickProvider, @NotNull InterfaceC71247a notificationHelper, @NotNull C74043a tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final EmptyState emptyState2;
        final C76257d c76257d;
        final InterfaceC71247a interfaceC71247a;
        final C74043a c74043a;
        Intrinsics.checkNotNullParameter(emptyState, "emptyState");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        Intrinsics.checkNotNullParameter(notificationHelper, "notificationHelper");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-968185056);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(emptyState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(notificationHelper) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c74043a = tracking;
            interfaceC71247a = notificationHelper;
            c76257d = clickProvider;
            emptyState2 = emptyState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-968185056, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterEmptyState (CommunicationCenterEmptyState.kt:69)");
            }
            int i16 = i15 & 14;
            m263667C(emptyState, tracking, interfaceC3048aMo12172C, ((i15 >> 6) & 112) | i16);
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7571f(C3519q2.m15206a(Modifier.INSTANCE, "EmptyState"), 0.0f, 1, null), C76259f.f309382a.m238913g(interfaceC3048aMo12172C, 6), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m263694x(emptyState, interfaceC3048aMo12172C, i16);
            m263665A(emptyState, interfaceC3048aMo12172C, i16);
            m263688r(emptyState, interfaceC3048aMo12172C, i16);
            m263690t(emptyState, clickProvider, notificationHelper, tracking, interfaceC3048aMo12172C, i15 & 8190, 0);
            emptyState2 = emptyState;
            c76257d = clickProvider;
            interfaceC71247a = notificationHelper;
            c74043a = tracking;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83725b1.m263685o(emptyState2, c76257d, interfaceC71247a, c74043a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d6  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263684n(@org.jetbrains.annotations.NotNull final lg1.EmptyState r17, @org.jetbrains.annotations.NotNull final ur1.C76257d r18, @org.jetbrains.annotations.NotNull final tr1.C74043a r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C83725b1.m263684n(lg1.s3, ur1.d, tr1.a, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: o */
    public static final Unit m263685o(EmptyState emptyState, C76257d c76257d, InterfaceC71247a interfaceC71247a, C74043a c74043a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263683m(emptyState, c76257d, interfaceC71247a, c74043a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m263686p(C74043a c74043a, EmptyState emptyState) {
        c74043a.m233474j(emptyState);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m263687q(EmptyState emptyState, C76257d c76257d, C74043a c74043a, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m263684n(emptyState, c76257d, c74043a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m263688r(final EmptyState emptyState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-5526550);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(emptyState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-5526550, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterEmptyStateBody (CommunicationCenterEmptyState.kt:159)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(C78266c.m245837b(emptyState), new AbstractC52073a.c(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99525a(), null, 10, null), FocusableKt.m6657c(C76259f.f309382a.m238909c(C3519q2.m15206a(companion, "Body")), true, null, 2, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83725b1.m263689s(emptyState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m263689s(EmptyState emptyState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263688r(emptyState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263690t(final lg1.EmptyState r26, final ur1.C76257d r27, sz2.InterfaceC71247a r28, tr1.C74043a r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C83725b1.m263690t(lg1.s3, ur1.d, sz2.a, tr1.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m263691u(C74043a c74043a, boolean z14) {
        if (z14 && c74043a != null) {
            c74043a.m233471g();
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m263692v(EmptyState emptyState, C74043a c74043a, Context context, C76257d c76257d, InterfaceC53449i1 interfaceC53449i1) {
        m263670F(emptyState, c74043a, context, c76257d, interfaceC53449i1);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m263693w(EmptyState emptyState, C76257d c76257d, InterfaceC71247a interfaceC71247a, C74043a c74043a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263690t(emptyState, c76257d, interfaceC71247a, c74043a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m263694x(final EmptyState emptyState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1051453183);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(emptyState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1051453183, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterEmptyStateImage (CommunicationCenterEmptyState.kt:133)");
            }
            String strM245842g = C78266c.m245842g(emptyState);
            if (strM245842g == null) {
                strM245842g = "";
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(strM245842g, true, null, false, 12, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c.m48175I4(interfaceC3048aMo12172C, i16), c18518c.m48175I4(interfaceC3048aMo12172C, i16), null);
            EnumC62199a enumC62199a = EnumC62199a.f247572i;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Image");
            interfaceC3048aMo12172C.mo12271u(1088735747);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: xr1.v0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83725b1.m263695y((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), null, sizeValue, enumC62199a, null, null, 0, false, null, null, null, null, interfaceC3048a2, 24576, 0, 8164);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83725b1.m263696z(emptyState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m263695y(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m263696z(EmptyState emptyState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263694x(emptyState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

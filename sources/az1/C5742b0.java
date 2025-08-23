package az1;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import az1.C5742b0;
import bz1.TCECategoryPrice;
import bz1.TCEEstimatedResult;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18435i0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import cz1.C21008b;
import ge.EgdsHeading;
import java.util.Iterator;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qq1.C62931l;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78233p;
import xc3.EnumC82459c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: TCEEstimatedResultComponents.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0014\u001a\u0015\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0017\u001a\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lbz1/y;", "result", "", "isLoading", "isTablet", "", "g", "(Landroidx/compose/ui/Modifier;Lbz1/y;ZZLandroidx/compose/runtime/a;II)V", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/material/f2;", "bottomSheetDialogState", "Lkotlin/Function0;", "actionAfterStateChange", "s", "(Lxv3/o0;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;)V", "Lmd0/um0;", "n", "(Z)Lmd0/um0;", "Lmd3/e;", "r", "(Z)Lmd3/e;", "Lxc3/c;", "p", "(Z)Lxc3/c;", "m", "q", "Lmd3/a;", "o", "(Z)Lmd3/a;", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: az1.b0 */
/* loaded from: classes18.dex */
public final class C5742b0 {

    /* compiled from: TCEEstimatedResultComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: az1.b0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f30502d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f30503e;

        /* renamed from: f */
        public final /* synthetic */ TCEEstimatedResult f30504f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f30505g;

        /* compiled from: TCEEstimatedResultComponents.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: az1.b0$a$a, reason: collision with other inner class name */
        public static final class C89309a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC74590v f30506d;

            /* renamed from: e */
            public final /* synthetic */ TCEEstimatedResult f30507e;

            public C89309a(InterfaceC74590v interfaceC74590v, TCEEstimatedResult tCEEstimatedResult) {
                this.f30506d = interfaceC74590v;
                this.f30507e = tCEEstimatedResult;
            }

            /* renamed from: h */
            public static final Unit m26082h(InterfaceC74590v interfaceC74590v, TCEEstimatedResult tCEEstimatedResult) {
                C21008b.m61559e(interfaceC74590v, tCEEstimatedResult.getMoreInfoTrigger().getAnalytics());
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m26083g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1018811524, i14, -1, "com.eg.shareduicomponents.destination.tripcost.TCEEstimatedResultSection.<anonymous>.<anonymous>.<anonymous> (TCEEstimatedResultComponents.kt:162)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(1036151695);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f30506d) | interfaceC3048a.mo12203Q(this.f30507e);
                final InterfaceC74590v interfaceC74590v = this.f30506d;
                final TCEEstimatedResult tCEEstimatedResult = this.f30507e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: az1.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C5742b0.a.C89309a.m26082h(interfaceC74590v, tCEEstimatedResult);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46468a(this.f30507e.getMoreInfoTrigger().getContent(), new AbstractC52073a.c(null, EnumC52075c.f208142m, 0, null, 13, null), C78233p.m245735z(companion, "TCE Legal Presented", null, false, false, true, null, (Function0) objMo12199O, 42, null), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m26083g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, TCEEstimatedResult tCEEstimatedResult, InterfaceC74590v interfaceC74590v) {
            this.f30502d = interfaceC84103o0;
            this.f30503e = c2738f2;
            this.f30504f = tCEEstimatedResult;
            this.f30505g = interfaceC74590v;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m26079h(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
            C5742b0.m26076t(interfaceC84103o0, c2738f2, null, 4, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m26080g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1490248279, i14, -1, "com.eg.shareduicomponents.destination.tripcost.TCEEstimatedResultSection.<anonymous>.<anonymous> (TCEEstimatedResultComponents.kt:149)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "tce_result_more_info_dialog");
            interfaceC3048a.mo12271u(-812227963);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f30502d) | interfaceC3048a.mo12203Q(this.f30503e);
            final InterfaceC84103o0 interfaceC84103o0 = this.f30502d;
            final C2738f2 c2738f2 = this.f30503e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: az1.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5742b0.a.m26079h(interfaceC84103o0, c2738f2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C87004d.m273024e(new AbstractC7990d.f("", (Function0) objMo12199O, this.f30504f.getMoreInfoTrigger().getCloseText(), null, null, null, false, C76975c.m241308e(-1018811524, true, new C89309a(this.f30505g, this.f30504f), interfaceC3048a, 54), Constants.SWIPE_MIN_DISTANCE, null), modifierM15206a, this.f30503e, false, false, false, null, interfaceC3048a, 196656 | AbstractC7990d.f.f41048q | (C2738f2.f14586e << 6), 88);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m26080g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TCEEstimatedResultComponents.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.tripcost.TCEEstimatedResultComponentsKt$toggleBottomSheetVisibility$2", m123675f = "TCEEstimatedResultComponents.kt", m123676l = {200, 202}, m123677m = "invokeSuspend")
    /* renamed from: az1.b0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f30508d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f30509e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f30510f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f30509e = c2738f2;
            this.f30510f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f30509e, this.f30510f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r5.m10810j(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        
            if (r5.m10814n(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f30508d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.m122984b(r5)
                goto L3c
            L1b:
                kotlin.ResultKt.m122984b(r5)
                androidx.compose.material.f2 r5 = r4.f30509e
                boolean r5 = r5.m10812l()
                if (r5 == 0) goto L31
                androidx.compose.material.f2 r5 = r4.f30509e
                r4.f30508d = r3
                java.lang.Object r5 = r5.m10810j(r4)
                if (r5 != r0) goto L3c
                goto L3b
            L31:
                androidx.compose.material.f2 r5 = r4.f30509e
                r4.f30508d = r2
                java.lang.Object r5 = r5.m10814n(r4)
                if (r5 != r0) goto L3c
            L3b:
                return r0
            L3c:
                kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r4.f30510f
                r4.invoke()
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: az1.C5742b0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public static final void m26063g(Modifier modifier, final TCEEstimatedResult tCEEstimatedResult, final boolean z14, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Modifier modifier3;
        final InterfaceC84103o0 interfaceC84103o0;
        InterfaceC74590v interfaceC74590v;
        final C2738f2 c2738f2;
        boolean z16;
        C20475j c20475j;
        TCEEstimatedResult tCEEstimatedResult2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1878642837);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tCEEstimatedResult) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            tCEEstimatedResult2 = tCEEstimatedResult;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1878642837, i18, -1, "com.eg.shareduicomponents.destination.tripcost.TCEEstimatedResultSection (TCEEstimatedResultComponents.kt:55)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            final C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, null, false, interfaceC3048a2, 6, 14);
            interfaceC3048a2.mo12271u(-623453320);
            C20475j c20475j2 = new C20475j();
            c20475j2.m59707d(interfaceC3048a2, C20475j.f70343e);
            interfaceC3048a2.mo12262r();
            Object objMo12199O = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a2));
                interfaceC3048a2.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            if (tCEEstimatedResult == null) {
                modifier3 = modifier4;
                tCEEstimatedResult2 = tCEEstimatedResult;
            } else {
                Modifier modifierM15206a = C3519q2.m15206a(modifier4, "tce_result_container");
                C18518c c18518c = C18518c.f60317a;
                int i19 = C18518c.f60318b;
                Modifier modifierM7348k = C1998d1.m7348k(modifierM15206a, c18518c.m48144E5(interfaceC3048a2, i19));
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                modifier3 = modifier4;
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                if (z14) {
                    interfaceC3048a2.mo12271u(586720379);
                    C5776s.m26218u(z15, null, interfaceC3048a2, (i18 >> 9) & 14, 2);
                    interfaceC3048a2.mo12262r();
                    interfaceC74590v = tracking;
                    c20475j = c20475j2;
                    interfaceC84103o0 = coroutineScope;
                    c2738f2 = c2738f2M10779j;
                    z16 = true;
                } else {
                    interfaceC3048a2.mo12271u(586898319);
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    Modifier modifierM15206a2 = C3519q2.m15206a(companion4, "tce_result_content");
                    interfaceC3048a2.mo12271u(-812343435);
                    boolean zMo12203Q = interfaceC3048a2.mo12203Q(tracking) | interfaceC3048a2.mo12203Q(tCEEstimatedResult);
                    Object objMo12199O2 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: az1.t
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C5742b0.m26066j(tracking, tCEEstimatedResult);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a2.mo12262r();
                    Modifier modifierM245735z = C78233p.m245735z(modifierM15206a2, "TCE Estimate Presented", null, false, true, false, null, (Function0) objMo12199O2, 50, null);
                    C2008g c2008g = C2008g.f10113a;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a2, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM245735z);
                    Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    Modifier modifierM7352o = C1998d1.m7352o(companion4, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048a2, i19), 7, null);
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a2, 48);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
                    Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a3);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    interfaceC3048a2.mo12271u(-582537491);
                    boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(coroutineScope) | interfaceC3048a2.mo12203Q(c2738f2M10779j);
                    Object objMo12199O3 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: az1.u
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C5742b0.m26064h(coroutineScope, c2738f2M10779j);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC84103o0 = coroutineScope;
                    C62931l.m195906b(C2258n.m8471d(companion4, false, null, null, (Function0) objMo12199O3, 7, null), new EgdsHeading(tCEEstimatedResult.getMoreInfoTrigger().getTitle(), m26070n(z15)), null, null, 0, interfaceC3048a2, 0, 28);
                    Modifier modifierM15206a3 = C3519q2.m15206a(companion4, "tce_result_more_info_trigger");
                    EnumC82459c enumC82459cM26072p = m26072p(z15);
                    interfaceC3048a2.mo12271u(-582515459);
                    boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(interfaceC84103o0) | interfaceC3048a2.mo12203Q(c2738f2M10779j);
                    Object objMo12199O4 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: az1.v
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C5742b0.m26065i(interfaceC84103o0, c2738f2M10779j);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC74590v = tracking;
                    c2738f2 = c2738f2M10779j;
                    z16 = true;
                    c20475j = c20475j2;
                    C18435i0.m46004a(modifierM15206a3, "", null, null, enumC82459cM26072p, false, (Function0) objMo12199O4, interfaceC3048a2, 54, 44);
                    interfaceC3048a2.mo12244l();
                    Modifier modifierM7571f = C2043r1.m7571f(companion4, 0.0f, 1, null);
                    InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7424e(), companion2.m12809l(), interfaceC3048a2, 6);
                    int iM167445a4 = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a2, modifierM7571f);
                    Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a4);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b2, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                    if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                        interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                        interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048a2, i19)), companion2.m12808k(), interfaceC3048a2, 0);
                    int iM167445a5 = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a2, companion4);
                    Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a5);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7539a2, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
                    if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                        interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                        interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
                    C62931l.m195906b(C3519q2.m15206a(companion4, "tce_result_total_estimated_price"), new EgdsHeading(tCEEstimatedResult.getTotalEstimatedPrice(), m26069m(z15)), null, null, 0, interfaceC3048a2, 6, 28);
                    C18465v0.m46468a(tCEEstimatedResult.getEstimatedPerTravelerPrice(), m26071o(z15), C3519q2.m15206a(companion4, "tce_result_estimated_per_traveler"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.f208120e << 3) | 384, 56);
                    interfaceC3048a2 = interfaceC3048a2;
                    interfaceC3048a2.mo12244l();
                    Modifier modifierM7352o2 = C1998d1.m7352o(companion4, 0.0f, c18518c.m48517z5(interfaceC3048a2, i19), 0.0f, 0.0f, 13, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7434o(c18518c.m48112A5(interfaceC3048a2, i19)), companion2.m12808k(), interfaceC3048a2, 0);
                    int iM167445a6 = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i6 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f6 = C3093f.m12883f(interfaceC3048a2, modifierM7352o2);
                    Function0<InterfaceC3377c> function0M14357a6 = companion3.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a6);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a6 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a6, interfaceC3321k0M7539a3, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a6, interfaceC53486rMo12239i6, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b6 = companion3.m14358b();
                    if (interfaceC3048aM167455a6.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a6.mo12199O(), Integer.valueOf(iM167445a6))) {
                        interfaceC3048aM167455a6.mo12187I(Integer.valueOf(iM167445a6));
                        interfaceC3048aM167455a6.mo12235g(Integer.valueOf(iM167445a6), function2M14358b6);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a6, modifierM12883f6, companion3.m14362f());
                    interfaceC3048a2.mo12271u(704623728);
                    Iterator<T> it = tCEEstimatedResult.m30674b().iterator();
                    while (it.hasNext()) {
                        C5776s.m26220w((TCECategoryPrice) it.next(), interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12271u(-623328679);
                if (c2738f2.m10812l()) {
                    interfaceC3048a2.mo12271u(1414569688);
                    boolean zMo12203Q4 = interfaceC3048a2.mo12203Q(interfaceC84103o0) | interfaceC3048a2.mo12203Q(c2738f2);
                    Object objMo12199O5 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new Function0() { // from class: az1.w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C5742b0.m26067k(interfaceC84103o0, c2738f2);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O5);
                    }
                    Function0 function0 = (Function0) objMo12199O5;
                    interfaceC3048a2.mo12262r();
                    tCEEstimatedResult2 = tCEEstimatedResult;
                    C20475j.m59705i(c20475j, new BottomSheetDialogData(function0, C76975c.m241308e(1490248279, z16, new a(interfaceC84103o0, c2738f2, tCEEstimatedResult2, interfaceC74590v), interfaceC3048a2, 54), 0, 4, null), false, false, 6, null);
                } else {
                    tCEEstimatedResult2 = tCEEstimatedResult;
                    c20475j.m59708g();
                }
                interfaceC3048a2.mo12262r();
                Unit unit = Unit.f159932a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final TCEEstimatedResult tCEEstimatedResult3 = tCEEstimatedResult2;
            final Modifier modifier5 = modifier2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: az1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5742b0.m26068l(modifier5, tCEEstimatedResult3, z14, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m26064h(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        m26076t(interfaceC84103o0, c2738f2, null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m26065i(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        m26076t(interfaceC84103o0, c2738f2, null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m26066j(InterfaceC74590v interfaceC74590v, TCEEstimatedResult tCEEstimatedResult) {
        C21008b.m61557c(interfaceC74590v, tCEEstimatedResult.getAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m26067k(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        m26076t(interfaceC84103o0, c2738f2, null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m26068l(Modifier modifier, TCEEstimatedResult tCEEstimatedResult, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26063g(modifier, tCEEstimatedResult, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: m */
    public static final um0 m26069m(boolean z14) {
        return z14 ? um0.f202300g : um0.f202301h;
    }

    @NotNull
    /* renamed from: n */
    public static final um0 m26070n(boolean z14) {
        return z14 ? um0.f202304k : um0.f202306m;
    }

    @NotNull
    /* renamed from: o */
    public static final AbstractC52073a m26071o(boolean z14) {
        return z14 ? new AbstractC52073a.d(EnumC52076d.f208148e, null, 0, null, 14, null) : new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null);
    }

    @NotNull
    /* renamed from: p */
    public static final EnumC82459c m26072p(boolean z14) {
        return z14 ? EnumC82459c.f340385f : EnumC82459c.f340384e;
    }

    @NotNull
    /* renamed from: q */
    public static final AbstractC52077e m26073q(boolean z14) {
        return z14 ? AbstractC52077e.c.f208175b : AbstractC52077e.d.f208184b;
    }

    @NotNull
    /* renamed from: r */
    public static final AbstractC52077e m26074r(boolean z14) {
        return z14 ? AbstractC52077e.g.f208213b : AbstractC52077e.i.f208233b;
    }

    /* renamed from: s */
    public static final void m26075s(@NotNull InterfaceC84103o0 coroutineScope, @NotNull C2738f2 bottomSheetDialogState, @NotNull Function0<Unit> actionAfterStateChange) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(bottomSheetDialogState, "bottomSheetDialogState");
        Intrinsics.checkNotNullParameter(actionAfterStateChange, "actionAfterStateChange");
        C84086k.m264625d(coroutineScope, null, null, new b(bottomSheetDialogState, actionAfterStateChange, null), 3, null);
    }

    /* renamed from: t */
    public static /* synthetic */ void m26076t(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function0 function0, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function0 = new Function0() { // from class: az1.y
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C5742b0.m26077u();
                }
            };
        }
        m26075s(interfaceC84103o0, c2738f2, function0);
    }

    /* renamed from: u */
    public static final Unit m26077u() {
        return Unit.f159932a;
    }
}

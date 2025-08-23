package uy2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.packages.psr.common.MapConstants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ix2.AbstractC35734q;
import ix2.C35733p;
import ix2.EnumC35725h;
import ix2.EnumC35727j;
import ix2.InterfaceC35731n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc3.C36494c;
import jc3.EGDSCheckboxComposableAttributes;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m01.Event;
import m01.Experience;
import m01.FormLinkSelected;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33520k;
import p658v0.C76975c;
import p689w1.EnumC78664a;
import p760y0.SnapshotStateList;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uy2.C76851t;
import vx2.ChatGptOption;
import vx2.ReportMessageFormHandler;
import vx2.VacReportProblemData;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: VacFormReportProblem.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001ae\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001aW\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a-\u0010 \u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b \u0010!\u001a1\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0003¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lvx2/q0;", "data", "Landroidx/compose/material/f2;", "bottomSheetPosition", "Ln0/i1;", "", "messageContentState", "", "t", "(Lvx2/q0;Landroidx/compose/material/f2;Ln0/i1;Landroidx/compose/runtime/a;I)V", "", "isClosedOnSubmit", "Ly0/v;", "selectedOptions", "userInputState", "", "Ljc3/b;", "checkboxAttributesList", "Lkotlin/Function0;", "callbackTrackAndClearForm", "p", "(Lvx2/q0;Landroidx/compose/material/f2;Ln0/i1;Ly0/v;Ln0/i1;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "Ltz2/v;", "tracking", "z", "(Lvx2/q0;Ln0/i1;Ln0/i1;Ljava/util/List;Ln0/i1;Ltz2/v;)V", "k", "(Lvx2/q0;Landroidx/compose/runtime/a;I)V", "Lvx2/e0;", "srcHandlerContext", "incomingText", "m", "(Lvx2/e0;Ljava/lang/String;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Lvx2/g;", UrlParamsAndKeys.optionsParam, "x", "(Ljava/util/List;Ly0/v;Landroidx/compose/runtime/a;I)Ljava/util/List;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uy2.t */
/* loaded from: classes2.dex */
public final class C76851t {

    /* compiled from: VacFormReportProblem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.form.VacFormReportProblemKt$ReportMessageView$1$1$1$1", m123675f = "VacFormReportProblem.kt", m123676l = {257}, m123677m = "invokeSuspend")
    /* renamed from: uy2.t$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311844d;

        /* renamed from: e */
        public final /* synthetic */ ReportMessageFormHandler f311845e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ReportMessageFormHandler reportMessageFormHandler, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f311845e = reportMessageFormHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f311845e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f311844d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 bottomSheetState = this.f311845e.getBottomSheetState();
                if (bottomSheetState != null) {
                    this.f311844d = 1;
                    if (bottomSheetState.m10814n(this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VacFormReportProblem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.form.VacFormReportProblemKt$ReportProblemForm$1$2$1$1", m123675f = "VacFormReportProblem.kt", m123676l = {MapConstants.MAP_PADDING}, m123677m = "invokeSuspend")
    /* renamed from: uy2.t$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311846d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f311847e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2738f2 c2738f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f311847e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f311847e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f311846d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f311847e;
                this.f311846d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VacFormReportProblem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uy2.t$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ VacReportProblemData f311848d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f311849e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f311850f;

        /* renamed from: g */
        public final /* synthetic */ SnapshotStateList<String> f311851g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<String> f311852h;

        /* renamed from: i */
        public final /* synthetic */ List<EGDSCheckboxComposableAttributes> f311853i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f311854j;

        public c(VacReportProblemData vacReportProblemData, C2738f2 c2738f2, InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateList<String> snapshotStateList, InterfaceC53449i1<String> interfaceC53449i12, List<EGDSCheckboxComposableAttributes> list, Function0<Unit> function0) {
            this.f311848d = vacReportProblemData;
            this.f311849e = c2738f2;
            this.f311850f = interfaceC53449i1;
            this.f311851g = snapshotStateList;
            this.f311852h = interfaceC53449i12;
            this.f311853i = list;
            this.f311854j = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m240721h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m240722g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1936713927, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.form.ReportProblemFormBottomSheet.<anonymous> (VacFormReportProblem.kt:91)");
            }
            VacReportProblemData vacReportProblemData = this.f311848d;
            C2738f2 c2738f2 = this.f311849e;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f311850f;
            SnapshotStateList<String> snapshotStateList = this.f311851g;
            InterfaceC53449i1<String> interfaceC53449i12 = this.f311852h;
            List<EGDSCheckboxComposableAttributes> list = this.f311853i;
            interfaceC3048a.mo12271u(-1741360002);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f311854j);
            final Function0<Unit> function0 = this.f311854j;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: uy2.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76851t.c.m240721h(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C76851t.m240709p(vacReportProblemData, c2738f2, interfaceC53449i1, snapshotStateList, interfaceC53449i12, list, (Function0) objMo12199O, interfaceC3048a, (C2738f2.f14586e << 3) | 28032);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m240722g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: k */
    public static final void m240704k(final VacReportProblemData vacReportProblemData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(259051641);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(vacReportProblemData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(259051641, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.form.FormTitle (VacFormReportProblem.kt:211)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            String title = vacReportProblemData.getTitle();
            C33519j.Companion companion3 = C33519j.INSTANCE;
            C18465v0.m46468a(title, new AbstractC52073a.e(EnumC52076d.f208149f, null, companion3.m99525a(), null, 10, null), modifierM7573h, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 3) | 384, 56);
            C18465v0.m46468a(vacReportProblemData.getSubTitle(), new AbstractC52073a.c(EnumC52076d.f208148e, null, companion3.m99525a(), null, 10, null), C2043r1.m7573h(companion, 0.0f, 1, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uy2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76851t.m240705l(vacReportProblemData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m240705l(VacReportProblemData vacReportProblemData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m240704k(vacReportProblemData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m240706m(@NotNull final ReportMessageFormHandler srcHandlerContext, @NotNull final String incomingText, @NotNull final InterfaceC53449i1<String> messageContentState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(srcHandlerContext, "srcHandlerContext");
        Intrinsics.checkNotNullParameter(incomingText, "incomingText");
        Intrinsics.checkNotNullParameter(messageContentState, "messageContentState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(966245517);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(srcHandlerContext) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(incomingText) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(messageContentState) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(966245517, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.form.ReportMessageView (VacFormReportProblem.kt:241)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            final InterfaceC35731n interfaceC35731n = (InterfaceC35731n) interfaceC3048aMo12172C.mo12231e(C35733p.m106914c());
            final InterfaceC3514p2 interfaceC3514p2 = (InterfaceC3514p2) interfaceC3048aMo12172C.mo12231e(C3448c1.m14936q());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7422c(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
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
            Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(-1620903401);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC35731n) | interfaceC3048aMo12172C.mo12268t(interfaceC3514p2) | ((i15 & 896) == 256) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(srcHandlerContext);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                Function0 function0 = new Function0() { // from class: uy2.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76851t.m240707n(interfaceC35731n, interfaceC3514p2, messageContentState, incomingText, coroutineScope, srcHandlerContext);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O2 = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM7352o, false, null, null, (Function0) objMo12199O2, 7, null);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(srcHandlerContext.getOpenFormText(), modifierM8471d, C18516a.f60310a.m47571g(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, null, null, 0L, C33520k.INSTANCE.m99541d(), C33519j.m99518h(C33519j.INSTANCE.m99529e()), 0L, 0, false, 0, 0, null, C72522f.f292892a.m228452G(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048a2, 100663296, 0, 64760);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uy2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76851t.m240708o(srcHandlerContext, incomingText, messageContentState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m240707n(InterfaceC35731n interfaceC35731n, InterfaceC3514p2 interfaceC3514p2, InterfaceC53449i1 interfaceC53449i1, String str, InterfaceC84103o0 interfaceC84103o0, ReportMessageFormHandler reportMessageFormHandler) {
        InterfaceC35731n.a.m106906a(interfaceC35731n, EnumC35727j.f136786h, null, 2, null);
        if (interfaceC3514p2 != null) {
            interfaceC3514p2.mo14995b();
        }
        interfaceC53449i1.setValue(str);
        C84086k.m264625d(interfaceC84103o0, null, null, new a(reportMessageFormHandler, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m240708o(ReportMessageFormHandler reportMessageFormHandler, String str, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m240706m(reportMessageFormHandler, str, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03d2  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m240709p(@org.jetbrains.annotations.NotNull final vx2.VacReportProblemData r45, @org.jetbrains.annotations.NotNull androidx.compose.material.C2738f2 r46, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r47, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateList<java.lang.String> r48, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r49, @org.jetbrains.annotations.NotNull java.util.List<jc3.EGDSCheckboxComposableAttributes> r50, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r51, androidx.compose.runtime.InterfaceC3048a r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uy2.C76851t.m240709p(vx2.q0, androidx.compose.material.f2, n0.i1, y0.v, n0.i1, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: q */
    public static final Unit m240710q(InterfaceC53449i1 interfaceC53449i1, SnapshotStateList snapshotStateList, List list, int i14, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        if (((CharSequence) interfaceC53449i1.getValue()).length() <= 0) {
            ((EGDSCheckboxComposableAttributes) list.get(i14)).m109045g().setValue(EnumC78664a.Off);
            snapshotStateList.remove(((EGDSCheckboxComposableAttributes) list.get(i14)).getLabel());
        } else if (snapshotStateList.isEmpty()) {
            ((EGDSCheckboxComposableAttributes) list.get(i14)).m109045g().setValue(EnumC78664a.On);
            snapshotStateList.add(((EGDSCheckboxComposableAttributes) list.get(i14)).getLabel());
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m240711r(InterfaceC53449i1 interfaceC53449i1, Function0 function0, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        function0.invoke();
        C84086k.m264625d(interfaceC84103o0, null, null, new b(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m240712s(VacReportProblemData vacReportProblemData, C2738f2 c2738f2, InterfaceC53449i1 interfaceC53449i1, SnapshotStateList snapshotStateList, InterfaceC53449i1 interfaceC53449i12, List list, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m240709p(vacReportProblemData, c2738f2, interfaceC53449i1, snapshotStateList, interfaceC53449i12, list, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m240713t(@NotNull final VacReportProblemData data, @NotNull C2738f2 bottomSheetPosition, @NotNull final InterfaceC53449i1<String> messageContentState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final SnapshotStateList snapshotStateList;
        Object obj;
        final InterfaceC53449i1 interfaceC53449i1;
        final InterfaceC53449i1<String> interfaceC53449i12;
        final VacReportProblemData vacReportProblemData;
        final C2738f2 c2738f2;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(bottomSheetPosition, "bottomSheetPosition");
        Intrinsics.checkNotNullParameter(messageContentState, "messageContentState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1459485039);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetPosition) : interfaceC3048aMo12172C.mo12203Q(bottomSheetPosition) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(messageContentState) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            vacReportProblemData = data;
            interfaceC53449i12 = messageContentState;
            c2738f2 = bottomSheetPosition;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1459485039, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.form.ReportProblemFormBottomSheet (VacFormReportProblem.kt:60)");
            }
            interfaceC3048aMo12172C.mo12271u(929094193);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53493s2.m167619f();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(929096327);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            List<EGDSCheckboxComposableAttributes> listM240717x = m240717x(data.m246605b(), snapshotStateList2, interfaceC3048aMo12172C, 48);
            interfaceC3048aMo12172C.mo12271u(929101098);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(929105409);
            boolean zMo12203Q = ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                snapshotStateList = snapshotStateList2;
                interfaceC53449i1 = interfaceC53449i14;
                obj = new Function0() { // from class: uy2.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76851t.m240714u(data, interfaceC53449i1, messageContentState, snapshotStateList, interfaceC53449i13, tracking);
                    }
                };
                interfaceC53449i12 = messageContentState;
                interfaceC3048aMo12172C.mo12187I(obj);
            } else {
                snapshotStateList = snapshotStateList2;
                obj = objMo12199O4;
                interfaceC53449i1 = interfaceC53449i14;
                interfaceC53449i12 = messageContentState;
            }
            final Function0 function0 = (Function0) obj;
            interfaceC3048aMo12172C.mo12262r();
            if (!bottomSheetPosition.m10812l()) {
                snapshotStateList.clear();
                interfaceC53449i13.setValue("");
                Iterator<T> it = listM240717x.iterator();
                while (it.hasNext()) {
                    ((EGDSCheckboxComposableAttributes) it.next()).m109045g().setValue(EnumC78664a.Off);
                }
                interfaceC53449i12.setValue("");
            }
            interfaceC3048aMo12172C.mo12271u(929124123);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(function0);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function0() { // from class: uy2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76851t.m240715v(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            c cVar = new c(data, bottomSheetPosition, interfaceC53449i1, snapshotStateList, interfaceC53449i13, listM240717x, function0);
            vacReportProblemData = data;
            c2738f2 = bottomSheetPosition;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C87004d.m273023d(new AbstractC7990d.b((Function0) objMo12199O5, null, false, C76975c.m241308e(-1936713927, true, cVar, interfaceC3048aMo12172C, 54), 2, null), null, c2738f2, true, null, interfaceC3048a2, AbstractC7990d.b.f41029f | 3072 | (C2738f2.f14586e << 6) | ((i16 << 3) & 896), 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uy2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C76851t.m240716w(vacReportProblemData, c2738f2, interfaceC53449i12, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m240714u(VacReportProblemData vacReportProblemData, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, SnapshotStateList snapshotStateList, InterfaceC53449i1 interfaceC53449i13, InterfaceC74590v interfaceC74590v) {
        m240719z(vacReportProblemData, interfaceC53449i1, interfaceC53449i12, snapshotStateList, interfaceC53449i13, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m240715v(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m240716w(VacReportProblemData vacReportProblemData, C2738f2 c2738f2, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m240713t(vacReportProblemData, c2738f2, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final List<EGDSCheckboxComposableAttributes> m240717x(List<ChatGptOption> list, final SnapshotStateList<String> snapshotStateList, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1548804979);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1548804979, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.form.getCheckboxAttributesList (VacFormReportProblem.kt:271)");
        }
        List<ChatGptOption> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (final ChatGptOption chatGptOption : list2) {
            String label = chatGptOption.getLabel();
            interfaceC3048a.mo12271u(479193832);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C36494c.m109051b();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(479195985);
            boolean zMo12268t = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(snapshotStateList)) || (i14 & 48) == 32) | interfaceC3048a.mo12268t(chatGptOption);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: uy2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76851t.m240718y(snapshotStateList, chatGptOption, (EnumC78664a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            arrayList.add(new EGDSCheckboxComposableAttributes(label, interfaceC53449i1, false, null, null, false, null, (Function1) objMo12199O2, null, 380, null));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* renamed from: y */
    public static final Unit m240718y(SnapshotStateList snapshotStateList, ChatGptOption chatGptOption, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == EnumC78664a.On) {
            snapshotStateList.add(chatGptOption.getLabel());
        } else {
            snapshotStateList.remove(chatGptOption.getLabel());
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m240719z(VacReportProblemData vacReportProblemData, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<String> interfaceC53449i12, List<String> list, InterfaceC53449i1<String> interfaceC53449i13, InterfaceC74590v interfaceC74590v) {
        FormLinkSelected formLinkSelected;
        AbstractC35734q abstractC35734q = vacReportProblemData.m246606c().get(EnumC35725h.f136775d);
        Object payload = abstractC35734q != null ? abstractC35734q.getPayload() : null;
        Intrinsics.m123813h(payload, "null cannot be cast to non-null type kotlin.String");
        String str = (String) payload;
        if (interfaceC53449i1.getValue().booleanValue()) {
            interfaceC53449i1.setValue(Boolean.FALSE);
            Iterator<String> it = list.iterator();
            String str2 = "";
            while (it.hasNext()) {
                str2 = str2 + it.next() + " ,";
            }
            formLinkSelected = new FormLinkSelected(new Event(null, null, null, null, "chatGPT.reportProblem.submit", 15, null), new Experience("chatGPT.reportProblem", "Problems: " + str2 + "\nDescription: " + ((Object) interfaceC53449i13.getValue()) + "\nMessage: " + ((Object) interfaceC53449i12.getValue())), null, null, 12, null);
        } else {
            formLinkSelected = new FormLinkSelected(new Event(null, null, null, null, "chatGPT.reportProblem.close", 15, null), new Experience("chatGPT.reportProblem", "Report Problem Modal Closed"), null, null, 12, null);
        }
        interfaceC74590v.track(formLinkSelected, str);
    }
}

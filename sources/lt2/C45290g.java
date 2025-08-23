package lt2;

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
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import dv2.C23290b;
import ge.EgdsTextAreaInputField;
import java.util.Iterator;
import java.util.List;
import k90.TripsUIPostCommentSection;
import k90.TripsUIUpdateCommentPrimer;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75355b;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rc3.InterfaceC64044a;
import rz2.C66903q;
import sb3.EGDSTextAreaValidation;
import t50.TripsUIButton;
import tv2.AbstractC74249l0;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import vu2.InterfaceC78415a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv2.C84037a;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: TripsCommentInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\b\u001a\u0004\u0018\u00010\u0005*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0018\u0010\f\u001a\u00020\t*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0018\u0010\u0010\u001a\u00020\r*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0012*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lk90/r1;", "postCommentSection", "", "g", "(Lk90/r1;Landroidx/compose/runtime/a;I)V", "Lke/m4;", "n", "(Lk90/r1;)Lke/m4;", "analytics", "Lk90/x1;", "p", "(Lk90/r1;)Lk90/x1;", "primer", "Lge/f9;", "q", "(Lk90/r1;)Lge/f9;", "textInput", "Lk90/r1$b;", "", "o", "(Lk90/r1$b;)Ljava/lang/String;", "primary", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lt2.g */
/* loaded from: classes2.dex */
public final class C45290g {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: lt2.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f182012d;

        /* renamed from: e */
        public /* synthetic */ Object f182013e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f182014f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f182015g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f182016h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f182017i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f182014f = interfaceC77835d;
            this.f182015g = coroutineContext;
            this.f182016h = function1;
            this.f182017i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f182014f, this.f182015g, this.f182016h, this.f182017i, continuation);
            aVar.f182013e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f182012d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f182013e;
            this.f182014f.subscribe(Reflection.m123839c(C74273y.class), interfaceC84103o0, this.f182015g, this.f182016h, this.f182017i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public static final void m143067g(@NotNull TripsUIPostCommentSection tripsUIPostCommentSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object aVar;
        final InterfaceC53449i1 interfaceC53449i1;
        String str;
        final TripsUIPostCommentSection postCommentSection = tripsUIPostCommentSection;
        Intrinsics.checkNotNullParameter(postCommentSection, "postCommentSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1754490652);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(postCommentSection) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1754490652, i15, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.comments.NewCommentInput (TripsCommentInput.kt:45)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(1787248699);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1787250682);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1787253048);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            String str2 = (String) interfaceC53449i14.getValue();
            TripsUIUpdateCommentPrimer tripsUIUpdateCommentPrimerM143076p = m143076p(postCommentSection);
            interfaceC3048aMo12172C.mo12271u(1787261726);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: lt2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45290g.m143072l(interfaceC77835d, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC78415a interfaceC78415aM68251n = C23290b.m68251n(str2, tripsUIUpdateCommentPrimerM143076p, "TripsCommentsView", (Function1) objMo12199O4, interfaceC3048aMo12172C, 384);
            interfaceC3048aMo12172C.mo12271u(1787266418);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: lt2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45290g.m143073m(interfaceC53449i13, interfaceC53449i12, interfaceC53449i14, (C74273y) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function1 function1 = (Function1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            Unit unit = Unit.f159932a;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O6 == companion.m12453a()) {
                interfaceC53449i1 = interfaceC53449i14;
                str = "";
                aVar = new a(interfaceC77835d, abstractC84089k2M264496c, null, function1, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
            } else {
                str = "";
                aVar = objMo12199O6;
                interfaceC53449i1 = interfaceC53449i14;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(unit, (Function2) aVar, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion2, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7420a = c2008g.m7420a();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7420a, companion3.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            String str3 = str;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7352o2 = C1998d1.m7352o(C2043r1.m7573h(companion2, 0.0f, 1, null), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 5, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7424e(), companion3.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC64044a.a aVar2 = InterfaceC64044a.a.f255409a;
            boolean zBooleanValue = false;
            Modifier modifierM15206a = C3519q2.m15206a(c2038p1.mo7511a(companion2, 1.0f, false), "TripsCommentView_NewCommentInput");
            String str4 = (String) interfaceC53449i1.getValue();
            String placeholder = m143077q(postCommentSection).getPlaceholder();
            String errorMessage = m143077q(postCommentSection).getErrorMessage();
            if (errorMessage == null) {
                errorMessage = str3;
            }
            Boolean required = m143077q(postCommentSection).getRequired();
            if (required != null) {
                zBooleanValue = required.booleanValue();
            }
            Integer maxRows = m143077q(postCommentSection).getMaxRows();
            EGDSTextAreaValidation eGDSTextAreaValidation = new EGDSTextAreaValidation(null, Integer.valueOf(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY), null, null, null, 29, null);
            boolean zBooleanValue2 = ((Boolean) interfaceC53449i13.getValue()).booleanValue();
            interfaceC3048aMo12172C.mo12271u(635121321);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: lt2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45290g.m143070j(interfaceC53449i1, interfaceC53449i12, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            interfaceC3048aMo12172C.mo12262r();
            C75355b.m236223b("", modifierM15206a, str4, placeholder, errorMessage, eGDSTextAreaValidation, false, zBooleanValue2, zBooleanValue, maxRows, 0, aVar2, (Function1) objMo12199O7, interfaceC3048aMo12172C, (EGDSTextAreaValidation.f272800f << 15) | 6, (InterfaceC64044a.a.f255410b << 3) | 384, 1088);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifierMo7513c = c2038p1.mo7513c(C2043r1.m7586u(C1998d1.m7352o(companion2, 0.0f, 0.0f, c18518c.m48461s5(interfaceC3048aMo12172C, i16), 0.0f, 11, null), c18518c.m48493w5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), companion3.m12806i());
            interfaceC3048aMo12172C.mo12271u(635144005);
            Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = new Function1() { // from class: lt2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45290g.m143068h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O8);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a2 = C3519q2.m15206a(C77028m.m241498f(modifierMo7513c, false, (Function1) objMo12199O8, 1, null), "TripsCommentView_PostButton");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), null, m143075o(tripsUIPostCommentSection.getPostButton()), false, ((Boolean) interfaceC53449i12.getValue()).booleanValue(), false, null, 106, null);
            interfaceC3048aMo12172C.mo12271u(635160775);
            postCommentSection = tripsUIPostCommentSection;
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(postCommentSection) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(interfaceC78415aM68251n);
            Object objMo12199O9 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O9 == companion.m12453a()) {
                objMo12199O9 = new Function0() { // from class: lt2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C45290g.m143069i(postCommentSection, interfaceC78415aM68251n, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O9);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O9, modifierM15206a2, null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lt2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45290g.m143071k(postCommentSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m143068h(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m143069i(TripsUIPostCommentSection tripsUIPostCommentSection, InterfaceC78415a interfaceC78415a, InterfaceC74590v interfaceC74590v) {
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalyticsM143074n = m143074n(tripsUIPostCommentSection);
        if (uisPrimeClientSideAnalyticsM143074n != null) {
            C84037a.m264407d(interfaceC74590v, uisPrimeClientSideAnalyticsM143074n, null, null, 6, null);
        }
        interfaceC78415a.execute();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m143070j(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() <= 500) {
            interfaceC53449i1.setValue(it);
        }
        interfaceC53449i12.setValue(Boolean.valueOf(it.length() > 0));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m143071k(TripsUIPostCommentSection tripsUIPostCommentSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143067g(tripsUIPostCommentSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m143072l(InterfaceC77835d interfaceC77835d, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m143073m(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, C74273y signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        InterfaceC74271w0 payload = signal.getPayload();
        if (Intrinsics.m123810e(payload, InterfaceC74271w0.c.f300125a)) {
            Boolean bool = Boolean.FALSE;
            interfaceC53449i1.setValue(bool);
            interfaceC53449i12.setValue(bool);
        } else if (Intrinsics.m123810e(payload, InterfaceC74271w0.b.f300124a)) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            interfaceC53449i12.setValue(Boolean.FALSE);
        } else {
            interfaceC53449i1.setValue(Boolean.TRUE);
            interfaceC53449i12.setValue(Boolean.FALSE);
            interfaceC53449i13.setValue("");
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final UisPrimeClientSideAnalytics m143074n(TripsUIPostCommentSection tripsUIPostCommentSection) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUIPostCommentSection.getPostButton().getTripsUIPostCommentButton().getButton().getTripsUITertiaryButton().getTripsUIButton().getClickAnalytics();
        if (clickAnalytics != null) {
            return clickAnalytics.getUisPrimeClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: o */
    public static final String m143075o(TripsUIPostCommentSection.PostButton postButton) {
        return postButton.getTripsUIPostCommentButton().getButton().getTripsUITertiaryButton().getTripsUIButton().getPrimary();
    }

    /* renamed from: p */
    public static final TripsUIUpdateCommentPrimer m143076p(TripsUIPostCommentSection tripsUIPostCommentSection) {
        return tripsUIPostCommentSection.getPostButton().getTripsUIPostCommentButton().getPrimer().getTripsUIUpdateCommentPrimer();
    }

    /* renamed from: q */
    public static final EgdsTextAreaInputField m143077q(TripsUIPostCommentSection tripsUIPostCommentSection) {
        return tripsUIPostCommentSection.getInput().getEgdsTextAreaInputField();
    }
}

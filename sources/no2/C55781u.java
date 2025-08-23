package no2;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.searchtools.forms.activity.state.ActivityFocusTriggerRequester;
import du3.C23268a;
import ep2.C25398c;
import io.ably.lib.transport.Defaults;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C73824t;
import kotlin.C90407h;
import kotlin.C90423g0;
import kotlin.C90449p;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l10.EGDSSearchFormButtonFragment;
import mo2.ActivitySearchFormUIState;
import mo2.DateSelectorState;
import mo2.InterfaceC52672e;
import mo2.LocationState;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import uo2.C76120c;
import vo2.C78144b;
import xv3.InterfaceC84103o0;

/* compiled from: ActivitySearchFormInternalMain.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u000b\u001a\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmo2/h;", "state", "Lkotlin/Function1;", "Lmo2/e;", "", "internalAction", "l", "(Landroidx/compose/ui/Modifier;Lmo2/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "j", "(Lmo2/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lmo2/n;", "s", "(Lmo2/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lmo2/m;", "n", "(Lmo2/m;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "", "header", "Lcom/eg/shareduicomponents/searchtools/forms/activity/state/ActivityFocusTriggerRequester;", "focusTriggerRequester", "q", "(Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/activity/state/ActivityFocusTriggerRequester;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: no2.u */
/* loaded from: classes2.dex */
public final class C55781u {

    /* compiled from: ActivitySearchFormInternalMain.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.activity.ui.ActivitySearchFormInternalMainKt$ErrorSummaryFieldInternal$1$1", m123675f = "ActivitySearchFormInternalMain.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: no2.u$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f221090d;

        /* renamed from: e */
        public final /* synthetic */ ActivityFocusTriggerRequester f221091e;

        /* renamed from: f */
        public final /* synthetic */ String f221092f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3127m f221093g;

        /* renamed from: h */
        public final /* synthetic */ C3143y f221094h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ActivityFocusTriggerRequester activityFocusTriggerRequester, String str, InterfaceC3127m interfaceC3127m, C3143y c3143y, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f221091e = activityFocusTriggerRequester;
            this.f221092f = str;
            this.f221093g = interfaceC3127m;
            this.f221094h = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f221091e, this.f221092f, this.f221093g, this.f221094h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f221090d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f221091e.getShouldFocus() && !StringsKt.m130339n0(this.f221092f)) {
                InterfaceC3127m.m13023e(this.f221093g, false, 1, null);
                C73824t.m232878j(this.f221094h);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: j */
    public static final void m174008j(final ActivitySearchFormUIState activitySearchFormUIState, final Function1<? super InterfaceC52672e, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1920562427);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(activitySearchFormUIState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1920562427, i15, -1, "com.eg.shareduicomponents.searchtools.forms.activity.ui.ActivitySearchFormContent (ActivitySearchFormInternalMain.kt:64)");
            }
            m174015q(activitySearchFormUIState.getErrorMessage(), activitySearchFormUIState.getFocusTriggerRequester(), interfaceC3048aMo12172C, 0);
            int i16 = i15 & 112;
            m174017s(activitySearchFormUIState.getLocation(), function1, interfaceC3048aMo12172C, i16);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            m174012n(activitySearchFormUIState.getDateSelector(), function1, interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: no2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55781u.m174009k(activitySearchFormUIState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m174009k(ActivitySearchFormUIState activitySearchFormUIState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m174008j(activitySearchFormUIState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m174010l(@NotNull final Modifier modifier, @NotNull final ActivitySearchFormUIState state, @NotNull final Function1<? super InterfaceC52672e, Unit> internalAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(internalAction, "internalAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-495116911);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(internalAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-495116911, i15, -1, "com.eg.shareduicomponents.searchtools.forms.activity.ui.ActivitySearchFormInternalMain (ActivitySearchFormInternalMain.kt:35)");
            }
            Modifier modifierM6667f = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(modifierM6667f, "ActivitySearchMainForm");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            Modifier modifierM7347j = C1998d1.m7347j(modifier, state.getPaddings().getContent());
            interfaceC3048aMo12172C.mo12271u(221609132);
            if (state.getFullScreenMode()) {
                i16 = 0;
                modifierM6667f = ScrollKt.m6667f(InterfaceC2039q.m7546b(c2044s, modifierM6667f, 1.0f, false, 2, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            } else {
                i16 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierThen = modifierM7347j.then(modifierM6667f);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, i16);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            int i17 = (i15 >> 3) & WebSocketProtocol.PAYLOAD_SHORT;
            m174008j(state, internalAction, interfaceC3048aMo12172C, i17);
            interfaceC3048aMo12172C.mo12244l();
            m174020v(state, internalAction, interfaceC3048aMo12172C, i17);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: no2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55781u.m174011m(modifier, state, internalAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m174011m(Modifier modifier, ActivitySearchFormUIState activitySearchFormUIState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m174010l(modifier, activitySearchFormUIState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m174012n(final DateSelectorState dateSelectorState, final Function1<? super InterfaceC52672e, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-488080188);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dateSelectorState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-488080188, i15, -1, "com.eg.shareduicomponents.searchtools.forms.activity.ui.DatePickerFieldInternal (ActivitySearchFormInternalMain.kt:101)");
            }
            interfaceC3048aMo12172C.mo12271u(689882466);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: no2.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55781u.m174013o(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90449p.m232852g((Function0) objMo12199O, dateSelectorState.getDatePickerField(), dateSelectorState.getErrorMessage(), dateSelectorState.getShowErrorMessage(), C3519q2.m15206a(Modifier.INSTANCE, "ActivitySearchDatePickerField"), null, null, null, null, false, interfaceC3048aMo12172C, 24576, 992);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: no2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55781u.m174014p(dateSelectorState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m174013o(Function1 function1) {
        function1.invoke(InterfaceC52672e.a.f210812a);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m174014p(DateSelectorState dateSelectorState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m174012n(dateSelectorState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m174015q(String str, ActivityFocusTriggerRequester activityFocusTriggerRequester, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object aVar;
        final ActivityFocusTriggerRequester activityFocusTriggerRequester2;
        InterfaceC3048a interfaceC3048a2;
        final String str2 = str;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(872286877);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(activityFocusTriggerRequester) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            activityFocusTriggerRequester2 = activityFocusTriggerRequester;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(872286877, i16, -1, "com.eg.shareduicomponents.searchtools.forms.activity.ui.ErrorSummaryFieldInternal (ActivitySearchFormInternalMain.kt:136)");
            }
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
            interfaceC3048aMo12172C.mo12271u(-1284450815);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1284448362);
            int i17 = i16 & 14;
            boolean zMo12203Q = ((i16 & 112) == 32) | (i17 == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC3127m);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                aVar = new a(activityFocusTriggerRequester, str, interfaceC3127m, c3143y, null);
                activityFocusTriggerRequester2 = activityFocusTriggerRequester;
                c3143y = c3143y;
                interfaceC3048aMo12172C.mo12187I(aVar);
            } else {
                aVar = objMo12199O2;
                activityFocusTriggerRequester2 = activityFocusTriggerRequester;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(activityFocusTriggerRequester2, (Function2) aVar, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C25398c.m75321c(str2, C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), c3143y, interfaceC3048a2, i17 | 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: no2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55781u.m174016r(str2, activityFocusTriggerRequester2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m174016r(String str, ActivityFocusTriggerRequester activityFocusTriggerRequester, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m174015q(str, activityFocusTriggerRequester, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m174017s(final LocationState locationState, final Function1<? super InterfaceC52672e, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2111514499);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(locationState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2111514499, i15, -1, "com.eg.shareduicomponents.searchtools.forms.activity.ui.LocationFieldInternal (ActivitySearchFormInternalMain.kt:85)");
            }
            interfaceC3048aMo12172C.mo12271u(-816977998);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: no2.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55781u.m174018t(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C90407h.m82683d(function0, locationState.getLocationField(), locationState.getShowErrorMessage() ? locationState.getErrorMessage() : "", C3519q2.m15206a(Modifier.INSTANCE, "ActivitySearchLocationField"), false, false, interfaceC3048aMo12172C, 3072, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: no2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55781u.m174019u(locationState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m174018t(Function1 function1) {
        function1.invoke(InterfaceC52672e.e.f210817a);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m174019u(LocationState locationState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m174017s(locationState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m174020v(final ActivitySearchFormUIState activitySearchFormUIState, final Function1<? super InterfaceC52672e, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1114531590);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(activitySearchFormUIState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1114531590, i15, -1, "com.eg.shareduicomponents.searchtools.forms.activity.ui.SearchButtonInternal (ActivitySearchFormInternalMain.kt:118)");
            }
            EGDSSearchFormButtonFragment searchButton = activitySearchFormUIState.getSearchButton();
            Modifier modifierM7347j = C1998d1.m7347j(C76120c.m238302c(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null)), activitySearchFormUIState.getPaddings().getSearchButton());
            interfaceC3048aMo12172C.mo12271u(1289701586);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: no2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55781u.m174021w(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C78144b.m245489b(searchButton, modifierM7347j, true, (Function0) objMo12199O, interfaceC3048aMo12172C, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: no2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55781u.m174022x(activitySearchFormUIState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m174021w(Function1 function1) {
        function1.invoke(InterfaceC52672e.i.f210821a);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m174022x(ActivitySearchFormUIState activitySearchFormUIState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m174020v(activitySearchFormUIState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

package x62;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsDismissAction;
import ke.ClientSideAnalytics;
import ke.Image;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md3.EnumC52075c;
import p396l2.C42769r;
import p607t1.C71330i;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qr1.C62963h;
import s72.C68031g;
import s72.C68042r;
import tz2.InterfaceC74590v;
import us.HomeCard;
import us.HomeDismissAction;
import x62.C81738k;
import xv3.InterfaceC84103o0;

/* compiled from: FullBleedNextClickExpComponent.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0091\u0001\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\u000b2\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\u000b2\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a>\u0010 \u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2#\u0010\u0012\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u000e0\u0011H\u0003¢\u0006\u0004\b \u0010!¨\u0006%²\u0006\u000e\u0010#\u001a\u00020\"8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020\"8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lus/f;", "data", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "Lmd3/c;", "egdsTextTheme", "", "panningDuration", "Ln0/i1;", "", "startProgress", "Lkotlin/Function2;", "", "Lke/l;", "", "onClickPropertyDetail", "onClickMoreProperties", "Lkotlin/Function1;", "onClose", "l", "(Lus/f;Landroidx/compose/foundation/layout/f1;Lmd3/c;JLn0/i1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Landroidx/compose/ui/Modifier;", "modifier", "u", "(Lke/c2;Landroidx/compose/ui/Modifier;Ln0/i1;JLandroidx/compose/runtime/a;II)V", "Lus/w;", "homeDismissAction", "Lkotlin/ParameterName;", "name", "analytics", "i", "(Lus/w;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x62.k */
/* loaded from: classes19.dex */
public final class C81738k {

    /* compiled from: FullBleedNextClickExpComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x62.k$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Image f337956d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f337957e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f337958f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f337959g;

        public a(Image image, Modifier modifier, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f337956d = image;
            this.f337957e = modifier;
            this.f337958f = interfaceC53449i1;
            this.f337959g = interfaceC53449i12;
        }

        /* renamed from: i */
        public static final Unit m258851i(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
            Boolean bool = Boolean.TRUE;
            interfaceC53449i1.setValue(bool);
            interfaceC53449i12.setValue(bool);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m258852k(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
            Boolean bool = Boolean.FALSE;
            interfaceC53449i1.setValue(bool);
            interfaceC53449i12.setValue(bool);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m258853h(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1418519929, i14, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.fullbleed.PanningImage.<anonymous>.<anonymous>.<anonymous> (FullBleedNextClickExpComponent.kt:242)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(this.f337956d.m120543g(), false, null, false, 14, null);
            String strM120541e = this.f337956d.m120541e();
            AbstractC62205g.FillMaximumSize fillMaximumSize = new AbstractC62205g.FillMaximumSize(0.0f, 1, null);
            EnumC62199a enumC62199a = EnumC62199a.f247576m;
            Modifier modifierM7571f = C2043r1.m7571f(this.f337957e, 0.0f, 1, null);
            interfaceC3048a.mo12271u(1381687059);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f337958f);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f337959g;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f337958f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: x62.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81738k.a.m258851i(interfaceC53449i1, interfaceC53449i12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1381691701);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f337958f);
            final InterfaceC53449i1<Boolean> interfaceC53449i13 = this.f337959g;
            final InterfaceC53449i1<Boolean> interfaceC53449i14 = this.f337958f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: x62.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81738k.a.m258852k(interfaceC53449i13, interfaceC53449i14);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18399a0.m45666b(remote, modifierM7571f, strM120541e, fillMaximumSize, enumC62199a, null, null, 0, false, null, function0, (Function0) objMo12199O2, null, interfaceC3048a, 24576, 0, 5088);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m258853h(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FullBleedNextClickExpComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.fullbleed.FullBleedNextClickExpComponentKt$PanningImage$3$1", m123675f = "FullBleedNextClickExpComponent.kt", m123676l = {263, 265, 273}, m123677m = "invokeSuspend")
    /* renamed from: x62.k$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f337960d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f337961e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f337962f;

        /* renamed from: g */
        public final /* synthetic */ long f337963g;

        /* renamed from: h */
        public final /* synthetic */ int f337964h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<Boolean> interfaceC53449i1, LazyListState lazyListState, long j14, int i14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f337961e = interfaceC53449i1;
            this.f337962f = lazyListState;
            this.f337963g = j14;
            this.f337964h = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f337961e, this.f337962f, this.f337963g, this.f337964h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0084, code lost:
        
            if (androidx.compose.foundation.gestures.C1914g0.m6874a(r1, r12, r11, r8) == r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[PHI: r8
  0x0054: PHI (r8v2 x62.k$b) = (r8v1 x62.k$b), (r8v4 x62.k$b) binds: [B:18:0x0051, B:10:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f337960d
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L28
                if (r1 == r4) goto L23
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.m122984b(r12)
                goto L87
            L16:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1e:
                kotlin.ResultKt.m122984b(r12)
                r8 = r11
                goto L54
            L23:
                kotlin.ResultKt.m122984b(r12)
                r8 = r11
                goto L49
            L28:
                kotlin.ResultKt.m122984b(r12)
                n0.i1<java.lang.Boolean> r12 = r11.f337961e
                java.lang.Object r12 = r12.getValue()
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto L87
                androidx.compose.foundation.lazy.LazyListState r5 = r11.f337962f
                r11.f337960d = r4
                r6 = 0
                r7 = 0
                r9 = 2
                r10 = 0
                r8 = r11
                java.lang.Object r11 = androidx.compose.foundation.lazy.LazyListState.m7687H(r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto L49
                goto L86
            L49:
                r8.f337960d = r3
                r11 = 250(0xfa, double:1.235E-321)
                java.lang.Object r11 = xv3.C84143y0.m264760b(r11, r8)
                if (r11 != r0) goto L54
                goto L86
            L54:
                v.s0 r11 = new v.s0
                long r3 = r8.f337963g
                int r12 = (int) r3
                r1 = 0
                v.d0 r3 = kotlin.C76927m0.m241043e()
                r11.<init>(r12, r1, r3)
                androidx.compose.foundation.lazy.LazyListState r12 = r8.f337962f
                androidx.compose.foundation.lazy.q r12 = r12.m7718t()
                java.util.List r12 = r12.mo7673h()
                java.lang.Object r12 = kotlin.collections.CollectionsKt.firstOrNull(r12)
                androidx.compose.foundation.lazy.l r12 = (androidx.compose.foundation.lazy.InterfaceC2135l) r12
                if (r12 == 0) goto L87
                androidx.compose.foundation.lazy.LazyListState r1 = r8.f337962f
                int r3 = r8.f337964h
                int r12 = r12.getSize()
                float r12 = (float) r12
                float r3 = (float) r3
                float r12 = r12 - r3
                r8.f337960d = r2
                java.lang.Object r11 = androidx.compose.foundation.gestures.C1914g0.m6874a(r1, r12, r11, r8)
                if (r11 != r0) goto L87
            L86:
                return r0
            L87:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: x62.C81738k.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: i */
    public static final void m258834i(final HomeDismissAction homeDismissAction, final Function1<? super ClientSideAnalytics, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        EnumC59867a enumC59867aM213507b;
        HomeDismissAction.DismissAction dismissAction;
        EgdsDismissAction egdsDismissAction;
        String accessibility;
        uh1 size;
        HomeDismissAction.DismissIcon dismissIcon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(288144969);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(homeDismissAction) ? 4 : 2) | i14;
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
                C3049b.m12472S(288144969, i15, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.fullbleed.CloseIcon (FullBleedNextClickExpComponent.kt:284)");
            }
            String description = null;
            Icon icon = (homeDismissAction == null || (dismissIcon = homeDismissAction.getDismissIcon()) == null) ? null : dismissIcon.getIcon();
            String id4 = icon != null ? icon.getId() : null;
            interfaceC3048aMo12172C.mo12271u(-610591073);
            Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__close;
            if (icon == null || (size = icon.getSize()) == null || (enumC59867aM213507b = C68031g.m213507b(size)) == null) {
                enumC59867aM213507b = EnumC59867a.f237977h;
            }
            if (homeDismissAction != null && (dismissAction = homeDismissAction.getDismissAction()) != null && (egdsDismissAction = dismissAction.getEgdsDismissAction()) != null && (accessibility = egdsDismissAction.getAccessibility()) != null) {
                description = accessibility;
            } else if (icon != null) {
                description = icon.getDescription();
            }
            interfaceC3048aMo12172C.mo12271u(-610586294);
            if (description == null) {
                description = C71330i.m223057b(C18376R.string.accessibility_close_button, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = C18515R.color.neutral__white;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-610576301);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(homeDismissAction) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: x62.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81738k.m258835j(function1, homeDismissAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46500a(iIntValue, enumC59867aM213507b, C3519q2.m15206a(C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null), "close_icon"), description, Integer.valueOf(i16), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x62.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81738k.m258836k(homeDismissAction, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m258835j(Function1 function1, HomeDismissAction homeDismissAction) {
        HomeDismissAction.DismissAction dismissAction;
        EgdsDismissAction egdsDismissAction;
        EgdsDismissAction.Analytics analytics;
        function1.invoke((homeDismissAction == null || (dismissAction = homeDismissAction.getDismissAction()) == null || (egdsDismissAction = dismissAction.getEgdsDismissAction()) == null || (analytics = egdsDismissAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m258836k(HomeDismissAction homeDismissAction, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m258834i(homeDismissAction, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0125  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m258837l(@org.jetbrains.annotations.NotNull final us.HomeCard r50, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.InterfaceC2006f1 r51, md3.EnumC52075c r52, long r53, kotlin.InterfaceC53449i1<java.lang.Boolean> r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r56, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r57, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.ClientSideAnalytics, kotlin.Unit> r58, androidx.compose.runtime.InterfaceC3048a r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 1891
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x62.C81738k.m258837l(us.f, androidx.compose.foundation.layout.f1, md3.c, long, n0.i1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m258838m(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final int m258839n(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: o */
    public static final Unit m258840o(Function1 function1, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        if (clientSideAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        function1.invoke(clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m258841p(HomeCard homeCard, InterfaceC2006f1 interfaceC2006f1, EnumC52075c enumC52075c, long j14, InterfaceC53449i1 interfaceC53449i1, Function2 function2, Function2 function22, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m258837l(homeCard, interfaceC2006f1, enumC52075c, j14, interfaceC53449i1, function2, function22, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m258842q(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: r */
    public static final int m258843r(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: s */
    public static final void m258844s(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: t */
    public static final Unit m258845t(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m258844s(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m258842q(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01dc  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m258846u(@org.jetbrains.annotations.NotNull final ke.Image r24, androidx.compose.p019ui.Modifier r25, kotlin.InterfaceC53449i1<java.lang.Boolean> r26, long r27, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x62.C81738k.m258846u(ke.c2, androidx.compose.ui.Modifier, n0.i1, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m258847v(Image image, Modifier modifier, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        InterfaceC2252x.m8447f(LazyRow, null, null, C76975c.m241306c(-1418519929, true, new a(image, modifier, interfaceC53449i1, interfaceC53449i12)), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m258848w(Image image, Modifier modifier, InterfaceC53449i1 interfaceC53449i1, long j14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m258846u(image, modifier, interfaceC53449i1, j14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

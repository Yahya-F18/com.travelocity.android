package d12;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.result.ActivityResult;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.appupdate.AbstractC19121d;
import com.google.android.play.core.appupdate.C19116a;
import com.google.android.play.core.appupdate.C19120c;
import com.google.android.play.core.appupdate.InterfaceC19118b;
import d12.C21085l;
import db3.C21575f;
import e12.AppUpgradeButton;
import e12.ForceUpgradeScreenModel;
import io.ably.lib.transport.Defaults;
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
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p163d.C21024h;
import p307i2.C33519j;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78233p;
import vq1.ComposableSize;

/* compiled from: ForceUpgradeScreen.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001aS\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0014\u0010\u0004\u001a+\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0015\u001a\u00020\u00072\b\b\u0001\u0010\u0016\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0019\u0010\u0004¨\u0006\u001a"}, m122960d2 = {"Le12/b;", "data", "", "x", "(Le12/b;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "appUpdateType", "Le12/a;", "Lcom/google/android/play/core/appupdate/b;", "appUpdateManager", "Lkotlin/Function0;", "onCloseBanner", "", "trackingSource", "Ltz2/v;", "tracking", "k", "(Landroidx/compose/ui/Modifier;ILe12/a;Lcom/google/android/play/core/appupdate/b;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ltz2/v;Landroidx/compose/runtime/a;II)V", "r", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "mark", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;IILandroidx/compose/runtime/a;I)V", "t", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d12.l */
/* loaded from: classes19.dex */
public final class C21085l {

    /* compiled from: ForceUpgradeScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d12.l$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f72833d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2021k f72834e;

        public a(int i14, InterfaceC2021k interfaceC2021k) {
            this.f72833d = i14;
            this.f72834e = interfaceC2021k;
        }

        /* renamed from: a */
        public final void m62011a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(851898221, i14, -1, "com.eg.shareduicomponents.engagement.appstartup.ForceUpgradeImage.<anonymous>.<anonymous> (ForceUpgradeScreen.kt:188)");
            }
            C18430g0.m45932a(this.f72833d, this.f72834e.mo7508d(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48444q4(interfaceC3048a, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12802e()), null, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m62011a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ForceUpgradeScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: d12.l$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ForceUpgradeScreenModel f72835d;

        public b(ForceUpgradeScreenModel forceUpgradeScreenModel) {
            this.f72835d = forceUpgradeScreenModel;
        }

        /* renamed from: k */
        public static final Unit m62015k(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layout) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            interfaceC53449i1.setValue(Integer.valueOf(C42769r.m134845f(layout.mo14052b())));
            interfaceC53449i12.setValue(Integer.valueOf(C42769r.m134846g(layout.mo14052b())));
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m62016m(InterfaceC74590v interfaceC74590v, ForceUpgradeScreenModel forceUpgradeScreenModel) {
            interfaceC74590v.track(C21072a.m61981b("force_upgrade"), forceUpgradeScreenModel.getOnShowScreenAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m62017n(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m62018i(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-35681229, i14, -1, "com.eg.shareduicomponents.engagement.appstartup.ForceUpgradeScreen.<anonymous> (ForceUpgradeScreen.kt:56)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
            Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048a.mo12271u(767157693);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(767159645);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            InterfaceC19118b interfaceC19118bM52128a = C19120c.m52128a(context);
            Intrinsics.checkNotNullExpressionValue(interfaceC19118bM52128a, "create(...)");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(companion2, "ForceUpgradeScreenContainer"), 0.0f, 1, null);
            interfaceC3048a.mo12271u(767168570);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: d12.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21085l.b.m62015k(interfaceC53449i1, interfaceC53449i12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM7571f, (Function1) objMo12199O3);
            String onShowScreenAnalytics = this.f72835d.getOnShowScreenAnalytics();
            ComposableSize composableSize = new ComposableSize(((Number) interfaceC53449i1.getValue()).intValue(), ((Number) interfaceC53449i12.getValue()).intValue());
            interfaceC3048a.mo12271u(767183078);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12268t(this.f72835d);
            final ForceUpgradeScreenModel forceUpgradeScreenModel = this.f72835d;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: d12.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21085l.b.m62016m(tracking, forceUpgradeScreenModel);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, onShowScreenAnalytics, composableSize, false, false, false, null, (Function0) objMo12199O4, 60, null);
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            ForceUpgradeScreenModel forceUpgradeScreenModel2 = this.f72835d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM245735z);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C21085l.m62004t(forceUpgradeScreenModel2, interfaceC3048a, 0);
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "ForceUpgradeImage");
            interfaceC3048a.mo12271u(-1726959263);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: d12.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21085l.b.m62017n((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierMo7547a = c2044s.mo7547a(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O5), 1.0f, false);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C21085l.m62006v(C1998d1.m7349l(C2043r1.m7576k(modifierMo7547a, 0.0f, c18518c.m48404l4(interfaceC3048a, i15), 1, null), c18518c.m48493w5(interfaceC3048a, i15), c18518c.m48152F5(interfaceC3048a, i15)), forceUpgradeScreenModel2.getImage(), forceUpgradeScreenModel2.getBrandMark(), interfaceC3048a, 0);
            C21085l.m62002r(forceUpgradeScreenModel2, interfaceC3048a, 0);
            C21085l.m61995k(C1998d1.m7351n(C2043r1.m7573h(companion2, 0.0f, 1, null), c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48477u5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48477u5(interfaceC3048a, i15)), 0, forceUpgradeScreenModel2.getButtonAppUpgrade(), interfaceC19118bM52128a, null, "force_update_accepted", tracking, interfaceC3048a, 196608, 18);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m62018i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0147  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m61995k(androidx.compose.p019ui.Modifier r28, int r29, @org.jetbrains.annotations.NotNull final e12.AppUpgradeButton r30, @org.jetbrains.annotations.NotNull final com.google.android.play.core.appupdate.InterfaceC19118b r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final java.lang.String r33, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d12.C21085l.m61995k(androidx.compose.ui.Modifier, int, e12.a, com.google.android.play.core.appupdate.b, kotlin.jvm.functions.Function0, java.lang.String, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m61996l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m61997m(ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m61998n(InterfaceC74590v interfaceC74590v, String str, AppUpgradeButton appUpgradeButton, final InterfaceC19118b interfaceC19118b, Function0 function0, final int i14, final C21024h c21024h) {
        interfaceC74590v.track(C21072a.m61982c(str), appUpgradeButton.getButtonAppUpgradeAnalytics());
        Task<C19116a> taskMo52127b = interfaceC19118b.mo52127b();
        Intrinsics.checkNotNullExpressionValue(taskMo52127b, "getAppUpdateInfo(...)");
        final Function1 function1 = new Function1() { // from class: d12.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C21085l.m61999o(i14, interfaceC19118b, c21024h, (C19116a) obj);
            }
        };
        taskMo52127b.addOnSuccessListener(new OnSuccessListener() { // from class: d12.k
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                C21085l.m62000p(function1, obj);
            }
        });
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m61999o(int i14, InterfaceC19118b interfaceC19118b, C21024h c21024h, C19116a c19116a) {
        if (c19116a.m52121c() == 2 && c19116a.m52119a(i14)) {
            interfaceC19118b.mo52126a(c19116a, c21024h, AbstractC19121d.m52130d(i14).mo52133a());
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m62000p(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* renamed from: q */
    public static final Unit m62001q(Modifier modifier, int i14, AppUpgradeButton appUpgradeButton, InterfaceC19118b interfaceC19118b, Function0 function0, String str, InterfaceC74590v interfaceC74590v, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m61995k(modifier, i14, appUpgradeButton, interfaceC19118b, function0, str, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m62002r(final ForceUpgradeScreenModel forceUpgradeScreenModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(352102773);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(forceUpgradeScreenModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(352102773, i15, -1, "com.eg.shareduicomponents.engagement.appstartup.ForceUpgradeBody (ForceUpgradeScreen.kt:160)");
            }
            C18465v0.m46468a(forceUpgradeScreenModel.getBody(), new AbstractC52073a.c(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "ForceUpgradeBody"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d12.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21085l.m62003s(forceUpgradeScreenModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m62003s(ForceUpgradeScreenModel forceUpgradeScreenModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m62002r(forceUpgradeScreenModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m62004t(final ForceUpgradeScreenModel forceUpgradeScreenModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1380704800);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(forceUpgradeScreenModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1380704800, i15, -1, "com.eg.shareduicomponents.engagement.appstartup.ForceUpgradeHeader (ForceUpgradeScreen.kt:200)");
            }
            C18400a1.m45685a(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "ForceUpgradeHeader"), 0.0f, 1, null), new EGDSTypographyAttributes(forceUpgradeScreenModel.getHeader(), null, false, null, null, C33519j.INSTANCE.m99525a(), 30, null), AbstractC52077e.e.f208193b, interfaceC3048aMo12172C, (AbstractC52077e.e.f208202k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d12.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21085l.m62005u(forceUpgradeScreenModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m62005u(ForceUpgradeScreenModel forceUpgradeScreenModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m62004t(forceUpgradeScreenModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m62006v(final Modifier modifier, final int i14, final int i15, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1470888295);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 256 : 128;
        }
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1470888295, i17, -1, "com.eg.shareduicomponents.engagement.appstartup.ForceUpgradeImage (ForceUpgradeScreen.kt:180)");
            }
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Local(i14, false, 2, null), null, null, new AbstractC62205g.FillMaxWidth(0.0f, 1, null), null, null, null, 0, false, null, null, null, C76975c.m241308e(851898221, true, new a(i15, C2024l.f10204a), interfaceC3048aMo12172C, 54), interfaceC3048a2, 0, 384, 4086);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d12.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21085l.m62007w(modifier, i14, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m62007w(Modifier modifier, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m62006v(modifier, i14, i15, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m62008x(@NotNull final ForceUpgradeScreenModel data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(891565439);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(891565439, i15, -1, "com.eg.shareduicomponents.engagement.appstartup.ForceUpgradeScreen (ForceUpgradeScreen.kt:54)");
            }
            C21575f.m63405d(C21575f.m63406e(interfaceC3048aMo12172C, 0), C76975c.m241308e(-35681229, true, new b(data), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d12.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21085l.m62009y(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m62009y(ForceUpgradeScreenModel forceUpgradeScreenModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m62008x(forceUpgradeScreenModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

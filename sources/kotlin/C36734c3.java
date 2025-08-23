package kotlin;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.ReqResponseLog;
import fk1.C27417s0;
import hk1.AbstractC32317o;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C36734c3;
import kotlin.C65545k3;
import kotlin.C77919i;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import lk1.C44156b;
import lk1.InterfaceC44157c;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.AffiliatesStatsRequestInput;
import md0.AffiliatesVideoUploadRequestInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesMenu;
import p658v0.C76975c;
import pk1.C60475m;
import rz2.C66903q;
import tz2.AbstractC74583o;

/* compiled from: AffiliateUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJg\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJW\u0010!\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b!\u0010\"J5\u0010(\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010#2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001d0%H\u0000¢\u0006\u0004\b(\u0010)JG\u0010+\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0000¢\u0006\u0004\b+\u0010,J!\u00100\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-2\u0006\u0010\u000e\u001a\u00020\u0019¢\u0006\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Ljj1/c3;", "", "<init>", "()V", "", "input", "", "h", "(Ljava/lang/String;)Z", "Lcq1/j;", "bottomSheetDialogHelper", "Lmd0/s7;", "clientContext", "Lmd0/u40;", "context", "Lmd0/v9;", ReqResponseLog.KEY_REQUEST, "Ljj1/b4;", "viewModel", "isTagAvailable", "switchState", "Ljj1/ja;", "toolbarDuetSurveyViewModel", "Llk1/c;", "toolboxSurveySurveySource", "Landroid/content/Context;", "localContext", "Ltz2/o;", "experimentProvider", "", "p", "(Lcq1/j;Lmd0/s7;Lmd0/u40;Lmd0/v9;Ljj1/b4;ZZLjj1/ja;Llk1/c;Landroid/content/Context;Ltz2/o;)V", "Lmd0/oj;", "m", "(Lcq1/j;Lmd0/s7;Lmd0/u40;Ljj1/b4;Lmd0/oj;Ltz2/o;Landroid/content/Context;Llk1/c;Ljj1/ja;)V", "Lkc/oi;", "menuData", "Lkotlin/Function1;", "Lhk1/o;", "onEvent", "k", "(Lcq1/j;Lkc/oi;Lkotlin/jvm/functions/Function1;)V", "isAffiliateTagFormAvailable", "i", "(Lcq1/j;Lmd0/s7;Lmd0/u40;Lmd0/v9;Ljj1/b4;ZZ)V", "Lkotlin/Pair;", "", "", "g", "(Landroid/content/Context;)Lkotlin/Pair;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.c3 */
/* loaded from: classes18.dex */
public final class C36734c3 {

    /* renamed from: a */
    @NotNull
    public static final C36734c3 f141119a = new C36734c3();

    /* compiled from: AffiliateUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.c3$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesClientContextInput f141120d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f141121e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesCreateLinkRequestInput f141122f;

        /* renamed from: g */
        public final /* synthetic */ C36723b4 f141123g;

        /* renamed from: h */
        public final /* synthetic */ C20475j f141124h;

        /* renamed from: i */
        public final /* synthetic */ boolean f141125i;

        /* renamed from: j */
        public final /* synthetic */ boolean f141126j;

        public a(AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, C36723b4 c36723b4, C20475j c20475j, boolean z14, boolean z15) {
            this.f141120d = affiliatesClientContextInput;
            this.f141121e = contextInput;
            this.f141122f = affiliatesCreateLinkRequestInput;
            this.f141123g = c36723b4;
            this.f141124h = c20475j;
            this.f141125i = z14;
            this.f141126j = z15;
        }

        /* renamed from: i */
        public static final Unit m109929i(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m109930k(C20475j c20475j, AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, C36723b4 c36723b4, boolean z14, boolean z15, C36825ja c36825ja, InterfaceC44157c interfaceC44157c, Context context, AbstractC74583o abstractC74583o) {
            c20475j.m59708g();
            C36734c3.f141119a.m109926p(c20475j, affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, c36723b4, z14, z15, c36825ja, interfaceC44157c, context, abstractC74583o);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m109931h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(715762776, i14, -1, "com.eg.shareduicomponents.affiliate.AffiliateUtils.showCreateLinkBottomSheet.<anonymous> (AffiliateUtils.kt:187)");
            }
            final C36825ja c36825ja = new C36825ja();
            final InterfaceC44157c interfaceC44157c = (InterfaceC44157c) interfaceC3048a.mo12231e(C44156b.m138993c());
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
            AffiliatesClientContextInput affiliatesClientContextInput = this.f141120d;
            ContextInput contextInput = this.f141121e;
            AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput = this.f141122f;
            C36723b4 c36723b4 = this.f141123g;
            interfaceC3048a.mo12271u(37600333);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f141124h);
            final C20475j c20475j = this.f141124h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jj1.a3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36734c3.a.m109929i(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(37605154);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f141124h) | interfaceC3048a.mo12203Q(this.f141120d) | interfaceC3048a.mo12203Q(this.f141121e) | interfaceC3048a.mo12203Q(this.f141122f) | interfaceC3048a.mo12203Q(this.f141123g) | interfaceC3048a.mo12274v(this.f141125i) | interfaceC3048a.mo12274v(this.f141126j) | interfaceC3048a.mo12268t(c36825ja) | interfaceC3048a.mo12203Q(interfaceC44157c) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(abstractC74583o);
            final C20475j c20475j2 = this.f141124h;
            final AffiliatesClientContextInput affiliatesClientContextInput2 = this.f141120d;
            final ContextInput contextInput2 = this.f141121e;
            final AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput2 = this.f141122f;
            final C36723b4 c36723b42 = this.f141123g;
            final boolean z14 = this.f141125i;
            final boolean z15 = this.f141126j;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function0() { // from class: jj1.b3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36734c3.a.m109930k(c20475j2, affiliatesClientContextInput2, contextInput2, affiliatesCreateLinkRequestInput2, c36723b42, z14, z15, c36825ja, interfaceC44157c, context, abstractC74583o);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O2 = obj;
            }
            interfaceC3048a.mo12262r();
            C36800h9.m110224C(affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, c36723b4, function0, (Function0) objMo12199O2, this.f141124h, this.f141125i, this.f141126j, interfaceC3048a, C20475j.f70343e << 18, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m109931h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.c3$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesMenu f141127d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC32317o, Unit> f141128e;

        /* compiled from: AffiliateUtils.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: jj1.c3$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AffiliatesMenu f141129d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC32317o, Unit> f141130e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AffiliatesMenu affiliatesMenu, Function1<? super AbstractC32317o, Unit> function1) {
                this.f141129d = affiliatesMenu;
                this.f141130e = function1;
            }

            /* renamed from: a */
            public final void m109935a(InterfaceC3048a interfaceC3048a, int i14) throws NoSuchFieldException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(660592098, i14, -1, "com.eg.shareduicomponents.affiliate.AffiliateUtils.showToolBoxMenuBottomSheet.<anonymous>.<anonymous>.<anonymous> (AffiliateUtils.kt:162)");
                }
                C60475m.m188927i(this.f141129d, this.f141130e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws NoSuchFieldException {
                m109935a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(AffiliatesMenu affiliatesMenu, Function1<? super AbstractC32317o, Unit> function1) {
            this.f141127d = affiliatesMenu;
            this.f141128e = function1;
        }

        /* renamed from: h */
        public static final Unit m109933h(AffiliatesMenu affiliatesMenu, Function1 function1) {
            AffiliatesMenu.Toolbar toolbar = affiliatesMenu.getToolbar();
            if (toolbar != null) {
                function1.invoke(new AbstractC32317o.HeaderButtonClick(toolbar.getAffiliatesToolBar().getDismissButton().getAffiliateButton().getAction().getAffiliatesButtonAction()));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m109934g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-249832711, i14, -1, "com.eg.shareduicomponents.affiliate.AffiliateUtils.showToolBoxMenuBottomSheet.<anonymous>.<anonymous> (AffiliateUtils.kt:142)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(Modifier.INSTANCE, ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null), "menuV2Sheet");
            interfaceC3048a.mo12271u(677352477);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f141127d) | interfaceC3048a.mo12268t(this.f141128e);
            final AffiliatesMenu affiliatesMenu = this.f141127d;
            final Function1<AbstractC32317o, Unit> function1 = this.f141128e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jj1.d3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36734c3.b.m109933h(affiliatesMenu, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C27417s0.m81644b(true, modifierM15206a, (Function0) objMo12199O, true, false, C76975c.m241308e(660592098, true, new a(this.f141127d, this.f141128e), interfaceC3048a, 54), interfaceC3048a, 224262, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m109934g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.c3$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextInput f141131d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesClientContextInput f141132e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesVideoUploadRequestInput f141133f;

        /* renamed from: g */
        public final /* synthetic */ C36723b4 f141134g;

        /* renamed from: h */
        public final /* synthetic */ C36825ja f141135h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC74583o f141136i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC44157c f141137j;

        /* renamed from: k */
        public final /* synthetic */ Context f141138k;

        /* renamed from: l */
        public final /* synthetic */ C20475j f141139l;

        public c(ContextInput contextInput, AffiliatesClientContextInput affiliatesClientContextInput, AffiliatesVideoUploadRequestInput affiliatesVideoUploadRequestInput, C36723b4 c36723b4, C36825ja c36825ja, AbstractC74583o abstractC74583o, InterfaceC44157c interfaceC44157c, Context context, C20475j c20475j) {
            this.f141131d = contextInput;
            this.f141132e = affiliatesClientContextInput;
            this.f141133f = affiliatesVideoUploadRequestInput;
            this.f141134g = c36723b4;
            this.f141135h = c36825ja;
            this.f141136i = abstractC74583o;
            this.f141137j = interfaceC44157c;
            this.f141138k = context;
            this.f141139l = c20475j;
        }

        /* renamed from: i */
        public static final Unit m109938i(C36825ja c36825ja, AbstractC74583o abstractC74583o, InterfaceC44157c interfaceC44157c, Context context, final C20475j c20475j) {
            c36825ja.m110314p3(abstractC74583o, interfaceC44157c, context, new Function0() { // from class: jj1.f3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C36734c3.c.m109939k(c20475j);
                }
            });
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m109939k(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m109940h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(90057297, i14, -1, "com.eg.shareduicomponents.affiliate.AffiliateUtils.showVideoUploadBottomSheet.<anonymous> (AffiliateUtils.kt:110)");
            }
            ContextInput contextInput = this.f141131d;
            AffiliatesClientContextInput affiliatesClientContextInput = this.f141132e;
            AffiliatesVideoUploadRequestInput affiliatesVideoUploadRequestInput = this.f141133f;
            C36723b4 c36723b4 = this.f141134g;
            interfaceC3048a.mo12271u(-1501115493);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f141135h) | interfaceC3048a.mo12203Q(this.f141136i) | interfaceC3048a.mo12203Q(this.f141137j) | interfaceC3048a.mo12203Q(this.f141138k) | interfaceC3048a.mo12203Q(this.f141139l);
            final C36825ja c36825ja = this.f141135h;
            final AbstractC74583o abstractC74583o = this.f141136i;
            final InterfaceC44157c interfaceC44157c = this.f141137j;
            final Context context = this.f141138k;
            final C20475j c20475j = this.f141139l;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: jj1.e3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36734c3.c.m109938i(c36825ja, abstractC74583o, interfaceC44157c, context, c20475j);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048a.mo12262r();
            C65545k3.m205069b(contextInput, affiliatesClientContextInput, affiliatesVideoUploadRequestInput, null, null, null, false, null, null, null, c36723b4, (Function0) objMo12199O, interfaceC3048a, 0, 0, 1016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m109940h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.c3$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesCreateLinkRequestInput f141140d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f141141e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesClientContextInput f141142f;

        /* renamed from: g */
        public final /* synthetic */ C36825ja f141143g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC74583o f141144h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC44157c f141145i;

        /* renamed from: j */
        public final /* synthetic */ Context f141146j;

        /* renamed from: k */
        public final /* synthetic */ C20475j f141147k;

        /* renamed from: l */
        public final /* synthetic */ C36723b4 f141148l;

        /* renamed from: m */
        public final /* synthetic */ boolean f141149m;

        /* renamed from: n */
        public final /* synthetic */ boolean f141150n;

        public d(AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, ContextInput contextInput, AffiliatesClientContextInput affiliatesClientContextInput, C36825ja c36825ja, AbstractC74583o abstractC74583o, InterfaceC44157c interfaceC44157c, Context context, C20475j c20475j, C36723b4 c36723b4, boolean z14, boolean z15) {
            this.f141140d = affiliatesCreateLinkRequestInput;
            this.f141141e = contextInput;
            this.f141142f = affiliatesClientContextInput;
            this.f141143g = c36825ja;
            this.f141144h = abstractC74583o;
            this.f141145i = interfaceC44157c;
            this.f141146j = context;
            this.f141147k = c20475j;
            this.f141148l = c36723b4;
            this.f141149m = z14;
            this.f141150n = z15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m109944k(C36825ja c36825ja, AbstractC74583o abstractC74583o, InterfaceC44157c interfaceC44157c, Context context, final C20475j c20475j) {
            c36825ja.m110314p3(abstractC74583o, interfaceC44157c, context, new Function0() { // from class: jj1.i3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C36734c3.d.m109945m(c20475j);
                }
            });
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public static final Unit m109945m(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m109946n(C20475j c20475j, AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, C36723b4 c36723b4, boolean z14, boolean z15) {
            c20475j.m59708g();
            C36734c3.f141119a.m109923i(c20475j, affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, c36723b4, z14, z15);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m109947i(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1191787207, i14, -1, "com.eg.shareduicomponents.affiliate.AffiliateUtils.showViewStatsBottomSheet.<anonymous> (AffiliateUtils.kt:59)");
            }
            AffiliatesStatsRequestInput affiliatesStatsRequestInput = new AffiliatesStatsRequestInput(this.f141140d.m161057b());
            ContextInput contextInput = this.f141141e;
            AffiliatesClientContextInput affiliatesClientContextInput = this.f141142f;
            interfaceC3048a.mo12271u(-828598977);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f141143g) | interfaceC3048a.mo12203Q(this.f141144h) | interfaceC3048a.mo12203Q(this.f141145i) | interfaceC3048a.mo12203Q(this.f141146j) | interfaceC3048a.mo12203Q(this.f141147k);
            final C36825ja c36825ja = this.f141143g;
            final AbstractC74583o abstractC74583o = this.f141144h;
            final InterfaceC44157c interfaceC44157c = this.f141145i;
            final Context context = this.f141146j;
            final C20475j c20475j = this.f141147k;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jj1.g3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36734c3.d.m109944k(c36825ja, abstractC74583o, interfaceC44157c, context, c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-828588319);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f141147k) | interfaceC3048a.mo12203Q(this.f141142f) | interfaceC3048a.mo12203Q(this.f141141e) | interfaceC3048a.mo12203Q(this.f141140d) | interfaceC3048a.mo12203Q(this.f141148l) | interfaceC3048a.mo12274v(this.f141149m) | interfaceC3048a.mo12274v(this.f141150n);
            final C20475j c20475j2 = this.f141147k;
            final AffiliatesClientContextInput affiliatesClientContextInput2 = this.f141142f;
            final ContextInput contextInput2 = this.f141141e;
            final AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput = this.f141140d;
            final C36723b4 c36723b4 = this.f141148l;
            final boolean z14 = this.f141149m;
            final boolean z15 = this.f141150n;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function02 = new Function0() { // from class: jj1.h3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36734c3.d.m109946n(c20475j2, affiliatesClientContextInput2, contextInput2, affiliatesCreateLinkRequestInput, c36723b4, z14, z15);
                    }
                };
                interfaceC3048a.mo12187I(function02);
                objMo12199O2 = function02;
            }
            interfaceC3048a.mo12262r();
            C77919i.m244915b(contextInput, affiliatesClientContextInput, affiliatesStatsRequestInput, null, null, null, false, null, null, null, function0, (Function0) objMo12199O2, interfaceC3048a, 0, 0, 1016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m109947i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final Unit m109915j(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m109916l(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m109917n(C36825ja c36825ja, AbstractC74583o abstractC74583o, InterfaceC44157c interfaceC44157c, Context context) {
        c36825ja.m110314p3(abstractC74583o, interfaceC44157c, context, new Function0() { // from class: jj1.y2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C36734c3.m109918o();
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m109918o() {
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m109919q(C36825ja c36825ja, AbstractC74583o abstractC74583o, InterfaceC44157c interfaceC44157c, Context context) {
        c36825ja.m110314p3(abstractC74583o, interfaceC44157c, context, new Function0() { // from class: jj1.z2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C36734c3.m109920r();
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m109920r() {
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: g */
    public final Pair<Float, Integer> m109921g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i14 = displayMetrics.heightPixels;
        return new Pair<>(Float.valueOf(i14 <= 1280 ? 0.1f : (1281 > i14 || i14 >= 2851) ? 0.3f : 0.2f), Integer.valueOf(displayMetrics.heightPixels));
    }

    /* renamed from: h */
    public final boolean m109922h(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return (input.length() == 1 || input.length() == 2 || !new Regex("^[a-z0-9_-]{0,40}$").m130253h(input)) ? false : true;
    }

    /* renamed from: i */
    public final void m109923i(@NotNull final C20475j bottomSheetDialogHelper, @NotNull AffiliatesClientContextInput clientContext, @NotNull ContextInput context, @NotNull AffiliatesCreateLinkRequestInput request, @NotNull C36723b4 viewModel, boolean isAffiliateTagFormAvailable, boolean switchState) {
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(new Function0() { // from class: jj1.x2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C36734c3.m109915j(bottomSheetDialogHelper);
            }
        }, C76975c.m241306c(715762776, true, new a(clientContext, context, request, viewModel, bottomSheetDialogHelper, isAffiliateTagFormAvailable, switchState)), 0, 4, null), false, false, 2, null);
    }

    /* renamed from: k */
    public final void m109924k(@NotNull final C20475j bottomSheetDialogHelper, AffiliatesMenu menuData, @NotNull Function1<? super AbstractC32317o, Unit> onEvent) {
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        if (menuData != null) {
            C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(new Function0() { // from class: jj1.w2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C36734c3.m109916l(bottomSheetDialogHelper);
                }
            }, C76975c.m241306c(-249832711, true, new b(menuData, onEvent)), 0, 4, null), false, false, 2, null);
        }
    }

    /* renamed from: m */
    public final void m109925m(@NotNull C20475j bottomSheetDialogHelper, @NotNull AffiliatesClientContextInput clientContext, @NotNull ContextInput context, @NotNull C36723b4 viewModel, @NotNull AffiliatesVideoUploadRequestInput request, @NotNull final AbstractC74583o experimentProvider, @NotNull final Context localContext, @NotNull final InterfaceC44157c toolboxSurveySurveySource, @NotNull final C36825ja toolbarDuetSurveyViewModel) {
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(localContext, "localContext");
        Intrinsics.checkNotNullParameter(toolboxSurveySurveySource, "toolboxSurveySurveySource");
        Intrinsics.checkNotNullParameter(toolbarDuetSurveyViewModel, "toolbarDuetSurveyViewModel");
        C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(new Function0() { // from class: jj1.v2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C36734c3.m109917n(toolbarDuetSurveyViewModel, experimentProvider, toolboxSurveySurveySource, localContext);
            }
        }, C76975c.m241306c(90057297, true, new c(context, clientContext, request, viewModel, toolbarDuetSurveyViewModel, experimentProvider, toolboxSurveySurveySource, localContext, bottomSheetDialogHelper)), 0, 4, null), false, false, 2, null);
    }

    /* renamed from: p */
    public final void m109926p(@NotNull C20475j bottomSheetDialogHelper, @NotNull AffiliatesClientContextInput clientContext, @NotNull ContextInput context, @NotNull AffiliatesCreateLinkRequestInput request, @NotNull C36723b4 viewModel, boolean isTagAvailable, boolean switchState, @NotNull final C36825ja toolbarDuetSurveyViewModel, @NotNull final InterfaceC44157c toolboxSurveySurveySource, @NotNull final Context localContext, @NotNull final AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(toolbarDuetSurveyViewModel, "toolbarDuetSurveyViewModel");
        Intrinsics.checkNotNullParameter(toolboxSurveySurveySource, "toolboxSurveySurveySource");
        Intrinsics.checkNotNullParameter(localContext, "localContext");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(new Function0() { // from class: jj1.u2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C36734c3.m109919q(toolbarDuetSurveyViewModel, experimentProvider, toolboxSurveySurveySource, localContext);
            }
        }, C76975c.m241306c(1191787207, true, new d(request, context, clientContext, toolbarDuetSurveyViewModel, experimentProvider, toolboxSurveySurveySource, localContext, bottomSheetDialogHelper, viewModel, isTagAvailable, switchState)), 0, 4, null), false, false, 2, null);
    }
}

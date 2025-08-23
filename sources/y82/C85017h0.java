package y82;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21574e;
import db3.C21575f;
import java.util.ArrayList;
import k92.C38978a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43319j;
import l92.C43321l;
import m92.InsurtechShoppingResponseModel;
import md0.ResidencyDetailsInput;
import md0.jt1;
import md0.m53;
import nu.InsurtechClickstreamAnalyticsData;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechBenefitDialogContent;
import p390ku.InsurtechDialog;
import p390ku.InsurtechDialogHeading;
import p390ku.InsurtechExperinceDialogTriggerAction;
import p390ku.InsurtechSelectionFooter;
import p390ku.InsurtechUpdateOfferAction;
import p390ku.InsurtechUpdateProductSelectionAction;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p658v0.C76975c;
import p92.C59781c;
import rz2.C66903q;
import sb3.EGDSCardContent;
import t21.InsuranceLinkSelected;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import y82.C85017h0;

/* compiled from: InsurtechPageLevelInfo.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ac\u0010\u000e\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0012\u001a\u00020\f2\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lku/h1;", "result", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "", "insuranceContinuationToken", "Ljava/util/ArrayList;", "Lnu/r;", "Lkotlin/collections/ArrayList;", "clickStream", "Lkotlin/Function1;", "", "", "onClick", "b", "(Lku/h1;Lp92/c;Ljava/lang/String;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "e", "(Ljava/util/ArrayList;Ltz2/v;)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y82.h0 */
/* loaded from: classes19.dex */
public final class C85017h0 {

    /* compiled from: InsurtechPageLevelInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y82.h0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C59781c f350052d;

        /* renamed from: e */
        public final /* synthetic */ boolean f350053e;

        /* renamed from: f */
        public final /* synthetic */ InsurtechDialog f350054f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f350055g;

        /* renamed from: h */
        public final /* synthetic */ String f350056h;

        /* compiled from: InsurtechPageLevelInfo.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: y82.h0$a$a, reason: collision with other inner class name */
        public static final class C90330a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C59781c f350057d;

            /* renamed from: e */
            public final /* synthetic */ boolean f350058e;

            /* renamed from: f */
            public final /* synthetic */ InsurtechDialog f350059f;

            /* renamed from: g */
            public final /* synthetic */ Function1<Boolean, Unit> f350060g;

            /* renamed from: h */
            public final /* synthetic */ String f350061h;

            /* compiled from: InsurtechPageLevelInfo.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: y82.h0$a$a$a, reason: collision with other inner class name */
            public static final class C90331a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ InsurtechSelectionFooter f350062d;

                /* renamed from: e */
                public final /* synthetic */ C59781c f350063e;

                /* renamed from: f */
                public final /* synthetic */ Function1<Boolean, Unit> f350064f;

                /* renamed from: g */
                public final /* synthetic */ String f350065g;

                /* compiled from: InsurtechPageLevelInfo.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: y82.h0$a$a$a$a, reason: collision with other inner class name */
                public static final class C90332a implements Function2<InterfaceC3048a, Integer, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ InsurtechSelectionFooter f350066d;

                    /* renamed from: e */
                    public final /* synthetic */ C59781c f350067e;

                    /* renamed from: f */
                    public final /* synthetic */ Function1<Boolean, Unit> f350068f;

                    /* renamed from: g */
                    public final /* synthetic */ String f350069g;

                    /* JADX WARN: Multi-variable type inference failed */
                    public C90332a(InsurtechSelectionFooter insurtechSelectionFooter, C59781c c59781c, Function1<? super Boolean, Unit> function1, String str) {
                        this.f350066d = insurtechSelectionFooter;
                        this.f350067e = c59781c;
                        this.f350068f = function1;
                        this.f350069g = str;
                    }

                    /* renamed from: h */
                    public static final Unit m267383h(C59781c c59781c, Function1 function1, String str, InsurtechActionFragment it) {
                        InsurtechExperinceDialogTriggerAction insurtechExperinceDialogTriggerAction;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (c59781c != null && (insurtechExperinceDialogTriggerAction = it.getInsurtechExperinceDialogTriggerAction()) != null && Intrinsics.m123810e(insurtechExperinceDialogTriggerAction.getDialogId(), "CONFIRMATION_DIALOG")) {
                            function1.invoke(Boolean.TRUE);
                        }
                        if (c59781c != null) {
                            c59781c.m186890F3(true);
                        }
                        InsurtechUpdateOfferAction insurtechUpdateOfferAction = it.getInsurtechUpdateOfferAction();
                        if (insurtechUpdateOfferAction != null) {
                            if (c59781c != null) {
                                c59781c.m186892H3(insurtechUpdateOfferAction);
                            }
                            function1.invoke(Boolean.FALSE);
                        }
                        InsurtechUpdateProductSelectionAction insurtechUpdateProductSelectionAction = it.getInsurtechUpdateProductSelectionAction();
                        if (insurtechUpdateProductSelectionAction != null && str != null && c59781c != null) {
                            c59781c.m186888D3(insurtechUpdateProductSelectionAction, str);
                        }
                        return Unit.f159932a;
                    }

                    /* renamed from: g */
                    public final void m267384g(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1910750010, i14, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechPageLevelInfo.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InsurtechPageLevelInfo.kt:62)");
                        }
                        InsurtechSelectionFooter insurtechSelectionFooter = this.f350066d;
                        interfaceC3048a.mo12271u(825778823);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f350067e) | interfaceC3048a.mo12268t(this.f350068f) | interfaceC3048a.mo12268t(this.f350069g);
                        final C59781c c59781c = this.f350067e;
                        final Function1<Boolean, Unit> function1 = this.f350068f;
                        final String str = this.f350069g;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: y82.g0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C85017h0.a.C90330a.C90331a.C90332a.m267383h(c59781c, function1, str, (InsurtechActionFragment) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        C85073v0.m267527c(insurtechSelectionFooter, (Function1) objMo12199O, interfaceC3048a, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        m267384g(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public C90331a(InsurtechSelectionFooter insurtechSelectionFooter, C59781c c59781c, Function1<? super Boolean, Unit> function1, String str) {
                    this.f350062d = insurtechSelectionFooter;
                    this.f350063e = c59781c;
                    this.f350064f = function1;
                    this.f350065g = str;
                }

                /* renamed from: a */
                public final void m267381a(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-721372900, i14, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechPageLevelInfo.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InsurtechPageLevelInfo.kt:55)");
                    }
                    C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(1910750010, true, new C90332a(this.f350062d, this.f350063e, this.f350064f, this.f350065g), interfaceC3048a, 54), 2, null), C1998d1.m7348k(C3519q2.m15206a(Modifier.INSTANCE, "InsurtechPageLevelInfo"), C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, EGDSCardContent.f272734d, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m267381a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C90330a(C59781c c59781c, boolean z14, InsurtechDialog insurtechDialog, Function1<? super Boolean, Unit> function1, String str) {
                this.f350057d = c59781c;
                this.f350058e = z14;
                this.f350059f = insurtechDialog;
                this.f350060g = function1;
                this.f350061h = str;
            }

            /* renamed from: a */
            public final void m267380a(InterfaceC3048a interfaceC3048a, int i14) {
                InsurtechDialog.DialogFooter dialogFooter;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1547363886, i14, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechPageLevelInfo.<anonymous>.<anonymous> (InsurtechPageLevelInfo.kt:52)");
                }
                C59781c c59781c = this.f350057d;
                if ((c59781c != null && c59781c.get_isPriceSummaryEnabled()) || this.f350058e) {
                    InsurtechDialog insurtechDialog = this.f350059f;
                    InsurtechSelectionFooter insurtechSelectionFooter = (insurtechDialog == null || (dialogFooter = insurtechDialog.getDialogFooter()) == null) ? null : dialogFooter.getInsurtechSelectionFooter();
                    if (insurtechSelectionFooter != null) {
                        C2774l3.m10993a(null, null, C21574e.f74567a.m63399a(interfaceC3048a, C21574e.f74568b).m11277c(), 0L, null, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), C76975c.m241308e(-721372900, true, new C90331a(insurtechSelectionFooter, this.f350057d, this.f350060g, this.f350061h), interfaceC3048a, 54), interfaceC3048a, 1572864, 27);
                    }
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m267380a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C59781c c59781c, boolean z14, InsurtechDialog insurtechDialog, Function1<? super Boolean, Unit> function1, String str) {
            this.f350052d = c59781c;
            this.f350053e = z14;
            this.f350054f = insurtechDialog;
            this.f350055g = function1;
            this.f350056h = str;
        }

        /* renamed from: a */
        public final void m267379a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1955759353, i14, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechPageLevelInfo.<anonymous> (InsurtechPageLevelInfo.kt:51)");
            }
            C21575f.m63402a(0, 0, C76975c.m241308e(-1547363886, true, new C90330a(this.f350052d, this.f350053e, this.f350054f, this.f350055g, this.f350056h), interfaceC3048a, 54), interfaceC3048a, 384, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m267379a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechPageLevelInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y82.h0$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechDialog f350070d;

        /* renamed from: e */
        public final /* synthetic */ C59781c f350071e;

        /* renamed from: f */
        public final /* synthetic */ ArrayList<InsurtechClickstreamAnalyticsData> f350072f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f350073g;

        public b(InsurtechDialog insurtechDialog, C59781c c59781c, ArrayList<InsurtechClickstreamAnalyticsData> arrayList, InterfaceC74590v interfaceC74590v) {
            this.f350070d = insurtechDialog;
            this.f350071e = c59781c;
            this.f350072f = arrayList;
            this.f350073g = interfaceC74590v;
        }

        /* renamed from: k */
        public static final Unit m267388k() {
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m267389m(C59781c c59781c, ResidencyDetailsInput residencyDetailsInput, m53 m53Var) {
            Intrinsics.checkNotNullParameter(residencyDetailsInput, "residencyDetailsInput");
            if (c59781c != null) {
                c59781c.m186904v3().mo25601h(new InsurtechShoppingResponseModel(jt1.f193914h, "", null, residencyDetailsInput, null));
                C43321l.f173203a.m136622b(true);
            }
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m267390n(ArrayList arrayList, InterfaceC74590v interfaceC74590v, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C85017h0.m267378e(arrayList, interfaceC74590v);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m267391i(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            InsurtechDialog.DialogContent dialogContent;
            InsurtechDialog.DialogHeading dialogHeading;
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(124083967, i15, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechPageLevelInfo.<anonymous> (InsurtechPageLevelInfo.kt:97)");
            }
            boolean zM116450f = C38978a.m116450f((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()));
            EnumC42771t enumC42771t = EnumC42771t.Ltr;
            Modifier.Companion companion = Modifier.INSTANCE;
            float fM7346i = C1998d1.m7346i(paddingValues, enumC42771t);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            InsurtechBenefitDialogContent insurtechBenefitDialogContent = null;
            Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7571f(C1998d1.m7351n(companion, C42759h.m134762p(fM7346i + c18518c.m48128C5(interfaceC3048a, i16)), C42759h.m134762p(paddingValues.getTop() + c18518c.m48128C5(interfaceC3048a, i16)), C42759h.m134762p(C1998d1.m7345h(paddingValues, enumC42771t) + c18518c.m48128C5(interfaceC3048a, i16)), paddingValues.getBottom()), 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            InterfaceC3070c.b bVarM12808k = zM116450f ? InterfaceC3070c.INSTANCE.m12808k() : InterfaceC3070c.INSTANCE.m12804g();
            InsurtechDialog insurtechDialog = this.f350070d;
            final C59781c c59781c = this.f350071e;
            final ArrayList<InsurtechClickstreamAnalyticsData> arrayList = this.f350072f;
            final InterfaceC74590v interfaceC74590v = this.f350073g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12808k, interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6667f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InsurtechDialogHeading insurtechDialogHeading = (insurtechDialog == null || (dialogHeading = insurtechDialog.getDialogHeading()) == null) ? null : dialogHeading.getInsurtechDialogHeading();
            interfaceC3048a.mo12271u(1666247126);
            if (insurtechDialogHeading != null) {
                interfaceC3048a.mo12271u(-541697091);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion3.m12453a()) {
                    objMo12199O = new Function0() { // from class: y82.i0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C85017h0.b.m267388k();
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-541695009);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(c59781c);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion3.m12453a()) {
                    objMo12199O2 = new Function2() { // from class: y82.j0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C85017h0.b.m267389m(c59781c, (ResidencyDetailsInput) obj, (m53) obj2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C85088z.m267535c(insurtechDialogHeading, function0, (Function2) objMo12199O2, interfaceC3048a, 48);
            }
            interfaceC3048a.mo12262r();
            if (insurtechDialog != null && (dialogContent = insurtechDialog.getDialogContent()) != null) {
                insurtechBenefitDialogContent = dialogContent.getInsurtechBenefitDialogContent();
            }
            interfaceC3048a.mo12271u(1666276324);
            if (insurtechBenefitDialogContent != null) {
                interfaceC3048a.mo12271u(-541664726);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(arrayList) | interfaceC3048a.mo12203Q(interfaceC74590v);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: y82.k0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C85017h0.b.m267390n(arrayList, interfaceC74590v, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C85015g3.m267366j(insurtechBenefitDialogContent, false, (Function1) objMo12199O3, interfaceC3048a, 48, 0);
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048a, i16)), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m267391i(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267375b(p390ku.InsurtechDialog r34, p92.C59781c r35, java.lang.String r36, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y82.C85017h0.m267375b(ku.h1, p92.c, java.lang.String, java.util.ArrayList, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m267376c(InsurtechDialog insurtechDialog, C59781c c59781c, String str, ArrayList arrayList, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267375b(insurtechDialog, c59781c, str, arrayList, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m267378e(ArrayList<InsurtechClickstreamAnalyticsData> arrayList, InterfaceC74590v interfaceC74590v) {
        if (arrayList != null) {
            for (InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData : arrayList) {
                if (Intrinsics.m123810e("TERMS_AND_CONDITION", insurtechClickstreamAnalyticsData.getReferenceId())) {
                    Pair<InsuranceLinkSelected, String> pairM136617a = C43319j.m136617a(insurtechClickstreamAnalyticsData, "Booking Form");
                    InsuranceLinkSelected insuranceLinkSelectedM122967a = pairM136617a.m122967a();
                    String strM122968b = pairM136617a.m122968b();
                    if (insuranceLinkSelectedM122967a != null && strM122968b != null) {
                        interfaceC74590v.track(insuranceLinkSelectedM122967a, strM122968b);
                    }
                }
            }
        }
    }
}

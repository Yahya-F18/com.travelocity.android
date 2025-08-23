package ia2;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43319j;
import md0.ResidencyDetailsInput;
import md0.m53;
import p390ku.InsurtechBenefitDialogContent;
import p390ku.InsurtechDialog;
import p390ku.InsurtechDialogHeading;
import p390ku.InsurtechPricePresentationDialogContent;
import p390ku.InsurtechProductSelectAction;
import p390ku.InsurtechSelectionFooter;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;
import y82.C85088z;

/* compiled from: PostPurchasePageLevelInfoDialog.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aJ\u0010\u000b\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u0011\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lku/h1;", "result", "", "selectedInsuranceProductId", "Lkotlin/Function1;", "Lku/t5;", "Lkotlin/ParameterName;", "name", "action", "", "onInsurtechUpdateProductSelectionAction", "l", "(Lku/h1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "Landroidx/compose/ui/Modifier;", "modifier", "g", "(Lku/h1;Ltz2/v;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ia2.m */
/* loaded from: classes19.dex */
public final class C33965m {

    /* compiled from: PostPurchasePageLevelInfoDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.ui.dialogs.PostPurchasePageLevelInfoDialogKt$PostPurchasePageLevelInfoDialog$2$1", m123675f = "PostPurchasePageLevelInfoDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ia2.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f128830d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechDialog f128831e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f128832f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InsurtechDialog insurtechDialog, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f128831e = insurtechDialog;
            this.f128832f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f128831e, this.f128832f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InsurtechDialog.OnDisplayAnalytics onDisplayAnalytics;
            ClientSideAnalytics clientSideAnalytics;
            C23268a.m68194g();
            if (this.f128830d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InsurtechDialog insurtechDialog = this.f128831e;
            if (insurtechDialog != null && (onDisplayAnalytics = insurtechDialog.getOnDisplayAnalytics()) != null && (clientSideAnalytics = onDisplayAnalytics.getClientSideAnalytics()) != null) {
                C43319j.m136619c(clientSideAnalytics, this.f128832f, null, 2, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchasePageLevelInfoDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ia2.m$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechDialog f128833d;

        /* renamed from: e */
        public final /* synthetic */ String f128834e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f128835f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InsurtechProductSelectAction, Unit> f128836g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InsurtechDialog insurtechDialog, String str, InterfaceC74590v interfaceC74590v, Function1<? super InsurtechProductSelectAction, Unit> function1) {
            this.f128833d = insurtechDialog;
            this.f128834e = str;
            this.f128835f = interfaceC74590v;
            this.f128836g = function1;
        }

        /* renamed from: a */
        public final void m101064a(InterfaceC3048a interfaceC3048a, int i14) {
            InsurtechDialog.DialogContent dialogContent;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1335784278, i14, -1, "com.eg.shareduicomponents.insurtech.postPurchase.ui.dialogs.PostPurchasePageLevelInfoDialog.<anonymous> (PostPurchasePageLevelInfoDialog.kt:39)");
            }
            InsurtechDialog insurtechDialog = this.f128833d;
            if (Intrinsics.m123810e((insurtechDialog == null || (dialogContent = insurtechDialog.getDialogContent()) == null) ? null : dialogContent.get__typename(), "InsurtechBenefitDialogContent")) {
                InsurtechDialog.DialogFooter dialogFooter = this.f128833d.getDialogFooter();
                InsurtechSelectionFooter insurtechSelectionFooter = dialogFooter != null ? dialogFooter.getInsurtechSelectionFooter() : null;
                if (insurtechSelectionFooter != null) {
                    C33958f.m101038b(insurtechSelectionFooter, this.f128834e, this.f128835f, this.f128836g, interfaceC3048a, 0);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m101064a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PostPurchasePageLevelInfoDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ia2.m$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechDialog f128837d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f128838e;

        public c(InsurtechDialog insurtechDialog, InterfaceC74590v interfaceC74590v) {
            this.f128837d = insurtechDialog;
            this.f128838e = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m101065a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(paddingValues) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1091389262, i14, -1, "com.eg.shareduicomponents.insurtech.postPurchase.ui.dialogs.PostPurchasePageLevelInfoDialog.<anonymous> (PostPurchasePageLevelInfoDialog.kt:50)");
            }
            C33965m.m101055g(this.f128837d, this.f128838e, C1998d1.m7347j(Modifier.INSTANCE, paddingValues), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m101065a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m101055g(final InsurtechDialog insurtechDialog, final InterfaceC74590v interfaceC74590v, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InsurtechDialog.DialogContent dialogContent;
        InsurtechDialog.DialogContent dialogContent2;
        InsurtechDialog.DialogHeading dialogHeading;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-828862112);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-828862112, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.ui.dialogs.PageLevelInfoDialogContent (PostPurchasePageLevelInfoDialog.kt:59)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(modifier, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM6667f = ScrollKt.m6667f(C3519q2.m15206a(C1998d1.m7348k(modifierM7571f, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), "PageLevelInfoDialogContent"), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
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
            InsurtechDialogHeading insurtechDialogHeading = (insurtechDialog == null || (dialogHeading = insurtechDialog.getDialogHeading()) == null) ? null : dialogHeading.getInsurtechDialogHeading();
            interfaceC3048aMo12172C.mo12271u(-12628211);
            if (insurtechDialogHeading != null) {
                interfaceC3048aMo12172C.mo12271u(1832201451);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = new Function0() { // from class: ia2.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33965m.m101057i();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1832202740);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function2() { // from class: ia2.j
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C33965m.m101058j((ResidencyDetailsInput) obj, (m53) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C85088z.m267535c(insurtechDialogHeading, function0, (Function2) objMo12199O2, interfaceC3048aMo12172C, 432);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            InsurtechBenefitDialogContent insurtechBenefitDialogContent = (insurtechDialog == null || (dialogContent2 = insurtechDialog.getDialogContent()) == null) ? null : dialogContent2.getInsurtechBenefitDialogContent();
            interfaceC3048aMo12172C.mo12271u(-12618901);
            if (insurtechBenefitDialogContent != null) {
                interfaceC3048aMo12172C.mo12271u(1832213259);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: ia2.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33965m.m101056h((String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C33955c.m101030c(insurtechBenefitDialogContent, interfaceC74590v, (Function1) objMo12199O3, interfaceC3048aMo12172C, (i15 & 112) | 384);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            InsurtechPricePresentationDialogContent insurtechPricePresentationDialogContent = (insurtechDialog == null || (dialogContent = insurtechDialog.getDialogContent()) == null) ? null : dialogContent.getInsurtechPricePresentationDialogContent();
            interfaceC3048aMo12172C.mo12271u(-12608473);
            if (insurtechPricePresentationDialogContent != null) {
                C33972t.m101075j(insurtechPricePresentationDialogContent, interfaceC3048aMo12172C, 0);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ia2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33965m.m101059k(insurtechDialog, interfaceC74590v, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m101056h(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m101057i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m101058j(ResidencyDetailsInput residencyDetailsInput, m53 m53Var) {
        Intrinsics.checkNotNullParameter(residencyDetailsInput, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m101059k(InsurtechDialog insurtechDialog, InterfaceC74590v interfaceC74590v, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m101055g(insurtechDialog, interfaceC74590v, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m101060l(final p390ku.InsurtechDialog r32, java.lang.String r33, kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ia2.C33965m.m101060l(ku.h1, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m101061m(InsurtechProductSelectAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m101062n(InsurtechDialog insurtechDialog, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m101060l(insurtechDialog, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

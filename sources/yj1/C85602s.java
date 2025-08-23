package yj1;

import ak1.InterfaceC1248d;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dk1.InterfaceC22230b;
import ek1.C24987b;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.AffiliatesCreateCollectionRequestInput;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesFormError;
import p378kc.AffiliatesToast;
import p378kc.CreateCollectionForm;
import vj1.C77854s;
import wj1.C79568b;
import xj1.C83043a;
import yj1.C85602s;

/* compiled from: CreateCollectionFormView.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001ak\u0010\u0011\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00020\n2\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lxj1/a;", "collectionListViewModel", "", PhoneLaunchActivity.TAG, "(Lxj1/a;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "Lkc/bd;", "onError", "", "onLoad", "Lkotlin/Function2;", "Lkc/d3;", "Lkotlin/ParameterName;", "name", "action", "Lmd0/g9;", "data", "k", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function2;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yj1.s */
/* loaded from: classes18.dex */
public final class C85602s {

    /* compiled from: CreateCollectionFormView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yj1.s$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<AffiliatesFormError> f353144d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f353145e;

        /* renamed from: f */
        public final /* synthetic */ CreateCollectionForm f353146f;

        /* renamed from: g */
        public final /* synthetic */ Function2<AffiliatesButtonAction, AffiliatesCreateCollectionRequestInput, Unit> f353147g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53449i1<AffiliatesFormError> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, CreateCollectionForm createCollectionForm, Function2<? super AffiliatesButtonAction, ? super AffiliatesCreateCollectionRequestInput, Unit> function2) {
            this.f353144d = interfaceC53449i1;
            this.f353145e = interfaceC53449i12;
            this.f353146f = createCollectionForm;
            this.f353147g = function2;
        }

        /* renamed from: h */
        public static final Unit m268901h(Function2 function2, AffiliatesButtonAction action, AffiliatesCreateCollectionRequestInput affiliatesCreateCollectionRequestInput) {
            Intrinsics.checkNotNullParameter(action, "action");
            function2.invoke(action, affiliatesCreateCollectionRequestInput);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m268902g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(227504443, i14, -1, "com.eg.shareduicomponents.affiliate.collectionlist.ui.CreateCollectionFormView.<anonymous>.<anonymous> (CreateCollectionFormView.kt:51)");
            }
            AffiliatesFormError value = this.f353144d.getValue();
            boolean zBooleanValue = this.f353145e.getValue().booleanValue();
            CreateCollectionForm createCollectionForm = this.f353146f;
            interfaceC3048a.mo12271u(-922511531);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f353147g);
            final Function2<AffiliatesButtonAction, AffiliatesCreateCollectionRequestInput, Unit> function2 = this.f353147g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: yj1.r
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C85602s.a.m268901h(function2, (AffiliatesButtonAction) obj, (AffiliatesCreateCollectionRequestInput) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C77854s.m244747H(createCollectionForm, value, zBooleanValue, (Function2) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m268902g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CreateCollectionFormView.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004R\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"yj1/s$b", "Ldk1/b;", "", "b", "()V", "Lkc/zs;", "toast", "d", "(Lkc/zs;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lek1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lek1/b;", "affliateProxy", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yj1.s$b */
    public static final class b implements InterfaceC22230b {

        /* renamed from: a */
        public final /* synthetic */ C83043a f353148a;

        public b(C83043a c83043a) {
            this.f353148a = c83043a;
        }

        @Override // dk1.InterfaceC22229a
        /* renamed from: a */
        public void mo65078a() {
            this.f353148a.refreshPage();
        }

        @Override // dk1.InterfaceC22230b
        /* renamed from: b */
        public void mo65081b() {
            this.f353148a.m262195w3();
        }

        @Override // dk1.InterfaceC22229a
        /* renamed from: c */
        public C24987b mo65079c() {
            return this.f353148a.getAffliateProxy();
        }

        @Override // dk1.InterfaceC22229a
        /* renamed from: d */
        public void mo65080d(AffiliatesToast toast) {
            this.f353148a.m262198z3(toast);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015e  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268893f(final xj1.C83043a r11, androidx.compose.runtime.InterfaceC3048a r12, final int r13, final int r14) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yj1.C85602s.m268893f(xj1.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m268894g(InterfaceC53449i1 interfaceC53449i1, AffiliatesFormError affiliatesFormError) {
        interfaceC53449i1.setValue(affiliatesFormError);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m268895h(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m268896i(C83043a c83043a) {
        c83043a.m262195w3();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m268897j(C83043a c83043a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268893f(c83043a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Function2<AffiliatesButtonAction, AffiliatesCreateCollectionRequestInput, Unit> m268898k(Function1<? super AffiliatesFormError, Unit> function1, Function1<? super Boolean, Unit> function12, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(592078408);
        if (C3049b.m12463J()) {
            C3049b.m12472S(592078408, i14, -1, "com.eg.shareduicomponents.affiliate.collectionlist.ui.actionHandler (CreateCollectionFormView.kt:66)");
        }
        final C83043a c83043aM268903a = C85603t.m268903a(interfaceC3048a, 0);
        final InterfaceC1248d<AffiliatesCreateCollectionRequestInput> interfaceC1248dM250743a = C79568b.m250743a(new b(c83043aM268903a), function1, function12, interfaceC3048a, (i14 << 3) & 1008);
        interfaceC3048a.mo12271u(1778554457);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC1248dM250743a) | interfaceC3048a.mo12203Q(c83043aM268903a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function2() { // from class: yj1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85602s.m268899l(interfaceC1248dM250743a, c83043aM268903a, (AffiliatesButtonAction) obj, (AffiliatesCreateCollectionRequestInput) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function2<AffiliatesButtonAction, AffiliatesCreateCollectionRequestInput, Unit> function2 = (Function2) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function2;
    }

    /* renamed from: l */
    public static final Unit m268899l(InterfaceC1248d<AffiliatesCreateCollectionRequestInput> interfaceC1248d, C83043a c83043a, AffiliatesButtonAction affiliatesButtonAction, AffiliatesCreateCollectionRequestInput affiliatesCreateCollectionRequestInput) {
        if (affiliatesButtonAction.getAffiliatesSaveAction() != null && affiliatesCreateCollectionRequestInput != null) {
            interfaceC1248d.mo3800a(affiliatesCreateCollectionRequestInput);
        }
        if (affiliatesButtonAction.getAffiliatesCloseAction() != null) {
            c83043a.m262195w3();
        }
        if (affiliatesButtonAction.getAffiliatesBackAction() != null) {
            c83043a.m262195w3();
        }
        if (affiliatesButtonAction.getAffiliatesCancelAction() != null) {
            c83043a.m262195w3();
        }
        return Unit.f159932a;
    }
}

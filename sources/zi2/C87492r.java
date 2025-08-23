package zi2;

import aj2.C1065d0;
import aj2.EnumC1108r1;
import aj2.OffersInquiryNavigationData;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kb2.TripsViewData;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DateRangeInput;
import md0.OffersInquiryFormInput;
import md0.PropertySearchCriteriaInput;
import p338j7.C36207i;
import p658v0.C76975c;
import p699wb.SubmitInquiryMutation;
import ui2.AbstractC75743k0;
import ui2.OffersInquiryDataProvider;

/* compiled from: InquiryFormNavigation.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aë\u0001\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\u00022\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Li7/b0;", "navController", "Lkotlin/Function1;", "Laj2/q1;", "", "navHandler", "", "launchExternalUrl", "launchInternalUrl", "Lmd0/lc0;", "dateRangeInput", "Lui2/l0;", "inquiryDataProvider", "navigationData", "Lui2/k0;", "inquiryAction", "Lkb2/k2;", "onActionCompleted", "Lkotlin/Function0;", "onDialogueClose", "showToast", "travelerQAComponent", "Lmd0/ug2;", "inquiryFormInput", "Lmd0/w23;", "searchCriteria", "j", "(Li7/b0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lmd0/lc0;Lui2/l0;Laj2/q1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lmd0/ug2;Lmd0/w23;Landroidx/compose/runtime/a;III)V", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zi2.r */
/* loaded from: classes2.dex */
public final class C87492r {

    /* compiled from: InquiryFormNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zi2.r$a */
    public static final class a implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OffersInquiryDataProvider f362222d;

        /* renamed from: e */
        public final /* synthetic */ OffersInquiryFormInput f362223e;

        /* renamed from: f */
        public final /* synthetic */ PropertySearchCriteriaInput f362224f;

        /* renamed from: g */
        public final /* synthetic */ Function1<OffersInquiryNavigationData, Unit> f362225g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f362226h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f362227i;

        /* renamed from: j */
        public final /* synthetic */ DateRangeInput f362228j;

        /* renamed from: k */
        public final /* synthetic */ Function1<AbstractC75743k0, Unit> f362229k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f362230l;

        /* JADX WARN: Multi-variable type inference failed */
        public a(OffersInquiryDataProvider offersInquiryDataProvider, OffersInquiryFormInput offersInquiryFormInput, PropertySearchCriteriaInput propertySearchCriteriaInput, Function1<? super OffersInquiryNavigationData, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, DateRangeInput dateRangeInput, Function1<? super AbstractC75743k0, Unit> function14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f362222d = offersInquiryDataProvider;
            this.f362223e = offersInquiryFormInput;
            this.f362224f = propertySearchCriteriaInput;
            this.f362225g = function1;
            this.f362226h = function12;
            this.f362227i = function13;
            this.f362228j = dateRangeInput;
            this.f362229k = function14;
            this.f362230l = function2;
        }

        /* renamed from: a */
        public final void m274837a(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1961473358, i14, -1, "com.eg.shareduicomponents.offersinquiry.formcontent.InquiryFormNavigation.<anonymous>.<anonymous>.<anonymous> (InquiryFormNavigation.kt:39)");
            }
            String propertyID = this.f362222d.getPropertyID();
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            C87494t.m274840b(null, companion.m146518b(this.f362223e), propertyID, null, null, null, companion.m146519c(this.f362224f), null, null, null, null, null, false, null, null, null, this.f362225g, this.f362226h, this.f362227i, this.f362228j, this.f362222d, this.f362229k, this.f362230l, interfaceC3048a, 0, 0, 0, 65465);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m274837a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InquiryFormNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zi2.r$b */
    public static final class b implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OffersInquiryNavigationData f362231d;

        /* renamed from: e */
        public final /* synthetic */ Function1<TripsViewData, Unit> f362232e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f362233f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f362234g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(OffersInquiryNavigationData offersInquiryNavigationData, Function1<? super TripsViewData, Unit> function1, Function0<Unit> function0, Function1<? super String, Unit> function12) {
            this.f362231d = offersInquiryNavigationData;
            this.f362232e = function1;
            this.f362233f = function0;
            this.f362234g = function12;
        }

        /* renamed from: a */
        public final void m274838a(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1343680169, i14, -1, "com.eg.shareduicomponents.offersinquiry.formcontent.InquiryFormNavigation.<anonymous>.<anonymous>.<anonymous> (InquiryFormNavigation.kt:53)");
            }
            OffersInquiryNavigationData offersInquiryNavigationData = this.f362231d;
            C1065d0.m3521u((SubmitInquiryMutation.Data) (offersInquiryNavigationData != null ? offersInquiryNavigationData.getParams() : null), this.f362232e, this.f362233f, this.f362234g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m274838a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012d  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274827j(@org.jetbrains.annotations.NotNull final kotlin.C33721b0 r33, kotlin.jvm.functions.Function1<? super aj2.OffersInquiryNavigationData, kotlin.Unit> r34, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r35, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, final md0.DateRangeInput r37, @org.jetbrains.annotations.NotNull final ui2.OffersInquiryDataProvider r38, aj2.OffersInquiryNavigationData r39, kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r40, kotlin.jvm.functions.Function1<? super kb2.TripsViewData, kotlin.Unit> r41, kotlin.jvm.functions.Function0<kotlin.Unit> r42, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, @org.jetbrains.annotations.NotNull final md0.OffersInquiryFormInput r45, final md0.PropertySearchCriteriaInput r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1059
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zi2.C87492r.m274827j(i7.b0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, md0.lc0, ui2.l0, aj2.q1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, md0.ug2, md0.w23, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m274828k(OffersInquiryNavigationData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m274829l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m274830m(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m274831n(OffersInquiryDataProvider offersInquiryDataProvider, OffersInquiryFormInput offersInquiryFormInput, PropertySearchCriteriaInput propertySearchCriteriaInput, Function1 function1, Function1 function12, Function1 function13, DateRangeInput dateRangeInput, Function1 function14, Function2 function2, OffersInquiryNavigationData offersInquiryNavigationData, Function1 function15, Function0 function0, Function1 function16, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        C36207i.m108290b(NavHost, EnumC1108r1.f5776d.m3621b(), null, null, C76975c.m241306c(-1961473358, true, new a(offersInquiryDataProvider, offersInquiryFormInput, propertySearchCriteriaInput, function1, function12, function13, dateRangeInput, function14, function2)), 6, null);
        C36207i.m108290b(NavHost, EnumC1108r1.f5777e.m3621b(), null, null, C76975c.m241306c(1343680169, true, new b(offersInquiryNavigationData, function15, function0, function16)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m274832o(C33721b0 c33721b0, Function1 function1, Function1 function12, Function1 function13, DateRangeInput dateRangeInput, OffersInquiryDataProvider offersInquiryDataProvider, OffersInquiryNavigationData offersInquiryNavigationData, Function1 function14, Function1 function15, Function0 function0, Function1 function16, Function2 function2, OffersInquiryFormInput offersInquiryFormInput, PropertySearchCriteriaInput propertySearchCriteriaInput, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m274827j(c33721b0, function1, function12, function13, dateRangeInput, offersInquiryDataProvider, offersInquiryNavigationData, function14, function15, function0, function16, function2, offersInquiryFormInput, propertySearchCriteriaInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m274833p(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m274834q(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m274835r(AbstractC75743k0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m274836s(TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}

package ui2;

import ah1.ChoreographyConfig;
import aj2.OffersInquiryNavigationData;
import android.content.Context;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.inquiry.C9322R;
import du3.C23268a;
import gb3.C29275d;
import kb2.TripsViewData;
import kotlin.C33721b0;
import kotlin.C33727e0;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DateRangeInput;
import md0.OffersInquiryFormInput;
import md0.PropertySearchCriteriaInput;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p699wb.OffersContactHostQuery;
import re.OffersContactHostButton;
import re.OffersContactHostSection;
import ri2.C65483a;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import ui2.AbstractC75743k0;
import ui2.C75753n1;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import wi2.C79496e;
import xi2.TravelerSelectorData;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zz2.C89027h;

/* compiled from: OffersInquiry.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0088\u0001\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a|\u0010\u001c\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001ac\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\t2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b!\u0010\"\u001ag\u0010'\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u001a2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000e0\t2\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000e0\t2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0001¢\u0006\u0004\b'\u0010(\u001a\u008b\u0001\u0010,\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010)2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000e0\t2\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000e0\t2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\t2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0003¢\u0006\u0004\b,\u0010-\u001a\u001d\u0010/\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0003¢\u0006\u0004\b/\u00100\u001a\u001f\u00105\u001a\u00020\u000e2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0000¢\u0006\u0004\b5\u00106\u001a\u0015\u00107\u001a\u0004\u0018\u00010\u000f*\u00020\u001aH\u0002¢\u0006\u0004\b7\u00108\u001a\u0015\u0010:\u001a\u0004\u0018\u000109*\u00020\u001aH\u0002¢\u0006\u0004\b:\u0010;¨\u0006?²\u0006\u0010\u0010*\u001a\u0004\u0018\u00010)8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010=\u001a\u0004\u0018\u00010<8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010>\u001a\u0002038\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/ug2;", "inquiryFormInput", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lui2/l0;", "inquiryDataProvider", "Lkotlin/Function1;", "Lui2/k0;", "Lkotlin/ParameterName;", "name", "action", "", "", "propertyId", "Lah1/d;", "choreographyConfig", "Lkotlin/Function0;", "travelerQAComponent", "", "showHeader", "A", "(Landroidx/compose/ui/Modifier;Lmd0/ug2;Lma/w0;Lui2/l0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lah1/d;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;II)V", "Luz2/d;", "Lwb/n0$b;", "result", "B", "(Landroidx/compose/ui/Modifier;Luz2/d;Lui2/l0;Lma/w0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;II)V", "data", "searchCriteriaInput", "inquiryAction", "C", "(Landroidx/compose/ui/Modifier;Lwb/n0$b;Lui2/l0;Lmd0/w23;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;II)V", "queryResult", "launchExternalUrl", "launchInternalUrl", "contactHostButtonClick", "Q", "(Lwb/n0$b;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lmd0/lc0;", "dateRangeInput", "closeDialog", "W", "(Lwb/n0$b;Lui2/l0;Lmd0/lc0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "onCloseClick", "j0", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Li7/b0;", "navController", "Laj2/q1;", "navData", "u0", "(Li7/b0;Laj2/q1;)V", "t0", "(Lwb/n0$b;)Ljava/lang/String;", "Lre/s30;", "s0", "(Lwb/n0$b;)Lre/s30;", "Lxi2/l;", "newTravelerSelectorData", "navigationData", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ui2.n1 */
/* loaded from: classes2.dex */
public final class C75753n1 {

    /* compiled from: OffersInquiry.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ui2.n1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<OffersContactHostQuery.Data> f306807d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f306808e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f306809f;

        /* renamed from: g */
        public final /* synthetic */ OffersInquiryDataProvider f306810g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC75743k0, Unit> f306811h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f306812i;

        /* renamed from: j */
        public final /* synthetic */ boolean f306813j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC76863d<OffersContactHostQuery.Data> abstractC76863d, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, Modifier modifier, OffersInquiryDataProvider offersInquiryDataProvider, Function1<? super AbstractC75743k0, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z14) {
            this.f306807d = abstractC76863d;
            this.f306808e = abstractC46506w0;
            this.f306809f = modifier;
            this.f306810g = offersInquiryDataProvider;
            this.f306811h = function1;
            this.f306812i = function2;
            this.f306813j = z14;
        }

        /* renamed from: a */
        public final void m237407a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(316606946, i14, -1, "com.eg.shareduicomponents.offersinquiry.OffersInquiry.<anonymous> (OffersInquiry.kt:139)");
            }
            OffersContactHostQuery.Data bVar = (OffersContactHostQuery.Data) ((AbstractC76863d.Success) this.f306807d).mo240752a();
            if (bVar != null) {
                AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0 = this.f306808e;
                C75753n1.m237335C(this.f306809f, bVar, this.f306810g, abstractC46506w0.m146515a(), this.f306811h, this.f306812i, this.f306813j, interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m237407a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OffersInquiry.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ui2.n1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OffersContactHostQuery.Data f306814d;

        /* renamed from: e */
        public final /* synthetic */ OffersInquiryDataProvider f306815e;

        /* renamed from: f */
        public final /* synthetic */ Context f306816f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC75743k0, Unit> f306817g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f306818h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<DateRangeInput> f306819i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f306820j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<TravelerSelectorData> f306821k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f306822l;

        /* JADX WARN: Multi-variable type inference failed */
        public b(OffersContactHostQuery.Data bVar, OffersInquiryDataProvider offersInquiryDataProvider, Context context, Function1<? super AbstractC75743k0, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC53449i1<DateRangeInput> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<TravelerSelectorData> interfaceC53449i13, InterfaceC53449i1<Boolean> interfaceC53449i14) {
            this.f306814d = bVar;
            this.f306815e = offersInquiryDataProvider;
            this.f306816f = context;
            this.f306817g = function1;
            this.f306818h = function2;
            this.f306819i = interfaceC53449i1;
            this.f306820j = interfaceC53449i12;
            this.f306821k = interfaceC53449i13;
            this.f306822l = interfaceC53449i14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public static final Unit m237412m(Context context, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C65483a.f262433a.m204831a(context, it);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m237413n(Context context, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C65483a.m204830c(C65483a.f262433a, context, it, false, false, false, false, false, 124, null);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m237414r(InterfaceC53449i1 interfaceC53449i1, Function1 function1, OffersInquiryDataProvider offersInquiryDataProvider, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, AbstractC75743k0 action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action instanceof AbstractC75743k0.DatesChanged) {
                C75753n1.m237348P(interfaceC53449i12, ((AbstractC75743k0.DatesChanged) action).getInput());
                interfaceC53449i1.setValue(Boolean.TRUE);
            } else if (action instanceof AbstractC75743k0.TravelersChanged) {
                AbstractC75743k0.TravelersChanged travelersChanged = (AbstractC75743k0.TravelersChanged) action;
                C75753n1.m237340H(interfaceC53449i13, new TravelerSelectorData(travelersChanged.getAdults(), travelersChanged.m237327b(), travelersChanged.getTravelingWithPets()));
            } else if (action instanceof AbstractC75743k0.PropertySaved) {
                function1.invoke(new AbstractC75743k0.PropertySaved(((AbstractC75743k0.PropertySaved) action).getTripsViewData()));
            } else {
                if (!(action instanceof AbstractC75743k0.ReserveRequested)) {
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC75743k0.ReserveRequested reserveRequested = (AbstractC75743k0.ReserveRequested) action;
                AbstractC75743k0.ReserveRequested reserveRequested2 = new AbstractC75743k0.ReserveRequested(offersInquiryDataProvider.getPropertyID(), reserveRequested.getPrepareCheckout(), C75753n1.m237347O(interfaceC53449i12), reserveRequested.getData());
                reserveRequested2.m237325c(C75753n1.m237339G(interfaceC53449i13));
                function1.invoke(reserveRequested2);
                interfaceC53449i1.setValue(Boolean.FALSE);
                C75753n1.m237340H(interfaceC53449i13, null);
                C75753n1.m237336D(interfaceC53449i14, interfaceC53449i1, function1, interfaceC53449i12, interfaceC53449i13);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: v */
        public static final Unit m237415v(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14) {
            C75753n1.m237336D(interfaceC53449i1, interfaceC53449i12, function1, interfaceC53449i13, interfaceC53449i14);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m237416k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m237416k(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1627526947, i14, -1, "com.eg.shareduicomponents.offersinquiry.OffersInquiry.<anonymous> (OffersInquiry.kt:230)");
            }
            OffersContactHostQuery.Data bVar = this.f306814d;
            OffersInquiryDataProvider offersInquiryDataProvider = this.f306815e;
            DateRangeInput dateRangeInputM237347O = C75753n1.m237347O(this.f306819i);
            interfaceC3048a.mo12271u(-564508427);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f306816f);
            final Context context = this.f306816f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ui2.o1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C75753n1.b.m237412m(context, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-564503755);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f306816f);
            final Context context2 = this.f306816f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ui2.p1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C75753n1.b.m237413n(context2, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-564497466);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f306817g) | interfaceC3048a.mo12268t(this.f306815e);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f306820j;
            final Function1<AbstractC75743k0, Unit> function13 = this.f306817g;
            final OffersInquiryDataProvider offersInquiryDataProvider2 = this.f306815e;
            final InterfaceC53449i1<DateRangeInput> interfaceC53449i12 = this.f306819i;
            final InterfaceC53449i1<TravelerSelectorData> interfaceC53449i13 = this.f306821k;
            final InterfaceC53449i1<Boolean> interfaceC53449i14 = this.f306822l;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function14 = new Function1() { // from class: ui2.q1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C75753n1.b.m237414r(interfaceC53449i1, function13, offersInquiryDataProvider2, interfaceC53449i12, interfaceC53449i13, interfaceC53449i14, (AbstractC75743k0) obj);
                    }
                };
                interfaceC3048a.mo12187I(function14);
                objMo12199O3 = function14;
            }
            Function1 function15 = (Function1) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-564438974);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f306817g);
            final InterfaceC53449i1<Boolean> interfaceC53449i15 = this.f306822l;
            final InterfaceC53449i1<Boolean> interfaceC53449i16 = this.f306820j;
            final Function1<AbstractC75743k0, Unit> function16 = this.f306817g;
            final InterfaceC53449i1<DateRangeInput> interfaceC53449i17 = this.f306819i;
            final InterfaceC53449i1<TravelerSelectorData> interfaceC53449i18 = this.f306821k;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: ui2.r1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C75753n1.b.m237415v(interfaceC53449i15, interfaceC53449i16, function16, interfaceC53449i17, interfaceC53449i18);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C75753n1.m237355W(bVar, offersInquiryDataProvider, dateRangeInputM237347O, function1, function12, function15, (Function0) objMo12199O4, this.f306818h, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: OffersInquiry.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.offersinquiry.OffersInquiryKt$OffersInquiryDialogContent$5$2$4$1$1", m123675f = "OffersInquiry.kt", m123676l = {393}, m123677m = "invokeSuspend")
    /* renamed from: ui2.n1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f306823d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f306824e;

        /* renamed from: f */
        public final /* synthetic */ String f306825f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2749h3 c2749h3, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f306824e = c2749h3;
            this.f306825f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f306824e, this.f306825f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f306823d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f306824e;
                String str = this.f306825f;
                this.f306823d = 1;
                if (C2749h3.m10859e(c2749h3, str, null, null, this, 6, null) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0109  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237333A(androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final md0.OffersInquiryFormInput r29, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r30, @org.jetbrains.annotations.NotNull final ui2.OffersInquiryDataProvider r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final java.lang.String r33, ah1.ChoreographyConfig r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, boolean r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui2.C75753n1.m237333A(androidx.compose.ui.Modifier, md0.ug2, ma.w0, ui2.l0, kotlin.jvm.functions.Function1, java.lang.String, ah1.d, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015e  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237334B(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p699wb.OffersContactHostQuery.Data> r17, @org.jetbrains.annotations.NotNull final ui2.OffersInquiryDataProvider r18, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r20, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, boolean r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui2.C75753n1.m237334B(androidx.compose.ui.Modifier, uz2.d, ui2.l0, ma.w0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014b  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237335C(androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final p699wb.OffersContactHostQuery.Data r29, @org.jetbrains.annotations.NotNull final ui2.OffersInquiryDataProvider r30, final md0.PropertySearchCriteriaInput r31, kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, boolean r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui2.C75753n1.m237335C(androidx.compose.ui.Modifier, wb.n0$b, ui2.l0, md0.w23, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final void m237336D(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, Function1<? super AbstractC75743k0, Unit> function1, InterfaceC53449i1<DateRangeInput> interfaceC53449i13, InterfaceC53449i1<TravelerSelectorData> interfaceC53449i14) {
        Boolean bool = Boolean.FALSE;
        interfaceC53449i1.setValue(bool);
        if (interfaceC53449i12.getValue().booleanValue()) {
            function1.invoke(new AbstractC75743k0.DatesChanged(m237347O(interfaceC53449i13)));
            interfaceC53449i12.setValue(bool);
        }
        TravelerSelectorData travelerSelectorDataM237339G = m237339G(interfaceC53449i14);
        if (travelerSelectorDataM237339G != null) {
            function1.invoke(new AbstractC75743k0.TravelersChanged(travelerSelectorDataM237339G.getAdults(), travelerSelectorDataM237339G.m262159b(), travelerSelectorDataM237339G.getPets()));
            m237340H(interfaceC53449i14, null);
        }
    }

    /* renamed from: E */
    public static final Unit m237337E(Modifier modifier, OffersInquiryFormInput offersInquiryFormInput, AbstractC46506w0 abstractC46506w0, OffersInquiryDataProvider offersInquiryDataProvider, Function1 function1, String str, ChoreographyConfig choreographyConfig, Function2 function2, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237333A(modifier, offersInquiryFormInput, abstractC46506w0, offersInquiryDataProvider, function1, str, choreographyConfig, function2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m237338F(Modifier modifier, AbstractC76863d abstractC76863d, OffersInquiryDataProvider offersInquiryDataProvider, AbstractC46506w0 abstractC46506w0, Function1 function1, Function2 function2, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237334B(modifier, abstractC76863d, offersInquiryDataProvider, abstractC46506w0, function1, function2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final TravelerSelectorData m237339G(InterfaceC53449i1<TravelerSelectorData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: H */
    public static final void m237340H(InterfaceC53449i1<TravelerSelectorData> interfaceC53449i1, TravelerSelectorData travelerSelectorData) {
        interfaceC53449i1.setValue(travelerSelectorData);
    }

    /* renamed from: I */
    public static final Unit m237341I(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C65483a.f262433a.m204831a(context, it);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m237342J(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C65483a.m204830c(C65483a.f262433a, context, it, false, false, false, false, false, 124, null);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m237343K(InterfaceC53449i1 interfaceC53449i1) {
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            interfaceC53449i1.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m237344L(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14) {
        m237336D(interfaceC53449i1, interfaceC53449i12, function1, interfaceC53449i13, interfaceC53449i14);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m237345M(Modifier modifier, OffersContactHostQuery.Data bVar, OffersInquiryDataProvider offersInquiryDataProvider, PropertySearchCriteriaInput propertySearchCriteriaInput, Function1 function1, Function2 function2, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237335C(modifier, bVar, offersInquiryDataProvider, propertySearchCriteriaInput, function1, function2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m237346N(AbstractC75743k0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final DateRangeInput m237347O(InterfaceC53449i1<DateRangeInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: P */
    public static final void m237348P(InterfaceC53449i1<DateRangeInput> interfaceC53449i1, DateRangeInput dateRangeInput) {
        interfaceC53449i1.setValue(dateRangeInput);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0150  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237349Q(@org.jetbrains.annotations.NotNull final p699wb.OffersContactHostQuery.Data r34, androidx.compose.p019ui.Modifier r35, boolean r36, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r37, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r38, kotlin.jvm.functions.Function0<kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui2.C75753n1.m237349Q(wb.n0$b, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: R */
    public static final Unit m237350R(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m237351S(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m237352T() {
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m237353U(InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, Function1 function1, Function1 function12, InterfaceC74589u interfaceC74589u, Function0 function0, OffersContactHostButton.Action action) {
        if (action != null) {
            if (action.getUiLinkAction() != null) {
                interfaceC77835d.publish(new C75768s1(EnumC75771t1.f306873d));
                C79496e.m250671b(action.getUiLinkAction(), interfaceC74590v, function1, function12, interfaceC74589u);
            } else if (action.getOffersInquiryFormDialogAction() != null) {
                function0.invoke();
            } else {
                C89027h.m279697d(interfaceC74589u, "ContactHost", "Logged-in status found as unIdentified", C41076s.m123584f(TuplesKt.m122991a("ContactHostError", "ContactHostErrorNotActionDefined")));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m237354V(OffersContactHostQuery.Data bVar, Modifier modifier, boolean z14, Function1 function1, Function1 function12, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237349Q(bVar, modifier, z14, function1, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010d  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237355W(final p699wb.OffersContactHostQuery.Data r32, final ui2.OffersInquiryDataProvider r33, final md0.DateRangeInput r34, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r35, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r37, kotlin.jvm.functions.Function0<kotlin.Unit> r38, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 1220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui2.C75753n1.m237355W(wb.n0$b, ui2.l0, md0.lc0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: X */
    public static final Unit m237356X(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m237357Y(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m237358Z(AbstractC75743k0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m237360a0() {
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m237362b0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final OffersInquiryNavigationData m237364c0(InterfaceC53449i1<OffersInquiryNavigationData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: d0 */
    public static final void m237366d0(InterfaceC53449i1<OffersInquiryNavigationData> interfaceC53449i1, OffersInquiryNavigationData offersInquiryNavigationData) {
        interfaceC53449i1.setValue(offersInquiryNavigationData);
    }

    /* renamed from: e0 */
    public static final Unit m237368e0(C33721b0 c33721b0, InterfaceC53449i1 interfaceC53449i1, OffersInquiryNavigationData inquiryNavData) {
        Intrinsics.checkNotNullParameter(inquiryNavData, "inquiryNavData");
        m237400u0(c33721b0, inquiryNavData);
        m237366d0(interfaceC53449i1, inquiryNavData);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m237370f0(Function1 function1, Function0 function0, TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC75743k0.PropertySaved(it));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m237372g0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m237374h0(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C84086k.m264625d(interfaceC84103o0, null, null, new c(c2749h3, message, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m237376i0(OffersContactHostQuery.Data bVar, OffersInquiryDataProvider offersInquiryDataProvider, DateRangeInput dateRangeInput, Function1 function1, Function1 function12, Function1 function13, Function0 function0, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237355W(bVar, offersInquiryDataProvider, dateRangeInput, function1, function12, function13, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final void m237378j0(final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1142675151);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1142675151, i15, -1, "com.eg.shareduicomponents.offersinquiry.OffersInquiryFormToolBar (OffersInquiry.kt:408)");
            }
            EnumC54975x enumC54975x = EnumC54975x.f217496e;
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            interfaceC3048aMo12172C.mo12271u(933637403);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ui2.c1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C75753n1.m237380k0(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, null, (Function0) objMo12199O, 14, null), new EGDSToolBarTitleItem(C71330i.m223057b(C9322R.string.message_the_host_header, interfaceC3048aMo12172C, 0), null, null, 6, null), null, 8, null), C3519q2.m15206a(Modifier.INSTANCE, "InquiryFormToolbar"), null, interfaceC3048aMo12172C, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ui2.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75753n1.m237382l0(function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k0 */
    public static final Unit m237380k0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m237382l0(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m237378j0(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final OffersContactHostButton m237396s0(OffersContactHostQuery.Data bVar) {
        OffersContactHostSection offersContactHostSectionM248866a;
        OffersContactHostSection.Cta cta;
        OffersContactHostQuery.OffersContactHost cVarM248864a = bVar.getOffersContactHost();
        if (cVarM248864a == null || (offersContactHostSectionM248866a = cVarM248864a.getOffersContactHostSection()) == null || (cta = offersContactHostSectionM248866a.getCta()) == null) {
            return null;
        }
        return cta.getOffersContactHostButton();
    }

    /* renamed from: t0 */
    public static final String m237398t0(OffersContactHostQuery.Data bVar) {
        OffersContactHostSection offersContactHostSectionM248866a;
        OffersContactHostQuery.OffersContactHost cVarM248864a = bVar.getOffersContactHost();
        if (cVarM248864a == null || (offersContactHostSectionM248866a = cVarM248864a.getOffersContactHostSection()) == null) {
            return null;
        }
        return offersContactHostSectionM248866a.getHeader();
    }

    /* renamed from: u0 */
    public static final void m237400u0(@NotNull C33721b0 navController, @NotNull OffersInquiryNavigationData navData) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(navData, "navData");
        final String route = navData.getRoute();
        if (route != null) {
            navController.m100279a0(route, new Function1() { // from class: ui2.e1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C75753n1.m237402v0(route, (C33727e0) obj);
                }
            });
        }
    }

    /* renamed from: v0 */
    public static final Unit m237402v0(String str, C33727e0 navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        C33727e0.m100081e(navigate, str, null, 2, null);
        return Unit.f159932a;
    }
}

package ui2;

import aj2.OffersInquiryNavigationData;
import android.content.Context;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.p063eg.shareduicomponents.inquiry.C9322R;
import du3.C23268a;
import gb3.C29275d;
import java.util.Iterator;
import java.util.List;
import kb2.TripsViewData;
import kotlin.C33721b0;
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
import md3.AbstractC52077e;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p699wb.ContactHostButtonQuery;
import p825zx.ShoppingNavigateToOverlay;
import p825zx.ShoppingNavigateToURI;
import p825zx.ShoppingProductJoinListContainer;
import ri2.C65483a;
import s72.C68042r;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import ui2.AbstractC75743k0;
import ui2.C75740j0;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import wi2.C79496e;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xi2.TravelerSelectorData;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zz2.C89027h;

/* compiled from: ContactHostCTAButton.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001az\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001aa\u0010\u0019\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\n2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a]\u0010 \u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000f0\n2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000f0\n2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0010H\u0001¢\u0006\u0004\b \u0010!\u001a\u0095\u0001\u0010%\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\"2\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000f0\n2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000f0\n2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\n2\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b%\u0010&\u001a1\u0010*\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0010H\u0001¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u001cH\u0003¢\u0006\u0004\b-\u0010.\u001a\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020'H\u0002¢\u0006\u0004\b1\u00102\u001a\u001d\u00104\u001a\u00020\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0010H\u0003¢\u0006\u0004\b4\u00105\u001aC\u00109\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0012082\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b9\u0010:\u001a\u0015\u0010;\u001a\u0004\u0018\u00010\u001c*\u00020\u0003H\u0002¢\u0006\u0004\b;\u0010<\u001a\u0015\u0010=\u001a\u0004\u0018\u00010'*\u00020\u0003H\u0002¢\u0006\u0004\b=\u0010>\u001a\u0015\u0010@\u001a\u0004\u0018\u00010?*\u00020\u0003H\u0002¢\u0006\u0004\b@\u0010A¨\u0006D²\u0006\u0010\u0010#\u001a\u0004\u0018\u00010\"8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00107\u001a\u0004\u0018\u0001068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010C\u001a\u00020B8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lwb/l$e;", "result", "Lui2/l0;", "inquiryDataProvider", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lkotlin/Function1;", "Lui2/k0;", "Lkotlin/ParameterName;", "name", "action", "", "Lkotlin/Function0;", "travelerQAComponent", "Lmd0/ug2;", "inquiryFormInput", "E", "(Landroidx/compose/ui/Modifier;Luz2/d;Lui2/l0;Lma/w0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lmd0/ug2;Landroidx/compose/runtime/a;II)V", "data", "searchCriteriaInput", "inquiryAction", "F", "(Landroidx/compose/ui/Modifier;Lwb/l$e;Lui2/l0;Lmd0/w23;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lmd0/ug2;Landroidx/compose/runtime/a;II)V", "queryResult", "", "launchExternalUrl", "launchInternalUrl", "openInquiryForm", "i0", "(Lwb/l$e;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lmd0/lc0;", "dateRangeInput", "closeDialog", "S", "(Lui2/l0;Lmd0/lc0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lmd0/ug2;Lmd0/w23;Landroidx/compose/runtime/a;II)V", "Lwb/l$b;", "contactHostButton", "onButtonClick", "B", "(Lwb/l$b;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "header", "o0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "button", "Lxb3/a;", "y0", "(Lwb/l$b;)Lxb3/a;", "onCloseClick", "f0", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lxi2/l;", "newTravelerSelectorData", "Lkotlin/Pair;", "z0", "(Lmd0/ug2;Lmd0/w23;Lmd0/lc0;Lxi2/l;)Lkotlin/Pair;", "x0", "(Lwb/l$e;)Ljava/lang/String;", "w0", "(Lwb/l$e;)Lwb/l$b;", "Lzx/k0;", "A0", "(Lwb/l$e;)Lzx/k0;", "Laj2/q1;", "navigationData", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ui2.j0 */
/* loaded from: classes2.dex */
public final class C75740j0 {

    /* compiled from: ContactHostCTAButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ui2.j0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OffersInquiryDataProvider f306753d;

        /* renamed from: e */
        public final /* synthetic */ Context f306754e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC75743k0, Unit> f306755f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f306756g;

        /* renamed from: h */
        public final /* synthetic */ OffersInquiryFormInput f306757h;

        /* renamed from: i */
        public final /* synthetic */ PropertySearchCriteriaInput f306758i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<DateRangeInput> f306759j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f306760k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<TravelerSelectorData> f306761l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f306762m;

        /* JADX WARN: Multi-variable type inference failed */
        public a(OffersInquiryDataProvider offersInquiryDataProvider, Context context, Function1<? super AbstractC75743k0, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, OffersInquiryFormInput offersInquiryFormInput, PropertySearchCriteriaInput propertySearchCriteriaInput, InterfaceC53449i1<DateRangeInput> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<TravelerSelectorData> interfaceC53449i13, InterfaceC53449i1<Boolean> interfaceC53449i14) {
            this.f306753d = offersInquiryDataProvider;
            this.f306754e = context;
            this.f306755f = function1;
            this.f306756g = function2;
            this.f306757h = offersInquiryFormInput;
            this.f306758i = propertySearchCriteriaInput;
            this.f306759j = interfaceC53449i1;
            this.f306760k = interfaceC53449i12;
            this.f306761l = interfaceC53449i13;
            this.f306762m = interfaceC53449i14;
        }

        /* renamed from: m */
        public static final Unit m237316m(Context context, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C65483a.f262433a.m204831a(context, it);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m237317n(Context context, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C65483a.m204830c(C65483a.f262433a, context, it, false, false, false, false, false, 124, null);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m237318r(InterfaceC53449i1 interfaceC53449i1, Function1 function1, OffersInquiryDataProvider offersInquiryDataProvider, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, AbstractC75743k0 action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action instanceof AbstractC75743k0.DatesChanged) {
                C75740j0.m237251R(interfaceC53449i12, ((AbstractC75743k0.DatesChanged) action).getInput());
                interfaceC53449i1.setValue(Boolean.TRUE);
            } else if (action instanceof AbstractC75743k0.TravelersChanged) {
                AbstractC75743k0.TravelersChanged travelersChanged = (AbstractC75743k0.TravelersChanged) action;
                C75740j0.m237243J(interfaceC53449i13, new TravelerSelectorData(travelersChanged.getAdults(), travelersChanged.m237327b(), travelersChanged.getTravelingWithPets()));
            } else if (action instanceof AbstractC75743k0.PropertySaved) {
                function1.invoke(new AbstractC75743k0.PropertySaved(((AbstractC75743k0.PropertySaved) action).getTripsViewData()));
            } else {
                if (!(action instanceof AbstractC75743k0.ReserveRequested)) {
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC75743k0.ReserveRequested reserveRequested = (AbstractC75743k0.ReserveRequested) action;
                AbstractC75743k0.ReserveRequested reserveRequested2 = new AbstractC75743k0.ReserveRequested(offersInquiryDataProvider.getPropertyID(), reserveRequested.getPrepareCheckout(), C75740j0.m237250Q(interfaceC53449i12), reserveRequested.getData());
                reserveRequested2.m237325c(C75740j0.m237242I(interfaceC53449i13));
                function1.invoke(reserveRequested2);
            }
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m237319v(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14) {
            C75740j0.m237240G(interfaceC53449i1, interfaceC53449i12, function1, interfaceC53449i13, interfaceC53449i14);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m237320k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m237320k(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(489339445, i14, -1, "com.eg.shareduicomponents.offersinquiry.ContactHostCTAButton.<anonymous> (ContactHostCTAButton.kt:192)");
            }
            OffersInquiryDataProvider offersInquiryDataProvider = this.f306753d;
            DateRangeInput dateRangeInputM237250Q = C75740j0.m237250Q(this.f306759j);
            interfaceC3048a.mo12271u(930401435);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f306754e);
            final Context context = this.f306754e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ui2.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C75740j0.a.m237316m(context, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(930406107);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f306754e);
            final Context context2 = this.f306754e;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ui2.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C75740j0.a.m237317n(context2, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(930412091);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f306755f) | interfaceC3048a.mo12268t(this.f306753d);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f306760k;
            final Function1<AbstractC75743k0, Unit> function13 = this.f306755f;
            final OffersInquiryDataProvider offersInquiryDataProvider2 = this.f306753d;
            final InterfaceC53449i1<DateRangeInput> interfaceC53449i12 = this.f306759j;
            final InterfaceC53449i1<TravelerSelectorData> interfaceC53449i13 = this.f306761l;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function14 = new Function1() { // from class: ui2.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C75740j0.a.m237318r(interfaceC53449i1, function13, offersInquiryDataProvider2, interfaceC53449i12, interfaceC53449i13, (AbstractC75743k0) obj);
                    }
                };
                interfaceC3048a.mo12187I(function14);
                objMo12199O3 = function14;
            }
            Function1 function15 = (Function1) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(930461128);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f306755f);
            final InterfaceC53449i1<Boolean> interfaceC53449i14 = this.f306762m;
            final InterfaceC53449i1<Boolean> interfaceC53449i15 = this.f306760k;
            final Function1<AbstractC75743k0, Unit> function16 = this.f306755f;
            final InterfaceC53449i1<DateRangeInput> interfaceC53449i16 = this.f306759j;
            final InterfaceC53449i1<TravelerSelectorData> interfaceC53449i17 = this.f306761l;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: ui2.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C75740j0.a.m237319v(interfaceC53449i14, interfaceC53449i15, function16, interfaceC53449i16, interfaceC53449i17);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O4 = function0;
            }
            interfaceC3048a.mo12262r();
            C75740j0.m237252S(offersInquiryDataProvider, dateRangeInputM237250Q, function1, function12, function15, (Function0) objMo12199O4, this.f306756g, this.f306757h, this.f306758i, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ContactHostCTAButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.offersinquiry.ContactHostCTAButtonKt$InquiryDialogContent$5$2$4$1$1", m123675f = "ContactHostCTAButton.kt", m123676l = {375}, m123677m = "invokeSuspend")
    /* renamed from: ui2.j0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f306763d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f306764e;

        /* renamed from: f */
        public final /* synthetic */ String f306765f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2749h3 c2749h3, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f306764e = c2749h3;
            this.f306765f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f306764e, this.f306765f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f306763d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f306764e;
                String str = this.f306765f;
                this.f306763d = 1;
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A0 */
    public static final ShoppingProductJoinListContainer m237234A0(ContactHostButtonQuery.Data data) {
        ContactHostButtonQuery.ShoppingJoinListContainer shoppingJoinListContainer;
        ContactHostButtonQuery.ContactHostCTA contactHostCTA = data.getContactHostCTA();
        if (contactHostCTA == null || (shoppingJoinListContainer = contactHostCTA.getShoppingJoinListContainer()) == null) {
            return null;
        }
        return shoppingJoinListContainer.getShoppingProductJoinListContainer();
    }

    /* renamed from: B */
    public static final void m237235B(final ContactHostButtonQuery.Button button, Modifier modifier, @NotNull final Function0<Unit> onButtonClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1001663665);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(button) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onButtonClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1001663665, i16, -1, "com.eg.shareduicomponents.offersinquiry.ContactHostButton (ContactHostCTAButton.kt:394)");
            }
            if (button != null) {
                interfaceC3048aMo12172C.mo12271u(359147899);
                EGDSButtonAttributes eGDSButtonAttributesM237309y0 = m237309y0(button);
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "ContactHostButton");
                interfaceC3048aMo12172C.mo12271u(-1614655875);
                boolean z14 = (i16 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ui2.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C75740j0.m237236C(onButtonClick);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributesM237309y0, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ui2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75740j0.m237237D(button, modifier2, onButtonClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m237236C(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m237237D(ContactHostButtonQuery.Button button, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237235B(button, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0190  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237238E(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p699wb.ContactHostButtonQuery.Data> r17, @org.jetbrains.annotations.NotNull final ui2.OffersInquiryDataProvider r18, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r20, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, @org.jetbrains.annotations.NotNull final md0.OffersInquiryFormInput r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui2.C75740j0.m237238E(androidx.compose.ui.Modifier, uz2.d, ui2.l0, ma.w0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, md0.ug2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0144  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237239F(androidx.compose.p019ui.Modifier r26, @org.jetbrains.annotations.NotNull final p699wb.ContactHostButtonQuery.Data r27, @org.jetbrains.annotations.NotNull final ui2.OffersInquiryDataProvider r28, final md0.PropertySearchCriteriaInput r29, kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r30, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final md0.OffersInquiryFormInput r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui2.C75740j0.m237239F(androidx.compose.ui.Modifier, wb.l$e, ui2.l0, md0.w23, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, md0.ug2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final void m237240G(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, Function1<? super AbstractC75743k0, Unit> function1, InterfaceC53449i1<DateRangeInput> interfaceC53449i13, InterfaceC53449i1<TravelerSelectorData> interfaceC53449i14) {
        Boolean bool = Boolean.FALSE;
        interfaceC53449i1.setValue(bool);
        if (interfaceC53449i12.getValue().booleanValue()) {
            function1.invoke(new AbstractC75743k0.DatesChanged(m237250Q(interfaceC53449i13)));
            interfaceC53449i12.setValue(bool);
        }
        TravelerSelectorData travelerSelectorDataM237242I = m237242I(interfaceC53449i14);
        if (travelerSelectorDataM237242I != null) {
            function1.invoke(new AbstractC75743k0.TravelersChanged(travelerSelectorDataM237242I.getAdults(), travelerSelectorDataM237242I.m262159b(), travelerSelectorDataM237242I.getPets()));
            m237243J(interfaceC53449i14, null);
        }
    }

    /* renamed from: H */
    public static final Unit m237241H(Modifier modifier, AbstractC76863d abstractC76863d, OffersInquiryDataProvider offersInquiryDataProvider, AbstractC46506w0 abstractC46506w0, Function1 function1, Function2 function2, OffersInquiryFormInput offersInquiryFormInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237238E(modifier, abstractC76863d, offersInquiryDataProvider, abstractC46506w0, function1, function2, offersInquiryFormInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final TravelerSelectorData m237242I(InterfaceC53449i1<TravelerSelectorData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: J */
    public static final void m237243J(InterfaceC53449i1<TravelerSelectorData> interfaceC53449i1, TravelerSelectorData travelerSelectorData) {
        interfaceC53449i1.setValue(travelerSelectorData);
    }

    /* renamed from: K */
    public static final Unit m237244K(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C65483a.f262433a.m204831a(context, it);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m237245L(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C65483a.m204830c(C65483a.f262433a, context, it, false, false, false, false, false, 124, null);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m237246M(InterfaceC53449i1 interfaceC53449i1) {
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            interfaceC53449i1.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m237247N(AbstractC75743k0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m237248O(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14) {
        m237240G(interfaceC53449i1, interfaceC53449i12, function1, interfaceC53449i13, interfaceC53449i14);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m237249P(Modifier modifier, ContactHostButtonQuery.Data data, OffersInquiryDataProvider offersInquiryDataProvider, PropertySearchCriteriaInput propertySearchCriteriaInput, Function1 function1, Function2 function2, OffersInquiryFormInput offersInquiryFormInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237239F(modifier, data, offersInquiryDataProvider, propertySearchCriteriaInput, function1, function2, offersInquiryFormInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final DateRangeInput m237250Q(InterfaceC53449i1<DateRangeInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: R */
    public static final void m237251R(InterfaceC53449i1<DateRangeInput> interfaceC53449i1, DateRangeInput dateRangeInput) {
        interfaceC53449i1.setValue(dateRangeInput);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fc  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237252S(final ui2.OffersInquiryDataProvider r32, final md0.DateRangeInput r33, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r34, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r35, kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r38, final md0.OffersInquiryFormInput r39, final md0.PropertySearchCriteriaInput r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 1239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui2.C75740j0.m237252S(ui2.l0, md0.lc0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, md0.ug2, md0.w23, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: T */
    public static final Unit m237253T(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m237254U(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m237255V(AbstractC75743k0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m237256W() {
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m237257X(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final OffersInquiryNavigationData m237258Y(InterfaceC53449i1<OffersInquiryNavigationData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: Z */
    public static final void m237259Z(InterfaceC53449i1<OffersInquiryNavigationData> interfaceC53449i1, OffersInquiryNavigationData offersInquiryNavigationData) {
        interfaceC53449i1.setValue(offersInquiryNavigationData);
    }

    /* renamed from: a0 */
    public static final Unit m237261a0(C33721b0 c33721b0, InterfaceC53449i1 interfaceC53449i1, OffersInquiryNavigationData inquiryNavData) {
        Intrinsics.checkNotNullParameter(inquiryNavData, "inquiryNavData");
        C75753n1.m237400u0(c33721b0, inquiryNavData);
        m237259Z(interfaceC53449i1, inquiryNavData);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m237263b0(Function1 function1, Function0 function0, TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC75743k0.PropertySaved(it));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m237265c0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m237267d0(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C84086k.m264625d(interfaceC84103o0, null, null, new b(c2749h3, message, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m237269e0(OffersInquiryDataProvider offersInquiryDataProvider, DateRangeInput dateRangeInput, Function1 function1, Function1 function12, Function1 function13, Function0 function0, Function2 function2, OffersInquiryFormInput offersInquiryFormInput, PropertySearchCriteriaInput propertySearchCriteriaInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237252S(offersInquiryDataProvider, dateRangeInput, function1, function12, function13, function0, function2, offersInquiryFormInput, propertySearchCriteriaInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m237271f0(final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(904707196);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(904707196, i15, -1, "com.eg.shareduicomponents.offersinquiry.InquiryFormToolBar (ContactHostCTAButton.kt:436)");
            }
            EnumC54975x enumC54975x = EnumC54975x.f217496e;
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            interfaceC3048aMo12172C.mo12271u(1406136996);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ui2.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C75740j0.m237273g0(function0);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ui2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75740j0.m237275h0(function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m237273g0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m237275h0(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m237271f0(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b5  */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237277i0(@org.jetbrains.annotations.NotNull final p699wb.ContactHostButtonQuery.Data r19, androidx.compose.p019ui.Modifier r20, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r21, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui2.C75740j0.m237277i0(wb.l$e, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j0 */
    public static final Unit m237279j0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m237281k0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m237283l0() {
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m237285m0(ShoppingProductJoinListContainer shoppingProductJoinListContainer, InterfaceC74589u interfaceC74589u, String str, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, Function1 function1, Function1 function12, ContactHostButtonQuery.Data data, Function0 function0) {
        List<ShoppingProductJoinListContainer.Action> listM279274a;
        List<ShoppingProductJoinListContainer.Overlay> listM279275b;
        if (shoppingProductJoinListContainer != null && (listM279274a = shoppingProductJoinListContainer.m279274a()) != null) {
            for (ShoppingProductJoinListContainer.Action action : listM279274a) {
                ShoppingProductJoinListContainer.OnShoppingNavigateToURI onShoppingNavigateToURI = action.getOnShoppingNavigateToURI();
                Object obj = null;
                ShoppingNavigateToURI shoppingNavigateToURI = onShoppingNavigateToURI != null ? onShoppingNavigateToURI.getShoppingNavigateToURI() : null;
                ShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay = action.getOnShoppingNavigateToOverlay();
                ShoppingNavigateToOverlay shoppingNavigateToOverlay = onShoppingNavigateToOverlay != null ? onShoppingNavigateToOverlay.getShoppingNavigateToOverlay() : null;
                if (shoppingNavigateToURI != null && Intrinsics.m123810e(shoppingNavigateToURI.getActionId(), str)) {
                    interfaceC77835d.publish(new C75768s1(EnumC75771t1.f306873d));
                    C79496e.m250672c(action, interfaceC74590v, function1, function12, interfaceC74589u);
                    return Unit.f159932a;
                }
                if (shoppingNavigateToOverlay != null && Intrinsics.m123810e(shoppingNavigateToOverlay.getActionId(), str)) {
                    C68042r.m213549l(interfaceC74590v, shoppingNavigateToOverlay.getAnalytics().getClientSideAnalytics());
                    ShoppingProductJoinListContainer shoppingProductJoinListContainerM237234A0 = m237234A0(data);
                    if (shoppingProductJoinListContainerM237234A0 != null && (listM279275b = shoppingProductJoinListContainerM237234A0.m279275b()) != null) {
                        Iterator<T> it = listM279275b.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.m123810e(((ShoppingProductJoinListContainer.Overlay) next).getShoppingOverlayContainer().getOverlayId(), shoppingNavigateToOverlay.getOverlayId())) {
                                obj = next;
                                break;
                            }
                        }
                        obj = (ShoppingProductJoinListContainer.Overlay) obj;
                    }
                    if (obj != null) {
                        function0.invoke();
                        return Unit.f159932a;
                    }
                }
            }
        }
        C89027h.m279697d(interfaceC74589u, "ContactHost", "Logged-in status found as unIdentified", C41076s.m123584f(TuplesKt.m122991a("ContactHostError", "ContactHostErrorNotActionDefined")));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m237287n0(ContactHostButtonQuery.Data data, Modifier modifier, Function1 function1, Function1 function12, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237277i0(data, modifier, function1, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final void m237289o0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1326072526);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1326072526, i15, -1, "com.eg.shareduicomponents.offersinquiry.InquirySectionHeader (ContactHostCTAButton.kt:410)");
            }
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null);
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "ContactHostHeading"), eGDSTypographyAttributes, gVar, interfaceC3048a2, (AbstractC52077e.g.f208222k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ui2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75740j0.m237291p0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p0 */
    public static final Unit m237291p0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m237289o0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final ContactHostButtonQuery.Button m237305w0(ContactHostButtonQuery.Data data) {
        ContactHostButtonQuery.ContactHostCTA contactHostCTA = data.getContactHostCTA();
        if (contactHostCTA != null) {
            return contactHostCTA.getButton();
        }
        return null;
    }

    /* renamed from: x0 */
    public static final String m237307x0(ContactHostButtonQuery.Data data) {
        ContactHostButtonQuery.ContactHostCTA contactHostCTA = data.getContactHostCTA();
        if (contactHostCTA != null) {
            return contactHostCTA.getHeader();
        }
        return null;
    }

    /* renamed from: y0 */
    public static final EGDSButtonAttributes m237309y0(ContactHostButtonQuery.Button button) {
        return new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340254h), null, button.getPrimary(), false, true, false, null, 106, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<md0.PropertySearchCriteriaInput, md0.OffersInquiryFormInput> m237311z0(md0.OffersInquiryFormInput r8, md0.PropertySearchCriteriaInput r9, md0.DateRangeInput r10, xi2.TravelerSelectorData r11) {
        /*
            r0 = 0
            if (r9 == 0) goto L81
            md0.lw2 r1 = r9.getPrimary()
            if (r1 == 0) goto L81
            ma.w0$b r2 = ma.AbstractC46506w0.INSTANCE
            if (r10 == 0) goto L1b
            md0.k03 r3 = new md0.k03
            md0.fc0 r4 = r10.getStart()
            md0.fc0 r10 = r10.getEnd()
            r3.<init>(r4, r10)
            goto L1c
        L1b:
            r3 = r0
        L1c:
            ma.w0 r10 = r2.m146519c(r3)
            if (r11 == 0) goto L69
            int r3 = r11.getAdults()
            java.util.List r4 = r11.m262159b()
            if (r4 == 0) goto L56
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.C41064g.m123540y(r4, r6)
            r5.<init>(r6)
            java.util.Iterator r4 = r4.iterator()
        L3d:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L57
            java.lang.Object r6 = r4.next()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            md0.p00 r7 = new md0.p00
            r7.<init>(r6)
            r5.add(r7)
            goto L3d
        L56:
            r5 = r0
        L57:
            ma.w0 r2 = r2.m146519c(r5)
            md0.y63 r4 = new md0.y63
            r4.<init>(r3, r2)
            java.util.List r2 = kotlin.collections.C41062e.m123518e(r4)
            if (r2 != 0) goto L67
            goto L69
        L67:
            r5 = r2
            goto L72
        L69:
            md0.lw2 r2 = r9.getPrimary()
            java.util.List r2 = r2.m153518f()
            goto L67
        L72:
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r2 = r10
            md0.lw2 r10 = md0.PrimaryPropertyCriteriaInput.m153513b(r1, r2, r3, r4, r5, r6, r7)
            r1 = 2
            md0.w23 r9 = md0.PropertySearchCriteriaInput.m161534b(r9, r10, r0, r1, r0)
            goto L82
        L81:
            r9 = r0
        L82:
            ma.w0$b r10 = ma.AbstractC46506w0.INSTANCE
            if (r9 == 0) goto L8a
            md0.lw2 r0 = r9.getPrimary()
        L8a:
            ma.w0$c r0 = r10.m146518b(r0)
            if (r11 == 0) goto L9f
            boolean r11 = r11.getPets()
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            ma.w0$c r10 = r10.m146518b(r11)
            if (r10 == 0) goto L9f
            goto La3
        L9f:
            ma.w0 r10 = r8.m159147a()
        La3:
            md0.ug2 r8 = new md0.ug2
            r8.<init>(r10, r0)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r9, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ui2.C75740j0.m237311z0(md0.ug2, md0.w23, md0.lc0, xi2.l):kotlin.Pair");
    }
}

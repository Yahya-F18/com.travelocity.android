package aj2;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ChildInput;
import md0.ContextInput;
import md0.DateInput;
import md0.DestinationInput;
import md0.InquiryRequestInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.RoomInput;
import org.jetbrains.annotations.NotNull;
import p699wb.SubmitInquiryMutation;
import p760y0.SnapshotStateMap;
import re.InquiryResponse;
import re.OffersInquiryFormInputValidation;
import sb3.Option;
import tz2.InterfaceC74589u;
import ui2.OffersInquiryDataProvider;
import uz2.AbstractC76863d;
import uz2.EGError;
import vi2.AbstractC77828a;
import xi2.AbstractC83026e;
import xi2.AbstractC83030i;
import xi2.C83022a;
import xi2.C83023b;
import xi2.C83024c;
import xi2.C83027f;
import xi2.C83028g;
import xi2.C83032k;
import xi2.TravelerSelectorData;
import zz2.C89027h;

/* compiled from: OffersInquiryFormViewModel.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u001bJ\u000f\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010!J\u0019\u0010&\u001a\u0004\u0018\u00010\u00162\u0006\u0010%\u001a\u00020\u0016H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0013H\u0002¢\u0006\u0004\b(\u0010!J\u0011\u0010)\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b)\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010%\u001a\u00020\u0016H\u0002¢\u0006\u0004\b/\u00100J\u0013\u00102\u001a\u00020.*\u000201H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00162\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u0004\u0018\u0001052\u0006\u00104\u001a\u00020\u0016H\u0016¢\u0006\u0004\b9\u0010:J%\u0010<\u001a\u00020\u0005\"\u0004\b\u0000\u0010;2\u0006\u00104\u001a\u00020\u00162\u0006\u00106\u001a\u00028\u0000H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0016H\u0016¢\u0006\u0004\b>\u0010\u0019J\u0017\u0010A\u001a\u00020\u00052\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0005H\u0016¢\u0006\u0004\bF\u0010\u001bJ[\u0010O\u001a\u00020\u00052\u0006\u0010H\u001a\u00020G2\u0014\b\u0002\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00050\u00032\u001c\b\u0002\u0010L\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020K\u0018\u00010J\u0012\u0004\u0012\u00020\u00050\u00032\u000e\b\u0002\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050MH\u0001¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020GH\u0017¢\u0006\u0004\bQ\u0010RR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R \u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u0002050]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010c\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006d"}, m122960d2 = {"Laj2/p1;", "Landroidx/lifecycle/d1;", "Laj2/s1;", "Lkotlin/Function1;", "Laj2/q1;", "", "navHandler", "Lmd0/u40;", "contextInput", "La03/j;", "sharedUIMutationsViewModel", "Lui2/l0;", "inquiryDataProvider", "Ltz2/u;", "telemetry", "<init>", "(Lkotlin/jvm/functions/Function1;Lmd0/u40;La03/j;Lui2/l0;Ltz2/u;)V", "Lre/tx;", "inquiryResponse", "", "B3", "(Lre/tx;)Z", "", "errorMessage", "C3", "(Ljava/lang/String;)V", "D3", "()V", "Lwb/i1$b;", ReqResponseLog.KEY_RESPONSE, "A3", "(Lwb/i1$b;)V", "t3", "()Z", "K3", "s3", "u3", Element.JSON_PROPERTY_KEY, "z3", "(Ljava/lang/String;)Ljava/lang/String;", "v3", "x3", "()Ljava/lang/String;", "Lxi2/l;", "y3", "()Lxi2/l;", "Lmd0/fc0;", "w3", "(Ljava/lang/String;)Lmd0/fc0;", "Ljava/time/LocalDate;", "J3", "(Ljava/time/LocalDate;)Lmd0/fc0;", "id", "Lxi2/e;", "model", "B2", "(Ljava/lang/String;Lxi2/e;)V", "t1", "(Ljava/lang/String;)Lxi2/e;", "T", "l1", "(Ljava/lang/String;Ljava/lang/Object;)V", "e0", "Lxi2/i;", "newState", "O1", "(Lxi2/i;)V", "Lxi2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lxi2/g;", "G2", "Lmd0/zo1;", "inquiryRequestInput", "onSuccess", "", "Luz2/b;", "onError", "Lkotlin/Function0;", "onLoading", "E3", "(Lmd0/zo1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "G", "()Lmd0/zo1;", "d", "Lkotlin/jvm/functions/Function1;", "e", "Lmd0/u40;", PhoneLaunchActivity.TAG, "La03/j;", "g", "Lui2/l0;", "h", "Ltz2/u;", "Ly0/x;", "i", "Ly0/x;", "fieldsState", "j", "Lxi2/g;", "pageState", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aj2.p1 */
/* loaded from: classes2.dex */
public final class C1102p1 extends AbstractC4086d1 implements InterfaceC1111s1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<OffersInquiryNavigationData, Unit> navHandler;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationsViewModel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final OffersInquiryDataProvider inquiryDataProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetry;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateMap<String, AbstractC83026e> fieldsState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C83028g pageState;

    /* JADX WARN: Multi-variable type inference failed */
    public C1102p1(@NotNull Function1<? super OffersInquiryNavigationData, Unit> navHandler, @NotNull ContextInput contextInput, @NotNull C0083j sharedUIMutationsViewModel, @NotNull OffersInquiryDataProvider inquiryDataProvider, @NotNull InterfaceC74589u telemetry) {
        Intrinsics.checkNotNullParameter(navHandler, "navHandler");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(sharedUIMutationsViewModel, "sharedUIMutationsViewModel");
        Intrinsics.checkNotNullParameter(inquiryDataProvider, "inquiryDataProvider");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.navHandler = navHandler;
        this.contextInput = contextInput;
        this.sharedUIMutationsViewModel = sharedUIMutationsViewModel;
        this.inquiryDataProvider = inquiryDataProvider;
        this.telemetry = telemetry;
        this.fieldsState = C53493s2.m167621h();
        this.pageState = new C83028g(AbstractC83030i.a.f342649a);
    }

    /* renamed from: F3 */
    public static final Unit m3548F3(C1102p1 c1102p1, SubmitInquiryMutation.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c1102p1.mo3566O1(AbstractC83030i.a.f342649a);
        if (c1102p1.m3558B3(it.getSubmitInquiry().getInquiryResponse())) {
            c1102p1.m3560D3();
            c1102p1.m3556A3(it);
        } else {
            c1102p1.m3559C3("SubmitInquiryMutationErrorWihSuccessResponse");
            c1102p1.mo3566O1(new AbstractC83030i.Error(null, 1, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: G3 */
    public static final Unit m3549G3(C1102p1 c1102p1, List list) {
        c1102p1.m3559C3(String.valueOf(list));
        c1102p1.mo3566O1(new AbstractC83030i.Error(null, 1, null));
        return Unit.f159932a;
    }

    /* renamed from: H3 */
    public static final Unit m3550H3(C1102p1 c1102p1) {
        c1102p1.mo3566O1(AbstractC83030i.c.f342651a);
        return Unit.f159932a;
    }

    /* renamed from: I3 */
    public static final Unit m3551I3(Function1 function1, Function0 function0, Function1 function12, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Success) {
            function1.invoke(((AbstractC76863d.Success) it).mo240752a());
        } else if (it instanceof AbstractC76863d.Loading) {
            function0.invoke();
        } else {
            if (!(it instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            function12.invoke(((AbstractC76863d.Error) it).m240754c());
        }
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public final void m3556A3(SubmitInquiryMutation.Data response) {
        this.navHandler.invoke(new OffersInquiryNavigationData(EnumC1108r1.f5777e.m3621b(), response, null, 4, null));
    }

    @Override // aj2.InterfaceC1111s1
    /* renamed from: B2 */
    public void mo3557B2(@NotNull String id4, @NotNull AbstractC83026e model) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(model, "model");
        this.fieldsState.putIfAbsent(id4, model);
    }

    /* renamed from: B3 */
    public final boolean m3558B3(InquiryResponse inquiryResponse) {
        if (inquiryResponse.m203127b() == null || !(!r1.isEmpty())) {
            return false;
        }
        return (inquiryResponse.getTitle() == null && inquiryResponse.getHeaderInfo() == null) ? false : true;
    }

    /* renamed from: C3 */
    public final void m3559C3(String errorMessage) {
        C89027h.m279697d(this.telemetry, "ContactHost", errorMessage, C41076s.m123584f(TuplesKt.m122991a("ContactHostOperation", "SubmitInquiryMutationError")));
    }

    /* renamed from: D3 */
    public final void m3560D3() {
        C89027h.m279703j(this.telemetry, "ContactHost", C41076s.m123584f(TuplesKt.m122991a("ContactHostOperation", "SubmitInquiryMutationSuccess")));
    }

    /* renamed from: E3 */
    public final void m3561E3(@NotNull InquiryRequestInput inquiryRequestInput, @NotNull final Function1<? super SubmitInquiryMutation.Data, Unit> onSuccess, @NotNull final Function1<? super List<EGError>, Unit> onError, @NotNull final Function0<Unit> onLoading) {
        Intrinsics.checkNotNullParameter(inquiryRequestInput, "inquiryRequestInput");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onLoading, "onLoading");
        C0083j.m233s3(this.sharedUIMutationsViewModel, new SubmitInquiryMutation(this.contextInput, AbstractC46506w0.INSTANCE.m146518b(inquiryRequestInput)), null, new Function1() { // from class: aj2.o1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C1102p1.m3551I3(onSuccess, onLoading, onError, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @Override // aj2.InterfaceC1111s1
    @NotNull
    /* renamed from: G */
    public InquiryRequestInput mo3562G() {
        ArrayList arrayList;
        List<Integer> listM262159b;
        TravelerSelectorData travelerSelectorDataM3577y3 = m3577y3();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        PropertyDateRangeInput propertyDateRangeInput = null;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(travelerSelectorDataM3577y3 != null ? Boolean.valueOf(travelerSelectorDataM3577y3.getPets()) : null);
        int adults = travelerSelectorDataM3577y3 != null ? travelerSelectorDataM3577y3.getAdults() : 2;
        if (travelerSelectorDataM3577y3 == null || (listM262159b = travelerSelectorDataM3577y3.m262159b()) == null) {
            arrayList = null;
        } else {
            List<Integer> list = listM262159b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new ChildInput(((Number) it.next()).intValue()));
            }
        }
        ArrayList arrayListM123521h = C41063f.m123521h(new RoomInput(adults, companion.m146518b(arrayList)));
        DateInput dateInputM3575w3 = m3575w3("checkInDate");
        DateInput dateInputM3575w32 = m3575w3("checkOutDate");
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        if (dateInputM3575w3 != null && dateInputM3575w32 != null) {
            propertyDateRangeInput = new PropertyDateRangeInput(dateInputM3575w3, dateInputM3575w32);
        }
        AbstractC46506w0.Present presentM146518b2 = companion2.m146518b(propertyDateRangeInput);
        DestinationInput destinationInput = new DestinationInput(null, null, null, null, companion2.m146518b(C41063f.m123521h(this.inquiryDataProvider.getPropertyID())), companion2.m146518b(this.inquiryDataProvider.getRegionId()), null, 79, null);
        AbstractC46506w0 abstractC46506w0M146519c = companion2.m146519c(m3576x3());
        AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(m3578z3("inquirerPhoneNumber"));
        String strM3578z3 = m3578z3(GrowthMobileProviderImpl.MESSAGE);
        if (strM3578z3 == null) {
            strM3578z3 = "";
        }
        return new InquiryRequestInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, strM3578z3, companion2.m146519c(Boolean.valueOf(m3574v3())), presentM146518b, new PrimaryPropertyCriteriaInput(presentM146518b2, destinationInput, null, arrayListM123521h, 4, null));
    }

    @Override // aj2.InterfaceC1111s1
    /* renamed from: G2 */
    public void mo3563G2() {
        mo3566O1(AbstractC83030i.a.f342649a);
        if (m3572t3()) {
            m3561E3(mo3562G(), new Function1() { // from class: aj2.l1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C1102p1.m3548F3(this.f5721d, (SubmitInquiryMutation.Data) obj);
                }
            }, new Function1() { // from class: aj2.m1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C1102p1.m3549G3(this.f5726d, (List) obj);
                }
            }, new Function0() { // from class: aj2.n1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C1102p1.m3550H3(this.f5731d);
                }
            });
        }
    }

    /* renamed from: J3 */
    public final DateInput m3564J3(LocalDate localDate) {
        return new DateInput(localDate.getDayOfMonth(), localDate.getMonthValue(), localDate.getYear());
    }

    /* renamed from: K3 */
    public final void m3565K3() {
        for (Map.Entry<String, AbstractC83026e> entry : this.fieldsState.entrySet()) {
            mo3569l1(entry.getKey(), entry.getValue());
        }
    }

    @Override // aj2.InterfaceC1111s1
    /* renamed from: O1 */
    public void mo3566O1(@NotNull AbstractC83030i newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.pageState.m262148d(newState);
    }

    @Override // aj2.InterfaceC1111s1
    @NotNull
    /* renamed from: c, reason: from getter */
    public C83028g getPageState() {
        return this.pageState;
    }

    @Override // aj2.InterfaceC1111s1
    /* renamed from: e0 */
    public void mo3568e0(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aj2.InterfaceC1111s1
    /* renamed from: l1 */
    public <T> void mo3569l1(@NotNull String id4, T model) {
        AbstractC83026e abstractC83026eM262151k;
        Intrinsics.checkNotNullParameter(id4, "id");
        AbstractC83026e abstractC83026eMo3571t1 = mo3571t1(id4);
        if (abstractC83026eMo3571t1 != null) {
            if (abstractC83026eMo3571t1 instanceof C83027f) {
                C83027f c83027f = model instanceof C83027f ? (C83027f) model : null;
                C83027f c83027f2 = (C83027f) abstractC83026eMo3571t1;
                String value = c83027f != null ? c83027f.getValue() : null;
                String str = value == null ? "" : value;
                boolean isFocused = c83027f != null ? c83027f.getIsFocused() : abstractC83026eMo3571t1.getIsFocused();
                String value2 = c83027f != null ? c83027f.getValue() : null;
                abstractC83026eM262151k = C83027f.m262139k(c83027f2, isFocused, false, null, c83027f2.m262140i(value2 != null ? value2 : ""), str, null, 38, null);
            } else if (abstractC83026eMo3571t1 instanceof C83023b) {
                C83023b c83023b = model instanceof C83023b ? (C83023b) model : null;
                C83023b c83023b2 = (C83023b) abstractC83026eMo3571t1;
                abstractC83026eM262151k = C83023b.m262117k(c83023b2, c83023b != null ? c83023b.getIsFocused() : abstractC83026eMo3571t1.getIsFocused(), false, null, c83023b2.m262118i(c83023b != null ? c83023b.getIsChecked() : null), c83023b != null ? c83023b.getIsChecked() : null, 6, null);
            } else if (abstractC83026eMo3571t1 instanceof C83022a) {
                C83022a c83022a = model instanceof C83022a ? (C83022a) model : null;
                C83022a c83022a2 = (C83022a) abstractC83026eMo3571t1;
                abstractC83026eM262151k = C83022a.m262112k(c83022a2, c83022a != null ? c83022a.getIsFocused() : abstractC83026eMo3571t1.getIsFocused(), false, null, c83022a2.m262113i(), c83022a != null ? c83022a.getSelectedOption() : null, 6, null);
            } else if (abstractC83026eMo3571t1 instanceof C83024c) {
                C83024c c83024c = model instanceof C83024c ? (C83024c) model : null;
                C83024c c83024c2 = (C83024c) abstractC83026eMo3571t1;
                abstractC83026eM262151k = C83024c.m262122k(c83024c2, c83024c != null ? c83024c.getIsFocused() : abstractC83026eMo3571t1.getIsFocused(), false, null, c83024c2.m262123i(), c83024c != null ? c83024c.getValue() : null, c83024c != null ? c83024c.getDate() : null, 6, null);
            } else {
                if (!(abstractC83026eMo3571t1 instanceof C83032k)) {
                    throw new NoWhenBranchMatchedException();
                }
                C83032k c83032k = model instanceof C83032k ? (C83032k) model : null;
                C83032k c83032k2 = (C83032k) abstractC83026eMo3571t1;
                abstractC83026eM262151k = C83032k.m262151k(c83032k2, c83032k != null ? c83032k.getIsFocused() : abstractC83026eMo3571t1.getIsFocused(), false, null, c83032k2.m262152i(), c83032k != null ? c83032k.getValue() : null, c83032k != null ? c83032k.getTravelerSelectorData() : null, 6, null);
            }
            this.fieldsState.put(id4, abstractC83026eM262151k);
        }
    }

    /* renamed from: s3 */
    public final boolean m3570s3() {
        List<OffersInquiryFormInputValidation> listM262142l;
        boolean z14 = true;
        for (AbstractC83026e abstractC83026e : this.fieldsState.values()) {
            if ((abstractC83026e instanceof C83027f) && (listM262142l = ((C83027f) abstractC83026e).m262142l()) != null && (!listM262142l.isEmpty()) && (abstractC83026e.getValidationResult() == null || (abstractC83026e.getValidationResult() instanceof AbstractC77828a.a))) {
                z14 = false;
            }
        }
        return z14;
    }

    @Override // aj2.InterfaceC1111s1
    /* renamed from: t1 */
    public AbstractC83026e mo3571t1(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return this.fieldsState.get(id4);
    }

    /* renamed from: t3 */
    public final boolean m3572t3() {
        m3565K3();
        return m3573u3() && m3570s3();
    }

    /* renamed from: u3 */
    public final boolean m3573u3() {
        boolean z14 = true;
        for (AbstractC83026e abstractC83026e : this.fieldsState.values()) {
            if (abstractC83026e.getIsRequired() && (abstractC83026e.m262138h() == null || Intrinsics.m123810e(abstractC83026e.m262138h(), Boolean.FALSE))) {
                z14 = false;
            }
        }
        return z14;
    }

    /* renamed from: v3 */
    public final boolean m3574v3() {
        Boolean isChecked;
        AbstractC83026e abstractC83026eMo3571t1 = mo3571t1("optInForMarketing");
        C83023b c83023b = abstractC83026eMo3571t1 instanceof C83023b ? (C83023b) abstractC83026eMo3571t1 : null;
        if (c83023b == null || (isChecked = c83023b.getIsChecked()) == null) {
            return false;
        }
        return isChecked.booleanValue();
    }

    /* renamed from: w3 */
    public final DateInput m3575w3(String key) {
        LocalDate date;
        AbstractC83026e abstractC83026eMo3571t1 = mo3571t1(key);
        C83024c c83024c = abstractC83026eMo3571t1 instanceof C83024c ? (C83024c) abstractC83026eMo3571t1 : null;
        if (c83024c == null || (date = c83024c.getDate()) == null) {
            return null;
        }
        return m3564J3(date);
    }

    /* renamed from: x3 */
    public final String m3576x3() {
        Option selectedOption;
        AbstractC83026e abstractC83026eMo3571t1 = mo3571t1("inquirerPhoneCountryCode");
        C83022a c83022a = abstractC83026eMo3571t1 instanceof C83022a ? (C83022a) abstractC83026eMo3571t1 : null;
        if (c83022a == null || (selectedOption = c83022a.getSelectedOption()) == null) {
            return null;
        }
        return selectedOption.getIdentifier();
    }

    /* renamed from: y3 */
    public final TravelerSelectorData m3577y3() {
        AbstractC83026e abstractC83026eMo3571t1 = mo3571t1("travelSelectorData");
        C83032k c83032k = abstractC83026eMo3571t1 instanceof C83032k ? (C83032k) abstractC83026eMo3571t1 : null;
        if (c83032k != null) {
            return c83032k.getTravelerSelectorData();
        }
        return null;
    }

    /* renamed from: z3 */
    public final String m3578z3(String key) {
        AbstractC83026e abstractC83026eMo3571t1 = mo3571t1(key);
        if (abstractC83026eMo3571t1 != null) {
            if (abstractC83026eMo3571t1 instanceof C83027f) {
                return ((C83027f) abstractC83026eMo3571t1).getValue();
            }
            if (abstractC83026eMo3571t1 instanceof C83024c) {
                return ((C83024c) abstractC83026eMo3571t1).getValue();
            }
            if (abstractC83026eMo3571t1 instanceof C83032k) {
                return ((C83032k) abstractC83026eMo3571t1).getValue();
            }
        }
        return null;
    }
}

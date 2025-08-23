package aj2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.inquiry.C9322R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiPrimaryButton;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lr1.AbstractC45098a;
import lr1.C45101d;
import lr1.C45102e;
import lr1.InterfaceC45099b;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.EnumC49735ou;
import md0.PropertyNaturalKeyInput;
import md0.PropertyRoomInput;
import md0.ax1;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71330i;
import p692w4.AbstractC78835a;
import p699wb.OffersContactHostQuery;
import p727x4.C81550a;
import p727x4.C81552c;
import p755xw.PropertyNaturalKey;
import p815zl.AndroidLodgingPrepareCheckoutMutation;
import q10.EgdsSearchFormTravelersField;
import re.LodgingPrepareCheckout;
import re.OffersContactHostButton;
import re.OffersContactHostSection;
import re.OffersInquiryFormBookNowMessaging;
import re.OffersInquiryFormDialogAction;
import re.OffersInquiryFormLayout;
import re.OffersInquiryFormTextAreaInputField;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import sy.HotelOfferNaturalKey;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import ui2.AbstractC75743k0;
import ui2.OffersInquiryDataProvider;
import uz2.AbstractC76863d;
import xi2.AbstractC83030i;
import xi2.AbstractC83031j;
import xi2.C83029h;
import xi2.ErrorData;
import xi2.TravelerSelectorData;
import yi2.C85520d0;
import yi2.C85524e1;
import yi2.C85533h1;
import yi2.C85541k0;
import yi2.C85552p;

/* compiled from: OffersInquiryForm.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a§\u0001\u0010\u0015\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u00062\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u00062\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aS\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u0095\u0001\u0010$\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u00192\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u00062\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u00062\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0003¢\u0006\u0004\b$\u0010%\u001aQ\u0010(\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b(\u0010)\u001a?\u0010*\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b*\u0010+\u001a?\u0010/\u001a\u00020\b2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\"2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0001¢\u0006\u0004\b/\u00100\u001aO\u00101\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b1\u00102\u001a%\u00106\u001a\u00020\b2\u0006\u00104\u001a\u0002032\f\u00105\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0001¢\u0006\u0004\b6\u00107\u001a\u0015\u0010:\u001a\u0004\u0018\u000109*\u000208H\u0000¢\u0006\u0004\b:\u0010;\u001a\u0015\u0010<\u001a\u0004\u0018\u00010\u0004*\u000208H\u0000¢\u0006\u0004\b<\u0010=\u001a3\u0010B\u001a\b\u0012\u0004\u0012\u00020A0,*\b\u0012\u0004\u0012\u00020>0,2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010@\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\bB\u0010C\u001a5\u0010H\u001a\u00020A2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010E\u001a\u00020D2\b\u0010G\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bH\u0010I¨\u0006L²\u0006\u0010\u0010J\u001a\u0004\u0018\u00010?8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010K\u001a\u0004\u0018\u00010\r8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lre/n40;", "formLayout", "Lke/l;", "dialogAnalytics", "Lq10/k1;", "travelersField", "Lkotlin/Function1;", "Laj2/q1;", "", "navHandler", "", "launchExternalUrl", "launchInternalUrl", "Lmd0/lc0;", "dateRangeInput", "Lui2/l0;", "inquiryDataProvider", "Lui2/k0;", "inquiryAction", "Lkotlin/Function0;", "travelerQAComponent", "L", "(Lre/n40;Lke/l;Lq10/k1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lmd0/lc0;Lui2/l0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Llr1/a;", "state", "Laj2/s1;", "viewModel", "noConnectionErrorMessage", "genericErrorMessage", "Lre/yy$a;", "prepareCheckoutAction", "g0", "(Llr1/a;Laj2/s1;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lui2/l0;Lre/yy$a;)V", "data", "Ltz2/v;", "tracking", "S", "(Lre/n40;Lq10/k1;Ltz2/v;Laj2/s1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lmd0/lc0;Lui2/l0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lre/n40$b;", "bookNowMessaging", "w", "(Lq10/k1;Lre/n40$b;Laj2/s1;Lmd0/lc0;Lui2/l0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "F", "(Lmd0/lc0;Laj2/s1;Lq10/k1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lre/j40;", "formInput", "b0", "(Ljava/util/List;Laj2/s1;Ltz2/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "I", "(Lre/n40;Ltz2/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Laj2/s1;Landroidx/compose/runtime/a;I)V", "Landroidx/lifecycle/x;", "lifecycleOwner", "trackEvent", "X", "(Landroidx/lifecycle/x;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lwb/n0$b;", "Lre/f40;", "d0", "(Lwb/n0$b;)Lre/f40;", "e0", "(Lwb/n0$b;)Lq10/k1;", "Lsy/p3;", "Lxi2/l;", "travelerSelectorData", "Lmd0/t13;", "h0", "(Ljava/util/List;Lmd0/lc0;Lxi2/l;)Ljava/util/List;", "Lxw/y2;", "propertyNaturalKey", "Lmd0/ou;", "businessModelType", "f0", "(Lmd0/lc0;Lxi2/l;Lxw/y2;Lmd0/ou;)Lmd0/t13;", "newTravelerSelectorData", "newDateRange", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aj2.a1 */
/* loaded from: classes2.dex */
public final class C1057a1 {

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"aj2/a1$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aj2.a1$a */
    public static final class a implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC4149x f5629a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f5630b;

        public a(InterfaceC4149x interfaceC4149x, InterfaceC4139u interfaceC4139u) {
            this.f5629a = interfaceC4149x;
            this.f5630b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f5629a.getLifecycle().mo18746d(this.f5630b);
        }
    }

    /* compiled from: OffersInquiryForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aj2.a1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OffersInquiryFormTextAreaInputField f5631d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC1111s1 f5632e;

        public b(OffersInquiryFormTextAreaInputField offersInquiryFormTextAreaInputField, InterfaceC1111s1 interfaceC1111s1) {
            this.f5631d = offersInquiryFormTextAreaInputField;
            this.f5632e = interfaceC1111s1;
        }

        /* renamed from: a */
        public final void m3487a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1875431097, i14, -1, "com.eg.shareduicomponents.offersinquiry.inquiryform.TravelerQASection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OffersInquiryForm.kt:364)");
            }
            C85533h1.m268776c(this.f5631d, this.f5632e, null, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m3487a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OffersInquiryForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aj2.a1$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5633a;

        static {
            int[] iArr = new int[AbstractC4126q.a.values().length];
            try {
                iArr[AbstractC4126q.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f5633a = iArr;
        }
    }

    /* renamed from: A */
    public static final void m3427A(InterfaceC53449i1<DateRangeInput> interfaceC53449i1, DateRangeInput dateRangeInput) {
        interfaceC53449i1.setValue(dateRangeInput);
    }

    /* renamed from: B */
    public static final Unit m3428B(C45101d c45101d, ContextInput contextInput, final LodgingPrepareCheckout lodgingPrepareCheckout, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, final InterfaceC1111s1 interfaceC1111s1, final String str, final String str2, final Function1 function1, final OffersInquiryDataProvider offersInquiryDataProvider) {
        List<LodgingPrepareCheckout.PropertyNaturalKey> listM204082b = lodgingPrepareCheckout.getAction().m204082b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM204082b, 10));
        Iterator<T> it = listM204082b.iterator();
        while (it.hasNext()) {
            arrayList.add(((LodgingPrepareCheckout.PropertyNaturalKey) it.next()).getHotelOfferNaturalKey());
        }
        InterfaceC45099b.a.m142363a(c45101d, contextInput, m3468h0(arrayList, m3486z(interfaceC53449i1), m3484x(interfaceC53449i12)), lodgingPrepareCheckout.getAction().getLodgingPrepareCheckoutAction(), null, new Function1() { // from class: aj2.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C1057a1.m3429C(interfaceC1111s1, str, str2, function1, offersInquiryDataProvider, lodgingPrepareCheckout, (AbstractC45098a) obj);
            }
        }, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m3429C(InterfaceC1111s1 interfaceC1111s1, String str, String str2, Function1 function1, OffersInquiryDataProvider offersInquiryDataProvider, LodgingPrepareCheckout lodgingPrepareCheckout, AbstractC45098a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        m3466g0(state, interfaceC1111s1, str, str2, function1, offersInquiryDataProvider, lodgingPrepareCheckout.getAction());
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m3430D(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AbstractC75743k0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC75743k0.TravelersChanged) {
            AbstractC75743k0.TravelersChanged travelersChanged = (AbstractC75743k0.TravelersChanged) action;
            m3485y(interfaceC53449i1, new TravelerSelectorData(travelersChanged.getAdults(), travelersChanged.m237327b(), travelersChanged.getTravelingWithPets()));
            function1.invoke(action);
        } else if (action instanceof AbstractC75743k0.DatesChanged) {
            m3427A(interfaceC53449i12, ((AbstractC75743k0.DatesChanged) action).getInput());
            function1.invoke(action);
        } else {
            function1.invoke(action);
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m3431E(EgdsSearchFormTravelersField egdsSearchFormTravelersField, OffersInquiryFormLayout.BookNowMessaging bookNowMessaging, InterfaceC1111s1 interfaceC1111s1, DateRangeInput dateRangeInput, OffersInquiryDataProvider offersInquiryDataProvider, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m3483w(egdsSearchFormTravelersField, bookNowMessaging, interfaceC1111s1, dateRangeInput, offersInquiryDataProvider, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m3432F(final DateRangeInput dateRangeInput, @NotNull final InterfaceC1111s1 viewModel, final EgdsSearchFormTravelersField egdsSearchFormTravelersField, @NotNull final Function1<? super AbstractC75743k0, Unit> inquiryAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(inquiryAction, "inquiryAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1765624170);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dateRangeInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsSearchFormTravelersField) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(inquiryAction) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1765624170, i16, -1, "com.eg.shareduicomponents.offersinquiry.inquiryform.AddDatePickerAndTravelerSelector (OffersInquiryForm.kt:322)");
            }
            interfaceC3048aMo12172C.mo12271u(-287988948);
            boolean z14 = (i16 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: aj2.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C1057a1.m3433G(inquiryAction, (DateRangeInput) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C85520d0.m268749n(dateRangeInput, viewModel, null, (Function1) objMo12199O, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 4);
            if (egdsSearchFormTravelersField != null) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                C85541k0.m268797j(egdsSearchFormTravelersField, viewModel, null, inquiryAction, interfaceC3048aMo12172C, i16 & 7280, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aj2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1057a1.m3434H(dateRangeInput, viewModel, egdsSearchFormTravelersField, inquiryAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m3433G(Function1 function1, DateRangeInput dateRangeInput) {
        function1.invoke(new AbstractC75743k0.DatesChanged(dateRangeInput));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m3434H(DateRangeInput dateRangeInput, InterfaceC1111s1 interfaceC1111s1, EgdsSearchFormTravelersField egdsSearchFormTravelersField, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m3432F(dateRangeInput, interfaceC1111s1, egdsSearchFormTravelersField, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m3435I(final OffersInquiryFormLayout offersInquiryFormLayout, InterfaceC74590v interfaceC74590v, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function12, final InterfaceC1111s1 interfaceC1111s1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function1<? super String, Unit> function13;
        Function1<? super String, Unit> function14;
        ArrayList arrayList;
        final InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-595130808);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(offersInquiryFormLayout) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            function13 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 256 : 128;
        } else {
            function13 = function1;
        }
        if ((i14 & 3072) == 0) {
            function14 = function12;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function14) ? 2048 : 1024;
        } else {
            function14 = function12;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC1111s1) : interfaceC3048aMo12172C.mo12203Q(interfaceC1111s1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-595130808, i16, -1, "com.eg.shareduicomponents.offersinquiry.inquiryform.AddFooter (OffersInquiryForm.kt:396)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            List<OffersInquiryFormLayout.Disclaimer> listM201786d = offersInquiryFormLayout.m201786d();
            if (listM201786d != null) {
                List<OffersInquiryFormLayout.Disclaimer> list = listM201786d;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((OffersInquiryFormLayout.Disclaimer) it.next()).getEgdsTextWrapper());
                }
            } else {
                arrayList = null;
            }
            interfaceC3048aMo12172C.mo12271u(219453359);
            if (arrayList != null) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                int i17 = i16 << 3;
                C85552p.m268831g(arrayList, interfaceC74590v, null, function13, function14, interfaceC1111s1, interfaceC74589u, interfaceC3048aMo12172C, (i17 & 458752) | (i16 & 112) | (i17 & 7168) | (57344 & i17), 4);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            OffersInquiryFormLayout.SubmitButton submitButton = offersInquiryFormLayout.getSubmitButton();
            UiPrimaryButton uiPrimaryButton = submitButton != null ? submitButton.getUiPrimaryButton() : null;
            interfaceC3048aMo12172C.mo12271u(219465460);
            if (uiPrimaryButton == null) {
                interfaceC74590v2 = interfaceC74590v;
            } else {
                Modifier.Companion companion = Modifier.INSTANCE;
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                C85524e1.m268764c(uiPrimaryButton, C2043r1.m7571f(companion, 0.0f, 1, null), interfaceC74590v, interfaceC1111s1, interfaceC3048aMo12172C, ((i16 << 3) & 896) | 48 | ((i16 >> 3) & 7168), 0);
                interfaceC74590v2 = interfaceC74590v;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String footer = offersInquiryFormLayout.getFooter();
            String str = !(footer == null || StringsKt.m130339n0(footer)) ? footer : null;
            interfaceC3048aMo12172C.mo12271u(219474202);
            if (str != null) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                C18465v0.m46468a(str, new AbstractC52073a.b(null, null, C33519j.INSTANCE.m99525a(), null, 11, null), C2043r1.m7573h(companion2, 0.0f, 1, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            interfaceC3048aMo12172C.mo12271u(219487218);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) | interfaceC3048aMo12172C.mo12203Q(offersInquiryFormLayout);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: aj2.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C1057a1.m3436J(interfaceC74590v2, offersInquiryFormLayout);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m3450X(interfaceC4149x, (Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aj2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1057a1.m3437K(offersInquiryFormLayout, interfaceC74590v2, function1, function12, interfaceC1111s1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m3436J(InterfaceC74590v interfaceC74590v, OffersInquiryFormLayout offersInquiryFormLayout) {
        OffersInquiryFormLayout.Analytics analytics = offersInquiryFormLayout.getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m3437K(OffersInquiryFormLayout offersInquiryFormLayout, InterfaceC74590v interfaceC74590v, Function1 function1, Function1 function12, InterfaceC1111s1 interfaceC1111s1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m3435I(offersInquiryFormLayout, interfaceC74590v, function1, function12, interfaceC1111s1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0112  */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [boolean, int] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m3438L(final re.OffersInquiryFormLayout r22, final ke.ClientSideAnalytics r23, final q10.EgdsSearchFormTravelersField r24, kotlin.jvm.functions.Function1<? super aj2.OffersInquiryNavigationData, kotlin.Unit> r25, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r27, final md0.DateRangeInput r28, @org.jetbrains.annotations.NotNull final ui2.OffersInquiryDataProvider r29, kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r30, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 1003
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aj2.C1057a1.m3438L(re.n40, ke.l, q10.k1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, md0.lc0, ui2.l0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m3439M(OffersInquiryNavigationData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m3440N(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m3441O(OffersInquiryFormLayout offersInquiryFormLayout, ClientSideAnalytics clientSideAnalytics, EgdsSearchFormTravelersField egdsSearchFormTravelersField, Function1 function1, Function1 function12, Function1 function13, DateRangeInput dateRangeInput, OffersInquiryDataProvider offersInquiryDataProvider, Function1 function14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3438L(offersInquiryFormLayout, clientSideAnalytics, egdsSearchFormTravelersField, function1, function12, function13, dateRangeInput, offersInquiryDataProvider, function14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m3442P(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m3443Q(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m3444R(AbstractC75743k0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fb  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m3445S(final re.OffersInquiryFormLayout r27, final q10.EgdsSearchFormTravelersField r28, final tz2.InterfaceC74590v r29, final aj2.InterfaceC1111s1 r30, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r31, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r32, final md0.DateRangeInput r33, final ui2.OffersInquiryDataProvider r34, kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aj2.C1057a1.m3445S(re.n40, q10.k1, tz2.v, aj2.s1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, md0.lc0, ui2.l0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: T */
    public static final Unit m3446T(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m3447U(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m3448V(AbstractC75743k0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m3449W(OffersInquiryFormLayout offersInquiryFormLayout, EgdsSearchFormTravelersField egdsSearchFormTravelersField, InterfaceC74590v interfaceC74590v, InterfaceC1111s1 interfaceC1111s1, Function1 function1, Function1 function12, DateRangeInput dateRangeInput, OffersInquiryDataProvider offersInquiryDataProvider, Function1 function13, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m3445S(offersInquiryFormLayout, egdsSearchFormTravelersField, interfaceC74590v, interfaceC1111s1, function1, function12, dateRangeInput, offersInquiryDataProvider, function13, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m3450X(@NotNull final InterfaceC4149x lifecycleOwner, @NotNull final Function0<Unit> trackEvent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(trackEvent, "trackEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2055539262);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lifecycleOwner) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(trackEvent) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2055539262, i15, -1, "com.eg.shareduicomponents.offersinquiry.inquiryform.SendAnalytics (OffersInquiryForm.kt:435)");
            }
            interfaceC3048aMo12172C.mo12271u(180882827);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(lifecycleOwner);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: aj2.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C1057a1.m3451Y(lifecycleOwner, trackEvent, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(lifecycleOwner, (Function1) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aj2.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1057a1.m3454a0(lifecycleOwner, trackEvent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Y */
    public static final InterfaceC53418c0 m3451Y(InterfaceC4149x interfaceC4149x, final Function0 function0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: aj2.h0
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                C1057a1.m3452Z(function0, interfaceC4149x2, aVar);
            }
        };
        interfaceC4149x.getLifecycle().mo18743a(interfaceC4139u);
        return new a(interfaceC4149x, interfaceC4139u);
    }

    /* renamed from: Z */
    public static final void m3452Z(Function0 function0, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (c.f5633a[event.ordinal()] == 1) {
            function0.invoke();
        }
    }

    /* renamed from: a0 */
    public static final Unit m3454a0(InterfaceC4149x interfaceC4149x, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m3450X(interfaceC4149x, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c5  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m3456b0(final java.util.List<re.OffersInquiryFormInputElement> r17, @org.jetbrains.annotations.NotNull aj2.InterfaceC1111s1 r18, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r19, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aj2.C1057a1.m3456b0(java.util.List, aj2.s1, tz2.v, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c0 */
    public static final Unit m3458c0(List list, InterfaceC1111s1 interfaceC1111s1, InterfaceC74590v interfaceC74590v, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3456b0(list, interfaceC1111s1, interfaceC74590v, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final OffersInquiryFormDialogAction m3460d0(@NotNull OffersContactHostQuery.Data data) {
        OffersContactHostSection offersContactHostSection;
        OffersContactHostSection.Cta cta;
        OffersContactHostButton offersContactHostButton;
        OffersContactHostButton.Action action;
        Intrinsics.checkNotNullParameter(data, "<this>");
        OffersContactHostQuery.OffersContactHost offersContactHost = data.getOffersContactHost();
        if (offersContactHost == null || (offersContactHostSection = offersContactHost.getOffersContactHostSection()) == null || (cta = offersContactHostSection.getCta()) == null || (offersContactHostButton = cta.getOffersContactHostButton()) == null || (action = offersContactHostButton.getAction()) == null) {
            return null;
        }
        return action.getOffersInquiryFormDialogAction();
    }

    /* renamed from: e0 */
    public static final EgdsSearchFormTravelersField m3462e0(@NotNull OffersContactHostQuery.Data data) {
        OffersContactHostQuery.Travelers travelers;
        Intrinsics.checkNotNullParameter(data, "<this>");
        OffersContactHostQuery.OffersTravelerSelector offersTravelerSelector = data.getOffersTravelerSelector();
        if (offersTravelerSelector == null || (travelers = offersTravelerSelector.getTravelers()) == null) {
            return null;
        }
        return travelers.getEgdsSearchFormTravelersField();
    }

    /* renamed from: f0 */
    public static final PropertyNaturalKeyInput m3464f0(DateRangeInput dateRangeInput, TravelerSelectorData travelerSelectorData, PropertyNaturalKey propertyNaturalKey, EnumC49735ou enumC49735ou) {
        DateInput dateInputM142391w;
        DateInput dateInputM142391w2;
        PropertyRoomInput propertyRoomInput;
        if (dateRangeInput == null || (dateInputM142391w = dateRangeInput.getStart()) == null) {
            dateInputM142391w = C45102e.m142391w(propertyNaturalKey.getCheckIn().getDate());
        }
        DateInput dateInput = dateInputM142391w;
        if (dateRangeInput == null || (dateInputM142391w2 = dateRangeInput.getEnd()) == null) {
            dateInputM142391w2 = C45102e.m142391w(propertyNaturalKey.getCheckOut().getDate());
        }
        DateInput dateInput2 = dateInputM142391w2;
        String id4 = propertyNaturalKey.getId();
        ax1 inventoryType = propertyNaturalKey.getInventoryType();
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(propertyNaturalKey.getNoCreditCard());
        String ratePlanId = propertyNaturalKey.getRatePlanId();
        String roomTypeId = propertyNaturalKey.getRoomTypeId();
        List<PropertyNaturalKey.Room> listM265126j = propertyNaturalKey.m265126j();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM265126j, 10));
        for (PropertyNaturalKey.Room room : listM265126j) {
            if (travelerSelectorData != null) {
                List<Integer> listM262159b = travelerSelectorData.m262159b();
                if (listM262159b == null) {
                    listM262159b = C41063f.m123527n();
                }
                propertyRoomInput = new PropertyRoomInput(listM262159b, travelerSelectorData.getAdults(), AbstractC46506w0.INSTANCE.m146519c(Boolean.valueOf(travelerSelectorData.getPets())));
            } else {
                propertyRoomInput = new PropertyRoomInput(room.m265132a(), room.getNumberOfAdults(), AbstractC46506w0.INSTANCE.m146519c(propertyNaturalKey.getPetsIncluded()));
            }
            arrayList.add(propertyRoomInput);
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PropertyNaturalKeyInput(companion.m146519c(enumC49735ou), dateInput, dateInput2, null, id4, inventoryType, null, null, null, abstractC46506w0M146519c, companion.m146519c(propertyNaturalKey.getPetsIncluded()), ratePlanId, null, arrayList, roomTypeId, companion.m146519c(propertyNaturalKey.getShoppingPath()), 4552, null);
    }

    /* renamed from: g0 */
    public static final void m3466g0(@NotNull AbstractC45098a state, @NotNull InterfaceC1111s1 viewModel, @NotNull String noConnectionErrorMessage, @NotNull String genericErrorMessage, @NotNull Function1<? super AbstractC75743k0, Unit> inquiryAction, @NotNull OffersInquiryDataProvider inquiryDataProvider, @NotNull LodgingPrepareCheckout.Action prepareCheckoutAction) {
        Throwable throwable;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(noConnectionErrorMessage, "noConnectionErrorMessage");
        Intrinsics.checkNotNullParameter(genericErrorMessage, "genericErrorMessage");
        Intrinsics.checkNotNullParameter(inquiryAction, "inquiryAction");
        Intrinsics.checkNotNullParameter(inquiryDataProvider, "inquiryDataProvider");
        Intrinsics.checkNotNullParameter(prepareCheckoutAction, "prepareCheckoutAction");
        if (state instanceof AbstractC45098a.Error) {
            AbstractC76863d.Error<AndroidLodgingPrepareCheckoutMutation.Data> errorM142356a = ((AbstractC45098a.Error) state).m142356a();
            if (!(((errorM142356a == null || (throwable = errorM142356a.getThrowable()) == null) ? null : C83029h.m262149a(throwable)) instanceof AbstractC83031j.a)) {
                noConnectionErrorMessage = genericErrorMessage;
            }
            viewModel.mo3566O1(new AbstractC83030i.Error(new ErrorData(null, noConnectionErrorMessage)));
            return;
        }
        if (state instanceof AbstractC45098a.Loading) {
            if (((AbstractC45098a.Loading) state).getIsLoading()) {
                viewModel.mo3566O1(AbstractC83030i.c.f342651a);
            }
        } else if (state instanceof AbstractC45098a.Success) {
            viewModel.mo3566O1(AbstractC83030i.a.f342649a);
            inquiryAction.invoke(new AbstractC75743k0.ReserveRequested(inquiryDataProvider.getPropertyID(), prepareCheckoutAction, null, ((AbstractC45098a.Success) state).getData(), 4, null));
        } else {
            if (!(state instanceof AbstractC45098a.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC45098a.Failure failure = (AbstractC45098a.Failure) state;
            viewModel.mo3566O1(new AbstractC83030i.Error(new ErrorData(failure.getMessage(), failure.getDescription())));
        }
    }

    /* renamed from: h0 */
    public static final List<PropertyNaturalKeyInput> m3468h0(List<HotelOfferNaturalKey> list, DateRangeInput dateRangeInput, TravelerSelectorData travelerSelectorData) {
        List<HotelOfferNaturalKey> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (HotelOfferNaturalKey hotelOfferNaturalKey : list2) {
            arrayList.add(m3464f0(dateRangeInput, travelerSelectorData, hotelOfferNaturalKey.getPropertyNaturalKey(), hotelOfferNaturalKey.getBusinessModelType()));
        }
        return arrayList;
    }

    /* renamed from: w */
    public static final void m3483w(final EgdsSearchFormTravelersField egdsSearchFormTravelersField, final OffersInquiryFormLayout.BookNowMessaging bookNowMessaging, final InterfaceC1111s1 interfaceC1111s1, final DateRangeInput dateRangeInput, final OffersInquiryDataProvider offersInquiryDataProvider, final Function1<? super AbstractC75743k0, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        OffersInquiryDataProvider offersInquiryDataProvider2;
        InterfaceC3048a interfaceC3048a2;
        final InterfaceC53449i1 interfaceC53449i1;
        int i16;
        final InterfaceC53449i1 interfaceC53449i12;
        int i17;
        int i18;
        boolean z14;
        OffersInquiryFormBookNowMessaging offersInquiryFormBookNowMessaging;
        OffersInquiryFormBookNowMessaging.LodgingPrepareCheckout lodgingPrepareCheckout;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-466882303);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsSearchFormTravelersField) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(bookNowMessaging) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC1111s1) : interfaceC3048aMo12172C.mo12203Q(interfaceC1111s1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dateRangeInput) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            offersInquiryDataProvider2 = offersInquiryDataProvider;
            i15 |= interfaceC3048aMo12172C.mo12268t(offersInquiryDataProvider2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            offersInquiryDataProvider2 = offersInquiryDataProvider;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-466882303, i15, -1, "com.eg.shareduicomponents.offersinquiry.inquiryform.AddBookingCardDatePickerAndTravelerSelector (OffersInquiryForm.kt:255)");
            }
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C45101d.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12221Z();
            final C45101d c45101d = (C45101d) abstractC4086d1M258242e;
            LodgingPrepareCheckout lodgingPrepareCheckout2 = (bookNowMessaging == null || (offersInquiryFormBookNowMessaging = bookNowMessaging.getOffersInquiryFormBookNowMessaging()) == null || (lodgingPrepareCheckout = offersInquiryFormBookNowMessaging.getLodgingPrepareCheckout()) == null) ? null : lodgingPrepareCheckout.getLodgingPrepareCheckout();
            interfaceC3048a2.mo12271u(228395545);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(228397955);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(dateRangeInput, null, 2, null);
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(228400887);
            if (m3486z(interfaceC53449i14) == null || lodgingPrepareCheckout2 == null) {
                interfaceC53449i1 = interfaceC53449i14;
                i16 = i15;
                interfaceC53449i12 = interfaceC53449i13;
                i17 = 131072;
                i18 = 458752;
                z14 = false;
            } else {
                final String strM223057b = C71330i.m223057b(C9322R.string.inquiry_send_message_error_message, interfaceC3048a2, 0);
                i18 = 458752;
                final String strM223057b2 = C71330i.m223057b(C9322R.string.no_internet_message, interfaceC3048a2, 0);
                interfaceC3048a2.mo12271u(228409499);
                boolean zMo12203Q = ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048a2.mo12203Q(interfaceC1111s1))) | interfaceC3048a2.mo12203Q(c45101d) | interfaceC3048a2.mo12203Q(contextInputM209675E) | interfaceC3048a2.mo12203Q(lodgingPrepareCheckout2) | interfaceC3048a2.mo12268t(strM223057b2) | interfaceC3048a2.mo12268t(strM223057b) | ((i15 & 458752) == 131072) | ((57344 & i15) == 16384);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    i16 = i15;
                    final LodgingPrepareCheckout lodgingPrepareCheckout3 = lodgingPrepareCheckout2;
                    interfaceC53449i1 = interfaceC53449i14;
                    z14 = false;
                    final OffersInquiryDataProvider offersInquiryDataProvider3 = offersInquiryDataProvider2;
                    interfaceC53449i12 = interfaceC53449i13;
                    i17 = 131072;
                    objMo12199O3 = new Function0() { // from class: aj2.x0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C1057a1.m3428B(c45101d, contextInputM209675E, lodgingPrepareCheckout3, interfaceC53449i1, interfaceC53449i12, interfaceC1111s1, strM223057b2, strM223057b, function1, offersInquiryDataProvider3);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                } else {
                    i16 = i15;
                    interfaceC53449i12 = interfaceC53449i13;
                    interfaceC53449i1 = interfaceC53449i14;
                    i17 = 131072;
                    z14 = false;
                }
                interfaceC3048a2.mo12262r();
                C1103q.m3582D(bookNowMessaging, (Function0) objMo12199O3, interfaceC3048a2, (i16 >> 3) & 14);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(228448667);
            boolean z15 = (i16 & i18) == i17 ? true : z14;
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (z15 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: aj2.y0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C1057a1.m3430D(function1, interfaceC53449i12, interfaceC53449i1, (AbstractC75743k0) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            m3432F(dateRangeInput, interfaceC1111s1, egdsSearchFormTravelersField, (Function1) objMo12199O4, interfaceC3048a2, ((i16 >> 9) & 14) | ((i16 >> 3) & 112) | ((i16 << 6) & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aj2.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1057a1.m3431E(egdsSearchFormTravelersField, bookNowMessaging, interfaceC1111s1, dateRangeInput, offersInquiryDataProvider, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final TravelerSelectorData m3484x(InterfaceC53449i1<TravelerSelectorData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: y */
    public static final void m3485y(InterfaceC53449i1<TravelerSelectorData> interfaceC53449i1, TravelerSelectorData travelerSelectorData) {
        interfaceC53449i1.setValue(travelerSelectorData);
    }

    /* renamed from: z */
    public static final DateRangeInput m3486z(InterfaceC53449i1<DateRangeInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }
}

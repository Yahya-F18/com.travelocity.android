package pc2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import ge.CardinalTemplate;
import ge.EgdsButton;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsLocalizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import l10.ClientSideImpressionEventAnalyticsFragment;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSInputValidationFragment;
import l10.EGDSTravelersInputValidationFragment;
import md0.kl0;
import md0.kr2;
import md0.nr0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicOptionFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;
import qc2.LodgingTravelerBasicSelectionData;
import qc2.LodgingTravelerValidationData;
import s72.C68042r;
import sb3.Option;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LodgingTravelerBasicSelectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000eJ\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u000eJ\u0011\u0010$\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b$\u0010%JM\u0010-\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010&2\u001a\u0010+\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010)0(j\n\u0012\u0006\u0012\u0004\u0018\u00010)`*2\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020 0(j\b\u0012\u0004\u0012\u00020 `*H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u0010\u000eJ\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u0002032\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u000200H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u000200H\u0002¢\u0006\u0004\b=\u00102J\u0017\u0010?\u001a\u00020\f2\u0006\u0010>\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010D\u001a\u00020C2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bD\u0010EJW\u0010G\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010F\u001a\u0002002\u0018\b\u0002\u0010,\u001a\u0012\u0012\u0004\u0012\u00020 0(j\b\u0012\u0004\u0012\u00020 `*2\u001c\b\u0002\u0010+\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010)0(j\n\u0012\u0006\u0012\u0004\u0018\u00010)`*H\u0002¢\u0006\u0004\bG\u0010HJI\u0010K\u001a\b\u0012\u0004\u0012\u00020J0I2\u001a\u0010+\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010)0(j\n\u0012\u0006\u0012\u0004\u0018\u00010)`*2\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020 0(j\b\u0012\u0004\u0012\u00020 `*H\u0002¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020A0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020A0U8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u0002030Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010SR\u001d\u0010_\u001a\b\u0012\u0004\u0012\u0002030U8\u0006¢\u0006\f\n\u0004\b]\u0010W\u001a\u0004\b^\u0010YR+\u0010e\u001a\u00020\b2\u0006\u0010`\u001a\u00020\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010S\u001a\u0004\bb\u0010c\"\u0004\bd\u0010@R\u0016\u0010h\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006i"}, m122960d2 = {"Lpc2/a;", "Landroidx/lifecycle/d1;", "Lq10/i;", "basicTravelerSelector", "Ltz2/v;", "tracking", "<init>", "(Lq10/i;Ltz2/v;)V", "", "isDoneButton", "t3", "(Z)Z", "", "s3", "()V", "r3", "N3", "J3", "Lq10/w0;", "eGDSTravelerStepInputFragment", "O3", "(Lq10/w0;)V", "Lq10/d0;", "eGDSTravelerChildrenFragment", "P3", "(Lq10/d0;)V", "Lw1/a;", "it", "Q3", "(Lw1/a;)V", "w3", "()Lq10/i;", "", "C3", "()Ljava/lang/String;", "I3", "y3", "()Lq10/d0;", "Lq10/z;", "selector", "Ljava/util/ArrayList;", "Lsb3/t;", "Lkotlin/collections/ArrayList;", "selectedAges", "selectedAgesError", "q3", "(Lq10/z;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "M3", "", "F3", "()I", "Lqc2/b;", "G3", "(Z)Lqc2/b;", "A3", "()Lqc2/b;", "Ll10/n1;", "validationFragment", "errorCount", "v3", "(Ll10/n1;I)Lqc2/b;", "B3", "isPetChecked", "R3", "(Z)V", "Lqc2/a;", "updateCallback", "Lq10/i$c;", "E3", "(Lqc2/a;)Lq10/i$c;", "value", "z3", "(Lq10/d0;ILjava/util/ArrayList;Ljava/util/ArrayList;)Lq10/d0;", "", "Lq10/d0$a;", "L3", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)Ljava/util/List;", "d", "Lq10/i;", "e", "Ltz2/v;", "Ln0/i1;", PhoneLaunchActivity.TAG, "Ln0/i1;", "_basicData", "Ln0/d3;", "g", "Ln0/d3;", "x3", "()Ln0/d3;", "basicData", "h", "_validationErrorSummary", "i", "H3", "validationErrorSummary", "<set-?>", "j", "D3", "()Z", "K3", "errorFocusRequest", "k", "Z", "isButtonClicked", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pc2.a */
/* loaded from: classes19.dex */
public final class C59866a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSBasicTravelerSelectorFragment basicTravelerSelector;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<LodgingTravelerBasicSelectionData> _basicData;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<LodgingTravelerBasicSelectionData> basicData;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<LodgingTravelerValidationData> _validationErrorSummary;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<LodgingTravelerValidationData> validationErrorSummary;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 errorFocusRequest;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isButtonClicked;

    /* compiled from: LodgingTravelerBasicSelectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.fields.travelers.viewmodel.LodgingTravelerBasicSelectionViewModel$trackErrorSummaryImpressionEvent$1", m123675f = "LodgingTravelerBasicSelectionViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pc2.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f237972d;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C59866a.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object type;
            EGDSInputValidationFragment eGDSInputValidationFragment;
            EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment;
            EGDSTravelersInputValidationFragment.ErrorSummary errorSummary;
            EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
            EGDSErrorSummaryFragment.ImpressionAnalytics impressionAnalytics;
            ClientSideImpressionEventAnalyticsFragment clientSideImpressionEventAnalyticsFragment;
            Object next;
            C23268a.m68194g();
            if (this.f237972d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<EGDSBasicTravelerSelectorFragment.Validation> listM192693i = C59866a.this.basicTravelerSelector.m192693i();
            if (listM192693i != null) {
                Iterator<T> it = listM192693i.iterator();
                do {
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                    EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment2 = ((EGDSBasicTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                    type = eGDSTravelersInputValidationFragment2 != null ? eGDSTravelersInputValidationFragment2.getType() : null;
                    if (type == nr0.f196547g) {
                        break;
                    }
                } while (type != nr0.f196550j);
                type = next;
                EGDSBasicTravelerSelectorFragment.Validation validation = (EGDSBasicTravelerSelectorFragment.Validation) type;
                if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null && (eGDSTravelersInputValidationFragment = eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment()) != null && (errorSummary = eGDSTravelersInputValidationFragment.getErrorSummary()) != null && (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) != null && (impressionAnalytics = eGDSErrorSummaryFragment.getImpressionAnalytics()) != null && (clientSideImpressionEventAnalyticsFragment = impressionAnalytics.getClientSideImpressionEventAnalyticsFragment()) != null) {
                    InterfaceC74590v interfaceC74590v = C59866a.this.tracking;
                    String referrerId = clientSideImpressionEventAnalyticsFragment.getReferrerId();
                    String linkName = clientSideImpressionEventAnalyticsFragment.getLinkName();
                    if (linkName == null) {
                        linkName = "";
                    }
                    C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(linkName, referrerId, vr0.f205001h));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C59866a(@NotNull EGDSBasicTravelerSelectorFragment basicTravelerSelector, @NotNull InterfaceC74590v tracking) {
        EGDSTravelersFragment.Pets pets;
        EGDSTravelersFragment.Children children;
        EGDSTravelersFragment.Adults adults;
        Intrinsics.checkNotNullParameter(basicTravelerSelector, "basicTravelerSelector");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.basicTravelerSelector = basicTravelerSelector;
        this.tracking = tracking;
        InterfaceC53449i1<LodgingTravelerBasicSelectionData> interfaceC53449i1M167685f = C53513x2.m167685f(new LodgingTravelerBasicSelectionData(null, null, null, null, 15, null), null, 2, null);
        this._basicData = interfaceC53449i1M167685f;
        this.basicData = interfaceC53449i1M167685f;
        InterfaceC53449i1<LodgingTravelerValidationData> interfaceC53449i1M167685f2 = C53513x2.m167685f(new LodgingTravelerValidationData(false, null, null, 7, null), null, 2, null);
        this._validationErrorSummary = interfaceC53449i1M167685f2;
        this.validationErrorSummary = interfaceC53449i1M167685f2;
        this.errorFocusRequest = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        EGDSBasicTravelerSelectorFragment.Travelers travelers = basicTravelerSelector.getTravelers();
        EGDSTravelersFragment eGDSTravelersFragment = travelers != null ? travelers.getEGDSTravelersFragment() : null;
        interfaceC53449i1M167685f.setValue(new LodgingTravelerBasicSelectionData((eGDSTravelersFragment == null || (adults = eGDSTravelersFragment.getAdults()) == null) ? null : adults.getEGDSTravelerStepInputFragment(), (eGDSTravelersFragment == null || (children = eGDSTravelersFragment.getChildren()) == null) ? null : children.getEGDSTravelerChildrenFragment(), (eGDSTravelersFragment == null || (pets = eGDSTravelersFragment.getPets()) == null) ? null : pets.getEGDSBasicCheckBoxFragment(), eGDSTravelersFragment != null ? eGDSTravelersFragment.getTravelerNote() : null));
        m187142I3();
    }

    /* renamed from: F3 */
    private final int m187141F3() {
        EGDSTravelerStepInputFragment adults = this._basicData.getValue().getAdults();
        int value = adults != null ? adults.getValue() : 0;
        EGDSTravelerChildrenFragment children = this._basicData.getValue().getChildren();
        if (children == null) {
            return value;
        }
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = children.getCount().getEGDSTravelerStepInputFragment();
        return value + (eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.getValue() : 0);
    }

    /* renamed from: I3 */
    private final void m187142I3() {
        LodgingTravelerValidationData lodgingTravelerValidationDataM187155G3 = m187155G3(false);
        if (lodgingTravelerValidationDataM187155G3.getShowValidationError()) {
            this._validationErrorSummary.setValue(lodgingTravelerValidationDataM187155G3);
        }
    }

    /* renamed from: K3 */
    private final void m187143K3(boolean z14) {
        this.errorFocusRequest.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: L3 */
    private final List<EGDSTravelerChildrenFragment.Age> m187144L3(ArrayList<Option> selectedAges, ArrayList<String> selectedAgesError) {
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : selectedAges) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            Option option = (Option) obj;
            if (option != null) {
                arrayList.add(new EGDSTravelerChildrenFragment.Age("", new EGDSTravelerChildAgeSelectFragment(false, selectedAgesError.get(i14), "", C41063f.m123521h(new EGDSTravelerChildAgeSelectFragment.Option("", new EGDSBasicOptionFragment(option.getLabel(), Boolean.TRUE, option.getIdentifier(), null))), new EGDSTravelerChildAgeSelectFragment.LabelTemplate("", null))));
            }
            i14 = i15;
        }
        return arrayList;
    }

    /* renamed from: M3 */
    private final void m187145M3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    /* renamed from: q3 */
    private final void m187148q3(EGDSTravelerChildAgeSelectFragment selector, ArrayList<Option> selectedAges, ArrayList<String> selectedAgesError) {
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        EGDSTravelerChildAgeSelectFragment.Option option;
        EGDSBasicOptionFragment eGDSBasicOptionFragment;
        List<EGDSBasicTravelerSelectorFragment.Validation> listM192693i;
        Object obj;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment;
        String errorMessage;
        if (selector == null || (listM192924e = selector.m192924e()) == null || (option = (EGDSTravelerChildAgeSelectFragment.Option) CollectionsKt.m123365x0(listM192924e, 0)) == null || (eGDSBasicOptionFragment = option.getEGDSBasicOptionFragment()) == null) {
            return;
        }
        String str = "";
        if (Intrinsics.m123810e(eGDSBasicOptionFragment.getLabel(), "-1") && (listM192693i = this.basicTravelerSelector.m192693i()) != null) {
            Iterator<T> it = listM192693i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment2 = ((EGDSBasicTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                if ((eGDSTravelersInputValidationFragment2 != null ? eGDSTravelersInputValidationFragment2.getType() : null) == nr0.f196547g) {
                    obj = next;
                    break;
                }
            }
            EGDSBasicTravelerSelectorFragment.Validation validation = (EGDSBasicTravelerSelectorFragment.Validation) obj;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null && (eGDSTravelersInputValidationFragment = eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment()) != null && (errorMessage = eGDSTravelersInputValidationFragment.getErrorMessage()) != null) {
                str = errorMessage;
            }
        }
        selectedAgesError.add(str);
        selectedAges.add(new Option(eGDSBasicOptionFragment.getLabel(), eGDSBasicOptionFragment.getValue()));
    }

    /* renamed from: u3 */
    public static /* synthetic */ boolean m187149u3(C59866a c59866a, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return c59866a.m187165t3(z14);
    }

    /* renamed from: A3 */
    public final LodgingTravelerValidationData m187150A3() {
        List<EGDSBasicTravelerSelectorFragment.Validation> listM192693i;
        Object obj;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment;
        LodgingTravelerValidationData lodgingTravelerValidationData = new LodgingTravelerValidationData(false, null, null, 7, null);
        int iM187151B3 = m187151B3();
        if (iM187151B3 != 0 && (listM192693i = this.basicTravelerSelector.m192693i()) != null) {
            Iterator<T> it = listM192693i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment2 = ((EGDSBasicTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                if ((eGDSTravelersInputValidationFragment2 != null ? eGDSTravelersInputValidationFragment2.getType() : null) == nr0.f196547g) {
                    obj = next;
                    break;
                }
            }
            EGDSBasicTravelerSelectorFragment.Validation validation = (EGDSBasicTravelerSelectorFragment.Validation) obj;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null && (eGDSTravelersInputValidationFragment = eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment()) != null) {
                return m187166v3(eGDSTravelersInputValidationFragment, iM187151B3);
            }
        }
        return lodgingTravelerValidationData;
    }

    /* renamed from: B3 */
    public final int m187151B3() {
        List<EGDSTravelerChildrenFragment.Age> listM192645d;
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        EGDSTravelerChildAgeSelectFragment.Option option;
        EGDSBasicOptionFragment eGDSBasicOptionFragment;
        ArrayList arrayList = new ArrayList();
        EGDSTravelerChildrenFragment children = this._basicData.getValue().getChildren();
        if (children != null && (listM192645d = children.m192645d()) != null) {
            Iterator<T> it = listM192645d.iterator();
            while (it.hasNext()) {
                EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = ((EGDSTravelerChildrenFragment.Age) it.next()).getEGDSTravelerChildAgeSelectFragment();
                if (eGDSTravelerChildAgeSelectFragment != null && (listM192924e = eGDSTravelerChildAgeSelectFragment.m192924e()) != null && (option = (EGDSTravelerChildAgeSelectFragment.Option) CollectionsKt.m123365x0(listM192924e, 0)) != null && (eGDSBasicOptionFragment = option.getEGDSBasicOptionFragment()) != null) {
                    arrayList.add(eGDSBasicOptionFragment.getLabel());
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (Intrinsics.m123810e((String) obj, "-1")) {
                arrayList2.add(obj);
            }
        }
        return arrayList2.size();
    }

    /* renamed from: C3 */
    public final String m187152C3() {
        return this.basicTravelerSelector.getDoneButton().getEgdsButton().getPrimary();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D3 */
    public final boolean m187153D3() {
        return ((Boolean) this.errorFocusRequest.getValue()).booleanValue();
    }

    /* renamed from: E3 */
    public final EGDSBasicTravelerSelectorFragment.Travelers m187154E3(LodgingTravelerBasicSelectionData updateCallback) {
        return new EGDSBasicTravelerSelectorFragment.Travelers("", new EGDSTravelersFragment(new EGDSTravelersFragment.Adults("", updateCallback.getAdults()), new EGDSTravelersFragment.Children("", updateCallback.getChildren()), null, null, new EGDSTravelersFragment.Pets("", updateCallback.getPets()), updateCallback.getTravelerNote()));
    }

    /* renamed from: G3 */
    public final LodgingTravelerValidationData m187155G3(boolean isDoneButton) {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        LodgingTravelerValidationData lodgingTravelerValidationData = new LodgingTravelerValidationData(false, null, null, 7, null);
        if (this.basicTravelerSelector.m192693i() != null) {
            List<EGDSBasicTravelerSelectorFragment.Validation> listM192693i = this.basicTravelerSelector.m192693i();
            EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment = null;
            if (listM192693i != null) {
                Iterator<T> it = listM192693i.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment2 = ((EGDSBasicTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                    if ((eGDSTravelersInputValidationFragment2 != null ? eGDSTravelersInputValidationFragment2.getType() : null) == nr0.f196550j) {
                        break;
                    }
                }
                EGDSBasicTravelerSelectorFragment.Validation validation = (EGDSBasicTravelerSelectorFragment.Validation) next;
                if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                    eGDSTravelersInputValidationFragment = eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment();
                }
            }
            if (eGDSTravelersInputValidationFragment != null) {
                Integer maxCount = eGDSTravelersInputValidationFragment.getMaxCount();
                int iIntValue = maxCount != null ? maxCount.intValue() : Integer.MAX_VALUE;
                boolean z14 = false;
                boolean z15 = m187141F3() >= iIntValue && !isDoneButton;
                if (m187141F3() > iIntValue && isDoneButton) {
                    z14 = true;
                }
                if (z15 || z14) {
                    return new LodgingTravelerValidationData(true, eGDSTravelersInputValidationFragment.getErrorMessage(), nr0.f196550j);
                }
            }
        }
        return lodgingTravelerValidationData;
    }

    @NotNull
    /* renamed from: H3 */
    public final InterfaceC53426d3<LodgingTravelerValidationData> m187156H3() {
        return this.validationErrorSummary;
    }

    /* renamed from: J3 */
    public final void m187157J3() {
        m187143K3(false);
    }

    /* renamed from: N3 */
    public final void m187158N3() {
        m187143K3(true);
    }

    /* renamed from: O3 */
    public final void m187159O3(@NotNull EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment) {
        Intrinsics.checkNotNullParameter(eGDSTravelerStepInputFragment, "eGDSTravelerStepInputFragment");
        InterfaceC53449i1<LodgingTravelerBasicSelectionData> interfaceC53449i1 = this._basicData;
        interfaceC53449i1.setValue(LodgingTravelerBasicSelectionData.m193769b(interfaceC53449i1.getValue(), eGDSTravelerStepInputFragment, null, null, null, 14, null));
        m187149u3(this, false, 1, null);
    }

    /* renamed from: P3 */
    public final void m187160P3(@NotNull EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment) {
        Intrinsics.checkNotNullParameter(eGDSTravelerChildrenFragment, "eGDSTravelerChildrenFragment");
        InterfaceC53449i1<LodgingTravelerBasicSelectionData> interfaceC53449i1 = this._basicData;
        interfaceC53449i1.setValue(LodgingTravelerBasicSelectionData.m193769b(interfaceC53449i1.getValue(), null, eGDSTravelerChildrenFragment, null, null, 13, null));
        if (m187151B3() == 0) {
            this.isButtonClicked = false;
        }
        m187149u3(this, false, 1, null);
    }

    /* renamed from: Q3 */
    public final void m187161Q3(@NotNull EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        kl0 kl0Var = Intrinsics.m123810e(it.name(), "On") ? kl0.f194392g : kl0.f194394i;
        m187162R3(Intrinsics.m123810e(it.name(), "On"));
        LodgingTravelerBasicSelectionData value = this._basicData.getValue();
        EGDSBasicCheckBoxFragment pets = this._basicData.getValue().getPets();
        value.m193775g(pets != null ? EGDSBasicCheckBoxFragment.m192582b(pets, null, false, null, null, kl0Var, false, null, null, null, 495, null) : null);
        m187149u3(this, false, 1, null);
    }

    /* renamed from: R3 */
    public final void m187162R3(boolean isPetChecked) {
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.Pets pets;
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment;
        EGDSBasicCheckBoxFragment.CheckedAnalytics checkedAnalytics;
        EGDSTravelersFragment eGDSTravelersFragment2;
        EGDSTravelersFragment.Pets pets2;
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment2;
        EGDSBasicCheckBoxFragment.UncheckedAnalytics uncheckedAnalytics;
        EGDSBasicTravelerSelectorFragment.Travelers travelers = this.basicTravelerSelector.getTravelers();
        ClientSideAnalytics clientSideAnalytics = null;
        ClientSideAnalytics clientSideAnalytics2 = (travelers == null || (eGDSTravelersFragment2 = travelers.getEGDSTravelersFragment()) == null || (pets2 = eGDSTravelersFragment2.getPets()) == null || (eGDSBasicCheckBoxFragment2 = pets2.getEGDSBasicCheckBoxFragment()) == null || (uncheckedAnalytics = eGDSBasicCheckBoxFragment2.getUncheckedAnalytics()) == null) ? null : uncheckedAnalytics.getClientSideAnalytics();
        if (isPetChecked) {
            EGDSBasicTravelerSelectorFragment.Travelers travelers2 = this.basicTravelerSelector.getTravelers();
            if (travelers2 != null && (eGDSTravelersFragment = travelers2.getEGDSTravelersFragment()) != null && (pets = eGDSTravelersFragment.getPets()) != null && (eGDSBasicCheckBoxFragment = pets.getEGDSBasicCheckBoxFragment()) != null && (checkedAnalytics = eGDSBasicCheckBoxFragment.getCheckedAnalytics()) != null) {
                clientSideAnalytics = checkedAnalytics.getClientSideAnalytics();
            }
            clientSideAnalytics2 = clientSideAnalytics;
        }
        if (clientSideAnalytics2 != null) {
            C68042r.m213549l(this.tracking, new ClientSideAnalytics(clientSideAnalytics2.getLinkName(), clientSideAnalytics2.getReferrerId(), vr0.f205000g));
        }
    }

    /* renamed from: r3 */
    public final void m187163r3() {
        this.isButtonClicked = true;
        InterfaceC74590v interfaceC74590v = this.tracking;
        EgdsButton.Analytics analytics = this.basicTravelerSelector.getCloseButton().getEgdsButton().getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
    }

    /* renamed from: s3 */
    public final void m187164s3() {
        this.isButtonClicked = true;
        InterfaceC74590v interfaceC74590v = this.tracking;
        EgdsButton.Analytics analytics = this.basicTravelerSelector.getDoneButton().getEgdsButton().getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
    }

    /* renamed from: t3 */
    public final boolean m187165t3(boolean isDoneButton) {
        LodgingTravelerValidationData lodgingTravelerValidationDataM187155G3 = m187155G3(isDoneButton);
        LodgingTravelerValidationData lodgingTravelerValidationDataM187150A3 = this.isButtonClicked ? m187150A3() : new LodgingTravelerValidationData(false, null, null, 7, null);
        if (!C41063f.m123530q(Boolean.valueOf(lodgingTravelerValidationDataM187155G3.getShowValidationError()), Boolean.valueOf(lodgingTravelerValidationDataM187150A3.getShowValidationError())).contains(Boolean.TRUE)) {
            this._validationErrorSummary.setValue(new LodgingTravelerValidationData(false, null, null, 7, null));
            return true;
        }
        if (!this._validationErrorSummary.getValue().getShowValidationError()) {
            m187145M3();
        }
        InterfaceC53449i1<LodgingTravelerValidationData> interfaceC53449i1 = this._validationErrorSummary;
        if (lodgingTravelerValidationDataM187150A3.getShowValidationError()) {
            InterfaceC53449i1<LodgingTravelerBasicSelectionData> interfaceC53449i12 = this._basicData;
            interfaceC53449i12.setValue(LodgingTravelerBasicSelectionData.m193769b(interfaceC53449i12.getValue(), null, m187169y3(), null, null, 13, null));
            lodgingTravelerValidationDataM187155G3 = lodgingTravelerValidationDataM187150A3;
        }
        interfaceC53449i1.setValue(lodgingTravelerValidationDataM187155G3);
        return false;
    }

    /* renamed from: v3 */
    public final LodgingTravelerValidationData m187166v3(EGDSTravelersInputValidationFragment validationFragment, int errorCount) {
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
        EGDSErrorSummaryFragment.HeadingTemplate headingTemplate;
        EgdsLocalizedText egdsLocalizedText;
        EgdsCardinalLocalizedText egdsCardinalLocalizedText;
        List<EgdsCardinalLocalizedText.Template> listM88236e;
        String strM130407J;
        Object next;
        CardinalTemplate cardinalTemplate;
        String template;
        LodgingTravelerValidationData lodgingTravelerValidationData = new LodgingTravelerValidationData(false, null, null, 7, null);
        EGDSTravelersInputValidationFragment.ErrorSummary errorSummary = validationFragment.getErrorSummary();
        if (errorSummary == null || (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) == null || (headingTemplate = eGDSErrorSummaryFragment.getHeadingTemplate()) == null || (egdsLocalizedText = headingTemplate.getEgdsLocalizedText()) == null || (egdsCardinalLocalizedText = egdsLocalizedText.getEgdsCardinalLocalizedText()) == null || (listM88236e = egdsCardinalLocalizedText.m88236e()) == null) {
            return lodgingTravelerValidationData;
        }
        kr2 kr2Var = errorCount == 1 ? kr2.f194519i : kr2.f194518h;
        Iterator<T> it = listM88236e.iterator();
        while (true) {
            strM130407J = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EgdsCardinalLocalizedText.Template) next).getCardinalTemplate().getCategory() == kr2Var) {
                break;
            }
        }
        EgdsCardinalLocalizedText.Template template2 = (EgdsCardinalLocalizedText.Template) next;
        if (template2 != null && (cardinalTemplate = template2.getCardinalTemplate()) != null && (template = cardinalTemplate.getTemplate()) != null) {
            strM130407J = C41405k.m130407J(template, "${errorCount}", String.valueOf(errorCount), false, 4, null);
        }
        return new LodgingTravelerValidationData(true, strM130407J, nr0.f196547g);
    }

    @NotNull
    /* renamed from: w3 */
    public final EGDSBasicTravelerSelectorFragment m187167w3() {
        return EGDSBasicTravelerSelectorFragment.m192685b(this.basicTravelerSelector, null, null, null, null, m187154E3(this._basicData.getValue()), null, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null);
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC53426d3<LodgingTravelerBasicSelectionData> m187168x3() {
        return this.basicData;
    }

    /* renamed from: y3 */
    public final EGDSTravelerChildrenFragment m187169y3() {
        EGDSTravelerChildrenFragment.Count count;
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<Option> arrayList2 = new ArrayList<>();
        EGDSTravelerChildrenFragment children = this._basicData.getValue().getChildren();
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = null;
        if (children == null) {
            return null;
        }
        Iterator<T> it = children.m192645d().iterator();
        while (it.hasNext()) {
            m187148q3(((EGDSTravelerChildrenFragment.Age) it.next()).getEGDSTravelerChildAgeSelectFragment(), arrayList2, arrayList);
        }
        EGDSTravelerChildrenFragment children2 = this._basicData.getValue().getChildren();
        Intrinsics.m123812g(children2);
        EGDSTravelerChildrenFragment children3 = this._basicData.getValue().getChildren();
        if (children3 != null && (count = children3.getCount()) != null) {
            eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment();
        }
        Intrinsics.m123812g(eGDSTravelerStepInputFragment);
        return m187170z3(children2, eGDSTravelerStepInputFragment.getValue(), arrayList, arrayList2);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    /* renamed from: z3 */
    public final q10.EGDSTravelerChildrenFragment m187170z3(q10.EGDSTravelerChildrenFragment r19, int r20, java.util.ArrayList<java.lang.String> r21, java.util.ArrayList<sb3.Option> r22) {
        /*
            r18 = this;
            q10.d0$c r0 = r19.getCount()
            q10.w0 r1 = r0.getEGDSTravelerStepInputFragment()
            r0 = r18
            r2 = r21
            r3 = r22
            java.util.List r0 = r0.m187144L3(r3, r2)
            q10.d0$c r2 = new q10.d0$c
            if (r1 == 0) goto L3e
            r16 = 8191(0x1fff, float:1.1478E-41)
            r17 = 0
            r3 = r2
            r2 = 0
            r4 = r3
            r3 = 0
            r5 = r4
            r4 = 0
            r6 = r5
            r5 = 0
            r7 = r6
            r6 = 0
            r8 = r7
            r7 = 0
            r9 = r8
            r8 = 0
            r10 = r9
            r9 = 0
            r11 = r10
            r10 = 0
            r12 = r11
            r11 = 0
            r13 = r12
            r12 = 0
            r14 = r13
            r13 = 0
            r15 = r14
            r14 = 0
            r18 = r0
            r0 = r15
            r15 = r20
            q10.w0 r1 = q10.EGDSTravelerStepInputFragment.m192888b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L42
        L3e:
            r18 = r0
            r0 = r2
            r1 = 0
        L42:
            java.lang.String r2 = ""
            r0.<init>(r2, r1)
            q10.d0$b r1 = r19.getAgeTemplate()
            q10.d0 r2 = new q10.d0
            r3 = r18
            r2.<init>(r1, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: pc2.C59866a.m187170z3(q10.d0, int, java.util.ArrayList, java.util.ArrayList):q10.d0");
    }
}

package tx1;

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
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import l10.ClientSideImpressionEventAnalyticsFragment;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSInputValidationFragment;
import l10.EGDSTravelersInputValidationFragment;
import md0.kr2;
import md0.nr0;
import md0.vr0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;
import s72.C68042r;
import sb3.Option;
import sx1.DealsTravelerSelectionCallback;
import sx1.ValidationCallback;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DealsTravelerSelectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001fJ\r\u0010!\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010\u000fJ\u000f\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010\u000fJM\u0010/\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010(2\u001a\u0010-\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010+0*j\n\u0012\u0006\u0012\u0004\u0018\u00010+`,2\u0016\u0010.\u001a\u0012\u0012\u0004\u0012\u00020#0*j\b\u0012\u0004\u0012\u00020#`,H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\rH\u0002¢\u0006\u0004\b1\u0010\u000fJ\u000f\u00103\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u0002022\b\u00105\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u0002092\b\b\u0002\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u000209H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\rH\u0002¢\u0006\u0004\b>\u0010\u000fJ\u001f\u0010B\u001a\u0002092\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u000202H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u000209H\u0002¢\u0006\u0004\bD\u0010=J\u000f\u0010E\u001a\u000209H\u0002¢\u0006\u0004\bE\u0010=J\u000f\u0010F\u001a\u000202H\u0002¢\u0006\u0004\bF\u00104J\u000f\u0010G\u001a\u000202H\u0002¢\u0006\u0004\bG\u00104J\u000f\u0010H\u001a\u000202H\u0002¢\u0006\u0004\bH\u00104J\u000f\u0010I\u001a\u00020\rH\u0002¢\u0006\u0004\bI\u0010\u000fJ\u000f\u0010J\u001a\u00020\rH\u0002¢\u0006\u0004\bJ\u0010\u000fJ\u0011\u0010K\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bK\u0010LJ\u0011\u0010M\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bM\u0010LJ\u0017\u0010Q\u001a\u00020P2\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\bQ\u0010RJW\u0010T\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010S\u001a\u0002022\u0018\b\u0002\u0010.\u001a\u0012\u0012\u0004\u0012\u00020#0*j\b\u0012\u0004\u0012\u00020#`,2\u001c\b\u0002\u0010-\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010+0*j\n\u0012\u0006\u0012\u0004\u0018\u00010+`,H\u0002¢\u0006\u0004\bT\u0010UJW\u0010W\u001a\u00020\u001c2\u0006\u0010V\u001a\u00020\u001c2\u0006\u0010S\u001a\u0002022\u0018\b\u0002\u0010.\u001a\u0012\u0012\u0004\u0012\u00020#0*j\b\u0012\u0004\u0012\u00020#`,2\u001c\b\u0002\u0010-\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010+0*j\n\u0012\u0006\u0012\u0004\u0018\u00010+`,H\u0002¢\u0006\u0004\bW\u0010XJ!\u0010Z\u001a\u00020\u00132\b\u0010Y\u001a\u0004\u0018\u00010\u00132\u0006\u0010S\u001a\u000202H\u0002¢\u0006\u0004\bZ\u0010[JI\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\\2\u001a\u0010-\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010+0*j\n\u0012\u0006\u0012\u0004\u0018\u00010+`,2\u0016\u0010.\u001a\u0012\u0012\u0004\u0012\u00020#0*j\b\u0012\u0004\u0012\u00020#`,H\u0002¢\u0006\u0004\b^\u0010_JI\u0010a\u001a\b\u0012\u0004\u0012\u00020`0\\2\u001a\u0010-\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010+0*j\n\u0012\u0006\u0012\u0004\u0018\u00010+`,2\u0016\u0010.\u001a\u0012\u0012\u0004\u0012\u00020#0*j\b\u0012\u0004\u0012\u00020#`,H\u0002¢\u0006\u0004\ba\u0010_R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010gR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020N0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020N0m8\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u0002090i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010kR\u001d\u0010w\u001a\b\u0012\u0004\u0012\u0002090m8\u0006¢\u0006\f\n\u0004\bu\u0010o\u001a\u0004\bv\u0010qR+\u0010}\u001a\u00020\u00062\u0006\u0010x\u001a\u00020\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\by\u0010k\u001a\u0004\bz\u0010\f\"\u0004\b{\u0010|R\u0016\u0010\u007f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010g¨\u0006\u0080\u0001"}, m122960d2 = {"Ltx1/a;", "Landroidx/lifecycle/d1;", "Lq10/i;", "basicTravelerSelector", "Ltz2/v;", "tracking", "", "isExcludeInfantsMode", "showErrorForMaxTraveler", "<init>", "(Lq10/i;Ltz2/v;ZZ)V", "t3", "()Z", "", "s3", "()V", "r3", "X3", "S3", "Lq10/w0;", "eGDSTravelerStepInputFragment", "checkMaxTraveler", "Y3", "(Lq10/w0;Z)V", "Lq10/d0;", "eGDSTravelerChildrenFragment", "Z3", "(Lq10/d0;Z)V", "Lq10/i0;", "eGDSTravelerInfantFragment", "d4", "(Lq10/i0;)V", "e4", "v3", "()Lq10/i;", "", "A3", "()Ljava/lang/String;", "R3", "a4", "Lq10/z;", "selector", "Ljava/util/ArrayList;", "Lsb3/t;", "Lkotlin/collections/ArrayList;", "selectedAges", "selectedAgesError", "q3", "(Lq10/z;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "W3", "", "K3", "()I", "minAgeToHoldInfant", "E3", "(Ljava/lang/Integer;)I", "isInit", "Lsx1/b;", "O3", "(Z)Lsx1/b;", "x3", "()Lsx1/b;", "L3", "Ll10/n1;", "validationFragment", "errorCount", "u3", "(Ll10/n1;I)Lsx1/b;", "M3", "N3", "y3", "G3", "I3", "b4", "c4", "H3", "()Ljava/lang/Integer;", "F3", "Lsx1/a;", "updateCallback", "Lq10/i$c;", "J3", "(Lsx1/a;)Lq10/i$c;", "value", "z3", "(Lq10/d0;ILjava/util/ArrayList;Ljava/util/ArrayList;)Lq10/d0;", "infantFragment", "D3", "(Lq10/i0;ILjava/util/ArrayList;Ljava/util/ArrayList;)Lq10/i0;", "inputField", "B3", "(Lq10/w0;I)Lq10/w0;", "", "Lq10/d0$a;", "U3", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)Ljava/util/List;", "Lq10/i0$a;", "V3", "d", "Lq10/i;", "e", "Ltz2/v;", PhoneLaunchActivity.TAG, "Z", "g", "Ln0/i1;", "h", "Ln0/i1;", "_basicData", "Ln0/d3;", "i", "Ln0/d3;", "w3", "()Ln0/d3;", "basicData", "j", "_validationErrorSummary", "k", "Q3", "validationErrorSummary", "<set-?>", "l", "C3", "T3", "(Z)V", "errorFocusRequest", "m", "isButtonClicked", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tx1.a */
/* loaded from: classes18.dex */
public final class C74373a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSBasicTravelerSelectorFragment basicTravelerSelector;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean isExcludeInfantsMode;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean showErrorForMaxTraveler;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<DealsTravelerSelectionCallback> _basicData;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<DealsTravelerSelectionCallback> basicData;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<ValidationCallback> _validationErrorSummary;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<ValidationCallback> validationErrorSummary;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 errorFocusRequest;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isButtonClicked;

    /* compiled from: DealsTravelerSelectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.fields.traveler.viewModel.DealsTravelerSelectionViewModel$trackErrorSummaryImpressionEvent$1", m123675f = "DealsTravelerSelectionViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: tx1.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f300431d;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C74373a.this.new a(continuation);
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
            if (this.f300431d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<EGDSBasicTravelerSelectorFragment.Validation> listM192693i = C74373a.this.basicTravelerSelector.m192693i();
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
                    InterfaceC74590v interfaceC74590v = C74373a.this.tracking;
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

    public /* synthetic */ C74373a(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, InterfaceC74590v interfaceC74590v, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(eGDSBasicTravelerSelectorFragment, interfaceC74590v, (i14 & 4) != 0 ? true : z14, (i14 & 8) != 0 ? true : z15);
    }

    /* renamed from: P3 */
    public static /* synthetic */ ValidationCallback m234367P3(C74373a c74373a, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return c74373a.m234384O3(z14);
    }

    /* renamed from: A3 */
    public final String m234370A3() {
        return this.basicTravelerSelector.getDoneButton().getEgdsButton().getPrimary();
    }

    /* renamed from: B3 */
    public final EGDSTravelerStepInputFragment m234371B3(EGDSTravelerStepInputFragment inputField, int value) {
        String decreaseText = inputField != null ? inputField.getDecreaseText() : null;
        String increaseText = inputField != null ? inputField.getIncreaseText() : null;
        String key = inputField != null ? inputField.getKey() : null;
        String label = inputField != null ? inputField.getLabel() : null;
        Intrinsics.m123812g(label);
        return new EGDSTravelerStepInputFragment(inputField.getDecreaseAnalytics(), decreaseText, inputField.getDecreaseTextTemplate(), inputField.getEgdsElementId(), inputField.getIncreaseAnalytics(), increaseText, inputField.getIncreaseTextTemplate(), key, label, inputField.getMax(), inputField.getMin(), inputField.getStep(), inputField.getSubLabel(), value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C3 */
    public final boolean m234372C3() {
        return ((Boolean) this.errorFocusRequest.getValue()).booleanValue();
    }

    /* renamed from: D3 */
    public final EGDSTravelerInfantFragment m234373D3(EGDSTravelerInfantFragment infantFragment, int value, ArrayList<String> selectedAgesError, ArrayList<Option> selectedAges) {
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = infantFragment.getCount().getEGDSTravelerStepInputFragment();
        return new EGDSTravelerInfantFragment(infantFragment.getAgeTemplate(), m234390V3(selectedAges, selectedAgesError), new EGDSTravelerInfantFragment.Count("", m234371B3(eGDSTravelerStepInputFragment, value)));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /* renamed from: E3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m234374E3(java.lang.Integer r9) {
        /*
            r8 = this;
            n0.i1<sx1.a> r0 = r8._basicData
            java.lang.Object r0 = r0.getValue()
            sx1.a r0 = (sx1.DealsTravelerSelectionCallback) r0
            q10.w0 r0 = r0.getAdults()
            r1 = 0
            if (r0 == 0) goto L14
            int r0 = r0.getValue()
            goto L15
        L14:
            r0 = r1
        L15:
            n0.i1<sx1.a> r8 = r8._basicData
            java.lang.Object r8 = r8.getValue()
            sx1.a r8 = (sx1.DealsTravelerSelectionCallback) r8
            q10.d0 r8 = r8.getChildren()
            if (r8 == 0) goto Laa
            java.util.List r8 = r8.m192645d()
            if (r8 == 0) goto Laa
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r8 = r8.iterator()
        L34:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto La6
            java.lang.Object r3 = r8.next()
            r4 = r3
            q10.d0$a r4 = (q10.EGDSTravelerChildrenFragment.Age) r4
            q10.z r4 = r4.getEGDSTravelerChildAgeSelectFragment()
            if (r4 == 0) goto L91
            java.util.List r4 = r4.m192924e()
            if (r4 == 0) goto L91
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L53:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L75
            java.lang.Object r5 = r4.next()
            r6 = r5
            q10.z$b r6 = (q10.EGDSTravelerChildAgeSelectFragment.Option) r6
            q10.f r6 = r6.getEGDSBasicOptionFragment()
            if (r6 == 0) goto L71
            java.lang.Boolean r6 = r6.getSelected()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.Intrinsics.m123810e(r6, r7)
            goto L72
        L71:
            r6 = r1
        L72:
            if (r6 == 0) goto L53
            goto L76
        L75:
            r5 = 0
        L76:
            q10.z$b r5 = (q10.EGDSTravelerChildAgeSelectFragment.Option) r5
            if (r5 == 0) goto L91
            q10.f r4 = r5.getEGDSBasicOptionFragment()
            if (r4 == 0) goto L91
            java.lang.String r4 = r4.getValue()
            if (r4 == 0) goto L91
            java.lang.Integer r4 = kotlin.text.StringsKt.toIntOrNull(r4)
            if (r4 == 0) goto L91
            int r4 = r4.intValue()
            goto L92
        L91:
            r4 = r1
        L92:
            if (r9 == 0) goto L99
            int r5 = r9.intValue()
            goto L9b
        L99:
            r5 = 12
        L9b:
            if (r4 < r5) goto L9f
            r4 = 1
            goto La0
        L9f:
            r4 = r1
        La0:
            if (r4 == 0) goto L34
            r2.add(r3)
            goto L34
        La6:
            int r1 = r2.size()
        Laa:
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tx1.C74373a.m234374E3(java.lang.Integer):int");
    }

    /* renamed from: F3 */
    public final Integer m234375F3() {
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.InfantsInSeat infantsInSeat;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment;
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        EGDSBasicTravelerSelectorFragment.Travelers travelers = this.basicTravelerSelector.getTravelers();
        if (travelers == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null || (infantsInSeat = eGDSTravelersFragment.getInfantsInSeat()) == null || (eGDSTravelerInfantFragment = infantsInSeat.getEGDSTravelerInfantFragment()) == null || (count = eGDSTravelerInfantFragment.getCount()) == null || (eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment()) == null) {
            return null;
        }
        return eGDSTravelerStepInputFragment.getMax();
    }

    /* renamed from: G3 */
    public final int m234376G3() {
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        EGDSTravelerInfantFragment infantsInSeat = this._basicData.getValue().getInfantsInSeat();
        if (infantsInSeat == null || (count = infantsInSeat.getCount()) == null || (eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment()) == null) {
            return 0;
        }
        return eGDSTravelerStepInputFragment.getValue();
    }

    /* renamed from: H3 */
    public final Integer m234377H3() {
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.InfantsOnLap infantsOnLap;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment;
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        EGDSBasicTravelerSelectorFragment.Travelers travelers = this.basicTravelerSelector.getTravelers();
        if (travelers == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null || (infantsOnLap = eGDSTravelersFragment.getInfantsOnLap()) == null || (eGDSTravelerInfantFragment = infantsOnLap.getEGDSTravelerInfantFragment()) == null || (count = eGDSTravelerInfantFragment.getCount()) == null || (eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment()) == null) {
            return null;
        }
        return eGDSTravelerStepInputFragment.getMax();
    }

    /* renamed from: I3 */
    public final int m234378I3() {
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        EGDSTravelerInfantFragment infantsOnLap = this._basicData.getValue().getInfantsOnLap();
        if (infantsOnLap == null || (count = infantsOnLap.getCount()) == null || (eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment()) == null) {
            return 0;
        }
        return eGDSTravelerStepInputFragment.getValue();
    }

    /* renamed from: J3 */
    public final EGDSBasicTravelerSelectorFragment.Travelers m234379J3(DealsTravelerSelectionCallback updateCallback) {
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM192704b;
        String str;
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        EGDSTravelerInfantFragment.Count count2;
        String str2;
        EGDSTravelerInfantFragment.Count count3;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment2;
        EGDSTravelerInfantFragment.Count count4;
        EGDSTravelersFragment.Adults adults = new EGDSTravelersFragment.Adults("", updateCallback.getAdults());
        EGDSTravelersFragment.Children children = new EGDSTravelersFragment.Children("", updateCallback.getChildren());
        EGDSTravelerInfantFragment infantsInSeat = updateCallback.getInfantsInSeat();
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM192704b2 = null;
        eGDSTravelerStepInputFragmentM192889a = null;
        eGDSTravelerStepInputFragmentM192889a = null;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragmentM192889a = null;
        if (infantsInSeat != null) {
            EGDSTravelerInfantFragment infantsInSeat2 = updateCallback.getInfantsInSeat();
            if (infantsInSeat2 == null || (count4 = infantsInSeat2.getCount()) == null || (str2 = count4.get__typename()) == null) {
                str2 = "";
            }
            EGDSTravelerInfantFragment infantsInSeat3 = updateCallback.getInfantsInSeat();
            eGDSTravelerInfantFragmentM192704b = EGDSTravelerInfantFragment.m192704b(infantsInSeat, null, null, new EGDSTravelerInfantFragment.Count(str2, (infantsInSeat3 == null || (count3 = infantsInSeat3.getCount()) == null || (eGDSTravelerStepInputFragment2 = count3.getEGDSTravelerStepInputFragment()) == null) ? null : eGDSTravelerStepInputFragment2.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment2.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment2.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment2.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment2.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment2.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment2.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment2.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment2.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment2.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment2.max : m234375F3(), (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment2.min : null, (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment2.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment2.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment2.value : 0)), 3, null);
        } else {
            eGDSTravelerInfantFragmentM192704b = null;
        }
        EGDSTravelersFragment.InfantsInSeat infantsInSeat4 = new EGDSTravelersFragment.InfantsInSeat("", eGDSTravelerInfantFragmentM192704b);
        EGDSTravelerInfantFragment infantsOnLap = updateCallback.getInfantsOnLap();
        if (infantsOnLap != null) {
            EGDSTravelerInfantFragment infantsOnLap2 = updateCallback.getInfantsOnLap();
            if (infantsOnLap2 == null || (count2 = infantsOnLap2.getCount()) == null || (str = count2.get__typename()) == null) {
                str = "";
            }
            EGDSTravelerInfantFragment infantsOnLap3 = updateCallback.getInfantsOnLap();
            if (infantsOnLap3 != null && (count = infantsOnLap3.getCount()) != null && (eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment()) != null) {
                eGDSTravelerStepInputFragmentM192889a = eGDSTravelerStepInputFragment.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment.max : m234377H3(), (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment.min : null, (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment.value : 0);
            }
            eGDSTravelerInfantFragmentM192704b2 = EGDSTravelerInfantFragment.m192704b(infantsOnLap, null, null, new EGDSTravelerInfantFragment.Count(str, eGDSTravelerStepInputFragmentM192889a), 3, null);
        }
        return new EGDSBasicTravelerSelectorFragment.Travelers("", new EGDSTravelersFragment(adults, children, infantsInSeat4, new EGDSTravelersFragment.InfantsOnLap("", eGDSTravelerInfantFragmentM192704b2), null, updateCallback.getTravelerNote()));
    }

    /* renamed from: K3 */
    public final int m234380K3() {
        EGDSTravelerStepInputFragment adults = this._basicData.getValue().getAdults();
        int value = adults != null ? adults.getValue() : 0;
        EGDSTravelerChildrenFragment children = this._basicData.getValue().getChildren();
        if (children != null) {
            value += children.m192645d().size();
        }
        EGDSTravelerInfantFragment infantsInSeat = this._basicData.getValue().getInfantsInSeat();
        if (infantsInSeat != null) {
            value += infantsInSeat.m192707d().size();
        }
        EGDSTravelerInfantFragment infantsOnLap = this._basicData.getValue().getInfantsOnLap();
        return infantsOnLap != null ? value + infantsOnLap.m192707d().size() : value;
    }

    /* renamed from: L3 */
    public final void m234381L3() {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        ValidationCallback validationCallback = new ValidationCallback(false, null, null, 7, null);
        if (this.basicTravelerSelector.m192693i() == null) {
            return;
        }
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
            validationCallback = m234380K3() >= (maxCount != null ? maxCount.intValue() : Integer.MAX_VALUE) ? new ValidationCallback(true, null, nr0.f196550j, 2, null) : new ValidationCallback(false, null, null, 7, null);
        }
        this._validationErrorSummary.setValue(validationCallback);
    }

    /* renamed from: M3 */
    public final ValidationCallback m234382M3() {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment;
        ValidationCallback validationCallback = new ValidationCallback(false, null, null, 7, null);
        List<EGDSBasicTravelerSelectorFragment.Validation> listM192693i = this.basicTravelerSelector.m192693i();
        if (listM192693i == null) {
            return validationCallback;
        }
        Iterator<T> it = listM192693i.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment2 = ((EGDSBasicTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
            if ((eGDSTravelersInputValidationFragment2 != null ? eGDSTravelersInputValidationFragment2.getType() : null) == nr0.f196548h) {
                break;
            }
        }
        EGDSBasicTravelerSelectorFragment.Validation validation = (EGDSBasicTravelerSelectorFragment.Validation) next;
        if (validation == null || (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) == null || (eGDSTravelersInputValidationFragment = eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment()) == null) {
            return validationCallback;
        }
        int iM234374E3 = m234374E3(eGDSTravelersInputValidationFragment.getMinAgeToHoldInfant());
        int iM234376G3 = m234376G3();
        Integer infantsInSeatPerAdult = eGDSTravelersInputValidationFragment.getInfantsInSeatPerAdult();
        return ((float) iM234374E3) < ((float) iM234376G3) / ((float) (infantsInSeatPerAdult != null ? infantsInSeatPerAdult.intValue() : 2)) ? new ValidationCallback(true, eGDSTravelersInputValidationFragment.getErrorMessage(), null) : validationCallback;
    }

    /* renamed from: N3 */
    public final ValidationCallback m234383N3() {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment;
        ValidationCallback validationCallback = new ValidationCallback(false, null, null, 7, null);
        List<EGDSBasicTravelerSelectorFragment.Validation> listM192693i = this.basicTravelerSelector.m192693i();
        if (listM192693i == null) {
            return validationCallback;
        }
        Iterator<T> it = listM192693i.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment2 = ((EGDSBasicTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
            if ((eGDSTravelersInputValidationFragment2 != null ? eGDSTravelersInputValidationFragment2.getType() : null) == nr0.f196549i) {
                break;
            }
        }
        EGDSBasicTravelerSelectorFragment.Validation validation = (EGDSBasicTravelerSelectorFragment.Validation) next;
        return (validation == null || (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) == null || (eGDSTravelersInputValidationFragment = eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment()) == null || m234374E3(eGDSTravelersInputValidationFragment.getMinAgeToHoldInfant()) >= m234378I3()) ? validationCallback : new ValidationCallback(true, eGDSTravelersInputValidationFragment.getErrorMessage(), null);
    }

    /* renamed from: O3 */
    public final ValidationCallback m234384O3(boolean isInit) {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        ValidationCallback validationCallback = new ValidationCallback(false, null, null, 7, null);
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
                if (isInit) {
                    if (m234380K3() >= iIntValue) {
                        return new ValidationCallback(true, eGDSTravelersInputValidationFragment.getErrorMessage(), nr0.f196550j);
                    }
                } else if (m234380K3() > iIntValue) {
                    return new ValidationCallback(true, eGDSTravelersInputValidationFragment.getErrorMessage(), nr0.f196550j);
                }
            }
        }
        return validationCallback;
    }

    @NotNull
    /* renamed from: Q3 */
    public final InterfaceC53426d3<ValidationCallback> m234385Q3() {
        return this.validationErrorSummary;
    }

    /* renamed from: R3 */
    public final void m234386R3() {
        boolean z14 = this.showErrorForMaxTraveler;
        if (z14) {
            this._validationErrorSummary.setValue(m234384O3(true));
        } else {
            if (z14) {
                throw new NoWhenBranchMatchedException();
            }
            m234381L3();
        }
    }

    /* renamed from: S3 */
    public final void m234387S3() {
        m234388T3(false);
    }

    /* renamed from: T3 */
    public final void m234388T3(boolean z14) {
        this.errorFocusRequest.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: U3 */
    public final List<EGDSTravelerChildrenFragment.Age> m234389U3(ArrayList<Option> selectedAges, ArrayList<String> selectedAgesError) {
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

    /* renamed from: V3 */
    public final List<EGDSTravelerInfantFragment.Age> m234390V3(ArrayList<Option> selectedAges, ArrayList<String> selectedAgesError) {
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : selectedAges) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            Option option = (Option) obj;
            if (option != null) {
                arrayList.add(new EGDSTravelerInfantFragment.Age("", new EGDSTravelerChildAgeSelectFragment(false, selectedAgesError.get(i14), "", C41063f.m123521h(new EGDSTravelerChildAgeSelectFragment.Option("", new EGDSBasicOptionFragment(option.getLabel(), Boolean.TRUE, option.getIdentifier(), null))), new EGDSTravelerChildAgeSelectFragment.LabelTemplate("", null))));
            }
            i14 = i15;
        }
        return arrayList;
    }

    /* renamed from: W3 */
    public final void m234391W3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    /* renamed from: X3 */
    public final void m234392X3() {
        m234388T3(true);
    }

    /* renamed from: Y3 */
    public final void m234393Y3(@NotNull EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, boolean checkMaxTraveler) {
        Intrinsics.checkNotNullParameter(eGDSTravelerStepInputFragment, "eGDSTravelerStepInputFragment");
        InterfaceC53449i1<DealsTravelerSelectionCallback> interfaceC53449i1 = this._basicData;
        interfaceC53449i1.setValue(DealsTravelerSelectionCallback.m218934b(interfaceC53449i1.getValue(), eGDSTravelerStepInputFragment, null, null, null, null, 30, null));
        m234403t3();
        if (checkMaxTraveler) {
            m234381L3();
        }
    }

    /* renamed from: Z3 */
    public final void m234394Z3(@NotNull EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, boolean checkMaxTraveler) {
        Intrinsics.checkNotNullParameter(eGDSTravelerChildrenFragment, "eGDSTravelerChildrenFragment");
        InterfaceC53449i1<DealsTravelerSelectionCallback> interfaceC53449i1 = this._basicData;
        interfaceC53449i1.setValue(DealsTravelerSelectionCallback.m218934b(interfaceC53449i1.getValue(), null, eGDSTravelerChildrenFragment, null, null, null, 29, null));
        if (m234408y3() == 0) {
            this.isButtonClicked = false;
        }
        m234403t3();
        if (checkMaxTraveler) {
            m234381L3();
        }
    }

    /* renamed from: a4 */
    public final void m234395a4() {
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM234409z3;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM234373D3;
        EGDSTravelerInfantFragment.Count count;
        List<EGDSTravelerInfantFragment.Age> listM192707d;
        EGDSTravelerInfantFragment.Count count2;
        EGDSTravelerChildrenFragment.Count count3;
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<Option> arrayList2 = new ArrayList<>();
        EGDSTravelerChildrenFragment children = this._basicData.getValue().getChildren();
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM234373D32 = null;
        eGDSTravelerStepInputFragment = null;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = null;
        if (children != null) {
            Iterator<T> it = children.m192645d().iterator();
            while (it.hasNext()) {
                m234400q3(((EGDSTravelerChildrenFragment.Age) it.next()).getEGDSTravelerChildAgeSelectFragment(), arrayList2, arrayList);
            }
            EGDSTravelerChildrenFragment children2 = this._basicData.getValue().getChildren();
            Intrinsics.m123812g(children2);
            EGDSTravelerChildrenFragment children3 = this._basicData.getValue().getChildren();
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment2 = (children3 == null || (count3 = children3.getCount()) == null) ? null : count3.getEGDSTravelerStepInputFragment();
            Intrinsics.m123812g(eGDSTravelerStepInputFragment2);
            eGDSTravelerChildrenFragmentM234409z3 = m234409z3(children2, eGDSTravelerStepInputFragment2.getValue(), arrayList, arrayList2);
        } else {
            eGDSTravelerChildrenFragmentM234409z3 = null;
        }
        arrayList.clear();
        arrayList2.clear();
        EGDSTravelerInfantFragment infantsInSeat = this._basicData.getValue().getInfantsInSeat();
        if (infantsInSeat != null) {
            Iterator<T> it4 = infantsInSeat.m192707d().iterator();
            while (it4.hasNext()) {
                m234400q3(((EGDSTravelerInfantFragment.Age) it4.next()).getEGDSTravelerChildAgeSelectFragment(), arrayList2, arrayList);
            }
            EGDSTravelerInfantFragment infantsInSeat2 = this._basicData.getValue().getInfantsInSeat();
            Intrinsics.m123812g(infantsInSeat2);
            EGDSTravelerInfantFragment infantsInSeat3 = this._basicData.getValue().getInfantsInSeat();
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment3 = (infantsInSeat3 == null || (count2 = infantsInSeat3.getCount()) == null) ? null : count2.getEGDSTravelerStepInputFragment();
            Intrinsics.m123812g(eGDSTravelerStepInputFragment3);
            eGDSTravelerInfantFragmentM234373D3 = m234373D3(infantsInSeat2, eGDSTravelerStepInputFragment3.getValue(), arrayList, arrayList2);
        } else {
            eGDSTravelerInfantFragmentM234373D3 = null;
        }
        arrayList.clear();
        arrayList2.clear();
        EGDSTravelerInfantFragment infantsOnLap = this._basicData.getValue().getInfantsOnLap();
        if (infantsOnLap != null && (listM192707d = infantsOnLap.m192707d()) != null) {
            Iterator<T> it5 = listM192707d.iterator();
            while (it5.hasNext()) {
                m234400q3(((EGDSTravelerInfantFragment.Age) it5.next()).getEGDSTravelerChildAgeSelectFragment(), arrayList2, arrayList);
            }
        }
        if (this._basicData.getValue().getInfantsOnLap() != null) {
            EGDSTravelerInfantFragment infantsOnLap2 = this._basicData.getValue().getInfantsOnLap();
            Intrinsics.m123812g(infantsOnLap2);
            EGDSTravelerInfantFragment infantsOnLap3 = this._basicData.getValue().getInfantsOnLap();
            if (infantsOnLap3 != null && (count = infantsOnLap3.getCount()) != null) {
                eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment();
            }
            Intrinsics.m123812g(eGDSTravelerStepInputFragment);
            eGDSTravelerInfantFragmentM234373D32 = m234373D3(infantsOnLap2, eGDSTravelerStepInputFragment.getValue(), arrayList, arrayList2);
        }
        InterfaceC53449i1<DealsTravelerSelectionCallback> interfaceC53449i1 = this._basicData;
        interfaceC53449i1.setValue(DealsTravelerSelectionCallback.m218934b(interfaceC53449i1.getValue(), null, eGDSTravelerChildrenFragmentM234409z3, eGDSTravelerInfantFragmentM234373D3, eGDSTravelerInfantFragmentM234373D32, null, 17, null));
    }

    /* renamed from: b4 */
    public final void m234396b4() {
        String str;
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        EGDSTravelerInfantFragment.Count count2;
        DealsTravelerSelectionCallback value = this._basicData.getValue();
        EGDSTravelerInfantFragment infantsOnLap = this._basicData.getValue().getInfantsOnLap();
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM192704b = null;
        eGDSTravelerStepInputFragmentM192889a = null;
        eGDSTravelerStepInputFragmentM192889a = null;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragmentM192889a = null;
        if (infantsOnLap != null) {
            EGDSTravelerInfantFragment infantsOnLap2 = this._basicData.getValue().getInfantsOnLap();
            if (infantsOnLap2 == null || (count2 = infantsOnLap2.getCount()) == null || (str = count2.get__typename()) == null) {
                str = "";
            }
            EGDSTravelerInfantFragment infantsOnLap3 = this._basicData.getValue().getInfantsOnLap();
            if (infantsOnLap3 != null && (count = infantsOnLap3.getCount()) != null && (eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment()) != null) {
                eGDSTravelerStepInputFragmentM192889a = eGDSTravelerStepInputFragment.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment.max : m234376G3() == 0 ? m234377H3() : 0, (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment.min : null, (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment.value : 0);
            }
            eGDSTravelerInfantFragmentM192704b = EGDSTravelerInfantFragment.m192704b(infantsOnLap, null, null, new EGDSTravelerInfantFragment.Count(str, eGDSTravelerStepInputFragmentM192889a), 3, null);
        }
        value.m218942i(eGDSTravelerInfantFragmentM192704b);
    }

    /* renamed from: c4 */
    public final void m234397c4() {
        String str;
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.InfantsInSeat infantsInSeat;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment;
        EGDSTravelerInfantFragment.Count count2;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment2;
        EGDSTravelerInfantFragment.Count count3;
        DealsTravelerSelectionCallback value = this._basicData.getValue();
        EGDSTravelerInfantFragment infantsInSeat2 = this._basicData.getValue().getInfantsInSeat();
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM192704b = null;
        max = null;
        max = null;
        max = null;
        max = null;
        max = null;
        Integer max = null;
        eGDSTravelerStepInputFragmentM192889a = null;
        eGDSTravelerStepInputFragmentM192889a = null;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragmentM192889a = null;
        if (infantsInSeat2 != null) {
            EGDSTravelerInfantFragment infantsInSeat3 = this._basicData.getValue().getInfantsInSeat();
            if (infantsInSeat3 == null || (count3 = infantsInSeat3.getCount()) == null || (str = count3.get__typename()) == null) {
                str = "";
            }
            EGDSTravelerInfantFragment infantsInSeat4 = this._basicData.getValue().getInfantsInSeat();
            if (infantsInSeat4 != null && (count = infantsInSeat4.getCount()) != null && (eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment()) != null) {
                if (m234378I3() == 0) {
                    EGDSBasicTravelerSelectorFragment.Travelers travelers = this.basicTravelerSelector.getTravelers();
                    if (travelers != null && (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) != null && (infantsInSeat = eGDSTravelersFragment.getInfantsInSeat()) != null && (eGDSTravelerInfantFragment = infantsInSeat.getEGDSTravelerInfantFragment()) != null && (count2 = eGDSTravelerInfantFragment.getCount()) != null && (eGDSTravelerStepInputFragment2 = count2.getEGDSTravelerStepInputFragment()) != null) {
                        max = eGDSTravelerStepInputFragment2.getMax();
                    }
                } else {
                    max = 0;
                }
                eGDSTravelerStepInputFragmentM192889a = eGDSTravelerStepInputFragment.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment.max : max, (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment.min : null, (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment.value : 0);
            }
            eGDSTravelerInfantFragmentM192704b = EGDSTravelerInfantFragment.m192704b(infantsInSeat2, null, null, new EGDSTravelerInfantFragment.Count(str, eGDSTravelerStepInputFragmentM192889a), 3, null);
        }
        value.m218941h(eGDSTravelerInfantFragmentM192704b);
    }

    /* renamed from: d4 */
    public final void m234398d4(@NotNull EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
        Intrinsics.checkNotNullParameter(eGDSTravelerInfantFragment, "eGDSTravelerInfantFragment");
        InterfaceC53449i1<DealsTravelerSelectionCallback> interfaceC53449i1 = this._basicData;
        interfaceC53449i1.setValue(DealsTravelerSelectionCallback.m218934b(interfaceC53449i1.getValue(), null, null, eGDSTravelerInfantFragment, null, null, 27, null));
        if (m234408y3() == 0) {
            this.isButtonClicked = false;
        }
        if (this.isExcludeInfantsMode) {
            m234396b4();
        }
        m234403t3();
    }

    /* renamed from: e4 */
    public final void m234399e4(@NotNull EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
        Intrinsics.checkNotNullParameter(eGDSTravelerInfantFragment, "eGDSTravelerInfantFragment");
        InterfaceC53449i1<DealsTravelerSelectionCallback> interfaceC53449i1 = this._basicData;
        interfaceC53449i1.setValue(DealsTravelerSelectionCallback.m218934b(interfaceC53449i1.getValue(), null, null, null, eGDSTravelerInfantFragment, null, 23, null));
        if (m234408y3() == 0) {
            this.isButtonClicked = false;
        }
        if (this.isExcludeInfantsMode) {
            m234397c4();
        }
        m234403t3();
    }

    /* renamed from: q3 */
    public final void m234400q3(EGDSTravelerChildAgeSelectFragment selector, ArrayList<Option> selectedAges, ArrayList<String> selectedAgesError) {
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

    /* renamed from: r3 */
    public final void m234401r3() {
        this.isButtonClicked = true;
        InterfaceC74590v interfaceC74590v = this.tracking;
        EgdsButton.Analytics analytics = this.basicTravelerSelector.getCloseButton().getEgdsButton().getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
    }

    /* renamed from: s3 */
    public final void m234402s3() {
        this.isButtonClicked = true;
        InterfaceC74590v interfaceC74590v = this.tracking;
        EgdsButton.Analytics analytics = this.basicTravelerSelector.getDoneButton().getEgdsButton().getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
    }

    /* renamed from: t3 */
    public final boolean m234403t3() {
        ValidationCallback validationCallbackM234367P3 = m234367P3(this, false, 1, null);
        ValidationCallback validationCallbackM234407x3 = this.isButtonClicked ? m234407x3() : new ValidationCallback(false, null, null, 7, null);
        ValidationCallback validationCallbackM234383N3 = m234383N3();
        ValidationCallback validationCallbackM234382M3 = m234382M3();
        if (validationCallbackM234367P3.getShowValidationError() || validationCallbackM234407x3.getShowValidationError() || validationCallbackM234383N3.getShowValidationError() || validationCallbackM234382M3.getShowValidationError()) {
            if (!this._validationErrorSummary.getValue().getShowValidationError()) {
                m234391W3();
            }
            if (validationCallbackM234407x3.getShowValidationError()) {
                m234395a4();
                this._validationErrorSummary.setValue(validationCallbackM234407x3);
            } else if (validationCallbackM234367P3.getShowValidationError()) {
                this._validationErrorSummary.setValue(validationCallbackM234367P3);
            } else if (validationCallbackM234383N3.getShowValidationError()) {
                this._validationErrorSummary.setValue(validationCallbackM234383N3);
            } else if (validationCallbackM234382M3.getShowValidationError()) {
                this._validationErrorSummary.setValue(validationCallbackM234382M3);
            }
        } else {
            this._validationErrorSummary.setValue(new ValidationCallback(false, null, null, 7, null));
        }
        return (validationCallbackM234367P3.getShowValidationError() || validationCallbackM234407x3.getShowValidationError() || validationCallbackM234383N3.getShowValidationError() || validationCallbackM234382M3.getShowValidationError()) ? false : true;
    }

    /* renamed from: u3 */
    public final ValidationCallback m234404u3(EGDSTravelersInputValidationFragment validationFragment, int errorCount) {
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
        EGDSErrorSummaryFragment.HeadingTemplate headingTemplate;
        EgdsLocalizedText egdsLocalizedText;
        EgdsCardinalLocalizedText egdsCardinalLocalizedText;
        List<EgdsCardinalLocalizedText.Template> listM88236e;
        String strM130407J;
        Object next;
        CardinalTemplate cardinalTemplate;
        String template;
        ValidationCallback validationCallback = new ValidationCallback(false, null, null, 7, null);
        EGDSTravelersInputValidationFragment.ErrorSummary errorSummary = validationFragment.getErrorSummary();
        if (errorSummary == null || (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) == null || (headingTemplate = eGDSErrorSummaryFragment.getHeadingTemplate()) == null || (egdsLocalizedText = headingTemplate.getEgdsLocalizedText()) == null || (egdsCardinalLocalizedText = egdsLocalizedText.getEgdsCardinalLocalizedText()) == null || (listM88236e = egdsCardinalLocalizedText.m88236e()) == null) {
            return validationCallback;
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
        return new ValidationCallback(true, strM130407J, nr0.f196547g);
    }

    @NotNull
    /* renamed from: v3 */
    public final EGDSBasicTravelerSelectorFragment m234405v3() {
        return EGDSBasicTravelerSelectorFragment.m192685b(this.basicTravelerSelector, null, null, null, null, m234379J3(this._basicData.getValue()), null, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null);
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC53426d3<DealsTravelerSelectionCallback> m234406w3() {
        return this.basicData;
    }

    /* renamed from: x3 */
    public final ValidationCallback m234407x3() {
        List<EGDSBasicTravelerSelectorFragment.Validation> listM192693i;
        Object obj;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment;
        ValidationCallback validationCallback = new ValidationCallback(false, null, null, 7, null);
        int iM234408y3 = m234408y3();
        if (iM234408y3 != 0 && (listM192693i = this.basicTravelerSelector.m192693i()) != null) {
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
                return m234404u3(eGDSTravelersInputValidationFragment, iM234408y3);
            }
        }
        return validationCallback;
    }

    /* renamed from: y3 */
    public final int m234408y3() {
        List<EGDSTravelerInfantFragment.Age> listM192707d;
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        EGDSTravelerChildAgeSelectFragment.Option option;
        EGDSBasicOptionFragment eGDSBasicOptionFragment;
        List<EGDSTravelerInfantFragment.Age> listM192707d2;
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e2;
        EGDSTravelerChildAgeSelectFragment.Option option2;
        EGDSBasicOptionFragment eGDSBasicOptionFragment2;
        List<EGDSTravelerChildrenFragment.Age> listM192645d;
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e3;
        EGDSTravelerChildAgeSelectFragment.Option option3;
        EGDSBasicOptionFragment eGDSBasicOptionFragment3;
        ArrayList arrayList = new ArrayList();
        EGDSTravelerChildrenFragment children = this._basicData.getValue().getChildren();
        if (children != null && (listM192645d = children.m192645d()) != null) {
            Iterator<T> it = listM192645d.iterator();
            while (it.hasNext()) {
                EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = ((EGDSTravelerChildrenFragment.Age) it.next()).getEGDSTravelerChildAgeSelectFragment();
                if (eGDSTravelerChildAgeSelectFragment != null && (listM192924e3 = eGDSTravelerChildAgeSelectFragment.m192924e()) != null && (option3 = (EGDSTravelerChildAgeSelectFragment.Option) CollectionsKt.m123365x0(listM192924e3, 0)) != null && (eGDSBasicOptionFragment3 = option3.getEGDSBasicOptionFragment()) != null) {
                    arrayList.add(eGDSBasicOptionFragment3.getValue());
                }
            }
        }
        EGDSTravelerInfantFragment infantsInSeat = this._basicData.getValue().getInfantsInSeat();
        if (infantsInSeat != null && (listM192707d2 = infantsInSeat.m192707d()) != null) {
            Iterator<T> it4 = listM192707d2.iterator();
            while (it4.hasNext()) {
                EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment2 = ((EGDSTravelerInfantFragment.Age) it4.next()).getEGDSTravelerChildAgeSelectFragment();
                if (eGDSTravelerChildAgeSelectFragment2 != null && (listM192924e2 = eGDSTravelerChildAgeSelectFragment2.m192924e()) != null && (option2 = (EGDSTravelerChildAgeSelectFragment.Option) CollectionsKt.m123365x0(listM192924e2, 0)) != null && (eGDSBasicOptionFragment2 = option2.getEGDSBasicOptionFragment()) != null) {
                    arrayList.add(eGDSBasicOptionFragment2.getValue());
                }
            }
        }
        EGDSTravelerInfantFragment infantsOnLap = this._basicData.getValue().getInfantsOnLap();
        if (infantsOnLap != null && (listM192707d = infantsOnLap.m192707d()) != null) {
            Iterator<T> it5 = listM192707d.iterator();
            while (it5.hasNext()) {
                EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment3 = ((EGDSTravelerInfantFragment.Age) it5.next()).getEGDSTravelerChildAgeSelectFragment();
                if (eGDSTravelerChildAgeSelectFragment3 != null && (listM192924e = eGDSTravelerChildAgeSelectFragment3.m192924e()) != null && (option = (EGDSTravelerChildAgeSelectFragment.Option) CollectionsKt.m123365x0(listM192924e, 0)) != null && (eGDSBasicOptionFragment = option.getEGDSBasicOptionFragment()) != null) {
                    arrayList.add(eGDSBasicOptionFragment.getValue());
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (Intrinsics.m123810e((String) obj, "default")) {
                arrayList2.add(obj);
            }
        }
        return arrayList2.size();
    }

    /* renamed from: z3 */
    public final EGDSTravelerChildrenFragment m234409z3(EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, int value, ArrayList<String> selectedAgesError, ArrayList<Option> selectedAges) {
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = eGDSTravelerChildrenFragment.getCount().getEGDSTravelerStepInputFragment();
        return new EGDSTravelerChildrenFragment(eGDSTravelerChildrenFragment.getAgeTemplate(), m234389U3(selectedAges, selectedAgesError), new EGDSTravelerChildrenFragment.Count("", m234371B3(eGDSTravelerStepInputFragment, value)));
    }

    public C74373a(@NotNull EGDSBasicTravelerSelectorFragment basicTravelerSelector, @NotNull InterfaceC74590v tracking, boolean z14, boolean z15) {
        EGDSTravelersFragment.InfantsOnLap infantsOnLap;
        EGDSTravelersFragment.InfantsInSeat infantsInSeat;
        EGDSTravelersFragment.Children children;
        EGDSTravelersFragment.Adults adults;
        Intrinsics.checkNotNullParameter(basicTravelerSelector, "basicTravelerSelector");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.basicTravelerSelector = basicTravelerSelector;
        this.tracking = tracking;
        this.isExcludeInfantsMode = z14;
        this.showErrorForMaxTraveler = z15;
        InterfaceC53449i1<DealsTravelerSelectionCallback> interfaceC53449i1M167685f = C53513x2.m167685f(new DealsTravelerSelectionCallback(null, null, null, null, null, 31, null), null, 2, null);
        this._basicData = interfaceC53449i1M167685f;
        this.basicData = interfaceC53449i1M167685f;
        InterfaceC53449i1<ValidationCallback> interfaceC53449i1M167685f2 = C53513x2.m167685f(new ValidationCallback(false, null, null, 7, null), null, 2, null);
        this._validationErrorSummary = interfaceC53449i1M167685f2;
        this.validationErrorSummary = interfaceC53449i1M167685f2;
        this.errorFocusRequest = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        EGDSBasicTravelerSelectorFragment.Travelers travelers = basicTravelerSelector.getTravelers();
        EGDSTravelersFragment eGDSTravelersFragment = travelers != null ? travelers.getEGDSTravelersFragment() : null;
        interfaceC53449i1M167685f.setValue(new DealsTravelerSelectionCallback((eGDSTravelersFragment == null || (adults = eGDSTravelersFragment.getAdults()) == null) ? null : adults.getEGDSTravelerStepInputFragment(), (eGDSTravelersFragment == null || (children = eGDSTravelersFragment.getChildren()) == null) ? null : children.getEGDSTravelerChildrenFragment(), (eGDSTravelersFragment == null || (infantsInSeat = eGDSTravelersFragment.getInfantsInSeat()) == null) ? null : infantsInSeat.getEGDSTravelerInfantFragment(), (eGDSTravelersFragment == null || (infantsOnLap = eGDSTravelersFragment.getInfantsOnLap()) == null) ? null : infantsOnLap.getEGDSTravelerInfantFragment(), eGDSTravelersFragment != null ? eGDSTravelersFragment.getTravelerNote() : null));
        m234396b4();
        m234397c4();
        m234386R3();
    }
}

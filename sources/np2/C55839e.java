package np2;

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
import kotlin.collections.C41062e;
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
import kp2.BasicSelectionCallback;
import kp2.C41472b0;
import l10.ClientSideImpressionEventAnalyticsFragment;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSInputValidationFragment;
import l10.EGDSTravelersInputValidationFragment;
import md0.kl0;
import md0.kr2;
import md0.nr0;
import md0.vr0;
import mp2.ValidationCallback;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicOptionFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;
import ro2.C65767a;
import s72.C68042r;
import sb3.Option;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yp2.C85872a;
import yp2.C85879h;

/* compiled from: BasicSelectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0017J\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b(\u0010'J\u0015\u0010+\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0002¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0011H\u0002¢\u0006\u0004\b2\u0010\u0017J\u000f\u00103\u001a\u00020\u0011H\u0002¢\u0006\u0004\b3\u0010\u0017JM\u0010;\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u0001042\u001a\u00109\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010706j\n\u0012\u0006\u0012\u0004\u0018\u000107`82\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020/06j\b\u0012\u0004\u0012\u00020/`8H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0011H\u0002¢\u0006\u0004\b=\u0010\u0017J\u000f\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010C\u001a\u00020B2\b\b\u0002\u0010A\u001a\u00020\u0006H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020BH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0011H\u0002¢\u0006\u0004\bG\u0010\u0017J\u001f\u0010K\u001a\u00020B2\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020>H\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020BH\u0002¢\u0006\u0004\bM\u0010FJ\u000f\u0010N\u001a\u00020BH\u0002¢\u0006\u0004\bN\u0010FJ\u000f\u0010O\u001a\u00020>H\u0002¢\u0006\u0004\bO\u0010@J\u000f\u0010P\u001a\u00020>H\u0002¢\u0006\u0004\bP\u0010@J\u000f\u0010Q\u001a\u00020>H\u0002¢\u0006\u0004\bQ\u0010@J\u0017\u0010S\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\u0006H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0011H\u0002¢\u0006\u0004\bU\u0010\u0017J\u000f\u0010V\u001a\u00020\u0011H\u0002¢\u0006\u0004\bV\u0010\u0017J\u0011\u0010W\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bW\u0010XJ\u0011\u0010Y\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bY\u0010XJ\u0017\u0010]\u001a\u00020\\2\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b]\u0010^JW\u0010`\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010_\u001a\u00020>2\u0018\b\u0002\u0010:\u001a\u0012\u0012\u0004\u0012\u00020/06j\b\u0012\u0004\u0012\u00020/`82\u001c\b\u0002\u00109\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010706j\n\u0012\u0006\u0012\u0004\u0018\u000107`8H\u0002¢\u0006\u0004\b`\u0010aJW\u0010c\u001a\u00020$2\u0006\u0010b\u001a\u00020$2\u0006\u0010_\u001a\u00020>2\u0018\b\u0002\u0010:\u001a\u0012\u0012\u0004\u0012\u00020/06j\b\u0012\u0004\u0012\u00020/`82\u001c\b\u0002\u00109\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010706j\n\u0012\u0006\u0012\u0004\u0018\u000107`8H\u0002¢\u0006\u0004\bc\u0010dJ!\u0010f\u001a\u00020\u001b2\b\u0010e\u001a\u0004\u0018\u00010\u001b2\u0006\u0010_\u001a\u00020>H\u0002¢\u0006\u0004\bf\u0010gJI\u0010j\u001a\b\u0012\u0004\u0012\u00020i0h2\u001a\u00109\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010706j\n\u0012\u0006\u0012\u0004\u0018\u000107`82\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020/06j\b\u0012\u0004\u0012\u00020/`8H\u0002¢\u0006\u0004\bj\u0010kJI\u0010m\u001a\b\u0012\u0004\u0012\u00020l0h2\u001a\u00109\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010706j\n\u0012\u0006\u0012\u0004\u0018\u000107`82\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020/06j\b\u0012\u0004\u0012\u00020/`8H\u0002¢\u0006\u0004\bm\u0010kR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010sR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020Z0y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R \u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020Z0}8\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020B0y8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010{R!\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020B0}8\u0006¢\u0006\u000f\n\u0005\b\u0085\u0001\u0010\u007f\u001a\u0006\b\u0086\u0001\u0010\u0081\u0001R0\u0010\u008c\u0001\u001a\u00020\u00062\u0007\u0010\u0088\u0001\u001a\u00020\u00068F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010{\u001a\u0005\b\u008a\u0001\u0010\u0015\"\u0005\b\u008b\u0001\u0010TR\u0018\u0010\u008e\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010s¨\u0006\u008f\u0001"}, m122960d2 = {"Lnp2/e;", "Landroidx/lifecycle/d1;", "Lq10/i;", "basicTravelerSelector", "Ltz2/v;", "tracking", "", "isExcludeInfantsMode", "showErrorForMaxTraveler", "Lro2/a;", "cabinClass", "<init>", "(Lq10/i;Ltz2/v;ZZLro2/a;)V", "Lnp2/c;", "J3", "()Lnp2/c;", "savableState", "", "U3", "(Lnp2/c;)V", "t3", "()Z", "s3", "()V", "r3", "Z3", "T3", "Lq10/w0;", "eGDSTravelerStepInputFragment", "checkMaxTraveler", "a4", "(Lq10/w0;Z)V", "Lq10/d0;", "eGDSTravelerChildrenFragment", "b4", "(Lq10/d0;Z)V", "Lq10/i0;", "eGDSTravelerInfantFragment", "f4", "(Lq10/i0;)V", "g4", "Lw1/a;", "it", "h4", "(Lw1/a;)V", "v3", "()Lq10/i;", "", "B3", "()Ljava/lang/String;", "S3", "c4", "Lq10/z;", "selector", "Ljava/util/ArrayList;", "Lsb3/t;", "Lkotlin/collections/ArrayList;", "selectedAges", "selectedAgesError", "q3", "(Lq10/z;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "Y3", "", "L3", "()I", "isInit", "Lmp2/e;", "P3", "(Z)Lmp2/e;", "y3", "()Lmp2/e;", "M3", "Ll10/n1;", "validationFragment", "errorCount", "u3", "(Ll10/n1;I)Lmp2/e;", "N3", "O3", "z3", "G3", "I3", "isPetChecked", "i4", "(Z)V", "d4", "e4", "H3", "()Ljava/lang/Integer;", "F3", "Lkp2/a;", "updateCallback", "Lq10/i$c;", "K3", "(Lkp2/a;)Lq10/i$c;", "value", "A3", "(Lq10/d0;ILjava/util/ArrayList;Ljava/util/ArrayList;)Lq10/d0;", "infantFragment", "E3", "(Lq10/i0;ILjava/util/ArrayList;Ljava/util/ArrayList;)Lq10/i0;", "inputField", "C3", "(Lq10/w0;I)Lq10/w0;", "", "Lq10/d0$a;", "W3", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)Ljava/util/List;", "Lq10/i0$a;", "X3", "d", "Lq10/i;", "e", "Ltz2/v;", PhoneLaunchActivity.TAG, "Z", "g", "h", "Lro2/a;", "x3", "()Lro2/a;", "Ln0/i1;", "i", "Ln0/i1;", "_basicData", "Ln0/d3;", "j", "Ln0/d3;", "w3", "()Ln0/d3;", "basicData", "k", "_validationErrorSummary", "l", "R3", "validationErrorSummary", "<set-?>", "m", "D3", "V3", "errorFocusRequest", "n", "isButtonClicked", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: np2.e */
/* loaded from: classes2.dex */
public final class C55839e extends AbstractC4086d1 {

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
    public final C65767a cabinClass;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<BasicSelectionCallback> _basicData;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<BasicSelectionCallback> basicData;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<ValidationCallback> _validationErrorSummary;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<ValidationCallback> validationErrorSummary;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 errorFocusRequest;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isButtonClicked;

    /* compiled from: BasicSelectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.viewmodel.BasicSelectionViewModel$trackErrorSummaryImpressionEvent$1", m123675f = "BasicSelectionViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: np2.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f221466d;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C55839e.this.new a(continuation);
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
            if (this.f221466d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<EGDSBasicTravelerSelectorFragment.Validation> listM192693i = C55839e.this.basicTravelerSelector.m192693i();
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
                    InterfaceC74590v interfaceC74590v = C55839e.this.tracking;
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

    public /* synthetic */ C55839e(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, InterfaceC74590v interfaceC74590v, boolean z14, boolean z15, C65767a c65767a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(eGDSBasicTravelerSelectorFragment, interfaceC74590v, (i14 & 4) != 0 ? true : z14, (i14 & 8) != 0 ? true : z15, (i14 & 16) != 0 ? null : c65767a);
    }

    /* renamed from: A3 */
    private final EGDSTravelerChildrenFragment m174148A3(EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, int value, ArrayList<String> selectedAgesError, ArrayList<Option> selectedAges) {
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = eGDSTravelerChildrenFragment.getCount().getEGDSTravelerStepInputFragment();
        return new EGDSTravelerChildrenFragment(eGDSTravelerChildrenFragment.getAgeTemplate(), m174160W3(selectedAges, selectedAgesError), new EGDSTravelerChildrenFragment.Count("", m174149C3(eGDSTravelerStepInputFragment, value)));
    }

    /* renamed from: C3 */
    private final EGDSTravelerStepInputFragment m174149C3(EGDSTravelerStepInputFragment inputField, int value) {
        String decreaseText = inputField != null ? inputField.getDecreaseText() : null;
        String increaseText = inputField != null ? inputField.getIncreaseText() : null;
        String key = inputField != null ? inputField.getKey() : null;
        String label = inputField != null ? inputField.getLabel() : null;
        Intrinsics.m123812g(label);
        return new EGDSTravelerStepInputFragment(inputField.getDecreaseAnalytics(), decreaseText, inputField.getDecreaseTextTemplate(), inputField.getEgdsElementId(), inputField.getIncreaseAnalytics(), increaseText, inputField.getIncreaseTextTemplate(), key, label, inputField.getMax(), inputField.getMin(), inputField.getStep(), inputField.getSubLabel(), value);
    }

    /* renamed from: E3 */
    private final EGDSTravelerInfantFragment m174150E3(EGDSTravelerInfantFragment infantFragment, int value, ArrayList<String> selectedAgesError, ArrayList<Option> selectedAges) {
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = infantFragment.getCount().getEGDSTravelerStepInputFragment();
        return new EGDSTravelerInfantFragment(infantFragment.getAgeTemplate(), m174161X3(selectedAges, selectedAgesError), new EGDSTravelerInfantFragment.Count("", m174149C3(eGDSTravelerStepInputFragment, value)));
    }

    /* renamed from: F3 */
    private final Integer m174151F3() {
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
    private final int m174152G3() {
        EGDSTravelerInfantFragment infantsInSeat = this._basicData.getValue().getInfantsInSeat();
        return C85872a.m269599g(infantsInSeat != null ? C85879h.m269642N(infantsInSeat) : null);
    }

    /* renamed from: H3 */
    private final Integer m174153H3() {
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
    private final int m174154I3() {
        EGDSTravelerInfantFragment infantsOnLap = this._basicData.getValue().getInfantsOnLap();
        return C85872a.m269599g(infantsOnLap != null ? C85879h.m269642N(infantsOnLap) : null);
    }

    /* renamed from: L3 */
    private final int m174155L3() {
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

    /* renamed from: M3 */
    private final void m174156M3() {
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
            validationCallback = m174155L3() >= (maxCount != null ? maxCount.intValue() : Integer.MAX_VALUE) ? new ValidationCallback(true, null, nr0.f196550j, 2, null) : new ValidationCallback(false, null, null, 7, null);
        }
        this._validationErrorSummary.setValue(validationCallback);
    }

    /* renamed from: Q3 */
    public static /* synthetic */ ValidationCallback m174157Q3(C55839e c55839e, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return c55839e.m174177P3(z14);
    }

    /* renamed from: S3 */
    private final void m174158S3() {
        boolean z14 = this.showErrorForMaxTraveler;
        if (z14) {
            this._validationErrorSummary.setValue(m174177P3(true));
        } else {
            if (z14) {
                throw new NoWhenBranchMatchedException();
            }
            m174156M3();
        }
    }

    /* renamed from: V3 */
    private final void m174159V3(boolean z14) {
        this.errorFocusRequest.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: W3 */
    private final List<EGDSTravelerChildrenFragment.Age> m174160W3(ArrayList<Option> selectedAges, ArrayList<String> selectedAgesError) {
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

    /* renamed from: X3 */
    private final List<EGDSTravelerInfantFragment.Age> m174161X3(ArrayList<Option> selectedAges, ArrayList<String> selectedAgesError) {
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

    /* renamed from: Y3 */
    private final void m174162Y3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    /* renamed from: c4 */
    private final void m174163c4() {
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM174148A3;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM174150E3;
        EGDSTravelerInfantFragment.Count count;
        List<EGDSTravelerInfantFragment.Age> listM192707d;
        EGDSTravelerInfantFragment.Count count2;
        EGDSTravelerChildrenFragment.Count count3;
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<Option> arrayList2 = new ArrayList<>();
        EGDSTravelerChildrenFragment children = this._basicData.getValue().getChildren();
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM174150E32 = null;
        eGDSTravelerStepInputFragment = null;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = null;
        if (children != null) {
            Iterator<T> it = children.m192645d().iterator();
            while (it.hasNext()) {
                m174169q3(((EGDSTravelerChildrenFragment.Age) it.next()).getEGDSTravelerChildAgeSelectFragment(), arrayList2, arrayList);
            }
            EGDSTravelerChildrenFragment children2 = this._basicData.getValue().getChildren();
            Intrinsics.m123812g(children2);
            EGDSTravelerChildrenFragment children3 = this._basicData.getValue().getChildren();
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment2 = (children3 == null || (count3 = children3.getCount()) == null) ? null : count3.getEGDSTravelerStepInputFragment();
            Intrinsics.m123812g(eGDSTravelerStepInputFragment2);
            eGDSTravelerChildrenFragmentM174148A3 = m174148A3(children2, eGDSTravelerStepInputFragment2.getValue(), arrayList, arrayList2);
        } else {
            eGDSTravelerChildrenFragmentM174148A3 = null;
        }
        arrayList.clear();
        arrayList2.clear();
        EGDSTravelerInfantFragment infantsInSeat = this._basicData.getValue().getInfantsInSeat();
        if (infantsInSeat != null) {
            Iterator<T> it4 = infantsInSeat.m192707d().iterator();
            while (it4.hasNext()) {
                m174169q3(((EGDSTravelerInfantFragment.Age) it4.next()).getEGDSTravelerChildAgeSelectFragment(), arrayList2, arrayList);
            }
            EGDSTravelerInfantFragment infantsInSeat2 = this._basicData.getValue().getInfantsInSeat();
            Intrinsics.m123812g(infantsInSeat2);
            EGDSTravelerInfantFragment infantsInSeat3 = this._basicData.getValue().getInfantsInSeat();
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment3 = (infantsInSeat3 == null || (count2 = infantsInSeat3.getCount()) == null) ? null : count2.getEGDSTravelerStepInputFragment();
            Intrinsics.m123812g(eGDSTravelerStepInputFragment3);
            eGDSTravelerInfantFragmentM174150E3 = m174150E3(infantsInSeat2, eGDSTravelerStepInputFragment3.getValue(), arrayList, arrayList2);
        } else {
            eGDSTravelerInfantFragmentM174150E3 = null;
        }
        arrayList.clear();
        arrayList2.clear();
        EGDSTravelerInfantFragment infantsOnLap = this._basicData.getValue().getInfantsOnLap();
        if (infantsOnLap != null && (listM192707d = infantsOnLap.m192707d()) != null) {
            Iterator<T> it5 = listM192707d.iterator();
            while (it5.hasNext()) {
                m174169q3(((EGDSTravelerInfantFragment.Age) it5.next()).getEGDSTravelerChildAgeSelectFragment(), arrayList2, arrayList);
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
            eGDSTravelerInfantFragmentM174150E32 = m174150E3(infantsOnLap2, eGDSTravelerStepInputFragment.getValue(), arrayList, arrayList2);
        }
        InterfaceC53449i1<BasicSelectionCallback> interfaceC53449i1 = this._basicData;
        interfaceC53449i1.setValue(BasicSelectionCallback.m130704b(interfaceC53449i1.getValue(), null, eGDSTravelerChildrenFragmentM174148A3, eGDSTravelerInfantFragmentM174150E3, eGDSTravelerInfantFragmentM174150E32, null, null, 49, null));
    }

    /* renamed from: d4 */
    private final void m174164d4() {
        String str;
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        EGDSTravelerInfantFragment.Count count2;
        BasicSelectionCallback value = this._basicData.getValue();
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
                eGDSTravelerStepInputFragmentM192889a = eGDSTravelerStepInputFragment.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment.max : m174152G3() == 0 ? m174153H3() : 0, (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment.min : null, (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment.value : 0);
            }
            eGDSTravelerInfantFragmentM192704b = EGDSTravelerInfantFragment.m192704b(infantsOnLap, null, null, new EGDSTravelerInfantFragment.Count(str, eGDSTravelerStepInputFragmentM192889a), 3, null);
        }
        value.m130713j(eGDSTravelerInfantFragmentM192704b);
    }

    /* renamed from: e4 */
    private final void m174165e4() {
        String str;
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.InfantsInSeat infantsInSeat;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment;
        EGDSTravelerInfantFragment.Count count2;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment2;
        EGDSTravelerInfantFragment.Count count3;
        BasicSelectionCallback value = this._basicData.getValue();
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
                if (m174154I3() == 0) {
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
        value.m130712i(eGDSTravelerInfantFragmentM192704b);
    }

    /* renamed from: i4 */
    private final void m174166i4(boolean isPetChecked) {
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

    /* renamed from: q3 */
    private final void m174169q3(EGDSTravelerChildAgeSelectFragment selector, ArrayList<Option> selectedAges, ArrayList<String> selectedAgesError) {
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

    /* renamed from: z3 */
    private final int m174170z3() {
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
            String str = (String) obj;
            if (Intrinsics.m123810e(str, "default") || Intrinsics.m123810e(str, "default")) {
                arrayList2.add(obj);
            }
        }
        return arrayList2.size();
    }

    /* renamed from: B3 */
    public final String m174171B3() {
        return this.basicTravelerSelector.getDoneButton().getEgdsButton().getPrimary();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D3 */
    public final boolean m174172D3() {
        return ((Boolean) this.errorFocusRequest.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: J3 */
    public final BasicSelectionVMSavableState m174173J3() {
        return new BasicSelectionVMSavableState(this.basicData.getValue(), this.isButtonClicked);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K3 */
    public final EGDSBasicTravelerSelectorFragment.Travelers m174174K3(BasicSelectionCallback updateCallback) {
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM192704b;
        String str;
        EGDSTravelerInfantFragment.Count count;
        String str2;
        EGDSTravelerInfantFragment.Count count2;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        EGDSTravelerInfantFragment.Count count3;
        EGDSTravelersFragment.Adults adults = new EGDSTravelersFragment.Adults("", updateCallback.getAdults());
        EGDSTravelersFragment.Children children = new EGDSTravelersFragment.Children("", updateCallback.getChildren());
        EGDSTravelerInfantFragment infantsInSeat = updateCallback.getInfantsInSeat();
        if (infantsInSeat != null) {
            EGDSTravelerInfantFragment infantsInSeat2 = updateCallback.getInfantsInSeat();
            if (infantsInSeat2 == null || (count3 = infantsInSeat2.getCount()) == null || (str2 = count3.get__typename()) == null) {
                str2 = "";
            }
            EGDSTravelerInfantFragment infantsInSeat3 = updateCallback.getInfantsInSeat();
            eGDSTravelerInfantFragmentM192704b = EGDSTravelerInfantFragment.m192704b(infantsInSeat, null, null, new EGDSTravelerInfantFragment.Count(str2, (infantsInSeat3 == null || (count2 = infantsInSeat3.getCount()) == null || (eGDSTravelerStepInputFragment = count2.getEGDSTravelerStepInputFragment()) == null) ? null : eGDSTravelerStepInputFragment.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment.max : m174151F3(), (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment.min : null, (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment.value : 0)), 3, null);
        } else {
            eGDSTravelerInfantFragmentM192704b = null;
        }
        EGDSTravelersFragment.InfantsInSeat infantsInSeat4 = new EGDSTravelersFragment.InfantsInSeat("", eGDSTravelerInfantFragmentM192704b);
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment = null;
        EGDSTravelerInfantFragment infantsOnLap = updateCallback.getInfantsOnLap();
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM192704b2 = eGDSTravelerInfantFragment;
        if (infantsOnLap != null) {
            EGDSTravelerInfantFragment infantsOnLap2 = updateCallback.getInfantsOnLap();
            if (infantsOnLap2 == null || (count = infantsOnLap2.getCount()) == null || (str = count.get__typename()) == null) {
                str = "";
            }
            EGDSTravelerInfantFragment infantsOnLap3 = updateCallback.getInfantsOnLap();
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragmentM192889a = eGDSTravelerInfantFragment;
            if (infantsOnLap3 != null) {
                EGDSTravelerInfantFragment.Count count4 = infantsOnLap3.getCount();
                eGDSTravelerStepInputFragmentM192889a = eGDSTravelerInfantFragment;
                if (count4 != null) {
                    EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment2 = count4.getEGDSTravelerStepInputFragment();
                    eGDSTravelerStepInputFragmentM192889a = eGDSTravelerInfantFragment;
                    if (eGDSTravelerStepInputFragment2 != null) {
                        eGDSTravelerStepInputFragmentM192889a = eGDSTravelerStepInputFragment2.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment2.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment2.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment2.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment2.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment2.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment2.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment2.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment2.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment2.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment2.max : m174153H3(), (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment2.min : null, (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment2.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment2.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment2.value : 0);
                    }
                }
            }
            eGDSTravelerInfantFragmentM192704b2 = EGDSTravelerInfantFragment.m192704b(infantsOnLap, null, null, new EGDSTravelerInfantFragment.Count(str, eGDSTravelerStepInputFragmentM192889a), 3, null);
        }
        return new EGDSBasicTravelerSelectorFragment.Travelers("", new EGDSTravelersFragment(adults, children, infantsInSeat4, new EGDSTravelersFragment.InfantsOnLap("", eGDSTravelerInfantFragmentM192704b2), new EGDSTravelersFragment.Pets("", updateCallback.getPets()), updateCallback.getTravelerNote()));
    }

    /* renamed from: N3 */
    public final ValidationCallback m174175N3() {
        return C41472b0.m130795b(C85879h.m269677z(this.basicTravelerSelector), C41062e.m123518e(this._basicData.getValue().getAdults()), C41062e.m123518e(this._basicData.getValue().getChildren()), C41062e.m123518e(this._basicData.getValue().getInfantsInSeat()));
    }

    /* renamed from: O3 */
    public final ValidationCallback m174176O3() {
        return C41472b0.m130796c(C85879h.m269630B(this.basicTravelerSelector), C41062e.m123518e(this._basicData.getValue().getAdults()), C41062e.m123518e(this._basicData.getValue().getChildren()), C41062e.m123518e(this._basicData.getValue().getInfantsOnLap()));
    }

    /* renamed from: P3 */
    public final ValidationCallback m174177P3(boolean isInit) {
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
                    if (m174155L3() >= iIntValue) {
                        return new ValidationCallback(false, eGDSTravelersInputValidationFragment.getErrorMessage(), nr0.f196550j);
                    }
                } else if (m174155L3() > iIntValue) {
                    return new ValidationCallback(true, eGDSTravelersInputValidationFragment.getErrorMessage(), nr0.f196550j);
                }
            }
        }
        return validationCallback;
    }

    @NotNull
    /* renamed from: R3 */
    public final InterfaceC53426d3<ValidationCallback> m174178R3() {
        return this.validationErrorSummary;
    }

    /* renamed from: T3 */
    public final void m174179T3() {
        m174159V3(false);
    }

    /* renamed from: U3 */
    public final void m174180U3(@NotNull BasicSelectionVMSavableState savableState) {
        Intrinsics.checkNotNullParameter(savableState, "savableState");
        this._basicData.setValue(savableState.getBasicData());
        boolean isButtonClicked = savableState.getIsButtonClicked();
        this.isButtonClicked = isButtonClicked;
        if (isButtonClicked) {
            m174189t3();
        }
    }

    /* renamed from: Z3 */
    public final void m174181Z3() {
        m174159V3(true);
    }

    /* renamed from: a4 */
    public final void m174182a4(@NotNull EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, boolean checkMaxTraveler) {
        Intrinsics.checkNotNullParameter(eGDSTravelerStepInputFragment, "eGDSTravelerStepInputFragment");
        InterfaceC53449i1<BasicSelectionCallback> interfaceC53449i1 = this._basicData;
        interfaceC53449i1.setValue(BasicSelectionCallback.m130704b(interfaceC53449i1.getValue(), eGDSTravelerStepInputFragment, null, null, null, null, null, 62, null));
        m174189t3();
        if (checkMaxTraveler) {
            m174156M3();
        }
    }

    /* renamed from: b4 */
    public final void m174183b4(@NotNull EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, boolean checkMaxTraveler) {
        Intrinsics.checkNotNullParameter(eGDSTravelerChildrenFragment, "eGDSTravelerChildrenFragment");
        InterfaceC53449i1<BasicSelectionCallback> interfaceC53449i1 = this._basicData;
        interfaceC53449i1.setValue(BasicSelectionCallback.m130704b(interfaceC53449i1.getValue(), null, eGDSTravelerChildrenFragment, null, null, null, null, 61, null));
        if (m174170z3() == 0) {
            this.isButtonClicked = false;
        }
        m174189t3();
        if (checkMaxTraveler) {
            m174156M3();
        }
    }

    /* renamed from: f4 */
    public final void m174184f4(@NotNull EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
        Intrinsics.checkNotNullParameter(eGDSTravelerInfantFragment, "eGDSTravelerInfantFragment");
        InterfaceC53449i1<BasicSelectionCallback> interfaceC53449i1 = this._basicData;
        interfaceC53449i1.setValue(BasicSelectionCallback.m130704b(interfaceC53449i1.getValue(), null, null, eGDSTravelerInfantFragment, null, null, null, 59, null));
        if (m174170z3() == 0) {
            this.isButtonClicked = false;
        }
        if (this.isExcludeInfantsMode) {
            m174164d4();
        }
        m174189t3();
    }

    /* renamed from: g4 */
    public final void m174185g4(@NotNull EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
        Intrinsics.checkNotNullParameter(eGDSTravelerInfantFragment, "eGDSTravelerInfantFragment");
        InterfaceC53449i1<BasicSelectionCallback> interfaceC53449i1 = this._basicData;
        interfaceC53449i1.setValue(BasicSelectionCallback.m130704b(interfaceC53449i1.getValue(), null, null, null, eGDSTravelerInfantFragment, null, null, 55, null));
        if (m174170z3() == 0) {
            this.isButtonClicked = false;
        }
        if (this.isExcludeInfantsMode) {
            m174165e4();
        }
        m174189t3();
    }

    /* renamed from: h4 */
    public final void m174186h4(@NotNull EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        kl0 kl0Var = Intrinsics.m123810e(it.name(), "On") ? kl0.f194392g : kl0.f194394i;
        m174166i4(Intrinsics.m123810e(it.name(), "On"));
        BasicSelectionCallback value = this._basicData.getValue();
        EGDSBasicCheckBoxFragment pets = this._basicData.getValue().getPets();
        value.m130714k(pets != null ? EGDSBasicCheckBoxFragment.m192582b(pets, null, false, null, null, kl0Var, false, null, null, null, 495, null) : null);
        m174189t3();
    }

    /* renamed from: r3 */
    public final void m174187r3() {
        this.isButtonClicked = true;
        InterfaceC74590v interfaceC74590v = this.tracking;
        EgdsButton.Analytics analytics = this.basicTravelerSelector.getCloseButton().getEgdsButton().getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
    }

    /* renamed from: s3 */
    public final void m174188s3() {
        this.isButtonClicked = true;
        InterfaceC74590v interfaceC74590v = this.tracking;
        EgdsButton.Analytics analytics = this.basicTravelerSelector.getDoneButton().getEgdsButton().getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
    }

    /* renamed from: t3 */
    public final boolean m174189t3() {
        ValidationCallback validationCallbackM174157Q3 = m174157Q3(this, false, 1, null);
        ValidationCallback validationCallbackM174194y3 = this.isButtonClicked ? m174194y3() : new ValidationCallback(false, null, null, 7, null);
        ValidationCallback validationCallbackM174176O3 = m174176O3();
        ValidationCallback validationCallbackM174175N3 = m174175N3();
        if (validationCallbackM174157Q3.getShowValidationError() || validationCallbackM174194y3.getShowValidationError() || validationCallbackM174176O3.getShowValidationError() || validationCallbackM174175N3.getShowValidationError()) {
            if (!this._validationErrorSummary.getValue().getShowValidationError()) {
                m174162Y3();
            }
            if (validationCallbackM174194y3.getShowValidationError()) {
                m174163c4();
                this._validationErrorSummary.setValue(validationCallbackM174194y3);
            } else if (validationCallbackM174157Q3.getShowValidationError()) {
                this._validationErrorSummary.setValue(validationCallbackM174157Q3);
            } else if (validationCallbackM174176O3.getShowValidationError()) {
                this._validationErrorSummary.setValue(validationCallbackM174176O3);
            } else if (validationCallbackM174175N3.getShowValidationError()) {
                this._validationErrorSummary.setValue(validationCallbackM174175N3);
            }
        } else {
            this._validationErrorSummary.setValue(new ValidationCallback(false, null, null, 7, null));
        }
        return (validationCallbackM174157Q3.getShowValidationError() || validationCallbackM174194y3.getShowValidationError() || validationCallbackM174176O3.getShowValidationError() || validationCallbackM174175N3.getShowValidationError()) ? false : true;
    }

    /* renamed from: u3 */
    public final ValidationCallback m174190u3(EGDSTravelersInputValidationFragment validationFragment, int errorCount) {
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
    public final EGDSBasicTravelerSelectorFragment m174191v3() {
        return EGDSBasicTravelerSelectorFragment.m192685b(this.basicTravelerSelector, null, null, null, null, m174174K3(this._basicData.getValue()), null, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null);
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC53426d3<BasicSelectionCallback> m174192w3() {
        return this.basicData;
    }

    /* renamed from: x3, reason: from getter */
    public final C65767a getCabinClass() {
        return this.cabinClass;
    }

    /* renamed from: y3 */
    public final ValidationCallback m174194y3() {
        List<EGDSBasicTravelerSelectorFragment.Validation> listM192693i;
        Object obj;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment;
        ValidationCallback validationCallback = new ValidationCallback(false, null, null, 7, null);
        int iM174170z3 = m174170z3();
        if (iM174170z3 != 0 && (listM192693i = this.basicTravelerSelector.m192693i()) != null) {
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
                return m174190u3(eGDSTravelersInputValidationFragment, iM174170z3);
            }
        }
        return validationCallback;
    }

    public C55839e(@NotNull EGDSBasicTravelerSelectorFragment basicTravelerSelector, @NotNull InterfaceC74590v tracking, boolean z14, boolean z15, C65767a c65767a) {
        EGDSTravelersFragment.Pets pets;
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
        this.cabinClass = c65767a;
        InterfaceC53449i1<BasicSelectionCallback> interfaceC53449i1M167685f = C53513x2.m167685f(new BasicSelectionCallback(null, null, null, null, null, null, 63, null), null, 2, null);
        this._basicData = interfaceC53449i1M167685f;
        this.basicData = interfaceC53449i1M167685f;
        InterfaceC53449i1<ValidationCallback> interfaceC53449i1M167685f2 = C53513x2.m167685f(new ValidationCallback(false, null, null, 7, null), null, 2, null);
        this._validationErrorSummary = interfaceC53449i1M167685f2;
        this.validationErrorSummary = interfaceC53449i1M167685f2;
        this.errorFocusRequest = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        EGDSBasicTravelerSelectorFragment.Travelers travelers = basicTravelerSelector.getTravelers();
        EGDSTravelersFragment eGDSTravelersFragment = travelers != null ? travelers.getEGDSTravelersFragment() : null;
        interfaceC53449i1M167685f.setValue(new BasicSelectionCallback((eGDSTravelersFragment == null || (adults = eGDSTravelersFragment.getAdults()) == null) ? null : adults.getEGDSTravelerStepInputFragment(), (eGDSTravelersFragment == null || (children = eGDSTravelersFragment.getChildren()) == null) ? null : children.getEGDSTravelerChildrenFragment(), (eGDSTravelersFragment == null || (infantsInSeat = eGDSTravelersFragment.getInfantsInSeat()) == null) ? null : infantsInSeat.getEGDSTravelerInfantFragment(), (eGDSTravelersFragment == null || (infantsOnLap = eGDSTravelersFragment.getInfantsOnLap()) == null) ? null : infantsOnLap.getEGDSTravelerInfantFragment(), (eGDSTravelersFragment == null || (pets = eGDSTravelersFragment.getPets()) == null) ? null : pets.getEGDSBasicCheckBoxFragment(), eGDSTravelersFragment != null ? eGDSTravelersFragment.getTravelerNote() : null));
        m174164d4();
        m174165e4();
        m174158S3();
    }
}

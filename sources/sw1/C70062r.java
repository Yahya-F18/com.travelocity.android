package sw1;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.clickstream.schema_v5.Event;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiBanner;
import kotlin.C88646c;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.UniversalProfileAccountTakeOverWidgetRequestInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.UniversalProfileDeleteVerifiedPhoneRequestInput;
import md0.ds4;
import md0.pw4;
import md0.uy4;
import org.jetbrains.annotations.NotNull;
import p580rm.UniversalProfileDeleteVerifiedPhoneNumberMutation;
import rw1.C66144y0;
import sw1.AbstractC70070z;
import tm.UniversalProfileAccountTakeOverWidget;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileDeleteMobileNumberAction;
import tm.UniversalProfileDeletePhoneNumberButton;
import tm.UniversalProfileDeletePhoneNumberSheet;
import tm.UniversalProfileErrorResponse;
import tm.UniversalProfileImpressionAnalyticEvent;
import tm.UniversalProfileSuccessResponse;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DeleteMobileNumberBottomSheetViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u001f\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u000f¢\u0006\u0004\b$\u0010\u001bJ'\u0010(\u001a\u00020\u000f2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010-\u001a\u00020\u000f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b/\u0010\u0019J\u000f\u00100\u001a\u00020\u000fH\u0002¢\u0006\u0004\b0\u0010\u001bJ\u000f\u00101\u001a\u00020\u000fH\u0002¢\u0006\u0004\b1\u0010\u001bJ\u0017\u00104\u001a\u00020\u000f2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u000f2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000fH\u0002¢\u0006\u0004\b:\u0010\u001bJ\u000f\u0010;\u001a\u00020\u000fH\u0002¢\u0006\u0004\b;\u0010\u001bJ\u000f\u0010<\u001a\u00020\u000fH\u0002¢\u0006\u0004\b<\u0010\u001bJ\u000f\u0010=\u001a\u00020\u000fH\u0002¢\u0006\u0004\b=\u0010\u001bJ\u0017\u0010@\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020BH\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010F\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bF\u0010GJ'\u0010I\u001a\u00020H2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bI\u0010JR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001c\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020[0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010YR\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020^0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010YR\u001c\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010YR\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010YR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\r0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR \u0010n\u001a\b\u0012\u0004\u0012\u00020\r0i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\"\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0o8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t¨\u0006v"}, m122960d2 = {"Lsw1/r;", "Landroidx/lifecycle/d1;", "", "La03/j;", "mutationsViewModel", "Ltz2/w;", "trackingProvider", "Lmd0/qu4;", "universalProfileContextInput", "Lmd0/nt4;", "universalProfileClientInfoInput", "<init>", "(La03/j;Ltz2/w;Lmd0/qu4;Lmd0/nt4;)V", "", GrowthMobileProviderImpl.MESSAGE, "", "F3", "(Ljava/lang/String;)V", "Ltm/u1;", "event", "J3", "(Ltm/u1;)V", "Ltm/m6;", "sheet", "A3", "(Ltm/m6;)V", "o1", "()V", "n2", "a3", "Ltm/h6$a;", "action", "Lmd0/u40;", "contextInput", "j2", "(Ltm/h6$a;Lmd0/u40;)V", "r3", "", "Ltm/d6$a;", "accountTakeOverWidgets", "s3", "(Ljava/util/List;Lmd0/u40;)V", "Luz2/d;", "Lrm/e$b;", "result", "w3", "(Luz2/d;)V", "E3", "y3", "z3", "Lke/h3;", "uiBanner", "B3", "(Lke/h3;)V", "", "throwable", "C3", "(Ljava/lang/Throwable;)V", "D3", "x3", "G3", "H3", "Ltm/jd;", ReqResponseLog.KEY_RESPONSE, "L3", "(Ltm/jd;)V", "Ltm/r7;", "I3", "(Ltm/r7;)V", "Ltm/n8;", "K3", "(Ltm/n8;)V", "Lrm/e;", "q3", "(Ljava/util/List;Lmd0/u40;)Lrm/e;", "d", "La03/j;", "e", "Ltz2/w;", PhoneLaunchActivity.TAG, "Lmd0/qu4;", "g", "Lmd0/nt4;", "Lmd0/pw4;", "h", "Lmd0/pw4;", "informationFormType", "Law3/e0;", "i", "Law3/e0;", "sheetContentFlow", "Lsw1/s;", "j", "actionFlow", "", "k", "isDeleteInProgressFlow", "l", "bannerFlow", "m", "errorFlow", "Law3/d0;", "n", "Law3/d0;", "toastMessagesFlow", "Law3/i0;", "o", "Law3/i0;", "v3", "()Law3/i0;", "deleteMobileNumberToastMessages", "Law3/s0;", "Lsw1/z$a;", "p", "Law3/s0;", "u3", "()Law3/s0;", "deleteMobileNumberSheetState", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sw1.r */
/* loaded from: classes18.dex */
public final class C70062r extends AbstractC4086d1 implements InterfaceC70043a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0083j mutationsViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74591w trackingProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileContextInput universalProfileContextInput;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileClientInfoInput universalProfileClientInfoInput;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final pw4 informationFormType;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<UniversalProfileDeletePhoneNumberSheet> sheetContentFlow;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<EnumC70063s> actionFlow;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> isDeleteInProgressFlow;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<UiBanner> bannerFlow;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Throwable> errorFlow;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<String> toastMessagesFlow;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<String> deleteMobileNumberToastMessages;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC70070z.DeleteMobileNumberBottomSheetState> deleteMobileNumberSheetState;

    /* compiled from: DeleteMobileNumberBottomSheetViewModel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\n¢\u0006\u0004\b\u000b\u0010\f"}, m122960d2 = {"Ltm/m6;", "sheetContent", "Lke/h3;", "banner", "", "isDeleteInProgress", "Lsw1/s;", "action", "", "error", "Lsw1/z$a;", "<anonymous>", "(Ltm/m6;Lke/h3;ZLsw1/s;Ljava/lang/Throwable;)Lsw1/z$a;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.DeleteMobileNumberBottomSheetViewModelDelegate$deleteMobileNumberSheetState$1", m123675f = "DeleteMobileNumberBottomSheetViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sw1.r$a */
    public static final class a extends SuspendLambda implements Function6<UniversalProfileDeletePhoneNumberSheet, UiBanner, Boolean, EnumC70063s, Throwable, Continuation<? super AbstractC70070z.DeleteMobileNumberBottomSheetState>, Object> {

        /* renamed from: d */
        public int f280525d;

        /* renamed from: e */
        public /* synthetic */ Object f280526e;

        /* renamed from: f */
        public /* synthetic */ Object f280527f;

        /* renamed from: g */
        public /* synthetic */ boolean f280528g;

        /* renamed from: h */
        public /* synthetic */ Object f280529h;

        /* renamed from: i */
        public /* synthetic */ Object f280530i;

        public a(Continuation<? super a> continuation) {
            super(6, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f280525d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            UniversalProfileDeletePhoneNumberSheet universalProfileDeletePhoneNumberSheet = (UniversalProfileDeletePhoneNumberSheet) this.f280526e;
            UiBanner uiBanner = (UiBanner) this.f280527f;
            boolean z14 = this.f280528g;
            EnumC70063s enumC70063s = (EnumC70063s) this.f280529h;
            Throwable th4 = (Throwable) this.f280530i;
            if (universalProfileDeletePhoneNumberSheet != null) {
                return new AbstractC70070z.DeleteMobileNumberBottomSheetState(enumC70063s, z14, universalProfileDeletePhoneNumberSheet, uiBanner, th4 != null && uiBanner == null);
            }
            return null;
        }

        /* renamed from: m */
        public final Object m218638m(UniversalProfileDeletePhoneNumberSheet universalProfileDeletePhoneNumberSheet, UiBanner uiBanner, boolean z14, EnumC70063s enumC70063s, Throwable th4, Continuation<? super AbstractC70070z.DeleteMobileNumberBottomSheetState> continuation) {
            a aVar = new a(continuation);
            aVar.f280526e = universalProfileDeletePhoneNumberSheet;
            aVar.f280527f = uiBanner;
            aVar.f280528g = z14;
            aVar.f280529h = enumC70063s;
            aVar.f280530i = th4;
            return aVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.jvm.functions.Function6
        /* renamed from: p */
        public /* bridge */ /* synthetic */ Object mo10115p(UniversalProfileDeletePhoneNumberSheet universalProfileDeletePhoneNumberSheet, UiBanner uiBanner, Boolean bool, EnumC70063s enumC70063s, Throwable th4, Continuation<? super AbstractC70070z.DeleteMobileNumberBottomSheetState> continuation) {
            return m218638m(universalProfileDeletePhoneNumberSheet, uiBanner, bool.booleanValue(), enumC70063s, th4, continuation);
        }
    }

    /* compiled from: DeleteMobileNumberBottomSheetViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.DeleteMobileNumberBottomSheetViewModelDelegate$showToast$1", m123675f = "DeleteMobileNumberBottomSheetViewModel.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED}, m123677m = "invokeSuspend")
    /* renamed from: sw1.r$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f280531d;

        /* renamed from: f */
        public final /* synthetic */ String f280533f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f280533f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70062r.this.new b(this.f280533f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f280531d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C70062r.this.toastMessagesFlow;
                String str = this.f280533f;
                this.f280531d = 1;
                if (interfaceC5595d0.emit(str, this) == objM68194g) {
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

    public C70062r(@NotNull C0083j mutationsViewModel, @NotNull InterfaceC74591w trackingProvider, @NotNull UniversalProfileContextInput universalProfileContextInput, @NotNull UniversalProfileClientInfoInput universalProfileClientInfoInput) {
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(universalProfileContextInput, "universalProfileContextInput");
        Intrinsics.checkNotNullParameter(universalProfileClientInfoInput, "universalProfileClientInfoInput");
        this.mutationsViewModel = mutationsViewModel;
        this.trackingProvider = trackingProvider;
        this.universalProfileContextInput = universalProfileContextInput;
        this.universalProfileClientInfoInput = universalProfileClientInfoInput;
        this.informationFormType = pw4.f198007k;
        InterfaceC5597e0<UniversalProfileDeletePhoneNumberSheet> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this.sheetContentFlow = interfaceC5597e0M25784a;
        InterfaceC5597e0<EnumC70063s> interfaceC5597e0M25784a2 = C5629u0.m25784a(EnumC70063s.f280534d);
        this.actionFlow = interfaceC5597e0M25784a2;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(Boolean.FALSE);
        this.isDeleteInProgressFlow = interfaceC5597e0M25784a3;
        InterfaceC5597e0<UiBanner> interfaceC5597e0M25784a4 = C5629u0.m25784a(null);
        this.bannerFlow = interfaceC5597e0M25784a4;
        InterfaceC5597e0<Throwable> interfaceC5597e0M25784a5 = C5629u0.m25784a(null);
        this.errorFlow = interfaceC5597e0M25784a5;
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this.toastMessagesFlow = interfaceC5595d0M25715b;
        this.deleteMobileNumberToastMessages = interfaceC5595d0M25715b;
        this.deleteMobileNumberSheetState = C5608k.m25683d0(C5608k.m25698l(interfaceC5597e0M25784a, interfaceC5597e0M25784a4, interfaceC5597e0M25784a3, interfaceC5597e0M25784a2, interfaceC5597e0M25784a5, new a(null)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), null);
    }

    /* renamed from: F3 */
    private final void m218614F3(String message) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(message, null), 3, null);
    }

    /* renamed from: J3 */
    private final void m218615J3(UniversalProfileAnalyticEvent event) {
        Event eventM278536b;
        InterfaceC74590v tracking = this.trackingProvider.getTracking();
        if (event == null || (eventM278536b = C88646c.m278536b(event)) == null) {
            return;
        }
        tracking.track(eventM278536b, event.getPayload());
    }

    /* renamed from: t3 */
    public static final Unit m218618t3(C70062r c70062r, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        c70062r.m218634w3(result);
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public void m218619A3(@NotNull UniversalProfileDeletePhoneNumberSheet sheet) {
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        UniversalProfileDeletePhoneNumberSheet.Analytic analytic = (UniversalProfileDeletePhoneNumberSheet.Analytic) CollectionsKt.firstOrNull(sheet.m231515a());
        m218627K3(analytic != null ? analytic.getUniversalProfileImpressionAnalyticEvent() : null);
        m218623E3(sheet);
    }

    /* renamed from: B3 */
    public final void m218620B3(UiBanner uiBanner) {
        this.bannerFlow.setValue(uiBanner);
    }

    /* renamed from: C3 */
    public final void m218621C3(Throwable throwable) {
        this.errorFlow.setValue(throwable);
    }

    /* renamed from: D3 */
    public final void m218622D3() {
        this.isDeleteInProgressFlow.setValue(Boolean.TRUE);
    }

    /* renamed from: E3 */
    public final void m218623E3(UniversalProfileDeletePhoneNumberSheet sheet) {
        this.actionFlow.setValue(EnumC70063s.f280536f);
        this.sheetContentFlow.setValue(sheet);
    }

    /* renamed from: G3 */
    public final void m218624G3() {
        UniversalProfileDeletePhoneNumberSheet.CancelButton cancelButton;
        UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton;
        UniversalProfileDeletePhoneNumberSheet value = this.sheetContentFlow.getValue();
        m218615J3((value == null || (cancelButton = value.getCancelButton()) == null || (universalProfileDeletePhoneNumberButton = cancelButton.getUniversalProfileDeletePhoneNumberButton()) == null) ? null : C66144y0.m207422b(universalProfileDeletePhoneNumberButton));
    }

    /* renamed from: H3 */
    public final void m218625H3() {
        UniversalProfileDeletePhoneNumberSheet.DeleteButton deleteButton;
        UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton;
        UniversalProfileDeletePhoneNumberSheet value = this.sheetContentFlow.getValue();
        m218615J3((value == null || (deleteButton = value.getDeleteButton()) == null || (universalProfileDeletePhoneNumberButton = deleteButton.getUniversalProfileDeletePhoneNumberButton()) == null) ? null : C66144y0.m207422b(universalProfileDeletePhoneNumberButton));
    }

    /* renamed from: I3 */
    public final void m218626I3(UniversalProfileErrorResponse response) {
        Iterator<T> it = response.m231789c().iterator();
        while (it.hasNext()) {
            m218615J3(((UniversalProfileErrorResponse.ClickstreamAnalytic) it.next()).getUniversalProfileAnalyticEvent());
        }
    }

    /* renamed from: K3 */
    public final void m218627K3(UniversalProfileImpressionAnalyticEvent event) {
        Event eventM278538d;
        InterfaceC74590v tracking = this.trackingProvider.getTracking();
        if (event == null || (eventM278538d = C88646c.m278538d(event)) == null) {
            return;
        }
        tracking.track(eventM278538d, event.getPayload());
    }

    /* renamed from: L3 */
    public final void m218628L3(UniversalProfileSuccessResponse response) {
        Iterator<T> it = response.m231405b().iterator();
        while (it.hasNext()) {
            m218615J3(((UniversalProfileSuccessResponse.ClickstreamAnalytic) it.next()).getUniversalProfileAnalyticEvent());
        }
    }

    @Override // sw1.InterfaceC70043a
    /* renamed from: a3 */
    public void mo207414a3() {
        if (this.isDeleteInProgressFlow.getValue().booleanValue()) {
            return;
        }
        m218624G3();
        m218636y3();
    }

    @Override // sw1.InterfaceC70043a
    /* renamed from: j2 */
    public void mo207416j2(@NotNull UniversalProfileDeletePhoneNumberButton.Action action, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        if (this.isDeleteInProgressFlow.getValue().booleanValue()) {
            return;
        }
        UniversalProfileDeleteMobileNumberAction universalProfileDeleteMobileNumberAction = action.getUniversalProfileDeleteMobileNumberAction();
        List<UniversalProfileDeleteMobileNumberAction.AccountTakeOverWidget> listM231069a = universalProfileDeleteMobileNumberAction != null ? universalProfileDeleteMobileNumberAction.m231069a() : null;
        m218625H3();
        m218631s3(listM231069a, contextInput);
    }

    @Override // sw1.InterfaceC70043a
    /* renamed from: n2 */
    public void mo207417n2() {
        if (this.isDeleteInProgressFlow.getValue().booleanValue()) {
            return;
        }
        m218637z3();
    }

    @Override // sw1.InterfaceC70043a
    /* renamed from: o1 */
    public void mo207418o1() {
        if (this.isDeleteInProgressFlow.getValue().booleanValue()) {
            return;
        }
        m218624G3();
        m218636y3();
    }

    /* renamed from: q3 */
    public final UniversalProfileDeleteVerifiedPhoneNumberMutation m218629q3(List<UniversalProfileDeleteMobileNumberAction.AccountTakeOverWidget> accountTakeOverWidgets, ContextInput contextInput) {
        ArrayList arrayList;
        if (accountTakeOverWidgets != null) {
            arrayList = new ArrayList();
            Iterator<T> it = accountTakeOverWidgets.iterator();
            while (it.hasNext()) {
                UniversalProfileAccountTakeOverWidget.OnUniversalProfileAccountTakeOverCsrfWidget onUniversalProfileAccountTakeOverCsrfWidget = ((UniversalProfileDeleteMobileNumberAction.AccountTakeOverWidget) it.next()).getUniversalProfileAccountTakeOverWidget().getOnUniversalProfileAccountTakeOverCsrfWidget();
                UniversalProfileAccountTakeOverWidgetRequestInput universalProfileAccountTakeOverWidgetRequestInput = onUniversalProfileAccountTakeOverCsrfWidget != null ? new UniversalProfileAccountTakeOverWidgetRequestInput(AbstractC46506w0.INSTANCE.m146518b(onUniversalProfileAccountTakeOverCsrfWidget.getContent()), ds4.f190022h) : null;
                if (universalProfileAccountTakeOverWidgetRequestInput != null) {
                    arrayList.add(universalProfileAccountTakeOverWidgetRequestInput);
                }
            }
        } else {
            arrayList = null;
        }
        UniversalProfileContextInput universalProfileContextInput = this.universalProfileContextInput;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new UniversalProfileDeleteVerifiedPhoneNumberMutation(contextInput, new UniversalProfileDeleteVerifiedPhoneRequestInput(null, companion.m146518b(uy4.f202539g), 1, null), UniversalProfileContextInput.m156402b(universalProfileContextInput, companion.m146518b(arrayList), null, null, null, null, null, null, null, companion.m146518b(this.informationFormType), null, null, null, null, 7934, null), companion.m146518b(this.universalProfileClientInfoInput));
    }

    /* renamed from: r3 */
    public final void m218630r3() {
        this.sheetContentFlow.setValue(null);
        this.bannerFlow.setValue(null);
        this.actionFlow.setValue(EnumC70063s.f280534d);
        this.errorFlow.setValue(null);
        this.isDeleteInProgressFlow.setValue(Boolean.FALSE);
    }

    /* renamed from: s3 */
    public final void m218631s3(List<UniversalProfileDeleteMobileNumberAction.AccountTakeOverWidget> accountTakeOverWidgets, ContextInput contextInput) {
        C0083j.m233s3(this.mutationsViewModel, m218629q3(accountTakeOverWidgets, contextInput), null, new Function1() { // from class: sw1.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C70062r.m218618t3(this.f280511d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @NotNull
    /* renamed from: u3 */
    public InterfaceC5625s0<AbstractC70070z.DeleteMobileNumberBottomSheetState> m218632u3() {
        return this.deleteMobileNumberSheetState;
    }

    @NotNull
    /* renamed from: v3 */
    public InterfaceC5605i0<String> m218633v3() {
        return this.deleteMobileNumberToastMessages;
    }

    /* renamed from: w3 */
    public final void m218634w3(AbstractC76863d<UniversalProfileDeleteVerifiedPhoneNumberMutation.Data> result) {
        UniversalProfileErrorResponse universalProfileErrorResponse;
        UniversalProfileDeleteVerifiedPhoneNumberMutation.EditUniversalProfile editUniversalProfile;
        UniversalProfileDeleteVerifiedPhoneNumberMutation.Data dataMo240752a = result.mo240752a();
        UniversalProfileErrorResponse.ErrorSummary errorSummary = null;
        UniversalProfileDeleteVerifiedPhoneNumberMutation.DeleteVerifiedPhoneNumber deleteVerifiedPhoneNumber = (dataMo240752a == null || (editUniversalProfile = dataMo240752a.getEditUniversalProfile()) == null) ? null : editUniversalProfile.getDeleteVerifiedPhoneNumber();
        if (result instanceof AbstractC76863d.Loading) {
            m218622D3();
            return;
        }
        if ((deleteVerifiedPhoneNumber != null ? deleteVerifiedPhoneNumber.getUniversalProfileSuccessResponse() : null) != null) {
            String text = deleteVerifiedPhoneNumber.getUniversalProfileSuccessResponse().getMessage().getToast().getEgdsToast().getText();
            m218628L3(deleteVerifiedPhoneNumber.getUniversalProfileSuccessResponse());
            m218614F3(text);
            m218637z3();
            m218635x3();
            return;
        }
        if (deleteVerifiedPhoneNumber != null && (universalProfileErrorResponse = deleteVerifiedPhoneNumber.getUniversalProfileErrorResponse()) != null) {
            errorSummary = universalProfileErrorResponse.getErrorSummary();
        }
        if (errorSummary != null) {
            UiBanner uiBanner = deleteVerifiedPhoneNumber.getUniversalProfileErrorResponse().getErrorSummary().getUniversalProfileErrorSummary().getSummary().getUiBanner();
            m218626I3(deleteVerifiedPhoneNumber.getUniversalProfileErrorResponse());
            m218620B3(uiBanner);
            m218635x3();
            return;
        }
        if (result instanceof AbstractC76863d.Error) {
            m218621C3(((AbstractC76863d.Error) result).getThrowable());
            m218635x3();
        }
    }

    /* renamed from: x3 */
    public final void m218635x3() {
        this.isDeleteInProgressFlow.setValue(Boolean.FALSE);
    }

    /* renamed from: y3 */
    public final void m218636y3() {
        this.actionFlow.setValue(EnumC70063s.f280534d);
    }

    /* renamed from: z3 */
    public final void m218637z3() {
        this.actionFlow.setValue(EnumC70063s.f280535e);
    }
}

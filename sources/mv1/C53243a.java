package mv1;

import androidx.view.C4089e1;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cu1.InterfaceC20688b;
import du3.C23268a;
import fu1.InterfaceC28019b;
import gt1.RemoteValidationData;
import ht1.C32979d;
import io.ably.lib.transport.Defaults;
import iu1.ApplicationFormScreenState;
import iu1.ModuleState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ju1.FormModuleInputState;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ku1.InterfaceC42177a;
import ma.InterfaceC46494q0;
import md0.aa0;
import md0.ja0;
import mu1.AbstractC53213g;
import nt1.InterfaceC56023b;
import nv1.AbstractC56278g;
import org.jetbrains.annotations.NotNull;
import ou1.InterfaceC58394b;
import p699wb.CreditCardApplicationBonusEligibilityCheckMutation;
import p699wb.CreditCardApplicationFormScreenQuery;
import p699wb.CreditCardCheckPrequalificationMutation;
import pt1.InterfaceC60964g;
import re.CreditCardApplicationFormError;
import re.CreditCardCheckPrequalificationResponse;
import ut1.InterfaceC76438a;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ApplicationFormViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001GBE\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00132\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u00020\u00132\f\u0010&\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b+\u0010,J\u0018\u0010/\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-H\u0082@¢\u0006\u0004\b/\u00100J!\u00103\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-2\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00107\u001a\u0004\u0018\u0001062\u0006\u00105\u001a\u00020\u0005H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006H"}, m122960d2 = {"Lmv1/a;", "Lnv1/g;", "Lwb/r$b;", "Lnt1/b;", "handlersFactory", "", "acquisitionId", "Lou1/b;", "initialUiState", "Lut1/a;", "formCheckPrequalificationRepository", "Lht1/d;", "formInputFieldRemoteValidationRepository", "Lpt1/g;", "inputListener", "<init>", "(Lnt1/b;Ljava/lang/String;Lou1/b;Lut1/a;Lht1/d;Lpt1/g;)V", "Lke/h3;", "uiBanner", "", "i4", "(Lke/h3;)V", "", "isLoading", "h4", "(Z)V", "Lfu1/b;", "event", "s", "(Lfu1/b;)V", "g4", "()V", "Y3", "Lwb/v$b;", ReqResponseLog.KEY_RESPONSE, "e4", "(Lwb/v$b;)V", "Lre/gl;", "serverValidationFormError", "f4", "(Lre/gl;)V", "", "Lre/gl$b;", "j4", "(Ljava/util/List;)V", "Lgt1/a;", "data", "X3", "(Lgt1/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwb/p$c;", "result", "c4", "(Lgt1/a;Lwb/p$c;)V", "inputFieldId", "Lju1/f;", "Z3", "(Ljava/lang/String;)Lju1/f;", "d4", "(Lgt1/a;)V", "t", "Ljava/lang/String;", "a4", "()Ljava/lang/String;", "u", "Lut1/a;", "b4", "()Lut1/a;", Defaults.ABLY_VERSION_PARAM, "Lht1/d;", "getFormInputFieldRemoteValidationRepository", "()Lht1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mv1.a */
/* loaded from: classes18.dex */
public final class C53243a extends AbstractC56278g<CreditCardApplicationFormScreenQuery.CreditCardApplicationFormScreen> {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final String acquisitionId;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76438a formCheckPrequalificationRepository;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final C32979d formInputFieldRemoteValidationRepository;

    /* compiled from: ApplicationFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J9\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lmv1/a$a;", "", "Lnt1/b;", "handlersFactory", "Lou1/b;", "initialUiState", "Lut1/a;", "formCheckPrequalificationRepository", "Lht1/d;", "formInputFieldRemoteValidationRepository", "", "acquisitionId", "Lmv1/a;", "create", "(Lnt1/b;Lou1/b;Lut1/a;Lht1/d;Ljava/lang/String;)Lmv1/a;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mv1.a$a */
    public interface a {
        @NotNull
        C53243a create(@NotNull InterfaceC56023b handlersFactory, InterfaceC58394b initialUiState, @NotNull InterfaceC76438a formCheckPrequalificationRepository, @NotNull C32979d formInputFieldRemoteValidationRepository, @NotNull String acquisitionId);
    }

    /* compiled from: ApplicationFormViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.applicationform.ApplicationFormViewModel", m123675f = "ApplicationFormViewModel.kt", m123676l = {158, 164}, m123677m = "checkIntroOfferEligibility")
    /* renamed from: mv1.a$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f213511d;

        /* renamed from: e */
        public Object f213512e;

        /* renamed from: f */
        public /* synthetic */ Object f213513f;

        /* renamed from: h */
        public int f213515h;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f213513f = obj;
            this.f213515h |= Integer.MIN_VALUE;
            return C53243a.this.m167021X3(null, this);
        }
    }

    /* compiled from: ApplicationFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lma/q0$a;", "result", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.applicationform.ApplicationFormViewModel$checkIntroOfferEligibility$2", m123675f = "ApplicationFormViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mv1.a$c */
    public static final class c extends SuspendLambda implements Function2<AbstractC76863d<? extends InterfaceC46494q0.a>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f213516d;

        /* renamed from: e */
        public /* synthetic */ Object f213517e;

        /* renamed from: g */
        public final /* synthetic */ RemoteValidationData f213519g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RemoteValidationData remoteValidationData, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f213519g = remoteValidationData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = C53243a.this.new c(this.f213519g, continuation);
            cVar.f213517e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f213516d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC76863d abstractC76863d = (AbstractC76863d) this.f213517e;
            if (abstractC76863d instanceof AbstractC76863d.Success) {
                C53243a c53243a = C53243a.this;
                RemoteValidationData remoteValidationData = this.f213519g;
                Object objMo240752a = ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                c53243a.m167026c4(remoteValidationData, objMo240752a instanceof CreditCardApplicationBonusEligibilityCheckMutation.Data ? (CreditCardApplicationBonusEligibilityCheckMutation.Data) objMo240752a : null);
            } else if (!(abstractC76863d instanceof AbstractC76863d.Error) && !(abstractC76863d instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AbstractC76863d<? extends InterfaceC46494q0.a> abstractC76863d, Continuation<? super Unit> continuation) {
            return ((c) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ApplicationFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.applicationform.ApplicationFormViewModel$checkPrequalification$1", m123675f = "ApplicationFormViewModel.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE, 64}, m123677m = "invokeSuspend")
    /* renamed from: mv1.a$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f213520d;

        /* renamed from: e */
        public int f213521e;

        /* compiled from: ApplicationFormViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lwb/v$c;", "result", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.applicationform.ApplicationFormViewModel$checkPrequalification$1$1$1", m123675f = "ApplicationFormViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: mv1.a$d$a */
        public static final class a extends SuspendLambda implements Function2<AbstractC76863d<? extends CreditCardCheckPrequalificationMutation.Data>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f213523d;

            /* renamed from: e */
            public /* synthetic */ Object f213524e;

            /* renamed from: f */
            public final /* synthetic */ C53243a f213525f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C53243a c53243a, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f213525f = c53243a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f213525f, continuation);
                aVar.f213524e = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends CreditCardCheckPrequalificationMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<CreditCardCheckPrequalificationMutation.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f213523d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                AbstractC76863d abstractC76863d = (AbstractC76863d) this.f213524e;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f213525f.m167019h4(false);
                    this.f213525f.m167028e4(((CreditCardCheckPrequalificationMutation.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getCreditCardCheckPrequalification());
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f213525f.m167019h4(false);
                    this.f213525f.m175395P3(InterfaceC20688b.c.f71365a);
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f213525f.m167019h4(true);
                }
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<CreditCardCheckPrequalificationMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C53243a.this.new d(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
        
            if (aw3.C5608k.m25696k((aw3.InterfaceC5604i) r7, r3, r6) != r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f213521e
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L64
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.f213520d
                mv1.a r1 = (mv1.C53243a) r1
                kotlin.ResultKt.m122984b(r7)
                goto L51
            L22:
                kotlin.ResultKt.m122984b(r7)
                mv1.a r7 = mv1.C53243a.this
                aw3.s0 r7 = r7.m175392M3()
                java.lang.Object r7 = r7.getValue()
                ou1.b r7 = (ou1.InterfaceC58394b) r7
                if (r7 == 0) goto L64
                java.util.List r7 = r7.mo106252e()
                if (r7 == 0) goto L64
                mv1.a r1 = mv1.C53243a.this
                mv1.C53243a.m167018W3(r1, r3)
                ut1.a r4 = r1.getFormCheckPrequalificationRepository()
                java.lang.String r5 = r1.getAcquisitionId()
                r6.f213520d = r1
                r6.f213521e = r3
                java.lang.Object r7 = r4.mo97824a(r7, r5, r6)
                if (r7 != r0) goto L51
                goto L63
            L51:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                mv1.a$d$a r3 = new mv1.a$d$a
                r4 = 0
                r3.<init>(r1, r4)
                r6.f213520d = r4
                r6.f213521e = r2
                java.lang.Object r6 = aw3.C5608k.m25696k(r7, r3, r6)
                if (r6 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: mv1.C53243a.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ApplicationFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.viewmodels.applicationform.ApplicationFormViewModel$handleRemoteValidation$1", m123675f = "ApplicationFormViewModel.kt", m123676l = {197}, m123677m = "invokeSuspend")
    /* renamed from: mv1.a$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f213526d;

        /* renamed from: e */
        public final /* synthetic */ RemoteValidationData f213527e;

        /* renamed from: f */
        public final /* synthetic */ C53243a f213528f;

        /* compiled from: ApplicationFormViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: mv1.a$e$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f213529a;

            static {
                int[] iArr = new int[aa0.values().length];
                try {
                    iArr[aa0.f187707g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f213529a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(RemoteValidationData remoteValidationData, C53243a c53243a, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f213527e = remoteValidationData;
            this.f213528f = c53243a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f213527e, this.f213528f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f213526d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                aa0 remoteValidationType = this.f213527e.getRemoteValidationType();
                if ((remoteValidationType == null ? -1 : a.f213529a[remoteValidationType.ordinal()]) == 1) {
                    C53243a c53243a = this.f213528f;
                    RemoteValidationData remoteValidationData = this.f213527e;
                    this.f213526d = 1;
                    if (c53243a.m167021X3(remoteValidationData, this) == objM68194g) {
                        return objM68194g;
                    }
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C53243a(@NotNull InterfaceC56023b handlersFactory, @NotNull String acquisitionId, InterfaceC58394b interfaceC58394b, @NotNull InterfaceC76438a formCheckPrequalificationRepository, @NotNull C32979d formInputFieldRemoteValidationRepository, @NotNull InterfaceC60964g inputListener) {
        super(handlersFactory, interfaceC58394b, inputListener);
        Intrinsics.checkNotNullParameter(handlersFactory, "handlersFactory");
        Intrinsics.checkNotNullParameter(acquisitionId, "acquisitionId");
        Intrinsics.checkNotNullParameter(formCheckPrequalificationRepository, "formCheckPrequalificationRepository");
        Intrinsics.checkNotNullParameter(formInputFieldRemoteValidationRepository, "formInputFieldRemoteValidationRepository");
        Intrinsics.checkNotNullParameter(inputListener, "inputListener");
        this.acquisitionId = acquisitionId;
        this.formCheckPrequalificationRepository = formCheckPrequalificationRepository;
        this.formInputFieldRemoteValidationRepository = formInputFieldRemoteValidationRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h4 */
    public final void m167019h4(boolean isLoading) {
        Object value;
        Object objM106248h;
        InterfaceC5597e0 interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
            objM106248h = (InterfaceC58394b) value;
            if (objM106248h instanceof ApplicationFormScreenState) {
                objM106248h = ApplicationFormScreenState.m106248h((ApplicationFormScreenState) objM106248h, null, null, null, null, null, null, null, null, isLoading, null, 767, null);
            }
        } while (!interfaceC5597e0.compareAndSet(value, objM106248h));
    }

    /* renamed from: i4 */
    private final void m167020i4(UiBanner uiBanner) {
        Object value;
        Object objM106248h;
        InterfaceC5597e0 interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
            objM106248h = (InterfaceC58394b) value;
            if (objM106248h instanceof ApplicationFormScreenState) {
                objM106248h = ApplicationFormScreenState.m106248h((ApplicationFormScreenState) objM106248h, null, null, null, null, null, null, null, uiBanner, false, null, 895, null);
            }
        } while (!interfaceC5597e0.compareAndSet(value, objM106248h));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
    
        if (aw3.C5608k.m25696k(r9, r2, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: X3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m167021X3(gt1.RemoteValidationData r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof mv1.C53243a.b
            if (r0 == 0) goto L13
            r0 = r9
            mv1.a$b r0 = (mv1.C53243a.b) r0
            int r1 = r0.f213515h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f213515h = r1
            goto L18
        L13:
            mv1.a$b r0 = new mv1.a$b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f213513f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f213515h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r9)
            goto L79
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.f213512e
            r8 = r7
            gt1.a r8 = (gt1.RemoteValidationData) r8
            java.lang.Object r7 = r0.f213511d
            mv1.a r7 = (mv1.C53243a) r7
            kotlin.ResultKt.m122984b(r9)
            goto L62
        L41:
            kotlin.ResultKt.m122984b(r9)
            ht1.d r9 = r7.formInputFieldRemoteValidationRepository
            md0.z90 r2 = new md0.z90
            java.lang.String r5 = r7.acquisitionId
            java.lang.String r6 = r8.getValue()
            r2.<init>(r5, r6)
            md0.aa0 r5 = r8.getRemoteValidationType()
            r0.f213511d = r7
            r0.f213512e = r8
            r0.f213515h = r4
            java.lang.Object r9 = r9.m97827a(r2, r5, r0)
            if (r9 != r1) goto L62
            goto L78
        L62:
            aw3.i r9 = (aw3.InterfaceC5604i) r9
            if (r9 == 0) goto L7c
            mv1.a$c r2 = new mv1.a$c
            r4 = 0
            r2.<init>(r8, r4)
            r0.f213511d = r4
            r0.f213512e = r4
            r0.f213515h = r3
            java.lang.Object r7 = aw3.C5608k.m25696k(r9, r2, r0)
            if (r7 != r1) goto L79
        L78:
            return r1
        L79:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        L7c:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: mv1.C53243a.m167021X3(gt1.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: Y3 */
    public final void m167022Y3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(null), 3, null);
    }

    /* renamed from: Z3 */
    public final FormModuleInputState m167023Z3(String inputFieldId) {
        InterfaceC42177a interfaceC42177a;
        List<ModuleState> listMo106252e;
        Object next;
        InterfaceC58394b value = m175392M3().getValue();
        if (value == null || (listMo106252e = value.mo106252e()) == null) {
            interfaceC42177a = null;
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listMo106252e.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(arrayList, ((ModuleState) it.next()).m106260f());
            }
            Iterator it4 = arrayList.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
                if (Intrinsics.m123810e(((InterfaceC42177a) next).getId(), inputFieldId)) {
                    break;
                }
            }
            interfaceC42177a = (InterfaceC42177a) next;
        }
        if (interfaceC42177a instanceof FormModuleInputState) {
            return (FormModuleInputState) interfaceC42177a;
        }
        return null;
    }

    @NotNull
    /* renamed from: a4, reason: from getter */
    public final String getAcquisitionId() {
        return this.acquisitionId;
    }

    @NotNull
    /* renamed from: b4, reason: from getter */
    public final InterfaceC76438a getFormCheckPrequalificationRepository() {
        return this.formCheckPrequalificationRepository;
    }

    /* renamed from: c4 */
    public final void m167026c4(RemoteValidationData data, CreditCardApplicationBonusEligibilityCheckMutation.Data result) {
        CreditCardApplicationBonusEligibilityCheckMutation.CreditCardApplicationBonusEligibilityCheck creditCardApplicationBonusEligibilityCheck;
        CreditCardApplicationBonusEligibilityCheckMutation.InfoBox infoBox = (result == null || (creditCardApplicationBonusEligibilityCheck = result.getCreditCardApplicationBonusEligibilityCheck()) == null) ? null : creditCardApplicationBonusEligibilityCheck.getInfoBox();
        FormModuleInputState formModuleInputStateM167023Z3 = m167023Z3(data.getInputFieldId());
        if (formModuleInputStateM167023Z3 != null) {
            formModuleInputStateM167023Z3.m114306d(infoBox != null ? C53244b.m167034b(infoBox) : null);
        }
    }

    /* renamed from: d4 */
    public final void m167027d4(RemoteValidationData data) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(data, this, null), 3, null);
    }

    /* renamed from: e4 */
    public final void m167028e4(CreditCardCheckPrequalificationMutation.CreditCardCheckPrequalification response) {
        if (response.getCreditCardApplicationFormError() != null) {
            m167029f4(response.getCreditCardApplicationFormError());
            return;
        }
        CreditCardCheckPrequalificationResponse creditCardCheckPrequalificationResponse = response.getCreditCardCheckPrequalificationResponse();
        if ((creditCardCheckPrequalificationResponse != null ? creditCardCheckPrequalificationResponse.getNextScreen() : null) == null) {
            m175395P3(InterfaceC20688b.c.f71365a);
        } else if (response.getCreditCardCheckPrequalificationResponse().getNextScreen() != ja0.f193526k) {
            m175395P3(InterfaceC20688b.c.f71365a);
        } else {
            CreditCardCheckPrequalificationResponse creditCardCheckPrequalificationResponse2 = response.getCreditCardCheckPrequalificationResponse();
            m175395P3(new InterfaceC20688b.NavigateToOfferScreen(creditCardCheckPrequalificationResponse2.getApplicantFirstName(), creditCardCheckPrequalificationResponse2.getData()));
        }
    }

    /* renamed from: f4 */
    public final void m167029f4(CreditCardApplicationFormError serverValidationFormError) {
        if (serverValidationFormError != null) {
            CreditCardApplicationFormError.ErrorBanner errorBanner = serverValidationFormError.getErrorBanner();
            m167020i4(errorBanner != null ? errorBanner.getUiBanner() : null);
            m167031j4(serverValidationFormError.m200532b());
        }
    }

    /* renamed from: g4 */
    public final void m167030g4() {
        if (m175397R3()) {
            m167022Y3();
        } else {
            m175396Q3();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j4 */
    public final void m167031j4(List<CreditCardApplicationFormError.FieldError> serverValidationFormError) {
        Object value;
        Object objM106248h;
        for (CreditCardApplicationFormError.FieldError fieldError : serverValidationFormError) {
            InterfaceC5597e0 interfaceC5597e0 = this._uiState;
            do {
                value = interfaceC5597e0.getValue();
                objM106248h = (InterfaceC58394b) value;
                if (objM106248h instanceof ApplicationFormScreenState) {
                    ApplicationFormScreenState applicationFormScreenState = (ApplicationFormScreenState) objM106248h;
                    List<ModuleState> listMo106252e = applicationFormScreenState.mo106252e();
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(listMo106252e, 10));
                    for (ModuleState moduleState : listMo106252e) {
                        List<InterfaceC42177a> listM106260f = moduleState.m106260f();
                        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM106260f, 10));
                        for (InterfaceC42177a interfaceC42177a : listM106260f) {
                            if (Intrinsics.m123810e(interfaceC42177a.getId(), fieldError.getFieldIdentifier()) && (interfaceC42177a instanceof AbstractC53213g)) {
                                AbstractC53213g abstractC53213g = (AbstractC53213g) interfaceC42177a;
                                String errorMessage = fieldError.getErrorMessage();
                                if (errorMessage == null) {
                                    errorMessage = "";
                                }
                                abstractC53213g.mo114312y(errorMessage);
                            }
                            arrayList2.add(interfaceC42177a);
                        }
                        arrayList.add(ModuleState.m106255b(moduleState, null, null, null, null, arrayList2, null, null, false, false, 495, null));
                    }
                    objM106248h = ApplicationFormScreenState.m106248h(applicationFormScreenState, null, null, null, null, null, arrayList, null, null, false, null, 991, null);
                }
            } while (!interfaceC5597e0.compareAndSet(value, objM106248h));
        }
    }

    @Override // nv1.AbstractC56278g, nv1.C56275d, ov1.InterfaceC58411a
    /* renamed from: s */
    public void mo167032s(@NotNull InterfaceC28019b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof InterfaceC28019b.a) {
            m167030g4();
        } else if (event instanceof InterfaceC28019b.b) {
            m167027d4(((InterfaceC28019b.b) event).getData());
        } else {
            super.mo167032s(event);
        }
    }
}

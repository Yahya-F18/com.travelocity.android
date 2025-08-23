package gi1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import ci1.C8235k;
import ci1.LXOfferComponentResult;
import ci1.Offers;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ActivityDateRangeInput;
import md0.ActivityOfferFilterInput;
import md0.ActivityOfferNaturalKeyInput;
import md0.ContextInput;
import md0.DateInput;
import md0.EnumC47699f1;
import md0.jc3;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LXOfferViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JQ\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020#0/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00106R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001f0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00101R\"\u0010A\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010?0>0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00101R\"\u0010C\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010'0>0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00101R\u001f\u0010G\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010?0>0D8F¢\u0006\u0006\u001a\u0004\bE\u0010FR\u001f\u0010I\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010'0>0D8F¢\u0006\u0006\u001a\u0004\bH\u0010F¨\u0006J"}, m122960d2 = {"Lgi1/a;", "Landroidx/lifecycle/d1;", "Lci1/k;", "lxOfferUseCase", "<init>", "(Lci1/k;)V", "", "activityId", "", "Lmd0/f1;", "detailsViewOptions", "Lmd0/jc3;", "shoppingPathType", "Lmd0/d1;", "dateRangeInput", "Lmd0/d3;", "selectedOffers", "", "B3", "(Ljava/lang/String;Ljava/util/List;Lmd0/jc3;Lmd0/d1;Ljava/util/List;)V", "Lmd0/u40;", "contextInput", "", "isDateSelected", "w3", "(Lmd0/u40;Z)V", "offerId", "Lmd0/z2;", "filterInput", "x3", "(Lmd0/u40;Ljava/lang/String;Lmd0/z2;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "D3", "(I)V", "Lmd0/fc0;", "date", "C3", "(Lmd0/fc0;)V", "Lci1/p;", "offers", "E3", "(Lci1/p;)V", "d", "Lci1/k;", "e", "Ljava/lang/String;", "Law3/e0;", PhoneLaunchActivity.TAG, "Law3/e0;", "A3", "()Law3/e0;", "selectedDate", "g", "Ljava/util/List;", "h", "Lmd0/d1;", "i", "Lmd0/jc3;", "j", "k", "_dateSelectedIndex", "Luz2/d;", "Lci1/h;", "l", "_lxOfferLoadedResult", "m", "_lxOfferUpdatedResult", "Law3/s0;", "y3", "()Law3/s0;", "lxOfferLoadedResult", "z3", "lxOfferUpdatedResult", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gi1.a */
/* loaded from: classes18.dex */
public final class C30151a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C8235k lxOfferUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    public String activityId;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<DateInput> selectedDate;

    /* renamed from: g, reason: from kotlin metadata */
    public List<? extends EnumC47699f1> detailsViewOptions;

    /* renamed from: h, reason: from kotlin metadata */
    public ActivityDateRangeInput dateRangeInput;

    /* renamed from: i, reason: from kotlin metadata */
    public jc3 shoppingPathType;

    /* renamed from: j, reason: from kotlin metadata */
    public List<ActivityOfferNaturalKeyInput> selectedOffers;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Integer> _dateSelectedIndex;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<LXOfferComponentResult>> _lxOfferLoadedResult;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<Offers>> _lxOfferUpdatedResult;

    /* compiled from: LXOfferViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.viewmodel.LXOfferViewModel$getLXOfferLoadedResult$1", m123675f = "LXOfferViewModel.kt", m123676l = {75, 83}, m123677m = "invokeSuspend")
    /* renamed from: gi1.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f112637d;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f112639f;

        /* renamed from: g */
        public final /* synthetic */ boolean f112640g;

        /* compiled from: LXOfferViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gi1.a$a$a, reason: collision with other inner class name */
        public static final class C89727a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C30151a f112641d;

            public C89727a(C30151a c30151a) {
                this.f112641d = c30151a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<LXOfferComponentResult> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f112641d._lxOfferLoadedResult.setValue(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ContextInput contextInput, boolean z14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f112639f = contextInput;
            this.f112640g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30151a.this.new a(this.f112639f, this.f112640g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x007f, code lost:
        
            if (((aw3.InterfaceC5604i) r14).collect(r13, r12) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r13.f112637d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r14)
                goto L82
            L13:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L1b:
                kotlin.ResultKt.m122984b(r14)
                r12 = r13
                goto L70
            L20:
                kotlin.ResultKt.m122984b(r14)
                gi1.a r14 = gi1.C30151a.this
                ci1.k r4 = gi1.C30151a.m89967r3(r14)
                md0.u40 r5 = r13.f112639f
                gi1.a r14 = gi1.C30151a.this
                java.lang.String r14 = gi1.C30151a.m89964o3(r14)
                r1 = 0
                if (r14 != 0) goto L3b
                java.lang.String r14 = "activityId"
                kotlin.jvm.internal.Intrinsics.m123828w(r14)
                r6 = r1
                goto L3c
            L3b:
                r6 = r14
            L3c:
                boolean r14 = r13.f112640g
                if (r14 == 0) goto L4d
                gi1.a r14 = gi1.C30151a.this
                aw3.e0 r14 = r14.m89972A3()
                java.lang.Object r14 = r14.getValue()
                r1 = r14
                md0.fc0 r1 = (md0.DateInput) r1
            L4d:
                r7 = r1
                gi1.a r14 = gi1.C30151a.this
                java.util.List r8 = gi1.C30151a.m89966q3(r14)
                gi1.a r14 = gi1.C30151a.this
                md0.jc3 r9 = gi1.C30151a.m89969t3(r14)
                gi1.a r14 = gi1.C30151a.this
                md0.d1 r10 = gi1.C30151a.m89965p3(r14)
                gi1.a r14 = gi1.C30151a.this
                java.util.List r11 = gi1.C30151a.m89968s3(r14)
                r13.f112637d = r3
                r12 = r13
                java.lang.Object r14 = r4.m33660a(r5, r6, r7, r8, r9, r10, r11, r12)
                if (r14 != r0) goto L70
                goto L81
            L70:
                aw3.i r14 = (aw3.InterfaceC5604i) r14
                gi1.a$a$a r13 = new gi1.a$a$a
                gi1.a r1 = gi1.C30151a.this
                r13.<init>(r1)
                r12.f112637d = r2
                java.lang.Object r13 = r14.collect(r13, r12)
                if (r13 != r0) goto L82
            L81:
                return r0
            L82:
                kotlin.Unit r13 = kotlin.Unit.f159932a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: gi1.C30151a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LXOfferViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.viewmodel.LXOfferViewModel$getLXOfferUpdatedResult$1", m123675f = "LXOfferViewModel.kt", m123676l = {TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE, 104}, m123677m = "invokeSuspend")
    /* renamed from: gi1.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f112642d;

        /* renamed from: f */
        public final /* synthetic */ String f112644f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f112645g;

        /* renamed from: h */
        public final /* synthetic */ ActivityOfferFilterInput f112646h;

        /* compiled from: LXOfferViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: gi1.a$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C30151a f112647d;

            public a(C30151a c30151a) {
                this.f112647d = c30151a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<Offers> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f112647d._lxOfferUpdatedResult.setValue(abstractC76863d);
                Offers offersMo240752a = abstractC76863d.mo240752a();
                if (offersMo240752a != null) {
                    this.f112647d.m89976E3(offersMo240752a);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, ContextInput contextInput, ActivityOfferFilterInput activityOfferFilterInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f112644f = str;
            this.f112645g = contextInput;
            this.f112646h = activityOfferFilterInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30151a.this.new b(this.f112644f, this.f112645g, this.f112646h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x007a, code lost:
        
            if (((aw3.InterfaceC5604i) r15).collect(r14, r13) == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r14.f112642d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r15)
                goto L7d
            L12:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1a:
                kotlin.ResultKt.m122984b(r15)
                r13 = r14
                goto L6b
            L1f:
                kotlin.ResultKt.m122984b(r15)
                gi1.a r15 = gi1.C30151a.this
                ci1.k r4 = gi1.C30151a.m89967r3(r15)
                gi1.a r15 = gi1.C30151a.this
                java.lang.String r15 = gi1.C30151a.m89964o3(r15)
                if (r15 != 0) goto L36
                java.lang.String r15 = "activityId"
                kotlin.jvm.internal.Intrinsics.m123828w(r15)
                r15 = 0
            L36:
                r6 = r15
                gi1.a r15 = gi1.C30151a.this
                aw3.e0 r15 = r15.m89972A3()
                java.lang.Object r15 = r15.getValue()
                r8 = r15
                md0.fc0 r8 = (md0.DateInput) r8
                java.lang.String r15 = r14.f112644f
                if (r15 != 0) goto L4a
                java.lang.String r15 = ""
            L4a:
                r7 = r15
                gi1.a r15 = gi1.C30151a.this
                md0.jc3 r10 = gi1.C30151a.m89969t3(r15)
                gi1.a r15 = gi1.C30151a.this
                md0.d1 r11 = gi1.C30151a.m89965p3(r15)
                gi1.a r15 = gi1.C30151a.this
                java.util.List r12 = gi1.C30151a.m89968s3(r15)
                md0.u40 r5 = r14.f112645g
                md0.z2 r9 = r14.f112646h
                r14.f112642d = r3
                r13 = r14
                java.lang.Object r15 = r4.m33661b(r5, r6, r7, r8, r9, r10, r11, r12, r13)
                if (r15 != r0) goto L6b
                goto L7c
            L6b:
                aw3.i r15 = (aw3.InterfaceC5604i) r15
                gi1.a$b$a r14 = new gi1.a$b$a
                gi1.a r1 = gi1.C30151a.this
                r14.<init>(r1)
                r13.f112642d = r2
                java.lang.Object r14 = r15.collect(r14, r13)
                if (r14 != r0) goto L7d
            L7c:
                return r0
            L7d:
                kotlin.Unit r14 = kotlin.Unit.f159932a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: gi1.C30151a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C30151a(@NotNull C8235k lxOfferUseCase) {
        Intrinsics.checkNotNullParameter(lxOfferUseCase, "lxOfferUseCase");
        this.lxOfferUseCase = lxOfferUseCase;
        this.selectedDate = C5629u0.m25784a(new DateInput(0, 0, 0));
        this._dateSelectedIndex = C5629u0.m25784a(0);
        this._lxOfferLoadedResult = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._lxOfferUpdatedResult = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC5597e0<DateInput> m89972A3() {
        return this.selectedDate;
    }

    /* renamed from: B3 */
    public final void m89973B3(@NotNull String activityId, List<? extends EnumC47699f1> detailsViewOptions, jc3 shoppingPathType, ActivityDateRangeInput dateRangeInput, List<ActivityOfferNaturalKeyInput> selectedOffers) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.activityId = activityId;
        this.detailsViewOptions = detailsViewOptions;
        this.shoppingPathType = shoppingPathType;
        this.dateRangeInput = dateRangeInput;
        this.selectedOffers = selectedOffers;
    }

    /* renamed from: C3 */
    public final void m89974C3(DateInput date) {
        if (date != null) {
            this.selectedDate.setValue(date);
        }
    }

    /* renamed from: D3 */
    public final void m89975D3(int index) {
        this._dateSelectedIndex.setValue(Integer.valueOf(index));
    }

    /* renamed from: E3 */
    public final void m89976E3(@NotNull Offers offers) {
        Intrinsics.checkNotNullParameter(offers, "offers");
        LXOfferComponentResult lXOfferComponentResultMo240752a = m89979y3().getValue().mo240752a();
        LXOfferComponentResult lXOfferComponentResultM33650b = null;
        ArrayList arrayList = null;
        if (lXOfferComponentResultMo240752a != null) {
            List<Offers> listM33654e = lXOfferComponentResultMo240752a.m33654e();
            if (listM33654e != null) {
                List<Offers> list = listM33654e;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (Offers offers2 : list) {
                    if (Intrinsics.m123810e(offers2.getOfferId(), offers.getOfferId())) {
                        offers2 = offers;
                    }
                    arrayList.add(offers2);
                }
            }
            lXOfferComponentResultM33650b = LXOfferComponentResult.m33650b(lXOfferComponentResultMo240752a, arrayList, null, null, 6, null);
        }
        this._lxOfferLoadedResult.setValue(new AbstractC76863d.Success(lXOfferComponentResultM33650b, false, null, null, 14, null));
    }

    /* renamed from: w3 */
    public final void m89977w3(@NotNull ContextInput contextInput, boolean isDateSelected) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        this._lxOfferLoadedResult.setValue(new AbstractC76863d.Loading(null, null, 2, null));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(contextInput, isDateSelected, null), 3, null);
    }

    /* renamed from: x3 */
    public final void m89978x3(@NotNull ContextInput contextInput, String offerId, ActivityOfferFilterInput filterInput) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(offerId, contextInput, filterInput, null), 3, null);
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC5625s0<AbstractC76863d<LXOfferComponentResult>> m89979y3() {
        return this._lxOfferLoadedResult;
    }

    @NotNull
    /* renamed from: z3 */
    public final InterfaceC5625s0<AbstractC76863d<Offers>> m89980z3() {
        return this._lxOfferUpdatedResult;
    }
}

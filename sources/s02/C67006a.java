package s02;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import c02.AbstractC7318s;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import jo.DiscoveryCard;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryItemsGroup;
import jo.DiscoverySlimCard;
import jo.DiscoveryUILinkAction;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.ClientSideIncludeUISPrimeAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.UisPrimeClientSideAnalytics;
import ke.Uri;
import ko0.Event;
import ko0.LearnMoreSelected;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ln0.BundleSaveClosed;
import md0.uq4;
import md0.vr0;
import mn0.BundleSavePresented;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import pt2.TripsUINavigationAction;
import s30.ClientSideImpressionAnalytics;
import s30.TripsActionFields;
import s30.TripsActionOrActionContainerAction;
import s30.TripsButton;
import s30.TripsButtonFields;
import s30.TripsInlineActionToast;
import s30.TripsSaveItem;
import s30.TripsToast;
import s72.C68042r;
import tv2.C74245j0;
import tv2.C74247k0;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import wz1.C81191o1;
import xp0.ViewProductsSelected;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PersonalizedModuleListViewModel.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00020\u001d*\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R)\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%0+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, m122960d2 = {"Ls02/a;", "Landroidx/lifecycle/d1;", "Ltz2/v;", "tracking", "Lvj0/d;", "egSignalProvider", "<init>", "(Ltz2/v;Lvj0/d;)V", "Lc02/s;", "action", "", "s3", "(Lc02/s;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "selectedId", "Ltv2/j0;", "signal", "Ljo/y5;", "module", "t3", "(IILtv2/j0;Ljo/y5;)Ljo/y5;", "Ljo/c3;", "discoveryClientSideAnalytics", "v3", "(Ltz2/v;Ljo/c3;)V", "Lke/l;", "u3", "(Ljo/c3;)Lke/l;", "Ljo/b2$o;", "q3", "(Ljo/b2$o;Ltv2/j0;)Ljo/b2$o;", "d", "Ltz2/v;", "e", "Lvj0/d;", "Law3/d0;", "Lkotlin/Pair;", "", "", PhoneLaunchActivity.TAG, "Law3/d0;", "_openUrlFlow", "Law3/i0;", "g", "Law3/i0;", "r3", "()Law3/i0;", "openUrlFlow", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s02.a */
/* loaded from: classes19.dex */
public final class C67006a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d egSignalProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Pair<String, Boolean>> _openUrlFlow;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<Pair<String, Boolean>> openUrlFlow;

    /* compiled from: PersonalizedModuleListViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.viewmodels.PersonalizedModuleListViewModel$handlePMLInteraction$1", m123675f = "PersonalizedModuleListViewModel.kt", m123676l = {55}, m123677m = "invokeSuspend")
    /* renamed from: s02.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268207d;

        /* renamed from: f */
        public final /* synthetic */ String f268209f;

        /* renamed from: g */
        public final /* synthetic */ boolean f268210g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, boolean z14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f268209f = str;
            this.f268210g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C67006a.this.new a(this.f268209f, this.f268210g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f268207d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C67006a.this._openUrlFlow;
                Pair pair = new Pair(this.f268209f, Boxing.m123669a(this.f268210g));
                this.f268207d = 1;
                if (interfaceC5595d0.emit(pair, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PersonalizedModuleListViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.viewmodels.PersonalizedModuleListViewModel$handlePMLInteraction$3$1", m123675f = "PersonalizedModuleListViewModel.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: s02.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268211d;

        /* renamed from: f */
        public final /* synthetic */ String f268213f;

        /* renamed from: g */
        public final /* synthetic */ boolean f268214g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, boolean z14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f268213f = str;
            this.f268214g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C67006a.this.new b(this.f268213f, this.f268214g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f268211d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C67006a.this._openUrlFlow;
                Pair pair = new Pair(this.f268213f, Boxing.m123669a(this.f268214g));
                this.f268211d = 1;
                if (interfaceC5595d0.emit(pair, this) == objM68194g) {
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

    /* compiled from: PersonalizedModuleListViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.viewmodels.PersonalizedModuleListViewModel$handlePMLInteraction$4", m123675f = "PersonalizedModuleListViewModel.kt", m123676l = {89}, m123677m = "invokeSuspend")
    /* renamed from: s02.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268215d;

        /* renamed from: f */
        public final /* synthetic */ String f268217f;

        /* renamed from: g */
        public final /* synthetic */ boolean f268218g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, boolean z14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f268217f = str;
            this.f268218g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C67006a.this.new c(this.f268217f, this.f268218g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f268215d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C67006a.this._openUrlFlow;
                Pair pair = new Pair(this.f268217f, Boxing.m123669a(this.f268218g));
                this.f268215d = 1;
                if (interfaceC5595d0.emit(pair, this) == objM68194g) {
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

    /* compiled from: PersonalizedModuleListViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.viewmodels.PersonalizedModuleListViewModel$handlePMLInteraction$5$1", m123675f = "PersonalizedModuleListViewModel.kt", m123676l = {105}, m123677m = "invokeSuspend")
    /* renamed from: s02.a$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268219d;

        /* renamed from: f */
        public final /* synthetic */ String f268221f;

        /* renamed from: g */
        public final /* synthetic */ boolean f268222g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, boolean z14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f268221f = str;
            this.f268222g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C67006a.this.new d(this.f268221f, this.f268222g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f268219d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C67006a.this._openUrlFlow;
                Pair pair = new Pair(this.f268221f, Boxing.m123669a(this.f268222g));
                this.f268219d = 1;
                if (interfaceC5595d0.emit(pair, this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PersonalizedModuleListViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.viewmodels.PersonalizedModuleListViewModel$handlePMLInteraction$6", m123675f = "PersonalizedModuleListViewModel.kt", m123676l = {116}, m123677m = "invokeSuspend")
    /* renamed from: s02.a$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268223d;

        /* renamed from: f */
        public final /* synthetic */ String f268225f;

        /* renamed from: g */
        public final /* synthetic */ boolean f268226g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z14, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f268225f = str;
            this.f268226g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C67006a.this.new e(this.f268225f, this.f268226g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f268223d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C67006a.this._openUrlFlow;
                Pair pair = new Pair(this.f268225f, Boxing.m123669a(this.f268226g));
                this.f268223d = 1;
                if (interfaceC5595d0.emit(pair, this) == objM68194g) {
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PersonalizedModuleListViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.viewmodels.PersonalizedModuleListViewModel$handlePMLInteraction$8", m123675f = "PersonalizedModuleListViewModel.kt", m123676l = {161}, m123677m = "invokeSuspend")
    /* renamed from: s02.a$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268227d;

        /* renamed from: f */
        public final /* synthetic */ String f268229f;

        /* renamed from: g */
        public final /* synthetic */ boolean f268230g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z14, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f268229f = str;
            this.f268230g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C67006a.this.new f(this.f268229f, this.f268230g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f268227d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C67006a.this._openUrlFlow;
                Pair pair = new Pair(this.f268229f, Boxing.m123669a(this.f268230g));
                this.f268227d = 1;
                if (interfaceC5595d0.emit(pair, this) == objM68194g) {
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
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PersonalizedModuleListViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.viewmodels.PersonalizedModuleListViewModel$handlePMLInteraction$9$1", m123675f = "PersonalizedModuleListViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: s02.a$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268231d;

        /* renamed from: e */
        public final /* synthetic */ TripsToast f268232e;

        /* renamed from: f */
        public final /* synthetic */ C67006a f268233f;

        /* renamed from: g */
        public final /* synthetic */ TripsToastSignalPayload f268234g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(TripsToast tripsToast, C67006a c67006a, TripsToastSignalPayload tripsToastSignalPayload, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f268232e = tripsToast;
            this.f268233f = c67006a;
            this.f268234g = tripsToastSignalPayload;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f268232e, this.f268233f, this.f268234g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f268231d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C67008c.m210068a("Toast: " + this.f268232e.getPrimary());
            this.f268233f.egSignalProvider.publish(new C74247k0(this.f268234g));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C67006a(@NotNull InterfaceC74590v tracking, @NotNull InterfaceC77835d egSignalProvider) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        this.tracking = tracking;
        this.egSignalProvider = egSignalProvider;
        InterfaceC5595d0<Pair<String, Boolean>> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 6, null);
        this._openUrlFlow = interfaceC5595d0M25715b;
        this.openUrlFlow = interfaceC5595d0M25715b;
    }

    /* renamed from: q3 */
    public final DiscoveryCard.TripSaveItem m210062q3(DiscoveryCard.TripSaveItem tripSaveItem, C74245j0 c74245j0) {
        return DiscoveryCard.TripSaveItem.m111697b(tripSaveItem, null, TripsSaveItem.m213079b(tripSaveItem.getTripsSaveItem(), null, c74245j0.getPayload().getToggleState(), null, null, null, null, null, null, null, 509, null), 1, null);
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5605i0<Pair<String, Boolean>> m210063r3() {
        return this.openUrlFlow;
    }

    /* renamed from: s3 */
    public final void m210064s3(@NotNull AbstractC7318s action) {
        TripsButton.ButtonAction buttonAction;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        TripsActionFields tripsActionFields;
        TripsActionFields.Analytics analytics;
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;
        TripsButtonFields tripsButtonFields;
        TripsButtonFields.Accessibility accessibility;
        TripsButtonFields tripsButtonFields2;
        vr0 eventType;
        TripsInlineActionToast.Button button;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        ClientSideImpressionAnalytics.UisPrimeAnalytics uisPrimeAnalytics;
        String value;
        boolean z14;
        UiLinkAction uiLinkAction;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        UiLinkAction uiLinkAction3;
        UiLinkAction.Analytics analytics2;
        DiscoveryUILinkAction.Resource resource2;
        Uri uri2;
        DiscoveryUILinkAction.Analytics analytics3;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC7318s.j) {
            AbstractC7318s.j jVar = (AbstractC7318s.j) action;
            DiscoveryClientSideAnalytics discoveryClientSideAnalytics = jVar.getData().getDiscoveryUILinkAction().getAnalytics().getDiscoveryClientSideAnalytics();
            String value2 = jVar.getData().getDiscoveryUILinkAction().getResource().getUri().getValue();
            z14 = jVar.getData().getDiscoveryUILinkAction().getTarget() == uq4.f202406g;
            m210067v3(this.tracking, discoveryClientSideAnalytics);
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(value2, z14, null), 3, null);
            return;
        }
        if (action instanceof AbstractC7318s.h) {
            AbstractC7318s.h hVar = (AbstractC7318s.h) action;
            DiscoveryUILinkAction discoveryUILinkAction = hVar.getData().getDiscoveryUILinkAction();
            DiscoveryClientSideAnalytics discoveryClientSideAnalytics2 = (discoveryUILinkAction == null || (analytics3 = discoveryUILinkAction.getAnalytics()) == null) ? null : analytics3.getDiscoveryClientSideAnalytics();
            DiscoveryUILinkAction discoveryUILinkAction2 = hVar.getData().getDiscoveryUILinkAction();
            String value3 = (discoveryUILinkAction2 == null || (resource2 = discoveryUILinkAction2.getResource()) == null || (uri2 = resource2.getUri()) == null) ? null : uri2.getValue();
            DiscoveryUILinkAction discoveryUILinkAction3 = hVar.getData().getDiscoveryUILinkAction();
            z14 = (discoveryUILinkAction3 != null ? discoveryUILinkAction3.getTarget() : null) == uq4.f202406g;
            if (discoveryClientSideAnalytics2 != null) {
                m210067v3(this.tracking, discoveryClientSideAnalytics2);
            }
            if (value3 != null) {
                C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(value3, z14, null), 3, null);
                return;
            }
            return;
        }
        if (action instanceof AbstractC7318s.d) {
            m210067v3(this.tracking, ((AbstractC7318s.d) action).getData());
            return;
        }
        if (action instanceof AbstractC7318s.l) {
            m210067v3(this.tracking, ((AbstractC7318s.l) action).getData());
            return;
        }
        if (action instanceof AbstractC7318s.m) {
            AbstractC7318s.m mVar = (AbstractC7318s.m) action;
            DiscoveryClientSideAnalytics discoveryClientSideAnalytics3 = mVar.getData().getAnalytics().getDiscoveryClientSideAnalytics();
            String value4 = mVar.getData().getResource().getUri().getValue();
            z14 = mVar.getData().getTarget() == uq4.f202406g;
            m210067v3(this.tracking, discoveryClientSideAnalytics3);
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(value4, z14, null), 3, null);
            return;
        }
        if (action instanceof AbstractC7318s.n) {
            AbstractC7318s.n nVar = (AbstractC7318s.n) action;
            DiscoverySlimCard.OnUILinkAction onUILinkAction = nVar.getData().getOnUILinkAction();
            ClientSideAnalytics clientSideAnalytics = (onUILinkAction == null || (uiLinkAction3 = onUILinkAction.getUiLinkAction()) == null || (analytics2 = uiLinkAction3.getAnalytics()) == null) ? null : analytics2.getClientSideAnalytics();
            DiscoverySlimCard.OnUILinkAction onUILinkAction2 = nVar.getData().getOnUILinkAction();
            String value5 = (onUILinkAction2 == null || (uiLinkAction2 = onUILinkAction2.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
            DiscoverySlimCard.OnUILinkAction onUILinkAction3 = nVar.getData().getOnUILinkAction();
            z14 = ((onUILinkAction3 == null || (uiLinkAction = onUILinkAction3.getUiLinkAction()) == null) ? null : uiLinkAction.getTarget()) == uq4.f202406g;
            C68042r.m213549l(this.tracking, clientSideAnalytics);
            if (value5 != null) {
                C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(value5, z14, null), 3, null);
                return;
            }
            return;
        }
        if (action instanceof AbstractC7318s.s) {
            AbstractC7318s.s sVar = (AbstractC7318s.s) action;
            DiscoveryClientSideAnalytics discoveryClientSideAnalyticsM256705p = C81191o1.m256705p(sVar.getData().getAnalytics().getClientSideAnalytics());
            String value6 = sVar.getData().getResource().getUri().getValue();
            z14 = sVar.getData().getTarget() == uq4.f202406g;
            m210067v3(this.tracking, discoveryClientSideAnalyticsM256705p);
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(value6, z14, null), 3, null);
            return;
        }
        if (action instanceof AbstractC7318s.p) {
            DiscoveryClientSideAnalytics data = ((AbstractC7318s.p) action).getData();
            if (data != null) {
                m210067v3(this.tracking, data);
                return;
            }
            return;
        }
        if (action instanceof AbstractC7318s.r) {
            m210067v3(this.tracking, C81191o1.m256705p(((AbstractC7318s.r) action).getData()));
            return;
        }
        if (action instanceof AbstractC7318s.q) {
            AbstractC7318s.q qVar = (AbstractC7318s.q) action;
            m210067v3(this.tracking, C81191o1.m256705p(qVar.getData()));
            AbstractC7318s.q.a cardType = qVar.getCardType();
            if (cardType instanceof AbstractC7318s.q.a.BundleAndSave) {
                this.tracking.track(new LearnMoreSelected(new Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null)), ((AbstractC7318s.q.a.BundleAndSave) cardType).getPayload());
                return;
            } else {
                if (cardType != null) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
        }
        if (action instanceof AbstractC7318s.a) {
            AbstractC7318s.a aVar = (AbstractC7318s.a) action;
            this.tracking.track(new ViewProductsSelected(new xp0.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null)), aVar.getData().getClickAnalytics());
            HttpURI httpURI = aVar.getData().getResource().getUri().getHttpURI();
            if (httpURI == null || (value = httpURI.getValue()) == null) {
                value = aVar.getData().getResource().getUri().getValue();
            }
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new f(value, aVar.getData().getTarget() == uq4.f202406g, null), 3, null);
            return;
        }
        if (action instanceof AbstractC7318s.b) {
            this.tracking.track(new BundleSavePresented(new mn0.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null)), ((AbstractC7318s.b) action).getPayload());
            return;
        }
        if (action instanceof AbstractC7318s.c) {
            AbstractC7318s.c cVar = (AbstractC7318s.c) action;
            m210067v3(this.tracking, C81191o1.m256705p(cVar.getData()));
            this.tracking.track(new BundleSaveClosed(new ln0.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null)), cVar.getPayload());
            return;
        }
        if (action instanceof AbstractC7318s.t) {
            this.egSignalProvider.publish(new C74273y(InterfaceC74271w0.c.f300125a, null, 2, null));
            return;
        }
        if (action instanceof AbstractC7318s.o) {
            C68042r.m213549l(this.tracking, ((AbstractC7318s.o) action).getData());
            return;
        }
        if (!(action instanceof AbstractC7318s.u)) {
            if (action instanceof AbstractC7318s.e) {
                m210067v3(this.tracking, ((AbstractC7318s.e) action).getData());
                return;
            } else if (action instanceof AbstractC7318s.g) {
                m210067v3(this.tracking, ((AbstractC7318s.g) action).getData());
                return;
            } else {
                if (action instanceof AbstractC7318s.f) {
                    m210067v3(this.tracking, ((AbstractC7318s.f) action).getData());
                    return;
                }
                return;
            }
        }
        TripsToast toast = ((AbstractC7318s.u) action).getTripsViewData().getToast();
        if (toast != null) {
            TripsToast.ImpressionTracking impressionTracking = toast.getImpressionTracking();
            ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics = (impressionTracking == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null || (uisPrimeAnalytics = clientSideImpressionAnalytics.getUisPrimeAnalytics()) == null) ? null : uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics();
            TripsInlineActionToast tripsInlineActionToast = toast.getTripsInlineActionToast();
            TripsButton tripsButton = (tripsInlineActionToast == null || (button = tripsInlineActionToast.getButton()) == null) ? null : button.getTripsButton();
            String primary = toast.getPrimary();
            String string = (clientSideIncludeUISPrimeAnalytics == null || (eventType = clientSideIncludeUISPrimeAnalytics.getEventType()) == null) ? null : eventType.toString();
            if (string == null) {
                string = "";
            }
            String referrerId = clientSideIncludeUISPrimeAnalytics != null ? clientSideIncludeUISPrimeAnalytics.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            String linkName = clientSideIncludeUISPrimeAnalytics != null ? clientSideIncludeUISPrimeAnalytics.getLinkName() : null;
            TripsToastSignalPayload tripsToastSignalPayload = new TripsToastSignalPayload(primary, (tripsButton == null || (tripsButtonFields2 = tripsButton.getTripsButtonFields()) == null) ? null : tripsButtonFields2.getPrimary(), new TripsUINavigationAction("", false, false, (tripsButton == null || (tripsButtonFields = tripsButton.getTripsButtonFields()) == null || (accessibility = tripsButtonFields.getAccessibility()) == null) ? null : accessibility.getLabel(), (tripsButton == null || (buttonAction = tripsButton.getButtonAction()) == null || (tripsActionOrActionContainerAction = buttonAction.getTripsActionOrActionContainerAction()) == null || (tripsActionFields = tripsActionOrActionContainerAction.getTripsActionFields()) == null || (analytics = tripsActionFields.getAnalytics()) == null || (uisPrimeClientSideAnalytics = analytics.getUisPrimeClientSideAnalytics()) == null) ? null : new ClientSideAnalytics(uisPrimeClientSideAnalytics.getLinkName(), uisPrimeClientSideAnalytics.getReferrerId(), vr0.f205000g), 6, null), null, null, new ClientSideImpressionEventAnalytics(string, referrerId, linkName != null ? linkName : ""), false, null, 216, null);
            this.egSignalProvider.publish(new C74273y(InterfaceC74271w0.a.f300123a, null, 2, null));
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new g(toast, this, tripsToastSignalPayload, null), 3, null);
        }
    }

    @NotNull
    /* renamed from: t3 */
    public final DiscoveryItemsGroup m210065t3(int index, int selectedId, @NotNull C74245j0 signal, @NotNull DiscoveryItemsGroup module) {
        DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCardM111674a;
        DiscoveryCard.TripSaveItem tripSaveItem;
        DiscoveryCard.TripSaveItem tripSaveItem2;
        DiscoveryCard.TripSaveItem tripSaveItem3;
        TripsSaveItem tripsSaveItem;
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(module, "module");
        if (index != selectedId) {
            return module;
        }
        List<DiscoveryItemsGroup.Card> listM112619c = module.m112619c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM112619c, 10));
        for (DiscoveryItemsGroup.Card cardM112626b : listM112619c) {
            DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = cardM112626b.getDiscoveryCard().getOnGenericDiscoveryCard();
            if (Intrinsics.m123810e((onGenericDiscoveryCard == null || (tripSaveItem3 = onGenericDiscoveryCard.getTripSaveItem()) == null || (tripsSaveItem = tripSaveItem3.getTripsSaveItem()) == null) ? null : tripsSaveItem.getItemId(), signal.getPayload().getItemId())) {
                DiscoveryCard discoveryCard = cardM112626b.getDiscoveryCard();
                DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard2 = cardM112626b.getDiscoveryCard().getOnGenericDiscoveryCard();
                if (onGenericDiscoveryCard2 != null) {
                    DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard3 = cardM112626b.getDiscoveryCard().getOnGenericDiscoveryCard();
                    if (onGenericDiscoveryCard3 != null && (tripSaveItem2 = onGenericDiscoveryCard3.getTripSaveItem()) != null) {
                        if (m210062q3(tripSaveItem2, signal) != null) {
                            DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard4 = cardM112626b.getDiscoveryCard().getOnGenericDiscoveryCard();
                            tripSaveItem = onGenericDiscoveryCard4 != null ? onGenericDiscoveryCard4.getTripSaveItem() : null;
                        }
                        onGenericDiscoveryCardM111674a = onGenericDiscoveryCard2.m111674a((16127 & 1) != 0 ? onGenericDiscoveryCard2.__typename : null, (16127 & 2) != 0 ? onGenericDiscoveryCard2.id : null, (16127 & 4) != 0 ? onGenericDiscoveryCard2.heading : null, (16127 & 8) != 0 ? onGenericDiscoveryCard2.media : null, (16127 & 16) != 0 ? onGenericDiscoveryCard2.badges : null, (16127 & 32) != 0 ? onGenericDiscoveryCard2.detailsList : null, (16127 & 64) != 0 ? onGenericDiscoveryCard2.rating : null, (16127 & 128) != 0 ? onGenericDiscoveryCard2.legacyPrice : null, (16127 & 256) != 0 ? onGenericDiscoveryCard2.tripSaveItem : tripSaveItem, (16127 & 512) != 0 ? onGenericDiscoveryCard2.impression : null, (16127 & 1024) != 0 ? onGenericDiscoveryCard2.render : null, (16127 & 2048) != 0 ? onGenericDiscoveryCard2.cardAction : null, (16127 & 4096) != 0 ? onGenericDiscoveryCard2.starRating : null, (16127 & Segment.SIZE) != 0 ? onGenericDiscoveryCard2.uniqueness : null);
                    }
                    tripSaveItem = null;
                    onGenericDiscoveryCardM111674a = onGenericDiscoveryCard2.m111674a((16127 & 1) != 0 ? onGenericDiscoveryCard2.__typename : null, (16127 & 2) != 0 ? onGenericDiscoveryCard2.id : null, (16127 & 4) != 0 ? onGenericDiscoveryCard2.heading : null, (16127 & 8) != 0 ? onGenericDiscoveryCard2.media : null, (16127 & 16) != 0 ? onGenericDiscoveryCard2.badges : null, (16127 & 32) != 0 ? onGenericDiscoveryCard2.detailsList : null, (16127 & 64) != 0 ? onGenericDiscoveryCard2.rating : null, (16127 & 128) != 0 ? onGenericDiscoveryCard2.legacyPrice : null, (16127 & 256) != 0 ? onGenericDiscoveryCard2.tripSaveItem : tripSaveItem, (16127 & 512) != 0 ? onGenericDiscoveryCard2.impression : null, (16127 & 1024) != 0 ? onGenericDiscoveryCard2.render : null, (16127 & 2048) != 0 ? onGenericDiscoveryCard2.cardAction : null, (16127 & 4096) != 0 ? onGenericDiscoveryCard2.starRating : null, (16127 & Segment.SIZE) != 0 ? onGenericDiscoveryCard2.uniqueness : null);
                } else {
                    onGenericDiscoveryCardM111674a = null;
                }
                cardM112626b = DiscoveryItemsGroup.Card.m112626b(cardM112626b, null, DiscoveryCard.m111648b(discoveryCard, null, onGenericDiscoveryCardM111674a, null, null, null, 29, null), 1, null);
            }
            arrayList.add(cardM112626b);
        }
        return DiscoveryItemsGroup.m112617b(module, null, null, null, arrayList, null, null, null, 119, null);
    }

    /* renamed from: u3 */
    public final ClientSideAnalytics m210066u3(DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
        return new ClientSideAnalytics(discoveryClientSideAnalytics.getLinkName(), discoveryClientSideAnalytics.getReferrerId(), discoveryClientSideAnalytics.getEventType());
    }

    /* renamed from: v3 */
    public final void m210067v3(InterfaceC74590v interfaceC74590v, DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
        C68042r.m213549l(interfaceC74590v, m210066u3(discoveryClientSideAnalytics));
    }
}

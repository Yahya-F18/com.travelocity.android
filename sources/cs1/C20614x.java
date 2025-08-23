package cs1;

import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4095g1;
import as1.AnalyticsUiState;
import as1.InterfaceC5358a;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import bk0.ViewMetadata;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cs1.InterfaceC20613w;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import jg1.CommunicationCenterEntryPointQuery;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import tr1.C74043a;
import ur1.C76257d;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: InboxViewModel.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00039\u001d:B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020*0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010(R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00107\u001a\b\u0012\u0004\u0012\u000202018\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u0006;"}, m122960d2 = {"Lcs1/x;", "Landroidx/lifecycle/d1;", "Las1/a;", "La03/n;", "Ljg1/d$d;", "sharedUIViewModel", "Lur1/d;", "clickProvider", "Ltr1/a;", "analytics", "<init>", "(La03/n;Lur1/d;Ltr1/a;)V", "Ljg1/d;", "query", "Lbk0/d;", "viewMetaData", "", "z3", "(Ljg1/d;Lbk0/d;)V", "x3", "()V", "Luz2/d$c;", "result", "", "Lcs1/v;", "w3", "(Luz2/d$c;)Ljava/util/List;", "v3", "()Ljava/util/List;", "d", "La03/n;", "e", "Lur1/d;", PhoneLaunchActivity.TAG, "Ltr1/a;", "getAnalytics", "()Ltr1/a;", "Law3/e0;", "Lcs1/x$d;", "g", "Law3/e0;", "internalState", "Lcs1/x$c;", "h", "externalState", "", "i", "Z", "forceUpdate", "Law3/s0;", "Lcs1/w;", "j", "Law3/s0;", "getUiState", "()Law3/s0;", "uiState", "k", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cs1.x */
/* loaded from: classes18.dex */
public final class C20614x extends AbstractC4086d1 implements InterfaceC5358a {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: l */
    public static final int f71126l = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<CommunicationCenterEntryPointQuery.Data> sharedUIViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C76257d clickProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C74043a analytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<InternalState> internalState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ExternalState> externalState;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean forceUpdate;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<InterfaceC20613w> uiState;

    /* compiled from: InboxViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.InboxViewModel$1", m123675f = "InboxViewModel.kt", m123676l = {112}, m123677m = "invokeSuspend")
    /* renamed from: cs1.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f71134d;

        /* compiled from: InboxViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: cs1.x$a$a, reason: collision with other inner class name */
        public static final class C89616a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C20614x f71136d;

            public C89616a(C20614x c20614x) {
                this.f71136d = c20614x;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<CommunicationCenterEntryPointQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object value;
                if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    this.f71136d.forceUpdate = true;
                    InterfaceC5597e0 interfaceC5597e0 = this.f71136d.externalState;
                    do {
                        value = interfaceC5597e0.getValue();
                    } while (!interfaceC5597e0.compareAndSet(value, ((ExternalState) value).m60458a(abstractC76863d)));
                }
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C20614x.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f71134d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 state = C20614x.this.sharedUIViewModel.getState();
                C89616a c89616a = new C89616a(C20614x.this);
                this.f71134d = 1;
                if (state.collect(c89616a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InboxViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lcs1/x$b;", "", "<init>", "()V", "Ljg1/d$d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljg1/d$d;)I", "b", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.x$b, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: InboxViewModel.kt */
        @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcs1/x$b$a;", "Landroidx/lifecycle/g1$d;", "La03/n;", "Ljg1/d$d;", "sharedUIViewModel", "Lur1/d;", "clickProvider", "Ltr1/a;", "analytics", "<init>", "(La03/n;Lur1/d;Ltr1/a;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "Lw4/a;", "extras", "create", "(Ljava/lang/Class;Lw4/a;)Landroidx/lifecycle/d1;", "b", "La03/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lur1/d;", "d", "Ltr1/a;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: cs1.x$b$a */
        public static final class a extends C4095g1.d {

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC0087n<CommunicationCenterEntryPointQuery.Data> sharedUIViewModel;

            /* renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final C76257d clickProvider;

            /* renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final C74043a analytics;

            public a(@NotNull InterfaceC0087n<CommunicationCenterEntryPointQuery.Data> sharedUIViewModel, @NotNull C76257d clickProvider, @NotNull C74043a analytics) {
                Intrinsics.checkNotNullParameter(sharedUIViewModel, "sharedUIViewModel");
                Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
                Intrinsics.checkNotNullParameter(analytics, "analytics");
                this.sharedUIViewModel = sharedUIViewModel;
                this.clickProvider = clickProvider;
                this.analytics = analytics;
            }

            @Override // androidx.view.C4095g1.d, androidx.view.C4095g1.c
            @NotNull
            public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass, @NotNull AbstractC78835a extras) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                Intrinsics.checkNotNullParameter(extras, "extras");
                return new C20614x(this.sharedUIViewModel, this.clickProvider, this.analytics);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m60456a(@NotNull CommunicationCenterEntryPointQuery.Data data) {
            Intrinsics.checkNotNullParameter(data, "<this>");
            Integer messageUnseenCount = data.getCommunicationCenterEntryPoint().getMessageUnseenCount();
            if (messageUnseenCount != null) {
                return messageUnseenCount.intValue();
            }
            return -1;
        }

        /* renamed from: b */
        public final int m60457b(@NotNull CommunicationCenterEntryPointQuery.Data data) {
            Intrinsics.checkNotNullParameter(data, "<this>");
            Integer notificationUnseenCount = data.getCommunicationCenterEntryPoint().getNotificationUnseenCount();
            if (notificationUnseenCount != null) {
                return notificationUnseenCount.intValue();
            }
            return -1;
        }

        public Companion() {
        }
    }

    /* compiled from: InboxViewModel.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcs1/x$c;", "", "Luz2/d;", "Ljg1/d$d;", "query", "<init>", "(Luz2/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luz2/d;)Lcs1/x$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Luz2/d;", "b", "()Luz2/d;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.x$c, reason: from toString */
    public static final /* data */ class ExternalState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<CommunicationCenterEntryPointQuery.Data> query;

        /* JADX WARN: Multi-variable type inference failed */
        public ExternalState() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final ExternalState m60458a(@NotNull AbstractC76863d<CommunicationCenterEntryPointQuery.Data> query) {
            Intrinsics.checkNotNullParameter(query, "query");
            return new ExternalState(query);
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC76863d<CommunicationCenterEntryPointQuery.Data> m60459b() {
            return this.query;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExternalState) && Intrinsics.m123810e(this.query, ((ExternalState) other).query);
        }

        public int hashCode() {
            return this.query.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExternalState(query=" + this.query + ")";
        }

        public ExternalState(@NotNull AbstractC76863d<CommunicationCenterEntryPointQuery.Data> query) {
            Intrinsics.checkNotNullParameter(query, "query");
            this.query = query;
        }

        public /* synthetic */ ExternalState(AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
        }
    }

    /* compiled from: InboxViewModel.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcs1/x$d;", "", "", "Lcs1/v;", "tabs", "<init>", "(Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Lcs1/x$d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.x$d, reason: from toString */
    public static final /* data */ class InternalState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InboxTabUiState> tabs;

        public InternalState(@NotNull List<InboxTabUiState> tabs) {
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            this.tabs = tabs;
        }

        @NotNull
        /* renamed from: a */
        public final InternalState m60460a(@NotNull List<InboxTabUiState> tabs) {
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            return new InternalState(tabs);
        }

        @NotNull
        /* renamed from: b */
        public final List<InboxTabUiState> m60461b() {
            return this.tabs;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InternalState) && Intrinsics.m123810e(this.tabs, ((InternalState) other).tabs);
        }

        public int hashCode() {
            return this.tabs.hashCode();
        }

        @NotNull
        public String toString() {
            return "InternalState(tabs=" + this.tabs + ")";
        }
    }

    /* compiled from: InboxViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lcs1/x$c;", "external", "Lcs1/x$d;", "internal", "Lcs1/w;", "<anonymous>", "(Lcs1/x$c;Lcs1/x$d;)Lcs1/w;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.InboxViewModel$uiState$1", m123675f = "InboxViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: cs1.x$e */
    public static final class e extends SuspendLambda implements Function3<ExternalState, InternalState, Continuation<? super InterfaceC20613w>, Object> {

        /* renamed from: d */
        public int f71142d;

        /* renamed from: e */
        public /* synthetic */ Object f71143e;

        /* renamed from: f */
        public /* synthetic */ Object f71144f;

        public e(Continuation<? super e> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            AbstractC76863d.Success success;
            C23268a.m68194g();
            if (this.f71142d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ExternalState externalState = (ExternalState) this.f71143e;
            InternalState internalState = (InternalState) this.f71144f;
            AbstractC76863d<CommunicationCenterEntryPointQuery.Data> abstractC76863dM60459b = externalState.m60459b();
            if ((abstractC76863dM60459b instanceof AbstractC76863d.Loading) || (abstractC76863dM60459b instanceof AbstractC76863d.Error)) {
                return new InterfaceC20613w.a(internalState.m60461b());
            }
            if (!(abstractC76863dM60459b instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            if (C20614x.this.forceUpdate) {
                C20614x.this.forceUpdate = false;
                InterfaceC5597e0 interfaceC5597e0 = C20614x.this.internalState;
                C20614x c20614x = C20614x.this;
                do {
                    value = interfaceC5597e0.getValue();
                    success = (AbstractC76863d.Success) abstractC76863dM60459b;
                } while (!interfaceC5597e0.compareAndSet(value, ((InternalState) value).m60460a(c20614x.m60451w3(success))));
                C76257d c76257d = C20614x.this.clickProvider;
                Companion companion = C20614x.INSTANCE;
                c76257d.m238895j(companion.m60457b((CommunicationCenterEntryPointQuery.Data) success.mo240752a()), companion.m60456a((CommunicationCenterEntryPointQuery.Data) success.mo240752a()));
            }
            return new InterfaceC20613w.b(internalState.m60461b());
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ExternalState externalState, InternalState internalState, Continuation<? super InterfaceC20613w> continuation) {
            e eVar = C20614x.this.new e(continuation);
            eVar.f71143e = externalState;
            eVar.f71144f = internalState;
            return eVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20614x(@NotNull InterfaceC0087n<CommunicationCenterEntryPointQuery.Data> sharedUIViewModel, @NotNull C76257d clickProvider, @NotNull C74043a analytics) {
        Intrinsics.checkNotNullParameter(sharedUIViewModel, "sharedUIViewModel");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.sharedUIViewModel = sharedUIViewModel;
        this.clickProvider = clickProvider;
        this.analytics = analytics;
        InterfaceC5597e0<InternalState> interfaceC5597e0M25784a = C5629u0.m25784a(new InternalState(m60450v3()));
        this.internalState = interfaceC5597e0M25784a;
        InterfaceC5597e0<ExternalState> interfaceC5597e0M25784a2 = C5629u0.m25784a(new ExternalState(null, 1, 0 == true ? 1 : 0));
        this.externalState = interfaceC5597e0M25784a2;
        this.uiState = C5608k.m25683d0(C5608k.m25660K(interfaceC5597e0M25784a2, interfaceC5597e0M25784a, new e(null)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new InterfaceC20613w.a(m60450v3()));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    @Override // as1.InterfaceC5358a
    @NotNull
    public C74043a getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final InterfaceC5625s0<InterfaceC20613w> getUiState() {
        return this.uiState;
    }

    /* renamed from: v3 */
    public final List<InboxTabUiState> m60450v3() {
        EnumC20611u enumC20611u = EnumC20611u.f71112d;
        C74043a.Companion companion = C74043a.INSTANCE;
        return C41063f.m123530q(new InboxTabUiState(enumC20611u, companion.m233495g(), AnalyticsUiState.m24992b(companion.m233496h(), null, C41405k.m130407J("CommunicationCenter.NotificationsTab.<TabStatus>.Impression", "<TabStatus>", "false", false, 4, null), false, 5, null), false), new InboxTabUiState(EnumC20611u.f71113e, companion.m233493e(), AnalyticsUiState.m24992b(companion.m233494f(), null, C41405k.m130407J("CommunicationCenter.MessagesTab.<TabStatus>.Impression", "<TabStatus>", "false", false, 4, null), false, 5, null), false));
    }

    /* renamed from: w3 */
    public final List<InboxTabUiState> m60451w3(AbstractC76863d.Success<CommunicationCenterEntryPointQuery.Data> result) {
        Companion companion = INSTANCE;
        boolean z14 = companion.m60457b(result.mo240752a()) > 0;
        boolean z15 = companion.m60456a(result.mo240752a()) > 0;
        EnumC20611u enumC20611u = EnumC20611u.f71112d;
        C74043a.Companion companion2 = C74043a.INSTANCE;
        return C41063f.m123530q(new InboxTabUiState(enumC20611u, companion2.m233495g(), AnalyticsUiState.m24992b(companion2.m233496h(), null, C41405k.m130407J("CommunicationCenter.NotificationsTab.<TabStatus>.Impression", "<TabStatus>", String.valueOf(z14), false, 4, null), false, 5, null), z14), new InboxTabUiState(EnumC20611u.f71113e, companion2.m233493e(), AnalyticsUiState.m24992b(companion2.m233494f(), null, C41405k.m130407J("CommunicationCenter.MessagesTab.<TabStatus>.Impression", "<TabStatus>", String.valueOf(z15), false, 4, null), false, 5, null), z15));
    }

    /* renamed from: x3 */
    public final void m60452x3() {
        InternalState value;
        InternalState internalState;
        ArrayList arrayList;
        InterfaceC5597e0<InternalState> interfaceC5597e0 = this.internalState;
        do {
            value = interfaceC5597e0.getValue();
            internalState = value;
            List<InboxTabUiState> listM60461b = internalState.m60461b();
            arrayList = new ArrayList(C41064g.m123540y(listM60461b, 10));
            for (InboxTabUiState inboxTabUiStateM60434b : listM60461b) {
                if (inboxTabUiStateM60434b.getType() == EnumC20611u.f71112d) {
                    inboxTabUiStateM60434b = InboxTabUiState.m60434b(inboxTabUiStateM60434b, null, null, AnalyticsUiState.m24992b(C74043a.INSTANCE.m233496h(), null, C41405k.m130407J("CommunicationCenter.NotificationsTab.<TabStatus>.Impression", "<TabStatus>", "false", false, 4, null), false, 5, null), false, 3, null);
                }
                arrayList.add(inboxTabUiStateM60434b);
            }
        } while (!interfaceC5597e0.compareAndSet(value, internalState.m60460a(arrayList)));
    }

    /* renamed from: y3 */
    public void m60453y3(AnalyticsUiState analyticsUiState) {
        InterfaceC5358a.a.m24988a(this, analyticsUiState);
    }

    /* renamed from: z3 */
    public final void m60454z3(@NotNull CommunicationCenterEntryPointQuery query, ViewMetadata viewMetaData) {
        Intrinsics.checkNotNullParameter(query, "query");
        InterfaceC0087n.a.m244b(this.sharedUIViewModel, query, null, null, false, viewMetaData, 14, null);
    }
}

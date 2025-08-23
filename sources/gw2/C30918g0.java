package gw2;

import a03.InterfaceC0087n;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import du3.C23268a;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pb0.SharedUIAndroid_TripManageExternalItemsQuery;
import rb0.ManageExternalItemsEntryPointCard;
import rb0.ManageExternalItemsEntryPointEmptyStateAction;
import rb0.ManageExternalItemsEntryPointLinkEmailAction;
import rb0.ManageExternalItemsEntryPointManageItemsAction;
import rb0.ManageExternalItemsEntryPointOnboardingAction;
import rb0.ManageExternalItemsForwardEmailAction;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv2.C84037a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ExternalItemsCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001c<BA\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001bJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010\u001dJ\u001e\u0010\"\u001a\u00020\u00122\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0 H\u0082@¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010.R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020-008\u0006¢\u0006\f\n\u0004\b\u001a\u00101\u001a\u0004\b*\u00102R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002040,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010.R\u001d\u00107\u001a\b\u0012\u0004\u0012\u000204008\u0006¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b(\u00102R\u0014\u0010;\u001a\u0002088\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006="}, m122960d2 = {"Lgw2/g0;", "Lxv3/o0;", "scope", "Ltz2/v;", "tracking", "Lpb0/a;", "query", "Luz2/f;", "fetchStrategy", "Lwz2/a;", "cacheStrategy", "La03/n;", "Lpb0/a$b;", "sharedUIViewModel", "<init>", "(Lxv3/o0;Ltz2/v;Lpb0/a;Luz2/f;Lwz2/a;La03/n;)V", "", "refresh", "", PhoneLaunchActivity.TAG, "(Z)V", "Lke/n;", "analytics", "j", "(Lke/n;)V", "Lke/l;", "k", "(Lke/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "d", "e", "Luz2/d;", "result", "l", "(Luz2/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ltz2/v;", "Lpb0/a;", "g", "Luz2/f;", "h", "Lwz2/a;", "i", "La03/n;", "Law3/e0;", "Lgw2/g0$c;", "Law3/e0;", "_state", "Law3/s0;", "Law3/s0;", "()Law3/s0;", "state", "Lgw2/g0$b;", "_externalItemsSheetState", "m", "manageItemsSheetState", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gw2.g0 */
/* loaded from: classes2.dex */
public final class C30918g0 implements InterfaceC84103o0 {

    /* renamed from: d */
    public final /* synthetic */ InterfaceC84103o0 f115610d;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final SharedUIAndroid_TripManageExternalItemsQuery query;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final EnumC76865f fetchStrategy;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final EnumC81214a cacheStrategy;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<SharedUIAndroid_TripManageExternalItemsQuery.Data> sharedUIViewModel;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<c> _state;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<c> state;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<b> _externalItemsSheetState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<b> manageItemsSheetState;

    /* compiled from: ExternalItemsCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lpb0/a$b;", "it", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ExternalItemsCardViewModel$1", m123675f = "ExternalItemsCardViewModel.kt", m123676l = {46}, m123677m = "invokeSuspend")
    /* renamed from: gw2.g0$a */
    public static final class a extends SuspendLambda implements Function2<AbstractC76863d<? extends SharedUIAndroid_TripManageExternalItemsQuery.Data>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115620d;

        /* renamed from: e */
        public /* synthetic */ Object f115621e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C30918g0.this.new a(continuation);
            aVar.f115621e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends SharedUIAndroid_TripManageExternalItemsQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            return invoke2((AbstractC76863d<SharedUIAndroid_TripManageExternalItemsQuery.Data>) abstractC76863d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f115620d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC76863d abstractC76863d = (AbstractC76863d) this.f115621e;
                C30918g0 c30918g0 = C30918g0.this;
                this.f115620d = 1;
                if (c30918g0.m92095l(abstractC76863d, this) == objM68194g) {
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

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(AbstractC76863d<SharedUIAndroid_TripManageExternalItemsQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            return ((a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ExternalItemsCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lgw2/g0$b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lgw2/g0$b$a;", "Lgw2/g0$b$b;", "Lgw2/g0$b$c;", "Lgw2/g0$b$d;", "Lgw2/g0$b$e;", "Lgw2/g0$b$f;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.g0$b */
    public interface b {

        /* compiled from: ExternalItemsCardViewModel.kt */
        @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lgw2/g0$b$a;", "Lgw2/g0$b;", "Lrb0/k0;", "action", "<init>", "(Lrb0/k0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrb0/k0;", "()Lrb0/k0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gw2.g0$b$a, reason: from toString */
        public static final /* data */ class EmptyState implements b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final ManageExternalItemsEntryPointEmptyStateAction action;

            public EmptyState(@NotNull ManageExternalItemsEntryPointEmptyStateAction action) {
                Intrinsics.checkNotNullParameter(action, "action");
                this.action = action;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final ManageExternalItemsEntryPointEmptyStateAction getAction() {
                return this.action;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof EmptyState) && Intrinsics.m123810e(this.action, ((EmptyState) other).action);
            }

            public int hashCode() {
                return this.action.hashCode();
            }

            @NotNull
            public String toString() {
                return "EmptyState(action=" + this.action + ")";
            }
        }

        /* compiled from: ExternalItemsCardViewModel.kt */
        @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lgw2/g0$b$b;", "Lgw2/g0$b;", "Lrb0/j1;", "action", "<init>", "(Lrb0/j1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrb0/j1;", "()Lrb0/j1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gw2.g0$b$b, reason: collision with other inner class name and from toString */
        public static final /* data */ class ForwardEmail implements b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final ManageExternalItemsForwardEmailAction action;

            public ForwardEmail(@NotNull ManageExternalItemsForwardEmailAction action) {
                Intrinsics.checkNotNullParameter(action, "action");
                this.action = action;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final ManageExternalItemsForwardEmailAction getAction() {
                return this.action;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ForwardEmail) && Intrinsics.m123810e(this.action, ((ForwardEmail) other).action);
            }

            public int hashCode() {
                return this.action.hashCode();
            }

            @NotNull
            public String toString() {
                return "ForwardEmail(action=" + this.action + ")";
            }
        }

        /* compiled from: ExternalItemsCardViewModel.kt */
        @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lgw2/g0$b$c;", "Lgw2/g0$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gw2.g0$b$c */
        public static final /* data */ class c implements b {

            /* renamed from: a */
            @NotNull
            public static final c f115625a = new c();

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -1384841776;
            }

            @NotNull
            public String toString() {
                return "Hidden";
            }
        }

        /* compiled from: ExternalItemsCardViewModel.kt */
        @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lgw2/g0$b$d;", "Lgw2/g0$b;", "Lrb0/q0;", "action", "<init>", "(Lrb0/q0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrb0/q0;", "()Lrb0/q0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gw2.g0$b$d, reason: from toString */
        public static final /* data */ class LinkEmail implements b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final ManageExternalItemsEntryPointLinkEmailAction action;

            public LinkEmail(@NotNull ManageExternalItemsEntryPointLinkEmailAction action) {
                Intrinsics.checkNotNullParameter(action, "action");
                this.action = action;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final ManageExternalItemsEntryPointLinkEmailAction getAction() {
                return this.action;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LinkEmail) && Intrinsics.m123810e(this.action, ((LinkEmail) other).action);
            }

            public int hashCode() {
                return this.action.hashCode();
            }

            @NotNull
            public String toString() {
                return "LinkEmail(action=" + this.action + ")";
            }
        }

        /* compiled from: ExternalItemsCardViewModel.kt */
        @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lgw2/g0$b$e;", "Lgw2/g0$b;", "Lrb0/v0;", "action", "<init>", "(Lrb0/v0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrb0/v0;", "()Lrb0/v0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gw2.g0$b$e, reason: from toString */
        public static final /* data */ class ManageItems implements b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final ManageExternalItemsEntryPointManageItemsAction action;

            public ManageItems(@NotNull ManageExternalItemsEntryPointManageItemsAction action) {
                Intrinsics.checkNotNullParameter(action, "action");
                this.action = action;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final ManageExternalItemsEntryPointManageItemsAction getAction() {
                return this.action;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ManageItems) && Intrinsics.m123810e(this.action, ((ManageItems) other).action);
            }

            public int hashCode() {
                return this.action.hashCode();
            }

            @NotNull
            public String toString() {
                return "ManageItems(action=" + this.action + ")";
            }
        }

        /* compiled from: ExternalItemsCardViewModel.kt */
        @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lgw2/g0$b$f;", "Lgw2/g0$b;", "Lrb0/c1;", "action", "<init>", "(Lrb0/c1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrb0/c1;", "()Lrb0/c1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gw2.g0$b$f, reason: from toString */
        public static final /* data */ class Onboarding implements b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final ManageExternalItemsEntryPointOnboardingAction action;

            public Onboarding(@NotNull ManageExternalItemsEntryPointOnboardingAction action) {
                Intrinsics.checkNotNullParameter(action, "action");
                this.action = action;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final ManageExternalItemsEntryPointOnboardingAction getAction() {
                return this.action;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Onboarding) && Intrinsics.m123810e(this.action, ((Onboarding) other).action);
            }

            public int hashCode() {
                return this.action.hashCode();
            }

            @NotNull
            public String toString() {
                return "Onboarding(action=" + this.action + ")";
            }
        }
    }

    /* compiled from: ExternalItemsCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lgw2/g0$c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lgw2/g0$c$a;", "Lgw2/g0$c$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.g0$c */
    public interface c {

        /* compiled from: ExternalItemsCardViewModel.kt */
        @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lgw2/g0$c$a;", "Lgw2/g0$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gw2.g0$c$a */
        public static final /* data */ class a implements c {

            /* renamed from: a */
            @NotNull
            public static final a f115629a = new a();

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -2062225510;
            }

            @NotNull
            public String toString() {
                return "Hidden";
            }
        }

        /* compiled from: ExternalItemsCardViewModel.kt */
        @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lgw2/g0$c$b;", "Lgw2/g0$c;", "Lrb0/d0;", "card", "<init>", "(Lrb0/d0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrb0/d0;", "()Lrb0/d0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gw2.g0$c$b, reason: from toString */
        public static final /* data */ class Shown implements c {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final ManageExternalItemsEntryPointCard card;

            public Shown(@NotNull ManageExternalItemsEntryPointCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                this.card = card;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final ManageExternalItemsEntryPointCard getCard() {
                return this.card;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Shown) && Intrinsics.m123810e(this.card, ((Shown) other).card);
            }

            public int hashCode() {
                return this.card.hashCode();
            }

            @NotNull
            public String toString() {
                return "Shown(card=" + this.card + ")";
            }
        }
    }

    /* compiled from: ExternalItemsCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ExternalItemsCardViewModel$cardClicked$1$1$1", m123675f = "ExternalItemsCardViewModel.kt", m123676l = {89}, m123677m = "invokeSuspend")
    /* renamed from: gw2.g0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115631d;

        /* renamed from: f */
        public final /* synthetic */ ManageExternalItemsEntryPointOnboardingAction f115633f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ManageExternalItemsEntryPointOnboardingAction manageExternalItemsEntryPointOnboardingAction, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f115633f = manageExternalItemsEntryPointOnboardingAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30918g0.this.new d(this.f115633f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f115631d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C30918g0.this._externalItemsSheetState;
                b.Onboarding onboarding = new b.Onboarding(this.f115633f);
                this.f115631d = 1;
                if (interfaceC5597e0.emit(onboarding, this) == objM68194g) {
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

    /* compiled from: ExternalItemsCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ExternalItemsCardViewModel$cardClicked$1$2$1", m123675f = "ExternalItemsCardViewModel.kt", m123676l = {97}, m123677m = "invokeSuspend")
    /* renamed from: gw2.g0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115634d;

        /* renamed from: f */
        public final /* synthetic */ ManageExternalItemsEntryPointLinkEmailAction f115636f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ManageExternalItemsEntryPointLinkEmailAction manageExternalItemsEntryPointLinkEmailAction, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f115636f = manageExternalItemsEntryPointLinkEmailAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30918g0.this.new e(this.f115636f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f115634d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C30918g0.this._externalItemsSheetState;
                b.LinkEmail linkEmail = new b.LinkEmail(this.f115636f);
                this.f115634d = 1;
                if (interfaceC5597e0.emit(linkEmail, this) == objM68194g) {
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

    /* compiled from: ExternalItemsCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ExternalItemsCardViewModel$cardClicked$1$3$1", m123675f = "ExternalItemsCardViewModel.kt", m123676l = {105}, m123677m = "invokeSuspend")
    /* renamed from: gw2.g0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115637d;

        /* renamed from: f */
        public final /* synthetic */ ManageExternalItemsEntryPointManageItemsAction f115639f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsAction, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f115639f = manageExternalItemsEntryPointManageItemsAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30918g0.this.new f(this.f115639f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f115637d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C30918g0.this._externalItemsSheetState;
                b.ManageItems manageItems = new b.ManageItems(this.f115639f);
                this.f115637d = 1;
                if (interfaceC5597e0.emit(manageItems, this) == objM68194g) {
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

    /* compiled from: ExternalItemsCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ExternalItemsCardViewModel$cardClicked$1$4$1", m123675f = "ExternalItemsCardViewModel.kt", m123676l = {113}, m123677m = "invokeSuspend")
    /* renamed from: gw2.g0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115640d;

        /* renamed from: f */
        public final /* synthetic */ ManageExternalItemsEntryPointEmptyStateAction f115642f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ManageExternalItemsEntryPointEmptyStateAction manageExternalItemsEntryPointEmptyStateAction, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f115642f = manageExternalItemsEntryPointEmptyStateAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30918g0.this.new g(this.f115642f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f115640d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C30918g0.this._externalItemsSheetState;
                b.EmptyState emptyState = new b.EmptyState(this.f115642f);
                this.f115640d = 1;
                if (interfaceC5597e0.emit(emptyState, this) == objM68194g) {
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
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ExternalItemsCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ExternalItemsCardViewModel$cardClicked$1$5$1", m123675f = "ExternalItemsCardViewModel.kt", m123676l = {121}, m123677m = "invokeSuspend")
    /* renamed from: gw2.g0$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115643d;

        /* renamed from: f */
        public final /* synthetic */ ManageExternalItemsForwardEmailAction f115645f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(ManageExternalItemsForwardEmailAction manageExternalItemsForwardEmailAction, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f115645f = manageExternalItemsForwardEmailAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30918g0.this.new h(this.f115645f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f115643d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C30918g0.this._externalItemsSheetState;
                b.ForwardEmail forwardEmail = new b.ForwardEmail(this.f115645f);
                this.f115643d = 1;
                if (interfaceC5597e0.emit(forwardEmail, this) == objM68194g) {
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
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ExternalItemsCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ExternalItemsCardViewModel$dismissMailboxSheet$1", m123675f = "ExternalItemsCardViewModel.kt", m123676l = {132}, m123677m = "invokeSuspend")
    /* renamed from: gw2.g0$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115646d;

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30918g0.this.new i(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f115646d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C30918g0.this._externalItemsSheetState;
                b.c cVar = b.c.f115625a;
                this.f115646d = 1;
                if (interfaceC5597e0.emit(cVar, this) == objM68194g) {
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
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ExternalItemsCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ExternalItemsCardViewModel$dismissManageItemsSheet$1", m123675f = "ExternalItemsCardViewModel.kt", m123676l = {ModuleDescriptor.MODULE_VERSION}, m123677m = "invokeSuspend")
    /* renamed from: gw2.g0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115648d;

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30918g0.this.new j(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f115648d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C30918g0.this._externalItemsSheetState;
                b.c cVar = b.c.f115625a;
                this.f115648d = 1;
                if (interfaceC5597e0.emit(cVar, this) == objM68194g) {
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
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C30918g0(@NotNull InterfaceC84103o0 scope, @NotNull InterfaceC74590v tracking, @NotNull SharedUIAndroid_TripManageExternalItemsQuery query, @NotNull EnumC76865f fetchStrategy, @NotNull EnumC81214a cacheStrategy, @NotNull InterfaceC0087n<SharedUIAndroid_TripManageExternalItemsQuery.Data> sharedUIViewModel) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(sharedUIViewModel, "sharedUIViewModel");
        this.f115610d = scope;
        this.tracking = tracking;
        this.query = query;
        this.fetchStrategy = fetchStrategy;
        this.cacheStrategy = cacheStrategy;
        this.sharedUIViewModel = sharedUIViewModel;
        InterfaceC5597e0<c> interfaceC5597e0M25784a = C5629u0.m25784a(c.a.f115629a);
        this._state = interfaceC5597e0M25784a;
        this.state = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<b> interfaceC5597e0M25784a2 = C5629u0.m25784a(b.c.f115625a);
        this._externalItemsSheetState = interfaceC5597e0M25784a2;
        this.manageItemsSheetState = C5608k.m25678b(interfaceC5597e0M25784a2);
        C5608k.m25664O(C5608k.m25669T(sharedUIViewModel.getState(), new a(null)), this);
        m92086g(this, false, 1, null);
    }

    /* renamed from: g */
    public static /* synthetic */ void m92086g(C30918g0 c30918g0, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        c30918g0.m92090f(z14);
    }

    /* renamed from: c */
    public final void m92087c() {
        ManageExternalItemsEntryPointCard.Action action;
        c value = this._state.getValue();
        if (!(value instanceof c.Shown) || (action = ((c.Shown) value).getCard().getAction()) == null) {
            return;
        }
        ManageExternalItemsEntryPointOnboardingAction manageExternalItemsEntryPointOnboardingActionM92106e = C30922h0.m92106e(action);
        if (manageExternalItemsEntryPointOnboardingActionM92106e != null) {
            C68042r.m213549l(this.tracking, manageExternalItemsEntryPointOnboardingActionM92106e.getAnalytics().getClientSideAnalytics());
            C84086k.m264625d(this, null, null, new d(manageExternalItemsEntryPointOnboardingActionM92106e, null), 3, null);
        }
        ManageExternalItemsEntryPointLinkEmailAction manageExternalItemsEntryPointLinkEmailActionM92104c = C30922h0.m92104c(action);
        if (manageExternalItemsEntryPointLinkEmailActionM92104c != null) {
            C68042r.m213549l(this.tracking, manageExternalItemsEntryPointLinkEmailActionM92104c.getAnalytics().getClientSideAnalytics());
            C84086k.m264625d(this, null, null, new e(manageExternalItemsEntryPointLinkEmailActionM92104c, null), 3, null);
        }
        ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsActionM92105d = C30922h0.m92105d(action);
        if (manageExternalItemsEntryPointManageItemsActionM92105d != null) {
            C68042r.m213549l(this.tracking, manageExternalItemsEntryPointManageItemsActionM92105d.getAnalytics().getClientSideAnalytics());
            C84086k.m264625d(this, null, null, new f(manageExternalItemsEntryPointManageItemsActionM92105d, null), 3, null);
        }
        ManageExternalItemsEntryPointEmptyStateAction manageExternalItemsEntryPointEmptyStateActionM92102a = C30922h0.m92102a(action);
        if (manageExternalItemsEntryPointEmptyStateActionM92102a != null) {
            C68042r.m213549l(this.tracking, manageExternalItemsEntryPointEmptyStateActionM92102a.getAnalytics().getClientSideAnalytics());
            C84086k.m264625d(this, null, null, new g(manageExternalItemsEntryPointEmptyStateActionM92102a, null), 3, null);
        }
        ManageExternalItemsForwardEmailAction manageExternalItemsForwardEmailActionM92103b = C30922h0.m92103b(action);
        if (manageExternalItemsForwardEmailActionM92103b != null) {
            C68042r.m213549l(this.tracking, manageExternalItemsForwardEmailActionM92103b.getAnalytics().getClientSideAnalytics());
            C84086k.m264625d(this, null, null, new h(manageExternalItemsForwardEmailActionM92103b, null), 3, null);
        }
    }

    /* renamed from: d */
    public final void m92088d(@NotNull ClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        C68042r.m213549l(this.tracking, analytics);
        C84086k.m264625d(this, null, null, new i(null), 3, null);
    }

    /* renamed from: e */
    public final void m92089e() {
        C84086k.m264625d(this, null, null, new j(null), 3, null);
    }

    /* renamed from: f */
    public final void m92090f(boolean refresh) {
        this.sharedUIViewModel.mo241L2(this.query, this.cacheStrategy, this.fetchStrategy, refresh);
    }

    @Override // xv3.InterfaceC84103o0
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f115610d.getCoroutineContext();
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC5625s0<b> m92091h() {
        return this.manageItemsSheetState;
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC5625s0<c> m92092i() {
        return this.state;
    }

    /* renamed from: j */
    public final void m92093j(@NotNull ClientSideImpressionEventAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        C84037a.m264406c(this.tracking, analytics, null, 2, null);
    }

    /* renamed from: k */
    public final void m92094k(ClientSideAnalytics analytics) {
        C68042r.m213549l(this.tracking, analytics);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m92095l(uz2.AbstractC76863d<pb0.SharedUIAndroid_TripManageExternalItemsQuery.Data> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
        /*
            r1 = this;
            boolean r0 = r2 instanceof uz2.AbstractC76863d.Success
            if (r0 == 0) goto L29
            uz2.d$c r2 = (uz2.AbstractC76863d.Success) r2
            java.lang.Object r2 = r2.mo240752a()
            pb0.a$b r2 = (pb0.SharedUIAndroid_TripManageExternalItemsQuery.Data) r2
            pb0.a$c r2 = r2.getTripManageExternalItems()
            if (r2 == 0) goto L26
            rb0.g2 r2 = r2.getManageExternalItemsResponse()
            rb0.d0 r2 = r2.getManageExternalItemsEntryPointCard()
            if (r2 == 0) goto L22
            gw2.g0$c$b r0 = new gw2.g0$c$b
            r0.<init>(r2)
            goto L23
        L22:
            r0 = 0
        L23:
            if (r0 == 0) goto L26
            goto L2b
        L26:
            gw2.g0$c$a r0 = gw2.C30918g0.c.a.f115629a
            goto L2b
        L29:
            gw2.g0$c$a r0 = gw2.C30918g0.c.a.f115629a
        L2b:
            aw3.e0<gw2.g0$c> r1 = r1._state
            java.lang.Object r1 = r1.emit(r0, r3)
            java.lang.Object r2 = du3.C23268a.m68194g()
            if (r1 != r2) goto L38
            return r1
        L38:
            kotlin.Unit r1 = kotlin.Unit.f159932a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30918g0.m92095l(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ C30918g0(InterfaceC84103o0 interfaceC84103o0, InterfaceC74590v interfaceC74590v, SharedUIAndroid_TripManageExternalItemsQuery sharedUIAndroid_TripManageExternalItemsQuery, EnumC76865f enumC76865f, EnumC81214a enumC81214a, InterfaceC0087n interfaceC0087n, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC84103o0, interfaceC74590v, sharedUIAndroid_TripManageExternalItemsQuery, (i14 & 8) != 0 ? EnumC76865f.f311916h : enumC76865f, (i14 & 16) != 0 ? EnumC81214a.f335356f : enumC81214a, interfaceC0087n);
    }
}

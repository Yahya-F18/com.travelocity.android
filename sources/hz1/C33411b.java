package hz1;

import a03.InterfaceC0078e;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ly1.C45622e0;
import ly1.C45638j1;
import ly1.ExternalDestinationAnalyticsData;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.WishlistToast;
import p709wm.DeleteDestinationFromWishlistMutation;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: WishlistMutationsStateHolder.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0004\u0018\u0001`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J~\u0010\u0019\u001a\u00020\u000f2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000f0\u00112\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ|\u0010\u001d\u001a\u00020\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001b2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000f0\u00112\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011¢\u0006\u0004\b\u001d\u0010\u001eJn\u0010 \u001a\u00020\u001f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000f0\u00112\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011H\u0002¢\u0006\u0004\b \u0010!R\"\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0004\u0018\u0001`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010'\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u001b0$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R2\u0010.\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u001b0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lhz1/b;", "", "La03/e;", "Lwm/b$b;", "Lcom/eg/shareduicomponents/destination/wishlist/viewmodel/DeleteDestinationMutation;", "deleteDestinationMutation", "<init>", "(La03/e;)V", "Ltz2/v;", "tracking", "Lly1/f0;", "externalAnalyticsData", "Lwm/b;", "mutationQuery", "Lkotlin/Function0;", "", "onLoadingMutation", "Lkotlin/Function1;", "Ldn/g9;", "Lkotlin/ParameterName;", "name", "wishlistToast", "onDeleteDestination", "", "onMenuState", "e", "(Ltz2/v;Lly1/f0;Lwm/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Luz2/d;", "state", "g", "(Ltz2/v;Lly1/f0;Luz2/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lxv3/b2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Lly1/f0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lxv3/b2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La03/e;", "Law3/e0;", "b", "Law3/e0;", "_deleteMutationQueryState", "Law3/s0;", "Law3/s0;", "d", "()Law3/s0;", "setDeleteMutationQueryState", "(Law3/s0;)V", "deleteMutationQueryState", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hz1.b */
/* loaded from: classes18.dex */
public final class C33411b {

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC0078e<DeleteDestinationFromWishlistMutation.Data> deleteDestinationMutation;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> _deleteMutationQueryState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<? extends AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> deleteMutationQueryState;

    /* compiled from: WishlistMutationsStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.wishlist.viewmodel.WishlistMutationsStateHolder$collectDeleteMutation$1", m123675f = "WishlistMutationsStateHolder.kt", m123676l = {55}, m123677m = "invokeSuspend")
    /* renamed from: hz1.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f126019d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f126021f;

        /* renamed from: g */
        public final /* synthetic */ ExternalDestinationAnalyticsData f126022g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f126023h;

        /* renamed from: i */
        public final /* synthetic */ Function1<WishlistToast, Unit> f126024i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Boolean, Unit> f126025j;

        /* compiled from: WishlistMutationsStateHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hz1.b$a$a, reason: collision with other inner class name */
        public static final class C89772a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C33411b f126026d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f126027e;

            /* renamed from: f */
            public final /* synthetic */ ExternalDestinationAnalyticsData f126028f;

            /* renamed from: g */
            public final /* synthetic */ Function0<Unit> f126029g;

            /* renamed from: h */
            public final /* synthetic */ Function1<WishlistToast, Unit> f126030h;

            /* renamed from: i */
            public final /* synthetic */ Function1<Boolean, Unit> f126031i;

            /* JADX WARN: Multi-variable type inference failed */
            public C89772a(C33411b c33411b, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function0<Unit> function0, Function1<? super WishlistToast, Unit> function1, Function1<? super Boolean, Unit> function12) {
                this.f126026d = c33411b;
                this.f126027e = interfaceC74590v;
                this.f126028f = externalDestinationAnalyticsData;
                this.f126029g = function0;
                this.f126030h = function1;
                this.f126031i = function12;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f126026d.m99010g(this.f126027e, this.f126028f, abstractC76863d, this.f126029g, this.f126030h, this.f126031i);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function0<Unit> function0, Function1<? super WishlistToast, Unit> function1, Function1<? super Boolean, Unit> function12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f126021f = interfaceC74590v;
            this.f126022g = externalDestinationAnalyticsData;
            this.f126023h = function0;
            this.f126024i = function1;
            this.f126025j = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C33411b.this.new a(this.f126021f, this.f126022g, this.f126023h, this.f126024i, this.f126025j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC5625s0 state;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f126019d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0078e interfaceC0078e = C33411b.this.deleteDestinationMutation;
                if (interfaceC0078e == null || (state = interfaceC0078e.getState()) == null) {
                    return Unit.f159932a;
                }
                C89772a c89772a = new C89772a(C33411b.this, this.f126021f, this.f126022g, this.f126023h, this.f126024i, this.f126025j);
                this.f126019d = 1;
                if (state.collect(c89772a, this) == objM68194g) {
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

    /* compiled from: WishlistMutationsStateHolder.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.wishlist.viewmodel.WishlistMutationsStateHolder$invokeDeleteMutation$1", m123675f = "WishlistMutationsStateHolder.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hz1.b$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f126032d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f126034f;

        /* renamed from: g */
        public final /* synthetic */ ExternalDestinationAnalyticsData f126035g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f126036h;

        /* renamed from: i */
        public final /* synthetic */ Function1<WishlistToast, Unit> f126037i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Boolean, Unit> f126038j;

        /* renamed from: k */
        public final /* synthetic */ DeleteDestinationFromWishlistMutation f126039k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function0<Unit> function0, Function1<? super WishlistToast, Unit> function1, Function1<? super Boolean, Unit> function12, DeleteDestinationFromWishlistMutation deleteDestinationFromWishlistMutation, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f126034f = interfaceC74590v;
            this.f126035g = externalDestinationAnalyticsData;
            this.f126036h = function0;
            this.f126037i = function1;
            this.f126038j = function12;
            this.f126039k = deleteDestinationFromWishlistMutation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C33411b.this.new b(this.f126034f, this.f126035g, this.f126036h, this.f126037i, this.f126038j, this.f126039k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f126032d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C33411b.this.m99007c(this.f126034f, this.f126035g, this.f126036h, this.f126037i, this.f126038j);
            InterfaceC0078e interfaceC0078e = C33411b.this.deleteDestinationMutation;
            if (interfaceC0078e != null) {
                InterfaceC0078e.a.m222a(interfaceC0078e, this.f126039k, null, 2, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C33411b(InterfaceC0078e<DeleteDestinationFromWishlistMutation.Data> interfaceC0078e) {
        this.deleteDestinationMutation = interfaceC0078e;
        InterfaceC5597e0<AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._deleteMutationQueryState = interfaceC5597e0M25784a;
        this.deleteMutationQueryState = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static /* synthetic */ void m99006f(C33411b c33411b, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, DeleteDestinationFromWishlistMutation deleteDestinationFromWishlistMutation, Function0 function0, Function1 function1, Function1 function12, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC74590v = null;
        }
        if ((i14 & 2) != 0) {
            externalDestinationAnalyticsData = null;
        }
        if ((i14 & 8) != 0) {
            function0 = null;
        }
        if ((i14 & 32) != 0) {
            function12 = null;
        }
        c33411b.m99009e(interfaceC74590v, externalDestinationAnalyticsData, deleteDestinationFromWishlistMutation, function0, function1, function12);
    }

    /* renamed from: c */
    public final InterfaceC84046b2 m99007c(InterfaceC74590v tracking, ExternalDestinationAnalyticsData externalAnalyticsData, Function0<Unit> onLoadingMutation, Function1<? super WishlistToast, Unit> onDeleteDestination, Function1<? super Boolean, Unit> onMenuState) {
        return C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new a(tracking, externalAnalyticsData, onLoadingMutation, onDeleteDestination, onMenuState, null), 3, null);
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC5625s0<AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> m99008d() {
        return this.deleteMutationQueryState;
    }

    /* renamed from: e */
    public final void m99009e(InterfaceC74590v tracking, ExternalDestinationAnalyticsData externalAnalyticsData, @NotNull DeleteDestinationFromWishlistMutation mutationQuery, Function0<Unit> onLoadingMutation, @NotNull Function1<? super WishlistToast, Unit> onDeleteDestination, Function1<? super Boolean, Unit> onMenuState) {
        Intrinsics.checkNotNullParameter(mutationQuery, "mutationQuery");
        Intrinsics.checkNotNullParameter(onDeleteDestination, "onDeleteDestination");
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new b(tracking, externalAnalyticsData, onLoadingMutation, onDeleteDestination, onMenuState, mutationQuery, null), 3, null);
    }

    /* renamed from: g */
    public final void m99010g(InterfaceC74590v tracking, ExternalDestinationAnalyticsData externalAnalyticsData, @NotNull AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> state, Function0<Unit> onLoadingMutation, @NotNull Function1<? super WishlistToast, Unit> onDeleteDestination, Function1<? super Boolean, Unit> onMenuState) {
        DeleteDestinationFromWishlistMutation.DeleteDestinationFromWishlist deleteDestinationFromWishlist;
        DeleteDestinationFromWishlistMutation.Toast toast;
        WishlistToast wishlistToast;
        DeleteDestinationFromWishlistMutation.DeleteDestinationFromWishlist deleteDestinationFromWishlist2;
        DeleteDestinationFromWishlistMutation.Toast toast2;
        WishlistToast wishlistToast2;
        DeleteDestinationFromWishlistMutation.DeleteDestinationFromWishlist deleteDestinationFromWishlist3;
        DeleteDestinationFromWishlistMutation.Impression impression;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onDeleteDestination, "onDeleteDestination");
        this._deleteMutationQueryState.setValue(state);
        DeleteDestinationFromWishlistMutation.Data dataMo240752a = state.mo240752a();
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143805a = C45638j1.m143805a((dataMo240752a == null || (deleteDestinationFromWishlist3 = dataMo240752a.getDeleteDestinationFromWishlist()) == null || (impression = deleteDestinationFromWishlist3.getImpression()) == null) ? null : impression.getClientSideAnalytics());
        if (state instanceof AbstractC76863d.Error) {
            DeleteDestinationFromWishlistMutation.Data data = (DeleteDestinationFromWishlistMutation.Data) ((AbstractC76863d.Error) state).mo240752a();
            if (data != null && (deleteDestinationFromWishlist2 = data.getDeleteDestinationFromWishlist()) != null && (toast2 = deleteDestinationFromWishlist2.getToast()) != null && (wishlistToast2 = toast2.getWishlistToast()) != null) {
                onDeleteDestination.invoke(wishlistToast2);
            }
            if (onMenuState != null) {
                onMenuState.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        if (state instanceof AbstractC76863d.Loading) {
            if (onLoadingMutation != null) {
                onLoadingMutation.invoke();
            }
            if (onMenuState != null) {
                onMenuState.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (!(state instanceof AbstractC76863d.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        if (destinationRecommendationAnalyticsM143805a != null && tracking != null) {
            C45622e0.m143640A1(tracking, destinationRecommendationAnalyticsM143805a, externalAnalyticsData);
        }
        DeleteDestinationFromWishlistMutation.Data data2 = (DeleteDestinationFromWishlistMutation.Data) ((AbstractC76863d.Success) state).mo240752a();
        if (data2 != null && (deleteDestinationFromWishlist = data2.getDeleteDestinationFromWishlist()) != null && (toast = deleteDestinationFromWishlist.getToast()) != null && (wishlistToast = toast.getWishlistToast()) != null) {
            onDeleteDestination.invoke(wishlistToast);
        }
        if (onMenuState != null) {
            onMenuState.invoke(Boolean.TRUE);
        }
    }
}

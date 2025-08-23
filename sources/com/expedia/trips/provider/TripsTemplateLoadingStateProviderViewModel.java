package com.expedia.trips.provider;

import android.app.Application;
import androidx.view.C4078b;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.bookings.data.template.TemplateComponentMetadata;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.performance.TripsPerformanceScreenId;
import com.expedia.performance.TripsTemplatePerformanceTracker;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import du3.C23268a;
import fw3.C28469j;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41081x;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsTemplateLoadingStateProviderViewModel.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001f\u0010)\u001a\r\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b(0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010'R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u001e0*8\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010.R(\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020$8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010'\u0012\u0004\b6\u0010\u001a\u001a\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsTemplateLoadingStateProviderViewModel;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "application", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/performance/TripsTemplatePerformanceTracker;", "tripsTemplatePerformanceTracker", "<init>", "(Landroid/app/Application;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/performance/TripsTemplatePerformanceTracker;)V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "", "trackComponentReadyForInteraction", "(Lcom/expedia/bookings/data/template/TemplateComponent;)V", "", "blockId", "addLoadingBlock", "(Ljava/lang/String;)V", "onLoadingComplete", "(Ljava/lang/String;Lcom/expedia/bookings/data/template/TemplateComponent;)V", "Lcom/expedia/bookings/data/template/Template;", "template", "trackScreenStart", "(Lcom/expedia/bookings/data/template/Template;)V", "refresh", "()V", "resetLoadingState", "Lcom/expedia/performance/TripsTemplatePerformanceTracker;", "Lkotlin/Function0;", "", "isOnline", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "setOnline", "(Lkotlin/jvm/functions/Function0;)V", "Law3/e0;", "", "loadingBlocks", "Law3/e0;", "Lkotlin/jvm/internal/EnhancedNullability;", "_refreshKey", "Law3/s0;", "refreshKey", "Law3/s0;", "getRefreshKey", "()Law3/s0;", "_refreshing", "refreshing", "getRefreshing", "Lcom/expedia/performance/TripsPerformanceScreenId;", "templateScreenID", "getTemplateScreenID", "()Law3/e0;", "getTemplateScreenID$annotations", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateLoadingStateProviderViewModel extends C4078b {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<String> _refreshKey;

    @NotNull
    private final InterfaceC5597e0<Boolean> _refreshing;

    @NotNull
    private Function0<Boolean> isOnline;

    @NotNull
    private final InterfaceC5597e0<Set<String>> loadingBlocks;

    @NotNull
    private final InterfaceC5625s0<String> refreshKey;

    @NotNull
    private final InterfaceC5625s0<Boolean> refreshing;

    @NotNull
    private final InterfaceC5597e0<TripsPerformanceScreenId> templateScreenID;

    @NotNull
    private final TripsTemplatePerformanceTracker tripsTemplatePerformanceTracker;

    /* compiled from: TripsTemplateLoadingStateProviderViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.provider.TripsTemplateLoadingStateProviderViewModel$1", m123675f = "TripsTemplateLoadingStateProviderViewModel.kt", m123676l = {51}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.provider.TripsTemplateLoadingStateProviderViewModel$1 */
    public static final class C180831 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserLoginStateChangeListener $userLoginStateChangeListener;
        int label;
        final /* synthetic */ TripsTemplateLoadingStateProviderViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C180831(UserLoginStateChangeListener userLoginStateChangeListener, TripsTemplateLoadingStateProviderViewModel tripsTemplateLoadingStateProviderViewModel, Continuation<? super C180831> continuation) {
            super(2, continuation);
            this.$userLoginStateChangeListener = userLoginStateChangeListener;
            this.this$0 = tripsTemplateLoadingStateProviderViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C180831(this.$userLoginStateChangeListener, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(this.$userLoginStateChangeListener.getUserLoginStateChanged()));
                final TripsTemplateLoadingStateProviderViewModel tripsTemplateLoadingStateProviderViewModel = this.this$0;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.provider.TripsTemplateLoadingStateProviderViewModel.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                        tripsTemplateLoadingStateProviderViewModel.refresh();
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM25707t.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C180831) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsTemplateLoadingStateProviderViewModel(@NotNull final Application application, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull TripsTemplatePerformanceTracker tripsTemplatePerformanceTracker) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(tripsTemplatePerformanceTracker, "tripsTemplatePerformanceTracker");
        this.tripsTemplatePerformanceTracker = tripsTemplatePerformanceTracker;
        this.isOnline = new Function0() { // from class: com.expedia.trips.provider.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TripsTemplateLoadingStateProviderViewModelKt.isOnline(application));
            }
        };
        this.loadingBlocks = C5629u0.m25784a(C41081x.m123629e());
        InterfaceC5597e0<String> interfaceC5597e0M25784a = C5629u0.m25784a(UUID.randomUUID().toString());
        this._refreshKey = interfaceC5597e0M25784a;
        this.refreshKey = interfaceC5597e0M25784a;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(Boolean.FALSE);
        this._refreshing = interfaceC5597e0M25784a2;
        this.refreshing = interfaceC5597e0M25784a2;
        this.templateScreenID = C5629u0.m25784a(null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C180831(userLoginStateChangeListener, this, null), 3, null);
    }

    private final void trackComponentReadyForInteraction(TemplateComponent component) {
        TripsPerformanceScreenId value = this.templateScreenID.getValue();
        if (value != null) {
            TripsTemplatePerformanceTracker tripsTemplatePerformanceTracker = this.tripsTemplatePerformanceTracker;
            TemplateComponentMetadata metadata = component.getMetadata();
            String id4 = metadata != null ? metadata.getId() : null;
            if (id4 == null) {
                id4 = "";
            }
            tripsTemplatePerformanceTracker.trackComponentReadyForInteraction(id4, TripsTemplateConfigExtensionsKt.getPerformanceTracked(component.getConfig()), value);
        }
    }

    public final void addLoadingBlock(@NotNull String blockId) {
        Set<String> value;
        Boolean value2;
        Intrinsics.checkNotNullParameter(blockId, "blockId");
        if (this.loadingBlocks.getValue().isEmpty()) {
            InterfaceC5597e0<Boolean> interfaceC5597e0 = this._refreshing;
            do {
                value2 = interfaceC5597e0.getValue();
                value2.getClass();
            } while (!interfaceC5597e0.compareAndSet(value2, Boolean.TRUE));
        }
        InterfaceC5597e0<Set<String>> interfaceC5597e02 = this.loadingBlocks;
        do {
            value = interfaceC5597e02.getValue();
        } while (!interfaceC5597e02.compareAndSet(value, C41082y.m123638n(value, blockId)));
    }

    @NotNull
    public final InterfaceC5625s0<String> getRefreshKey() {
        return this.refreshKey;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getRefreshing() {
        return this.refreshing;
    }

    @NotNull
    public final InterfaceC5597e0<TripsPerformanceScreenId> getTemplateScreenID() {
        return this.templateScreenID;
    }

    @NotNull
    public final Function0<Boolean> isOnline() {
        return this.isOnline;
    }

    public final void onLoadingComplete(@NotNull String blockId, @NotNull TemplateComponent component) {
        Set<String> value;
        Boolean value2;
        Intrinsics.checkNotNullParameter(blockId, "blockId");
        Intrinsics.checkNotNullParameter(component, "component");
        InterfaceC5597e0<Set<String>> interfaceC5597e0 = this.loadingBlocks;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, C41082y.m123636l(value, blockId)));
        if (this.loadingBlocks.getValue().isEmpty() || (!this.isOnline.invoke().booleanValue() && CollectionsKt.m123325b1(this.loadingBlocks.getValue()) != null)) {
            InterfaceC5597e0<Boolean> interfaceC5597e02 = this._refreshing;
            do {
                value2 = interfaceC5597e02.getValue();
                value2.getClass();
            } while (!interfaceC5597e02.compareAndSet(value2, Boolean.FALSE));
        }
        trackComponentReadyForInteraction(component);
    }

    public final void refresh() {
        Boolean value;
        InterfaceC5597e0<String> interfaceC5597e0 = this._refreshKey;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), UUID.randomUUID().toString())) {
        }
        InterfaceC5597e0<Boolean> interfaceC5597e02 = this._refreshing;
        do {
            value = interfaceC5597e02.getValue();
            value.getClass();
        } while (!interfaceC5597e02.compareAndSet(value, Boolean.TRUE));
    }

    public final void resetLoadingState() {
        Boolean value;
        InterfaceC5597e0<Set<String>> interfaceC5597e0 = this.loadingBlocks;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), C41081x.m123629e())) {
        }
        InterfaceC5597e0<Boolean> interfaceC5597e02 = this._refreshing;
        do {
            value = interfaceC5597e02.getValue();
            value.getClass();
        } while (!interfaceC5597e02.compareAndSet(value, Boolean.FALSE));
    }

    public final void setOnline(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.isOnline = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void trackScreenStart(@NotNull Template template) {
        Intrinsics.checkNotNullParameter(template, "template");
        String strScreenIdFrom = this.tripsTemplatePerformanceTracker.screenIdFrom(template);
        TripsPerformanceScreenId tripsPerformanceScreenId = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (strScreenIdFrom != null) {
            tripsPerformanceScreenId = new TripsPerformanceScreenId(strScreenIdFrom, objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0);
        }
        InterfaceC5597e0<TripsPerformanceScreenId> interfaceC5597e0 = this.templateScreenID;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), tripsPerformanceScreenId)) {
        }
        TripsPerformanceScreenId value = this.templateScreenID.getValue();
        if (value != null) {
            this.tripsTemplatePerformanceTracker.trackScreenStart(template, value);
        }
    }

    public static /* synthetic */ void getTemplateScreenID$annotations() {
    }
}

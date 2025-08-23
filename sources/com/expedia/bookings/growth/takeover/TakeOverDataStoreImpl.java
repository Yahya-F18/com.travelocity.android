package com.expedia.bookings.growth.takeover;

import com.expedia.bookings.androidcommon.takeover.TakeOverDataStore;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import du3.C23268a;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: TakeOverDataStoreImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/growth/takeover/TakeOverDataStoreImpl;", "Lcom/expedia/bookings/androidcommon/takeover/TakeOverDataStore;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "Lxv3/k0;", "ioCoroutineDispatcher", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lxv3/k0;)V", "", "tripId", "", "isEGTripId", "(Ljava/lang/String;)Z", "isIdRegistered", "getCurrentDate", "()Ljava/lang/String;", "", "updateRegisters", "()V", "deleteRegister", "(Ljava/lang/String;)V", "dateStored", "isHaveStoredForMoreThatAYear", "isEnabledShowTakeOverComponent", "()Z", "isEnabledPushAndShare", "isEGTripIdAndIsNotRegister", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerTrip", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "Lxv3/k0;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TakeOverDataStoreImpl implements TakeOverDataStore {

    @Deprecated
    @NotNull
    public static final String DATE_FORMAT = "yyyy-MM-dd";

    @Deprecated
    @NotNull
    public static final String EG_TRIP_ID = "egti-";

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TakeOverDataStoreImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/growth/takeover/TakeOverDataStoreImpl$Companion;", "", "<init>", "()V", "EG_TRIP_ID", "", "DATE_FORMAT", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: TakeOverDataStoreImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.growth.takeover.TakeOverDataStoreImpl$isEGTripIdAndIsNotRegister$2", m123675f = "TakeOverDataStoreImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.growth.takeover.TakeOverDataStoreImpl$isEGTripIdAndIsNotRegister$2 */
    public static final class C112882 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $tripId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C112882(String str, Continuation<? super C112882> continuation) {
            super(2, continuation);
            this.$tripId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TakeOverDataStoreImpl.this.new C112882(this.$tripId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Boxing.m123669a(TakeOverDataStoreImpl.this.isEGTripId(this.$tripId) && !TakeOverDataStoreImpl.this.isIdRegistered(this.$tripId));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Boolean> continuation) {
            return ((C112882) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TakeOverDataStoreImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.growth.takeover.TakeOverDataStoreImpl$registerTrip$2", m123675f = "TakeOverDataStoreImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.growth.takeover.TakeOverDataStoreImpl$registerTrip$2 */
    public static final class C112892 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $tripId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C112892(String str, Continuation<? super C112892> continuation) {
            super(2, continuation);
            this.$tripId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TakeOverDataStoreImpl.this.new C112892(this.$tripId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            TakeOverDataStoreImpl.this.persistenceProvider.putString(this.$tripId, TakeOverDataStoreImpl.this.getCurrentDate());
            TakeOverDataStoreImpl.this.updateRegisters();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C112892) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TakeOverDataStoreImpl(@NotNull TnLEvaluator tnLEvaluator, @NotNull PersistenceProvider persistenceProvider, @NotNull AbstractC84087k0 ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.tnLEvaluator = tnLEvaluator;
        this.persistenceProvider = persistenceProvider;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
    }

    private final void deleteRegister(String tripId) {
        this.persistenceProvider.removeKey(tripId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCurrentDate() {
        String str = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isEGTripId(String tripId) {
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = tripId.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return C41405k.m130413P(lowerCase, EG_TRIP_ID, false, 2, null);
    }

    private final boolean isHaveStoredForMoreThatAYear(String dateStored) {
        return LocalDate.parse(dateStored, DateTimeFormatter.ofPattern("yyyy-MM-dd")).isBefore(LocalDate.now().minus(1L, (TemporalUnit) ChronoUnit.YEARS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isIdRegistered(String tripId) {
        return this.persistenceProvider.getString(tripId, "").length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateRegisters() {
        for (Map.Entry<String, String> entry : this.persistenceProvider.getAllStringEntries().entrySet()) {
            String key = entry.getKey();
            if (isHaveStoredForMoreThatAYear(entry.getValue())) {
                deleteRegister(key);
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.takeover.TakeOverDataStore
    public Object isEGTripIdAndIsNotRegister(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        return C84078i.m264606g(this.ioCoroutineDispatcher, new C112882(str, null), continuation);
    }

    @Override // com.expedia.bookings.androidcommon.takeover.TakeOverDataStore
    public boolean isEnabledPushAndShare() {
        return this.tnLEvaluator.isVariantOne(TnLMVTValue.TRIP_OVERVIEW_PUSH_AND_SHARE, true);
    }

    @Override // com.expedia.bookings.androidcommon.takeover.TakeOverDataStore
    public boolean isEnabledShowTakeOverComponent() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.TRIP_OVERVIEW_PAGE_TAKE_OVER, true);
    }

    @Override // com.expedia.bookings.androidcommon.takeover.TakeOverDataStore
    public Object registerTrip(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objM264606g = C84078i.m264606g(this.ioCoroutineDispatcher, new C112892(str, null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }
}

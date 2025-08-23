package com.expedia.bookings.services.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.EnumC88742a;
import zv3.InterfaceC88748g;

/* compiled from: BufferedExternalTelemetryService.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JS\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192*\u0010\u001d\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001c0\u001b\"\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ5\u0010%\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020 2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/services/telemetry/BufferedExternalTelemetryService;", "Lcom/expedia/bookings/services/telemetry/ExternalTelemetryService;", "Lcom/expedia/bookings/services/telemetry/DefaultExternalTelemetryService;", "defaultExternalTelemetryService", "Lxv3/o0;", "ioScope", "", "capacity", "", "flushInterval", "Lcom/expedia/bookings/services/telemetry/SystemEventLoggerMetadata;", "systemEventLoggerMetadata", "<init>", "(Lcom/expedia/bookings/services/telemetry/DefaultExternalTelemetryService;Lxv3/o0;IJLcom/expedia/bookings/services/telemetry/SystemEventLoggerMetadata;)V", "Lcom/expedia/bookings/services/telemetry/TelemetrySystemEvent;", "event", "", "sendEvent", "(Lcom/expedia/bookings/services/telemetry/TelemetrySystemEvent;)V", "Lxv3/b2;", "startConsumer", "()Lxv3/b2;", "", "metricName", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", BranchConstants.BRANCH_EVENT_LEVEL, "", "Lkotlin/Pair;", C20314k.a.f69535g, "reportMetric", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;[Lkotlin/Pair;)V", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "", "data", "", "error", "log", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;Ljava/util/Map;Ljava/lang/Throwable;)V", "Lcom/expedia/bookings/services/telemetry/DefaultExternalTelemetryService;", "Lxv3/o0;", "I", "J", "Lcom/expedia/bookings/services/telemetry/SystemEventLoggerMetadata;", "Lzv3/g;", "eventChannel", "Lzv3/g;", "jobConsumer", "Lxv3/b2;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class BufferedExternalTelemetryService implements ExternalTelemetryService {
    private final int capacity;

    @NotNull
    private final DefaultExternalTelemetryService defaultExternalTelemetryService;

    @NotNull
    private final InterfaceC88748g<TelemetrySystemEvent> eventChannel;
    private final long flushInterval;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private InterfaceC84046b2 jobConsumer;

    @NotNull
    private final SystemEventLoggerMetadata systemEventLoggerMetadata;

    /* compiled from: BufferedExternalTelemetryService.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService$sendEvent$1", m123675f = "BufferedExternalTelemetryService.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService$sendEvent$1 */
    public static final class C125811 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TelemetrySystemEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125811(TelemetrySystemEvent telemetrySystemEvent, Continuation<? super C125811> continuation) {
            super(2, continuation);
            this.$event = telemetrySystemEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BufferedExternalTelemetryService.this.new C125811(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g interfaceC88748g = BufferedExternalTelemetryService.this.eventChannel;
                TelemetrySystemEvent telemetrySystemEvent = this.$event;
                this.label = 1;
                if (interfaceC88748g.mo136340t(telemetrySystemEvent, this) == objM68194g) {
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
            return ((C125811) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BufferedExternalTelemetryService.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService$startConsumer$1", m123675f = "BufferedExternalTelemetryService.kt", m123676l = {79}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService$startConsumer$1 */
    public static final class C125821 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        /* compiled from: BufferedExternalTelemetryService.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService$startConsumer$1$1", m123675f = "BufferedExternalTelemetryService.kt", m123676l = {81}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService$startConsumer$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<TelemetrySystemEvent> $eventList;
            int label;
            final /* synthetic */ BufferedExternalTelemetryService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(List<TelemetrySystemEvent> list, BufferedExternalTelemetryService bufferedExternalTelemetryService, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$eventList = list;
                this.this$0 = bufferedExternalTelemetryService;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$eventList, this.this$0, continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0034 -> B:14:0x0037). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                /*
                    r3 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r3.label
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    kotlin.ResultKt.m122984b(r4)
                    goto L37
                Lf:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L17:
                    kotlin.ResultKt.m122984b(r4)
                L1a:
                    java.util.List<com.expedia.bookings.services.telemetry.TelemetrySystemEvent> r4 = r3.$eventList
                    int r4 = r4.size()
                    com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService r1 = r3.this$0
                    int r1 = com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService.access$getCapacity$p(r1)
                    if (r4 >= r1) goto L3f
                    com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService r4 = r3.this$0
                    zv3.g r4 = com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService.access$getEventChannel$p(r4)
                    r3.label = r2
                    java.lang.Object r4 = r4.mo278843e(r3)
                    if (r4 != r0) goto L37
                    return r0
                L37:
                    java.util.List<com.expedia.bookings.services.telemetry.TelemetrySystemEvent> r1 = r3.$eventList
                    com.expedia.bookings.services.telemetry.TelemetrySystemEvent r4 = (com.expedia.bookings.services.telemetry.TelemetrySystemEvent) r4
                    r1.add(r4)
                    goto L1a
                L3f:
                    kotlin.Unit r3 = kotlin.Unit.f159932a
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService.C125821.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C125821(Continuation<? super C125821> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BufferedExternalTelemetryService.this.new C125821(continuation);
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:11:0x003b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0039 -> B:12:0x003c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.label
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r7.L$0
                java.util.List r1 = (java.util.List) r1
                kotlin.ResultKt.m122984b(r8)
                goto L3c
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                kotlin.ResultKt.m122984b(r8)
            L1e:
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService r8 = com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService.this
                long r3 = com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService.access$getFlushInterval$p(r8)
                com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService$startConsumer$1$1 r8 = new com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService$startConsumer$1$1
                com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService r5 = com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService.this
                r6 = 0
                r8.<init>(r1, r5, r6)
                r7.L$0 = r1
                r7.label = r2
                java.lang.Object r8 = xv3.C84047b3.m264448e(r3, r8, r7)
                if (r8 != r0) goto L3c
                return r0
            L3c:
                r8 = r1
                java.util.Collection r8 = (java.util.Collection) r8
                boolean r8 = r8.isEmpty()
                if (r8 != 0) goto L4e
                com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService r8 = com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService.this
                com.expedia.bookings.services.telemetry.DefaultExternalTelemetryService r8 = com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService.access$getDefaultExternalTelemetryService$p(r8)
                r8.logEvents(r1)
            L4e:
                com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService r8 = com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService.this
                zv3.g r8 = com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService.access$getEventChannel$p(r8)
                boolean r8 = r8.isEmpty()
                if (r8 == 0) goto L1e
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService.C125821.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C125821) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public BufferedExternalTelemetryService(@NotNull DefaultExternalTelemetryService defaultExternalTelemetryService, @NotNull InterfaceC84103o0 ioScope, int i14, long j14, @NotNull SystemEventLoggerMetadata systemEventLoggerMetadata) {
        Intrinsics.checkNotNullParameter(defaultExternalTelemetryService, "defaultExternalTelemetryService");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        Intrinsics.checkNotNullParameter(systemEventLoggerMetadata, "systemEventLoggerMetadata");
        this.defaultExternalTelemetryService = defaultExternalTelemetryService;
        this.ioScope = ioScope;
        this.capacity = i14;
        this.flushInterval = j14;
        this.systemEventLoggerMetadata = systemEventLoggerMetadata;
        this.eventChannel = C88751j.m278926b(i14 - 1, EnumC88742a.f367004d, null, 4, null);
        this.jobConsumer = startConsumer();
    }

    private final void sendEvent(TelemetrySystemEvent event) {
        if (!this.jobConsumer.mo264413a()) {
            this.jobConsumer = startConsumer();
        }
        C84086k.m264625d(this.ioScope, null, null, new C125811(event, null), 3, null);
    }

    private final InterfaceC84046b2 startConsumer() {
        return C84086k.m264625d(this.ioScope, null, null, new C125821(null), 3, null);
    }

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger
    public void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, Throwable error) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Map mapM123589B = C41077t.m123589B(data);
        mapM123589B.putAll(this.systemEventLoggerMetadata.getMetadataForTelemetryEvent());
        if (error != null) {
            String localizedMessage = error.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = error.getClass().getName();
            }
            Intrinsics.m123812g(localizedMessage);
            mapM123589B.put("errorMessage", localizedMessage);
        }
        sendEvent(new TelemetrySystemEvent(event.getName(), event.getLevel().name(), mapM123589B));
    }

    @Override // com.expedia.bookings.services.telemetry.ExternalTelemetryService
    public void reportMetric(@NotNull String metricName, @NotNull String duration, @NotNull SystemEventLogLevel level, @NotNull Pair<String, String>... tags) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Map mapM123595o = C41077t.m123595o(TuplesKt.m122991a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, duration));
        for (Pair<String, String> pair : tags) {
            mapM123595o.put(pair.m122970e(), pair.m122971f());
        }
        String lowerCase = metricName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        sendEvent(new TelemetrySystemEvent(lowerCase, level.name(), mapM123595o));
    }
}

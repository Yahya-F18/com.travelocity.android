package com.expedia.bookings.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.analytics.platformentry.PlatformEntryDeeplinkData;
import com.expedia.analytics.platformentry.PlatformEntryDeeplinkType;
import com.expedia.analytics.platformentry.PlatformEntryService;
import com.expedia.analytics.platformentry.PlatformEntrySystemEvent;
import com.expedia.bookings.activity.DeepLinkRouterActivity;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: PlatformEntryLifecycleObserver.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010\u001dJ!\u0010'\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b+\u0010*J\u0017\u0010,\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b,\u0010*J\u0017\u0010-\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b-\u0010*J\u001f\u0010/\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#2\u0006\u0010.\u001a\u00020%H\u0016¢\u0006\u0004\b/\u0010(J\u0017\u00100\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b0\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\f098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006>"}, m122960d2 = {"Lcom/expedia/bookings/lifecycle/PlatformEntryLifecycleObserver;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Lxv3/k0;", "dispatcher", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "platformEntryDataCollector", "Lcom/expedia/analytics/platformentry/PlatformEntryService;", "platformEntryService", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logger", "<init>", "(Lxv3/k0;Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;Lcom/expedia/analytics/platformentry/PlatformEntryService;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "", "isFirstActivity", "()Z", "isShortCut", "", "reportManualAppOpen", "(Z)V", "", PlatformEntrySystemEvent.DATA_INCOMING_URL, PlatformEntrySystemEvent.DATA_TARGET_URL, "resolvedUrl", "referer", "reportUniversalDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/analytics/platformentry/PlatformEntryDeeplinkData;", "platformEntryDeeplinkData", "reportBranchDeeplink", "(Lcom/expedia/analytics/platformentry/PlatformEntryDeeplinkData;)V", "reportButtonDeeplink", "reportPushNotification", "reportInternalNavigation", "()V", "reportFacebookDeeplink", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "Lcom/expedia/analytics/platformentry/PlatformEntryService;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "", "activityCount", "I", "manualAppOpenReported", "Z", "Law3/e0;", "shouldReportManualAppOpen", "Law3/e0;", "activityNamePrefix", "Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PlatformEntryLifecycleObserver implements Application.ActivityLifecycleCallbacks {
    public static final int $stable = 8;
    private int activityCount;

    @NotNull
    private final String activityNamePrefix;

    @NotNull
    private final SystemEventLogger logger;
    private boolean manualAppOpenReported;

    @NotNull
    private final PlatformEntryDataCollector platformEntryDataCollector;

    @NotNull
    private final PlatformEntryService platformEntryService;

    @NotNull
    private InterfaceC5597e0<Boolean> shouldReportManualAppOpen;

    /* compiled from: PlatformEntryLifecycleObserver.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$1", m123675f = "PlatformEntryLifecycleObserver.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$1 */
    public static final class C119151 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C119151(Continuation<? super C119151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlatformEntryLifecycleObserver.this.new C119151(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC5597e0 interfaceC5597e0 = PlatformEntryLifecycleObserver.this.shouldReportManualAppOpen;
                InterfaceC5604i<Boolean> interfaceC5604i = new InterfaceC5604i<Boolean>() { // from class: com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$1$invokeSuspend$$inlined$filter$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$1$invokeSuspend$$inlined$filter$1$2 */
                    public static final class C119142<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$1$invokeSuspend$$inlined$filter$1$2", m123675f = "PlatformEntryLifecycleObserver.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return C119142.this.emit(null, this);
                            }
                        }

                        public C119142(InterfaceC5606j interfaceC5606j) {
                            this.$this_unsafeFlow = interfaceC5606j;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // aw3.InterfaceC5606j
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$1$invokeSuspend$$inlined$filter$1.C119142.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$1$invokeSuspend$$inlined$filter$1.C119142.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$1$invokeSuspend$$inlined$filter$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.m122984b(r6)
                                goto L48
                            L29:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L31:
                                kotlin.ResultKt.m122984b(r6)
                                aw3.j r4 = r4.$this_unsafeFlow
                                r6 = r5
                                java.lang.Boolean r6 = (java.lang.Boolean) r6
                                boolean r6 = r6.booleanValue()
                                if (r6 == 0) goto L48
                                r0.label = r3
                                java.lang.Object r4 = r4.emit(r5, r0)
                                if (r4 != r1) goto L48
                                return r1
                            L48:
                                kotlin.Unit r4 = kotlin.Unit.f159932a
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$1$invokeSuspend$$inlined$filter$1.C119142.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation) {
                        Object objCollect = interfaceC5597e0.collect(new C119142(interfaceC5606j), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                };
                final PlatformEntryLifecycleObserver platformEntryLifecycleObserver = PlatformEntryLifecycleObserver.this;
                InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver.1.2
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                        C78546a.INSTANCE.mo246636a("MATCH LOG Manual app Open triggered", new Object[0]);
                        SystemEventLogger.DefaultImpls.log$default(platformEntryLifecycleObserver.logger, new PlatformEntrySystemEvent(null, 1, null), C41076s.m123584f(TuplesKt.m122991a(PlatformEntrySystemEvent.STEP_IN_USER_JOURNEY, PlatformEntrySystemEvent.STEP_MANUAL_APP_OPEN)), null, 4, null);
                        PlatformEntryLifecycleObserver.reportManualAppOpen$default(platformEntryLifecycleObserver, false, 1, null);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604i.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C119151) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PlatformEntryLifecycleObserver.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$2", m123675f = "PlatformEntryLifecycleObserver.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$2 */
    public static final class C119162 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C119162(Continuation<? super C119162> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlatformEntryLifecycleObserver.this.new C119162(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25652C = C5608k.m25652C(PlatformEntryLifecycleObserver.this.platformEntryDataCollector.getData());
                final PlatformEntryLifecycleObserver platformEntryLifecycleObserver = PlatformEntryLifecycleObserver.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver.2.1

                    /* compiled from: PlatformEntryLifecycleObserver.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    /* renamed from: com.expedia.bookings.lifecycle.PlatformEntryLifecycleObserver$2$1$WhenMappings */
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[PlatformEntryDeeplinkType.values().length];
                            try {
                                iArr[PlatformEntryDeeplinkType.UNIVERSAL.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[PlatformEntryDeeplinkType.BRANCH.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[PlatformEntryDeeplinkType.BUTTON.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            try {
                                iArr[PlatformEntryDeeplinkType.PUSH_NOTIFICATION.ordinal()] = 4;
                            } catch (NoSuchFieldError unused4) {
                            }
                            try {
                                iArr[PlatformEntryDeeplinkType.SHORTCUT.ordinal()] = 5;
                            } catch (NoSuchFieldError unused5) {
                            }
                            try {
                                iArr[PlatformEntryDeeplinkType.FACEBOOK.ordinal()] = 6;
                            } catch (NoSuchFieldError unused6) {
                            }
                            try {
                                iArr[PlatformEntryDeeplinkType.INTERNAL_NAVIGATION.ordinal()] = 7;
                            } catch (NoSuchFieldError unused7) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((PlatformEntryDeeplinkData) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(PlatformEntryDeeplinkData platformEntryDeeplinkData, Continuation<? super Unit> continuation) {
                        C78546a.INSTANCE.mo246636a("MATCH LOG Got data: " + platformEntryDeeplinkData, new Object[0]);
                        String incomingUrl = platformEntryDeeplinkData.getIncomingUrl();
                        SystemEventLogger.DefaultImpls.log$default(platformEntryLifecycleObserver.logger, new PlatformEntrySystemEvent(null, 1, null), C41077t.m123594n(TuplesKt.m122991a(PlatformEntrySystemEvent.STEP_IN_USER_JOURNEY, PlatformEntrySystemEvent.DATA_RECEIVED), TuplesKt.m122991a(PlatformEntrySystemEvent.DATA_PEV, platformEntryDeeplinkData.toString())), null, 4, null);
                        switch (WhenMappings.$EnumSwitchMapping$0[platformEntryDeeplinkData.getType().ordinal()]) {
                            case 1:
                                platformEntryLifecycleObserver.reportUniversalDeeplink(incomingUrl, platformEntryDeeplinkData.getTargetUrl(), platformEntryDeeplinkData.getResolvedUrl(), platformEntryDeeplinkData.getReferer());
                                break;
                            case 2:
                                platformEntryLifecycleObserver.reportBranchDeeplink(platformEntryDeeplinkData);
                                break;
                            case 3:
                                platformEntryLifecycleObserver.reportButtonDeeplink(platformEntryDeeplinkData);
                                break;
                            case 4:
                                platformEntryLifecycleObserver.reportPushNotification(platformEntryDeeplinkData);
                                break;
                            case 5:
                                PlatformEntryLifecycleObserver.reportManualAppOpen$default(platformEntryLifecycleObserver, false, 1, null);
                                break;
                            case 6:
                                platformEntryLifecycleObserver.reportFacebookDeeplink(platformEntryDeeplinkData);
                                break;
                            case 7:
                                platformEntryLifecycleObserver.reportInternalNavigation();
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        platformEntryLifecycleObserver.platformEntryDataCollector.reset();
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM25652C.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C119162) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PlatformEntryLifecycleObserver(@NotNull AbstractC84087k0 dispatcher, @NotNull PlatformEntryDataCollector platformEntryDataCollector, @NotNull PlatformEntryService platformEntryService, @NotNull SystemEventLogger logger) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(platformEntryDataCollector, "platformEntryDataCollector");
        Intrinsics.checkNotNullParameter(platformEntryService, "platformEntryService");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.platformEntryDataCollector = platformEntryDataCollector;
        this.platformEntryService = platformEntryService;
        this.logger = logger;
        this.shouldReportManualAppOpen = C5629u0.m25784a(Boolean.FALSE);
        this.activityNamePrefix = "com.expedia";
        C78546a.INSTANCE.mo246636a("MATCH LOG init start", new Object[0]);
        C84086k.m264625d(C84107p0.m264714a(dispatcher), null, null, new C119151(null), 3, null);
        C84086k.m264625d(C84107p0.m264714a(dispatcher), null, null, new C119162(null), 3, null);
    }

    private final boolean isFirstActivity() {
        return this.activityCount == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportBranchDeeplink(PlatformEntryDeeplinkData platformEntryDeeplinkData) {
        C78546a.INSTANCE.mo246636a("MATCH LOG Sending BRANCH deeplink reporting", new Object[0]);
        this.platformEntryService.appOpensViaBranchDeeplink(platformEntryDeeplinkData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportButtonDeeplink(PlatformEntryDeeplinkData platformEntryDeeplinkData) {
        C78546a.INSTANCE.mo246636a("MATCH LOG Sending BUTTON deeplink reporting", new Object[0]);
        this.platformEntryService.appOpensViaButtonDeeplink(platformEntryDeeplinkData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportFacebookDeeplink(PlatformEntryDeeplinkData platformEntryDeeplinkData) {
        this.platformEntryService.appOpensViaFacebookDeeplink(platformEntryDeeplinkData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportInternalNavigation() {
        C78546a.INSTANCE.mo246636a("MATCH LOG Internal deeplink or navigation triggered: No action needed.", new Object[0]);
    }

    private final void reportManualAppOpen(boolean isShortCut) {
        if (isShortCut || !this.manualAppOpenReported) {
            this.manualAppOpenReported = true;
            this.platformEntryService.appOpensViaLauncherIcon();
            C78546a.INSTANCE.mo246636a("MATCH LOG app opens Via Launcher icon reported", new Object[0]);
        }
    }

    public static /* synthetic */ void reportManualAppOpen$default(PlatformEntryLifecycleObserver platformEntryLifecycleObserver, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        platformEntryLifecycleObserver.reportManualAppOpen(z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportPushNotification(PlatformEntryDeeplinkData platformEntryDeeplinkData) {
        C78546a.INSTANCE.mo246636a("MATCH LOG Sending notification reporting", new Object[0]);
        this.platformEntryService.appOpensViaNotification(platformEntryDeeplinkData.getMktCode(), platformEntryDeeplinkData.getMktCodeDetail(), platformEntryDeeplinkData.getIncomingUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportUniversalDeeplink(String incomingUrl, String targetUrl, String resolvedUrl, String referer) {
        C78546a.INSTANCE.mo246636a("MATCH LOG Sending deeplink reporting", new Object[0]);
        PlatformEntryService platformEntryService = this.platformEntryService;
        if (referer == null) {
            referer = "";
        }
        platformEntryService.appOpensViaDeeplink(incomingUrl, targetUrl, resolvedUrl, referer);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activityCount++;
        C78546a.Companion companion = C78546a.INSTANCE;
        companion.mo246636a("MATCH LOG activity is: " + activity.getClass().getName(), new Object[0]);
        if (isFirstActivity() && C41405k.m130413P(activity.getClass().getName().toString(), this.activityNamePrefix, false, 2, null) && !Intrinsics.m123810e(activity.getClass().getName(), DeepLinkRouterActivity.class.getName())) {
            companion.mo246636a("MATCH LOG Manual app open should be reported", new Object[0]);
            this.shouldReportManualAppOpen.setValue(Boolean.TRUE);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}

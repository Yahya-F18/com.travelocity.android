package com.expedia.bookings.shaketoreport;

import android.app.Activity;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks;
import com.expedia.bookings.shaketoreport.view.ShakeToReportActivity;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: ShakeToReportController.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/ShakeToReportController;", "Lcom/expedia/bookings/androidcommon/dagger/NoopActivityLifecycleCallbacks;", "Landroid/hardware/SensorEventListener;", "Landroid/hardware/SensorManager;", "sensorManager", "Lcom/expedia/bookings/shaketoreport/FeatureEnabledController;", "featureEnabledController", "Lcom/expedia/bookings/shaketoreport/AccelerometerHelper;", "accelerometerHelper", "Lxv3/k0;", "dispatcher", "<init>", "(Landroid/hardware/SensorManager;Lcom/expedia/bookings/shaketoreport/FeatureEnabledController;Lcom/expedia/bookings/shaketoreport/AccelerometerHelper;Lxv3/k0;)V", "", "launchSurveyActivity", "()V", "Landroid/hardware/SensorEvent;", "event", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "Landroid/hardware/Sensor;", "sensor", "", "accuracy", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "Landroid/app/Activity;", "activity", "onActivityResumed", "(Landroid/app/Activity;)V", "onActivityStopped", "Lcom/expedia/bookings/shaketoreport/AccelerometerHelper;", "Lxv3/k0;", "foregroundActivity", "Landroid/app/Activity;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShakeToReportController extends NoopActivityLifecycleCallbacks implements SensorEventListener {

    @NotNull
    public static final String SCREEN_NAME_EXTRA = "screenNameExtra";

    @NotNull
    private final AccelerometerHelper accelerometerHelper;

    @NotNull
    private final AbstractC84087k0 dispatcher;
    private Activity foregroundActivity;
    public static final int $stable = 8;

    /* compiled from: ShakeToReportController.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.shaketoreport.ShakeToReportController$1", m123675f = "ShakeToReportController.kt", m123676l = {30}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.shaketoreport.ShakeToReportController$1 */
    public static final class C126011 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FeatureEnabledController $featureEnabledController;
        final /* synthetic */ ShakeToReportController $listener;
        final /* synthetic */ SensorManager $sensorManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C126011(FeatureEnabledController featureEnabledController, SensorManager sensorManager, ShakeToReportController shakeToReportController, Continuation<? super C126011> continuation) {
            super(2, continuation);
            this.$featureEnabledController = featureEnabledController;
            this.$sensorManager = sensorManager;
            this.$listener = shakeToReportController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C126011(this.$featureEnabledController, this.$sensorManager, this.$listener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC5597e0<Boolean> interfaceC5597e0IsEnabled = this.$featureEnabledController.isEnabled();
                InterfaceC5604i<Boolean> interfaceC5604i = new InterfaceC5604i<Boolean>() { // from class: com.expedia.bookings.shaketoreport.ShakeToReportController$1$invokeSuspend$$inlined$filter$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.shaketoreport.ShakeToReportController$1$invokeSuspend$$inlined$filter$1$2 */
                    public static final class C126002<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.bookings.shaketoreport.ShakeToReportController$1$invokeSuspend$$inlined$filter$1$2", m123675f = "ShakeToReportController.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.bookings.shaketoreport.ShakeToReportController$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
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
                                return C126002.this.emit(null, this);
                            }
                        }

                        public C126002(InterfaceC5606j interfaceC5606j) {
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
                                boolean r0 = r6 instanceof com.expedia.bookings.shaketoreport.ShakeToReportController$1$invokeSuspend$$inlined$filter$1.C126002.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.expedia.bookings.shaketoreport.ShakeToReportController$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.expedia.bookings.shaketoreport.ShakeToReportController$1$invokeSuspend$$inlined$filter$1.C126002.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.bookings.shaketoreport.ShakeToReportController$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.expedia.bookings.shaketoreport.ShakeToReportController$1$invokeSuspend$$inlined$filter$1$2$1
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
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.shaketoreport.ShakeToReportController$1$invokeSuspend$$inlined$filter$1.C126002.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation) {
                        Object objCollect = interfaceC5597e0IsEnabled.collect(new C126002(interfaceC5606j), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                };
                final SensorManager sensorManager = this.$sensorManager;
                final ShakeToReportController shakeToReportController = this.$listener;
                InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.shaketoreport.ShakeToReportController.1.2
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                        C78546a.Companion companion = C78546a.INSTANCE;
                        companion.mo246636a("ShakeToReport Enable Shake listener", new Object[0]);
                        sensorManager.registerListener(shakeToReportController, sensorManager.getDefaultSensor(10), 3);
                        companion.mo246636a("ShakeToReport listener registered!", new Object[0]);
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
            return ((C126011) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShakeToReportController.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.shaketoreport.ShakeToReportController$onSensorChanged$1", m123675f = "ShakeToReportController.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.shaketoreport.ShakeToReportController$onSensorChanged$1 */
    public static final class C126021 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SensorEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C126021(SensorEvent sensorEvent, Continuation<? super C126021> continuation) {
            super(2, continuation);
            this.$event = sensorEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShakeToReportController.this.new C126021(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (ShakeToReportController.this.accelerometerHelper.isValidEvent(this.$event)) {
                ShakeToReportController.this.launchSurveyActivity();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C126021) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ShakeToReportController(@NotNull SensorManager sensorManager, @NotNull FeatureEnabledController featureEnabledController, @NotNull AccelerometerHelper accelerometerHelper, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(sensorManager, "sensorManager");
        Intrinsics.checkNotNullParameter(featureEnabledController, "featureEnabledController");
        Intrinsics.checkNotNullParameter(accelerometerHelper, "accelerometerHelper");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.accelerometerHelper = accelerometerHelper;
        this.dispatcher = dispatcher;
        C84086k.m264625d(C84107p0.m264714a(dispatcher), null, null, new C126011(featureEnabledController, sensorManager, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchSurveyActivity() {
        Activity activity = this.foregroundActivity;
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) ShakeToReportActivity.class);
            intent.addFlags(536870912);
            intent.addFlags(67108864);
            intent.putExtra(SCREEN_NAME_EXTRA, (String) CollectionsKt.m123304G0(StringsKt.split$default(activity.getClass().getName().toString(), new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null)));
            activity.startActivity(intent);
        }
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C78546a.INSTANCE.mo246636a("ShakeToReport activity Resumed: " + activity.getClass().getName(), new Object[0]);
        this.foregroundActivity = activity;
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.m123810e(this.foregroundActivity, activity)) {
            this.foregroundActivity = null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        if (event == null) {
            return;
        }
        Activity activity = this.foregroundActivity;
        if (Intrinsics.m123810e(activity != null ? activity.getClass().getName() : null, ShakeToReportActivity.class.getName())) {
            return;
        }
        C84086k.m264625d(C84107p0.m264714a(this.dispatcher), null, null, new C126021(event, null), 3, null);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }
}

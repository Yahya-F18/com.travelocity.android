package p530q7;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p507p7.C59668b;
import p566r7.AbstractC63756m;
import p566r7.C63744a;
import p566r7.C63757n;
import p566r7.C63758o;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: MeasurementManagerFutures.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b&\u0018\u0000 \r2\u00020\u0001:\u0002\r\u000bB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006H'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lq7/a;", "", "<init>", "()V", "Landroid/net/Uri;", "trigger", "Lcom/google/common/util/concurrent/o;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/net/Uri;)Lcom/google/common/util/concurrent/o;", "", "b", "()Lcom/google/common/util/concurrent/o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ads-adservices-java_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: q7.a */
/* loaded from: classes12.dex */
public abstract class AbstractC62077a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: MeasurementManagerFutures.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0012\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0016\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001f¨\u0006 "}, m122960d2 = {"Lq7/a$a;", "Lq7/a;", "Lr7/m;", "mMeasurementManager", "<init>", "(Lr7/m;)V", "Lr7/a;", "deletionRequest", "Lcom/google/common/util/concurrent/o;", "", "e", "(Lr7/a;)Lcom/google/common/util/concurrent/o;", "Landroid/net/Uri;", "attributionSource", "Landroid/view/InputEvent;", "inputEvent", PhoneLaunchActivity.TAG, "(Landroid/net/Uri;Landroid/view/InputEvent;)Lcom/google/common/util/concurrent/o;", "trigger", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/net/Uri;)Lcom/google/common/util/concurrent/o;", "Lr7/n;", ReqResponseLog.KEY_REQUEST, "g", "(Lr7/n;)Lcom/google/common/util/concurrent/o;", "Lr7/o;", "h", "(Lr7/o;)Lcom/google/common/util/concurrent/o;", "", "b", "()Lcom/google/common/util/concurrent/o;", "Lr7/m;", "ads-adservices-java_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: q7.a$a */
    public static final class a extends AbstractC62077a {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final AbstractC63756m mMeasurementManager;

        /* compiled from: MeasurementManagerFutures.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$deleteRegistrationsAsync$1", m123675f = "MeasurementManagerFutures.kt", m123676l = {122}, m123677m = "invokeSuspend")
        /* renamed from: q7.a$a$a, reason: collision with other inner class name */
        public static final class C90058a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f246851d;

            public C90058a(C63744a c63744a, Continuation<? super C90058a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return a.this.new C90058a(null, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f246851d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    AbstractC63756m abstractC63756m = a.this.mMeasurementManager;
                    this.f246851d = 1;
                    if (abstractC63756m.mo198384a(null, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90058a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)I"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1", m123675f = "MeasurementManagerFutures.kt", m123676l = {169}, m123677m = "invokeSuspend")
        /* renamed from: q7.a$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Integer>, Object> {

            /* renamed from: d */
            public int f246853d;

            public b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return a.this.new b(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f246853d;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    return obj;
                }
                ResultKt.m122984b(obj);
                AbstractC63756m abstractC63756m = a.this.mMeasurementManager;
                this.f246853d = 1;
                Object objMo198385b = abstractC63756m.mo198385b(this);
                return objMo198385b == objM68194g ? objM68194g : objMo198385b;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Integer> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1", m123675f = "MeasurementManagerFutures.kt", m123676l = {133}, m123677m = "invokeSuspend")
        /* renamed from: q7.a$a$c */
        public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f246855d;

            /* renamed from: f */
            public final /* synthetic */ Uri f246857f;

            /* renamed from: g */
            public final /* synthetic */ InputEvent f246858g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Uri uri, InputEvent inputEvent, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f246857f = uri;
                this.f246858g = inputEvent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return a.this.new c(this.f246857f, this.f246858g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f246855d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    AbstractC63756m abstractC63756m = a.this.mMeasurementManager;
                    Uri uri = this.f246857f;
                    InputEvent inputEvent = this.f246858g;
                    this.f246855d = 1;
                    if (abstractC63756m.mo198386c(uri, inputEvent, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1", m123675f = "MeasurementManagerFutures.kt", m123676l = {141}, m123677m = "invokeSuspend")
        /* renamed from: q7.a$a$d */
        public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f246859d;

            /* renamed from: f */
            public final /* synthetic */ Uri f246861f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Uri uri, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f246861f = uri;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return a.this.new d(this.f246861f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f246859d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    AbstractC63756m abstractC63756m = a.this.mMeasurementManager;
                    Uri uri = this.f246861f;
                    this.f246859d = 1;
                    if (abstractC63756m.mo198387d(uri, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebSourceAsync$1", m123675f = "MeasurementManagerFutures.kt", m123676l = {151}, m123677m = "invokeSuspend")
        /* renamed from: q7.a$a$e */
        public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f246862d;

            public e(C63757n c63757n, Continuation<? super e> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return a.this.new e(null, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f246862d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    AbstractC63756m abstractC63756m = a.this.mMeasurementManager;
                    this.f246862d = 1;
                    if (abstractC63756m.mo198388e(null, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebTriggerAsync$1", m123675f = "MeasurementManagerFutures.kt", m123676l = {161}, m123677m = "invokeSuspend")
        /* renamed from: q7.a$a$f */
        public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f246864d;

            public f(C63758o c63758o, Continuation<? super f> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return a.this.new f(null, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f246864d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    AbstractC63756m abstractC63756m = a.this.mMeasurementManager;
                    this.f246864d = 1;
                    if (abstractC63756m.mo198389f(null, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(@NotNull AbstractC63756m mMeasurementManager) {
            Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
            this.mMeasurementManager = mMeasurementManager;
        }

        @Override // p530q7.AbstractC62077a
        @NotNull
        /* renamed from: b */
        public InterfaceFutureC19207o<Integer> mo193461b() {
            return C59668b.m186587c(C84086k.m264623b(C84107p0.m264714a(C84060e1.m264494a()), null, null, new b(null), 3, null), null, 1, null);
        }

        @Override // p530q7.AbstractC62077a
        @NotNull
        /* renamed from: c */
        public InterfaceFutureC19207o<Unit> mo193462c(@NotNull Uri trigger) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            return C59668b.m186587c(C84086k.m264623b(C84107p0.m264714a(C84060e1.m264494a()), null, null, new d(trigger, null), 3, null), null, 1, null);
        }

        @NotNull
        /* renamed from: e */
        public InterfaceFutureC19207o<Unit> m193464e(@NotNull C63744a deletionRequest) {
            Intrinsics.checkNotNullParameter(deletionRequest, "deletionRequest");
            return C59668b.m186587c(C84086k.m264623b(C84107p0.m264714a(C84060e1.m264494a()), null, null, new C90058a(deletionRequest, null), 3, null), null, 1, null);
        }

        @NotNull
        /* renamed from: f */
        public InterfaceFutureC19207o<Unit> m193465f(@NotNull Uri attributionSource, InputEvent inputEvent) {
            Intrinsics.checkNotNullParameter(attributionSource, "attributionSource");
            return C59668b.m186587c(C84086k.m264623b(C84107p0.m264714a(C84060e1.m264494a()), null, null, new c(attributionSource, inputEvent, null), 3, null), null, 1, null);
        }

        @NotNull
        /* renamed from: g */
        public InterfaceFutureC19207o<Unit> m193466g(@NotNull C63757n request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return C59668b.m186587c(C84086k.m264623b(C84107p0.m264714a(C84060e1.m264494a()), null, null, new e(request, null), 3, null), null, 1, null);
        }

        @NotNull
        /* renamed from: h */
        public InterfaceFutureC19207o<Unit> m193467h(@NotNull C63758o request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return C59668b.m186587c(C84086k.m264623b(C84107p0.m264714a(C84060e1.m264494a()), null, null, new f(request, null), 3, null), null, 1, null);
        }
    }

    /* compiled from: MeasurementManagerFutures.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lq7/a$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lq7/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Lq7/a;", "ads-adservices-java_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: q7.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final AbstractC62077a m193468a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC63756m abstractC63756mM198397a = AbstractC63756m.INSTANCE.m198397a(context);
            if (abstractC63756mM198397a != null) {
                return new a(abstractC63756mM198397a);
            }
            return null;
        }

        public Companion() {
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final AbstractC62077a m193460a(@NotNull Context context) {
        return INSTANCE.m193468a(context);
    }

    @NotNull
    /* renamed from: b */
    public abstract InterfaceFutureC19207o<Integer> mo193461b();

    @NotNull
    /* renamed from: c */
    public abstract InterfaceFutureC19207o<Unit> mo193462c(@NotNull Uri trigger);
}

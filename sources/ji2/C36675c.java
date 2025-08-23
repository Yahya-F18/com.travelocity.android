package ji2;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: ComponentLoadMonitoring.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lji2/e;", CarsTestingTags.CHECKBOX_COMPONENT, "Luz2/d;", "result", "Liz2/c;", "refreshDataAction", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lji2/e;Luz2/d;Liz2/c;Landroidx/compose/runtime/a;II)V", "loyalty-signals_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ji2.c */
/* loaded from: classes18.dex */
public final class C36675c {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ji2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f140845d;

        /* renamed from: e */
        public /* synthetic */ Object f140846e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f140847f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f140848g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f140849h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f140850i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f140847f = interfaceC77835d;
            this.f140848g = coroutineContext;
            this.f140849h = function1;
            this.f140850i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f140847f, this.f140848g, this.f140849h, this.f140850i, continuation);
            aVar.f140846e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f140845d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f140846e;
            this.f140847f.subscribe(Reflection.m123839c(Reload.class), interfaceC84103o0, this.f140848g, this.f140849h, this.f140850i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ComponentLoadMonitoring.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.loyaltysignals.rewardshub.ComponentLoadMonitoringKt$ComponentLoadMonitoring$1$1", m123675f = "ComponentLoadMonitoring.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ji2.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f140851d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f140852e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC76863d<?> f140853f;

        /* renamed from: g */
        public final /* synthetic */ EnumC36677e f140854g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, AbstractC76863d<?> abstractC76863d, EnumC36677e enumC36677e, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f140852e = interfaceC77835d;
            this.f140853f = abstractC76863d;
            this.f140854g = enumC36677e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f140852e, this.f140853f, this.f140854g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f140851d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f140852e.publish(new ComponentStateUpdate(null, new StateUpdatePayload(C36680h.m109603a(this.f140853f), this.f140854g), 1, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0179  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109592c(@org.jetbrains.annotations.NotNull final ji2.EnumC36677e r16, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<?> r17, iz2.InterfaceC35841c r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ji2.C36675c.m109592c(ji2.e, uz2.d, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m109593d(InterfaceC35841c interfaceC35841c, Reload it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m109594e(EnumC36677e enumC36677e, AbstractC76863d abstractC76863d, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109592c(enumC36677e, abstractC76863d, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

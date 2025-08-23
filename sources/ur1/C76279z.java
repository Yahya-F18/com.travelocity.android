package ur1;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21019c;
import p163d.C21024h;
import p255g.C28657l;
import sz2.InterfaceC71247a;
import xv3.InterfaceC84103o0;
import zk2.C87969e;

/* compiled from: PushNotificationUtil.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ln0/i1;", "", "activated", "Lsz2/a;", "helper", "Lsz2/a$a;", "source", "Lkotlin/Function1;", "", "onPermissionResult", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/i1;Lsz2/a;Lsz2/a$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ur1.z */
/* loaded from: classes18.dex */
public final class C76279z {

    /* compiled from: PushNotificationUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.common.PushNotificationUtilKt$RequestPushNotificationPermission$1$1", m123675f = "PushNotificationUtil.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ur1.z$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f309436d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f309437e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC71247a f309438f;

        /* renamed from: g */
        public final /* synthetic */ Context f309439g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC71247a.a f309440h;

        /* renamed from: i */
        public final /* synthetic */ C21024h<String, Boolean> f309441i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC71247a interfaceC71247a, Context context, InterfaceC71247a.a aVar, C21024h<String, Boolean> c21024h, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f309437e = interfaceC53449i1;
            this.f309438f = interfaceC71247a;
            this.f309439g = context;
            this.f309440h = aVar;
            this.f309441i = c21024h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f309437e, this.f309438f, this.f309439g, this.f309440h, this.f309441i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f309436d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f309437e.getValue().booleanValue()) {
                if (this.f309438f.shouldShowPermission(this.f309439g)) {
                    this.f309438f.onPermissionRequested(this.f309440h);
                    this.f309441i.m77483a("android.permission.POST_NOTIFICATIONS");
                } else {
                    C87969e.m276701a(this.f309439g);
                }
                this.f309437e.setValue(Boxing.m123669a(false));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public static final void m238969c(@NotNull final InterfaceC53449i1<Boolean> activated, @NotNull final InterfaceC71247a helper, @NotNull final InterfaceC71247a.a source, @NotNull final Function1<? super Boolean, Unit> onPermissionResult, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(activated, "activated");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onPermissionResult, "onPermissionResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1437551067);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(activated) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(helper) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(source) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPermissionResult) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1437551067, i15, -1, "com.eg.shareduicomponents.communicationcenter.common.RequestPushNotificationPermission (PushNotificationUtil.kt:18)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            C28657l c28657l = new C28657l();
            interfaceC3048aMo12172C.mo12271u(1343593122);
            int i16 = i15 & 896;
            boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(helper) | interfaceC3048aMo12172C.mo12203Q(context) | (i16 == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ur1.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76279z.m238970d(onPermissionResult, helper, context, source, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21024h c21024hM61603a = C21019c.m61603a(c28657l, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
            Boolean value = activated.getValue();
            interfaceC3048aMo12172C.mo12271u(1343598631);
            boolean zMo12203Q2 = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(helper) | interfaceC3048aMo12172C.mo12203Q(context) | (i16 == 256) | interfaceC3048aMo12172C.mo12203Q(c21024hM61603a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                a aVar = new a(activated, helper, context, source, c21024hM61603a, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O2 = aVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(value, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ur1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76279z.m238971e(activated, helper, source, onPermissionResult, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m238970d(Function1 function1, InterfaceC71247a interfaceC71247a, Context context, InterfaceC71247a.a aVar, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        interfaceC71247a.onPermissionResult(context, z14, aVar);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m238971e(InterfaceC53449i1 interfaceC53449i1, InterfaceC71247a interfaceC71247a, InterfaceC71247a.a aVar, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m238969c(interfaceC53449i1, interfaceC71247a, aVar, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

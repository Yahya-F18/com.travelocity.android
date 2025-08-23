package rp2;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.location.FusedLocationProviderClient;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: LocationRequesterHelper.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0087@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lrp2/b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Landroid/location/Location;", "", "onSuccess", "Lkotlin/Function0;", "onFailure", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/gms/location/FusedLocationProviderClient;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/google/android/gms/location/FusedLocationProviderClient;", "fusedLocationClient", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rp2.b */
/* loaded from: classes2.dex */
public final class C65860b {

    /* renamed from: a, reason: from kotlin metadata */
    public FusedLocationProviderClient fusedLocationClient;

    /* compiled from: LocationRequesterHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.helpers.LocationRequesterHelper$isGooglePlayServicesAvailable$2", m123675f = "LocationRequesterHelper.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: rp2.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f264495d;

        /* renamed from: e */
        public final /* synthetic */ Context f264496e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f264496e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f264496e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f264495d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Boxing.m123669a(new GoogleApiAvailability().isGooglePlayServicesAvailable(this.f264496e) == 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Boolean> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LocationRequesterHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.helpers.LocationRequesterHelper", m123675f = "LocationRequesterHelper.kt", m123676l = {24, 31}, m123677m = "requestCurrentLocation")
    /* renamed from: rp2.b$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f264497d;

        /* renamed from: e */
        public Object f264498e;

        /* renamed from: f */
        public Object f264499f;

        /* renamed from: g */
        public Object f264500g;

        /* renamed from: h */
        public /* synthetic */ Object f264501h;

        /* renamed from: j */
        public int f264503j;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f264501h = obj;
            this.f264503j |= Integer.MIN_VALUE;
            return C65860b.this.m206737c(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ Object m206734d(C65860b c65860b, Context context, Function1 function1, Function0 function0, Continuation continuation, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function0 = new Function0() { // from class: rp2.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C65860b.m206735e();
                }
            };
        }
        return c65860b.m206737c(context, function1, function0, continuation);
    }

    /* renamed from: e */
    public static final Unit m206735e() {
        return Unit.f159932a;
    }

    /* renamed from: b */
    public final Object m206736b(Context context, Continuation<? super Boolean> continuation) {
        return C84078i.m264606g(C84060e1.m264495b(), new a(context, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @android.annotation.SuppressLint({"MissingPermission"})
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m206737c(@org.jetbrains.annotations.NotNull android.content.Context r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super android.location.Location, kotlin.Unit> r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof rp2.C65860b.b
            if (r0 == 0) goto L13
            r0 = r9
            rp2.b$b r0 = (rp2.C65860b.b) r0
            int r1 = r0.f264503j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f264503j = r1
            goto L18
        L13:
            rp2.b$b r0 = new rp2.b$b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f264501h
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f264503j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L53
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.f264498e
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            java.lang.Object r6 = r0.f264497d
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            kotlin.ResultKt.m122984b(r9)
            goto L9d
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            java.lang.Object r5 = r0.f264500g
            r8 = r5
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            java.lang.Object r5 = r0.f264499f
            r7 = r5
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r5 = r0.f264498e
            r6 = r5
            android.content.Context r6 = (android.content.Context) r6
            java.lang.Object r5 = r0.f264497d
            rp2.b r5 = (rp2.C65860b) r5
            kotlin.ResultKt.m122984b(r9)
            goto L67
        L53:
            kotlin.ResultKt.m122984b(r9)
            r0.f264497d = r5
            r0.f264498e = r6
            r0.f264499f = r7
            r0.f264500g = r8
            r0.f264503j = r4
            java.lang.Object r9 = r5.m206736b(r6, r0)
            if (r9 != r1) goto L67
            goto L9a
        L67:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L75
            r8.invoke()
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        L75:
            com.google.android.gms.location.FusedLocationProviderClient r9 = r5.fusedLocationClient
            if (r9 != 0) goto L7f
            com.google.android.gms.location.FusedLocationProviderClient r6 = com.google.android.gms.location.LocationServices.getFusedLocationProviderClient(r6)
            r5.fusedLocationClient = r6
        L7f:
            com.google.android.gms.location.FusedLocationProviderClient r5 = r5.fusedLocationClient
            if (r5 == 0) goto La6
            com.google.android.gms.tasks.Task r5 = r5.getLastLocation()
            if (r5 == 0) goto La6
            r0.f264497d = r7
            r0.f264498e = r8
            r6 = 0
            r0.f264499f = r6
            r0.f264500g = r6
            r0.f264503j = r3
            java.lang.Object r9 = jw3.C38404b.m114892b(r5, r0)
            if (r9 != r1) goto L9b
        L9a:
            return r1
        L9b:
            r6 = r7
            r5 = r8
        L9d:
            android.location.Location r9 = (android.location.Location) r9
            if (r9 == 0) goto La5
            r6.invoke(r9)
            goto La9
        La5:
            r8 = r5
        La6:
            r8.invoke()
        La9:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: rp2.C65860b.m206737c(android.content.Context, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

package wp3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.Projection;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import io.ably.lib.transport.Defaults;
import java.util.concurrent.CancellationException;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import xv3.InterfaceC84098n;

/* compiled from: CameraPositionState.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 I2\u00020\u0001:\u0002+0B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0087@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR+\u0010#\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R+\u0010*\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020$8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R+\u0010/\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u0005R\u0014\u00102\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R/\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010\u001e\u001a\u0004\b4\u00105\"\u0004\b6\u0010\nR/\u0010;\u001a\u0004\u0018\u00010\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010\u001e\u001a\u0004\b8\u00109\"\u0004\b:\u0010\u0016R/\u0010A\u001a\u0004\u0018\u00010\u00012\b\u0010\u001c\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010\u001e\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0013\u0010E\u001a\u0004\u0018\u00010B8F¢\u0006\u0006\u001a\u0004\bC\u0010DR$\u0010\u0003\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bG\u0010-\"\u0004\bH\u0010\u0005¨\u0006J"}, m122960d2 = {"Lwp3/b;", "", "Lcom/google/android/gms/maps/model/CameraPosition;", "position", "<init>", "(Lcom/google/android/gms/maps/model/CameraPosition;)V", "Lcom/google/android/gms/maps/GoogleMap;", "map", "", "w", "(Lcom/google/android/gms/maps/GoogleMap;)V", "Lcom/google/android/gms/maps/CameraUpdate;", "update", "", "durationMs", "i", "(Lcom/google/android/gms/maps/CameraUpdate;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s", "(Lcom/google/android/gms/maps/CameraUpdate;)V", "Lwp3/b$d;", "callback", "j", "(Lwp3/b$d;)V", "Lxv3/n;", "continuation", "t", "(Lcom/google/android/gms/maps/GoogleMap;Lcom/google/android/gms/maps/CameraUpdate;ILxv3/n;)V", "", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "r", "()Z", "y", "(Z)V", "isMoving", "Lwp3/a;", "b", "k", "()Lwp3/a;", "u", "(Lwp3/a;)V", "cameraMoveStartedReason", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "q", "()Lcom/google/android/gms/maps/model/CameraPosition;", "B", "rawPosition", "d", "Lkotlin/Unit;", "lock", "e", "l", "()Lcom/google/android/gms/maps/GoogleMap;", Defaults.ABLY_VERSION_PARAM, PhoneLaunchActivity.TAG, "n", "()Lwp3/b$d;", "z", "onMapChanged", "g", "m", "()Ljava/lang/Object;", "x", "(Ljava/lang/Object;)V", "movementOwner", "Lcom/google/android/gms/maps/Projection;", "p", "()Lcom/google/android/gms/maps/Projection;", "projection", "value", "o", "A", "h", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wp3.b */
/* loaded from: classes10.dex */
public final class C80151b {

    /* renamed from: i */
    public static final int f331150i = 0;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isMoving;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 cameraMoveStartedReason;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 rawPosition;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Unit lock;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 map;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onMapChanged;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 movementOwner;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    @NotNull
    public static final InterfaceC81233k<C80151b, CameraPosition> f331151j = C81234l.m256829a(a.f331159d, b.f331160d);

    /* compiled from: CameraPositionState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lwp3/b;", "it", "Lcom/google/android/gms/maps/model/CameraPosition;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lwp3/b;)Lcom/google/android/gms/maps/model/CameraPosition;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC81235m, C80151b, CameraPosition> {

        /* renamed from: d */
        public static final a f331159d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CameraPosition invoke(@NotNull InterfaceC81235m Saver, @NotNull C80151b it) {
            Intrinsics.checkNotNullParameter(Saver, "$this$Saver");
            Intrinsics.checkNotNullParameter(it, "it");
            return it.m253275o();
        }
    }

    /* compiled from: CameraPositionState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcom/google/android/gms/maps/model/CameraPosition;", "it", "Lwp3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/maps/model/CameraPosition;)Lwp3/b;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.b$b */
    public static final class b extends Lambda implements Function1<CameraPosition, C80151b> {

        /* renamed from: d */
        public static final b f331160d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C80151b invoke(@NotNull CameraPosition it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new C80151b(it);
        }
    }

    /* compiled from: CameraPositionState.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lwp3/b$c;", "", "<init>", "()V", "Lx0/k;", "Lwp3/b;", "Lcom/google/android/gms/maps/model/CameraPosition;", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.b$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C80151b, CameraPosition> m253289a() {
            return C80151b.f331151j;
        }

        public Companion() {
        }
    }

    /* compiled from: CameraPositionState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.google.maps.android.compose.CameraPositionState", m123675f = "CameraPositionState.kt", m123676l = {324}, m123677m = "animate")
    /* renamed from: wp3.b$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f331161d;

        /* renamed from: e */
        public Object f331162e;

        /* renamed from: f */
        public Object f331163f;

        /* renamed from: g */
        public int f331164g;

        /* renamed from: h */
        public /* synthetic */ Object f331165h;

        /* renamed from: j */
        public int f331167j;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f331165h = obj;
            this.f331167j |= Integer.MIN_VALUE;
            return C80151b.this.m253269i(null, 0, this);
        }
    }

    /* compiled from: CameraPositionState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.b$f */
    public static final class f extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: e */
        public final /* synthetic */ g f331169e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(g gVar) {
            super(1);
            this.f331169e = gVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            C80151b.this.lock;
            Unit unit = Unit.f159932a;
            C80151b c80151b = C80151b.this;
            g gVar = this.f331169e;
            synchronized (unit) {
                if (c80151b.m253274n() == gVar) {
                    c80151b.m253286z(null);
                }
            }
        }
    }

    /* compiled from: CameraPositionState.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"wp3/b$g", "Lwp3/b$d;", "Lcom/google/android/gms/maps/GoogleMap;", "newMap", "", "b", "(Lcom/google/android/gms/maps/GoogleMap;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.b$g */
    public static final class g implements d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84098n<Unit> f331170a;

        /* renamed from: b */
        public final /* synthetic */ C80151b f331171b;

        /* renamed from: c */
        public final /* synthetic */ CameraUpdate f331172c;

        /* renamed from: d */
        public final /* synthetic */ int f331173d;

        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC84098n<? super Unit> interfaceC84098n, C80151b c80151b, CameraUpdate cameraUpdate, int i14) {
            this.f331170a = interfaceC84098n;
            this.f331171b = c80151b;
            this.f331172c = cameraUpdate;
            this.f331173d = i14;
        }

        @Override // wp3.C80151b.d
        /* renamed from: a */
        public void mo253290a() {
            InterfaceC84098n<Unit> interfaceC84098n = this.f331170a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(new CancellationException("Animation cancelled"))));
        }

        @Override // wp3.C80151b.d
        /* renamed from: b */
        public void mo253291b(GoogleMap newMap) {
            if (newMap != null) {
                this.f331171b.m253280t(newMap, this.f331172c, this.f331173d, this.f331170a);
                return;
            }
            InterfaceC84098n<Unit> interfaceC84098n = this.f331170a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(new CancellationException("internal error; no GoogleMap available"))));
            throw new IllegalStateException("internal error; no GoogleMap available to animate position");
        }
    }

    /* compiled from: CameraPositionState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcom/google/android/gms/maps/GoogleMap;", "it", "", "b", "(Lcom/google/android/gms/maps/GoogleMap;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.b$h */
    public static final class h implements d {

        /* renamed from: a */
        public final /* synthetic */ CameraUpdate f331174a;

        public h(CameraUpdate cameraUpdate) {
            this.f331174a = cameraUpdate;
        }

        @Override // wp3.C80151b.d
        /* renamed from: a */
        public void mo253290a() {
            d.a.m253292a(this);
        }

        @Override // wp3.C80151b.d
        /* renamed from: b */
        public final void mo253291b(GoogleMap googleMap) {
            if (googleMap != null) {
                googleMap.moveCamera(this.f331174a);
            }
        }
    }

    /* compiled from: CameraPositionState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcom/google/android/gms/maps/GoogleMap;", "it", "", "b", "(Lcom/google/android/gms/maps/GoogleMap;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: wp3.b$i */
    public static final class i implements d {

        /* renamed from: a */
        public final /* synthetic */ GoogleMap f331175a;

        public i(GoogleMap googleMap) {
            this.f331175a = googleMap;
        }

        @Override // wp3.C80151b.d
        /* renamed from: a */
        public void mo253290a() {
            d.a.m253292a(this);
        }

        @Override // wp3.C80151b.d
        /* renamed from: b */
        public final void mo253291b(GoogleMap googleMap) {
            if (googleMap != null) {
                throw new IllegalStateException("New GoogleMap unexpectedly set while an animation was still running");
            }
            this.f331175a.stopAnimation();
        }
    }

    /* compiled from: CameraPositionState.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"wp3/b$j", "Lcom/google/android/gms/maps/GoogleMap$CancelableCallback;", "", "onCancel", "()V", "onFinish", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.b$j */
    public static final class j implements GoogleMap.CancelableCallback {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84098n<Unit> f331176a;

        /* JADX WARN: Multi-variable type inference failed */
        public j(InterfaceC84098n<? super Unit> interfaceC84098n) {
            this.f331176a = interfaceC84098n;
        }

        @Override // com.google.android.gms.maps.GoogleMap.CancelableCallback
        public void onCancel() {
            InterfaceC84098n<Unit> interfaceC84098n = this.f331176a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(new CancellationException("Animation cancelled"))));
        }

        @Override // com.google.android.gms.maps.GoogleMap.CancelableCallback
        public void onFinish() {
            InterfaceC84098n<Unit> interfaceC84098n = this.f331176a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(Unit.f159932a));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C80151b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: A */
    public final void m253267A(@NotNull CameraPosition value) {
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.lock) {
            try {
                GoogleMap googleMapM253272l = m253272l();
                if (googleMapM253272l == null) {
                    m253268B(value);
                } else {
                    googleMapM253272l.moveCamera(CameraUpdateFactory.newCameraPosition(value));
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: B */
    public final void m253268B(@NotNull CameraPosition cameraPosition) {
        Intrinsics.checkNotNullParameter(cameraPosition, "<set-?>");
        this.rawPosition.setValue(cameraPosition);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m253269i(@org.jetbrains.annotations.NotNull com.google.android.gms.maps.CameraUpdate r7, int r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wp3.C80151b.m253269i(com.google.android.gms.maps.CameraUpdate, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: j */
    public final void m253270j(d callback) {
        d dVarM253274n = m253274n();
        if (dVarM253274n != null) {
            dVarM253274n.mo253290a();
        }
        m253286z(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: k */
    public final EnumC80147a m253271k() {
        return (EnumC80147a) this.cameraMoveStartedReason.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public final GoogleMap m253272l() {
        return (GoogleMap) this.map.getValue();
    }

    /* renamed from: m */
    public final Object m253273m() {
        return this.movementOwner.getValue();
    }

    /* renamed from: n */
    public final d m253274n() {
        return (d) this.onMapChanged.getValue();
    }

    @NotNull
    /* renamed from: o */
    public final CameraPosition m253275o() {
        return m253277q();
    }

    /* renamed from: p */
    public final Projection m253276p() {
        GoogleMap googleMapM253272l = m253272l();
        if (googleMapM253272l != null) {
            return googleMapM253272l.getProjection();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: q */
    public final CameraPosition m253277q() {
        return (CameraPosition) this.rawPosition.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public final boolean m253278r() {
        return ((Boolean) this.isMoving.getValue()).booleanValue();
    }

    /* renamed from: s */
    public final void m253279s(@NotNull CameraUpdate update) {
        Intrinsics.checkNotNullParameter(update, "update");
        synchronized (this.lock) {
            try {
                GoogleMap googleMapM253272l = m253272l();
                m253284x(null);
                if (googleMapM253272l == null) {
                    m253270j(new h(update));
                } else {
                    googleMapM253272l.moveCamera(update);
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: t */
    public final void m253280t(GoogleMap map, CameraUpdate update, int durationMs, InterfaceC84098n<? super Unit> continuation) {
        j jVar = new j(continuation);
        if (durationMs == Integer.MAX_VALUE) {
            map.animateCamera(update, jVar);
        } else {
            map.animateCamera(update, durationMs, jVar);
        }
        m253270j(new i(map));
    }

    /* renamed from: u */
    public final void m253281u(@NotNull EnumC80147a enumC80147a) {
        Intrinsics.checkNotNullParameter(enumC80147a, "<set-?>");
        this.cameraMoveStartedReason.setValue(enumC80147a);
    }

    /* renamed from: v */
    public final void m253282v(GoogleMap googleMap) {
        this.map.setValue(googleMap);
    }

    /* renamed from: w */
    public final void m253283w(GoogleMap map) {
        synchronized (this.lock) {
            try {
                if (m253272l() == null && map == null) {
                    return;
                }
                if (m253272l() != null && map != null) {
                    throw new IllegalStateException("CameraPositionState may only be associated with one GoogleMap at a time");
                }
                m253282v(map);
                if (map == null) {
                    m253285y(false);
                } else {
                    map.moveCamera(CameraUpdateFactory.newCameraPosition(m253275o()));
                }
                d dVarM253274n = m253274n();
                if (dVarM253274n != null) {
                    m253286z(null);
                    dVarM253274n.mo253291b(map);
                    Unit unit = Unit.f159932a;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: x */
    public final void m253284x(Object obj) {
        this.movementOwner.setValue(obj);
    }

    /* renamed from: y */
    public final void m253285y(boolean z14) {
        this.isMoving.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: z */
    public final void m253286z(d dVar) {
        this.onMapChanged.setValue(dVar);
    }

    public C80151b(@NotNull CameraPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.isMoving = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.cameraMoveStartedReason = C53513x2.m167685f(EnumC80147a.f331089g, null, 2, null);
        this.rawPosition = C53513x2.m167685f(position, null, 2, null);
        this.lock = Unit.f159932a;
        this.map = C53513x2.m167685f(null, null, 2, null);
        this.onMapChanged = C53513x2.m167685f(null, null, 2, null);
        this.movementOwner = C53513x2.m167685f(null, null, 2, null);
    }

    public /* synthetic */ C80151b(CameraPosition cameraPosition, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new CameraPosition(new LatLng(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE), 0.0f, 0.0f, 0.0f) : cameraPosition);
    }

    /* compiled from: CameraPositionState.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bâ\u0080\u0001\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lwp3/b$d;", "", "Lcom/google/android/gms/maps/GoogleMap;", "newMap", "", "b", "(Lcom/google/android/gms/maps/GoogleMap;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.b$d */
    public interface d {
        /* renamed from: a */
        void mo253290a();

        /* renamed from: b */
        void mo253291b(GoogleMap newMap);

        /* compiled from: CameraPositionState.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: wp3.b$d$a */
        public static final class a {
            /* renamed from: a */
            public static void m253292a(@NotNull d dVar) {
            }
        }
    }
}

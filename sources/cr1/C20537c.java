package cr1;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesApi;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRepository;
import du3.C23268a;
import kotlin.C90423g0;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tz2.InterfaceC74571c;
import xv3.InterfaceC84103o0;

/* compiled from: MapCardUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lkotlin/Lazy;", "Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePlacesRepository;", "b", "(Landroidx/compose/runtime/a;I)Lkotlin/Lazy;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cr1.c */
/* loaded from: classes18.dex */
public final class C20537c {

    /* compiled from: MapCardUtils.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.mapcard.utils.MapCardUtilsKt$googlePlacesRepository$1$1", m123675f = "MapCardUtils.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cr1.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f70598d;

        /* renamed from: e */
        public final /* synthetic */ Context f70599e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74571c f70600f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, InterfaceC74571c interfaceC74571c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f70599e = context;
            this.f70600f = interfaceC74571c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f70599e, this.f70600f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f70598d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            GooglePlacesApi.INSTANCE.provideDeps(this.f70599e, this.f70600f.getGooglePlacesApiKey());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Lazy<GooglePlacesRepository> m59943b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1630904376);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1630904376, i14, -1, "com.eg.shareduicomponents.common.map.mapcard.utils.googlePlacesRepository (MapCardUtils.kt:15)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        InterfaceC74571c interfaceC74571c = (InterfaceC74571c) interfaceC3048a.mo12231e(C66903q.m209710I());
        Unit unit = Unit.f159932a;
        interfaceC3048a.mo12271u(-41313026);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(interfaceC74571c);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(context, interfaceC74571c, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
        interfaceC3048a.mo12271u(-41309569);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: cr1.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C20537c.m59944c();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        Lazy<GooglePlacesRepository> lazyM122956b = LazyKt__LazyJVMKt.m122956b((Function0) objMo12199O2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return lazyM122956b;
    }

    /* renamed from: c */
    public static final GooglePlacesRepository m59944c() {
        return new GooglePlacesRepository(new GooglePlacesRemoteDataSource(GooglePlacesApi.INSTANCE.getClient()));
    }
}

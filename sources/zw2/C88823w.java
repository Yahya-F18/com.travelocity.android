package zw2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import bd0.TripsOpenMapFloatingActionButton;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import defpackage.T;
import du3.C23268a;
import iz2.InterfaceC35841c;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.vr0;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import qr1.C62963h;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsFloatingButton;
import tv2.AbstractC74249l0;
import tv2.C74231c0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import up1.C76129a;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xv3.InterfaceC84103o0;
import zc0.SharedUIAndroid_TripMapQuery;
import zw2.C88780d;

/* compiled from: TripsFloatingMapButtonView.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a7\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u009f\u0001\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u001aH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001aq\u0010!\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b!\u0010\"\u001a%\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020#2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b$\u0010%\u001a9\u0010'\u001a\u00020&2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0010H\u0002¢\u0006\u0004\b'\u0010(\u001a5\u0010/\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-H\u0001¢\u0006\u0004\b/\u00100\u001aI\u00106\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\b012\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\b01H\u0001¢\u0006\u0004\b6\u00107\u001a?\u00108\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b8\u00109\"\u001c\u0010*\u001a\u0004\u0018\u00010)*\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;\"\u0018\u0010>\u001a\u000202*\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=\"\u001a\u0010B\u001a\u0004\u0018\u00010\r*\u00020?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006D²\u0006\u0016\u0010C\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00108\n@\nX\u008a\u008e\u0002²\u0006\u0016\u0010C\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lzc0/b$b;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Liz2/c;", "forceRefresh", "", "o", "(Ln0/d3;Landroidx/compose/ui/Modifier;Liz2/c;Landroidx/compose/runtime/a;II)V", "Lmd0/u40;", "context", "", "tripId", "tripItemId", "", C20314k.a.f69535g, "launchedEffectKey", "viewModelKey", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "Lkotlin/Function0;", "onComplete", "onStart", "onError", "s", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "filterTags", "A", "(Landroidx/compose/ui/Modifier;Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Landroidx/compose/runtime/a;II)V", "La03/n;", "L", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;I)La03/n;", "Lzc0/b;", "K", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lzc0/b;", "Lbd0/a0;", "floatingMapButton", "Ltz2/v;", "tracking", "Lzw2/d;", "viewModel", "q", "(Landroidx/compose/ui/Modifier;Lbd0/a0;Ltz2/v;Lzw2/d;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "Lke/l;", "trackAnalytics", "Lzw2/x;", "showFullScreenMapDialog", "l", "(Landroidx/compose/ui/Modifier;Lbd0/a0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "F", "(Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;)V", "I", "(Lzc0/b$b;)Lbd0/a0;", "H", "(Lbd0/a0;)Lke/l;", "clientSideAnalytics", "Lt50/y;", "J", "(Lt50/y;)Ljava/lang/String;", "iconToken", "currentTags", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zw2.w */
/* loaded from: classes2.dex */
public final class C88823w {

    /* compiled from: TripsFloatingMapButtonView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zw2.w$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<ClientSideAnalytics, Unit> {
        public a(Object obj) {
            super(1, obj, C88780d.class, "track", "track(Lcom/bex/graphqlmodels/egds/fragment/ClientSideAnalytics;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ClientSideAnalytics clientSideAnalytics) {
            m279148r(clientSideAnalytics);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m279148r(ClientSideAnalytics p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C88780d) this.receiver).m279014s3(p04);
        }
    }

    /* compiled from: TripsFloatingMapButtonView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zw2.w$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<TripsFullScreenMapData, Unit> {
        public b(Object obj) {
            super(1, obj, C88780d.class, "onShowDialog", "onShowDialog(Lcom/eg/shareduicomponents/trips/tripsMap/TripsFullScreenMapData;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TripsFullScreenMapData tripsFullScreenMapData) {
            m279149r(tripsFullScreenMapData);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m279149r(TripsFullScreenMapData p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C88780d) this.receiver).m279013r3(p04);
        }
    }

    /* compiled from: TripsFloatingMapButtonView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripsMap.TripsFloatingMapButtonViewKt$TripsFloatingMapButtonData$5$1", m123675f = "TripsFloatingMapButtonView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zw2.w$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f367345d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripMapQuery.Data> f367346e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripMapQuery f367347f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f367348g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f367349h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC0087n<SharedUIAndroid_TripMapQuery.Data> interfaceC0087n, SharedUIAndroid_TripMapQuery sharedUIAndroid_TripMapQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f367346e = interfaceC0087n;
            this.f367347f = sharedUIAndroid_TripMapQuery;
            this.f367348g = enumC81214a;
            this.f367349h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f367346e, this.f367347f, this.f367348g, this.f367349h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f367345d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f367346e.mo241L2(this.f367347f, this.f367348g, this.f367349h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFloatingMapButtonView.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"zw2/w$d", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zw2.w$d */
    public static final class d implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripMapQuery.Data> f367350a;

        /* renamed from: b */
        public final /* synthetic */ SharedUIAndroid_TripMapQuery f367351b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f367352c;

        /* renamed from: d */
        public final /* synthetic */ EnumC76865f f367353d;

        public d(InterfaceC0087n<SharedUIAndroid_TripMapQuery.Data> interfaceC0087n, SharedUIAndroid_TripMapQuery sharedUIAndroid_TripMapQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f367350a = interfaceC0087n;
            this.f367351b = sharedUIAndroid_TripMapQuery;
            this.f367352c = enumC81214a;
            this.f367353d = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f367350a.mo241L2(this.f367351b, this.f367352c, fetchStrategy, true);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f367350a.mo241L2(this.f367351b, this.f367352c, this.f367353d, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0116  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279110A(androidx.compose.p019ui.Modifier r24, md0.ContextInput r25, @org.jetbrains.annotations.NotNull final java.lang.String r26, java.lang.String r27, java.util.List<java.lang.String> r28, java.lang.String r29, wz2.EnumC81214a r30, uz2.EnumC76865f r31, vz2.AbstractC78634e r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zw2.C88823w.m279110A(androidx.compose.ui.Modifier, md0.u40, java.lang.String, java.lang.String, java.util.List, java.lang.String, wz2.a, uz2.f, vz2.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final List<String> m279111B(InterfaceC53449i1<List<String>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: C */
    public static final void m279112C(InterfaceC53449i1<List<String>> interfaceC53449i1, List<String> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: D */
    public static final Unit m279113D(InterfaceC53449i1 interfaceC53449i1, AbstractC74249l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C74231c0.Payload payload = ((C74231c0) it).getPayload();
        m279112C(interfaceC53449i1, payload != null ? payload.m233949a() : null);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m279114E(Modifier modifier, ContextInput contextInput, String str, String str2, List list, String str3, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279110A(modifier, contextInput, str, str2, list, str3, enumC81214a, enumC76865f, abstractC78634e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m279115F(@NotNull String tripId, String str, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_TripMapQuery(C66892f0.m209689n().contextInput(), tripId, AbstractC46506w0.INSTANCE.m146519c(str), null, 8, null), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: G */
    public static /* synthetic */ void m279116G(String str, String str2, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        if ((i14 & 4) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        if ((i14 & 8) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        if ((i14 & 16) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m279115F(str, str2, enumC81214a, enumC76865f, abstractC78634e);
    }

    /* renamed from: H */
    public static final ClientSideAnalytics m279117H(TripsOpenMapFloatingActionButton tripsOpenMapFloatingActionButton) {
        return tripsOpenMapFloatingActionButton.getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: I */
    public static final TripsOpenMapFloatingActionButton m279118I(SharedUIAndroid_TripMapQuery.Data data) {
        SharedUIAndroid_TripMapQuery.TripMap tripMap;
        if (data == null || (tripMap = data.getTripMap()) == null) {
            return null;
        }
        return tripMap.getTripMapFloatingButtonResponse().getFloatingMapButton().getTripsOpenMapFloatingActionButton();
    }

    /* renamed from: J */
    public static final String m279119J(TripsFloatingButton tripsFloatingButton) {
        TripsFloatingButton.Icon icon = tripsFloatingButton.getIcon();
        if (icon != null) {
            return icon.getIcon().getToken();
        }
        return null;
    }

    /* renamed from: K */
    public static final SharedUIAndroid_TripMapQuery m279120K(ContextInput contextInput, String str, String str2, List<String> list) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new SharedUIAndroid_TripMapQuery(contextInput, str, companion.m146519c(str2), companion.m146519c(list));
    }

    /* renamed from: L */
    public static final InterfaceC0087n<SharedUIAndroid_TripMapQuery.Data> m279121L(String str, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(185768152);
        if (C3049b.m12463J()) {
            C3049b.m12472S(185768152, i14, -1, "com.eg.shareduicomponents.trips.tripsMap.getSharedUIViewModel (TripsFloatingMapButtonView.kt:160)");
        }
        InterfaceC0087n<SharedUIAndroid_TripMapQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e, false, false, str, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }

    /* renamed from: l */
    public static final void m279133l(Modifier modifier, @NotNull final TripsOpenMapFloatingActionButton floatingMapButton, @NotNull final Function1<? super ClientSideAnalytics, Unit> trackAnalytics, @NotNull final Function1<? super TripsFullScreenMapData, Unit> showFullScreenMapDialog, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(floatingMapButton, "floatingMapButton");
        Intrinsics.checkNotNullParameter(trackAnalytics, "trackAnalytics");
        Intrinsics.checkNotNullParameter(showFullScreenMapDialog, "showFullScreenMapDialog");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(235272530);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(floatingMapButton) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(trackAnalytics) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(showFullScreenMapDialog) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(235272530, i18, -1, "com.eg.shareduicomponents.trips.tripsMap.FloatingMapButton (TripsFloatingMapButtonView.kt:199)");
            }
            TripsFloatingButton tripsFloatingButton = floatingMapButton.getButton().getTripsFloatingButton();
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "floating-button-tag");
            AbstractC82441k.b bVar = AbstractC82441k.b.f340271b;
            String primary = tripsFloatingButton.getPrimary();
            boolean z14 = !tripsFloatingButton.getDisabled();
            String strM279119J = m279119J(tripsFloatingButton);
            interfaceC3048aMo12172C.mo12271u(-1284099370);
            Integer numValueOf = strM279119J == null ? null : Integer.valueOf(C62963h.m195970k(strM279119J, "icon__", C18515R.drawable.icon__map, interfaceC3048aMo12172C, 48, 0));
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(bVar, numValueOf != null ? new AbstractC82436f.Leading(numValueOf.intValue(), null, 2, null) : AbstractC82436f.d.f340245d, primary, false, z14, false, null, 104, null);
            interfaceC3048aMo12172C.mo12271u(315644263);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(floatingMapButton) | ((i18 & 896) == 256) | ((i18 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: zw2.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88823w.m279134m(floatingMapButton, showFullScreenMapDialog, trackAnalytics);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zw2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88823w.m279135n(modifier3, floatingMapButton, trackAnalytics, showFullScreenMapDialog, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m279134m(TripsOpenMapFloatingActionButton tripsOpenMapFloatingActionButton, Function1 function1, Function1 function12) {
        ClientSideAnalytics clientSideAnalyticsM279117H = m279117H(tripsOpenMapFloatingActionButton);
        function12.invoke(new ClientSideAnalytics(clientSideAnalyticsM279117H.getLinkName(), clientSideAnalyticsM279117H.getReferrerId(), vr0.f205000g));
        function1.invoke(TripsFullScreenMapData.INSTANCE.m279154a(tripsOpenMapFloatingActionButton));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m279135n(Modifier modifier, TripsOpenMapFloatingActionButton tripsOpenMapFloatingActionButton, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279133l(modifier, tripsOpenMapFloatingActionButton, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @Deprecated
    /* renamed from: o */
    public static final void m279136o(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripMapQuery.Data>> state, Modifier modifier, InterfaceC35841c interfaceC35841c, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        final Modifier modifier2;
        InterfaceC35841c interfaceC35841c2;
        final InterfaceC35841c interfaceC35841c3;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1811944187);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC35841c3 = interfaceC35841c;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                Modifier modifier3 = i18 != 0 ? Modifier.INSTANCE : modifier;
                if ((i15 & 4) != 0) {
                    Modifier modifier4 = modifier3;
                    i17 = i16 & (-897);
                    modifier2 = modifier4;
                    interfaceC35841c2 = C76129a.f308672a;
                } else {
                    Modifier modifier5 = modifier3;
                    i17 = i16;
                    modifier2 = modifier5;
                    interfaceC35841c2 = interfaceC35841c;
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 4) != 0) {
                    i16 &= -897;
                }
                interfaceC35841c2 = interfaceC35841c;
                i17 = i16;
                modifier2 = modifier;
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(1811944187, i17, -1, "com.eg.shareduicomponents.trips.tripsMap.FloatingMapButtonView (TripsFloatingMapButtonView.kt:58)");
            }
            TripsOpenMapFloatingActionButton tripsOpenMapFloatingActionButtonM279118I = m279118I((SharedUIAndroid_TripMapQuery.Data) T.m185056a(state, interfaceC3048aMo12172C, i17 & 14));
            if (tripsOpenMapFloatingActionButtonM279118I != null) {
                m279138q(modifier2, tripsOpenMapFloatingActionButtonM279118I, null, null, interfaceC3048aMo12172C, (i17 >> 3) & 14, 12);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC35841c3 = interfaceC35841c2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zw2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88823w.m279137p(state, modifier2, interfaceC35841c3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m279137p(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279136o(interfaceC53426d3, modifier, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m279138q(Modifier modifier, @NotNull final TripsOpenMapFloatingActionButton floatingMapButton, InterfaceC74590v interfaceC74590v, C88780d c88780d, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC74590v interfaceC74590v2;
        C88780d c88780d2;
        Modifier modifier3;
        InterfaceC74590v tracking;
        C88780d c88780d3;
        InterfaceC74590v interfaceC74590v3;
        final Modifier modifier4;
        final InterfaceC74590v interfaceC74590v4;
        final C88780d c88780d4;
        Intrinsics.checkNotNullParameter(floatingMapButton, "floatingMapButton");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1636829423);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(floatingMapButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            if ((i15 & 4) == 0) {
                interfaceC74590v2 = interfaceC74590v;
                int i18 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) ? 256 : 128;
                i16 |= i18;
            } else {
                interfaceC74590v2 = interfaceC74590v;
            }
            i16 |= i18;
        } else {
            interfaceC74590v2 = interfaceC74590v;
        }
        if ((i14 & 3072) == 0) {
            if ((i15 & 8) == 0) {
                c88780d2 = c88780d;
                int i19 = interfaceC3048aMo12172C.mo12203Q(c88780d2) ? 2048 : 1024;
                i16 |= i19;
            } else {
                c88780d2 = c88780d;
            }
            i16 |= i19;
        } else {
            c88780d2 = c88780d;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
            interfaceC74590v4 = interfaceC74590v2;
            c88780d4 = c88780d2;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i15 & 4) != 0) {
                    tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                    i16 &= -897;
                } else {
                    tracking = interfaceC74590v2;
                }
                if ((i15 & 8) != 0) {
                    C88780d.Companion.C90390a c90390a = new C88780d.Companion.C90390a(tracking);
                    interfaceC3048aMo12172C.mo12197N(1729797275);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C88780d.class), interfaceC4101i1M258235a, null, c90390a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12221Z();
                    i16 &= -7169;
                    interfaceC74590v3 = tracking;
                    c88780d3 = (C88780d) abstractC4086d1M258242e;
                } else {
                    c88780d3 = c88780d2;
                    interfaceC74590v3 = tracking;
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 4) != 0) {
                    i16 &= -897;
                }
                if ((i15 & 8) != 0) {
                    i16 &= -7169;
                }
                modifier3 = modifier2;
                c88780d3 = c88780d2;
                interfaceC74590v3 = interfaceC74590v2;
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(1636829423, i16, -1, "com.eg.shareduicomponents.trips.tripsMap.SuccessFloatingMapButton (TripsFloatingMapButtonView.kt:182)");
            }
            c88780d3.m279015t3(TripsFullScreenMapData.INSTANCE.m279154a(floatingMapButton));
            C88791g1.m279032e(c88780d3, null, interfaceC3048aMo12172C, (i16 >> 9) & 14, 2);
            interfaceC3048aMo12172C.mo12271u(1400094613);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c88780d3);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c88780d3);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Function1 function1 = (Function1) ((KFunction) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(1400096284);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c88780d3);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(c88780d3);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier3;
            m279133l(modifier5, floatingMapButton, function1, (Function1) ((KFunction) objMo12199O2), interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier5;
            interfaceC74590v4 = interfaceC74590v3;
            c88780d4 = c88780d3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zw2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88823w.m279139r(modifier4, floatingMapButton, interfaceC74590v4, c88780d4, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m279139r(Modifier modifier, TripsOpenMapFloatingActionButton tripsOpenMapFloatingActionButton, InterfaceC74590v interfaceC74590v, C88780d c88780d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279138q(modifier, tripsOpenMapFloatingActionButton, interfaceC74590v, c88780d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011a  */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.runtime.a] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279140s(md0.ContextInput r30, @org.jetbrains.annotations.NotNull final java.lang.String r31, java.lang.String r32, java.util.List<java.lang.String> r33, @org.jetbrains.annotations.NotNull final java.lang.String r34, java.lang.String r35, wz2.EnumC81214a r36, uz2.EnumC76865f r37, vz2.AbstractC78634e r38, kotlin.jvm.functions.Function0<kotlin.Unit> r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, kotlin.jvm.functions.Function0<kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zw2.C88823w.m279140s(md0.u40, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, wz2.a, uz2.f, vz2.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: t */
    public static final void m279141t(InterfaceC53449i1<List<String>> interfaceC53449i1, List<String> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: u */
    public static final Unit m279142u(InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripMapQuery sharedUIAndroid_TripMapQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC53449i1 interfaceC53449i1, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal instanceof C74231c0) {
            C74231c0.Payload payload = ((C74231c0) signal).getPayload();
            m279141t(interfaceC53449i1, payload != null ? payload.m233949a() : null);
        } else {
            interfaceC0087n.mo241L2(sharedUIAndroid_TripMapQuery, enumC81214a, enumC76865f, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m279143v(ContextInput contextInput, String str, String str2, List list, String str3, String str4, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m279140s(contextInput, str, str2, list, str3, str4, enumC81214a, enumC76865f, abstractC78634e, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m279144w() {
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m279145x() {
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m279146y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final List<String> m279147z(InterfaceC53449i1<List<String>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }
}

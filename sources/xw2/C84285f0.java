package xw2;

import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import mc0.SharedUIAndroid_RequestToJoinTripViewQuery;
import md0.ContextInput;
import md0.ShareDestinationContextInput;
import md0.sk3;
import md0.xx1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import oc0.TripsUIRequestToJoinTripResponse;
import org.jetbrains.annotations.NotNull;
import qr1.C62965j;
import qr1.C62969n;
import rz2.C66892f0;
import sq2.C69565c;
import sq2.SocialShareActionArgument;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vv2.C78447g;
import vv2.InterfaceC78449i;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsUIRequestToJoinTripView.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001aE\u0010\n\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a)\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u008d\u0001\u0010\"\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u001f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\"\u0010#\u001a!\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010(\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010*\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b*\u0010)\u001a\u0017\u0010+\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b+\u0010)¨\u0006,"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lmc0/a$b;", "state", "", "tripId", "Lkotlin/Function1;", "", "", "onError", "z", "(Ln0/d3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "screen", "Lmd0/u40;", "context", "Lmc0/a;", "B", "(Ljava/lang/String;Ljava/lang/String;Lmd0/u40;)Lmc0/a;", "viewModelKey", "Lvz2/e;", "batching", "La03/n;", "C", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "m", "(Ljava/lang/String;Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)V", "launchedEffectKey", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lkotlin/Function0;", "onComplete", "onStart", "k", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Loc0/a;", ReqResponseLog.KEY_RESPONSE, "t", "(Loc0/a;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "x", "(Loc0/a;Landroidx/compose/runtime/a;I)V", "p", "r", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xw2.f0 */
/* loaded from: classes2.dex */
public final class C84285f0 {

    /* compiled from: TripsUIRequestToJoinTripView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripRequests.TripsUIRequestToJoinTripViewKt$RequestToJoinTripData$1$1", m123675f = "TripsUIRequestToJoinTripView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xw2.f0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f347297d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_RequestToJoinTripViewQuery.Data> f347298e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_RequestToJoinTripViewQuery f347299f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f347300g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f347301h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SharedUIAndroid_RequestToJoinTripViewQuery.Data> interfaceC0087n, SharedUIAndroid_RequestToJoinTripViewQuery sharedUIAndroid_RequestToJoinTripViewQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f347298e = interfaceC0087n;
            this.f347299f = sharedUIAndroid_RequestToJoinTripViewQuery;
            this.f347300g = enumC81214a;
            this.f347301h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f347298e, this.f347299f, this.f347300g, this.f347301h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f347297d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f347298e.mo241L2(this.f347299f, this.f347300g, this.f347301h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m265227A(InterfaceC53426d3 interfaceC53426d3, String str, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m265255z(interfaceC53426d3, str, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final SharedUIAndroid_RequestToJoinTripViewQuery m265228B(String str, String str2, ContextInput contextInput) {
        return new SharedUIAndroid_RequestToJoinTripViewQuery(str, AbstractC46506w0.INSTANCE.m146519c(str2), contextInput);
    }

    /* renamed from: C */
    public static final InterfaceC0087n<SharedUIAndroid_RequestToJoinTripViewQuery.Data> m265229C(String str, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1398884224);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1398884224, i14, -1, "com.eg.shareduicomponents.trips.tripRequests.getSharedUIViewModel (TripsUIRequestToJoinTripView.kt:86)");
        }
        InterfaceC0087n<SharedUIAndroid_RequestToJoinTripViewQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, str, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265240k(md0.ContextInput r28, @org.jetbrains.annotations.NotNull final java.lang.String r29, final java.lang.String r30, java.lang.String r31, java.lang.String r32, wz2.EnumC81214a r33, uz2.EnumC76865f r34, vz2.AbstractC78634e r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xw2.C84285f0.m265240k(md0.u40, java.lang.String, java.lang.String, java.lang.String, java.lang.String, wz2.a, uz2.f, vz2.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m265241l(ContextInput contextInput, String str, String str2, String str3, String str4, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, Function0 function0, Function0 function02, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m265240k(contextInput, str, str2, str3, str4, enumC81214a, enumC76865f, abstractC78634e, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0123  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265242m(@org.jetbrains.annotations.NotNull final java.lang.String r13, @org.jetbrains.annotations.NotNull final java.lang.String r14, vz2.AbstractC78634e r15, androidx.compose.runtime.InterfaceC3048a r16, final int r17, final int r18) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xw2.C84285f0.m265242m(java.lang.String, java.lang.String, vz2.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final InterfaceC78449i m265243n(SharedUIAndroid_RequestToJoinTripViewQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return InterfaceC78449i.c.f321365a;
    }

    /* renamed from: o */
    public static final Unit m265244o(String str, String str2, AbstractC78634e abstractC78634e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m265242m(str, str2, abstractC78634e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m265245p(final TripsUIRequestToJoinTripResponse tripsUIRequestToJoinTripResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1411903810);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIRequestToJoinTripResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1411903810, i15, -1, "com.eg.shareduicomponents.trips.tripRequests.TripsUIRequestToJoinTripIllustration (TripsUIRequestToJoinTripView.kt:203)");
            }
            C62969n.m195982d(C3080h.m12843a(C3519q2.m15206a(Modifier.INSTANCE, "TripsUIRequestToJoinTripIllustration"), C2329e.m8723g()), C62969n.m195986h(tripsUIRequestToJoinTripResponse.getIllustration().getIllustration()), C18518c.f60317a.m48199L4(interfaceC3048aMo12172C, C18518c.f60318b), null, null, interfaceC3048aMo12172C, C62965j.f251167c << 3, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xw2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84285f0.m265246q(tripsUIRequestToJoinTripResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m265246q(TripsUIRequestToJoinTripResponse tripsUIRequestToJoinTripResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265245p(tripsUIRequestToJoinTripResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m265247r(final TripsUIRequestToJoinTripResponse tripsUIRequestToJoinTripResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1864472586);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIRequestToJoinTripResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1864472586, i15, -1, "com.eg.shareduicomponents.trips.tripRequests.TripsUIRequestToJoinTripPrimary (TripsUIRequestToJoinTripView.kt:215)");
            }
            C18465v0.m46468a(tripsUIRequestToJoinTripResponse.getPrimary(), new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "TripsUIRequestToJoinTripPrimary"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f.f208130f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xw2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84285f0.m265248s(tripsUIRequestToJoinTripResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m265248s(TripsUIRequestToJoinTripResponse tripsUIRequestToJoinTripResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265247r(tripsUIRequestToJoinTripResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m265249t(final TripsUIRequestToJoinTripResponse tripsUIRequestToJoinTripResponse, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1853801430);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIRequestToJoinTripResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1853801430, i15, -1, "com.eg.shareduicomponents.trips.tripRequests.TripsUIRequestToJoinTripResponse (TripsUIRequestToJoinTripView.kt:157)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "TripsUIRequestToJoinTripView");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            int i17 = i15 & 14;
            m265245p(tripsUIRequestToJoinTripResponse, interfaceC3048aMo12172C, i17);
            C2049t1.m7612a(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            m265247r(tripsUIRequestToJoinTripResponse, interfaceC3048aMo12172C, i17);
            C2049t1.m7612a(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            m265253x(tripsUIRequestToJoinTripResponse, interfaceC3048aMo12172C, i17);
            C2049t1.m7612a(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            sk3 sk3Var = sk3.f200871n;
            AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion3.m146518b("app.Trip.Overview");
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "SOCIAL_SHARE_BANNER");
            SocialShareActionArgument socialShareActionArgument = new SocialShareActionArgument(new ShareDestinationContextInput(null, null, null, null, null, companion3.m146518b(str), 31, null), xx1.f206411o, sk3Var, null, "app.Trip.Overview", null, null, 104, null);
            interfaceC3048aMo12172C.mo12271u(1252262462);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function0() { // from class: xw2.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C84285f0.m265250u();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1252263742);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xw2.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C84285f0.m265251v();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C69565c.m217260b(sk3Var, presentM146518b, null, null, null, null, null, null, false, null, null, null, modifierM15206a2, socialShareActionArgument, null, false, function0, (Function0) objMo12199O2, interfaceC3048a2, 6, (SocialShareActionArgument.f278860h << 9) | 14377344, 4092);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xw2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84285f0.m265252w(tripsUIRequestToJoinTripResponse, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m265250u() {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m265251v() {
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m265252w(TripsUIRequestToJoinTripResponse tripsUIRequestToJoinTripResponse, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265249t(tripsUIRequestToJoinTripResponse, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m265253x(final TripsUIRequestToJoinTripResponse tripsUIRequestToJoinTripResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1322930586);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIRequestToJoinTripResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1322930586, i15, -1, "com.eg.shareduicomponents.trips.tripRequests.TripsUIRequestToJoinTripSecondaries (TripsUIRequestToJoinTripView.kt:193)");
            }
            C18465v0.m46468a(CollectionsKt.m123302E0(tripsUIRequestToJoinTripResponse.m178560d(), " ", null, null, 0, null, null, 62, null), new AbstractC52073a.d(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "TripsUIRequestToJoinTripSecondaries"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xw2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84285f0.m265254y(tripsUIRequestToJoinTripResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m265254y(TripsUIRequestToJoinTripResponse tripsUIRequestToJoinTripResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265253x(tripsUIRequestToJoinTripResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m265255z(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_RequestToJoinTripViewQuery.Data>> state, String str, Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-59602333);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            TripsUIRequestToJoinTripResponse tripsUIRequestToJoinTripResponse = null;
            if (i17 != 0) {
                str = null;
            }
            if (i18 != 0) {
                function3 = C84282e.f347280a.m265225a();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-59602333, i16, -1, "com.eg.shareduicomponents.trips.tripRequests.TripsUIRequestToJoinTripView (TripsUIRequestToJoinTripView.kt:49)");
            }
            C78447g.m246320g(state, "SharedUIAndroid_RequestToJoinTripViewQuery", null, interfaceC3048aMo12172C, (i16 & 14) | 48, 4);
            AbstractC76863d<SharedUIAndroid_RequestToJoinTripViewQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-794636667);
                SharedUIAndroid_RequestToJoinTripViewQuery.RequestToJoinTrip requestToJoinTrip = ((SharedUIAndroid_RequestToJoinTripViewQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getRequestToJoinTrip();
                TripsUIRequestToJoinTripResponse tripsUIRequestToJoinTripResponse2 = requestToJoinTrip != null ? requestToJoinTrip.getTripsUIRequestToJoinTripResponse() : null;
                interfaceC3048aMo12172C.mo12271u(2052578898);
                if (tripsUIRequestToJoinTripResponse2 != null) {
                    m265249t(tripsUIRequestToJoinTripResponse2, str, interfaceC3048aMo12172C, i16 & 112);
                    tripsUIRequestToJoinTripResponse = tripsUIRequestToJoinTripResponse2;
                }
                interfaceC3048aMo12172C.mo12262r();
                if (tripsUIRequestToJoinTripResponse == null) {
                    function3.invoke(new Throwable("Something went wrong"), interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 112));
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-794269441);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(2052574672);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-794234473);
                AbstractC76863d<SharedUIAndroid_RequestToJoinTripViewQuery.Data> value2 = state.getValue();
                Intrinsics.m123813h(value2, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult.Error<com.bex.graphqlmodels.trips.tripsRequestToJoin.SharedUIAndroid_RequestToJoinTripViewQuery.Data>");
                function3.invoke(((AbstractC76863d.Error) value2).getThrowable(), interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 112));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final String str2 = str;
        final Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> function32 = function3;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xw2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84285f0.m265227A(state, str2, function32, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

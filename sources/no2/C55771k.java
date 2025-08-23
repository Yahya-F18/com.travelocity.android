package no2;

import android.content.Context;
import android.location.Location;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.p063eg.shareduicomponents.searchtools.C9454R;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4Category;
import du3.C23268a;
import java.util.Iterator;
import java.util.Map;
import jk3.InterfaceC37038a;
import kotlin.AbstractC27767l2;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TypeaheadData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.IdentityInput;
import md0.zl2;
import mo2.InterfaceC52672e;
import mo2.LocationState;
import n10.EgdsSearchFormLocationField;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import rp2.C65860b;
import uo2.C76118a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yp2.C85875d;
import yp2.C85878g;

/* compiled from: ActivityLocationScreen.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a]\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001aY\u0010&\u001a\u00020\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b&\u0010'\u001a>\u0010)\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010(\u001a\u00020#2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b)\u0010*\u001a=\u0010-\u001a\u00020\u00042\u0006\u0010(\u001a\u00020#2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lmo2/n;", "locationState", "Lkotlin/Function1;", "Lmo2/e;", "", "internalAction", "Lmd0/zl2;", "pageLocation", "g", "(Lmo2/n;Lkotlin/jvm/functions/Function1;Lmd0/zl2;Landroidx/compose/runtime/a;II)V", "Lmd0/u40;", "contextInput", "", "currentLocationText", "", "isLocationPermissionsEnabled", "Lfp2/m2;", "o", "(Lmd0/u40;Lmo2/n;Ljava/lang/String;Z)Lfp2/m2;", "Lfp2/l2;", "typeaheadAction", "Lkotlin/Function0;", "userLaunchedPermissionRequestEvent", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "deviceLocationSuggestion", "Ljk3/a;", "locationPermissionState", "isSmallScreen", "q", "(Lfp2/l2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljk3/a;Z)V", "userLaunchedPermissionRequest", "Lxv3/o0;", "coroutineScope", "Lrp2/b;", "locationRequesterHelper", "Landroid/content/Context;", "context", "onUserLaunchedPermissionRequestChanged", "m", "(ZLxv3/o0;Lrp2/b;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Ljk3/a;", "localContext", "r", "(Lrp2/b;Landroid/content/Context;Lkotlin/jvm/functions/Function1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/location/Location;", "location", "p", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroid/location/Location;Z)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: no2.k */
/* loaded from: classes2.dex */
public final class C55771k {

    /* compiled from: ActivityLocationScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.activity.ui.ActivityLocationScreenKt$ActivityLocationScreen$1$1", m123675f = "ActivityLocationScreen.kt", m123676l = {GuestsPickerUtils.MAX_RAIL_SENIORS_AGE}, m123677m = "invokeSuspend")
    /* renamed from: no2.k$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f221057d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC37038a f221058e;

        /* renamed from: f */
        public final /* synthetic */ LocationState f221059f;

        /* renamed from: g */
        public final /* synthetic */ C65860b f221060g;

        /* renamed from: h */
        public final /* synthetic */ Context f221061h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC52672e, Unit> f221062i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC37038a interfaceC37038a, LocationState locationState, C65860b c65860b, Context context, Function1<? super InterfaceC52672e, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f221058e = interfaceC37038a;
            this.f221059f = locationState;
            this.f221060g = c65860b;
            this.f221061h = context;
            this.f221062i = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f221058e, this.f221059f, this.f221060g, this.f221061h, this.f221062i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f221057d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (C85875d.m269610d(this.f221058e) && this.f221059f.getDeviceLocationSuggestion() == null) {
                    C65860b c65860b = this.f221060g;
                    Context context = this.f221061h;
                    Function1<InterfaceC52672e, Unit> function1 = this.f221062i;
                    this.f221057d = 1;
                    if (C55771k.m173997s(c65860b, context, function1, false, this, 8, null) == objM68194g) {
                        return objM68194g;
                    }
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivityLocationScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.activity.ui.ActivityLocationScreenKt$getLocationPermissionState$1$1$2", m123675f = "ActivityLocationScreen.kt", m123676l = {179}, m123677m = "invokeSuspend")
    /* renamed from: no2.k$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f221063d;

        /* renamed from: e */
        public final /* synthetic */ C65860b f221064e;

        /* renamed from: f */
        public final /* synthetic */ Context f221065f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC52672e, Unit> f221066g;

        /* renamed from: h */
        public final /* synthetic */ boolean f221067h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C65860b c65860b, Context context, Function1<? super InterfaceC52672e, Unit> function1, boolean z14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f221064e = c65860b;
            this.f221065f = context;
            this.f221066g = function1;
            this.f221067h = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f221064e, this.f221065f, this.f221066g, this.f221067h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f221063d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C65860b c65860b = this.f221064e;
                Context context = this.f221065f;
                Function1<InterfaceC52672e, Unit> function1 = this.f221066g;
                boolean z14 = this.f221067h;
                this.f221063d = 1;
                if (C55771k.m173996r(c65860b, context, function1, z14, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m173985g(@org.jetbrains.annotations.NotNull mo2.LocationState r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super mo2.InterfaceC52672e, kotlin.Unit> r20, md0.zl2 r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: no2.C55771k.m173985g(mo2.n, kotlin.jvm.functions.Function1, md0.zl2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m173986h(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m173987i(LocationState locationState, Function1 function1, InterfaceC37038a interfaceC37038a, boolean z14, final InterfaceC53449i1 interfaceC53449i1, AbstractC27767l2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m173995q(it, function1, new Function0() { // from class: no2.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C55771k.m173988j(interfaceC53449i1);
            }
        }, locationState.getDeviceLocationSuggestion(), interfaceC37038a, z14);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m173988j(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m173989k(LocationState locationState, Function1 function1, zl2 zl2Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173985g(locationState, function1, zl2Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final jk3.InterfaceC37038a m173991m(boolean r14, final xv3.InterfaceC84103o0 r15, final rp2.C65860b r16, final android.content.Context r17, final kotlin.jvm.functions.Function1<? super mo2.InterfaceC52672e, kotlin.Unit> r18, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, int r21, int r22) {
        /*
            r0 = r20
            r1 = r21
            r2 = -184503457(0xfffffffff500b35f, float:-1.6314748E32)
            r0.mo12271u(r2)
            r3 = 1
            r4 = r22 & 1
            r5 = 0
            if (r4 == 0) goto L12
            r12 = r5
            goto L13
        L12:
            r12 = r14
        L13:
            boolean r14 = androidx.compose.runtime.C3049b.m12463J()
            if (r14 == 0) goto L1f
            r14 = -1
            java.lang.String r4 = "com.eg.shareduicomponents.searchtools.forms.activity.ui.getLocationPermissionState (ActivityLocationScreen.kt:172)"
            androidx.compose.runtime.C3049b.m12472S(r2, r1, r14, r4)
        L1f:
            java.util.List r14 = yp2.C85875d.m269609c()
            r2 = 578224578(0x227701c2, float:3.3475673E-18)
            r0.mo12271u(r2)
            boolean r2 = r0.mo12203Q(r15)
            r9 = r16
            boolean r4 = r0.mo12203Q(r9)
            r2 = r2 | r4
            r10 = r17
            boolean r4 = r0.mo12203Q(r10)
            r2 = r2 | r4
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r1
            r4 = r4 ^ 24576(0x6000, float:3.4438E-41)
            r6 = 16384(0x4000, float:2.2959E-41)
            r11 = r18
            if (r4 <= r6) goto L4d
            boolean r4 = r0.mo12268t(r11)
            if (r4 != 0) goto L51
        L4d:
            r4 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r4 != r6) goto L53
        L51:
            r4 = r3
            goto L54
        L53:
            r4 = r5
        L54:
            r2 = r2 | r4
            r4 = r1 & 14
            r4 = r4 ^ 6
            r6 = 4
            if (r4 <= r6) goto L62
            boolean r4 = r0.mo12274v(r12)
            if (r4 != 0) goto L66
        L62:
            r4 = r1 & 6
            if (r4 != r6) goto L68
        L66:
            r4 = r3
            goto L69
        L68:
            r4 = r5
        L69:
            r2 = r2 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r1
            r6 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 ^ r6
            r8 = 131072(0x20000, float:1.83671E-40)
            if (r4 <= r8) goto L7d
            r4 = r19
            boolean r13 = r0.mo12268t(r4)
            if (r13 != 0) goto L84
            goto L7f
        L7d:
            r4 = r19
        L7f:
            r1 = r1 & r6
            if (r1 != r8) goto L83
            goto L84
        L83:
            r3 = r5
        L84:
            r1 = r2 | r3
            java.lang.Object r2 = r0.mo12199O()
            if (r1 != 0) goto L94
            androidx.compose.runtime.a$a r1 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r1 = r1.m12453a()
            if (r2 != r1) goto L9f
        L94:
            no2.h r6 = new no2.h
            r7 = r15
            r8 = r4
            r6.<init>()
            r0.mo12187I(r6)
            r2 = r6
        L9f:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r0.mo12262r()
            jk3.a r14 = jk3.C37039b.m110655a(r14, r2, r0, r5, r5)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto Lb1
            androidx.compose.runtime.C3049b.m12471R()
        Lb1:
            r0.mo12262r()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: no2.C55771k.m173991m(boolean, xv3.o0, rp2.b, android.content.Context, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):jk3.a");
    }

    /* renamed from: n */
    public static final Unit m173992n(InterfaceC84103o0 interfaceC84103o0, Function1 function1, C65860b c65860b, Context context, Function1 function12, boolean z14, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isEmpty()) {
            Iterator it4 = it.entrySet().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                if (((Boolean) ((Map.Entry) it4.next()).getValue()).booleanValue()) {
                    C84086k.m264625d(interfaceC84103o0, null, null, new b(c65860b, context, function12, z14, null), 3, null);
                    break;
                }
            }
        }
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final TypeaheadData m173993o(ContextInput contextInput, LocationState locationState, String str, boolean z14) {
        RegionNames regionNames;
        AbstractC46506w0<String> abstractC46506w0M148364c;
        EgdsSearchFormLocationField locationField = locationState.getLocationField();
        SuggestionV4 suggestion = locationState.getSuggestion();
        IdentityInput identityInputM146515a = contextInput.m158964h().m146515a();
        String primaryDisplayName = null;
        String strM146515a = (identityInputM146515a == null || (abstractC46506w0M148364c = identityInputM146515a.m148364c()) == null) ? null : abstractC46506w0M148364c.m146515a();
        if (strM146515a == null) {
            strM146515a = "";
        }
        String duaid = identityInputM146515a != null ? identityInputM146515a.getDuaid() : null;
        if (duaid == null) {
            duaid = "";
        }
        String str2 = strM146515a;
        int siteId = contextInput.getSiteId();
        String locale = contextInput.getLocale();
        String label = locationField != null ? locationField.getLabel() : null;
        if (label == null) {
            label = "";
        }
        TypeaheadInfoFragment typeaheadInfoFragmentM269626i = locationField != null ? C85878g.m269626i(locationField) : null;
        if (suggestion != null && (regionNames = suggestion.getRegionNames()) != null) {
            primaryDisplayName = regionNames.getPrimaryDisplayName();
        }
        return new TypeaheadData(str2, duaid, siteId, locale, label, primaryDisplayName != null ? primaryDisplayName : "", null, null, null, typeaheadInfoFragmentM269626i, locationState.getSearchLocation(), locationField, false, str, (locationState.getDeviceLocationSuggestion() == null && z14) ? false : true, false, null, null, null, null, false, false, "MMM d", null, null, false, false, false, false, null, 1069519296, null);
    }

    /* renamed from: p */
    public static final void m173994p(Context context, Function1<? super InterfaceC52672e, Unit> function1, Location location, boolean z14) {
        String string = context.getString(C9454R.string.typeahead_current_location);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SuggestionV4 suggestionV4M269607a = C85875d.m269607a(string, location);
        function1.invoke(new InterfaceC52672e.g(suggestionV4M269607a));
        if (z14) {
            function1.invoke(new InterfaceC52672e.d(suggestionV4M269607a, C76118a.m238296i(context)));
        }
    }

    /* renamed from: q */
    public static final void m173995q(@NotNull AbstractC27767l2 typeaheadAction, @NotNull Function1<? super InterfaceC52672e, Unit> internalAction, @NotNull Function0<Unit> userLaunchedPermissionRequestEvent, SuggestionV4 suggestionV4, InterfaceC37038a interfaceC37038a, boolean z14) {
        Intrinsics.checkNotNullParameter(typeaheadAction, "typeaheadAction");
        Intrinsics.checkNotNullParameter(internalAction, "internalAction");
        Intrinsics.checkNotNullParameter(userLaunchedPermissionRequestEvent, "userLaunchedPermissionRequestEvent");
        if (typeaheadAction instanceof AbstractC27767l2.a) {
            internalAction.invoke(new InterfaceC52672e.d(((AbstractC27767l2.a) typeaheadAction).getSelectedSuggestions(), z14));
            return;
        }
        if (typeaheadAction instanceof AbstractC27767l2.d) {
            internalAction.invoke(InterfaceC52672e.f.f210818a);
            return;
        }
        if (!(typeaheadAction instanceof AbstractC27767l2.c)) {
            internalAction.invoke(InterfaceC52672e.f.f210818a);
            return;
        }
        if (suggestionV4 != null) {
            internalAction.invoke(new InterfaceC52672e.d(SuggestionV4.copy$default(suggestionV4, null, SuggestionV4Category.CURRENT_LOCATION.getCategory(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131069, null), z14));
            return;
        }
        userLaunchedPermissionRequestEvent.invoke();
        if (interfaceC37038a != null) {
            interfaceC37038a.mo110653a();
        }
    }

    /* renamed from: r */
    public static final Object m173996r(C65860b c65860b, final Context context, final Function1<? super InterfaceC52672e, Unit> function1, final boolean z14, Continuation<? super Unit> continuation) {
        Object objM206734d = C65860b.m206734d(c65860b, context, new Function1() { // from class: no2.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55771k.m173998t(context, function1, z14, (Location) obj);
            }
        }, null, continuation, 4, null);
        return objM206734d == C23268a.m68194g() ? objM206734d : Unit.f159932a;
    }

    /* renamed from: s */
    public static /* synthetic */ Object m173997s(C65860b c65860b, Context context, Function1 function1, boolean z14, Continuation continuation, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        return m173996r(c65860b, context, function1, z14, continuation);
    }

    /* renamed from: t */
    public static final Unit m173998t(Context context, Function1 function1, boolean z14, Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        m173994p(context, function1, location, z14);
        return Unit.f159932a;
    }
}

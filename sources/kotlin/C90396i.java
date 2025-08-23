package kotlin;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.virtualAgent.C9484R;
import du3.C23268a;
import jk3.C37045h;
import jk3.C37047j;
import jk3.InterfaceC37044g;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ox2.C58506a;
import ox2.C58507b;
import p607t1.C71330i;
import xv3.InterfaceC84103o0;

/* compiled from: SystemPermissionRequestor.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a2\u0010\u0006\u001a\u00020\u00052!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a=\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0013\u001a\u00020\u0001*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0016\u001a\u00020\u0005*\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u0015*\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b²\u0006\u000e\u0010\u001a\u001a\u00020\u00018\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "permissionGranted", "", "o", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "heading", "rationale", "isPermissionPermanentlyDenied", "Laz2/a;", "onClick", "h", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ljk3/g;", "Landroid/content/Context;", "context", "t", "(Ljk3/g;Landroid/content/Context;)Z", "Landroid/app/Activity;", "u", "(Landroid/app/Activity;)V", "s", "(Landroid/content/Context;)Landroid/app/Activity;", "showDialog", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: az2.i, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C90396i {

    /* compiled from: SystemPermissionRequestor.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.permissions.SystemPermissionRequestorKt$VerifyAudioRecordingPermission$3$1", m123675f = "SystemPermissionRequestor.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: az2.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f30703d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC37044g f30704e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC37044g interfaceC37044g, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f30704e = interfaceC37044g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f30704e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f30703d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f30704e.mo110667a();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SystemPermissionRequestor.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: az2.i$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f30705a;

        static {
            int[] iArr = new int[EnumC5792a.values().length];
            try {
                iArr[EnumC5792a.f30682d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5792a.f30683e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f30705a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m26232h(@org.jetbrains.annotations.NotNull final java.lang.String r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, boolean r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kotlin.EnumC5792a, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90396i.m26232h(java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m26233i(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        m26238n(interfaceC53449i1, false);
        function1.invoke(EnumC5792a.f30683e);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m26234j(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        m26238n(interfaceC53449i1, false);
        function1.invoke(EnumC5792a.f30682d);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m26235k() {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m26236l(String str, String str2, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m26232h(str, str2, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final boolean m26237m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: n */
    public static final void m26238n(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o */
    public static final void m26239o(@NotNull final Function1<? super Boolean, Unit> permissionGranted, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(permissionGranted, "permissionGranted");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(364306653);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(permissionGranted) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(364306653, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.permissions.VerifyAudioRecordingPermission (SystemPermissionRequestor.kt:32)");
            }
            final InterfaceC37044g interfaceC37044gM110677a = C37045h.m110677a("android.permission.RECORD_AUDIO", null, interfaceC3048aMo12172C, 6, 2);
            final String strM223057b = C71330i.m223057b(C9484R.string.system_settings_error, interfaceC3048aMo12172C, 0);
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            if (C37047j.m110685f(interfaceC37044gM110677a.getStatus())) {
                permissionGranted.invoke(Boolean.TRUE);
            } else if (C37047j.m110684e(interfaceC37044gM110677a.getStatus())) {
                interfaceC3048aMo12172C.mo12271u(-643297874);
                String strM223057b2 = C71330i.m223057b(C9484R.string.rationale_heading, interfaceC3048aMo12172C, 0);
                String strM223057b3 = C71330i.m223057b(C9484R.string.first_time_rationale, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(394898829);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC37044gM110677a) | ((i15 & 14) == 4);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: az2.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C90396i.m26240p(interfaceC37044gM110677a, permissionGranted, (EnumC5792a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m26232h(strM223057b2, strM223057b3, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 384, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (m26244t(interfaceC37044gM110677a, context)) {
                interfaceC3048aMo12172C.mo12271u(-642618447);
                String strM223057b4 = C71330i.m223057b(C9484R.string.rationale_heading, interfaceC3048aMo12172C, 0);
                String strM223057b5 = C71330i.m223057b(C9484R.string.second_time_rationale, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(394920746);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context) | ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12268t(strM223057b);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: az2.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C90396i.m26241q(context, permissionGranted, strM223057b, (EnumC5792a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m26232h(strM223057b4, strM223057b5, true, (Function1) objMo12199O2, interfaceC3048aMo12172C, 384, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-641688819);
                interfaceC3048aMo12172C.mo12271u(394943773);
                boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC37044gM110677a);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new a(interfaceC37044gM110677a, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(interfaceC37044gM110677a, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: az2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90396i.m26242r(permissionGranted, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m26240p(InterfaceC37044g interfaceC37044g, Function1 function1, EnumC5792a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i14 = b.f30705a[it.ordinal()];
        if (i14 == 1) {
            interfaceC37044g.mo110667a();
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(Boolean.FALSE);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m26241q(Context context, Function1 function1, String str, EnumC5792a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i14 = b.f30705a[it.ordinal()];
        if (i14 == 1) {
            try {
                m26245u(m26243s(context));
                function1.invoke(Boolean.FALSE);
            } catch (IllegalStateException unused) {
                Toast.makeText(context, str, 0).show();
            }
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(Boolean.FALSE);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m26242r(Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m26239o(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: s */
    public static final Activity m26243s(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        throw new IllegalStateException("no activity");
    }

    /* renamed from: t */
    public static final boolean m26244t(@NotNull InterfaceC37044g interfaceC37044g, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(interfaceC37044g, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        C58507b.Companion companion = C58507b.INSTANCE;
        C58506a c58506a = C58506a.f232682a;
        int iM182873a = companion.m182873a(context, c58506a.m182872c(), 0);
        if (!C37047j.m110684e(interfaceC37044g.getStatus()) && iM182873a == 1) {
            return true;
        }
        if (!C37047j.m110685f(interfaceC37044g.getStatus())) {
            companion.m182876d(context, c58506a.m182872c(), 1);
        }
        return false;
    }

    /* renamed from: u */
    public static final void m26245u(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        activity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", activity.getPackageName(), null)));
    }
}

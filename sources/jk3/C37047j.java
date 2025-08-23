package jk3;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.core.app.C3731a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jk3.InterfaceC37046i;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: PermissionsUtil.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0014\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\"\u001e\u0010\u001b\u001a\u00020\u0011*\u00020\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018\"\u001e\u0010\u001e\u001a\u00020\u0011*\u00020\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001f"}, m122960d2 = {"Ljk3/e;", "permissionState", "Landroidx/lifecycle/q$a;", "lifecycleEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljk3/e;Landroidx/lifecycle/q$a;Landroidx/compose/runtime/a;II)V", "", "permissions", "b", "(Ljava/util/List;Landroidx/lifecycle/q$a;Landroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "Landroid/app/Activity;", "d", "(Landroid/content/Context;)Landroid/app/Activity;", "", "permission", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Ljava/lang/String;)Z", "g", "(Landroid/app/Activity;Ljava/lang/String;)Z", "Ljk3/i;", PhoneLaunchActivity.TAG, "(Ljk3/i;)Z", "isGranted$annotations", "(Ljk3/i;)V", "isGranted", "e", "getShouldShowRationale$annotations", "shouldShowRationale", "permissions_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jk3.j */
/* loaded from: classes10.dex */
public final class C37047j {

    /* compiled from: PermissionsUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: jk3.j$a */
    public static final class a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4126q f142133d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC4139u f142134e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"jk3/j$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: jk3.j$a$a, reason: collision with other inner class name */
        public static final class C89843a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ AbstractC4126q f142135a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC4139u f142136b;

            public C89843a(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
                this.f142135a = abstractC4126q;
                this.f142136b = interfaceC4139u;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f142135a.mo18746d(this.f142136b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
            super(1);
            this.f142133d = abstractC4126q;
            this.f142134e = interfaceC4139u;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            this.f142133d.mo18743a(this.f142134e);
            return new C89843a(this.f142133d, this.f142134e);
        }
    }

    /* compiled from: PermissionsUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: jk3.j$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C37042e f142137d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC4126q.a f142138e;

        /* renamed from: f */
        public final /* synthetic */ int f142139f;

        /* renamed from: g */
        public final /* synthetic */ int f142140g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C37042e c37042e, AbstractC4126q.a aVar, int i14, int i15) {
            super(2);
            this.f142137d = c37042e;
            this.f142138e = aVar;
            this.f142139f = i14;
            this.f142140g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C37047j.m110680a(this.f142137d, this.f142138e, interfaceC3048a, C53512x1.m167679a(this.f142139f | 1), this.f142140g);
        }
    }

    /* compiled from: PermissionsUtil.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroidx/lifecycle/x;", "<anonymous parameter 0>", "Landroidx/lifecycle/q$a;", "event", "", "<anonymous>", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: jk3.j$c */
    public static final class c implements InterfaceC4139u {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4126q.a f142141d;

        /* renamed from: e */
        public final /* synthetic */ C37042e f142142e;

        public c(AbstractC4126q.a aVar, C37042e c37042e) {
            this.f142141d = aVar;
            this.f142142e = c37042e;
        }

        @Override // androidx.view.InterfaceC4139u
        public final void onStateChanged(@NotNull InterfaceC4149x interfaceC4149x, @NotNull AbstractC4126q.a event) {
            Intrinsics.checkNotNullParameter(interfaceC4149x, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event != this.f142141d || Intrinsics.m123810e(this.f142142e.getStatus(), InterfaceC37046i.b.f142132a)) {
                return;
            }
            this.f142142e.m110670d();
        }
    }

    /* compiled from: PermissionsUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: jk3.j$d */
    public static final class d extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4126q f142143d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC4139u f142144e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"jk3/j$d$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: jk3.j$d$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ AbstractC4126q f142145a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC4139u f142146b;

            public a(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
                this.f142145a = abstractC4126q;
                this.f142146b = interfaceC4139u;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f142145a.mo18746d(this.f142146b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
            super(1);
            this.f142143d = abstractC4126q;
            this.f142144e = interfaceC4139u;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            this.f142143d.mo18743a(this.f142144e);
            return new a(this.f142143d, this.f142144e);
        }
    }

    /* compiled from: PermissionsUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: jk3.j$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<C37042e> f142147d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC4126q.a f142148e;

        /* renamed from: f */
        public final /* synthetic */ int f142149f;

        /* renamed from: g */
        public final /* synthetic */ int f142150g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<C37042e> list, AbstractC4126q.a aVar, int i14, int i15) {
            super(2);
            this.f142147d = list;
            this.f142148e = aVar;
            this.f142149f = i14;
            this.f142150g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C37047j.m110681b(this.f142147d, this.f142148e, interfaceC3048a, C53512x1.m167679a(this.f142149f | 1), this.f142150g);
        }
    }

    /* compiled from: PermissionsUtil.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroidx/lifecycle/x;", "<anonymous parameter 0>", "Landroidx/lifecycle/q$a;", "event", "", "<anonymous>", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: jk3.j$f */
    public static final class f implements InterfaceC4139u {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4126q.a f142151d;

        /* renamed from: e */
        public final /* synthetic */ List<C37042e> f142152e;

        public f(AbstractC4126q.a aVar, List<C37042e> list) {
            this.f142151d = aVar;
            this.f142152e = list;
        }

        @Override // androidx.view.InterfaceC4139u
        public final void onStateChanged(@NotNull InterfaceC4149x interfaceC4149x, @NotNull AbstractC4126q.a event) {
            Intrinsics.checkNotNullParameter(interfaceC4149x, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == this.f142151d) {
                for (C37042e c37042e : this.f142152e) {
                    if (!Intrinsics.m123810e(c37042e.getStatus(), InterfaceC37046i.b.f142132a)) {
                        c37042e.m110670d();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static final void m110680a(@NotNull C37042e permissionState, AbstractC4126q.a aVar, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(permissionState, "permissionState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1770945943);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(permissionState) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(aVar) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                aVar = AbstractC4126q.a.ON_RESUME;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1770945943, i16, -1, "com.google.accompanist.permissions.PermissionLifecycleCheckerEffect (PermissionsUtil.kt:75)");
            }
            interfaceC3048aMo12172C.mo12197N(1157296644);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(permissionState);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(aVar, permissionState);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            InterfaceC4139u interfaceC4139u = (InterfaceC4139u) objMo12199O;
            AbstractC4126q lifecycle = ((InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            C90423g0.m167422b(lifecycle, interfaceC4139u, new a(lifecycle, interfaceC4139u), interfaceC3048aMo12172C, 72);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new b(permissionState, aVar, i14, i15));
    }

    /* renamed from: b */
    public static final void m110681b(@NotNull List<C37042e> permissions, AbstractC4126q.a aVar, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1533427666);
        if ((i15 & 2) != 0) {
            aVar = AbstractC4126q.a.ON_RESUME;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1533427666, i14, -1, "com.google.accompanist.permissions.PermissionsLifecycleCheckerEffect (PermissionsUtil.kt:105)");
        }
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(permissions);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new f(aVar, permissions);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC4139u interfaceC4139u = (InterfaceC4139u) objMo12199O;
        AbstractC4126q lifecycle = ((InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
        C90423g0.m167422b(lifecycle, interfaceC4139u, new d(lifecycle, interfaceC4139u), interfaceC3048aMo12172C, 72);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new e(permissions, aVar, i14, i15));
    }

    /* renamed from: c */
    public static final boolean m110682c(@NotNull Context context, @NotNull String permission) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return C0149a.checkSelfPermission(context, permission) == 0;
    }

    @NotNull
    /* renamed from: d */
    public static final Activity m110683d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
        }
        throw new IllegalStateException("Permissions should be called in the context of an Activity");
    }

    /* renamed from: e */
    public static final boolean m110684e(@NotNull InterfaceC37046i interfaceC37046i) {
        Intrinsics.checkNotNullParameter(interfaceC37046i, "<this>");
        if (Intrinsics.m123810e(interfaceC37046i, InterfaceC37046i.b.f142132a)) {
            return false;
        }
        if (interfaceC37046i instanceof InterfaceC37046i.Denied) {
            return ((InterfaceC37046i.Denied) interfaceC37046i).getShouldShowRationale();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: f */
    public static final boolean m110685f(@NotNull InterfaceC37046i interfaceC37046i) {
        Intrinsics.checkNotNullParameter(interfaceC37046i, "<this>");
        return Intrinsics.m123810e(interfaceC37046i, InterfaceC37046i.b.f142132a);
    }

    /* renamed from: g */
    public static final boolean m110686g(@NotNull Activity activity, @NotNull String permission) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return C3731a.m16212j(activity, permission);
    }
}

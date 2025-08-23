package androidx.compose.material3;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.window.EnumC3641o;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.UUID;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C76878a;
import kotlin.C76926m;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import xv3.InterfaceC84103o0;

/* compiled from: ModalBottomSheet.android.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aG\u0010\n\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\r*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015²\u0006\u0012\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/material3/b0;", "properties", "Lv/a;", "", "Lv/m;", "predictiveBackProgress", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/b0;Lv/a;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Landroid/view/View;", "", "e", "(Landroid/view/View;)Z", "Landroidx/compose/ui/window/o;", "isSecureFlagSetOnParent", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/window/o;Z)Z", "currentContent", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.c0 */
/* loaded from: classes.dex */
public final class C2929c0 {

    /* compiled from: ModalBottomSheet.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.c0$a */
    public static final class a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ DialogC3016z f16597d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/material3/c0$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.material3.c0$a$a, reason: collision with other inner class name */
        public static final class C89205a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ DialogC3016z f16598a;

            public C89205a(DialogC3016z dialogC3016z) {
                this.f16598a = dialogC3016z;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f16598a.dismiss();
                this.f16598a.m12129d();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DialogC3016z dialogC3016z) {
            super(1);
            this.f16597d = dialogC3016z;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            this.f16597d.show();
            return new C89205a(this.f16597d);
        }
    }

    /* compiled from: ModalBottomSheet.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.c0$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ DialogC3016z f16599d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f16600e;

        /* renamed from: f */
        public final /* synthetic */ C2926b0 f16601f;

        /* renamed from: g */
        public final /* synthetic */ EnumC42771t f16602g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DialogC3016z dialogC3016z, Function0<Unit> function0, C2926b0 c2926b0, EnumC42771t enumC42771t) {
            super(0);
            this.f16599d = dialogC3016z;
            this.f16600e = function0;
            this.f16601f = c2926b0;
            this.f16602g = enumC42771t;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f16599d.m12132h(this.f16600e, this.f16601f, this.f16602g);
        }
    }

    /* compiled from: ModalBottomSheet.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.c0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f16603d;

        /* renamed from: e */
        public final /* synthetic */ C2926b0 f16604e;

        /* renamed from: f */
        public final /* synthetic */ C76878a<Float, C76926m> f16605f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f16606g;

        /* renamed from: h */
        public final /* synthetic */ int f16607h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function0<Unit> function0, C2926b0 c2926b0, C76878a<Float, C76926m> c76878a, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f16603d = function0;
            this.f16604e = c2926b0;
            this.f16605f = c76878a;
            this.f16606g = function2;
            this.f16607h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2929c0.m11598a(this.f16603d, this.f16604e, this.f16605f, this.f16606g, interfaceC3048a, C53512x1.m167679a(this.f16607h | 1));
        }
    }

    /* compiled from: ModalBottomSheet.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.c0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Function2<InterfaceC3048a, Integer, Unit>> f16608d;

        /* compiled from: ModalBottomSheet.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.c0$d$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final a f16609d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
                C77035t.m241645k(interfaceC77038w);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d3) {
            super(2);
            this.f16608d = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1560960657, i14, -1, "androidx.compose.material3.ModalBottomSheetDialog.<anonymous>.<anonymous>.<anonymous> (ModalBottomSheet.android.kt:296)");
            }
            Modifier modifierM241498f = C77028m.m241498f(Modifier.INSTANCE, false, a.f16609d, 1, null);
            InterfaceC53426d3<Function2<InterfaceC3048a, Integer, Unit>> interfaceC53426d3 = this.f16608d;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2929c0.m11599b(interfaceC53426d3).invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ModalBottomSheet.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/util/UUID;", "kotlin.jvm.PlatformType", "g", "()Ljava/util/UUID;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.c0$e */
    public static final class e extends Lambda implements Function0<UUID> {

        /* renamed from: d */
        public static final e f16610d = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* compiled from: ModalBottomSheet.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.c0$f */
    public /* synthetic */ class f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16611a;

        static {
            int[] iArr = new int[EnumC3641o.values().length];
            try {
                iArr[EnumC3641o.SecureOff.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3641o.SecureOn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3641o.Inherit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16611a = iArr;
        }
    }

    /* renamed from: a */
    public static final void m11598a(@NotNull Function0<Unit> function0, @NotNull C2926b0 c2926b0, @NotNull C76878a<Float, C76926m> c76878a, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        EnumC42771t enumC42771t;
        int i16;
        int i17;
        Object obj;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1254951810);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2926b0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c76878a) : interfaceC3048aMo12172C.mo12203Q(c76878a) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1254951810, i15, -1, "androidx.compose.material3.ModalBottomSheetDialog (ModalBottomSheet.android.kt:272)");
            }
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            EnumC42771t enumC42771t2 = (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m());
            AbstractC3050c abstractC3050cM167448d = C53447i.m167448d(interfaceC3048aMo12172C, 0);
            InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function2, interfaceC3048aMo12172C, (i15 >> 9) & 14);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            UUID uuid = (UUID) C81225c.m256795d(new Object[0], null, null, e.f16610d, interfaceC3048aMo12172C, 3072, 6);
            Object objMo12199O = interfaceC3048a3.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a3));
                interfaceC3048a3.mo12187I(objMo12199O);
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            boolean zM10476a = C2654u.m10476a(interfaceC3048a3, 0);
            boolean zMo12268t = interfaceC3048a3.mo12268t(view) | interfaceC3048a3.mo12268t(interfaceC42755d);
            Object objMo12199O2 = interfaceC3048a3.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                enumC42771t = enumC42771t2;
                i16 = 0;
                i17 = i15;
                DialogC3016z dialogC3016z = new DialogC3016z(function0, c2926b0, view, enumC42771t, interfaceC42755d, uuid, c76878a, coroutineScope, zM10476a);
                dialogC3016z.m12130e(abstractC3050cM167448d, C76975c.m241306c(-1560960657, true, new d(interfaceC53426d3M167631r)));
                interfaceC3048a3.mo12187I(dialogC3016z);
                obj = dialogC3016z;
            } else {
                obj = objMo12199O2;
                i17 = i15;
                enumC42771t = enumC42771t2;
                i16 = 0;
            }
            DialogC3016z dialogC3016z2 = (DialogC3016z) obj;
            boolean zMo12203Q = interfaceC3048a3.mo12203Q(dialogC3016z2);
            Object objMo12199O3 = interfaceC3048a3.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new a(dialogC3016z2);
                interfaceC3048a3.mo12187I(objMo12199O3);
            }
            C90423g0.m167423c(dialogC3016z2, (Function1) objMo12199O3, interfaceC3048a3, i16);
            int i18 = (interfaceC3048a3.mo12203Q(dialogC3016z2) ? 1 : 0) | ((i17 & 14) == 4 ? 1 : i16) | ((i17 & 112) == 32 ? 1 : i16) | (interfaceC3048a3.mo12268t(enumC42771t) ? 1 : 0);
            Object objMo12199O4 = interfaceC3048a3.mo12199O();
            if (i18 != 0 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new b(dialogC3016z2, function0, c2926b0, enumC42771t);
                interfaceC3048a3.mo12187I(objMo12199O4);
            }
            C90423g0.m167429i((Function0) objMo12199O4, interfaceC3048a3, i16);
            interfaceC3048a2 = interfaceC3048a3;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
                interfaceC3048a2 = interfaceC3048a3;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(function0, c2926b0, c76878a, function2, i14));
        }
    }

    /* renamed from: b */
    public static final Function2<InterfaceC3048a, Integer, Unit> m11599b(InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d3) {
        return (Function2) interfaceC53426d3.getValue();
    }

    /* renamed from: e */
    public static final boolean m11602e(@NotNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & Segment.SIZE) == 0) ? false : true;
    }

    /* renamed from: f */
    public static final boolean m11603f(EnumC3641o enumC3641o, boolean z14) {
        int i14 = f.f16611a[enumC3641o.ordinal()];
        if (i14 == 1) {
            return false;
        }
        if (i14 == 2) {
            return true;
        }
        if (i14 == 3) {
            return z14;
        }
        throw new NoWhenBranchMatchedException();
    }
}

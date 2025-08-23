package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3113f;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.views.EGDSLoadingSpinner;
import com.p063eg.universal_login.p068ui.C9492R;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;
import sb3.AbstractC68185j;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Spinner.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)V", "", "isVisible", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLandroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lsb3/j;", "type", "b", "(Landroidx/compose/ui/Modifier;Lsb3/j;Landroidx/compose/runtime/a;II)V", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.o */
/* loaded from: classes3.dex */
public final class C45963o {

    /* compiled from: Spinner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.o$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f184668d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(2);
            this.f184668d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45963o.m144780a(interfaceC3048a, C53512x1.m167679a(this.f184668d | 1));
        }
    }

    /* compiled from: Spinner.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/content/Context;", "it", "Lcom/expediagroup/egds/components/core/views/EGDSLoadingSpinner;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Lcom/expediagroup/egds/components/core/views/EGDSLoadingSpinner;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: m13.o$b */
    public static final class b extends Lambda implements Function1<Context, EGDSLoadingSpinner> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC68185j f184669d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC68185j abstractC68185j) {
            super(1);
            this.f184669d = abstractC68185j;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EGDSLoadingSpinner invoke(@NotNull Context it) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(it, "it");
            EGDSLoadingSpinner eGDSLoadingSpinner = new EGDSLoadingSpinner(it, null, 2, null);
            eGDSLoadingSpinner.setSpinnerType(this.f184669d);
            return eGDSLoadingSpinner;
        }
    }

    /* compiled from: Spinner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.o$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f184670d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC68185j f184671e;

        /* renamed from: f */
        public final /* synthetic */ int f184672f;

        /* renamed from: g */
        public final /* synthetic */ int f184673g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Modifier modifier, AbstractC68185j abstractC68185j, int i14, int i15) {
            super(2);
            this.f184670d = modifier;
            this.f184671e = abstractC68185j;
            this.f184672f = i14;
            this.f184673g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45963o.m144781b(this.f184670d, this.f184671e, interfaceC3048a, C53512x1.m167679a(this.f184672f | 1), this.f184673g);
        }
    }

    /* compiled from: Spinner.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: m13.o$d */
    public static final class d extends Lambda implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f184674d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f184675e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2306b f184676f;

        /* compiled from: Spinner.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.eg.universal_login.ui.common.component.creation.SpinnerKt$PartialSpinner$1$1", m123675f = "Spinner.kt", m123676l = {58, 59}, m123677m = "invokeSuspend")
        /* renamed from: m13.o$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f184677d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2306b f184678e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC2306b interfaceC2306b, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f184678e = interfaceC2306b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f184678e, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
            
                if (androidx.compose.foundation.relocation.InterfaceC2306b.m8646b(r7, null, r6, 1, null) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r6.f184677d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r7)
                    goto L38
                L12:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1a:
                    kotlin.ResultKt.m122984b(r7)
                    goto L2c
                L1e:
                    kotlin.ResultKt.m122984b(r7)
                    r6.f184677d = r3
                    r4 = 300(0x12c, double:1.48E-321)
                    java.lang.Object r7 = xv3.C84143y0.m264760b(r4, r6)
                    if (r7 != r0) goto L2c
                    goto L37
                L2c:
                    androidx.compose.foundation.relocation.b r7 = r6.f184678e
                    r6.f184677d = r2
                    r1 = 0
                    java.lang.Object r6 = androidx.compose.foundation.relocation.InterfaceC2306b.m8646b(r7, r1, r6, r3, r1)
                    if (r6 != r0) goto L38
                L37:
                    return r0
                L38:
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C45963o.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, InterfaceC84103o0 interfaceC84103o0, InterfaceC2306b interfaceC2306b) {
            super(1);
            this.f184674d = z14;
            this.f184675e = interfaceC84103o0;
            this.f184676f = interfaceC2306b;
        }

        /* renamed from: a */
        public final void m144784a(@NotNull InterfaceC3114f0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (this.f184674d) {
                C84086k.m264625d(this.f184675e, null, null, new a(this.f184676f, null), 3, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m144784a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: Spinner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.o$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f184679d;

        /* renamed from: e */
        public final /* synthetic */ int f184680e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z14, int i14) {
            super(2);
            this.f184679d = z14;
            this.f184680e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45963o.m144782c(this.f184679d, interfaceC3048a, C53512x1.m167679a(this.f184680e | 1));
        }
    }

    /* renamed from: a */
    public static final void m144780a(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1632635722);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1632635722, i14, -1, "com.eg.universal_login.ui.common.component.creation.FullScreenSpinner (Spinner.kt:33)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "FULL_SPINNER");
            interfaceC3048aMo12172C.mo12197N(-483455358);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048aMo12172C, 54);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM15206a);
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2044s c2044s = C2044s.f10280a;
            m144781b(null, null, interfaceC3048aMo12172C, 0, 3);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144781b(androidx.compose.p019ui.Modifier r7, sb3.AbstractC68185j r8, androidx.compose.runtime.InterfaceC3048a r9, int r10, int r11) {
        /*
            r0 = 1077855694(0x403ec5ce, float:2.980823)
            androidx.compose.runtime.a r4 = r9.mo12172C(r0)
            r9 = r11 & 1
            if (r9 == 0) goto Le
            r1 = r10 | 6
            goto L1e
        Le:
            r1 = r10 & 14
            if (r1 != 0) goto L1d
            boolean r1 = r4.mo12268t(r7)
            if (r1 == 0) goto L1a
            r1 = 4
            goto L1b
        L1a:
            r1 = 2
        L1b:
            r1 = r1 | r10
            goto L1e
        L1d:
            r1 = r10
        L1e:
            r2 = r10 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L32
            r2 = r11 & 2
            if (r2 != 0) goto L2f
            boolean r2 = r4.mo12268t(r8)
            if (r2 == 0) goto L2f
            r2 = 32
            goto L31
        L2f:
            r2 = 16
        L31:
            r1 = r1 | r2
        L32:
            r2 = r1 & 91
            r3 = 18
            if (r2 != r3) goto L43
            boolean r2 = r4.mo12229d()
            if (r2 != 0) goto L3f
            goto L43
        L3f:
            r4.mo12256p()
            goto L8f
        L43:
            r4.mo12207S()
            r2 = r10 & 1
            if (r2 == 0) goto L5c
            boolean r2 = r4.mo12259q()
            if (r2 == 0) goto L51
            goto L5c
        L51:
            r4.mo12256p()
            r9 = r11 & 2
            if (r9 == 0) goto L5a
        L58:
            r1 = r1 & (-113(0xffffffffffffff8f, float:NaN))
        L5a:
            r2 = r7
            goto L67
        L5c:
            if (r9 == 0) goto L60
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.p019ui.Modifier.INSTANCE
        L60:
            r9 = r11 & 2
            if (r9 == 0) goto L5a
            sb3.j$c r8 = sb3.AbstractC68185j.c.f272777i
            goto L58
        L67:
            r4.mo12189J()
            boolean r7 = androidx.compose.runtime.C3049b.m12463J()
            if (r7 == 0) goto L76
            r7 = -1
            java.lang.String r9 = "com.eg.universal_login.ui.common.component.creation.LoadingSpinner (Spinner.kt:84)"
            androidx.compose.runtime.C3049b.m12472S(r0, r1, r7, r9)
        L76:
            r7 = r1
            m13.o$b r1 = new m13.o$b
            r1.<init>(r8)
            int r7 = r7 << 3
            r5 = r7 & 112(0x70, float:1.57E-43)
            r6 = 4
            r3 = 0
            androidx.compose.p019ui.viewinterop.C3593e.m15452a(r1, r2, r3, r4, r5, r6)
            boolean r7 = androidx.compose.runtime.C3049b.m12463J()
            if (r7 == 0) goto L8e
            androidx.compose.runtime.C3049b.m12471R()
        L8e:
            r7 = r2
        L8f:
            n0.i2 r9 = r4.mo12181F()
            if (r9 == 0) goto L9d
            m13.o$c r0 = new m13.o$c
            r0.<init>(r7, r8, r10, r11)
            r9.mo12535a(r0)
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C45963o.m144781b(androidx.compose.ui.Modifier, sb3.j, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m144782c(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2010953832);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2010953832, i15, -1, "com.eg.universal_login.ui.common.component.creation.PartialSpinner (Spinner.kt:47)");
            }
            interfaceC3048aMo12172C.mo12197N(-1378901479);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C2308d.m8649a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC2306b interfaceC2306b = (InterfaceC2306b) objMo12199O;
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12197N(773894976);
            interfaceC3048aMo12172C.mo12197N(-492369756);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            interfaceC3048aMo12172C.mo12221Z();
            if (z14) {
                C2774l3.m10993a(C3113f.m12971a(C2043r1.m7573h(C45967s.m144817i(interfaceC3048aMo12172C, 0), 0.0f, 1, null), new d(z14, coroutineScope, interfaceC2306b)), null, C71323b.m223039a(C9492R.color.background_base, interfaceC3048aMo12172C, 0), 0L, null, 0.0f, C45954f.f184554a.m144726a(), interfaceC3048aMo12172C, 1572864, 58);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(z14, i14));
        }
    }
}

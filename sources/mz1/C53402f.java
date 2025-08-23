package mz1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.C9068b;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.zg0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: SheetAdapter.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a9\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onDismissRequest", "Lcd3/d;", "style", "Lmd0/zg0;", "sheetType", "g", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lcd3/d;Lmd0/zg0;Landroidx/compose/runtime/a;II)V", "d", "(Landroidx/compose/ui/Modifier;Lcd3/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "direct-feedback_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mz1.f */
/* loaded from: classes18.dex */
public final class C53402f {

    /* compiled from: SheetAdapter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mz1.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f214099d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7990d f214100e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f214101f;

        /* compiled from: SheetAdapter.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.directfeedback.composable.layout.SheetAdapterKt$BottomSheetAdapter$2$1$1", m123675f = "SheetAdapter.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: mz1.f$a$a, reason: collision with other inner class name */
        public static final class C89988a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f214102d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f214103e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f214104f;

            /* compiled from: SheetAdapter.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: mz1.f$a$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C89989a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f214105a;

                static {
                    int[] iArr = new int[EnumC2743g2.values().length];
                    try {
                        iArr[EnumC2743g2.Expanded.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC2743g2.HalfExpanded.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC2743g2.Hidden.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f214105a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89988a(C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super C89988a> continuation) {
                super(2, continuation);
                this.f214103e = c2738f2;
                this.f214104f = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89988a(this.f214103e, this.f214104f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f214102d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                int i14 = C89989a.f214105a[this.f214103e.m10805e().ordinal()];
                if (i14 != 1 && i14 != 2) {
                    if (i14 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f214104f.invoke();
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89988a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(Function0<Unit> function0, AbstractC7990d abstractC7990d, Modifier modifier) {
            this.f214099d = function0;
            this.f214100e = abstractC7990d;
            this.f214101f = modifier;
        }

        /* renamed from: a */
        public final void m167332a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1557551449, i14, -1, "com.eg.shareduicomponents.directfeedback.composable.layout.BottomSheetAdapter.<anonymous> (SheetAdapter.kt:86)");
            }
            C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.HalfExpanded, null, null, false, interfaceC3048a, 3078, 6);
            EnumC2743g2 enumC2743g2M10805e = c2738f2M10779j.m10805e();
            interfaceC3048a.mo12271u(1048474434);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c2738f2M10779j) | interfaceC3048a.mo12268t(this.f214099d);
            Function0<Unit> function0 = this.f214099d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C89988a(c2738f2M10779j, function0, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(enumC2743g2M10805e, (Function2) objMo12199O, interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C87004d.m273024e(this.f214100e, this.f214101f, c2738f2M10779j, false, false, false, null, interfaceC3048a, 221184 | AbstractC7990d.f41022c | (C2738f2.f14586e << 6), 72);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m167332a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SheetAdapter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mz1.f$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f214106a;

        static {
            int[] iArr = new int[zg0.values().length];
            try {
                iArr[zg0.f207610i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[zg0.f207609h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[zg0.f207608g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[zg0.f207611j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f214106a = iArr;
        }
    }

    /* renamed from: d */
    public static final void m167327d(Modifier modifier, @NotNull final AbstractC7990d style, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Function0<Unit> function02;
        Intrinsics.checkNotNullParameter(style, "style");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(456114354);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(style) : interfaceC3048aMo12172C.mo12203Q(style) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(314078849);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: mz1.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C53402f.m167328e();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function0<Unit> function03 = function0;
            if (C3049b.m12463J()) {
                C3049b.m12472S(456114354, i16, -1, "com.eg.shareduicomponents.directfeedback.composable.layout.BottomSheetAdapter (SheetAdapter.kt:82)");
            }
            C9068b.m35798d(false, false, function03, C76975c.m241308e(1557551449, true, new a(function03, style, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i16 & 896) | 3072, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function02 = function03;
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mz1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53402f.m167329f(modifier2, style, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m167328e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m167329f(Modifier modifier, AbstractC7990d abstractC7990d, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m167327d(modifier, abstractC7990d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e6  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m167330g(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r19, @org.jetbrains.annotations.NotNull final cd3.AbstractC7990d r20, final md0.zg0 r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mz1.C53402f.m167330g(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, cd3.d, md0.zg0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m167331h(Modifier modifier, Function0 function0, AbstractC7990d abstractC7990d, zg0 zg0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m167330g(modifier, function0, abstractC7990d, zg0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

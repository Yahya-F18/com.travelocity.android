package com.p063eg.shareduicomponents.checkout.common.composable;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.common.composable.C9047j;
import du3.C23268a;
import ge.EgdsHeading;
import ge.EgdsParagraph;
import jm1.ConflictBottomSheetData;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.io0;
import md0.um0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qq1.C62931l;
import qq1.C62940u;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: ConflictBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a1\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljm1/b0;", "data", "Landroidx/compose/material/f2;", "bottomSheetDialogState", "Lcq1/j;", "bottomSheetDialogHelper", "", "e", "(Landroidx/compose/ui/Modifier;Ljm1/b0;Landroidx/compose/material/f2;Lcq1/j;Landroidx/compose/runtime/a;II)V", "g", "(Landroidx/compose/ui/Modifier;Ljm1/b0;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.checkout.common.composable.j */
/* loaded from: classes18.dex */
public final class C9047j {

    /* compiled from: ConflictBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.common.composable.ConflictBottomSheetKt$ConflictBottomSheet$1$1", m123675f = "ConflictBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.checkout.common.composable.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44654d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f44655e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f44656f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f44657g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f44658h;

        /* renamed from: i */
        public final /* synthetic */ ConflictBottomSheetData f44659i;

        /* compiled from: ConflictBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.eg.shareduicomponents.checkout.common.composable.j$a$a, reason: collision with other inner class name */
        public static final class C89374a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f44660d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f44661e;

            /* renamed from: f */
            public final /* synthetic */ ConflictBottomSheetData f44662f;

            /* compiled from: ConflictBottomSheet.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.eg.shareduicomponents.checkout.common.composable.j$a$a$a, reason: collision with other inner class name */
            public static final class C89375a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Modifier f44663d;

                /* renamed from: e */
                public final /* synthetic */ ConflictBottomSheetData f44664e;

                public C89375a(Modifier modifier, ConflictBottomSheetData conflictBottomSheetData) {
                    this.f44663d = modifier;
                    this.f44664e = conflictBottomSheetData;
                }

                /* renamed from: a */
                public final void m35754a(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1834137319, i14, -1, "com.eg.shareduicomponents.checkout.common.composable.ConflictBottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ConflictBottomSheet.kt:53)");
                    }
                    C9047j.m35746g(this.f44663d, this.f44664e, interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m35754a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            public C89374a(Modifier modifier, C2738f2 c2738f2, ConflictBottomSheetData conflictBottomSheetData) {
                this.f44660d = modifier;
                this.f44661e = c2738f2;
                this.f44662f = conflictBottomSheetData;
            }

            /* renamed from: a */
            public final void m35753a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1876929362, i14, -1, "com.eg.shareduicomponents.checkout.common.composable.ConflictBottomSheet.<anonymous>.<anonymous>.<anonymous> (ConflictBottomSheet.kt:48)");
                }
                C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(-1834137319, true, new C89375a(this.f44660d, this.f44662f), interfaceC3048a, 54)), C3519q2.m15206a(this.f44660d, "ConflictBottomSheet"), this.f44661e, false, false, false, null, interfaceC3048a, 221184 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 72);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m35753a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, C20475j c20475j, InterfaceC84103o0 interfaceC84103o0, Modifier modifier, ConflictBottomSheetData conflictBottomSheetData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f44655e = c2738f2;
            this.f44656f = c20475j;
            this.f44657g = interfaceC84103o0;
            this.f44658h = modifier;
            this.f44659i = conflictBottomSheetData;
        }

        /* renamed from: n */
        public static final Unit m35752n(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
            C9033a.m35720a(interfaceC84103o0, c2738f2);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f44655e, this.f44656f, this.f44657g, this.f44658h, this.f44659i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f44654d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f44655e.m10812l()) {
                C20475j c20475j = this.f44656f;
                final InterfaceC84103o0 interfaceC84103o0 = this.f44657g;
                final C2738f2 c2738f2 = this.f44655e;
                C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: com.eg.shareduicomponents.checkout.common.composable.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9047j.a.m35752n(interfaceC84103o0, c2738f2);
                    }
                }, C76975c.m241306c(-1876929362, true, new C89374a(this.f44658h, this.f44655e, this.f44659i)), 0, 4, null), false, false, 6, null);
            } else {
                this.f44656f.m59708g();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: e */
    public static final void m35744e(Modifier modifier, @NotNull final ConflictBottomSheetData data, @NotNull final C2738f2 bottomSheetDialogState, @NotNull final C20475j bottomSheetDialogHelper, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(bottomSheetDialogState, "bottomSheetDialogState");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1824632169);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogState) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogState) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1824632169, i16, -1, "com.eg.shareduicomponents.checkout.common.composable.ConflictBottomSheet (ConflictBottomSheet.kt:38)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            Boolean boolValueOf = Boolean.valueOf(bottomSheetDialogState.m10812l());
            interfaceC3048aMo12172C.mo12271u(785022285);
            boolean zMo12203Q = ((i16 & 14) == 4) | ((i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogState))) | ((i16 & 7168) == 2048 || ((i16 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper))) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i16 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                modifier3 = modifier5;
                a aVar = new a(bottomSheetDialogState, bottomSheetDialogHelper, coroutineScope, modifier3, data, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O2 = aVar;
            } else {
                modifier3 = modifier5;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.checkout.common.composable.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9047j.m35745f(modifier4, data, bottomSheetDialogState, bottomSheetDialogHelper, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m35745f(Modifier modifier, ConflictBottomSheetData conflictBottomSheetData, C2738f2 c2738f2, C20475j c20475j, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m35744e(modifier, conflictBottomSheetData, c2738f2, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m35746g(final Modifier modifier, final ConflictBottomSheetData conflictBottomSheetData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(803015548);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(conflictBottomSheetData) ? 32 : 16;
        }
        int i19 = i15;
        if ((i19 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(803015548, i19, -1, "com.eg.shareduicomponents.checkout.common.composable.ConflictBottomSheetContent (ConflictBottomSheet.kt:80)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifier, c18518c.m48247R4(interfaceC3048aMo12172C, i24), c18518c.m48247R4(interfaceC3048aMo12172C, i24));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String heading = conflictBottomSheetData.getHeading();
            interfaceC3048aMo12172C.mo12271u(1521272789);
            if (heading == null) {
                i16 = 0;
            } else {
                i16 = 0;
                C62931l.m195906b(C3519q2.m15206a(Modifier.INSTANCE, "Conflict Bottom Sheet Heading"), new EgdsHeading(conflictBottomSheetData.getHeading(), um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 6, 28);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            String message = conflictBottomSheetData.getMessage();
            interfaceC3048aMo12172C.mo12271u(1521282601);
            if (message == null) {
                i17 = i19;
                i18 = i24;
            } else {
                C2049t1.m7612a(C2043r1.m7574i(modifier, c18518c.m48112A5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, i16);
                i17 = i19;
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                i18 = i24;
                C62940u.m195924b(C3519q2.m15206a(Modifier.INSTANCE, "Conflict Bottom Sheet Trust Message"), null, false, null, null, 0, new EgdsParagraph(conflictBottomSheetData.getMessage(), io0.f193081g), interfaceC3048a2, 6, 62);
                interfaceC3048aMo12172C = interfaceC3048a2;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(modifier, c18518c.m48144E5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, i16);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "Primary Button");
            String primaryButtonLabel = conflictBottomSheetData.getPrimaryButtonLabel();
            EnumC82438h enumC82438h = EnumC82438h.f340253g;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(enumC82438h), null, primaryButtonLabel, false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(1521308343);
            int i25 = i17 & 112;
            int i26 = i25 == 32 ? 1 : i16;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (i26 != 0 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.checkout.common.composable.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9047j.m35747h(conflictBottomSheetData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            C2049t1.m7612a(C2043r1.m7574i(modifier, c18518c.m48120B5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, i16);
            Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "Tertiary Button");
            EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), null, conflictBottomSheetData.getTertiaryButtonLabel(), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(1521324984);
            int i27 = i25 == 32 ? 1 : i16;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (i27 != 0 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.eg.shareduicomponents.checkout.common.composable.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9047j.m35748i(conflictBottomSheetData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O2, modifierM15206a2, null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.checkout.common.composable.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9047j.m35749j(modifier, conflictBottomSheetData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m35747h(ConflictBottomSheetData conflictBottomSheetData) {
        conflictBottomSheetData.m111355g().invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m35748i(ConflictBottomSheetData conflictBottomSheetData) {
        conflictBottomSheetData.m111356h().invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m35749j(Modifier modifier, ConflictBottomSheetData conflictBottomSheetData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35746g(modifier, conflictBottomSheetData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

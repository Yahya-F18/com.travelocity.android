package kotlin;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import za3.C87005e;

/* compiled from: LoyaltyCenteredSheet.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001aE\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "heading", "Lmc3/b;", "buttonAttribute", "Lkotlin/Function0;", "", "onDismiss", "contents", "j", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmc3/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "g", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "e", "(Lmc3/b;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tp1.l */
/* loaded from: classes18.dex */
public final class C73869l {

    /* compiled from: LoyaltyCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tp1.l$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f298433d;

        /* renamed from: e */
        public final /* synthetic */ String f298434e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f298435f;

        /* renamed from: g */
        public final /* synthetic */ EGDSDialogButtonAttributes f298436g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, String str, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, EGDSDialogButtonAttributes eGDSDialogButtonAttributes) {
            this.f298433d = modifier;
            this.f298434e = str;
            this.f298435f = function2;
            this.f298436g = eGDSDialogButtonAttributes;
        }

        /* renamed from: a */
        public final void m232974a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(727783855, i14, -1, "com.eg.shareduicomponents.common.LoyaltyCenteredSheet.<anonymous> (LoyaltyCenteredSheet.kt:38)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.f298433d, "PendingTripElementsDialogContent");
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            String str = this.f298434e;
            Modifier modifier = this.f298433d;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f298435f;
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = this.f298436g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C73869l.m232968g(str, interfaceC3048a, 0);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(modifier, c18518c.m48132D1(interfaceC3048a, i15)), interfaceC3048a, 0);
            function2.invoke(interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7574i(modifier, c18518c.m48108A1(interfaceC3048a, i15)), interfaceC3048a, 0);
            C73869l.m232966e(eGDSDialogButtonAttributes, interfaceC3048a, EGDSDialogButtonAttributes.f187439d);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232974a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m232966e(@NotNull final EGDSDialogButtonAttributes buttonAttribute, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(buttonAttribute, "buttonAttribute");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1029608640);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(buttonAttribute) : interfaceC3048aMo12172C.mo12203Q(buttonAttribute) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1029608640, i15, -1, "com.eg.shareduicomponents.common.DialogButton (LoyaltyCenteredSheet.kt:64)");
            }
            EGDSButtonKt.m45618g(buttonAttribute.getIsPrimary() ? new AbstractC82441k.Primary(EnumC82438h.f340253g) : new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), buttonAttribute.m146903b(), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "LoyaltyCenteredSheetButton"), null, buttonAttribute.getLabel(), null, false, false, false, null, interfaceC3048aMo12172C, 384, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73869l.m232967f(buttonAttribute, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m232967f(EGDSDialogButtonAttributes eGDSDialogButtonAttributes, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232966e(eGDSDialogButtonAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m232968g(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(375628341);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(375628341, i15, -1, "com.eg.shareduicomponents.common.DialogHeading (LoyaltyCenteredSheet.kt:51)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LoyaltyCenteredSheetHeading");
            interfaceC3048aMo12172C.mo12271u(1945138884);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: tp1.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C73869l.m232969h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), C18516a.f60310a.m47183R6(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C72522f.f292892a.m228440A(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048a2, i15 & 14, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73869l.m232970i(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m232969h(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m232970i(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232968g(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m232971j(Modifier modifier, @NotNull final String heading, @NotNull final EGDSDialogButtonAttributes buttonAttribute, @NotNull final Function0<Unit> onDismiss, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> contents, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(buttonAttribute, "buttonAttribute");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(contents, "contents");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1880594310);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(heading) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(buttonAttribute) : interfaceC3048aMo12172C.mo12203Q(buttonAttribute) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(contents) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1880594310, i16, -1, "com.eg.shareduicomponents.common.LoyaltyCenteredSheet (LoyaltyCenteredSheet.kt:32)");
            }
            EnumC7989c enumC7989c = EnumC7989c.f41016f;
            AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(727783855, true, new a(modifier, heading, contents, buttonAttribute), interfaceC3048aMo12172C, 54), 1, null);
            int i18 = i16 << 3;
            int i19 = AbstractC7990d.c.f41033d | 3072 | (i18 & 112) | (i18 & 57344);
            Modifier modifier2 = modifier;
            C87005e.m273033a(cVar, modifier2, false, enumC7989c, onDismiss, interfaceC3048aMo12172C, i19, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier3 = modifier;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73869l.m232972k(modifier3, heading, buttonAttribute, onDismiss, contents, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m232972k(Modifier modifier, String str, EGDSDialogButtonAttributes eGDSDialogButtonAttributes, Function0 function0, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232971j(modifier, str, eGDSDialogButtonAttributes, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

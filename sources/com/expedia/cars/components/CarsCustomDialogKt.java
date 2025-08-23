package com.expedia.cars.components;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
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
import com.expedia.cars.jacoco.NoTestCoverageGenerated;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21573d;
import db3.C21575f;
import java.util.Arrays;
import kotlin.AbstractC7402n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.FontWeight;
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
import mc3.EnumC46643c;
import ob3.C57259a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42774w;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import za3.C87005e;

/* compiled from: CarsCustomDialog.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001aM\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aW\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\r\u001aM\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\u000f\u001a\u001f\u0010\u0010\u001a\u00020\t2\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0012\u001a\u00020\t2\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0017\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001a\u0010\u0018\u001a\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u000f\u0010 \u001a\u00020\tH\u0001¢\u0006\u0004\b \u0010!\u001a\u000f\u0010\"\u001a\u00020\tH\u0007¢\u0006\u0004\b\"\u0010!\u001a\u000f\u0010#\u001a\u00020\tH\u0007¢\u0006\u0004\b#\u0010!¨\u0006$"}, m122960d2 = {"", "heading", "paragraph", "Lmc3/c;", "buttonOrientation", "", "Lmc3/b;", "buttonAttributes", "Lkotlin/Function0;", "", "onDismiss", "CarsCustomDialog", "(Ljava/lang/String;Ljava/lang/String;Lmc3/c;[Lmc3/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lmc3/c;[Lmc3/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lx1/d;", "(Ljava/lang/String;Lx1/d;Lmc3/c;[Lmc3/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "HorizontalDialogButtons", "([Lmc3/b;Landroidx/compose/runtime/a;I)V", "VerticalDialogButtons", "Landroidx/compose/ui/Modifier;", "buttonModifier", "DialogButton", "(Lmc3/b;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "DialogParagraph", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "(Lx1/d;Landroidx/compose/runtime/a;I)V", "DialogHeading", "Ll2/h;", OTUXParamsKeys.OT_UX_HEIGHT, "VerticalSpacer-8Feqmps", "(FLandroidx/compose/runtime/a;I)V", "VerticalSpacer", "PreviewDialog", "(Landroidx/compose/runtime/a;I)V", "PreviewCustomParagraphDialog", "PreviewCustomParagraphDialogWithoutHeading", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarsCustomDialogKt {

    /* compiled from: CarsCustomDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.components.CarsCustomDialogKt$PreviewDialog$1 */
    public static final class C132171 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ C81400d $annotatedString;

        public C132171(C81400d c81400d) {
            this.$annotatedString = c81400d;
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
                C3049b.m12472S(-954898339, i14, -1, "com.expedia.cars.components.PreviewDialog.<anonymous> (CarsCustomDialog.kt:244)");
            }
            C81400d c81400d = this.$annotatedString;
            EnumC46643c enumC46643c = EnumC46643c.f187443d;
            interfaceC3048a.mo12271u(1472778226);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.x4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {new EGDSDialogButtonAttributes("Button label", false, (Function0) objMo12199O)};
            interfaceC3048a.mo12271u(1472779626);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.y4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            CarsCustomDialogKt.CarsCustomDialog("Dialog heading", c81400d, enumC46643c, eGDSDialogButtonAttributesArr, (Function0<Unit>) objMo12199O2, interfaceC3048a, (EGDSDialogButtonAttributes.f187439d << 9) | 24966, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void CarsCustomDialog(String str, @NotNull final String paragraph, @NotNull final EnumC46643c buttonOrientation, @NotNull final EGDSDialogButtonAttributes[] buttonAttributes, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        String str2;
        int i16;
        final String str3;
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(buttonOrientation, "buttonOrientation");
        Intrinsics.checkNotNullParameter(buttonAttributes, "buttonAttributes");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2080246626);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            str2 = str;
        } else if ((i14 & 6) == 0) {
            str2 = str;
            i16 = (interfaceC3048aMo12172C.mo12268t(str2) ? 4 : 2) | i14;
        } else {
            str2 = str;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(paragraph) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(buttonOrientation) ? 256 : 128;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        interfaceC3048aMo12172C.mo12209T(749611771, Integer.valueOf(buttonAttributes.length));
        for (EGDSDialogButtonAttributes eGDSDialogButtonAttributes : buttonAttributes) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSDialogButtonAttributes) : interfaceC3048aMo12172C.mo12203Q(eGDSDialogButtonAttributes) ? 2048 : 0;
        }
        interfaceC3048aMo12172C.mo12219Y();
        if ((i16 & 7168) == 0) {
            i16 |= 1024;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str2;
        } else {
            final String str4 = i17 != 0 ? null : str2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2080246626, i16, -1, "com.expedia.cars.components.CarsCustomDialog (CarsCustomDialog.kt:52)");
            }
            C87005e.m273033a(new AbstractC7990d.c(false, C76975c.m241308e(138542514, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.CarsCustomDialogKt.CarsCustomDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                    if ((i18 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(138542514, i18, -1, "com.expedia.cars.components.CarsCustomDialog.<anonymous> (CarsCustomDialog.kt:58)");
                    }
                    String str5 = str4;
                    String str6 = paragraph;
                    EnumC46643c enumC46643c = buttonOrientation;
                    EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = buttonAttributes;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    interfaceC3048a2.mo12271u(-1012065615);
                    if (str5 != null && str5.length() != 0) {
                        if (str5 == null) {
                            str5 = "";
                        }
                        CarsCustomDialogKt.DialogHeading(str5, interfaceC3048a2, 0);
                        CarsCustomDialogKt.m279949VerticalSpacer8Feqmps(C18518c.f60317a.m48132D1(interfaceC3048a2, C18518c.f60318b), interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12262r();
                    CarsCustomDialogKt.DialogParagraph(str6, interfaceC3048a2, 0);
                    CarsCustomDialogKt.m279949VerticalSpacer8Feqmps(C18518c.f60317a.m48108A1(interfaceC3048a2, C18518c.f60318b), interfaceC3048a2, 0);
                    if (enumC46643c == EnumC46643c.f187443d) {
                        interfaceC3048a2.mo12271u(-1308852179);
                        CarsCustomDialogKt.VerticalDialogButtons(eGDSDialogButtonAttributesArr, interfaceC3048a2, 0);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(-1308767797);
                        CarsCustomDialogKt.HorizontalDialogButtons(eGDSDialogButtonAttributesArr, interfaceC3048a2, 0);
                        interfaceC3048a2.mo12262r();
                    }
                    interfaceC3048a2.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), 1, null), C3519q2.m15206a(Modifier.INSTANCE, "EGDSDialog"), false, EnumC7989c.f41016f, onDismiss, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3120 | (i16 & 57344), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str3 = str4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.c4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsCustomDialogKt.CarsCustomDialog$lambda$0(str3, paragraph, buttonOrientation, buttonAttributes, onDismiss, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarsCustomDialog$lambda$0(String str, String str2, EnumC46643c enumC46643c, EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarsCustomDialog(str, str2, enumC46643c, (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length), (Function0<Unit>) function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarsCustomDialog$lambda$1(String str, Function2 function2, EnumC46643c enumC46643c, EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarsCustomDialog(str, (Function2<? super InterfaceC3048a, ? super Integer, Unit>) function2, enumC46643c, (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length), (Function0<Unit>) function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarsCustomDialog$lambda$2(String str, C81400d c81400d, EnumC46643c enumC46643c, EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarsCustomDialog(str, c81400d, enumC46643c, (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length), (Function0<Unit>) function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final void DialogButton(final EGDSDialogButtonAttributes eGDSDialogButtonAttributes, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1378482371);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSDialogButtonAttributes) : interfaceC3048aMo12172C.mo12203Q(eGDSDialogButtonAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1378482371, i15, -1, "com.expedia.cars.components.DialogButton (CarsCustomDialog.kt:167)");
            }
            AbstractC82441k primary = eGDSDialogButtonAttributes.getIsPrimary() ? new AbstractC82441k.Primary(EnumC82438h.f340253g) : new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
            String label = eGDSDialogButtonAttributes.getLabel();
            interfaceC3048aMo12172C.mo12271u(-2082713412);
            boolean z14 = (i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(eGDSDialogButtonAttributes));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.u4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarsCustomDialogKt.DialogButton$lambda$10$lambda$9(eGDSDialogButtonAttributes);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(primary, (Function0) objMo12199O, modifier, null, label, null, false, false, false, null, interfaceC3048aMo12172C, (i15 << 3) & 896, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.v4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsCustomDialogKt.DialogButton$lambda$11(eGDSDialogButtonAttributes, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogButton$lambda$10$lambda$9(EGDSDialogButtonAttributes eGDSDialogButtonAttributes) {
        eGDSDialogButtonAttributes.m146903b().invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogButton$lambda$11(EGDSDialogButtonAttributes eGDSDialogButtonAttributes, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        DialogButton(eGDSDialogButtonAttributes, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DialogHeading(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1188554255);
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
                C3049b.m12472S(1188554255, i15, -1, "com.expedia.cars.components.DialogHeading (CarsCustomDialog.kt:211)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "dialogHeading");
            interfaceC3048aMo12172C.mo12271u(-367613993);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.l4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarsCustomDialogKt.DialogHeading$lambda$15$lambda$14((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
            long jM47183R6 = C18516a.f60310a.m47183R6(interfaceC3048aMo12172C, C18516a.f60311b);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, modifierM241498f, jM47183R6, C42774w.m134875e(c18518c.m48124C1(interfaceC3048aMo12172C, i16)), null, C57259a.m178523d(C18376R.integer.dialog__heading__font_weight, interfaceC3048aMo12172C, 0), abstractC7402nM63398a, 0L, null, null, C42774w.m134875e(c18518c.m48116B1(interfaceC3048aMo12172C, i16)), 0, false, 0, 0, null, null, interfaceC3048a2, i15 & 14, 0, 129936);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.m4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsCustomDialogKt.DialogHeading$lambda$16(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogHeading$lambda$15$lambda$14(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogHeading$lambda$16(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        DialogHeading(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DialogParagraph(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(886468771);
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
                C3049b.m12472S(886468771, i15, -1, "com.expedia.cars.components.DialogParagraph (CarsCustomDialog.kt:182)");
            }
            AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
            long jM47209S6 = C18516a.f60310a.m47209S6(interfaceC3048aMo12172C, C18516a.f60311b);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(Modifier.INSTANCE, "dialogParagraph"), jM47209S6, C42774w.m134875e(c18518c.m48148F1(interfaceC3048aMo12172C, i16)), null, C57259a.m178523d(C18376R.integer.dialog__paragraph__font_weight, interfaceC3048aMo12172C, 0), abstractC7402nM63398a, 0L, null, null, C42774w.m134875e(c18518c.m48140E1(interfaceC3048aMo12172C, i16)), 0, false, 0, 0, null, null, interfaceC3048a2, (i15 & 14) | 48, 0, 129936);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.d4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsCustomDialogKt.DialogParagraph$lambda$12(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogParagraph$lambda$12(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        DialogParagraph(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogParagraph$lambda$13(C81400d c81400d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        DialogParagraph(c81400d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HorizontalDialogButtons(final EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2119645786);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(eGDSDialogButtonAttributesArr) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2119645786, i15, -1, "com.expedia.cars.components.HorizontalDialogButtons (CarsCustomDialog.kt:136)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(758598832);
            int length = eGDSDialogButtonAttributesArr.length;
            int i16 = 0;
            int i17 = 0;
            while (i16 < length) {
                EGDSDialogButtonAttributes eGDSDialogButtonAttributes = eGDSDialogButtonAttributesArr[i16];
                int i18 = i17 + 1;
                interfaceC3048aMo12172C.mo12271u(758600219);
                if (i17 > 0) {
                    C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48513z1(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                DialogButton(eGDSDialogButtonAttributes, c2038p1.mo7511a(Modifier.INSTANCE, 1.0f, true), interfaceC3048aMo12172C, EGDSDialogButtonAttributes.f187439d);
                i16++;
                i17 = i18;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.t4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsCustomDialogKt.HorizontalDialogButtons$lambda$5(eGDSDialogButtonAttributesArr, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalDialogButtons$lambda$5(EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        HorizontalDialogButtons(eGDSDialogButtonAttributesArr, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void PreviewCustomParagraphDialog(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1288895745);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1288895745, i14, -1, "com.expedia.cars.components.PreviewCustomParagraphDialog (CarsCustomDialog.kt:262)");
            }
            Function2<InterfaceC3048a, Integer, Unit> function2M279951getLambda1$cars_release = ComposableSingletons$CarsCustomDialogKt.INSTANCE.m279951getLambda1$cars_release();
            EnumC46643c enumC46643c = EnumC46643c.f187444e;
            interfaceC3048aMo12172C.mo12271u(-833760721);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.p4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes("YES", false, (Function0) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-833756593);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.q4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes("NO", false, (Function0) objMo12199O2)};
            interfaceC3048aMo12172C.mo12271u(-833755980);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.cars.components.r4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            CarsCustomDialog("Dialog heading", function2M279951getLambda1$cars_release, enumC46643c, eGDSDialogButtonAttributesArr, (Function0<Unit>) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 25014, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.s4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsCustomDialogKt.PreviewCustomParagraphDialog$lambda$27(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewCustomParagraphDialog$lambda$27(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PreviewCustomParagraphDialog(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void PreviewCustomParagraphDialogWithoutHeading(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1197755707);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1197755707, i14, -1, "com.expedia.cars.components.PreviewCustomParagraphDialogWithoutHeading (CarsCustomDialog.kt:292)");
            }
            EnumC46643c enumC46643c = EnumC46643c.f187444e;
            interfaceC3048aMo12172C.mo12271u(1193282313);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.f4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes("YES", false, (Function0) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(1193286953);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.g4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes("NO", false, (Function0) objMo12199O2)};
            interfaceC3048aMo12172C.mo12271u(1193287726);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.cars.components.h4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            CarsCustomDialog((String) null, "Lorem ipsum dolor sit amet, consectetur adipiscing elit", enumC46643c, eGDSDialogButtonAttributesArr, (Function0<Unit>) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 25008, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.i4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsCustomDialogKt.PreviewCustomParagraphDialogWithoutHeading$lambda$34(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewCustomParagraphDialogWithoutHeading$lambda$34(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PreviewCustomParagraphDialogWithoutHeading(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void PreviewDialog(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(278830152);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(278830152, i14, -1, "com.expedia.cars.components.PreviewDialog (CarsCustomDialog.kt:234)");
            }
            C81400d.a aVar = new C81400d.a(0, 1, null);
            aVar.m257448g("Lorem ipsum dolor sit amet, consectetur adipiscing elit,");
            aVar.m257448g("\n");
            int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, FontWeight.INSTANCE.m31075a(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
            try {
                aVar.m257448g("sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.");
                Unit unit = Unit.f159932a;
                aVar.m257453l(iM257456o);
                aVar.m257448g("Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi");
                C21575f.m63402a(0, 0, C76975c.m241308e(-954898339, true, new C132171(aVar.m257458q()), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 384, 3);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            } catch (Throwable th4) {
                aVar.m257453l(iM257456o);
                throw th4;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.n4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsCustomDialogKt.PreviewDialog$lambda$20(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewDialog$lambda$20(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PreviewDialog(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VerticalDialogButtons(final EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1790199352);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(eGDSDialogButtonAttributesArr) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1790199352, i15, -1, "com.expedia.cars.components.VerticalDialogButtons (CarsCustomDialog.kt:152)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            interfaceC3048aMo12172C.mo12271u(568772491);
            int length = eGDSDialogButtonAttributesArr.length;
            int i16 = 0;
            int i17 = 0;
            while (i16 < length) {
                EGDSDialogButtonAttributes eGDSDialogButtonAttributes = eGDSDialogButtonAttributesArr[i16];
                int i18 = i17 + 1;
                interfaceC3048aMo12172C.mo12271u(568773887);
                if (i17 > 0) {
                    m279949VerticalSpacer8Feqmps(C18518c.f60317a.m48513z1(interfaceC3048aMo12172C, C18518c.f60318b), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                DialogButton(eGDSDialogButtonAttributes, C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, EGDSDialogButtonAttributes.f187439d | 48);
                i16++;
                i17 = i18;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.j4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsCustomDialogKt.VerticalDialogButtons$lambda$8(eGDSDialogButtonAttributesArr, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerticalDialogButtons$lambda$8(EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        VerticalDialogButtons(eGDSDialogButtonAttributesArr, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: VerticalSpacer-8Feqmps, reason: not valid java name */
    public static final void m279949VerticalSpacer8Feqmps(final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-698044922);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-698044922, i15, -1, "com.expedia.cars.components.VerticalSpacer (CarsCustomDialog.kt:226)");
            }
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, f14), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.k4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsCustomDialogKt.VerticalSpacer_8Feqmps$lambda$17(f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerticalSpacer_8Feqmps$lambda$17(float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m279949VerticalSpacer8Feqmps(f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CarsCustomDialog(java.lang.String r16, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r17, @org.jetbrains.annotations.NotNull final mc3.EnumC46643c r18, @org.jetbrains.annotations.NotNull final mc3.EGDSDialogButtonAttributes[] r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.CarsCustomDialogKt.CarsCustomDialog(java.lang.String, kotlin.jvm.functions.Function2, mc3.c, mc3.b[], kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DialogParagraph(final C81400d c81400d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(365978107);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(c81400d) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(365978107, i15, -1, "com.expedia.cars.components.DialogParagraph (CarsCustomDialog.kt:196)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "dialogParagraph");
            AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
            long jM47209S6 = C18516a.f60310a.m47209S6(interfaceC3048aMo12172C, C18516a.f60311b);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10604c(c81400d, modifierM15206a, jM47209S6, C42774w.m134875e(c18518c.m48148F1(interfaceC3048aMo12172C, i16)), null, C57259a.m178523d(C18376R.integer.dialog__paragraph__font_weight, interfaceC3048aMo12172C, 0), abstractC7402nM63398a, 0L, null, null, C42774w.m134875e(c18518c.m48140E1(interfaceC3048aMo12172C, i16)), 0, false, 0, 0, null, null, null, interfaceC3048a2, (i15 & 14) | 48, 0, 261008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.w4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsCustomDialogKt.DialogParagraph$lambda$13(c81400d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void CarsCustomDialog(String str, @NotNull final C81400d paragraph, @NotNull final EnumC46643c buttonOrientation, @NotNull final EGDSDialogButtonAttributes[] buttonAttributes, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        String str2;
        int i16;
        final String str3;
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(buttonOrientation, "buttonOrientation");
        Intrinsics.checkNotNullParameter(buttonAttributes, "buttonAttributes");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1951630404);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            str2 = str;
        } else if ((i14 & 6) == 0) {
            str2 = str;
            i16 = (interfaceC3048aMo12172C.mo12268t(str2) ? 4 : 2) | i14;
        } else {
            str2 = str;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(paragraph) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(buttonOrientation) ? 256 : 128;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        interfaceC3048aMo12172C.mo12209T(749682235, Integer.valueOf(buttonAttributes.length));
        for (EGDSDialogButtonAttributes eGDSDialogButtonAttributes : buttonAttributes) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSDialogButtonAttributes) : interfaceC3048aMo12172C.mo12203Q(eGDSDialogButtonAttributes) ? 2048 : 0;
        }
        interfaceC3048aMo12172C.mo12219Y();
        if ((i16 & 7168) == 0) {
            i16 |= 1024;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str2;
        } else {
            final String str4 = i17 != 0 ? null : str2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1951630404, i16, -1, "com.expedia.cars.components.CarsCustomDialog (CarsCustomDialog.kt:112)");
            }
            C87005e.m273033a(new AbstractC7990d.c(false, C76975c.m241308e(1657434544, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.CarsCustomDialogKt.CarsCustomDialog.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                    if ((i18 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1657434544, i18, -1, "com.expedia.cars.components.CarsCustomDialog.<anonymous> (CarsCustomDialog.kt:118)");
                    }
                    String str5 = str4;
                    C81400d c81400d = paragraph;
                    EnumC46643c enumC46643c = buttonOrientation;
                    EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = buttonAttributes;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    interfaceC3048a2.mo12271u(-1011995151);
                    if (str5 != null && str5.length() != 0) {
                        if (str5 == null) {
                            str5 = "";
                        }
                        CarsCustomDialogKt.DialogHeading(str5, interfaceC3048a2, 0);
                        CarsCustomDialogKt.m279949VerticalSpacer8Feqmps(C18518c.f60317a.m48132D1(interfaceC3048a2, C18518c.f60318b), interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12262r();
                    CarsCustomDialogKt.DialogParagraph(c81400d, interfaceC3048a2, 0);
                    CarsCustomDialogKt.m279949VerticalSpacer8Feqmps(C18518c.f60317a.m48108A1(interfaceC3048a2, C18518c.f60318b), interfaceC3048a2, 0);
                    if (enumC46643c == EnumC46643c.f187443d) {
                        interfaceC3048a2.mo12271u(-1306667795);
                        CarsCustomDialogKt.VerticalDialogButtons(eGDSDialogButtonAttributesArr, interfaceC3048a2, 0);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(-1306583413);
                        CarsCustomDialogKt.HorizontalDialogButtons(eGDSDialogButtonAttributesArr, interfaceC3048a2, 0);
                        interfaceC3048a2.mo12262r();
                    }
                    interfaceC3048a2.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), 1, null), C3519q2.m15206a(Modifier.INSTANCE, "EGDSDialog"), false, EnumC7989c.f41016f, onDismiss, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3120 | (i16 & 57344), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str3 = str4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.e4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsCustomDialogKt.CarsCustomDialog$lambda$2(str3, paragraph, buttonOrientation, buttonAttributes, onDismiss, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

package com.expedia.cars.components;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarsDialog;
import tl.DialogContentCarPhrase;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import za3.C87006f;

/* compiled from: MoreCarsBottomSheetComponent.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a3\u0010\u000b\u001a\u00020\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000f\u001a\u00020\u00042\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ltl/t7;", "dialog", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "onClick", "MoreCarsBottomSheetComponent", "(Ltl/t7;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Ltl/t7$d;", "buttonsList", "footerButtonBottomSheet", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ltl/t7$b;", "dialogBody", "CustomParagraphBottomSheet", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MoreCarsBottomSheetComponentKt {
    public static final void CustomParagraphBottomSheet(final List<CarsDialog.Body> list, InterfaceC3048a interfaceC3048a, final int i14) {
        boolean z14;
        String value;
        String text;
        String text2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(805228830);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(805228830, i15, -1, "com.expedia.cars.components.CustomParagraphBottomSheet (MoreCarsBottomSheetComponent.kt:79)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "dialogParagraph");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(494784380);
            if (list != null) {
                int i16 = 0;
                for (Object obj : list) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    CarsDialog.Body body = (CarsDialog.Body) obj;
                    interfaceC3048aMo12172C.mo12271u(494786054);
                    DialogContentCarPhrase.OnCarPhraseText onCarPhraseText = body.getTitle().getDialogContentCarPhrase().getOnCarPhraseText();
                    String text3 = onCarPhraseText != null ? onCarPhraseText.getText() : null;
                    if (text3 == null || text3.length() == 0) {
                        z14 = false;
                    } else {
                        DialogContentCarPhrase.OnCarPhraseText onCarPhraseText2 = body.getTitle().getDialogContentCarPhrase().getOnCarPhraseText();
                        if (onCarPhraseText2 == null || (text2 = onCarPhraseText2.getText()) == null) {
                            text2 = "";
                        }
                        C18465v0.m46468a(text2, new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 60);
                        z14 = true;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(494805035);
                    for (CarsDialog.Body1 body1 : body.m230357a()) {
                        DialogContentCarPhrase.OnCarPhraseText onCarPhraseText3 = body1.getDialogContentCarPhrase().getOnCarPhraseText();
                        String text4 = onCarPhraseText3 != null ? onCarPhraseText3.getText() : null;
                        if (text4 == null || text4.length() == 0) {
                            DialogContentCarPhrase.OnCarsRichText onCarsRichText = body1.getDialogContentCarPhrase().getOnCarsRichText();
                            String value2 = onCarsRichText != null ? onCarsRichText.getValue() : null;
                            if (value2 == null || value2.length() == 0) {
                                interfaceC3048aMo12172C.mo12271u(-1656659426);
                                interfaceC3048aMo12172C.mo12262r();
                            } else {
                                interfaceC3048aMo12172C.mo12271u(-1657028047);
                                DialogContentCarPhrase.OnCarsRichText onCarsRichText2 = body1.getDialogContentCarPhrase().getOnCarsRichText();
                                if (onCarsRichText2 == null || (value = onCarsRichText2.getValue()) == null) {
                                    value = "";
                                }
                                C18465v0.m46468a(value, new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                                interfaceC3048aMo12172C.mo12262r();
                            }
                        } else {
                            interfaceC3048aMo12172C.mo12271u(-1657498131);
                            DialogContentCarPhrase.OnCarPhraseText onCarPhraseText4 = body1.getDialogContentCarPhrase().getOnCarPhraseText();
                            if (onCarPhraseText4 == null || (text = onCarPhraseText4.getText()) == null) {
                                text = "";
                            }
                            C18465v0.m46468a(text, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                            interfaceC3048aMo12172C.mo12262r();
                        }
                        z14 = true;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(494838465);
                    if (z14 && i16 != list.size() - 1) {
                        C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i16 = i17;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.za
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return MoreCarsBottomSheetComponentKt.CustomParagraphBottomSheet$lambda$12(list, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomParagraphBottomSheet$lambda$12(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CustomParagraphBottomSheet(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void MoreCarsBottomSheetComponent(@NotNull final CarsDialog dialog, @NotNull final Function1<? super CarSearchResultsEvent, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1257517074);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(dialog) : interfaceC3048aMo12172C.mo12203Q(dialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1257517074, i15, -1, "com.expedia.cars.components.MoreCarsBottomSheetComponent (MoreCarsBottomSheetComponent.kt:28)");
            }
            String title = dialog.getTitle();
            String string = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getString(C10001R.string.close_dialog);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            interfaceC3048aMo12172C.mo12271u(335389967);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.ab
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MoreCarsBottomSheetComponentKt.MoreCarsBottomSheetComponent$lambda$2$lambda$1$lambda$0(onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273044b(null, null, null, new AbstractC7990d.e(title, (Function0) objMo12199O, string, null, null, null, false, C76975c.m241308e(-1220560417, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.MoreCarsBottomSheetComponentKt$MoreCarsBottomSheetComponent$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1220560417, i16, -1, "com.expedia.cars.components.MoreCarsBottomSheetComponent.<anonymous>.<anonymous> (MoreCarsBottomSheetComponent.kt:39)");
                    }
                    CarsDialog carsDialog = dialog;
                    Function1<CarSearchResultsEvent, Unit> function1 = onClick;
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
                    CarsDialog.Content content = carsDialog.getContent();
                    MoreCarsBottomSheetComponentKt.CustomParagraphBottomSheet(content != null ? content.m230360a() : null, interfaceC3048a2, 0);
                    CarsDialog.Content content2 = carsDialog.getContent();
                    MoreCarsBottomSheetComponentKt.footerButtonBottomSheet(content2 != null ? content2.m230361b() : null, function1, interfaceC3048a2, 0);
                    interfaceC3048a2.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), Constants.SWIPE_MIN_DISTANCE, null), true, false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 221184, 7);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.bb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MoreCarsBottomSheetComponentKt.MoreCarsBottomSheetComponent$lambda$3(dialog, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreCarsBottomSheetComponent$lambda$2$lambda$1$lambda$0(Function1 function1) {
        function1.invoke(new CarSearchResultsEvent.MoreCarsDialog(false, null, 2, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreCarsBottomSheetComponent$lambda$3(CarsDialog carsDialog, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        MoreCarsBottomSheetComponent(carsDialog, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void footerButtonBottomSheet(final List<CarsDialog.Footer> list, @NotNull final Function1<? super CarSearchResultsEvent, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(884661207);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(884661207, i15, -1, "com.expedia.cars.components.footerButtonBottomSheet (MoreCarsBottomSheetComponent.kt:54)");
            }
            CarsDialog.Footer footer = list != null ? (CarsDialog.Footer) CollectionsKt.firstOrNull(list) : null;
            if (footer != null) {
                DialogContentCarPhrase.OnCarActionableItem onCarActionableItem = footer.getDialogContentCarPhrase().getOnCarActionableItem();
                final CarActionableItem carActionableItem = onCarActionableItem != null ? onCarActionableItem.getCarActionableItem() : null;
                interfaceC3048aMo12172C.mo12271u(-326822977);
                if (carActionableItem != null) {
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340254h), AbstractC82436f.d.f340245d, carActionableItem.getText(), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
                    Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                    interfaceC3048aMo12172C.mo12271u(1247309985);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(carActionableItem) | ((i15 & 112) == 32);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: com.expedia.cars.components.xa
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MoreCarsBottomSheetComponentKt.footerButtonBottomSheet$lambda$7$lambda$6$lambda$5$lambda$4(onClick, carActionableItem);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7352o, null, interfaceC3048aMo12172C, 0, 8);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.ya
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MoreCarsBottomSheetComponentKt.footerButtonBottomSheet$lambda$8(list, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit footerButtonBottomSheet$lambda$7$lambda$6$lambda$5$lambda$4(Function1 function1, CarActionableItem carActionableItem) {
        function1.invoke(new CarSearchResultsEvent.MoreCarsDialog(false, null, 2, null));
        CarAction carAction = carActionableItem.getAction().getCarAction();
        CarActionableItem.Url url = carActionableItem.getUrl();
        function1.invoke(new CarSearchResultsEvent.HandleAction(carAction, url != null ? url.getValue() : null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit footerButtonBottomSheet$lambda$8(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        footerButtonBottomSheet(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

package com.expedia.cars.components;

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
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarsDialog;
import tl.DialogContentCarPhrase;

/* compiled from: MoreCarsDialogComponent.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a9\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\u00042\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ltl/t7;", "dialog", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "onClick", "MoreCarsDialogComponent", "(Ltl/t7;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Ltl/t7$d;", "buttonsList", "", "Lmc3/b;", "getButtons", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)[Lmc3/b;", "Ltl/t7$b;", "dialogBody", "CustomParagraph", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MoreCarsDialogComponentKt {
    public static final void CustomParagraph(final List<CarsDialog.Body> list, InterfaceC3048a interfaceC3048a, final int i14) {
        String value;
        String text;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1773161348);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1773161348, i15, -1, "com.expedia.cars.components.CustomParagraph (MoreCarsDialogComponent.kt:62)");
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
            interfaceC3048aMo12172C.mo12271u(352643510);
            if (list != null) {
                int i16 = 0;
                for (Object obj : list) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    interfaceC3048aMo12172C.mo12271u(352646898);
                    boolean z14 = false;
                    for (CarsDialog.Body1 body1 : ((CarsDialog.Body) obj).m230357a()) {
                        DialogContentCarPhrase.OnCarPhraseText onCarPhraseText = body1.getDialogContentCarPhrase().getOnCarPhraseText();
                        String text2 = onCarPhraseText != null ? onCarPhraseText.getText() : null;
                        if (text2 == null || text2.length() == 0) {
                            DialogContentCarPhrase.OnCarsRichText onCarsRichText = body1.getDialogContentCarPhrase().getOnCarsRichText();
                            String value2 = onCarsRichText != null ? onCarsRichText.getValue() : null;
                            if (value2 == null || value2.length() == 0) {
                                interfaceC3048aMo12172C.mo12271u(-1254147592);
                                interfaceC3048aMo12172C.mo12262r();
                            } else {
                                interfaceC3048aMo12172C.mo12271u(-1254516213);
                                DialogContentCarPhrase.OnCarsRichText onCarsRichText2 = body1.getDialogContentCarPhrase().getOnCarsRichText();
                                if (onCarsRichText2 == null || (value = onCarsRichText2.getValue()) == null) {
                                    value = "";
                                }
                                C18465v0.m46468a(value, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 60);
                                interfaceC3048aMo12172C.mo12262r();
                            }
                        } else {
                            interfaceC3048aMo12172C.mo12271u(-1254987289);
                            DialogContentCarPhrase.OnCarPhraseText onCarPhraseText2 = body1.getDialogContentCarPhrase().getOnCarPhraseText();
                            if (onCarPhraseText2 == null || (text = onCarPhraseText2.getText()) == null) {
                                text = "";
                            }
                            C18465v0.m46468a(text, new AbstractC52073a.d(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 60);
                            interfaceC3048aMo12172C.mo12262r();
                        }
                        z14 = true;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(352680359);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.fb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return MoreCarsDialogComponentKt.CustomParagraph$lambda$10(list, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomParagraph$lambda$10(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CustomParagraph(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void MoreCarsDialogComponent(@NotNull final CarsDialog dialog, @NotNull final Function1<? super CarSearchResultsEvent, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(47740330);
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
                C3049b.m12472S(47740330, i15, -1, "com.expedia.cars.components.MoreCarsDialogComponent (MoreCarsDialogComponent.kt:22)");
            }
            String title = dialog.getTitle();
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1901288485, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.MoreCarsDialogComponentKt$MoreCarsDialogComponent$1$1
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
                        C3049b.m12472S(-1901288485, i16, -1, "com.expedia.cars.components.MoreCarsDialogComponent.<anonymous>.<anonymous> (MoreCarsDialogComponent.kt:27)");
                    }
                    CarsDialog.Content content = dialog.getContent();
                    MoreCarsDialogComponentKt.CustomParagraph(content != null ? content.m230360a() : null, interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54);
            EnumC46643c enumC46643c = EnumC46643c.f187444e;
            CarsDialog.Content content = dialog.getContent();
            EGDSDialogButtonAttributes[] buttons = getButtons(content != null ? content.m230361b() : null, onClick);
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) Arrays.copyOf(buttons, buttons.length);
            interfaceC3048aMo12172C.mo12271u(1651972967);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.cb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MoreCarsDialogComponentKt.MoreCarsDialogComponent$lambda$2$lambda$1$lambda$0(onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            CarsCustomDialogKt.CarsCustomDialog(title, interfaceC76973aM241308e, enumC46643c, eGDSDialogButtonAttributesArr, (Function0<Unit>) objMo12199O, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 432, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.db
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MoreCarsDialogComponentKt.MoreCarsDialogComponent$lambda$3(dialog, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreCarsDialogComponent$lambda$2$lambda$1$lambda$0(Function1 function1) {
        function1.invoke(new CarSearchResultsEvent.MoreCarsDialog(false, null, 2, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoreCarsDialogComponent$lambda$3(CarsDialog carsDialog, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MoreCarsDialogComponent(carsDialog, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public static final EGDSDialogButtonAttributes[] getButtons(List<CarsDialog.Footer> list, @NotNull final Function1<? super CarSearchResultsEvent, Unit> onClick) {
        final CarActionableItem carActionableItem;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                DialogContentCarPhrase.OnCarActionableItem onCarActionableItem = ((CarsDialog.Footer) it.next()).getDialogContentCarPhrase().getOnCarActionableItem();
                if (onCarActionableItem != null && (carActionableItem = onCarActionableItem.getCarActionableItem()) != null) {
                    arrayList.add(new EGDSDialogButtonAttributes(carActionableItem.getText(), false, new Function0() { // from class: com.expedia.cars.components.eb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MoreCarsDialogComponentKt.getButtons$lambda$6$lambda$5$lambda$4(onClick, carActionableItem);
                        }
                    }));
                }
            }
        }
        return (EGDSDialogButtonAttributes[]) arrayList.toArray(new EGDSDialogButtonAttributes[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getButtons$lambda$6$lambda$5$lambda$4(Function1 function1, CarActionableItem carActionableItem) {
        function1.invoke(new CarSearchResultsEvent.MoreCarsDialog(false, null, 2, null));
        CarAction carAction = carActionableItem.getAction().getCarAction();
        CarActionableItem.Url url = carActionableItem.getUrl();
        function1.invoke(new CarSearchResultsEvent.HandleAction(carAction, url != null ? url.getValue() : null));
        return Unit.f159932a;
    }
}

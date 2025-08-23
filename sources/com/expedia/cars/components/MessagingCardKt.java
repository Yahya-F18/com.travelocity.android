package com.expedia.cars.components;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.components.mockData.MockCarMessagingCard;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarMessagingCard;
import com.expedia.cars.data.details.CardTitle;
import com.expedia.cars.data.details.CommonDialog;
import com.expedia.cars.data.details.Icon;
import com.expedia.cars.data.details.Image;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.jacoco.NoTestCoverageGenerated;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarMessagingCardTestingTags;
import com.expedia.cars.utils.ResourceExtensionsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tc3.AbstractC72106j;
import tc3.EnumC72099c;
import tc3.EnumC72105i;

/* compiled from: MessagingCard.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a5\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aA\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u001a\u001a\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/cars/data/details/CarMessagingCard;", "messagingCard", "Lkotlin/Function1;", "Lcom/expedia/cars/detail/CarDetailEvents;", "", "onClick", "MessagingCard", "(Lcom/expedia/cars/data/details/CarMessagingCard;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "MessagingCardContent", "(Landroidx/compose/ui/Modifier;Lcom/expedia/cars/data/details/CarMessagingCard;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "mark", "Lcom/expedia/cars/data/details/Icon;", IconElement.JSON_PROPERTY_ICON, "illustrationUrl", "Lcom/expedia/cars/data/details/Image;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "PopulateMessagingCardImage", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lcom/expedia/cars/data/details/Icon;Ljava/lang/String;Lcom/expedia/cars/data/details/Image;Landroidx/compose/runtime/a;II)V", "", "Lcom/expedia/cars/data/details/CarActionableItem;", OTUXParamsKeys.OT_UX_LINKS, "Lcom/expedia/cars/data/details/CommonDialog;", "dialog", "HandleLinks", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/expedia/cars/data/details/CommonDialog;Landroidx/compose/runtime/a;I)V", "CarMessagingCardPreview", "(Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MessagingCardKt {
    @NoTestCoverageGenerated
    public static final void CarMessagingCardPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1983969998);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1983969998, i14, -1, "com.expedia.cars.components.CarMessagingCardPreview (MessagingCard.kt:211)");
            }
            CarMessagingCard carMessagingCardCarMessagingCard$default = MockCarMessagingCard.carMessagingCard$default(MockCarMessagingCard.INSTANCE, null, null, null, 7, null);
            interfaceC3048aMo12172C.mo12271u(48865850);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.sa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MessagingCardKt.CarMessagingCardPreview$lambda$22$lambda$21((CarDetailEvents) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            MessagingCard(carMessagingCardCarMessagingCard$default, (Function1) objMo12199O, interfaceC3048aMo12172C, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.ta
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MessagingCardKt.CarMessagingCardPreview$lambda$23(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarMessagingCardPreview$lambda$22$lambda$21(CarDetailEvents it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarMessagingCardPreview$lambda$23(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarMessagingCardPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void HandleLinks(@NotNull final List<CarActionableItem> links, @NotNull final Function1<? super CarDetailEvents, Unit> onClick, final CommonDialog commonDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1841969999);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(links) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(commonDialog) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1841969999, i16, -1, "com.expedia.cars.components.HandleLinks (MessagingCard.kt:182)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), CarMessagingCardTestingTags.CAR_MESSAGING_CARD_ACTION);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-372053200);
            for (final CarActionableItem carActionableItem : CollectionsKt.m123336i1(links, 2)) {
                final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                AbstractC72106j.c cVar = new AbstractC72106j.c(carActionableItem.getText(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, EnumC72099c.f289051e, 124, null);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(1114447724);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(carActionableItem);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.components.ma
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MessagingCardKt.HandleLinks$lambda$19$lambda$18$lambda$15$lambda$14(carActionableItem, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(companion2, false, (Function1) objMo12199O, 1, null);
                interfaceC3048aMo12172C.mo12271u(1114452265);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(carActionableItem) | ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(commonDialog) | interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.oa
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MessagingCardKt.HandleLinks$lambda$19$lambda$18$lambda$17$lambda$16(onClick, carActionableItem, commonDialog, context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM241498f, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.pa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MessagingCardKt.HandleLinks$lambda$20(links, onClick, commonDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleLinks$lambda$19$lambda$18$lambda$15$lambda$14(CarActionableItem carActionableItem, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = carActionableItem.getAction().getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit HandleLinks$lambda$19$lambda$18$lambda$17$lambda$16(Function1 function1, CarActionableItem carActionableItem, CommonDialog commonDialog, Context context) {
        Action action = carActionableItem.getAction();
        if (commonDialog == null) {
            commonDialog = context;
        }
        function1.invoke(new CarDetailEvents.HandleAction(action, commonDialog));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleLinks$lambda$20(List list, Function1 function1, CommonDialog commonDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        HandleLinks(list, function1, commonDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void MessagingCard(@NotNull final CarMessagingCard messagingCard, @NotNull final Function1<? super CarDetailEvents, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(messagingCard, "messagingCard");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-443915279);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(messagingCard) ? 4 : 2) | i14;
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
                C3049b.m12472S(-443915279, i15, -1, "com.expedia.cars.components.MessagingCard (MessagingCard.kt:54)");
            }
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(-182271371, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.MessagingCardKt.MessagingCard.1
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
                        C3049b.m12472S(-182271371, i16, -1, "com.expedia.cars.components.MessagingCard.<anonymous> (MessagingCard.kt:60)");
                    }
                    MessagingCardKt.MessagingCardContent(null, messagingCard, onClick, interfaceC3048a2, 0, 1);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(709316678);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.qa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MessagingCardKt.MessagingCard$lambda$1$lambda$0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, C3519q2.m15206a(C77028m.m241497e(modifierM7573h, true, (Function1) objMo12199O), CarMessagingCardTestingTags.CAR_MESSAGING_CARD), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.ra
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MessagingCardKt.MessagingCard$lambda$2(messagingCard, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessagingCard$lambda$1$lambda$0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessagingCard$lambda$2(CarMessagingCard carMessagingCard, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MessagingCard(carMessagingCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void MessagingCardContent(Modifier modifier, @NotNull final CarMessagingCard messagingCard, @NotNull final Function1<? super CarDetailEvents, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        boolean z14;
        Modifier modifier3;
        int i17;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(messagingCard, "messagingCard");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1245571283);
        int i18 = i15 & 1;
        if (i18 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(messagingCard) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        int i19 = i16;
        if ((i19 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier5 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1245571283, i19, -1, "com.expedia.cars.components.MessagingCardContent (MessagingCard.kt:73)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier5, CarMessagingCardTestingTags.CAR_MESSAGING_CARD_CONTENT);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i24)), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            Icon icon = messagingCard.getIcon();
            String illustrationURL = messagingCard.getIllustrationURL();
            String mark = messagingCard.getMark();
            Image image = messagingCard.getImage();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM7587v = C2043r1.m7587v(companion3, c18518c.m48354f2(interfaceC3048aMo12172C, i24));
            interfaceC3048a2 = interfaceC3048aMo12172C;
            PopulateMessagingCardImage(modifierM7587v, mark, icon, illustrationURL, image, interfaceC3048a2, 0, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a2, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, companion3);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            CardTitle cardTitle = messagingCard.getCardTitle();
            final String value = cardTitle != null ? cardTitle.getValue() : null;
            interfaceC3048a2.mo12271u(1361133819);
            if (value == null) {
                modifier3 = modifier5;
                i17 = 1;
                z14 = false;
            } else {
                String style = messagingCard.getCardTitle().getStyle();
                if (style == null) {
                    style = "NORMAL";
                }
                AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.valueOf(style), null, 0, null, 14, null);
                interfaceC3048a2.mo12271u(2083791536);
                boolean zMo12268t = interfaceC3048a2.mo12268t(value);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.components.va
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MessagingCardKt.m42433xe200ad65(value, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                z14 = false;
                modifier3 = modifier5;
                i17 = 1;
                C18465v0.m46468a(value, cVar, C3519q2.m15206a(C77028m.m241498f(companion3, false, (Function1) objMo12199O, 1, null), CarMessagingCardTestingTags.CAR_MESSAGING_CARD_TITLE), 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048a2 = interfaceC3048a2;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(1361153860);
            for (final String str : messagingCard.getCardDescriptions()) {
                interfaceC3048a2.mo12271u(1361155520);
                if (str != null) {
                    AbstractC52073a.c cVar2 = new AbstractC52073a.c(null, null, 0, null, 15, null);
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    interfaceC3048a2.mo12271u(2058077521);
                    boolean zMo12268t2 = interfaceC3048a2.mo12268t(str);
                    Object objMo12199O2 = interfaceC3048a2.mo12199O();
                    if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.wa
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MessagingCardKt.m42434xa2ee1bf4(str, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a2.mo12262r();
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                    C18465v0.m46468a(str, cVar2, C3519q2.m15206a(C77028m.m241498f(companion4, z14, (Function1) objMo12199O2, i17, null), CarMessagingCardTestingTags.CAR_MESSAGING_CARD_DESCRIPTION), 0, 0, null, interfaceC3048a3, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048a2 = interfaceC3048a3;
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(1361170897);
            if (!messagingCard.getLinks().isEmpty()) {
                HandleLinks(messagingCard.getLinks(), onClick, messagingCard.getDialog(), interfaceC3048a2, (i19 >> 3) & 112);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.na
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MessagingCardKt.MessagingCardContent$lambda$12(modifier4, messagingCard, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: MessagingCardContent$lambda$11$lambda$10$lambda$5$lambda$4$lambda$3 */
    public static final Unit m42433xe200ad65(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: MessagingCardContent$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6 */
    public static final Unit m42434xa2ee1bf4(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessagingCardContent$lambda$12(Modifier modifier, CarMessagingCard carMessagingCard, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MessagingCardContent(modifier, carMessagingCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void PopulateMessagingCardImage(Modifier modifier, final String str, final Icon icon, final String str2, final Image image, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        String token;
        final Modifier modifier4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1694012796);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(icon) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(image) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1694012796, i16, -1, "com.expedia.cars.components.PopulateMessagingCardImage (MessagingCard.kt:136)");
            }
            if (image != null) {
                interfaceC3048aMo12172C.mo12271u(1020889698);
                C18399a0.m45666b(new AbstractC62206h.Remote(image.getUrl(), false, null, false, 14, null), C3519q2.m15206a(modifier5, CarMessagingCardTestingTags.CAR_MESSAGING_CARD_IMAGE), image.getDescription(), null, EnumC62199a.f247569f, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 24576, 0, 8168);
                interfaceC3048aMo12172C.mo12262r();
                modifier3 = modifier5;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else if (str2 == null || StringsKt.m130339n0(str2)) {
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                if (str == null || str.length() == 0) {
                    modifier3 = modifier5;
                    if (icon == null || (token = icon.getToken()) == null || token.length() <= 0) {
                        interfaceC3048aMo12172C.mo12271u(1022458081);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(1021836128);
                        interfaceC3048aMo12172C.mo12271u(-1768152473);
                        Modifier modifierM7348k = Intrinsics.m123810e(icon.getWithBackground(), Boolean.TRUE) ? C1998d1.m7348k(C1882e.m6777c(modifier3, C18516a.f60310a.m47374Yf(interfaceC3048aMo12172C, C18516a.f60311b), C2329e.m8723g()), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)) : modifier3;
                        interfaceC3048aMo12172C.mo12262r();
                        C18470y.m46500a(ResourceExtensionsKt.toLocalResId(icon.getToken(), null, C18515R.drawable.icon__image, interfaceC3048aMo12172C, 0, 1), EnumC59867a.f237977h, C3519q2.m15206a(modifierM7348k, CarMessagingCardTestingTags.CAR_MESSAGING_CARD_ICON), icon.getDescription(), null, interfaceC3048aMo12172C, 48, 16);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1768163346);
                    modifier3 = modifier5;
                    C18430g0.m45932a(ResourceExtensionsKt.toLocalResId(str, CarConstants.KEY_MARK, C18515R.drawable.mark__mod, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 48, 0), C3519q2.m15206a(modifier3, CarMessagingCardTestingTags.CAR_MESSAGING_CARD_MARK), null, interfaceC3048aMo12172C, 0, 4);
                    interfaceC3048aMo12172C.mo12262r();
                }
            } else {
                interfaceC3048aMo12172C.mo12271u(1021223816);
                Intrinsics.m123812g(str2);
                C18399a0.m45666b(new AbstractC62206h.Remote(str2, false, null, false, 14, null), C3519q2.m15206a(modifier5, CarMessagingCardTestingTags.CAR_MESSAGING_CARD_ILLUSTRATION), null, null, EnumC62199a.f247572i, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 24576, 0, 8172);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
                modifier3 = modifier5;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.ua
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MessagingCardKt.PopulateMessagingCardImage$lambda$13(modifier4, str, icon, str2, image, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopulateMessagingCardImage$lambda$13(Modifier modifier, String str, Icon icon, String str2, Image image, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PopulateMessagingCardImage(modifier, str, icon, str2, image, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

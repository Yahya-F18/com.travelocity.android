package com.expedia.flights.rateDetails.insurtechshopping;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.rateDetails.template.AbstractBlockComposer;
import com.expedia.flights.rateDetails.template.Block;
import com.expediagroup.egds.tokens.C18518c;
import hz2.C33416e;
import java.util.Map;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m92.InsurtechShoppingResponseModel;
import md0.ContextInput;
import md0.InsurTechComponentPlacementContextInput;
import md0.InsurTechComponentPlacementInput;
import md0.InsurtechShoppingCriteriaInput;
import md0.vv1;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import y82.C85055q2;

/* compiled from: InsurtechShoppingCardComposer.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JG\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0015¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00022\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingCardComposer;", "Lcom/expedia/flights/rateDetails/template/AbstractBlockComposer;", "Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingCardItem;", "Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;", "insurtechShoppingUseCase", "<init>", "(Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingCardItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Law3/e0;", "Lm92/e0;", "insureTechUpdated", "InsurTechShoppingCardWrapper", "(Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingCardItem;Law3/e0;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class InsurtechShoppingCardComposer extends AbstractBlockComposer<InsurtechShoppingCardItem> {
    public static final int $stable = 0;

    @NotNull
    private final InsurtechShoppingUseCase insurtechShoppingUseCase;

    public InsurtechShoppingCardComposer(@NotNull InsurtechShoppingUseCase insurtechShoppingUseCase) {
        Intrinsics.checkNotNullParameter(insurtechShoppingUseCase, "insurtechShoppingUseCase");
        this.insurtechShoppingUseCase = insurtechShoppingUseCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InsurTechShoppingCardWrapper$lambda$2$lambda$1$lambda$0(InterfaceC5597e0 interfaceC5597e0, InsurtechShoppingCardItem insurtechShoppingCardItem, InsurtechShoppingResponseModel response) {
        Intrinsics.checkNotNullParameter(response, "response");
        interfaceC5597e0.mo25601h(response);
        insurtechShoppingCardItem.getOnAction().invoke(response);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InsurTechShoppingCardWrapper$lambda$3(InsurtechShoppingCardComposer insurtechShoppingCardComposer, InsurtechShoppingCardItem insurtechShoppingCardItem, InterfaceC5597e0 interfaceC5597e0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        insurtechShoppingCardComposer.InsurTechShoppingCardWrapper(insurtechShoppingCardItem, interfaceC5597e0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @Override // com.expedia.flights.rateDetails.template.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((InsurtechShoppingCardItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public final void InsurTechShoppingCardWrapper(@NotNull final InsurtechShoppingCardItem block, @NotNull final InterfaceC5597e0<InsurtechShoppingResponseModel> insureTechUpdated, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InsurtechShoppingParams model;
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(insureTechUpdated, "insureTechUpdated");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1388960860);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(block) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insureTechUpdated) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1388960860, i15, -1, "com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingCardComposer.InsurTechShoppingCardWrapper (InsurtechShoppingCardComposer.kt:43)");
            }
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(insureTechUpdated, null, interfaceC3048aMo12172C, (i15 >> 3) & 14, 1);
            if (interfaceC53426d3M167615b.getValue() != null && (model = block.getModel()) != null) {
                InsurtechShoppingUseCase insurtechShoppingUseCase = this.insurtechShoppingUseCase;
                InsurtechShoppingResponseModel insurtechShoppingResponseModel = (InsurtechShoppingResponseModel) interfaceC53426d3M167615b.getValue();
                String responseId = insurtechShoppingResponseModel != null ? insurtechShoppingResponseModel.getResponseId() : null;
                InsurtechShoppingResponseModel insurtechShoppingResponseModel2 = (InsurtechShoppingResponseModel) interfaceC53426d3M167615b.getValue();
                String insuranceContinuationtoken = insurtechShoppingResponseModel2 != null ? insurtechShoppingResponseModel2.getInsuranceContinuationtoken() : null;
                InsurtechShoppingResponseModel insurtechShoppingResponseModel3 = (InsurtechShoppingResponseModel) interfaceC53426d3M167615b.getValue();
                model.setInsurtechShoppingCriteriaInput(insurtechShoppingUseCase.getInsurtechShoppingCriteriaInput(responseId, insuranceContinuationtoken, insurtechShoppingResponseModel3 != null ? insurtechShoppingResponseModel3.getResidencyDetailsInput() : null));
            }
            InsurtechShoppingParams model2 = block.getModel();
            if (model2 == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                ContextInput insuretechContextInput = model2.getInsuretechContextInput();
                InsurTechComponentPlacementInput insurTechComponentPlacementInput = new InsurTechComponentPlacementInput(new InsurTechComponentPlacementContextInput(xx1.f206406j, null, zl2.f207715k, null, 10, null), null, null, 6, null);
                vv1 vv1Var = vv1.f205071h;
                Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
                InsurtechShoppingCriteriaInput insurtechShoppingCriteriaInput = block.getModel().getInsurtechShoppingCriteriaInput();
                interfaceC3048aMo12172C.mo12271u(-755777015);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(insureTechUpdated) | ((i15 & 14) == 4);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.flights.rateDetails.insurtechshopping.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InsurtechShoppingCardComposer.InsurTechShoppingCardWrapper$lambda$2$lambda$1$lambda$0(insureTechUpdated, block, (InsurtechShoppingResponseModel) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C85055q2.m267462b(insuretechContextInput, insurTechComponentPlacementInput, insurtechShoppingCriteriaInput, vv1Var, null, null, null, false, null, null, null, modifierM7348k, (Function1) objMo12199O, interfaceC3048a2, 3072, 0, 2032);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.rateDetails.insurtechshopping.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InsurtechShoppingCardComposer.InsurTechShoppingCardWrapper$lambda$3(this.f52073d, block, insureTechUpdated, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public void Content(@NotNull final InsurtechShoppingCardItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(643959276);
        if (C3049b.m12463J()) {
            C3049b.m12472S(643959276, i14, -1, "com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingCardComposer.Content (InsurtechShoppingCardComposer.kt:30)");
        }
        AppThemeKt.AppTheme(C76975c.m241308e(-2030654367, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingCardComposer.Content.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2030654367, i15, -1, "com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingCardComposer.Content.<anonymous> (InsurtechShoppingCardComposer.kt:32)");
                }
                C33416e c33416e = C33416e.f126056a;
                final InsurtechShoppingCardComposer insurtechShoppingCardComposer = InsurtechShoppingCardComposer.this;
                final InsurtechShoppingCardItem insurtechShoppingCardItem = block;
                c33416e.m99020b(C76975c.m241308e(-1982921799, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingCardComposer.Content.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                        invoke(interfaceC3048a3, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                        if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                            interfaceC3048a3.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1982921799, i16, -1, "com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingCardComposer.Content.<anonymous>.<anonymous> (InsurtechShoppingCardComposer.kt:33)");
                        }
                        insurtechShoppingCardComposer.InsurTechShoppingCardWrapper(insurtechShoppingCardItem, C5629u0.m25784a(null), interfaceC3048a3, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}

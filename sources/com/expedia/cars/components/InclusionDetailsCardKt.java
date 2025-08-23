package com.expedia.cars.components;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.components.mockData.MockInclusionDetails;
import com.expedia.cars.data.details.InclusionDetails;
import com.expedia.cars.data.details.Inclusions;
import com.expedia.cars.jacoco.NoTestCoverageGenerated;
import com.expedia.cars.utils.InclusionsTestingTags;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nc3.EGDSExpandoListItem;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tl.CarAnalytics;

/* compiled from: InclusionDetailsCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0012¨\u0006\u0015²\u0006\u000e\u0010\u0014\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/cars/data/details/InclusionDetails;", "inclusionDetails", "", "InclusionDetailsCard", "(Landroidx/compose/ui/Modifier;Lcom/expedia/cars/data/details/InclusionDetails;Landroidx/compose/runtime/a;II)V", "InclusionDetailsContent", "(Lcom/expedia/cars/data/details/InclusionDetails;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "Lcom/expedia/cars/data/details/Inclusions;", "inclusions", "Lnc3/a;", "EGDSExpandoListAttributesList", "(Ljava/util/List;Landroidx/compose/runtime/a;I)Ljava/util/List;", "inclusion", "ExpandCardHeader", "(Lcom/expedia/cars/data/details/Inclusions;Landroidx/compose/runtime/a;I)V", "(Landroidx/compose/runtime/a;I)V", "", "expand", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class InclusionDetailsCardKt {
    @NotNull
    public static final List<EGDSExpandoListItem> EGDSExpandoListAttributesList(@NotNull List<Inclusions> inclusions, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(inclusions, "inclusions");
        interfaceC3048a.mo12271u(230143911);
        if (C3049b.m12463J()) {
            C3049b.m12472S(230143911, i14, -1, "com.expedia.cars.components.EGDSExpandoListAttributesList (InclusionDetailsCard.kt:92)");
        }
        interfaceC3048a.mo12271u(-1357241418);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new ArrayList();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        ArrayList arrayList = (ArrayList) objMo12199O;
        interfaceC3048a.mo12262r();
        arrayList.clear();
        for (final Inclusions inclusions2 : inclusions) {
            interfaceC3048a.mo12271u(-1357237271);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-831634610, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.InclusionDetailsCardKt$EGDSExpandoListAttributesList$eGDSExpandoListItem$1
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
                        C3049b.m12472S(-831634610, i15, -1, "com.expedia.cars.components.EGDSExpandoListAttributesList.<anonymous> (InclusionDetailsCard.kt:99)");
                    }
                    InclusionDetailsCardKt.ExpandCardHeader(inclusions2, interfaceC3048a2, CarAnalytics.f294720g);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(115532333, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.InclusionDetailsCardKt$EGDSExpandoListAttributesList$eGDSExpandoListItem$2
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
                        C3049b.m12472S(115532333, i15, -1, "com.expedia.cars.components.EGDSExpandoListAttributesList.<anonymous> (InclusionDetailsCard.kt:102)");
                    }
                    String description = inclusions2.getDescription();
                    if (description != null && !StringsKt.m130339n0(description)) {
                        C18465v0.m46468a(inclusions2.getDescription(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, InclusionsTestingTags.INCLUSION_EXPANDABLE_LIST_ITEM_DESCRIPTION), 0, 0, null, interfaceC3048a2, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54);
            boolean zEGDSExpandoListAttributesList$lambda$7 = EGDSExpandoListAttributesList$lambda$7(interfaceC53449i1);
            interfaceC3048a.mo12271u(-1357216060);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.cars.components.u8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InclusionDetailsCardKt.EGDSExpandoListAttributesList$lambda$10$lambda$9(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            arrayList.add(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zEGDSExpandoListAttributesList$lambda$7, (Function1) objMo12199O3));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EGDSExpandoListAttributesList$lambda$10$lambda$9(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        EGDSExpandoListAttributesList$lambda$8(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    private static final boolean EGDSExpandoListAttributesList$lambda$7(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void EGDSExpandoListAttributesList$lambda$8(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    public static final void ExpandCardHeader(@NotNull final Inclusions inclusion, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(inclusion, "inclusion");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(264286558);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(inclusion) : interfaceC3048aMo12172C.mo12203Q(inclusion) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(264286558, i15, -1, "com.expedia.cars.components.ExpandCardHeader (InclusionDetailsCard.kt:121)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18465v0.m46468a(inclusion.getTitle(), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(companion, InclusionsTestingTags.INCLUSION_EXPANDABLE_LIST_ITEM_TITLE), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
            String summary = inclusion.getSummary();
            interfaceC3048aMo12172C.mo12271u(-823958416);
            if (summary != null) {
                C18465v0.m46468a(summary, new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(companion, InclusionsTestingTags.INCLUSION_EXPANDABLE_LIST_ITEM_SUMMARY), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.t8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InclusionDetailsCardKt.ExpandCardHeader$lambda$13(inclusion, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExpandCardHeader$lambda$13(Inclusions inclusions, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ExpandCardHeader(inclusions, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void InclusionDetailsCard(Modifier modifier, @NotNull final InclusionDetails inclusionDetails, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(inclusionDetails, "inclusionDetails");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1883897413);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(inclusionDetails) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            final Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1883897413, i16, -1, "com.expedia.cars.components.InclusionDetailsCard (InclusionDetailsCard.kt:35)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(2105694647, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.InclusionDetailsCardKt.InclusionDetailsCard.1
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
                        C3049b.m12472S(2105694647, i18, -1, "com.expedia.cars.components.InclusionDetailsCard.<anonymous> (InclusionDetailsCard.kt:40)");
                    }
                    InclusionDetailsCardKt.InclusionDetailsContent(inclusionDetails, modifier3, interfaceC3048a2, 0, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C3519q2.m15206a(C2043r1.m7573h(modifier3, 0.0f, 1, null), InclusionsTestingTags.INCLUSIONS_CARD), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.w8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InclusionDetailsCardKt.InclusionDetailsCard$lambda$0(modifier2, inclusionDetails, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InclusionDetailsCard$lambda$0(Modifier modifier, InclusionDetails inclusionDetails, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        InclusionDetailsCard(modifier, inclusionDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InclusionDetailsCard$lambda$14(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        InclusionDetailsCard(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void InclusionDetailsContent(@org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.InclusionDetails r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.InclusionDetailsCardKt.InclusionDetailsContent(com.expedia.cars.data.details.InclusionDetails, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InclusionDetailsContent$lambda$3$lambda$2$lambda$1(InclusionDetails inclusionDetails, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        inclusionDetails.getTitle();
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InclusionDetailsContent$lambda$4(InclusionDetails inclusionDetails, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        InclusionDetailsContent(inclusionDetails, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void InclusionDetailsCard(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1068932920);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1068932920, i14, -1, "com.expedia.cars.components.InclusionDetailsCard (InclusionDetailsCard.kt:147)");
            }
            InclusionDetailsCard(null, MockInclusionDetails.inclusionDetails$default(MockInclusionDetails.INSTANCE, null, null, null, 7, null), interfaceC3048aMo12172C, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.v8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InclusionDetailsCardKt.InclusionDetailsCard$lambda$14(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

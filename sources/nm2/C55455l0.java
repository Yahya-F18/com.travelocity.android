package nm2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bm2.C6738a;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expediagroup.egds.components.core.composables.C18445n0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import ge.EgdsGraphicText;
import ge.EgdsIconRating;
import ge.EgdsLoyaltyBadge;
import ge.EgdsPlainText;
import io.ably.lib.transport.Defaults;
import iq1.C35322c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p188dt.ProductHeadlineQuery;
import p214em.EgdsStandardBadgeSupportingMessage;
import p214em.ProductSupportingMessage;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p813zj.LoyaltyDialogWithTrigger;
import qq1.C62928j;
import qr1.IconRatingVO;
import rz2.C66903q;
import tz2.AbstractC74583o;
import uz2.AbstractC76863d;
import zp1.C88137h0;

/* compiled from: View.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\n\u001a\u00020\b2\u0014\u0010\u0003\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0018\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a3\u0010\u001b\u001a\u00020\b2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0019\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0003¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010'\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010%H\u0003¢\u0006\u0004\b'\u0010(\u001a/\u0010+\u001a\u0004\u0018\u00010\b2\b\u0010*\u001a\u0004\u0018\u00010)2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ldt/a$c;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "learnMoreClicked", "x", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "data", "t", "(Ldt/a$c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "primaryName", "q", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "secondaryName", "C", "Lge/i4;", "rating", "A", "(Lge/i4;Landroidx/compose/runtime/a;I)V", "", "Lem/k;", C20312i.f69494e, Defaults.ABLY_VERSION_PARAM, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lem/a;", "standardBadge", "E", "(Lem/a;Landroidx/compose/runtime/a;I)V", "Lge/p6;", TextNodeElement.JSON_PROPERTY_TEXT, "G", "(Lge/p6;Landroidx/compose/runtime/a;I)V", "Lge/c4;", "egdsGraphicText", "n", "(Lge/c4;Landroidx/compose/runtime/a;I)V", "Lzj/e2;", "loyaltyDialogWithTrigger", "m", "(Lzj/e2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/Unit;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nm2.l0 */
/* loaded from: classes2.dex */
public final class C55455l0 {
    /* renamed from: A */
    public static final void m172645A(final EgdsIconRating egdsIconRating, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(196871126);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsIconRating) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(196871126, i15, -1, "com.eg.shareduicomponents.product.headline.Rating (View.kt:109)");
            }
            if (egdsIconRating != null) {
                IconRatingVO iconRatingVO = new IconRatingVO(Float.valueOf((float) egdsIconRating.getRating()), egdsIconRating.getAccessibility(), C55434b.m172639d(egdsIconRating.getIcon()), null, 8, null);
                interfaceC3048aMo12172C.mo12271u(-730155983);
                Float ratingValue = iconRatingVO.getRatingValue();
                C18445n0.m46170a(ratingValue != null ? ratingValue.floatValue() : 0.0f, C3519q2.m15206a(Modifier.INSTANCE, "Rating"), iconRatingVO.getUseAlternateIcon(), null, interfaceC3048aMo12172C, 48, 8);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nm2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55455l0.m172646B(egdsIconRating, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m172646B(EgdsIconRating egdsIconRating, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172645A(egdsIconRating, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m172647C(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(3450226);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(3450226, i15, -1, "com.eg.shareduicomponents.product.headline.SecondaryName (View.kt:96)");
            }
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.c(null, EnumC52075c.f208135f, 0, null, 13, null), C3519q2.m15206a(Modifier.INSTANCE, "SecondaryName"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nm2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55455l0.m172648D(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m172648D(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172647C(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m172649E(final EgdsStandardBadgeSupportingMessage egdsStandardBadgeSupportingMessage, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1111812245);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStandardBadgeSupportingMessage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1111812245, i15, -1, "com.eg.shareduicomponents.product.headline.StandardBadge (View.kt:150)");
            }
            if (egdsStandardBadgeSupportingMessage != null) {
                C35322c.m105599c(C3519q2.m15206a(Modifier.INSTANCE, "VipMessage"), new EgdsLoyaltyBadge(egdsStandardBadgeSupportingMessage.getAccessibility(), egdsStandardBadgeSupportingMessage.getEgdsElementId(), egdsStandardBadgeSupportingMessage.getBadgeText(), "vip", egdsStandardBadgeSupportingMessage.getSize(), C55434b.m172636a(egdsStandardBadgeSupportingMessage)), interfaceC3048aMo12172C, 6, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nm2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55455l0.m172650F(egdsStandardBadgeSupportingMessage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m172650F(EgdsStandardBadgeSupportingMessage egdsStandardBadgeSupportingMessage, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172649E(egdsStandardBadgeSupportingMessage, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m172651G(final EgdsPlainText egdsPlainText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(640706529);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsPlainText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(640706529, i15, -1, "com.eg.shareduicomponents.product.headline.Text (View.kt:169)");
            }
            if (egdsPlainText != null) {
                C18465v0.m46468a(egdsPlainText.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nm2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55455l0.m172652H(egdsPlainText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m172652H(EgdsPlainText egdsPlainText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172651G(egdsPlainText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m172665m(LoyaltyDialogWithTrigger loyaltyDialogWithTrigger, Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        Unit unit;
        interfaceC3048a.mo12271u(-1350354701);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1350354701, i14, -1, "com.eg.shareduicomponents.product.headline.ClickableBadgeContainer (View.kt:196)");
        }
        if (loyaltyDialogWithTrigger == null) {
            unit = null;
            interfaceC3048a2 = interfaceC3048a;
        } else {
            interfaceC3048a2 = interfaceC3048a;
            C88137h0.m277380m0(loyaltyDialogWithTrigger, null, function1, null, null, false, interfaceC3048a2, (i14 << 3) & 896, 58);
            unit = Unit.f159932a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return unit;
    }

    /* renamed from: n */
    public static final void m172666n(final EgdsGraphicText egdsGraphicText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final EgdsGraphicText egdsGraphicText2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1090489449);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsGraphicText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            egdsGraphicText2 = egdsGraphicText;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1090489449, i15, -1, "com.eg.shareduicomponents.product.headline.GraphicText (View.kt:179)");
            }
            if (egdsGraphicText == null) {
                egdsGraphicText2 = egdsGraphicText;
            } else {
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(370410269);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsGraphicText);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: nm2.j0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C55455l0.m172667o(egdsGraphicText, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                egdsGraphicText2 = egdsGraphicText;
                C62928j.m195884k(C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "GraphicText"), 0.0f, egdsGraphicText2, null, null, interfaceC3048aMo12172C, 0, 26);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nm2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55455l0.m172668p(egdsGraphicText2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m172667o(EgdsGraphicText egdsGraphicText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, egdsGraphicText.getText());
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m172668p(EgdsGraphicText egdsGraphicText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172666n(egdsGraphicText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m172669q(@NotNull final String primaryName, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(primaryName, "primaryName");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2084386432);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(primaryName) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2084386432, i15, -1, "com.eg.shareduicomponents.product.headline.PrimaryName (View.kt:81)");
            }
            AbstractC52073a.f fVar = new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(857580379);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: nm2.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55455l0.m172670r((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(primaryName, fVar, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "PrimaryName"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.f.f208130f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nm2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55455l0.m172671s(primaryName, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m172670r(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m172671s(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172669q(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m172672t(final ProductHeadlineQuery.Data data, Modifier modifier, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1094830759);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1094830759, i16, -1, "com.eg.shareduicomponents.product.headline.ProductHeadline (View.kt:62)");
            }
            Modifier modifierThen = modifier.then(C3519q2.m15206a(Modifier.INSTANCE, ProductDetailsIdentifiers.TEST_TAG_HEADLINE));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen);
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
            ProductHeadlineQuery.ProductHeadline productHeadline = data.getProductHeadline();
            interfaceC3048aMo12172C.mo12271u(423398216);
            if (productHeadline != null) {
                List<ProductHeadlineQuery.FeaturedMessage> listM67687c = productHeadline.m67687c();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM67687c, 10));
                Iterator<T> it = listM67687c.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ProductHeadlineQuery.FeaturedMessage) it.next()).getProductSupportingMessage());
                }
                int i18 = (i16 >> 3) & 112;
                m172674v(arrayList, function1, interfaceC3048aMo12172C, i18);
                m172669q(productHeadline.getPrimary(), interfaceC3048aMo12172C, 0);
                m172647C(productHeadline.getSecondary(), interfaceC3048aMo12172C, 0);
                ProductHeadlineQuery.Rating rating = productHeadline.getRating();
                m172645A(rating != null ? rating.getEgdsIconRating() : null, interfaceC3048aMo12172C, 0);
                List<ProductHeadlineQuery.SupportingMessage> listM67692h = productHeadline.m67692h();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM67692h, 10));
                Iterator<T> it4 = listM67692h.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(((ProductHeadlineQuery.SupportingMessage) it4.next()).getProductSupportingMessage());
                }
                m172674v(arrayList2, function1, interfaceC3048aMo12172C, i18);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nm2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55455l0.m172673u(data, modifier2, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m172673u(ProductHeadlineQuery.Data data, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172672t(data, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m172674v(final List<ProductSupportingMessage> list, @NotNull final Function1<? super String, Unit> learnMoreClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(learnMoreClicked, "learnMoreClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(90116552);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(learnMoreClicked) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(90116552, i15, -1, "com.eg.shareduicomponents.product.headline.ProductHeadlineMessages (View.kt:132)");
            }
            if (list != null) {
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(-316038371);
                for (ProductSupportingMessage productSupportingMessage : list) {
                    interfaceC3048aMo12172C.mo12271u(-316035936);
                    m172649E(productSupportingMessage.getEgdsStandardBadgeSupportingMessage(), interfaceC3048aMo12172C, 0);
                    m172665m(productSupportingMessage.getLoyaltyDialogWithTrigger(), learnMoreClicked, interfaceC3048aMo12172C, i15 & 112);
                    m172651G(productSupportingMessage.getEgdsPlainText(), interfaceC3048aMo12172C, 0);
                    m172666n(productSupportingMessage.getEgdsGraphicText(), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nm2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55455l0.m172675w(list, learnMoreClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m172675w(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172674v(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m172676x(final InterfaceC53426d3<? extends AbstractC76863d<ProductHeadlineQuery.Data>> interfaceC53426d3, Modifier modifier, Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        final Function1<? super String, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-703910003);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
            function12 = function1;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1329496913);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: nm2.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C55455l0.m172677y((String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super String, Unit> function13 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-703910003, i16, -1, "com.eg.shareduicomponents.product.headline.ProductHeadlineView (View.kt:42)");
            }
            Object obj = interfaceC53426d3 != null ? (AbstractC76863d) interfaceC53426d3.getValue() : null;
            AbstractC76863d.Success success = obj instanceof AbstractC76863d.Success ? (AbstractC76863d.Success) obj : null;
            if (success == null) {
                modifier2 = modifier;
            } else if (C6738a.m29139i((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                interfaceC3048aMo12172C.mo12271u(1071693474);
                modifier2 = modifier;
                C55460q.m172708y((ProductHeadlineQuery.Data) success.mo240752a(), modifier2, function13, interfaceC3048aMo12172C, i16 & 1008, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                modifier2 = modifier;
                interfaceC3048aMo12172C.mo12271u(1071874762);
                m172672t((ProductHeadlineQuery.Data) success.mo240752a(), modifier2, function13, interfaceC3048aMo12172C, i16 & 1008, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nm2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C55455l0.m172678z(interfaceC53426d3, modifier3, function12, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m172677y(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m172678z(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172676x(interfaceC53426d3, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

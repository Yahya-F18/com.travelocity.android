package com.expedia.flights.pricedrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.flights.pricedrop.data.PriceDropProtectionMessagingCard;
import hz2.C33416e;
import kotlin.C20486m1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: PriceDropProtectionLoyaltyCard.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/flights/pricedrop/view/PriceDropProtectionLoyaltyCard;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/compose/ui/platform/ComposeView;", "createCompose", "()Landroidx/compose/ui/platform/ComposeView;", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionMessagingCard;", "cardInformation", "Lkotlin/Function0;", "", "onLinkClick", "setView", "(Lcom/expedia/flights/pricedrop/data/PriceDropProtectionMessagingCard;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "setContent", "(Lcom/expedia/flights/pricedrop/data/PriceDropProtectionMessagingCard;Lkotlin/jvm/functions/Function0;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PriceDropProtectionLoyaltyCard extends FrameLayout {
    public static final int $stable = 0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PriceDropProtectionLoyaltyCard(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ComposeView createCompose() {
        removeAllViews();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        addView(composeView);
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setView(final PriceDropProtectionMessagingCard priceDropProtectionMessagingCard, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2071016563);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(priceDropProtectionMessagingCard) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2071016563, i15, -1, "com.expedia.flights.pricedrop.view.PriceDropProtectionLoyaltyCard.setView (PriceDropProtectionLoyaltyCard.kt:36)");
            }
            String heading = priceDropProtectionMessagingCard.getHeading();
            int i16 = i15;
            String message = priceDropProtectionMessagingCard.getMessage();
            String illustrationLink = priceDropProtectionMessagingCard.getIllustrationLink();
            String linkText = priceDropProtectionMessagingCard.getLinkText();
            String linkAccessibility = priceDropProtectionMessagingCard.getLinkAccessibility();
            interfaceC3048aMo12172C.mo12271u(1179984865);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.flights.pricedrop.view.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C20486m1.m59757z(null, heading, message, null, (Function0) objMo12199O, true, linkText, null, null, function0, null, null, illustrationLink, null, linkAccessibility, null, null, null, false, interfaceC3048a2, ((i16 << 24) & 1879048192) | 224256, 0, 503169);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.pricedrop.view.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceDropProtectionLoyaltyCard.setView$lambda$3(this.f52019d, priceDropProtectionMessagingCard, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setView$lambda$3(PriceDropProtectionLoyaltyCard priceDropProtectionLoyaltyCard, PriceDropProtectionMessagingCard priceDropProtectionMessagingCard, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        priceDropProtectionLoyaltyCard.setView(priceDropProtectionMessagingCard, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public final void setContent(@NotNull final PriceDropProtectionMessagingCard cardInformation, @NotNull final Function0<Unit> onLinkClick) {
        Intrinsics.checkNotNullParameter(cardInformation, "cardInformation");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        ViewExtensionsKt.setVisibility(this, true);
        createCompose().setContent(C76975c.m241306c(-298582459, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.pricedrop.view.PriceDropProtectionLoyaltyCard.setContent.1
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
                    C3049b.m12472S(-298582459, i14, -1, "com.expedia.flights.pricedrop.view.PriceDropProtectionLoyaltyCard.setContent.<anonymous> (PriceDropProtectionLoyaltyCard.kt:26)");
                }
                final PriceDropProtectionLoyaltyCard priceDropProtectionLoyaltyCard = PriceDropProtectionLoyaltyCard.this;
                final PriceDropProtectionMessagingCard priceDropProtectionMessagingCard = cardInformation;
                final Function0<Unit> function0 = onLinkClick;
                kotlin.Function0.m31514c(C76975c.m241308e(-656076998, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.pricedrop.view.PriceDropProtectionLoyaltyCard.setContent.1.1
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
                            C3049b.m12472S(-656076998, i15, -1, "com.expedia.flights.pricedrop.view.PriceDropProtectionLoyaltyCard.setContent.<anonymous>.<anonymous> (PriceDropProtectionLoyaltyCard.kt:27)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final PriceDropProtectionLoyaltyCard priceDropProtectionLoyaltyCard2 = priceDropProtectionLoyaltyCard;
                        final PriceDropProtectionMessagingCard priceDropProtectionMessagingCard2 = priceDropProtectionMessagingCard;
                        final Function0<Unit> function02 = function0;
                        c33416e.m99020b(C76975c.m241308e(31158930, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.pricedrop.view.PriceDropProtectionLoyaltyCard.setContent.1.1.1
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
                                    C3049b.m12472S(31158930, i16, -1, "com.expedia.flights.pricedrop.view.PriceDropProtectionLoyaltyCard.setContent.<anonymous>.<anonymous>.<anonymous> (PriceDropProtectionLoyaltyCard.kt:28)");
                                }
                                priceDropProtectionLoyaltyCard2.setView(priceDropProtectionMessagingCard2, function02, interfaceC3048a3, 0);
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
            }
        }));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PriceDropProtectionLoyaltyCard(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PriceDropProtectionLoyaltyCard(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PriceDropProtectionLoyaltyCard(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

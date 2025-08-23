package yi2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import ke.ClientSideAnalytics;
import ke.UITertiaryButton;
import ke.UiSecondaryButton;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import re.OffersContactHostButton;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ContactHostButton.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\n\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lre/s30;", "contactHostButton", "Landroidx/compose/ui/Modifier;", "modifier", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "Lre/s30$a;", "", "onButtonClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/s30;Landroidx/compose/ui/Modifier;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/s30$b;", "button", "Lke/l;", PhoneLaunchActivity.TAG, "(Lre/s30$b;)Lke/l;", "Lxb3/a;", "g", "(Lre/s30$b;)Lxb3/a;", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yi2.i */
/* loaded from: classes2.dex */
public final class C85534i {
    /* renamed from: c */
    public static final void m268783c(final OffersContactHostButton offersContactHostButton, Modifier modifier, @NotNull final InterfaceC74590v tracking, @NotNull final Function1<? super OffersContactHostButton.Action, Unit> onButtonClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1285068906);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(offersContactHostButton) ? 4 : 2) | i14;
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onButtonClick) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1285068906, i16, -1, "com.eg.shareduicomponents.offersinquiry.components.ContactHostButton (ContactHostButton.kt:21)");
            }
            if (offersContactHostButton != null) {
                final OffersContactHostButton.Button button = offersContactHostButton.getButton();
                interfaceC3048aMo12172C.mo12271u(-2113712900);
                if (button != null) {
                    EGDSButtonAttributes eGDSButtonAttributesM268787g = m268787g(button);
                    Modifier modifierM15206a = C3519q2.m15206a(modifier, "ContactHostButton");
                    interfaceC3048aMo12172C.mo12271u(1232586238);
                    boolean zMo12203Q = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(button) | interfaceC3048aMo12172C.mo12203Q(offersContactHostButton);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: yi2.g
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C85534i.m268784d(tracking, button, onButtonClick, offersContactHostButton);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributesM268787g, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yi2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85534i.m268785e(offersContactHostButton, modifier2, tracking, onButtonClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m268784d(InterfaceC74590v interfaceC74590v, OffersContactHostButton.Button button, Function1 function1, OffersContactHostButton offersContactHostButton) {
        C68042r.m213549l(interfaceC74590v, m268786f(button));
        function1.invoke(offersContactHostButton.getAction());
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m268785e(OffersContactHostButton offersContactHostButton, Modifier modifier, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268783c(offersContactHostButton, modifier, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final ClientSideAnalytics m268786f(OffersContactHostButton.Button button) {
        UITertiaryButton.Analytics analytics;
        UiSecondaryButton.Analytics analytics2;
        UiSecondaryButton uiSecondaryButton = button.getUiSecondaryButton();
        if (uiSecondaryButton != null) {
            UiSecondaryButton.Action action = uiSecondaryButton.getAction();
            if (action == null || (analytics2 = action.getAnalytics()) == null) {
                return null;
            }
            return analytics2.getClientSideAnalytics();
        }
        UITertiaryButton uITertiaryButton = button.getUITertiaryButton();
        if (uITertiaryButton == null || (analytics = uITertiaryButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: g */
    public static final EGDSButtonAttributes m268787g(OffersContactHostButton.Button button) {
        UiSecondaryButton uiSecondaryButton = button.getUiSecondaryButton();
        if (uiSecondaryButton != null) {
            return new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340254h), null, uiSecondaryButton.getPrimary(), false, true, false, null, 106, null);
        }
        UITertiaryButton uITertiaryButton = button.getUITertiaryButton();
        return uITertiaryButton != null ? new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), null, uITertiaryButton.getPrimary(), false, !uITertiaryButton.getDisabled(), false, null, 106, null) : new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), null, null, false, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
    }
}

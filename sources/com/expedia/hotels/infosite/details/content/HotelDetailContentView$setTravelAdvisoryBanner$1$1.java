package com.expedia.hotels.infosite.details.content;

import android.content.Context;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21571b;
import db3.C21584o;
import db3.EGDSColorTheme;
import eb3.C24469a;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.NotificationOptionalContextInput;
import md0.af2;
import md0.xx1;
import md0.zl2;
import p658v0.C76975c;
import vv1.C78440j;

/* compiled from: HotelDetailContentView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelDetailContentView$setTravelAdvisoryBanner$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ BaseHotelDetailViewModel $vm;
    final /* synthetic */ HotelDetailContentView this$0;

    public HotelDetailContentView$setTravelAdvisoryBanner$1$1(HotelDetailContentView hotelDetailContentView, BaseHotelDetailViewModel baseHotelDetailViewModel) {
        this.this$0 = hotelDetailContentView;
        this.$vm = baseHotelDetailViewModel;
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
            C3049b.m12472S(-2114623679, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.setTravelAdvisoryBanner.<anonymous>.<anonymous> (HotelDetailContentView.kt:696)");
        }
        final HotelDetailContentView hotelDetailContentView = this.this$0;
        final BaseHotelDetailViewModel baseHotelDetailViewModel = this.$vm;
        Function0.m31516e(C76975c.m241308e(1251644135, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$setTravelAdvisoryBanner$1$1.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                EGDSColorTheme eGDSColorThemeM63419a;
                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1251644135, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.setTravelAdvisoryBanner.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:697)");
                }
                interfaceC3048a2.mo12271u(-570508869);
                if (!hotelDetailContentView.isOneKeyPrenotificationEnabled()) {
                    eGDSColorThemeM63419a = null;
                } else if (C2654u.m10476a(interfaceC3048a2, 0)) {
                    interfaceC3048a2.mo12271u(-505825122);
                    eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048a2, 0);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(-505746723);
                    eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048a2, 0);
                    interfaceC3048a2.mo12262r();
                }
                EGDSColorTheme eGDSColorTheme = eGDSColorThemeM63419a;
                interfaceC3048a2.mo12262r();
                final BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                final HotelDetailContentView hotelDetailContentView2 = hotelDetailContentView;
                C24469a.m72287a(eGDSColorTheme, null, false, C76975c.m241308e(934484942, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.setTravelAdvisoryBanner.1.1.1.1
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
                            C3049b.m12472S(934484942, i16, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.setTravelAdvisoryBanner.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:707)");
                        }
                        zl2 zl2Var = zl2.f207715k;
                        xx1 xx1Var = xx1.f206411o;
                        af2 af2Var = af2.f187795h;
                        NotificationOptionalContextInput notificationOptionalContextInput = new NotificationOptionalContextInput(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
                        AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b("page.Hotels.Infosite.Information");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        C18518c c18518c = C18518c.f60317a;
                        int i17 = C18518c.f60318b;
                        Modifier modifierM7351n = C1998d1.m7351n(companion, c18518c.m48120B5(interfaceC3048a3, i17), c18518c.m48112A5(interfaceC3048a3, i17), c18518c.m48120B5(interfaceC3048a3, i17), c18518c.m48112A5(interfaceC3048a3, i17));
                        interfaceC3048a3.mo12271u(-1151931641);
                        boolean zMo12203Q = interfaceC3048a3.mo12203Q(baseHotelDetailViewModel2) | interfaceC3048a3.mo12203Q(hotelDetailContentView2);
                        final BaseHotelDetailViewModel baseHotelDetailViewModel3 = baseHotelDetailViewModel2;
                        final HotelDetailContentView hotelDetailContentView3 = hotelDetailContentView2;
                        Object objMo12199O = interfaceC3048a3.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1<String, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$setTravelAdvisoryBanner$1$1$1$1$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                                    invoke2(str);
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    EGWebViewLauncher egWebViewLauncher = baseHotelDetailViewModel3.getEgWebViewLauncher();
                                    Context context = hotelDetailContentView3.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(egWebViewLauncher, context, baseHotelDetailViewModel3.getBrandName(), it, null, false, false, false, false, false, false, 1008, null);
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O);
                        }
                        interfaceC3048a3.mo12262r();
                        C78440j.m246308b(null, zl2Var, xx1Var, af2Var, notificationOptionalContextInput, presentM146518b, null, null, null, false, null, null, null, null, modifierM7351n, (Function1) objMo12199O, interfaceC3048a3, 3504, 0, 16321);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a2, 54), interfaceC3048a2, 3072, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}

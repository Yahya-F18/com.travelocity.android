package cw1;

import androidx.compose.foundation.C1882e;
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
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsBasicCheckBox;
import java.util.List;
import jm.CommunicationPreferencesChannelSelectionForm;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C88657f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kl0;
import md0.m30;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import sb3.Option;
import tm.UniversalProfileHeading;

/* compiled from: ChannelSelectionForm.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0087\u0001\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u007f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\r2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ltm/j8;", "heading", "Lcw1/p0;", "smsFormData", "", "Ljm/l$a;", "channelOptions", "Lkotlin/Function2;", "Lw1/a;", "", "onCheckChanged", "Lkotlin/Function1;", "Lsb3/t;", "onCountryCodeChanged", "", "onPhoneNumberChanged", "Ln0/i1;", "phoneNumberError", "r", "(Landroidx/compose/ui/Modifier;Ltm/j8;Lcw1/p0;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/runtime/a;II)V", "Lge/u;", "checkBox", "data", "j", "(Lge/u;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljm/l$a;Lcw1/p0;Ln0/i1;Landroidx/compose/runtime/a;II)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw1.k */
/* loaded from: classes18.dex */
public final class C20814k {
    /* JADX WARN: Removed duplicated region for block: B:103:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013d  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60867j(@org.jetbrains.annotations.NotNull final ge.EgdsBasicCheckBox r26, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r27, kotlin.jvm.functions.Function1<? super p689w1.EnumC78664a, kotlin.Unit> r28, kotlin.jvm.functions.Function1<? super sb3.Option, kotlin.Unit> r29, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final jm.CommunicationPreferencesChannelSelectionForm.ChannelOption r31, @org.jetbrains.annotations.NotNull final cw1.SMSFormData r32, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cw1.C20814k.m60867j(ge.u, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, jm.l$a, cw1.p0, n0.i1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m60868k(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m60869l(InterfaceC53449i1 interfaceC53449i1, CommunicationPreferencesChannelSelectionForm.ChannelOption channelOption, Function1 function1, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        kl0 kl0Var = it == EnumC78664a.On ? kl0.f194392g : kl0.f194394i;
        m30 channelType = channelOption.getUniversalProfileCommunicationPreferencesCheckBoxComponent().getChannelType();
        if (channelType == null) {
            channelType = m30.f195469j;
        }
        interfaceC53449i1.setValue(new Pair(kl0Var, channelType));
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m60870m(Function1 function1, Option countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        function1.invoke(countryCode);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m60871n(Function1 function1, String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        function1.invoke(phoneNumber);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m60872o(EgdsBasicCheckBox egdsBasicCheckBox, Modifier modifier, Function1 function1, Function1 function12, Function1 function13, CommunicationPreferencesChannelSelectionForm.ChannelOption channelOption, SMSFormData sMSFormData, InterfaceC53449i1 interfaceC53449i1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60867j(egdsBasicCheckBox, modifier, function1, function12, function13, channelOption, sMSFormData, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m60873p(EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m60874q(Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m60875r(Modifier modifier, @NotNull final UniversalProfileHeading heading, @NotNull final SMSFormData sMSFormData, @NotNull final List<CommunicationPreferencesChannelSelectionForm.ChannelOption> channelOptions, @NotNull final Function2<? super EnumC78664a, ? super CommunicationPreferencesChannelSelectionForm.ChannelOption, Unit> onCheckChanged, @NotNull final Function1<? super Option, Unit> function1, @NotNull final Function1<? super String, Unit> onPhoneNumberChanged, @NotNull final InterfaceC53449i1<String> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        SMSFormData smsFormData = sMSFormData;
        Function1<? super Option, Unit> onCountryCodeChanged = function1;
        InterfaceC53449i1<String> phoneNumberError = interfaceC53449i1;
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(smsFormData, "smsFormData");
        Intrinsics.checkNotNullParameter(channelOptions, "channelOptions");
        Intrinsics.checkNotNullParameter(onCheckChanged, "onCheckChanged");
        Intrinsics.checkNotNullParameter(onCountryCodeChanged, "onCountryCodeChanged");
        Intrinsics.checkNotNullParameter(onPhoneNumberChanged, "onPhoneNumberChanged");
        Intrinsics.checkNotNullParameter(phoneNumberError, "phoneNumberError");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(586790396);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(heading) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(smsFormData) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(channelOptions) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCheckChanged) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCountryCodeChanged) ? 131072 : 65536;
        }
        if ((i15 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onPhoneNumberChanged) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 128) != 0) {
            i16 |= 12582912;
        } else if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(phoneNumberError) ? 8388608 : 4194304;
        }
        if ((4793491 & i16) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(586790396, i16, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.categoryform.ChannelSelectionForm (ChannelSelectionForm.kt:40)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(C1882e.m6778d(modifier4, C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48143E4(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "ChannelHeading");
            AbstractC52077e.h hVar = AbstractC52077e.h.f208223b;
            int i18 = ((i16 >> 3) & 14) | (AbstractC52077e.h.f208232k << 6);
            int i19 = i16;
            int i24 = Http2.INITIAL_MAX_FRAME_SIZE;
            C88657f1.m278549i(heading, modifierM15206a, hVar, null, null, interfaceC3048aMo12172C, i18, 24);
            interfaceC3048aMo12172C.mo12271u(-2133869838);
            for (final CommunicationPreferencesChannelSelectionForm.ChannelOption channelOption : channelOptions) {
                EgdsBasicCheckBox egdsBasicCheckBox = channelOption.getUniversalProfileCommunicationPreferencesCheckBoxComponent().getUniversalProfileBasicCheckBox().getCommPreferenceBasicCheckBox().getInput().getEgdsBasicCheckBox();
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "ChannelOptionCheckBox");
                interfaceC3048aMo12172C.mo12271u(-344259304);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(channelOption) | ((i19 & 57344) == i24);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: cw1.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C20814k.m60876s(onCheckChanged, channelOption, (EnumC78664a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i25 = i19 >> 6;
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                m60867j(egdsBasicCheckBox, modifierM15206a2, (Function1) objMo12199O, onCountryCodeChanged, onPhoneNumberChanged, channelOption, smsFormData, phoneNumberError, interfaceC3048a2, (57344 & i25) | (i25 & 7168) | 48 | ((i19 << 12) & 3670016) | (i19 & 29360128), 0);
                onCountryCodeChanged = function1;
                interfaceC3048aMo12172C = interfaceC3048a2;
                i24 = i24;
                smsFormData = sMSFormData;
                phoneNumberError = interfaceC53449i1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cw1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20814k.m60877t(modifier3, heading, sMSFormData, channelOptions, onCheckChanged, function1, onPhoneNumberChanged, interfaceC53449i1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m60876s(Function2 function2, CommunicationPreferencesChannelSelectionForm.ChannelOption channelOption, EnumC78664a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        function2.invoke(state, channelOption);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m60877t(Modifier modifier, UniversalProfileHeading universalProfileHeading, SMSFormData sMSFormData, List list, Function2 function2, Function1 function1, Function1 function12, InterfaceC53449i1 interfaceC53449i1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60875r(modifier, universalProfileHeading, sMSFormData, list, function2, function1, function12, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

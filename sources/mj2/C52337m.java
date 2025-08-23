package mj2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import pq1.C60875j;
import s72.UISPrimePageIdentity;
import sb3.EnumC68178c;
import uz2.AbstractC76863d;

/* compiled from: OneKeyLoyaltyBanner.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aK\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Lsw/a$b;", "state", "Lsb3/c;", "border", "Lmj2/c;", "oneKeyLoyaltySwitchAction", "Lmj2/q;", "oneKeyMessagingCardAction", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ln0/d3;Lsb3/c;Lmj2/c;Lmj2/q;Ls72/s;Landroidx/compose/runtime/a;II)V", "Lsw/a$h;", "data", "e", "(Landroidx/compose/ui/Modifier;Lsw/a$h;Lsb3/c;Lmj2/c;Lmj2/q;Ls72/s;Landroidx/compose/runtime/a;II)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mj2.m */
/* loaded from: classes2.dex */
public final class C52337m {

    /* compiled from: OneKeyLoyaltyBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj2.m$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> f209591d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68178c f209592e;

        /* renamed from: f */
        public final /* synthetic */ OneKeyBurnSwitchAction f209593f;

        /* renamed from: g */
        public final /* synthetic */ OneKeyMessagingCardAction f209594g;

        /* renamed from: h */
        public final /* synthetic */ UISPrimePageIdentity f209595h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d3, EnumC68178c enumC68178c, OneKeyBurnSwitchAction oneKeyBurnSwitchAction, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f209591d = interfaceC53426d3;
            this.f209592e = enumC68178c;
            this.f209593f = oneKeyBurnSwitchAction;
            this.f209594g = oneKeyMessagingCardAction;
            this.f209595h = uISPrimePageIdentity;
        }

        /* renamed from: a */
        public final void m164599a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-783238920, i14, -1, "com.eg.shareduicomponents.onekeyloyalty.OneKeyLoyaltyBanner.<anonymous> (OneKeyLoyaltyBanner.kt:32)");
            }
            AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> value = this.f209591d.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(-958729277);
                C60875j.m190242r(null, null, null, null, "skeletonLines", 0.0f, null, interfaceC3048a, 24576, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED);
                interfaceC3048a.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(-958609369);
                AndroidOneKeyLoyaltyBannerQuery.Data dataMo240752a = this.f209591d.getValue().mo240752a();
                AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner oneKeyLoyaltyBanner = dataMo240752a != null ? dataMo240752a.getOneKeyLoyaltyBanner() : null;
                if (oneKeyLoyaltyBanner != null) {
                    C52337m.m164597e(null, oneKeyLoyaltyBanner, this.f209592e, this.f209593f, this.f209594g, this.f209595h, interfaceC3048a, UISPrimePageIdentity.f272094d << 15, 1);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048a.mo12271u(2047282074);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-958110052);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164599a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0 A[PHI: r15
  0x00a0: PHI (r15v11 int) = (r15v0 int), (r15v6 int), (r15v7 int) binds: [B:57:0x009e, B:68:0x00b9, B:67:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0144  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164595c(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p604sw.AndroidOneKeyLoyaltyBannerQuery.Data>> r21, sb3.EnumC68178c r22, mj2.OneKeyBurnSwitchAction r23, mj2.OneKeyMessagingCardAction r24, s72.UISPrimePageIdentity r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mj2.C52337m.m164595c(androidx.compose.ui.Modifier, n0.d3, sb3.c, mj2.c, mj2.q, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m164596d(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, EnumC68178c enumC68178c, OneKeyBurnSwitchAction oneKeyBurnSwitchAction, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164595c(modifier, interfaceC53426d3, enumC68178c, oneKeyBurnSwitchAction, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0 A[PHI: r12
  0x00a0: PHI (r12v15 int) = (r12v0 int), (r12v6 int), (r12v7 int) binds: [B:56:0x009e, B:66:0x00b8, B:65:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164597e(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final p604sw.AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner r17, sb3.EnumC68178c r18, final mj2.OneKeyBurnSwitchAction r19, final mj2.OneKeyMessagingCardAction r20, s72.UISPrimePageIdentity r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mj2.C52337m.m164597e(androidx.compose.ui.Modifier, sw.a$h, sb3.c, mj2.c, mj2.q, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m164598f(Modifier modifier, AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner oneKeyLoyaltyBanner, EnumC68178c enumC68178c, OneKeyBurnSwitchAction oneKeyBurnSwitchAction, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164597e(modifier, oneKeyLoyaltyBanner, enumC68178c, oneKeyBurnSwitchAction, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

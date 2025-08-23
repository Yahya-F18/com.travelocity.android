package j23;

import a33.C0214d;
import a43.C0239b;
import b33.C5967c;
import b43.C6013b;
import b53.C6046c;
import b53.C6050g;
import b53.C6053j;
import b53.C6056m;
import c33.C7479c;
import c43.C7513c;
import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.maps.model.PinConfig;
import d33.C21235c;
import d43.C21261b;
import d53.C21276c;
import e33.C23919b;
import e43.C23952e;
import f33.C26332b;
import f43.C26392e;
import g33.C28855c;
import g43.C28878d;
import h33.C31315b;
import h43.C31358d;
import h43.C31360f;
import i33.C33574b;
import i33.C33581e0;
import i33.C33592k;
import i33.C33593k0;
import i33.C33604q;
import i33.C33612u;
import i33.C33617w0;
import i33.C33620y;
import i43.C33652d;
import j33.C36109b;
import j43.C36130b;
import java.util.ArrayList;
import java.util.Map;
import k33.C38666d;
import k43.C38690b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l23.C42816e;
import l43.C42987b;
import m23.C46011c;
import m33.C46153b;
import m43.C46177b;
import n23.C53631d;
import n43.C53683b;
import o23.C56869b;
import o33.C56958e;
import org.jetbrains.annotations.NotNull;
import p23.C59375b;
import p33.C59460h;
import q23.C61883e;
import q23.C61884f;
import q23.C61885g;
import q23.C61886h;
import q33.C61918b;
import r23.C63600b;
import r33.C63618b;
import s23.C67123b;
import s33.C67890c;
import t23.C71394b;
import t33.C71607b;
import t43.C71647b;
import u23.C74727c;
import u33.C74751b;
import u43.C74769b;
import v23.C77209b;
import v33.C77244b;
import w23.C78781c;
import w33.C78827b;
import w33.C78831f;
import x33.C81548b;
import x43.C81571j;
import y33.C84764b;
import y33.C84767e;
import y33.C84770h;
import y43.C84839g;
import z23.C86696d;
import z33.C86767b;
import z43.C86840b;

/* compiled from: EGViewHolderFactoryProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lj23/r;", "Lj23/q;", "<init>", "()V", "Lj23/g;", "viewType", "Lj23/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj23/g;)Lj23/p;", "", "b", "Ljava/util/Map;", "map", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j23.r */
/* loaded from: classes3.dex */
public final class C36076r implements InterfaceC36075q {

    /* renamed from: a */
    @NotNull
    public static final C36076r f138349a = new C36076r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<EnumC36065g, InterfaceC36074p<?>> map;

    /* renamed from: c */
    public static final int f138351c;

    /* compiled from: EGViewHolderFactoryProviderImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.r$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f138352a;

        static {
            int[] iArr = new int[EnumC36065g.values().length];
            try {
                iArr[EnumC36065g.f138311d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC36065g.f138312e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC36065g.f138313f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC36065g.f138283K.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC36065g.f138285L.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC36065g.f138314g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC36065g.f138315h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC36065g.f138316i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC36065g.f138317j.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC36065g.f138332w.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC36065g.f138338z.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC36065g.f138318k.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC36065g.f138319l.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC36065g.f138320m.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC36065g.f138321n.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC36065g.f138322o.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC36065g.f138323p.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumC36065g.f138324q.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumC36065g.f138325r.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumC36065g.f138326s.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumC36065g.f138327t.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumC36065g.f138328u.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[EnumC36065g.f138330v.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[EnumC36065g.f138334x.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[EnumC36065g.f138263A.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[EnumC36065g.f138267C.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[EnumC36065g.f138269D.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[EnumC36065g.f138336y.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[EnumC36065g.f138265B.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[EnumC36065g.f138305V.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[EnumC36065g.f138271E.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[EnumC36065g.f138273F.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[EnumC36065g.f138275G.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[EnumC36065g.f138277H.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[EnumC36065g.f138279I.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[EnumC36065g.f138307W.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[EnumC36065g.f138281J.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[EnumC36065g.f138287M.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[EnumC36065g.f138289N.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[EnumC36065g.f138291O.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[EnumC36065g.f138293P.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[EnumC36065g.f138295Q.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[EnumC36065g.f138297R.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[EnumC36065g.f138299S.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[EnumC36065g.f138301T.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[EnumC36065g.f138308X.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[EnumC36065g.f138309Y.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[EnumC36065g.f138310Z.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[EnumC36065g.f138329u0.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr[EnumC36065g.f138331v0.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr[EnumC36065g.f138333w0.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr[EnumC36065g.f138335x0.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr[EnumC36065g.f138339z0.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr[EnumC36065g.f138337y0.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr[EnumC36065g.f138264A0.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr[EnumC36065g.f138266B0.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr[EnumC36065g.f138268C0.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr[EnumC36065g.f138270D0.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr[EnumC36065g.f138303U.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr[EnumC36065g.f138272E0.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr[EnumC36065g.f138274F0.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr[EnumC36065g.f138276G0.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr[EnumC36065g.f138278H0.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr[EnumC36065g.f138280I0.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr[EnumC36065g.f138282J0.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr[EnumC36065g.f138284K0.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr[EnumC36065g.f138286L0.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr[EnumC36065g.f138288M0.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                iArr[EnumC36065g.f138290N0.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                iArr[EnumC36065g.f138292O0.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                iArr[EnumC36065g.f138296Q0.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                iArr[EnumC36065g.f138294P0.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                iArr[EnumC36065g.f138298R0.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                iArr[EnumC36065g.f138300S0.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                iArr[EnumC36065g.f138302T0.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            f138352a = iArr;
        }
    }

    static {
        Pair pairM122991a;
        EnumC36065g[] enumC36065gArrValues = EnumC36065g.values();
        ArrayList arrayList = new ArrayList(enumC36065gArrValues.length);
        for (EnumC36065g enumC36065g : enumC36065gArrValues) {
            switch (a.f138352a[enumC36065g.ordinal()]) {
                case 1:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C36109b.f138527a);
                    break;
                case 2:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C61885g.f246066b);
                    break;
                case 3:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C6056m.f31702a);
                    break;
                case 4:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C6053j.f31700a);
                    break;
                case 5:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C6050g.f31698a);
                    break;
                case 6:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C42987b.f171364a);
                    break;
                case 7:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C61884f.f246065b);
                    break;
                case 8:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C61883e.f246064b);
                    break;
                case 9:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C6046c.f31695a);
                    break;
                case 10:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C0239b.f1131a);
                    break;
                case 11:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C71647b.f287182a);
                    break;
                case 12:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C78831f.f323495a);
                    break;
                case 13:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C61918b.f246203a);
                    break;
                case 14:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C63600b.f253785a);
                    break;
                case 15:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C61886h.f246067b);
                    break;
                case 16:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C81571j.f337171a);
                    break;
                case 17:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C46153b.f185319a);
                    break;
                case 18:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C77209b.f313730a);
                    break;
                case 19:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C46177b.f185425a);
                    break;
                case 20:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C78827b.f323487a);
                    break;
                case 21:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C23952e.f84152a);
                    break;
                case 22:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C77244b.f313904a);
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C31315b.f117294a);
                    break;
                case 24:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C86767b.f358217a);
                    break;
                case 25:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C6013b.f31449a);
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C7513c.f38782a);
                    break;
                case 27:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C26332b.f95724a);
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C59375b.f235954a);
                    break;
                case 29:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C63618b.f253842a);
                    break;
                case 30:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C71394b.f286184a);
                    break;
                case 31:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C28855c.f107027a);
                    break;
                case 32:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C23919b.f83934a);
                    break;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C53683b.f215129a);
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C33593k0.f126839a);
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C71607b.f286986a);
                    break;
                case 36:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C5967c.f31274a);
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C36130b.f138648a);
                    break;
                case 38:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C31360f.f117453a);
                    break;
                case 39:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C31358d.f117450a);
                    break;
                case 40:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C38690b.f149624a);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C21261b.f73291a);
                    break;
                case 42:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C84767e.f349136a);
                    break;
                case 43:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C84764b.f349134a);
                    break;
                case 44:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C33581e0.f126822a);
                    break;
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C33620y.f126894a);
                    break;
                case 46:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C84770h.f349138a);
                    break;
                case 47:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C81548b.f337109a);
                    break;
                case 48:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C53631d.f214847a);
                    break;
                case 49:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C56869b.f225318a);
                    break;
                case 50:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C56958e.f225632a);
                    break;
                case 51:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C33617w0.f126888a);
                    break;
                case 52:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C38666d.f149567a);
                    break;
                case 53:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C33612u.f126875a);
                    break;
                case 54:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C42816e.f170653a);
                    break;
                case 55:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C21235c.f73216a);
                    break;
                case 56:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C28878d.f107092a);
                    break;
                case 57:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C26392e.f96190a);
                    break;
                case 58:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C67890c.f271439a);
                    break;
                case 59:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C33604q.f126860a);
                    break;
                case 60:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C67123b.f268772a);
                    break;
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C33592k.f126838a);
                    break;
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C33574b.f126813a);
                    break;
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C74751b.f302272a);
                    break;
                case 64:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C74727c.f302168a);
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C86696d.f357792a);
                    break;
                case 66:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C74769b.f302330a);
                    break;
                case 67:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C86840b.f358530a);
                    break;
                case 68:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C84839g.f349392a);
                    break;
                case 69:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C21276c.f73336a);
                    break;
                case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C59460h.f236203a);
                    break;
                case 71:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C7479c.f38629a);
                    break;
                case 72:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C33652d.f127006a);
                    break;
                case 73:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C0214d.f981a);
                    break;
                case 74:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C46011c.f184932a);
                    break;
                case 75:
                    pairM122991a = TuplesKt.m122991a(enumC36065g, C78781c.f323302a);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList.add(pairM122991a);
        }
        map = C41077t.m123602v(arrayList);
        f138351c = 8;
    }

    @Override // j23.InterfaceC36075q
    @NotNull
    /* renamed from: a */
    public InterfaceC36074p<?> mo107862a(@NotNull EnumC36065g viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        return (InterfaceC36074p) C41077t.m123591k(map, viewType);
    }
}

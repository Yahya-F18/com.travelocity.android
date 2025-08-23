package ii2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import ee1.Event;
import ee1.UserAccountImageUploadSelected;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qr1.C62963h;
import re.LoyaltyAccountTraveler;
import re.ProfileEgdsAvatar;
import re.TravelerProfileSummaryResponse;
import re.UniversalProfileAvatarResponse;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;

/* compiled from: Traveler.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a3\u0010\u0007\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\t\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lre/dz;", "traveler", "Lre/wd0;", "travelerProfile", "Lkotlin/Function0;", "", "onAvatarClick", "j", "(Lre/dz;Lre/wd0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Lre/wd0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ii2.i1 */
/* loaded from: classes18.dex */
public final class C34658i1 {
    /* renamed from: f */
    public static final void m103297f(final TravelerProfileSummaryResponse travelerProfileSummaryResponse, @NotNull final Function0<Unit> onAvatarClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC75423c aVar;
        ProfileEgdsAvatar.Icon icon;
        Icon icon2;
        TravelerProfileSummaryResponse.Avatar avatar;
        UniversalProfileAvatarResponse universalProfileAvatarResponse;
        UniversalProfileAvatarResponse.EgdsAvatar egdsAvatar;
        Intrinsics.checkNotNullParameter(onAvatarClick, "onAvatarClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1418851637);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(travelerProfileSummaryResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAvatarClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1418851637, i15, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.AvatarComponent (Traveler.kt:86)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final ProfileEgdsAvatar profileEgdsAvatar = (travelerProfileSummaryResponse == null || (avatar = travelerProfileSummaryResponse.getAvatar()) == null || (universalProfileAvatarResponse = avatar.getUniversalProfileAvatarResponse()) == null || (egdsAvatar = universalProfileAvatarResponse.getEgdsAvatar()) == null) ? null : egdsAvatar.getProfileEgdsAvatar();
            interfaceC3048aMo12172C.mo12271u(1839500955);
            if ((profileEgdsAvatar != null ? profileEgdsAvatar.getImage() : null) != null) {
                aVar = new AbstractC75423c.b(new AbstractC62206h.Remote(profileEgdsAvatar.getImage().getImage().m120543g(), false, null, false, 14, null), null, 2, null);
            } else {
                String token = (profileEgdsAvatar == null || (icon = profileEgdsAvatar.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
                aVar = new AbstractC75423c.a(numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__add_a_photo, null, 2, null);
            }
            interfaceC3048aMo12172C.mo12262r();
            EnumC75422b enumC75422b = EnumC75422b.f305396l;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1839517634);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(profileEgdsAvatar);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ii2.f1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34658i1.m103298g(profileEgdsAvatar, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "avatarComposable");
            interfaceC3048aMo12172C.mo12271u(1839527441);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(travelerProfileSummaryResponse);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ii2.g1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34658i1.m103299h(onAvatarClick, tracking, travelerProfileSummaryResponse);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18407a.m45697b(aVar, enumC75422b, C1998d1.m7352o(C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O2, 7, null), 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), false, interfaceC3048aMo12172C, 3120, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ii2.h1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34658i1.m103300i(travelerProfileSummaryResponse, onAvatarClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m103298g(ProfileEgdsAvatar profileEgdsAvatar, InterfaceC77038w semantics) {
        String strM120541e;
        ProfileEgdsAvatar.Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String description = null;
        if ((profileEgdsAvatar != null ? profileEgdsAvatar.getImage() : null) != null) {
            strM120541e = profileEgdsAvatar.getImage().getImage().m120541e();
        } else {
            if (profileEgdsAvatar != null && (icon = profileEgdsAvatar.getIcon()) != null && (icon2 = icon.getIcon()) != null) {
                description = icon2.getDescription();
            }
            strM120541e = description == null ? "" : description;
        }
        C77035t.m241632d0(semantics, strM120541e);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m103299h(Function0 function0, InterfaceC74590v interfaceC74590v, TravelerProfileSummaryResponse travelerProfileSummaryResponse) {
        TravelerProfileSummaryResponse.Avatar avatar;
        UniversalProfileAvatarResponse universalProfileAvatarResponse;
        UniversalProfileAvatarResponse.Action action;
        List<UniversalProfileAvatarResponse.Analytic> listM201281a;
        UniversalProfileAvatarResponse.Analytic analytic;
        function0.invoke();
        interfaceC74590v.track(new UserAccountImageUploadSelected(new Event(null, null, null, null, 15, null)), (travelerProfileSummaryResponse == null || (avatar = travelerProfileSummaryResponse.getAvatar()) == null || (universalProfileAvatarResponse = avatar.getUniversalProfileAvatarResponse()) == null || (action = universalProfileAvatarResponse.getAction()) == null || (listM201281a = action.m201281a()) == null || (analytic = (UniversalProfileAvatarResponse.Analytic) CollectionsKt.firstOrNull(listM201281a)) == null) ? null : analytic.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m103300i(TravelerProfileSummaryResponse travelerProfileSummaryResponse, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103297f(travelerProfileSummaryResponse, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x027a  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103301j(final re.LoyaltyAccountTraveler r23, final re.TravelerProfileSummaryResponse r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.C34658i1.m103301j(re.dz, re.wd0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m103302k() {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m103303l(LoyaltyAccountTraveler loyaltyAccountTraveler, TravelerProfileSummaryResponse travelerProfileSummaryResponse, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103301j(loyaltyAccountTraveler, travelerProfileSummaryResponse, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

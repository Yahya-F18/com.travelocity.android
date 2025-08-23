package kotlin;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.p063eg.shareduicomponents.customerprofile.C9139R;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p222ey.EGDSAvatarFragment;
import p222ey.UniversalProfileAvatarChangeComponentFragment;
import p307i2.C33519j;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;

/* compiled from: AddOrChangeUserProfilePicWithInitials.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ley/s;", "changeSection", "", "b", "(Landroidx/compose/ui/Modifier;Ley/s;Landroidx/compose/runtime/a;II)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw1.b1 */
/* loaded from: classes18.dex */
public final class C61219b1 {
    @NoTestCoverageGenerated
    /* renamed from: b */
    public static final void m191199b(Modifier modifier, @NotNull final UniversalProfileAvatarChangeComponentFragment changeSection, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(changeSection, "changeSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(978310014);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(changeSection) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(978310014, i16, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfilePicWithInitials (AddOrChangeUserProfilePicWithInitials.kt:29)");
            }
            EGDSAvatarFragment eGDSAvatarFragment = changeSection.getAvatar().getUniversalProfileAvatarFragment().getEgdsAvatar().getEGDSAvatarFragment();
            String text = eGDSAvatarFragment.getText();
            if (text == null) {
                text = String.valueOf(C9139R.string.initials_text);
            }
            EGDSAvatarFragment.Image image = eGDSAvatarFragment.getImage();
            Image image2 = image != null ? image.getImage() : null;
            if (image2 != null) {
                interfaceC3048aMo12172C.mo12271u(-1579413211);
                String strM120543g = image2.m120543g();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                modifier3 = modifier4;
                C18399a0.m45666b(new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null), C3080h.m12843a(C2012h.m7455b(C3519q2.m15206a(modifier4, "GotoSettingSubtitle"), 1.0f, false, 2, null), C2329e.m8723g()), null, null, null, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1572864, 0, 8124);
                interfaceC3048a2.mo12262r();
            } else {
                modifier3 = modifier4;
                interfaceC3048aMo12172C.mo12271u(-1579009839);
                Modifier modifierM6778d = C1882e.m6778d(C3080h.m12843a(C2012h.m7455b(modifier3, 1.0f, false, 2, null), C2329e.m8723g()), C18516a.f60310a.m47354Xl(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C18465v0.m46468a(text, new AbstractC52073a.i(EnumC52076d.f208149f, EnumC52075c.f208141l, C33519j.INSTANCE.m99525a(), null, 8, null), C3519q2.m15206a(Modifier.INSTANCE, "GotoSettingSubtitle"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.i.f208133f << 3) | 384, 56);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61219b1.m191200c(modifier3, changeSection, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m191200c(Modifier modifier, UniversalProfileAvatarChangeComponentFragment universalProfileAvatarChangeComponentFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191199b(modifier, universalProfileAvatarChangeComponentFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

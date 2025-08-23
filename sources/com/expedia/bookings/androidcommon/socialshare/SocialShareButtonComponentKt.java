package com.expedia.bookings.androidcommon.socialshare;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.androidcommon.socialshare.data.ShareDataKt;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.sk3;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import sq2.C69565c;
import sq2.SocialShareActionArgument;
import xb3.EnumC82438h;

/* compiled from: SocialShareButtonComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "viewModel", "Lxb3/h;", "buttonSize", "", "SocialShareButtonComponent", "(Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;Lxb3/h;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SocialShareButtonComponentKt {
    public static final void SocialShareButtonComponent(@NotNull final NewGrowthViewModel viewModel, final EnumC82438h enumC82438h, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        sk3 socialShareStrategy;
        xx1 lineOfBusinessDomain;
        LineOfBusiness lob;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(590270998);
        if ((i14 & 6) == 0) {
            i15 = i14 | ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC82438h) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(590270998, i16, -1, "com.expedia.bookings.androidcommon.socialshare.SocialShareButtonComponent (SocialShareButtonComponent.kt:17)");
            }
            if (((Boolean) C53493s2.m167614a(viewModel.getShouldShow(), Boolean.FALSE, null, interfaceC3048aMo12172C, 48, 2).getValue()).booleanValue()) {
                ShareData shareData = viewModel.getShareData();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "SocialShareButton");
                if (shareData == null || (socialShareStrategy = shareData.getSocialShareStrategy()) == null) {
                    socialShareStrategy = sk3.f200873p;
                }
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                if (shareData == null || (lob = shareData.getLob()) == null || (lineOfBusinessDomain = ShareDataKt.toLineOfBusinessDomain(lob)) == null) {
                    lineOfBusinessDomain = xx1.f206412p;
                }
                AbstractC46506w0.Present presentM146518b = companion.m146518b(lineOfBusinessDomain);
                SocialShareActionArgument socialShareActionArgument = viewModel.getSocialShareActionArgument();
                String pageId = shareData != null ? shareData.getPageId() : null;
                if (pageId == null) {
                    pageId = "";
                }
                AbstractC46506w0.Present presentM146518b2 = companion.m146518b(pageId);
                interfaceC3048aMo12172C.mo12271u(516730840);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.socialshare.v
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.f159932a;
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(516732120);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.bookings.androidcommon.socialshare.w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.f159932a;
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C69565c.m217260b(socialShareStrategy, presentM146518b2, presentM146518b, null, null, null, null, null, false, null, null, null, modifierM15206a, socialShareActionArgument, enumC82438h, false, function0, (Function0) objMo12199O2, interfaceC3048a2, 0, (SocialShareActionArgument.f278860h << 9) | 14352768 | (57344 & (i16 << 9)), 4088);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.socialshare.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SocialShareButtonComponentKt.SocialShareButtonComponent$lambda$4(viewModel, enumC82438h, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SocialShareButtonComponent$lambda$4(NewGrowthViewModel newGrowthViewModel, EnumC82438h enumC82438h, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SocialShareButtonComponent(newGrowthViewModel, enumC82438h, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

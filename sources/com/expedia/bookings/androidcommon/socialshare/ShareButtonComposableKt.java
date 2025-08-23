package com.expedia.bookings.androidcommon.socialshare;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xb3.EnumC82438h;

/* compiled from: ShareButtonComposable.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "viewModel", "", "shouldUseSocialShareButton", "Lxb3/h;", "buttonSize", "", "ShareButtonComposable", "(Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;ZLxb3/h;Landroidx/compose/runtime/a;II)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ShareButtonComposableKt {
    public static final void ShareButtonComposable(@NotNull final NewGrowthViewModel viewModel, final boolean z14, EnumC82438h enumC82438h, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-845078642);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC82438h) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                enumC82438h = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-845078642, i16, -1, "com.expedia.bookings.androidcommon.socialshare.ShareButtonComposable (ShareButtonComposable.kt:10)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-80798816);
                SocialShareButtonComponentKt.SocialShareButtonComponent(viewModel, enumC82438h, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-80729035);
                GrowthComposeKt.GrowthShareButton(viewModel, interfaceC3048aMo12172C, i16 & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final EnumC82438h enumC82438h2 = enumC82438h;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.socialshare.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShareButtonComposableKt.ShareButtonComposable$lambda$0(viewModel, z14, enumC82438h2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareButtonComposable$lambda$0(NewGrowthViewModel newGrowthViewModel, boolean z14, EnumC82438h enumC82438h, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ShareButtonComposable(newGrowthViewModel, z14, enumC82438h, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

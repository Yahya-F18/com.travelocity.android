package com.expedia.bookings.androidcommon.mojo.adapters.extension.share;

import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.extensions.control.share.tripsharev1.TripShareV1;
import hz2.C33416e;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import s72.C68036l;
import sq2.C69576h0;
import sq2.SocialShareData;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: ShareTripItem.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/extensions/control/share/tripsharev1/TripShareV1;", "data", "", "ShareTripItem", "(Lcom/expediagroup/ui/platform/mojo/extensions/control/share/tripsharev1/TripShareV1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ShareTripItemKt {
    public static final void ShareTripItem(@NotNull final TripShareV1 data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(56503175);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(56503175, i15, -1, "com.expedia.bookings.androidcommon.mojo.adapters.extension.share.ShareTripItem (ShareTripItem.kt:16)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String iconID = data.getIconID();
            if (iconID == null) {
                iconID = MJExtensionShareKt.SHARE_TRIP_DEFAULT_ICON_ID;
            }
            int iM213517a = C68036l.m213517a(context, iconID);
            AbstractC82441k.Overlay overlay = new AbstractC82441k.Overlay(EnumC82438h.f340259m);
            AbstractC82436f.Leading leading = new AbstractC82436f.Leading(iM213517a, data.getIconDescription());
            MJExtensionShare mJExtensionShare = MJExtensionShare.INSTANCE;
            final SocialShareData socialShareDataProcessShareData = mJExtensionShare.processShareData(data, leading, overlay, mJExtensionShare.processSocialShareActionArgument(mJExtensionShare.processDestinationData(data)));
            C33416e.f126056a.m99020b(C76975c.m241308e(1013832927, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.extension.share.ShareTripItemKt.ShareTripItem.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1013832927, i16, -1, "com.expedia.bookings.androidcommon.mojo.adapters.extension.share.ShareTripItem.<anonymous> (ShareTripItem.kt:37)");
                    }
                    C69576h0.m217280A(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b)), socialShareDataProcessShareData, null, null, null, null, interfaceC3048a2, SocialShareData.f278902l << 3, 60);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.extension.share.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShareTripItemKt.ShareTripItem$lambda$0(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareTripItem$lambda$0(TripShareV1 tripShareV1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShareTripItem(tripShareV1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

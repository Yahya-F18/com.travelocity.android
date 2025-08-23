package com.expedia.bookings.utils.raf;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import p607t1.C71327f;

/* compiled from: ReferFriendHelper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "top", "storefrontPadding", "(Landroidx/compose/ui/Modifier;ILandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ReferFriendHelperKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier storefrontPadding(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12271u(297970641);
        if ((i16 & 1) != 0) {
            i14 = C18515R.dimen.spacing__6x;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(297970641, i15, -1, "com.expedia.bookings.utils.raf.storefrontPadding (ReferFriendHelper.kt:110)");
        }
        Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(modifier, 0.0f, 1, null), 0.0f, C71327f.m223050a(i14, interfaceC3048a, (i15 >> 3) & 14), 0.0f, 0.0f, 13, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM7352o;
    }
}

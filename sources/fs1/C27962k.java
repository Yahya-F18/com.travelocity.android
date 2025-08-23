package fs1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC63015x;

/* compiled from: DefaultNotificationItem.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001ae\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lqs1/x$b;", "model", "Lkotlin/Function0;", "", "onItemClick", "inverseReadStateAction", "deleteNotificationAction", "unsubscribeAction", "onActionsMenuClick", "b", "(Landroidx/compose/ui/Modifier;Lqs1/x$b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fs1.k */
/* loaded from: classes18.dex */
public final class C27962k {
    /* renamed from: b */
    public static final void m83314b(@NotNull final Modifier modifier, @NotNull final AbstractC63015x.b model, @NotNull final Function0<Unit> onItemClick, @NotNull final Function0<Unit> inverseReadStateAction, @NotNull final Function0<Unit> deleteNotificationAction, @NotNull final Function0<Unit> unsubscribeAction, @NotNull final Function0<Unit> onActionsMenuClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(inverseReadStateAction, "inverseReadStateAction");
        Intrinsics.checkNotNullParameter(deleteNotificationAction, "deleteNotificationAction");
        Intrinsics.checkNotNullParameter(unsubscribeAction, "unsubscribeAction");
        Intrinsics.checkNotNullParameter(onActionsMenuClick, "onActionsMenuClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-770229040);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(model) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onItemClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(inverseReadStateAction) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(deleteNotificationAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(unsubscribeAction) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onActionsMenuClick) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-770229040, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.DefaultNotificationItem (DefaultNotificationItem.kt:15)");
            }
            C27974w.m83323h(modifier, model, onItemClick, inverseReadStateAction, deleteNotificationAction, unsubscribeAction, onActionsMenuClick, null, interfaceC3048aMo12172C, (i15 & 14) | 12582912 | (i15 & 112) | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (i15 & 3670016));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27962k.m83315c(modifier, model, onItemClick, inverseReadStateAction, deleteNotificationAction, unsubscribeAction, onActionsMenuClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m83315c(Modifier modifier, AbstractC63015x.b bVar, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83314b(modifier, bVar, function0, function02, function03, function04, function05, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

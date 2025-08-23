package fs1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qs1.AbstractC63015x;

/* compiled from: BookingConfirmationNotificationItem.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0087\u0001\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lqs1/x$a;", "model", "Lkotlin/Function0;", "", "inverseReadStateAction", "deleteNotificationAction", "unsubscribeAction", "onActionsMenuClick", "onImageImpression", "Lkotlin/Function1;", "", "onViewReceiptClick", "onItemClick", "b", "(Landroidx/compose/ui/Modifier;Lqs1/x$a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fs1.i */
/* loaded from: classes18.dex */
public final class C27960i {

    /* compiled from: BookingConfirmationNotificationItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs1.i$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63015x.a f103633d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f103634e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f103635f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC63015x.a aVar, Function0<Unit> function0, Function1<? super String, Unit> function1) {
            this.f103633d = aVar;
            this.f103634e = function0;
            this.f103635f = function1;
        }

        /* renamed from: a */
        public final void m83312a(Modifier it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(it) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-698228554, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.BookingConfirmationNotificationItem.<anonymous> (BookingConfirmationNotificationItem.kt:29)");
            }
            C27957g.m83288h(C1998d1.m7352o(it, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), this.f103633d.getBookingConfirmation(), this.f103634e, this.f103635f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m83312a(modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m83310b(@NotNull final Modifier modifier, @NotNull final AbstractC63015x.a model, @NotNull final Function0<Unit> inverseReadStateAction, @NotNull final Function0<Unit> deleteNotificationAction, @NotNull final Function0<Unit> unsubscribeAction, @NotNull final Function0<Unit> onActionsMenuClick, @NotNull final Function0<Unit> onImageImpression, @NotNull final Function1<? super String, Unit> onViewReceiptClick, @NotNull final Function0<Unit> onItemClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(inverseReadStateAction, "inverseReadStateAction");
        Intrinsics.checkNotNullParameter(deleteNotificationAction, "deleteNotificationAction");
        Intrinsics.checkNotNullParameter(unsubscribeAction, "unsubscribeAction");
        Intrinsics.checkNotNullParameter(onActionsMenuClick, "onActionsMenuClick");
        Intrinsics.checkNotNullParameter(onImageImpression, "onImageImpression");
        Intrinsics.checkNotNullParameter(onViewReceiptClick, "onViewReceiptClick");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1294185476);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(model) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(inverseReadStateAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(deleteNotificationAction) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(unsubscribeAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onActionsMenuClick) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onImageImpression) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onViewReceiptClick) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onItemClick) ? 67108864 : 33554432;
        }
        if ((38347923 & i15) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1294185476, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.notifications.BookingConfirmationNotificationItem (BookingConfirmationNotificationItem.kt:19)");
            }
            int i16 = (i15 & 14) | 12582912 | (i15 & 112) | ((i15 >> 18) & 896);
            int i17 = i15 << 3;
            C27974w.m83323h(modifier, model, onItemClick, inverseReadStateAction, deleteNotificationAction, unsubscribeAction, onActionsMenuClick, C76975c.m241308e(-698228554, true, new a(model, onImageImpression, onViewReceiptClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i17 & 3670016) | i16 | (i17 & 7168) | (57344 & i17) | (458752 & i17));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27960i.m83311c(modifier, model, inverseReadStateAction, deleteNotificationAction, unsubscribeAction, onActionsMenuClick, onImageImpression, onViewReceiptClick, onItemClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m83311c(Modifier modifier, AbstractC63015x.a aVar, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function1 function1, Function0 function06, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83310b(modifier, aVar, function0, function02, function03, function04, function05, function1, function06, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

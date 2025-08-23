package jv2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18518c;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import t50.TripsUIButton;
import ta0.TripsUIManageParticipantButton;
import ta0.TripsUIManageParticipantConfirmationDialog;
import ta0.TripsUIManageParticipantsSheetSection;
import ta0.TripsUIManageParticipantsSheetSectionItem;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: ManageParticipantsList.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001au\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00002\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00002\u001c\u0010\u000e\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0011\u001a\u00020\r2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001au\u0010\u0013\u001a\u00020\r2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00002\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00002\u001c\u0010\u000e\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u0010\u001ai\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00002\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00002\u001c\u0010\u000e\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ln0/i1;", "", "Lta0/o0;", "sections", "Landroidx/compose/ui/Modifier;", "modifier", "", "enableButtons", "Lta0/t$b;", "selectedDialogFragment", "showDialog", "Lkotlin/Function1;", "Ltv2/l0;", "", "onResult", "j", "(Ln0/i1;Landroidx/compose/ui/Modifier;Ln0/i1;Ln0/i1;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "(Ln0/i1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "q", "Lta0/o0$a;", "item", "l", "(Landroidx/compose/ui/Modifier;Lta0/o0$a;Ln0/i1;Ln0/i1;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "s", "(Landroidx/compose/ui/Modifier;Lta0/o0$a;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jv2.r */
/* loaded from: classes2.dex */
public final class C38295r {
    /* renamed from: j */
    public static final void m114630j(@NotNull final InterfaceC53449i1<List<TripsUIManageParticipantsSheetSection>> sections, @NotNull final Modifier modifier, @NotNull final InterfaceC53449i1<Boolean> enableButtons, @NotNull final InterfaceC53449i1<TripsUIManageParticipantButton.Dialog> selectedDialogFragment, @NotNull final InterfaceC53449i1<Boolean> showDialog, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(enableButtons, "enableButtons");
        Intrinsics.checkNotNullParameter(selectedDialogFragment, "selectedDialogFragment");
        Intrinsics.checkNotNullParameter(showDialog, "showDialog");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1347829140);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(sections) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enableButtons) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(selectedDialogFragment) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showDialog) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1347829140, i15, -1, "com.eg.shareduicomponents.trips.participants.ManageParticipantsList (ManageParticipantsList.kt:39)");
            }
            int i16 = i15 & WebSocketProtocol.PAYLOAD_SHORT;
            m114637q(sections, modifier, enableButtons, selectedDialogFragment, showDialog, onResult, interfaceC3048aMo12172C, i15 & 524286);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            m114642v(sections, modifier, interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38295r.m114631k(sections, modifier, enableButtons, selectedDialogFragment, showDialog, onResult, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m114631k(InterfaceC53449i1 interfaceC53449i1, Modifier modifier, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m114630j(interfaceC53449i1, modifier, interfaceC53449i12, interfaceC53449i13, interfaceC53449i14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m114632l(final Modifier modifier, final TripsUIManageParticipantsSheetSection.Item item, final InterfaceC53449i1<Boolean> interfaceC53449i1, final InterfaceC53449i1<TripsUIManageParticipantButton.Dialog> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13, final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        int i16;
        boolean z14;
        TripsUIManageParticipantButton.Dialog value;
        final InterfaceC53449i1<Boolean> interfaceC53449i14 = interfaceC53449i13;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1499710560);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(item) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1499710560, i15, -1, "com.eg.shareduicomponents.trips.participants.ParticipantRow (ManageParticipantsList.kt:106)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM7573h, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 1, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7424e(), cVarM12806i, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            AbstractC75423c.c cVar = new AbstractC75423c.c(item.getTripsUIManageParticipantsSheetSectionItem().getAvatar().getTripsUITextAvatar().getText());
            EnumC75422b enumC75422b = EnumC75422b.f305395k;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(442590934);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function1() { // from class: jv2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C38295r.m114635o((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18407a.m45697b(cVar, enumC75422b, C77028m.m241495c(companion3, (Function1) objMo12199O), false, interfaceC3048aMo12172C, 3120, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion3, c18518c.m48120B5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(item.getTripsUIManageParticipantsSheetSectionItem().getText(), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 60);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C2043r1.m7557A(companion3, c18518c.m48128C5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            TripsUIManageParticipantsSheetSectionItem.ManageParticipantButton manageParticipantButton = item.getTripsUIManageParticipantsSheetSectionItem().getManageParticipantButton();
            TripsUIManageParticipantButton tripsUIManageParticipantButton = manageParticipantButton != null ? manageParticipantButton.getTripsUIManageParticipantButton() : null;
            interfaceC3048aMo12172C.mo12271u(-1854765665);
            if (tripsUIManageParticipantButton == null) {
                interfaceC53449i14 = interfaceC53449i13;
            } else {
                final TripsUIButton tripsUIButton = tripsUIManageParticipantButton.getButton().getTripsUIButton();
                final TripsUIManageParticipantButton.Dialog dialog = tripsUIManageParticipantButton.getDialog();
                Modifier modifierM15206a = C3519q2.m15206a(companion3, "ManageParticipantsSheet_LeaveRemoveButton");
                AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
                String primary = tripsUIButton.getPrimary();
                boolean zBooleanValue = interfaceC53449i1.getValue().booleanValue();
                String accessibility = tripsUIButton.getAccessibility();
                interfaceC3048aMo12172C.mo12271u(442623221);
                int i18 = 57344 & i15;
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(dialog) | ((i15 & 7168) == 2048) | (i18 == 16384) | interfaceC3048aMo12172C.mo12203Q(tripsUIButton) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion4.m12453a()) {
                    interfaceC53449i14 = interfaceC53449i13;
                    i16 = i15;
                    z14 = false;
                    Function0 function0 = new Function0() { // from class: jv2.o
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38295r.m114633m(interfaceC53449i12, dialog, interfaceC53449i14, tripsUIButton, tracking);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function0);
                    objMo12199O2 = function0;
                } else {
                    interfaceC53449i14 = interfaceC53449i13;
                    i16 = i15;
                    z14 = false;
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45619h(tertiary, (Function0) objMo12199O2, modifierM15206a, null, primary, null, false, zBooleanValue, false, null, accessibility, interfaceC3048aMo12172C, 390, 0, 872);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12271u(-1854730959);
                if (interfaceC53449i14.getValue().booleanValue() && (value = interfaceC53449i12.getValue()) != null) {
                    TripsUIManageParticipantConfirmationDialog tripsUIManageParticipantConfirmationDialog = value.getTripsUIManageParticipantConfirmationDialog();
                    interfaceC3048aMo12172C.mo12271u(859338990);
                    boolean z15 = i18 == 16384 ? true : z14;
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O3 == companion4.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: jv2.p
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C38295r.m114634n(interfaceC53449i14);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C38282h.m114569g(tripsUIManageParticipantConfirmationDialog, function1, (Function0) objMo12199O3, interfaceC3048aMo12172C, (i16 >> 12) & 112);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38295r.m114636p(modifier, item, interfaceC53449i1, interfaceC53449i12, interfaceC53449i14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m114633m(InterfaceC53449i1 interfaceC53449i1, TripsUIManageParticipantButton.Dialog dialog, InterfaceC53449i1 interfaceC53449i12, TripsUIButton tripsUIButton, InterfaceC74590v interfaceC74590v) {
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;
        interfaceC53449i1.setValue(dialog);
        interfaceC53449i12.setValue(Boolean.TRUE);
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUIButton.getClickAnalytics();
        if (clickAnalytics != null && (uisPrimeClientSideAnalytics = clickAnalytics.getUisPrimeClientSideAnalytics()) != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m114634n(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m114635o(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m114636p(Modifier modifier, TripsUIManageParticipantsSheetSection.Item item, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m114632l(modifier, item, interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m114637q(InterfaceC53449i1<List<TripsUIManageParticipantsSheetSection>> interfaceC53449i1, final Modifier modifier, final InterfaceC53449i1<Boolean> interfaceC53449i12, final InterfaceC53449i1<TripsUIManageParticipantButton.Dialog> interfaceC53449i13, final InterfaceC53449i1<Boolean> interfaceC53449i14, final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        final InterfaceC53449i1<List<TripsUIManageParticipantsSheetSection>> interfaceC53449i15;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1769922279);
        if ((i14 & 6) == 0) {
            interfaceC53449i15 = interfaceC53449i1;
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i15) ? 4 : 2) | i14;
        } else {
            interfaceC53449i15 = interfaceC53449i1;
            i15 = i14;
        }
        Modifier modifier2 = modifier;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 32 : 16;
        }
        InterfaceC53449i1<Boolean> interfaceC53449i16 = interfaceC53449i12;
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i16) ? 256 : 128;
        }
        InterfaceC53449i1<TripsUIManageParticipantButton.Dialog> interfaceC53449i17 = interfaceC53449i13;
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i17) ? 2048 : 1024;
        }
        InterfaceC53449i1<Boolean> interfaceC53449i18 = interfaceC53449i14;
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i18) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function12 = function1;
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1769922279, i15, -1, "com.eg.shareduicomponents.trips.participants.ParticipantsList (ManageParticipantsList.kt:80)");
            }
            for (TripsUIManageParticipantsSheetSection tripsUIManageParticipantsSheetSection : interfaceC53449i15.getValue()) {
                interfaceC3048aMo12172C.mo12271u(753194914);
                String content = tripsUIManageParticipantsSheetSection.getContent();
                if (content == null || StringsKt.m130339n0(content)) {
                    Iterator<T> it = tripsUIManageParticipantsSheetSection.m224733b().iterator();
                    while (it.hasNext()) {
                        m114632l(modifier2, (TripsUIManageParticipantsSheetSection.Item) it.next(), interfaceC53449i16, interfaceC53449i17, interfaceC53449i18, function12, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (458752 & i15));
                        modifier2 = modifier;
                        interfaceC53449i16 = interfaceC53449i12;
                        interfaceC53449i17 = interfaceC53449i13;
                        interfaceC53449i18 = interfaceC53449i14;
                        function12 = function1;
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier;
                interfaceC53449i16 = interfaceC53449i12;
                interfaceC53449i17 = interfaceC53449i13;
                interfaceC53449i18 = interfaceC53449i14;
                function12 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38295r.m114638r(interfaceC53449i15, modifier, interfaceC53449i12, interfaceC53449i13, interfaceC53449i14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m114638r(InterfaceC53449i1 interfaceC53449i1, Modifier modifier, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m114637q(interfaceC53449i1, modifier, interfaceC53449i12, interfaceC53449i13, interfaceC53449i14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m114639s(final Modifier modifier, final TripsUIManageParticipantsSheetSection.Item item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(630755615);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(item) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(630755615, i15, -1, "com.eg.shareduicomponents.trips.participants.PendingParticipantRow (ManageParticipantsList.kt:176)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM7573h, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC75423c.c cVar = new AbstractC75423c.c(item.getTripsUIManageParticipantsSheetSectionItem().getAvatar().getTripsUITextAvatar().getText());
            EnumC75422b enumC75422b = EnumC75422b.f305395k;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1004244210);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: jv2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C38295r.m114640t((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18407a.m45697b(cVar, enumC75422b, C77028m.m241495c(companion2, (Function1) objMo12199O), false, interfaceC3048aMo12172C, 3120, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(item.getTripsUIManageParticipantsSheetSectionItem().getText(), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 60);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38295r.m114641u(modifier, item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m114640t(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m114641u(Modifier modifier, TripsUIManageParticipantsSheetSection.Item item, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114639s(modifier, item, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m114642v(final InterfaceC53449i1<List<TripsUIManageParticipantsSheetSection>> interfaceC53449i1, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-873337672);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-873337672, i16, -1, "com.eg.shareduicomponents.trips.participants.PendingParticipantsList (ManageParticipantsList.kt:56)");
            }
            for (TripsUIManageParticipantsSheetSection tripsUIManageParticipantsSheetSection : interfaceC53449i1.getValue()) {
                interfaceC3048aMo12172C.mo12271u(-1609407325);
                String content = tripsUIManageParticipantsSheetSection.getContent();
                if (content != null && content.length() > 0) {
                    C18465v0.m46468a(tripsUIManageParticipantsSheetSection.getContent(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "ManageParticipantsSheet_PendingParticipants"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                    Iterator<T> it = tripsUIManageParticipantsSheetSection.m224733b().iterator();
                    while (it.hasNext()) {
                        m114639s(modifier, (TripsUIManageParticipantsSheetSection.Item) it.next(), interfaceC3048aMo12172C, (i16 >> 3) & 14);
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38295r.m114643w(interfaceC53449i1, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m114643w(InterfaceC53449i1 interfaceC53449i1, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114642v(interfaceC53449i1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

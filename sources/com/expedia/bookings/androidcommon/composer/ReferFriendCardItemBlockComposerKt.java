package com.expedia.bookings.androidcommon.composer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.ReferAFriendClickAction;
import com.expedia.bookings.androidcommon.action.ReferFriendTrackingAction;
import com.expedia.bookings.androidcommon.uilistitem.ReferAFriendTileItem;
import com.expedia.bookings.androidcommon.uilistitem.ReferFriendCardItem;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C20486m1;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p396l2.C42769r;
import rr1.AbstractC65899b;
import sb3.EnumC68177b;
import vq1.C78233p;
import vq1.ComposableSize;

/* compiled from: ReferFriendCardItemBlockComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001aC\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u0011²\u0006\u000e\u0010\u000f\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0010\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/ReferFriendCardItem;", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "showBorder", "Lsb3/b;", "background", "Lkotlin/Function1;", "", "", "onAction", "UseSharedUIMessagingCard", "(Lcom/expedia/bookings/androidcommon/uilistitem/ReferFriendCardItem;Landroidx/compose/ui/Modifier;ZLsb3/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ReferFriendCardItemBlockComposerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void UseSharedUIMessagingCard(ReferFriendCardItem referFriendCardItem, final Modifier modifier, final boolean z14, final EnumC68177b enumC68177b, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        ReferFriendCardItem referFriendCardItem2;
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(302686735);
        if ((i14 & 6) == 0) {
            referFriendCardItem2 = referFriendCardItem;
            i15 = (interfaceC3048aMo12172C.mo12268t(referFriendCardItem2) ? 4 : 2) | i14;
        } else {
            referFriendCardItem2 = referFriendCardItem;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC68177b) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(302686735, i15, -1, "com.expedia.bookings.androidcommon.composer.UseSharedUIMessagingCard (ReferFriendCardItemBlockComposer.kt:71)");
            }
            final ReferAFriendTileItem tile = referFriendCardItem2.getTile();
            interfaceC3048aMo12172C.mo12271u(-639515038);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-639513374);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            String title = tile.getTitle();
            String subtitle = tile.getSubtitle();
            if (subtitle == null) {
                subtitle = "";
            }
            AbstractC65899b icon = tile.getIcon();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, referFriendCardItem2.getId());
            interfaceC3048aMo12172C.mo12271u(-639502959);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ReferFriendCardItemBlockComposerKt.UseSharedUIMessagingCard$lambda$7$lambda$6(interfaceC53434f12, interfaceC53434f1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O3);
            String id4 = referFriendCardItem2.getId();
            ComposableSize composableSize = new ComposableSize(interfaceC53434f12.getIntValue(), interfaceC53434f1.getIntValue());
            interfaceC3048aMo12172C.mo12271u(-639491028);
            int i16 = 57344 & i15;
            boolean z15 = i16 == 16384;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ReferFriendCardItemBlockComposerKt.UseSharedUIMessagingCard$lambda$9$lambda$8(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, id4, composableSize, false, false, true, null, (Function0) objMo12199O4, 44, null);
            interfaceC3048aMo12172C.mo12271u(-639507693);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(tile) | (i16 == 16384);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ReferFriendCardItemBlockComposerKt.UseSharedUIMessagingCard$lambda$11$lambda$10(function1, tile);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C20486m1.m59757z(modifierM245735z, title, subtitle, icon, (Function0) objMo12199O5, z14, null, null, null, null, null, null, null, null, null, null, null, enumC68177b, false, interfaceC3048a2, ((i15 << 9) & 458752) | 1572864, (i15 << 12) & 29360128, 393088);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final ReferFriendCardItem referFriendCardItem3 = referFriendCardItem2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.composer.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ReferFriendCardItemBlockComposerKt.UseSharedUIMessagingCard$lambda$12(referFriendCardItem3, modifier, z14, enumC68177b, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UseSharedUIMessagingCard$lambda$11$lambda$10(Function1 function1, ReferAFriendTileItem referAFriendTileItem) {
        function1.invoke(new ReferAFriendClickAction(referAFriendTileItem.getAction()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UseSharedUIMessagingCard$lambda$12(ReferFriendCardItem referFriendCardItem, Modifier modifier, boolean z14, EnumC68177b enumC68177b, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        UseSharedUIMessagingCard(referFriendCardItem, modifier, z14, enumC68177b, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UseSharedUIMessagingCard$lambda$7$lambda$6(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        interfaceC53434f1.setIntValue(C42769r.m134845f(layoutCoordinates.mo14052b()));
        interfaceC53434f12.setIntValue(C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UseSharedUIMessagingCard$lambda$9$lambda$8(Function1 function1) {
        function1.invoke(ReferFriendTrackingAction.INSTANCE);
        return Unit.f159932a;
    }
}

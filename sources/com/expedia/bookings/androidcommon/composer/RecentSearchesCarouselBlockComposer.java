package com.expedia.bookings.androidcommon.composer;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.RecentSearchesCarouselAction;
import com.expedia.bookings.androidcommon.action.RecentSearchesCarouselInteraction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexSuccessAction;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.RecentSearchCarouselItem;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsKt;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionUISPrimeAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUISlimCard;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import com.expedia.bookings.data.sdui.trips.TripsSlimCardSubTextFactory;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import hb2.EnumC31686a;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46540c;
import md0.vr0;
import md3.AbstractC52077e;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollVisibleItemStyle;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: RecentSearchesCarouselBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J?\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011JQ\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0003¢\u0006\u0004\b\u0016\u0010\u0017J_\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u001c\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"JG\u0010&\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0#2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0015¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(¨\u0006,²\u0006\u0018\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010*\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010+\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/RecentSearchesCarouselBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;", "Lcom/expedia/bookings/data/sdui/trips/TripsSlimCardSubTextFactory;", "tripsSlimCardSubTextFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/TripsSlimCardSubTextFactory;)V", "block", "Lkotlin/Function1;", "", "", "onAction", "Ln0/i1;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUISlimCard;", "recentSearchList", "Carousel", "(Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Landroidx/compose/ui/Modifier;", "modifier", "RecentSearchCard", "(Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;Lkotlin/jvm/functions/Function1;ILandroidx/compose/ui/Modifier;Ln0/i1;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "Lhb2/a;", "type", "card", "handleClickAction", "(Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;Ltz2/v;Lhb2/a;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookings/data/sdui/trips/SDUISlimCard;Ln0/i1;I)V", "list", "deleteIndex", "getNewList", "(Ljava/util/List;I)Ljava/util/List;", "", "", "additionalContextArgs", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/data/sdui/trips/TripsSlimCardSubTextFactory;", "rememberedOnAction", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class RecentSearchesCarouselBlockComposer extends AbstractBlockComposer<RecentSearchCarouselItem> {
    public static final int $stable = 0;

    @NotNull
    private final TripsSlimCardSubTextFactory tripsSlimCardSubTextFactory;

    /* compiled from: RecentSearchesCarouselBlockComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC31686a.values().length];
            try {
                iArr[EnumC31686a.f119148d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC31686a.f119149e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RecentSearchesCarouselBlockComposer(@NotNull TripsSlimCardSubTextFactory tripsSlimCardSubTextFactory) {
        Intrinsics.checkNotNullParameter(tripsSlimCardSubTextFactory, "tripsSlimCardSubTextFactory");
        this.tripsSlimCardSubTextFactory = tripsSlimCardSubTextFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Carousel(final RecentSearchCarouselItem recentSearchCarouselItem, final Function1<Object, Unit> function1, InterfaceC53449i1<List<SDUISlimCard>> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53449i1<List<SDUISlimCard>> interfaceC53449i12 = interfaceC53449i1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-786137703);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(recentSearchCarouselItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(this) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-786137703, i15, -1, "com.expedia.bookings.androidcommon.composer.RecentSearchesCarouselBlockComposer.Carousel (RecentSearchesCarouselBlockComposer.kt:108)");
            }
            if (interfaceC53449i12.getValue().size() == 1) {
                interfaceC3048aMo12172C.mo12271u(-720493397);
                int i16 = (i15 & 14) | 384 | (i15 & 112);
                int i17 = i15 << 6;
                RecentSearchCard(recentSearchCarouselItem, function1, 0, C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), interfaceC53449i1, interfaceC3048aMo12172C, i16 | (57344 & i17) | (i17 & 458752), 0);
                interfaceC53449i12 = interfaceC53449i1;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-720188481);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "RecentSearchSlimCardCarousel");
                int size = interfaceC53449i12.getValue().size();
                CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle = new CarouselFreeScrollVisibleItemStyle(1, 2, 3);
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                C46540c.m146582g(size, modifierM15206a, null, null, carouselFreeScrollVisibleItemStyle, null, new AbstractC53901a.a(c18518c.m48144E5(interfaceC3048aMo12172C, i18), c18518c.m48144E5(interfaceC3048aMo12172C, i18), c18518c.m48144E5(interfaceC3048aMo12172C, i18), null), null, false, false, null, null, null, null, C76975c.m241308e(1019575942, true, new Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.RecentSearchesCarouselBlockComposer.Carousel.1
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a2, Integer num2) {
                        invoke(interfaceC2021k, num.intValue(), interfaceC3048a2, num2.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC2021k EGDSCarousel, int i19, InterfaceC3048a interfaceC3048a2, int i24) {
                        Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
                        if ((i24 & 48) == 0) {
                            i24 |= interfaceC3048a2.mo12283y(i19) ? 32 : 16;
                        }
                        if ((i24 & 145) == 144 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1019575942, i24, -1, "com.expedia.bookings.androidcommon.composer.RecentSearchesCarouselBlockComposer.Carousel.<anonymous> (RecentSearchesCarouselBlockComposer.kt:134)");
                        }
                        RecentSearchesCarouselBlockComposer.this.RecentSearchCard(recentSearchCarouselItem, function1, i19, Modifier.INSTANCE, interfaceC53449i12, interfaceC3048a2, ((i24 << 3) & 896) | 3072, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (CarouselFreeScrollVisibleItemStyle.f216068d << 12) | 100663344 | (AbstractC53901a.a.f216054e << 18), 24576, 16044);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.composer.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecentSearchesCarouselBlockComposer.Carousel$lambda$2(this.f47478d, recentSearchCarouselItem, function1, interfaceC53449i12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Carousel$lambda$2(RecentSearchesCarouselBlockComposer recentSearchesCarouselBlockComposer, RecentSearchCarouselItem recentSearchCarouselItem, Function1 function1, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        recentSearchesCarouselBlockComposer.Carousel(recentSearchCarouselItem, function1, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<Object, Unit> Content$lambda$0(InterfaceC53426d3<? extends Function1<Object, Unit>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01cf A[LOOP:0: B:97:0x01c9->B:99:0x01cf, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void RecentSearchCard(final com.expedia.bookings.androidcommon.uilistitem.RecentSearchCarouselItem r38, final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r39, final int r40, androidx.compose.p019ui.Modifier r41, final kotlin.InterfaceC53449i1<java.util.List<com.expedia.bookings.data.sdui.trips.SDUISlimCard>> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.composer.RecentSearchesCarouselBlockComposer.RecentSearchCard(com.expedia.bookings.androidcommon.uilistitem.RecentSearchCarouselItem, kotlin.jvm.functions.Function1, int, androidx.compose.ui.Modifier, n0.i1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecentSearchCard$lambda$10$lambda$9(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        interfaceC53434f1.setIntValue(C42769r.m134845f(layoutCoordinates.mo14052b()));
        interfaceC53434f12.setIntValue(C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecentSearchCard$lambda$13$lambda$12(InterfaceC74590v interfaceC74590v, SDUISlimCard sDUISlimCard) {
        SDUIImpressionUISPrimeAnalytics uisPrimeAnalytics;
        SDUIEventType eventType;
        SDUIImpressionUISPrimeAnalytics uisPrimeAnalytics2;
        SDUIImpressionUISPrimeAnalytics uisPrimeAnalytics3;
        SDUIImpressionAnalytics impressionAnalytics = sDUISlimCard.getImpressionAnalytics();
        vr0 vr0VarValueOf = null;
        String linkName = (impressionAnalytics == null || (uisPrimeAnalytics3 = impressionAnalytics.getUisPrimeAnalytics()) == null) ? null : uisPrimeAnalytics3.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        SDUIImpressionAnalytics impressionAnalytics2 = sDUISlimCard.getImpressionAnalytics();
        String referrerId = (impressionAnalytics2 == null || (uisPrimeAnalytics2 = impressionAnalytics2.getUisPrimeAnalytics()) == null) ? null : uisPrimeAnalytics2.getReferrerId();
        String str = referrerId != null ? referrerId : "";
        SDUIImpressionAnalytics impressionAnalytics3 = sDUISlimCard.getImpressionAnalytics();
        if (impressionAnalytics3 != null && (uisPrimeAnalytics = impressionAnalytics3.getUisPrimeAnalytics()) != null && (eventType = uisPrimeAnalytics.getEventType()) != null) {
            vr0VarValueOf = vr0.valueOf(eventType.name());
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(linkName, str, vr0VarValueOf));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecentSearchCard$lambda$16$lambda$15(RecentSearchesCarouselBlockComposer recentSearchesCarouselBlockComposer, RecentSearchCarouselItem recentSearchCarouselItem, InterfaceC74590v interfaceC74590v, Function1 function1, SDUISlimCard sDUISlimCard, InterfaceC53449i1 interfaceC53449i1, int i14, EnumC31686a type) {
        Intrinsics.checkNotNullParameter(type, "type");
        recentSearchesCarouselBlockComposer.handleClickAction(recentSearchCarouselItem, interfaceC74590v, type, function1, sDUISlimCard, interfaceC53449i1, i14);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecentSearchCard$lambda$17(RecentSearchesCarouselBlockComposer recentSearchesCarouselBlockComposer, RecentSearchCarouselItem recentSearchCarouselItem, Function1 function1, int i14, Modifier modifier, InterfaceC53449i1 interfaceC53449i1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        recentSearchesCarouselBlockComposer.RecentSearchCard(recentSearchCarouselItem, function1, i14, modifier, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    private final List<SDUISlimCard> getNewList(List<SDUISlimCard> list, int deleteIndex) {
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            SDUISlimCard sDUISlimCard = (SDUISlimCard) obj;
            if (deleteIndex != i14) {
                arrayList.add(sDUISlimCard);
            }
            i14 = i15;
        }
        return arrayList;
    }

    @NoTestCoverageGenerated
    private final void handleClickAction(RecentSearchCarouselItem block, InterfaceC74590v tracking, EnumC31686a type, Function1<Object, Unit> onAction, SDUISlimCard card, InterfaceC53449i1<List<SDUISlimCard>> recentSearchList, int index) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            String recentSearchId = card.getRecentSearchId();
            SDUIAnalytics deleteIconClickAnalytics = card.getDeleteIconClickAnalytics();
            if (deleteIconClickAnalytics != null) {
                C68042r.m213549l(tracking, new ClientSideAnalytics(deleteIconClickAnalytics.getLink(), deleteIconClickAnalytics.getRefId(), SDUIAnalyticsKt.toEGReferrerEventType(deleteIconClickAnalytics.getEventType())));
            }
            onAction.invoke(new RecentSearchesCarouselAction(new RecentSearchesCarouselInteraction.OnCloseIconClick(recentSearchId)));
            recentSearchList.setValue(getNewList(recentSearchList.getValue(), index));
            return;
        }
        SDUITripsAction action = card.getAction();
        if (action == null || !(action instanceof SDUITripsAction.NavigateToViewAction)) {
            return;
        }
        SDUITripsAction.NavigateToViewAction navigateToViewAction = (SDUITripsAction.NavigateToViewAction) action;
        String url = navigateToViewAction.getUrl();
        if (url == null) {
            url = "";
        }
        onAction.invoke(new RecentSearchesCarouselAction(new RecentSearchesCarouselInteraction.OnCardClick(url, navigateToViewAction.getAnalytics())));
        String templateComponentId = block.getTemplateComponentId();
        if (templateComponentId != null) {
            onAction.invoke(new TemplateComponentAdaptexSuccessAction(templateComponentId));
        }
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((RecentSearchCarouselItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final RecentSearchCarouselItem block, @NotNull final Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-130603610);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-130603610, i14, -1, "com.expedia.bookings.androidcommon.composer.RecentSearchesCarouselBlockComposer.Content (RecentSearchesCarouselBlockComposer.kt:63)");
        }
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(onAction, interfaceC3048a, (i14 >> 9) & 14);
        interfaceC3048a.mo12271u(109905160);
        int i15 = i14 & 14;
        boolean zMo12268t = (((i15 ^ 6) > 4 && interfaceC3048a.mo12268t(block)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(interfaceC53426d3M167631r);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new RecentSearchesCarouselBlockComposer$Content$1$1(block, interfaceC53426d3M167631r, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(block, (Function2) objMo12199O, interfaceC3048a, i15);
        if (block.getData() instanceof SDUITripsRecentSearchesSuccess) {
            C33416e.f126056a.m99020b(C76975c.m241308e(-1900519853, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.RecentSearchesCarouselBlockComposer.Content.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) throws Resources.NotFoundException {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) throws Resources.NotFoundException {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1900519853, i16, -1, "com.expedia.bookings.androidcommon.composer.RecentSearchesCarouselBlockComposer.Content.<anonymous> (RecentSearchesCarouselBlockComposer.kt:79)");
                    }
                    List<SDUISlimCard> cards = ((SDUITripsRecentSearchesSuccess) block.getData()).getCards();
                    interfaceC3048a2.mo12271u(-882899944);
                    boolean zMo12268t2 = interfaceC3048a2.mo12268t(cards);
                    RecentSearchCarouselItem recentSearchCarouselItem = block;
                    Object objMo12199O2 = interfaceC3048a2.mo12199O();
                    if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = C53513x2.m167685f(((SDUITripsRecentSearchesSuccess) recentSearchCarouselItem.getData()).getCards(), null, 2, null);
                        interfaceC3048a2.mo12187I(objMo12199O2);
                    }
                    InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                    interfaceC3048a2.mo12262r();
                    if (!((Collection) interfaceC53449i1.getValue()).isEmpty()) {
                        InterfaceC3070c.b bVarM12808k = InterfaceC3070c.INSTANCE.m12808k();
                        C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                        Modifier modifier2 = modifier;
                        RecentSearchCarouselItem recentSearchCarouselItem2 = block;
                        RecentSearchesCarouselBlockComposer recentSearchesCarouselBlockComposer = this;
                        Function1<Object, Unit> function1 = onAction;
                        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12808k, interfaceC3048a2, 54);
                        int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifier2);
                        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                        if (interfaceC3048a2.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048a2.mo12250n();
                        if (interfaceC3048a2.mo12169B()) {
                            interfaceC3048a2.mo12213V(function0M14357a);
                        } else {
                            interfaceC3048a2.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                        if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                        C2044s c2044s = C2044s.f10280a;
                        String heading = ((SDUITripsRecentSearchesSuccess) recentSearchCarouselItem2.getData()).getHeading();
                        AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        C18518c c18518c = C18518c.f60317a;
                        int i17 = C18518c.f60318b;
                        C18400a1.m45686b(heading, gVar, C1998d1.m7351n(companion2, c18518c.m48144E5(interfaceC3048a2, i17), c18518c.m48120B5(interfaceC3048a2, i17), c18518c.m48144E5(interfaceC3048a2, i17), C42759h.m134762p(c18518c.m48112A5(interfaceC3048a2, i17) + c18518c.m48469t5(interfaceC3048a2, i17))), null, false, null, null, 0, interfaceC3048a2, AbstractC52077e.g.f208222k << 3, 248);
                        recentSearchesCarouselBlockComposer.Carousel(recentSearchCarouselItem2, function1, interfaceC53449i1, interfaceC3048a2, 0);
                        interfaceC3048a2.mo12244l();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}

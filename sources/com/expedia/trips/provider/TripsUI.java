package com.expedia.trips.provider;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.utils.DeviceInfoProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.common.navigation.TripsNavigator;
import com.expedia.trips.duetSurvey.TripsQualtricsSurveyImpl;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUI.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Js\u0010\u0019\u001a\u00020\u00172\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsUI;", "", "<init>", "()V", "", "inputs", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "evaluator", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "tripsNavigator", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "locationProvider", "Lcom/expedia/bookings/androidcommon/utils/DeviceInfoProvider;", "deviceInfoProvider", "", "isInModalActivity", "Lcom/expedia/trips/duetSurvey/TripsQualtricsSurveyImpl;", "tripsQualtricsSurveyImpl", "", "Lcom/expedia/trips/template/block/TripsTemplateBlockType;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "tripsTemplateBlocks", "Lkotlin/Function0;", "", "content", "TemplateProviders", "(Ljava/util/List;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/trips/common/navigation/TripsNavigator;Lcom/expedia/bookings/androidcommon/location/LocationProvider;Lcom/expedia/bookings/androidcommon/utils/DeviceInfoProvider;ZLcom/expedia/trips/duetSurvey/TripsQualtricsSurveyImpl;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsUI {
    public static final int $stable = 0;

    @NotNull
    public static final TripsUI INSTANCE = new TripsUI();

    private TripsUI() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TemplateProviders$lambda$1(TripsUI tripsUI, List list, TnLEvaluator tnLEvaluator, TripsNavigator tripsNavigator, LocationProvider locationProvider, DeviceInfoProvider deviceInfoProvider, boolean z14, TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl, Map map, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        tripsUI.TemplateProviders(list, tnLEvaluator, tripsNavigator, locationProvider, deviceInfoProvider, z14, tripsQualtricsSurveyImpl, map, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void TemplateProviders(@org.jetbrains.annotations.NotNull final java.util.List<? extends java.lang.Object> r18, @org.jetbrains.annotations.NotNull final com.expedia.bookings.tnl.TnLEvaluator r19, @org.jetbrains.annotations.NotNull final com.expedia.trips.common.navigation.TripsNavigator r20, @org.jetbrains.annotations.NotNull final com.expedia.bookings.androidcommon.location.LocationProvider r21, @org.jetbrains.annotations.NotNull final com.expedia.bookings.androidcommon.utils.DeviceInfoProvider r22, boolean r23, @org.jetbrains.annotations.NotNull final com.expedia.trips.duetSurvey.TripsQualtricsSurveyImpl r24, java.util.Map<com.expedia.trips.template.block.TripsTemplateBlockType, ? extends com.expedia.trips.template.block.TripsTemplateBlock> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.provider.TripsUI.TemplateProviders(java.util.List, com.expedia.bookings.tnl.TnLEvaluator, com.expedia.trips.common.navigation.TripsNavigator, com.expedia.bookings.androidcommon.location.LocationProvider, com.expedia.bookings.androidcommon.utils.DeviceInfoProvider, boolean, com.expedia.trips.duetSurvey.TripsQualtricsSurveyImpl, java.util.Map, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }
}

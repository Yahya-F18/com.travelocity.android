package com.expedia.trips.template.block.catalog;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.takeover.TakeOverDataStore;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DimensionsInput;
import md0.ShareDestinationContextInput;
import md0.SocialShareContextInput;
import md0.sk3;
import md0.xx1;
import md0.y93;
import org.jetbrains.annotations.NotNull;
import sq2.SocialShareActionArgument;
import xv3.C84086k;

/* compiled from: TripTakeOverBottomSheetBlock.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripTakeOverBottomSheetBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/trips/template/block/catalog/TripTakeOverBottomSheetBlock$TripTakeOverBottomSheetBlockVM;", "vm", "", "TakeOverComponent", "(Lcom/expedia/trips/template/block/catalog/TripTakeOverBottomSheetBlock$TripTakeOverBottomSheetBlockVM;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "TripTakeOverBottomSheetBlockVM", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripTakeOverBottomSheetBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripTakeOverBottomSheetBlock INSTANCE = new TripTakeOverBottomSheetBlock();

    /* compiled from: TripTakeOverBottomSheetBlock.kt */
    @Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 '2\u00020\u0001:\u0001'B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripTakeOverBottomSheetBlock$TripTakeOverBottomSheetBlockVM;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/takeover/TakeOverDataStore;", "takeOverDataStore", "<init>", "(Lcom/expedia/bookings/androidcommon/takeover/TakeOverDataStore;)V", "", "deeplinkParam", "Law3/s0;", "", "shouldShowSocialShareActionBottomSheet", "(Ljava/lang/String;)Law3/s0;", "tripId", "Ln0/d3;", "shouldDisplayComponent", "(Ljava/lang/String;)Ln0/d3;", "", "hideComponent", "()V", "registerTripID", "(Ljava/lang/String;)V", "Lmd0/qk3;", "getSocialShareContext", "(Ljava/lang/String;)Lmd0/qk3;", "Lsq2/d;", "getSocialShareActionArgument", "(Ljava/lang/String;)Lsq2/d;", "Lmd0/eg0;", "getDimensionsInput", "()Lmd0/eg0;", "Lcom/expedia/bookings/androidcommon/takeover/TakeOverDataStore;", "getTakeOverDataStore", "()Lcom/expedia/bookings/androidcommon/takeover/TakeOverDataStore;", "Law3/e0;", "_shouldShowSocialShareActionBottomSheet", "Law3/e0;", "Ln0/i1;", "_shouldShowAppGrowthSheet", "Ln0/i1;", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TripTakeOverBottomSheetBlockVM extends AbstractC4086d1 {

        @NotNull
        public static final String DEEPLINK_ACTION_FLAG_KEY = "deeplinkAction";

        @NotNull
        public static final String DEEPLINK_ACTION_FLAG_VALUE = "share";
        public static final int FUNNEL_LOCATION = 80;

        @NotNull
        public static final String LINE_OF_BUSINESS_TO = "U";

        @NotNull
        public static final String PAGE_IDENTIFIER = "App.Trip.Overview.PushToShare";

        @NotNull
        public static final String TRIP_OVERVIEW_OPTIONAL_PAGE_NAME = "app.Trip.Overview.Takeover";

        @NotNull
        public static final String TRIP_OVERVIEW_PUSH_AND_SHARE_NAME = "app.Trip.Overview.PushToShare";

        @NotNull
        private final InterfaceC53449i1<Boolean> _shouldShowAppGrowthSheet;

        @NotNull
        private final InterfaceC5597e0<Boolean> _shouldShowSocialShareActionBottomSheet;

        @NotNull
        private final TakeOverDataStore takeOverDataStore;
        public static final int $stable = 8;

        public TripTakeOverBottomSheetBlockVM(@NotNull TakeOverDataStore takeOverDataStore) {
            Intrinsics.checkNotNullParameter(takeOverDataStore, "takeOverDataStore");
            this.takeOverDataStore = takeOverDataStore;
            Boolean bool = Boolean.FALSE;
            this._shouldShowSocialShareActionBottomSheet = C5629u0.m25784a(bool);
            this._shouldShowAppGrowthSheet = C53513x2.m167685f(bool, null, 2, null);
        }

        @NotNull
        public final DimensionsInput getDimensionsInput() {
            return new DimensionsInput(1.0d, 230.395d, 196.63d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final SocialShareActionArgument getSocialShareActionArgument(@NotNull String tripId) {
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            xx1 xx1Var = xx1.f206411o;
            sk3 sk3Var = sk3.f200872o;
            y93 y93Var = y93.f206633g;
            AbstractC46506w0 abstractC46506w0 = null;
            AbstractC46506w0 abstractC46506w02 = null;
            AbstractC46506w0 abstractC46506w03 = null;
            AbstractC46506w0 abstractC46506w04 = null;
            AbstractC46506w0 abstractC46506w05 = null;
            return new SocialShareActionArgument(new ShareDestinationContextInput(abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, AbstractC46506w0.INSTANCE.m146518b(tripId), 31, null), xx1Var, sk3Var, null, TRIP_OVERVIEW_OPTIONAL_PAGE_NAME, y93Var, null, 72, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final SocialShareContextInput getSocialShareContext(@NotNull String tripId) {
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
            return new SocialShareContextInput(bVar.m146518b(new ShareDestinationContextInput(null, null, null, null, null, bVar.m146518b(tripId), 31, null)), true, bVar.m146518b(xx1.f206411o), bVar.m146518b(TRIP_OVERVIEW_OPTIONAL_PAGE_NAME), null, bVar.m146518b(y93.f206633g), bVar.m146518b(sk3.f200872o), 16, 0 == true ? 1 : 0);
        }

        @NotNull
        public final TakeOverDataStore getTakeOverDataStore() {
            return this.takeOverDataStore;
        }

        public final void hideComponent() {
            this._shouldShowAppGrowthSheet.setValue(Boolean.FALSE);
        }

        public final void registerTripID(@NotNull String tripId) {
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new C18147x39e9bf59(this, tripId, null), 3, null);
        }

        @NotNull
        public final InterfaceC53426d3<Boolean> shouldDisplayComponent(@NotNull String tripId) {
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new C18148xbf41fd44(this, tripId, null), 3, null);
            return this._shouldShowAppGrowthSheet;
        }

        @NotNull
        public final InterfaceC5625s0<Boolean> shouldShowSocialShareActionBottomSheet(String deeplinkParam) {
            this._shouldShowSocialShareActionBottomSheet.setValue(Boolean.valueOf(Intrinsics.m123810e(deeplinkParam, DEEPLINK_ACTION_FLAG_VALUE) && this.takeOverDataStore.isEnabledPushAndShare()));
            return this._shouldShowSocialShareActionBottomSheet;
        }
    }

    private TripTakeOverBottomSheetBlock() {
        super(TripsTemplateBlockType.TRIP_TAKE_OVER_BOTTOM_SHEET_BLOCK.getType());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00d7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void TakeOverComponent(com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock.TakeOverComponent(com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock$TripTakeOverBottomSheetBlockVM, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TakeOverComponent$lambda$5$lambda$4(TripTakeOverBottomSheetBlockVM tripTakeOverBottomSheetBlockVM, String str) {
        tripTakeOverBottomSheetBlockVM.registerTripID(str);
        tripTakeOverBottomSheetBlockVM.hideComponent();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TakeOverComponent$lambda$6(TripTakeOverBottomSheetBlock tripTakeOverBottomSheetBlock, TripTakeOverBottomSheetBlockVM tripTakeOverBottomSheetBlockVM, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        tripTakeOverBottomSheetBlock.TakeOverComponent(tripTakeOverBottomSheetBlockVM, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(-1395728769);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1395728769, i14, -1, "com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock.compose (TripTakeOverBottomSheetBlock.kt:44)");
        }
        TakeOverComponent(null, interfaceC3048a, (i14 >> 3) & 112, 1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}

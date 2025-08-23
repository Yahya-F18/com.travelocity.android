package com.expedia.hotels.searchresults;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.searchresults.splitview.SheetState;
import com.expedia.hotels.searchresults.splitview.SheetValue;
import du3.C23268a;
import hz2.C33416e;
import kotlin.C53493s2;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import mr1.C53093b;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import xv3.InterfaceC84103o0;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelResultsPresenter$SplitViewContent$2$1", m123675f = "HotelResultsPresenter.kt", m123676l = {481}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$SplitViewContent$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC53449i1<C42759h> $bottomPadding$delegate;
    final /* synthetic */ InterfaceC53434f1 $bottomSheetContentHeight$delegate;
    final /* synthetic */ InterfaceC42755d $density;
    final /* synthetic */ InterfaceC53449i1<Boolean> $isBottomSheetMeasured$delegate;
    final /* synthetic */ float $mapOffset;
    final /* synthetic */ InterfaceC53449i1<Boolean> $mergeDescendants$delegate;
    final /* synthetic */ float $sheetPeekHeight;
    final /* synthetic */ SheetState $sheetState;
    final /* synthetic */ InterfaceC53449i1<Boolean> $updateCameraOnMapPaddingUpdate$delegate;
    final /* synthetic */ InterfaceC53449i1<Boolean> $updateCameraOnMapPaddingUpdateNext$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelResultsPresenter$SplitViewContent$2$1(SheetState sheetState, InterfaceC42755d interfaceC42755d, InterfaceC53449i1<Boolean> interfaceC53449i1, float f14, float f15, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53434f1 interfaceC53434f1, InterfaceC53449i1<C42759h> interfaceC53449i13, InterfaceC53449i1<Boolean> interfaceC53449i14, InterfaceC53449i1<Boolean> interfaceC53449i15, Continuation<? super HotelResultsPresenter$SplitViewContent$2$1> continuation) {
        super(2, continuation);
        this.$sheetState = sheetState;
        this.$density = interfaceC42755d;
        this.$mergeDescendants$delegate = interfaceC53449i1;
        this.$mapOffset = f14;
        this.$sheetPeekHeight = f15;
        this.$isBottomSheetMeasured$delegate = interfaceC53449i12;
        this.$bottomSheetContentHeight$delegate = interfaceC53434f1;
        this.$bottomPadding$delegate = interfaceC53449i13;
        this.$updateCameraOnMapPaddingUpdateNext$delegate = interfaceC53449i14;
        this.$updateCameraOnMapPaddingUpdate$delegate = interfaceC53449i15;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotelResultsPresenter$SplitViewContent$2$1(this.$sheetState, this.$density, this.$mergeDescendants$delegate, this.$mapOffset, this.$sheetPeekHeight, this.$isBottomSheetMeasured$delegate, this.$bottomSheetContentHeight$delegate, this.$bottomPadding$delegate, this.$updateCameraOnMapPaddingUpdateNext$delegate, this.$updateCameraOnMapPaddingUpdate$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            final SheetState sheetState = this.$sheetState;
            InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: com.expedia.hotels.searchresults.t1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return sheetState.getCurrentValue();
                }
            }));
            final InterfaceC42755d interfaceC42755d = this.$density;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$mergeDescendants$delegate;
            final SheetState sheetState2 = this.$sheetState;
            final float f14 = this.$mapOffset;
            final float f15 = this.$sheetPeekHeight;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$isBottomSheetMeasured$delegate;
            final InterfaceC53434f1 interfaceC53434f1 = this.$bottomSheetContentHeight$delegate;
            final InterfaceC53449i1<C42759h> interfaceC53449i13 = this.$bottomPadding$delegate;
            final InterfaceC53449i1<Boolean> interfaceC53449i14 = this.$updateCameraOnMapPaddingUpdateNext$delegate;
            final InterfaceC53449i1<Boolean> interfaceC53449i15 = this.$updateCameraOnMapPaddingUpdate$delegate;
            InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter$SplitViewContent$2$1.2

                /* compiled from: HotelResultsPresenter.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                /* renamed from: com.expedia.hotels.searchresults.HotelResultsPresenter$SplitViewContent$2$1$2$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[SheetValue.values().length];
                        try {
                            iArr[SheetValue.HalfExpanded.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[SheetValue.PartiallyExpanded.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((SheetValue) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(SheetValue sheetValue, Continuation<? super Unit> continuation) {
                    C33416e.f126056a.m99023f().publish(new C53093b(sheetValue == SheetValue.Expanded));
                    HotelResultsPresenter.SplitViewContent$lambda$32(interfaceC53449i1, sheetValue != SheetValue.PartiallyExpanded);
                    InterfaceC42755d interfaceC42755d2 = interfaceC42755d;
                    SheetState sheetState3 = sheetState2;
                    float f16 = f14;
                    float f17 = f15;
                    InterfaceC53449i1<Boolean> interfaceC53449i16 = interfaceC53449i12;
                    InterfaceC53434f1 interfaceC53434f12 = interfaceC53434f1;
                    InterfaceC53449i1<C42759h> interfaceC53449i17 = interfaceC53449i13;
                    int i15 = WhenMappings.$EnumSwitchMapping$0[sheetValue.ordinal()];
                    if (i15 != 1) {
                        if (i15 == 2) {
                            interfaceC53449i17.setValue(C42759h.m134760k(f17));
                        }
                    } else if (HotelResultsPresenter.SplitViewContent$lambda$16(interfaceC53449i16)) {
                        interfaceC53449i17.setValue(C42759h.m134760k(C42759h.m134762p(interfaceC42755d2.mo6766x(interfaceC53434f12.getIntValue() - sheetState3.requireOffset()) - C42759h.m134762p(f16 / 2))));
                    }
                    HotelResultsPresenter.SplitViewContent$lambda$26(interfaceC53449i15, HotelResultsPresenter.SplitViewContent$lambda$28(interfaceC53449i14));
                    HotelResultsPresenter.SplitViewContent$lambda$29(interfaceC53449i14, true);
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (interfaceC5604iM25707t.collect(interfaceC5606j, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((HotelResultsPresenter$SplitViewContent$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

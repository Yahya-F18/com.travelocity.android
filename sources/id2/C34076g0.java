package id2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import ge.EgdsButton;
import id2.C34076g0;
import io.ably.lib.transport.Defaults;
import ke.ClientSideAnalytics;
import ke.UiSecondaryButton;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld2.BottomSheetConfigM2;
import ld2.BottomSheetImageDataM2;
import ld2.BottomSheetStateM2;
import ld2.CompareActionStatusTemplate;
import ld2.LodgingCompareActionSheetItemTemplate;
import ld2.ToolbarTemplate;
import mv.LodgingCompareActionSheetFragment;
import mv.LodgingCompareActionSheetItemTemplateFragment;
import mv.LodgingCompareActionSheetToolbarFragment;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CompareM2BottomSheetViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0083\u0001B«\u0001\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\u0002\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0000¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%H\u0000¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010,H\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001cH\u0000¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001cH\u0000¢\u0006\u0004\b1\u00100J\u0019\u00103\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0004\b3\u0010+J\u0011\u00104\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u0003H\u0000¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0007H\u0000¢\u0006\u0004\b9\u0010:J\u001d\u0010<\u001a\u00020\u00072\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0000¢\u0006\u0004\b<\u0010\u0019J\u0019\u0010>\u001a\u00020\u00072\b\b\u0002\u0010=\u001a\u00020\u0004H\u0000¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0007H\u0000¢\u0006\u0004\b@\u0010:J\u000f\u0010A\u001a\u00020\u0007H\u0000¢\u0006\u0004\bA\u0010:J\u000f\u0010B\u001a\u00020\u0007H\u0000¢\u0006\u0004\bB\u0010:J\u0019\u0010D\u001a\u00020\u00072\b\b\u0002\u0010C\u001a\u00020\u0004H\u0002¢\u0006\u0004\bD\u0010?J\u000f\u0010E\u001a\u00020\u0007H\u0002¢\u0006\u0004\bE\u0010:J\u000f\u0010F\u001a\u00020\u0007H\u0002¢\u0006\u0004\bF\u0010:R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010JR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010JR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010JR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010JR#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\u00028\u0006¢\u0006\f\n\u0004\bO\u0010H\u001a\u0004\bP\u0010QR#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u00028\u0006¢\u0006\f\n\u0004\bR\u0010H\u001a\u0004\bS\u0010QR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\\0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020\\0\u00138\u0006¢\u0006\f\n\u0004\b`\u0010W\u001a\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010j\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010p\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010r\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010oR\u0018\u0010v\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010oR\u0018\u0010x\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010oR\u0018\u0010{\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u001c\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010|0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010^R!\u0010\u0081\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010|0\u00138\u0006¢\u0006\r\n\u0004\b\u007f\u0010W\u001a\u0005\b\u0080\u0001\u0010b¨\u0006\u0084\u0001"}, m122960d2 = {"Lid2/g0;", "Landroidx/lifecycle/d1;", "Lkotlin/Function1;", "", "", "actionOnRemove", "Lkotlin/Function0;", "", "actionOnCancel", "interactionNumPropsSelected", "interactionOnePropSelected", "interactionExpandSheet", "interactionCollapseSheet", "Lld2/b;", "fetchMediaItem", "Lld2/e;", "fetchAccessibilityData", "Ltz2/v;", "tracking", "Law3/s0;", "srpScrollState", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ltz2/v;Law3/s0;)V", "isSrpScrolling", "M3", "(Lkotlin/jvm/functions/Function0;)V", "Lld2/d;", "actionStatusTemplate", "", "collapseAccessibilityLabel", "expandAccessibilityLabel", "J3", "(Lld2/d;Ljava/lang/String;Ljava/lang/String;)V", "Lmv/q;", "fragment", "I3", "(Lmv/q;)V", "Lke/l;", "clientAnalytics", "F3", "(Lke/l;)V", "Lmv/m;", "H3", "(Lmv/m;)V", "Lmv/e$a;", "E3", "(Lmv/e$a;)V", "v3", "()Ljava/lang/String;", "x3", "compareActionSheet", "G3", "w3", "()Lld2/e;", "idx", "t3", "(I)V", "p3", "()V", "fetchPropertiesSelectedCount", "C3", "isToolbarTap", "q3", "(Z)V", "s3", "r3", "B3", "propertyAdded", "D3", "L3", "K3", "d", "Lkotlin/jvm/functions/Function1;", "e", "Lkotlin/jvm/functions/Function0;", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "z3", "()Lkotlin/jvm/functions/Function1;", "k", "y3", "l", "Ltz2/v;", "m", "Law3/s0;", "n", "I", "numPropertiesSelected", "Law3/e0;", "Lld2/c;", "o", "Law3/e0;", "_bottomSheetState", "p", "u3", "()Law3/s0;", "bottomSheetState", "Lld2/a;", "q", "Lld2/a;", "sheetConfig", "r", "Z", "showCompareMessage", "s", "Lld2/e;", "lodgingCompareActionSheetItemTemplate", "t", "Lke/l;", "toolbarCollapseAnalytics", "u", "toolbarExpandAnalytics", Defaults.ABLY_VERSION_PARAM, "sheetPropertyRemoveAnalytics", "w", "cancelAnalytics", "x", "compareActionSheetAnalytics", "y", "Lmv/e$a;", "cancelActionFragment", "Lld2/f;", "z", "_toolbarTemplate", "A", "A3", "toolbarTemplate", "B", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: id2.g0 */
/* loaded from: classes19.dex */
public final class C34076g0 extends AbstractC4086d1 {

    /* renamed from: C */
    public static final int f129399C = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<ToolbarTemplate> toolbarTemplate;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Boolean> actionOnRemove;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> actionOnCancel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> interactionNumPropsSelected;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> interactionOnePropSelected;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> interactionExpandSheet;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> interactionCollapseSheet;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, BottomSheetImageDataM2> fetchMediaItem;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, LodgingCompareActionSheetItemTemplate> fetchAccessibilityData;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> srpScrollState;

    /* renamed from: n, reason: from kotlin metadata */
    public int numPropertiesSelected;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<BottomSheetStateM2> _bottomSheetState;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<BottomSheetStateM2> bottomSheetState;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final BottomSheetConfigM2 sheetConfig;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean showCompareMessage;

    /* renamed from: s, reason: from kotlin metadata */
    public LodgingCompareActionSheetItemTemplate lodgingCompareActionSheetItemTemplate;

    /* renamed from: t, reason: from kotlin metadata */
    public ClientSideAnalytics toolbarCollapseAnalytics;

    /* renamed from: u, reason: from kotlin metadata */
    public ClientSideAnalytics toolbarExpandAnalytics;

    /* renamed from: v, reason: from kotlin metadata */
    public ClientSideAnalytics sheetPropertyRemoveAnalytics;

    /* renamed from: w, reason: from kotlin metadata */
    public ClientSideAnalytics cancelAnalytics;

    /* renamed from: x, reason: from kotlin metadata */
    public ClientSideAnalytics compareActionSheetAnalytics;

    /* renamed from: y, reason: from kotlin metadata */
    public LodgingCompareActionSheetFragment.CancelAction cancelActionFragment;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ToolbarTemplate> _toolbarTemplate;

    /* compiled from: CompareM2BottomSheetViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.CompareM2BottomSheetViewModel$7", m123675f = "CompareM2BottomSheetViewModel.kt", m123676l = {55}, m123677m = "invokeSuspend")
    /* renamed from: id2.g0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f129424d;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C34076g0.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f129424d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 interfaceC5625s0 = C34076g0.this.srpScrollState;
                C89795a c89795a = new C89795a(C34076g0.this);
                this.f129424d = 1;
                if (interfaceC5625s0.collect(c89795a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* compiled from: CompareM2BottomSheetViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: id2.g0$a$a, reason: collision with other inner class name */
        public static final class C89795a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C34076g0 f129426d;

            public C89795a(C34076g0 c34076g0) {
                this.f129426d = c34076g0;
            }

            /* renamed from: b */
            public final Object m101528b(final boolean z14, Continuation<? super Unit> continuation) {
                this.f129426d.m101514M3(new Function0() { // from class: id2.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C34076g0.a.C89795a.m101527c(z14));
                    }
                });
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m101528b(((Boolean) obj).booleanValue(), continuation);
            }

            /* renamed from: c */
            public static final boolean m101527c(boolean z14) {
                return z14;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C34076g0(@NotNull Function1<? super Integer, Boolean> actionOnRemove, @NotNull Function0<Unit> actionOnCancel, @NotNull Function0<Unit> interactionNumPropsSelected, @NotNull Function0<Unit> interactionOnePropSelected, @NotNull Function0<Unit> interactionExpandSheet, @NotNull Function0<Unit> interactionCollapseSheet, @NotNull Function1<? super Integer, BottomSheetImageDataM2> fetchMediaItem, @NotNull Function1<? super Integer, LodgingCompareActionSheetItemTemplate> fetchAccessibilityData, @NotNull InterfaceC74590v tracking, @NotNull InterfaceC5625s0<Boolean> srpScrollState) {
        Intrinsics.checkNotNullParameter(actionOnRemove, "actionOnRemove");
        Intrinsics.checkNotNullParameter(actionOnCancel, "actionOnCancel");
        Intrinsics.checkNotNullParameter(interactionNumPropsSelected, "interactionNumPropsSelected");
        Intrinsics.checkNotNullParameter(interactionOnePropSelected, "interactionOnePropSelected");
        Intrinsics.checkNotNullParameter(interactionExpandSheet, "interactionExpandSheet");
        Intrinsics.checkNotNullParameter(interactionCollapseSheet, "interactionCollapseSheet");
        Intrinsics.checkNotNullParameter(fetchMediaItem, "fetchMediaItem");
        Intrinsics.checkNotNullParameter(fetchAccessibilityData, "fetchAccessibilityData");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(srpScrollState, "srpScrollState");
        this.actionOnRemove = actionOnRemove;
        this.actionOnCancel = actionOnCancel;
        this.interactionNumPropsSelected = interactionNumPropsSelected;
        this.interactionOnePropSelected = interactionOnePropSelected;
        this.interactionExpandSheet = interactionExpandSheet;
        this.interactionCollapseSheet = interactionCollapseSheet;
        this.fetchMediaItem = fetchMediaItem;
        this.fetchAccessibilityData = fetchAccessibilityData;
        this.tracking = tracking;
        this.srpScrollState = srpScrollState;
        InterfaceC5597e0<BottomSheetStateM2> interfaceC5597e0M25784a = C5629u0.m25784a(new BottomSheetStateM2(false, false, false, false, 15, null));
        this._bottomSheetState = interfaceC5597e0M25784a;
        this.bottomSheetState = C5608k.m25678b(interfaceC5597e0M25784a);
        this.sheetConfig = new BottomSheetConfigM2(false, false, 3, null);
        this.showCompareMessage = true;
        InterfaceC5597e0<ToolbarTemplate> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._toolbarTemplate = interfaceC5597e0M25784a2;
        this.toolbarTemplate = interfaceC5597e0M25784a2;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC5625s0<ToolbarTemplate> m101502A3() {
        return this.toolbarTemplate;
    }

    /* renamed from: B3 */
    public final void m101503B3() {
        C34072e0.m101500b(this.tracking, null, null, null, null, 15, null);
    }

    /* renamed from: C3 */
    public final void m101504C3(@NotNull Function0<Integer> fetchPropertiesSelectedCount) {
        Intrinsics.checkNotNullParameter(fetchPropertiesSelectedCount, "fetchPropertiesSelectedCount");
        boolean z14 = fetchPropertiesSelectedCount.invoke().intValue() > this.numPropertiesSelected;
        this.numPropertiesSelected = fetchPropertiesSelectedCount.invoke().intValue();
        m101505D3(z14);
    }

    /* renamed from: D3 */
    public final void m101505D3(boolean propertyAdded) {
        if (this.numPropertiesSelected <= 1) {
            m101513L3();
            return;
        }
        if (propertyAdded && this.sheetConfig.getExpandOnPropertySelection() && !this.bottomSheetState.getValue().getStateContentExpanded()) {
            m101518s3();
            this.interactionExpandSheet.invoke();
        }
        this.showCompareMessage = false;
        m101512K3();
    }

    /* renamed from: E3 */
    public final void m101506E3(LodgingCompareActionSheetFragment.CancelAction fragment) {
        this.cancelActionFragment = fragment;
    }

    /* renamed from: F3 */
    public final void m101507F3(ClientSideAnalytics clientAnalytics) {
        this.compareActionSheetAnalytics = clientAnalytics;
    }

    /* renamed from: G3 */
    public final void m101508G3(LodgingCompareActionSheetItemTemplateFragment compareActionSheet) {
        if (compareActionSheet != null) {
            String text = compareActionSheet.getAccessibilityLabel().getEgdsTextFragment().getText();
            LodgingCompareActionSheetItemTemplateFragment.Button button = compareActionSheet.getButton();
            this.lodgingCompareActionSheetItemTemplate = new LodgingCompareActionSheetItemTemplate(text, button != null ? button.getEgdsButton() : null);
        }
    }

    /* renamed from: H3 */
    public final void m101509H3(LodgingCompareActionSheetItemTemplateFragment fragment) {
        LodgingCompareActionSheetItemTemplateFragment.Button button;
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        this.sheetPropertyRemoveAnalytics = (fragment == null || (button = fragment.getButton()) == null || (egdsButton = button.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
    }

    /* renamed from: I3 */
    public final void m101510I3(LodgingCompareActionSheetToolbarFragment fragment) {
        LodgingCompareActionSheetToolbarFragment.CollapseAnalytics collapseAnalytics;
        LodgingCompareActionSheetToolbarFragment.ExpandAnalytics expandAnalytics;
        ClientSideAnalytics clientSideAnalytics = null;
        this.toolbarExpandAnalytics = (fragment == null || (expandAnalytics = fragment.getExpandAnalytics()) == null) ? null : expandAnalytics.getClientSideAnalytics();
        if (fragment != null && (collapseAnalytics = fragment.getCollapseAnalytics()) != null) {
            clientSideAnalytics = collapseAnalytics.getClientSideAnalytics();
        }
        this.toolbarCollapseAnalytics = clientSideAnalytics;
    }

    /* renamed from: J3 */
    public final void m101511J3(@NotNull CompareActionStatusTemplate actionStatusTemplate, String collapseAccessibilityLabel, String expandAccessibilityLabel) {
        Intrinsics.checkNotNullParameter(actionStatusTemplate, "actionStatusTemplate");
        this._toolbarTemplate.setValue(new ToolbarTemplate(actionStatusTemplate, collapseAccessibilityLabel, expandAccessibilityLabel));
    }

    /* renamed from: K3 */
    public final void m101512K3() {
        BottomSheetStateM2 value;
        this.interactionNumPropsSelected.invoke();
        InterfaceC5597e0<BottomSheetStateM2> interfaceC5597e0 = this._bottomSheetState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, BottomSheetStateM2.m137053b(value, true, false, true, true, 2, null)));
    }

    /* renamed from: L3 */
    public final void m101513L3() {
        BottomSheetStateM2 value;
        this.interactionOnePropSelected.invoke();
        InterfaceC5597e0<BottomSheetStateM2> interfaceC5597e0 = this._bottomSheetState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, BottomSheetStateM2.m137053b(value, true, false, true, false, 2, null)));
    }

    /* renamed from: M3 */
    public final void m101514M3(@NotNull Function0<Boolean> isSrpScrolling) {
        Intrinsics.checkNotNullParameter(isSrpScrolling, "isSrpScrolling");
        if (isSrpScrolling.invoke().booleanValue() && this.bottomSheetState.getValue().getStateContentExpanded()) {
            m101516q3(false);
        }
    }

    /* renamed from: p3 */
    public final void m101515p3() {
        UiSecondaryButton uiSecondaryButton;
        UiSecondaryButton.Analytics1 analytics;
        this.actionOnCancel.invoke();
        LodgingCompareActionSheetFragment.CancelAction cancelAction = this.cancelActionFragment;
        ClientSideAnalytics clientSideAnalytics = (cancelAction == null || (uiSecondaryButton = cancelAction.getUiSecondaryButton()) == null || (analytics = uiSecondaryButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        this.cancelAnalytics = clientSideAnalytics;
        C68042r.m213549l(this.tracking, clientSideAnalytics);
    }

    /* renamed from: q3 */
    public final void m101516q3(boolean isToolbarTap) {
        BottomSheetStateM2 value;
        if (isToolbarTap) {
            C68042r.m213549l(this.tracking, this.toolbarCollapseAnalytics);
        }
        this.interactionCollapseSheet.invoke();
        InterfaceC5597e0<BottomSheetStateM2> interfaceC5597e0 = this._bottomSheetState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, BottomSheetStateM2.m137053b(value, false, false, false, false, 13, null)));
    }

    /* renamed from: r3 */
    public final void m101517r3() {
        C68042r.m213549l(this.tracking, this.compareActionSheetAnalytics);
    }

    /* renamed from: s3 */
    public final void m101518s3() {
        BottomSheetStateM2 value;
        C68042r.m213549l(this.tracking, this.toolbarExpandAnalytics);
        this.interactionExpandSheet.invoke();
        InterfaceC5597e0<BottomSheetStateM2> interfaceC5597e0 = this._bottomSheetState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, BottomSheetStateM2.m137053b(value, false, true, false, false, 13, null)));
    }

    /* renamed from: t3 */
    public final void m101519t3(int idx) {
        if (this.actionOnRemove.invoke(Integer.valueOf(idx)).booleanValue()) {
            ClientSideAnalytics clientSideAnalytics = this.sheetPropertyRemoveAnalytics;
            ClientSideAnalytics clientSideAnalyticsM120728b = null;
            if (clientSideAnalytics != null) {
                clientSideAnalyticsM120728b = ClientSideAnalytics.m120728b(clientSideAnalytics, null, (clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null) + ".ad", null, 5, null);
            }
            this.sheetPropertyRemoveAnalytics = clientSideAnalyticsM120728b;
        }
        C68042r.m213549l(this.tracking, this.sheetPropertyRemoveAnalytics);
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC5625s0<BottomSheetStateM2> m101520u3() {
        return this.bottomSheetState;
    }

    @NotNull
    /* renamed from: v3 */
    public final String m101521v3() {
        UiSecondaryButton uiSecondaryButton;
        String primary;
        LodgingCompareActionSheetFragment.CancelAction cancelAction = this.cancelActionFragment;
        return (cancelAction == null || (uiSecondaryButton = cancelAction.getUiSecondaryButton()) == null || (primary = uiSecondaryButton.getPrimary()) == null) ? "Cancel" : primary;
    }

    /* renamed from: w3, reason: from getter */
    public final LodgingCompareActionSheetItemTemplate getLodgingCompareActionSheetItemTemplate() {
        return this.lodgingCompareActionSheetItemTemplate;
    }

    @NotNull
    /* renamed from: x3 */
    public final String m101523x3() {
        UiSecondaryButton uiSecondaryButton;
        String accessibility;
        LodgingCompareActionSheetFragment.CancelAction cancelAction = this.cancelActionFragment;
        return (cancelAction == null || (uiSecondaryButton = cancelAction.getUiSecondaryButton()) == null || (accessibility = uiSecondaryButton.getAccessibility()) == null) ? "Cancel" : accessibility;
    }

    @NotNull
    /* renamed from: y3 */
    public final Function1<Integer, LodgingCompareActionSheetItemTemplate> m101524y3() {
        return this.fetchAccessibilityData;
    }

    @NotNull
    /* renamed from: z3 */
    public final Function1<Integer, BottomSheetImageDataM2> m101525z3() {
        return this.fetchMediaItem;
    }
}

package ze2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ie3.EGDSTeamSegmentedControlsOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SegmentedControlsViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0018R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\u00168F¢\u0006\u0006\u001a\u0004\b)\u0010'R\u001d\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0 8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040 8F¢\u0006\u0006\u001a\u0004\b.\u0010,¨\u0006/"}, m122960d2 = {"Lze2/r;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lze2/p;", "segmentedControlsData", "", "t3", "(Lze2/p;)V", "", IdentifiersLandingPage.TEST_TAG_LOADING, "setLoading", "(Z)V", "", "Lie3/a;", "segmentedControlsList", "u3", "(Ljava/util/List;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "s3", "(I)V", "Law3/e0;", "d", "Law3/e0;", "_isLoading", "e", "_isSegmentedControlsInitialized", PhoneLaunchActivity.TAG, "_segmentedControlsSelectedIndex", "g", "_originalSegmentedControlsList", "Law3/s0;", "h", "Law3/s0;", "_segmentedControlsState", "i", "_segmentedControlsData", "p3", "()Law3/e0;", "segmentedControlsSelectIndex", "r3", "isSegmentedControlsInitialized", "q3", "()Law3/s0;", "segmentedControlsState", "o3", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ze2.r */
/* loaded from: classes19.dex */
public final class C87175r extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _isLoading;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _isSegmentedControlsInitialized;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Integer> _segmentedControlsSelectedIndex;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<EGDSTeamSegmentedControlsOptions>> _originalSegmentedControlsList;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<EGDSTeamSegmentedControlsOptions>> _segmentedControlsState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<SegmentedControlsData> _segmentedControlsData;

    /* compiled from: SegmentedControlsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "isLoading", "", "Lie3/a;", "originalList", "<anonymous>", "(ZLjava/util/List;)Ljava/util/List;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.stayOptionsSegmentedControls.SegmentedControlsViewModel$_segmentedControlsState$1", m123675f = "SegmentedControlsViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ze2.r$a */
    public static final class a extends SuspendLambda implements Function3<Boolean, List<? extends EGDSTeamSegmentedControlsOptions>, Continuation<? super List<? extends EGDSTeamSegmentedControlsOptions>>, Object> {

        /* renamed from: d */
        public int f360855d;

        /* renamed from: e */
        public /* synthetic */ boolean f360856e;

        /* renamed from: f */
        public /* synthetic */ Object f360857f;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, List<? extends EGDSTeamSegmentedControlsOptions> list, Continuation<? super List<? extends EGDSTeamSegmentedControlsOptions>> continuation) {
            return m273891m(bool.booleanValue(), list, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f360855d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            boolean z14 = this.f360856e;
            List list = (List) this.f360857f;
            if (!z14) {
                return list;
            }
            List list2 = list;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(EGDSTeamSegmentedControlsOptions.m101848b((EGDSTeamSegmentedControlsOptions) it.next(), null, null, false, null, null, 27, null));
            }
            return arrayList;
        }

        /* renamed from: m */
        public final Object m273891m(boolean z14, List<EGDSTeamSegmentedControlsOptions> list, Continuation<? super List<EGDSTeamSegmentedControlsOptions>> continuation) {
            a aVar = new a(continuation);
            aVar.f360856e = z14;
            aVar.f360857f = list;
            return aVar.invokeSuspend(Unit.f159932a);
        }
    }

    public C87175r() {
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.TRUE);
        this._isLoading = interfaceC5597e0M25784a;
        this._isSegmentedControlsInitialized = C5629u0.m25784a(Boolean.FALSE);
        this._segmentedControlsSelectedIndex = C5629u0.m25784a(0);
        InterfaceC5597e0<List<EGDSTeamSegmentedControlsOptions>> interfaceC5597e0M25784a2 = C5629u0.m25784a(C41063f.m123527n());
        this._originalSegmentedControlsList = interfaceC5597e0M25784a2;
        this._segmentedControlsState = C5608k.m25683d0(C5608k.m25702o(interfaceC5597e0M25784a, interfaceC5597e0M25784a2, new a(null)), C4089e1.m18680a(this), InterfaceC5617o0.INSTANCE.m25748c(), C41063f.m123527n());
        this._segmentedControlsData = C5629u0.m25784a(null);
    }

    @NotNull
    /* renamed from: o3 */
    public final InterfaceC5625s0<SegmentedControlsData> m273884o3() {
        return this._segmentedControlsData;
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5597e0<Integer> m273885p3() {
        return this._segmentedControlsSelectedIndex;
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5625s0<List<EGDSTeamSegmentedControlsOptions>> m273886q3() {
        return this._segmentedControlsState;
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5597e0<Boolean> m273887r3() {
        return this._isSegmentedControlsInitialized;
    }

    /* renamed from: s3 */
    public final void m273888s3(int index) {
        this._segmentedControlsSelectedIndex.setValue(Integer.valueOf(index));
    }

    public final void setLoading(boolean loading) {
        this._isLoading.setValue(Boolean.valueOf(loading));
    }

    /* renamed from: t3 */
    public final void m273889t3(SegmentedControlsData segmentedControlsData) {
        this._segmentedControlsData.setValue(segmentedControlsData);
        this._isSegmentedControlsInitialized.setValue(Boolean.TRUE);
    }

    /* renamed from: u3 */
    public final void m273890u3(@NotNull List<EGDSTeamSegmentedControlsOptions> segmentedControlsList) {
        Intrinsics.checkNotNullParameter(segmentedControlsList, "segmentedControlsList");
        this._originalSegmentedControlsList.setValue(segmentedControlsList);
    }
}

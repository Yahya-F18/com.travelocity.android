package on2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.libraries.places.api.model.PlaceTypes;
import du3.C23268a;
import ge.CardinalTemplate;
import ge.EgdsButton;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsLocalizedText;
import ge.TemplateModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import l10.ClientSideImpressionEventAnalyticsFragment;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSInputValidationFragment;
import l10.EGDSTravelersInputValidationFragment;
import l10.SearchToolsCompositeLocalizedTextModel;
import l10.SearchToolsEgdsCompositeLocalizedText;
import l10.SearchToolsEgdsLocalizedText;
import ln2.AbstractC44426a;
import ln2.ProductTravelerSelectorUiState;
import ln2.TravelerValidationError;
import ma.AbstractC46506w0;
import md0.ChildInput;
import md0.DestinationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.RoomInput;
import md0.kr2;
import md0.nr0;
import md0.vr0;
import mn2.C52638a;
import nn2.C55655k;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import q10.EGDSOpenTravelerSelectorActionFragment;
import q10.EGDSRoomsTravelerSelectorFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerSelectorRoomFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EgdsSearchFormTravelersField;
import s72.C68042r;
import sb3.Option;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ProductTravelerSelectorViewModel.kt */
@Metadata(m122959d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\bJ-\u0010\u0014\u001a\u00020\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u0011*\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J#\u0010&\u001a\u0004\u0018\u00010%*\b\u0012\u0004\u0012\u00020\"0\u001e2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u001a¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0001¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020.H\u0001¢\u0006\u0004\b1\u00100J\u000f\u00103\u001a\u000202H\u0001¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u000202H\u0001¢\u0006\u0004\b5\u00104J\u001f\u00108\u001a\u00020.2\u0006\u00106\u001a\u00020\u00172\u0006\u00107\u001a\u000202H\u0001¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0006H\u0001¢\u0006\u0004\b:\u0010\bJ\u000f\u0010;\u001a\u00020+H\u0001¢\u0006\u0004\b;\u0010-J?\u0010A\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u001e0?2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010\u001e2\u0006\u0010>\u001a\u00020\u0017H\u0001¢\u0006\u0004\bA\u0010BJ7\u0010F\u001a\u00020C2\u0006\u0010D\u001a\u00020C2\u001e\u0010E\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u001e0?H\u0001¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0006H\u0001¢\u0006\u0004\bH\u0010\bJ\u0017\u0010K\u001a\u00020C2\u0006\u0010J\u001a\u00020IH\u0001¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\u00062\u0006\u0010M\u001a\u000202H\u0001¢\u0006\u0004\bN\u0010OJ\u001f\u0010R\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020P2\u0006\u0010M\u001a\u000202H\u0001¢\u0006\u0004\bR\u0010SJ!\u0010U\u001a\u00020\u00062\b\u0010T\u001a\u0004\u0018\u00010C2\u0006\u0010M\u001a\u000202H\u0001¢\u0006\u0004\bU\u0010VJ\u001f\u0010X\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\u001d2\u0006\u0010M\u001a\u000202H\u0001¢\u0006\u0004\bX\u0010YJ-\u0010[\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010W\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010Z\u001a\u000202H\u0001¢\u0006\u0004\b[\u0010\\J5\u0010_\u001a\u00020\u00062\u0006\u0010^\u001a\u00020]2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b_\u0010`J\u0011\u0010a\u001a\u0004\u0018\u00010\u001aH\u0001¢\u0006\u0004\ba\u0010bJ\u0011\u0010c\u001a\u0004\u0018\u00010%H\u0001¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u0002022\u0006\u0010e\u001a\u00020\u0016H\u0001¢\u0006\u0004\bf\u0010gJ!\u0010k\u001a\u0004\u0018\u00010%2\u0006\u0010i\u001a\u00020h2\u0006\u0010j\u001a\u000202H\u0001¢\u0006\u0004\bk\u0010lR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020p0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR(\u0010v\u001a\u00020+8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bt\u0010u\u0012\u0004\by\u0010\b\u001a\u0004\bv\u0010-\"\u0004\bw\u0010xR\u0017\u0010}\u001a\b\u0012\u0004\u0012\u00020p0z8F¢\u0006\u0006\u001a\u0004\b{\u0010|¨\u0006~"}, m122960d2 = {"Lon2/a;", "Landroidx/lifecycle/d1;", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "", "U3", "()V", "O3", "N3", "T3", "u3", "t3", "M3", "J3", "Lkotlin/Function1;", "Lmd0/w23;", "onParametersChanged", "searchCriteriaInput", "K3", "(Lkotlin/jvm/functions/Function1;Lmd0/w23;)V", "Lq10/s;", "Ll10/n1;", "r3", "(Lq10/s;)Ll10/n1;", "Lq10/k1;", "R3", "(Lq10/k1;Lmd0/w23;)Lmd0/w23;", "Lq10/d0;", "", "Lmd0/p00;", "s3", "(Lq10/d0;)Ljava/util/List;", "Lge/t1$d;", "Lmd0/kr2;", "pluralCategory", "", "z3", "(Ljava/util/List;Lmd0/kr2;)Ljava/lang/String;", "data", "Q3", "(Lq10/k1;)V", "", "x3", "()Z", "Lln2/c;", "I3", "()Lln2/c;", "B3", "", "G3", "()I", "A3", "eGDSTravelersInputValidationFragment", "errorCount", "y3", "(Ll10/n1;I)Lln2/c;", "S3", "W3", "Lq10/d0$a;", "ages", "validation", "Lkotlin/Pair;", "Lsb3/t;", "C3", "(Ljava/util/List;Ll10/n1;)Lkotlin/Pair;", "Lq10/s$d;", PlaceTypes.ROOM, "childrenErrors", "w3", "(Lq10/s$d;Lkotlin/Pair;)Lq10/s$d;", "q3", "Lq10/n0;", "eGDSTravelerSelectorRoomFragment", "E3", "(Lq10/n0;)Lq10/s$d;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "P3", "(I)V", "Lq10/w0;", "adults", "V3", "(Lq10/w0;I)V", "newRoom", "Z3", "(Lq10/s$d;I)V", "children", "X3", "(Lq10/d0;I)V", "position", "a4", "(Lq10/w0;Lq10/d0;I)V", "Lln2/a;", "action", "L3", "(Lln2/a;Lkotlin/jvm/functions/Function1;Lmd0/w23;)V", "D3", "()Lq10/k1;", "Y3", "()Ljava/lang/String;", "travelerSelector", "H3", "(Lq10/s;)I", "Ll10/y1;", "model", "num", "v3", "(Ll10/y1;I)Ljava/lang/String;", "d", "Ltz2/v;", "Law3/e0;", "Lln2/b;", "e", "Law3/e0;", "_travelerSelectorUiState", PhoneLaunchActivity.TAG, "Z", "isButtonClicked", "setButtonClicked", "(Z)V", "isButtonClicked$annotations", "Law3/s0;", "F3", "()Law3/s0;", "travelerSelectorUiState", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: on2.a */
/* loaded from: classes2.dex */
public final class C57969a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ProductTravelerSelectorUiState> _travelerSelectorUiState;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isButtonClicked;

    /* compiled from: ProductTravelerSelectorViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.selector.viewmodel.ProductTravelerSelectorViewModel$addAnotherRoom$1", m123675f = "ProductTravelerSelectorViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: on2.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230534d;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C57969a.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<EGDSRoomsTravelerSelectorFragment.Room> listM192848h;
            EGDSRoomsTravelerSelectorFragment.Room room;
            EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment;
            EGDSRoomsTravelerSelectorFragment.AddAnotherRoomButton addAnotherRoomButton;
            EgdsButton egdsButton;
            EgdsButton.Analytics analytics;
            C23268a.m68194g();
            if (this.f230534d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = C57969a.this.tracking;
            EGDSRoomsTravelerSelectorFragment roomSelectorState = ((ProductTravelerSelectorUiState) C57969a.this._travelerSelectorUiState.getValue()).getRoomSelectorState();
            C68042r.m213549l(interfaceC74590v, (roomSelectorState == null || (addAnotherRoomButton = roomSelectorState.getAddAnotherRoomButton()) == null || (egdsButton = addAnotherRoomButton.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            EGDSRoomsTravelerSelectorFragment roomSelectorState2 = ((ProductTravelerSelectorUiState) C57969a.this._travelerSelectorUiState.getValue()).getRoomSelectorState();
            if (roomSelectorState2 == null || (listM192848h = roomSelectorState2.m192848h()) == null || (room = (EGDSRoomsTravelerSelectorFragment.Room) CollectionsKt.m123365x0(listM192848h, 0)) == null || (eGDSTravelerSelectorRoomFragment = room.getEGDSTravelerSelectorRoomFragment()) == null) {
                return Unit.f159932a;
            }
            C57969a.this.m181307Z3(C57969a.this.m181289E3(eGDSTravelerSelectorRoomFragment), 0);
            C57969a.this.m181314x3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductTravelerSelectorViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.selector.viewmodel.ProductTravelerSelectorViewModel$removeRoom$1", m123675f = "ProductTravelerSelectorViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: on2.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230536d;

        /* renamed from: f */
        public final /* synthetic */ int f230538f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f230538f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C57969a.this.new b(this.f230538f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f230536d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C57969a.this.m181307Z3(null, this.f230538f);
            C57969a.this.m181314x3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductTravelerSelectorViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.selector.viewmodel.ProductTravelerSelectorViewModel$trackErrorSummaryImpressionEvent$1", m123675f = "ProductTravelerSelectorViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: on2.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230539d;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C57969a.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<EGDSRoomsTravelerSelectorFragment.Validation> listM192850j;
            Object type;
            EGDSInputValidationFragment eGDSInputValidationFragment;
            EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment;
            EGDSTravelersInputValidationFragment.ErrorSummary errorSummary;
            EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
            EGDSErrorSummaryFragment.ImpressionAnalytics impressionAnalytics;
            ClientSideImpressionEventAnalyticsFragment clientSideImpressionEventAnalyticsFragment;
            Object next;
            C23268a.m68194g();
            if (this.f230539d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            EGDSRoomsTravelerSelectorFragment roomSelectorState = ((ProductTravelerSelectorUiState) C57969a.this._travelerSelectorUiState.getValue()).getRoomSelectorState();
            if (roomSelectorState != null && (listM192850j = roomSelectorState.m192850j()) != null) {
                Iterator<T> it = listM192850j.iterator();
                do {
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                    EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment2 = ((EGDSRoomsTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                    type = eGDSTravelersInputValidationFragment2 != null ? eGDSTravelersInputValidationFragment2.getType() : null;
                    if (type == nr0.f196547g) {
                        break;
                    }
                } while (type != nr0.f196550j);
                type = next;
                EGDSRoomsTravelerSelectorFragment.Validation validation = (EGDSRoomsTravelerSelectorFragment.Validation) type;
                if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null && (eGDSTravelersInputValidationFragment = eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment()) != null && (errorSummary = eGDSTravelersInputValidationFragment.getErrorSummary()) != null && (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) != null && (impressionAnalytics = eGDSErrorSummaryFragment.getImpressionAnalytics()) != null && (clientSideImpressionEventAnalyticsFragment = impressionAnalytics.getClientSideImpressionEventAnalyticsFragment()) != null) {
                    InterfaceC74590v interfaceC74590v = C57969a.this.tracking;
                    String referrerId = clientSideImpressionEventAnalyticsFragment.getReferrerId();
                    String linkName = clientSideImpressionEventAnalyticsFragment.getLinkName();
                    if (linkName == null) {
                        linkName = "";
                    }
                    C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(linkName, referrerId, vr0.f205001h));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductTravelerSelectorViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.selector.viewmodel.ProductTravelerSelectorViewModel$updateRooms$1", m123675f = "ProductTravelerSelectorViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: on2.a$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230541d;

        /* renamed from: f */
        public final /* synthetic */ EGDSRoomsTravelerSelectorFragment.Room f230543f;

        /* renamed from: g */
        public final /* synthetic */ int f230544g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EGDSRoomsTravelerSelectorFragment.Room room, int i14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f230543f = room;
            this.f230544g = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C57969a.this.new d(this.f230543f, this.f230544g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f230541d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            EGDSRoomsTravelerSelectorFragment roomSelectorState = ((ProductTravelerSelectorUiState) C57969a.this._travelerSelectorUiState.getValue()).getRoomSelectorState();
            if (roomSelectorState != null) {
                EGDSRoomsTravelerSelectorFragment.Room room = this.f230543f;
                int i14 = this.f230544g;
                C57969a c57969a = C57969a.this;
                List listT1 = CollectionsKt.m123358t1(roomSelectorState.m192848h());
                if (room != null) {
                    Boxing.m123669a(listT1.add(room));
                } else if (CollectionsKt.m123365x0(listT1, i14) != null) {
                    listT1.remove(i14);
                }
                c57969a._travelerSelectorUiState.setValue(ProductTravelerSelectorUiState.m139872b((ProductTravelerSelectorUiState) c57969a._travelerSelectorUiState.getValue(), false, false, false, null, EGDSRoomsTravelerSelectorFragment.m192841b(roomSelectorState, null, null, null, null, null, null, listT1, null, 191, null), null, 47, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductTravelerSelectorViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.selector.viewmodel.ProductTravelerSelectorViewModel$updateTravelerSelectorRoom$1", m123675f = "ProductTravelerSelectorViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: on2.a$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230545d;

        /* renamed from: f */
        public final /* synthetic */ int f230547f;

        /* renamed from: g */
        public final /* synthetic */ EGDSTravelerStepInputFragment f230548g;

        /* renamed from: h */
        public final /* synthetic */ EGDSTravelerChildrenFragment f230549h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i14, EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f230547f = i14;
            this.f230548g = eGDSTravelerStepInputFragment;
            this.f230549h = eGDSTravelerChildrenFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C57969a.this.new e(this.f230547f, this.f230548g, this.f230549h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f230545d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            EGDSRoomsTravelerSelectorFragment roomSelectorState = ((ProductTravelerSelectorUiState) C57969a.this._travelerSelectorUiState.getValue()).getRoomSelectorState();
            if (roomSelectorState != null) {
                int i14 = this.f230547f;
                EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = this.f230548g;
                EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment = this.f230549h;
                C57969a c57969a = C57969a.this;
                List listT1 = CollectionsKt.m123358t1(roomSelectorState.m192848h());
                EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment = ((EGDSRoomsTravelerSelectorFragment.Room) listT1.get(i14)).getEGDSTravelerSelectorRoomFragment();
                listT1.set(i14, new EGDSRoomsTravelerSelectorFragment.Room("", new EGDSTravelerSelectorRoomFragment(new EGDSTravelerSelectorRoomFragment.Adults("", eGDSTravelerStepInputFragment), new EGDSTravelerSelectorRoomFragment.Children("", eGDSTravelerChildrenFragment), null, null, eGDSTravelerSelectorRoomFragment.getLabel(), eGDSTravelerSelectorRoomFragment.getRemoveRoomButton(), eGDSTravelerSelectorRoomFragment.getTravelerNote())));
                c57969a._travelerSelectorUiState.setValue(ProductTravelerSelectorUiState.m139872b((ProductTravelerSelectorUiState) c57969a._travelerSelectorUiState.getValue(), false, false, false, null, EGDSRoomsTravelerSelectorFragment.m192841b(roomSelectorState, null, null, null, null, null, null, listT1, null, 191, null), null, 47, null));
                c57969a.m181314x3();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C57969a(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
        this._travelerSelectorUiState = C5629u0.m25784a(new ProductTravelerSelectorUiState(false, false, false, null, null, null, 63, null));
        m181278M3();
    }

    /* renamed from: M3 */
    private final void m181278M3() {
        TravelerValidationError travelerValidationErrorM181293I3 = m181293I3();
        if (travelerValidationErrorM181293I3.getShowValidationError()) {
            InterfaceC5597e0<ProductTravelerSelectorUiState> interfaceC5597e0 = this._travelerSelectorUiState;
            interfaceC5597e0.setValue(ProductTravelerSelectorUiState.m139872b(interfaceC5597e0.getValue(), false, false, false, travelerValidationErrorM181293I3, null, null, 55, null));
        }
    }

    /* renamed from: O3 */
    private final void m181279O3() {
        InterfaceC5597e0<ProductTravelerSelectorUiState> interfaceC5597e0 = this._travelerSelectorUiState;
        interfaceC5597e0.setValue(ProductTravelerSelectorUiState.m139872b(interfaceC5597e0.getValue(), false, false, false, null, null, null, 61, null));
    }

    /* renamed from: U3 */
    private final void m181280U3() {
        InterfaceC5597e0<ProductTravelerSelectorUiState> interfaceC5597e0 = this._travelerSelectorUiState;
        interfaceC5597e0.setValue(ProductTravelerSelectorUiState.m139872b(interfaceC5597e0.getValue(), false, true, false, null, null, null, 61, null));
    }

    /* renamed from: t3 */
    private final void m181283t3() {
        EGDSRoomsTravelerSelectorFragment.CloseButton closeButton;
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        this.isButtonClicked = true;
        InterfaceC74590v interfaceC74590v = this.tracking;
        EGDSRoomsTravelerSelectorFragment roomSelectorState = this._travelerSelectorUiState.getValue().getRoomSelectorState();
        C68042r.m213549l(interfaceC74590v, (roomSelectorState == null || (closeButton = roomSelectorState.getCloseButton()) == null || (egdsButton = closeButton.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
    }

    /* renamed from: u3 */
    private final void m181284u3() {
        EGDSRoomsTravelerSelectorFragment.DoneButton doneButton;
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        this.isButtonClicked = true;
        InterfaceC74590v interfaceC74590v = this.tracking;
        EGDSRoomsTravelerSelectorFragment roomSelectorState = this._travelerSelectorUiState.getValue().getRoomSelectorState();
        C68042r.m213549l(interfaceC74590v, (roomSelectorState == null || (doneButton = roomSelectorState.getDoneButton()) == null || (egdsButton = doneButton.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
    }

    /* renamed from: A3 */
    public final int m181285A3() {
        List<EGDSRoomsTravelerSelectorFragment.Room> listM192848h;
        List<EGDSTravelerChildrenFragment.Age> listM192645d;
        ArrayList arrayList = new ArrayList();
        EGDSRoomsTravelerSelectorFragment roomSelectorState = this._travelerSelectorUiState.getValue().getRoomSelectorState();
        if (roomSelectorState != null && (listM192848h = roomSelectorState.m192848h()) != null) {
            Iterator<T> it = listM192848h.iterator();
            while (it.hasNext()) {
                EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM165374b = C52638a.m165374b((EGDSRoomsTravelerSelectorFragment.Room) it.next());
                if (eGDSTravelerChildrenFragmentM165374b != null && (listM192645d = eGDSTravelerChildrenFragmentM165374b.m192645d()) != null) {
                    Iterator<T> it4 = listM192645d.iterator();
                    while (it4.hasNext()) {
                        EGDSBasicOptionFragment eGDSBasicOptionFragmentM165375c = C52638a.m165375c((EGDSTravelerChildrenFragment.Age) it4.next());
                        if (eGDSBasicOptionFragmentM165375c != null) {
                            arrayList.add(eGDSBasicOptionFragmentM165375c.getValue());
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (Intrinsics.m123810e((String) obj, "default")) {
                arrayList2.add(obj);
            }
        }
        return arrayList2.size();
    }

    @NotNull
    /* renamed from: B3 */
    public final TravelerValidationError m181286B3() {
        EGDSRoomsTravelerSelectorFragment roomSelectorState;
        List<EGDSRoomsTravelerSelectorFragment.Validation> listM192850j;
        Object obj;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment;
        TravelerValidationError travelerValidationError = new TravelerValidationError(false, null, null, 7, null);
        int iM181285A3 = m181285A3();
        if (iM181285A3 != 0 && (roomSelectorState = this._travelerSelectorUiState.getValue().getRoomSelectorState()) != null && (listM192850j = roomSelectorState.m192850j()) != null) {
            Iterator<T> it = listM192850j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment2 = ((EGDSRoomsTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                if ((eGDSTravelersInputValidationFragment2 != null ? eGDSTravelersInputValidationFragment2.getType() : null) == nr0.f196547g) {
                    obj = next;
                    break;
                }
            }
            EGDSRoomsTravelerSelectorFragment.Validation validation = (EGDSRoomsTravelerSelectorFragment.Validation) obj;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null && (eGDSTravelersInputValidationFragment = eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment()) != null) {
                return m181315y3(eGDSTravelersInputValidationFragment, iM181285A3);
            }
        }
        return travelerValidationError;
    }

    @NotNull
    /* renamed from: C3 */
    public final Pair<List<Option>, List<String>> m181287C3(List<EGDSTravelerChildrenFragment.Age> ages, @NotNull EGDSTravelersInputValidationFragment validation) {
        Intrinsics.checkNotNullParameter(validation, "validation");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (ages != null) {
            Iterator<T> it = ages.iterator();
            while (it.hasNext()) {
                EGDSBasicOptionFragment eGDSBasicOptionFragmentM165375c = C52638a.m165375c((EGDSTravelerChildrenFragment.Age) it.next());
                if (eGDSBasicOptionFragmentM165375c != null) {
                    arrayList.add(new Option(eGDSBasicOptionFragmentM165375c.getLabel(), eGDSBasicOptionFragmentM165375c.getValue()));
                    arrayList2.add(Intrinsics.m123810e(eGDSBasicOptionFragmentM165375c.getLabel(), "-1") ? validation.getErrorMessage() : "");
                }
            }
        }
        return TuplesKt.m122991a(arrayList, arrayList2);
    }

    /* renamed from: D3 */
    public final EgdsSearchFormTravelersField m181288D3() {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EgdsSearchFormTravelersField travelerSelectorState = this._travelerSelectorUiState.getValue().getTravelerSelectorState();
        EGDSRoomsTravelerSelectorFragment roomSelectorState = this._travelerSelectorUiState.getValue().getRoomSelectorState();
        if (travelerSelectorState == null || (action = travelerSelectorState.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null) {
            return null;
        }
        EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelector = eGDSOpenTravelerSelectorActionFragment.getTravelerSelector();
        EgdsSearchFormTravelersField.Action action2 = travelerSelectorState.getAction();
        return EgdsSearchFormTravelersField.m192729b(travelerSelectorState, action2 != null ? EgdsSearchFormTravelersField.Action.m192744b(action2, null, EGDSOpenTravelerSelectorActionFragment.m192805b(eGDSOpenTravelerSelectorActionFragment, null, EGDSOpenTravelerSelectorActionFragment.TravelerSelector.m192811b(travelerSelector, null, roomSelectorState, null, 1, null), 1, null), 1, null) : null, null, null, null, null, null, null, null, null, false, null, null, m181306Y3(), 4094, null);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    @org.jetbrains.annotations.NotNull
    /* renamed from: E3 */
    public final q10.EGDSRoomsTravelerSelectorFragment.Room m181289E3(@org.jetbrains.annotations.NotNull q10.EGDSTravelerSelectorRoomFragment r22) {
        /*
            r21 = this;
            java.lang.String r0 = "eGDSTravelerSelectorRoomFragment"
            r1 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            q10.n0$a r0 = r1.getAdults()
            q10.w0 r2 = r0.getEGDSTravelerStepInputFragment()
            q10.n0$b r0 = r1.getChildren()
            q10.d0 r0 = r0.getEGDSTravelerChildrenFragment()
            q10.n0$a r4 = new q10.n0$a
            r19 = 0
            if (r2 == 0) goto L48
            r17 = 8191(0x1fff, float:1.1478E-41)
            r18 = 0
            r3 = 0
            r5 = r4
            r4 = 0
            r6 = r5
            r5 = 0
            r7 = r6
            r6 = 0
            r8 = r7
            r7 = 0
            r9 = r8
            r8 = 0
            r10 = r9
            r9 = 0
            r11 = r10
            r10 = 0
            r12 = r11
            r11 = 0
            r13 = r12
            r12 = 0
            r14 = r13
            r13 = 0
            r15 = r14
            r14 = 0
            r16 = r15
            r15 = 0
            r20 = r16
            r16 = 1
            r21 = r0
            r0 = r20
            q10.w0 r2 = q10.EGDSTravelerStepInputFragment.m192888b(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            goto L4d
        L48:
            r21 = r0
            r0 = r4
            r2 = r19
        L4d:
            java.lang.String r11 = ""
            r0.<init>(r11, r2)
            if (r21 == 0) goto L60
            r7 = 12
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r3 = r21
            q10.d0 r19 = nn2.C55655k.m173596q(r3, r4, r5, r6, r7, r8)
        L60:
            r2 = r19
            q10.n0$b r5 = new q10.n0$b
            r5.<init>(r11, r2)
            q10.n0$e r8 = r1.getLabel()
            q10.n0$f r9 = r1.getRemoveRoomButton()
            q10.n0$g r10 = r1.getTravelerNote()
            q10.n0 r3 = new q10.n0
            r6 = 0
            r7 = 0
            r4 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            q10.s$d r0 = new q10.s$d
            r0.<init>(r11, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: on2.C57969a.m181289E3(q10.n0):q10.s$d");
    }

    @NotNull
    /* renamed from: F3 */
    public final InterfaceC5625s0<ProductTravelerSelectorUiState> m181290F3() {
        return this._travelerSelectorUiState;
    }

    /* renamed from: G3 */
    public final int m181291G3() {
        List<EGDSRoomsTravelerSelectorFragment.Room> listM192848h;
        EGDSRoomsTravelerSelectorFragment roomSelectorState = this._travelerSelectorUiState.getValue().getRoomSelectorState();
        int size = 0;
        if (roomSelectorState != null && (listM192848h = roomSelectorState.m192848h()) != null) {
            for (EGDSRoomsTravelerSelectorFragment.Room room : listM192848h) {
                EGDSTravelerStepInputFragment eGDSTravelerStepInputFragmentM165373a = C52638a.m165373a(room);
                if (eGDSTravelerStepInputFragmentM165373a != null) {
                    size += eGDSTravelerStepInputFragmentM165373a.getValue();
                }
                EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM165374b = C52638a.m165374b(room);
                if (eGDSTravelerChildrenFragmentM165374b != null) {
                    size += eGDSTravelerChildrenFragmentM165374b.m192645d().size();
                }
            }
        }
        return size;
    }

    /* renamed from: H3 */
    public final int m181292H3(@NotNull EGDSRoomsTravelerSelectorFragment travelerSelector) {
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        Iterator<T> it = travelerSelector.m192848h().iterator();
        int iM165377e = 0;
        while (it.hasNext()) {
            EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment = ((EGDSRoomsTravelerSelectorFragment.Room) it.next()).getEGDSTravelerSelectorRoomFragment();
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = eGDSTravelerSelectorRoomFragment.getAdults().getEGDSTravelerStepInputFragment();
            iM165377e = iM165377e + C52638a.m165377e(eGDSTravelerStepInputFragment != null ? Integer.valueOf(eGDSTravelerStepInputFragment.getValue()) : null) + C52638a.m165377e(C52638a.m165376d(eGDSTravelerSelectorRoomFragment.getChildren().getEGDSTravelerChildrenFragment()));
        }
        return iM165377e;
    }

    @NotNull
    /* renamed from: I3 */
    public final TravelerValidationError m181293I3() {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment = null;
        TravelerValidationError travelerValidationError = new TravelerValidationError(false, null, null, 7, null);
        EGDSRoomsTravelerSelectorFragment roomSelectorState = this._travelerSelectorUiState.getValue().getRoomSelectorState();
        if ((roomSelectorState != null ? roomSelectorState.m192850j() : null) != null) {
            List<EGDSRoomsTravelerSelectorFragment.Validation> listM192850j = roomSelectorState.m192850j();
            if (listM192850j != null) {
                Iterator<T> it = listM192850j.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment2 = ((EGDSRoomsTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                    if ((eGDSTravelersInputValidationFragment2 != null ? eGDSTravelersInputValidationFragment2.getType() : null) == nr0.f196550j) {
                        break;
                    }
                }
                EGDSRoomsTravelerSelectorFragment.Validation validation = (EGDSRoomsTravelerSelectorFragment.Validation) next;
                if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                    eGDSTravelersInputValidationFragment = eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment();
                }
            }
            if (eGDSTravelersInputValidationFragment != null) {
                Integer maxCount = eGDSTravelersInputValidationFragment.getMaxCount();
                if (m181291G3() > (maxCount != null ? maxCount.intValue() : Integer.MAX_VALUE)) {
                    return new TravelerValidationError(true, eGDSTravelersInputValidationFragment.getErrorMessage(), nr0.f196550j);
                }
            }
        }
        return travelerValidationError;
    }

    /* renamed from: J3 */
    public final void m181294J3() {
        m181283t3();
        ProductTravelerSelectorUiState value = this._travelerSelectorUiState.getValue();
        this._travelerSelectorUiState.setValue(ProductTravelerSelectorUiState.m139872b(value, false, false, false, new TravelerValidationError(false, null, null, 7, null), C52638a.m165378f(value.getTravelerSelectorState()), null, 35, null));
    }

    /* renamed from: K3 */
    public final void m181295K3(Function1<? super PropertySearchCriteriaInput, Unit> onParametersChanged, PropertySearchCriteriaInput searchCriteriaInput) {
        m181284u3();
        if (!m181314x3()) {
            m181280U3();
            return;
        }
        EgdsSearchFormTravelersField egdsSearchFormTravelersFieldM181288D3 = m181288D3();
        InterfaceC5597e0<ProductTravelerSelectorUiState> interfaceC5597e0 = this._travelerSelectorUiState;
        interfaceC5597e0.setValue(ProductTravelerSelectorUiState.m139872b(interfaceC5597e0.getValue(), false, false, false, null, null, egdsSearchFormTravelersFieldM181288D3, 27, null));
        if (egdsSearchFormTravelersFieldM181288D3 != null) {
            onParametersChanged.invoke(m181300R3(egdsSearchFormTravelersFieldM181288D3, searchCriteriaInput));
        }
    }

    /* renamed from: L3 */
    public final void m181296L3(@NotNull AbstractC44426a action, @NotNull Function1<? super PropertySearchCriteriaInput, Unit> onParametersChanged, PropertySearchCriteriaInput searchCriteriaInput) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onParametersChanged, "onParametersChanged");
        if (action instanceof AbstractC44426a.h) {
            m181294J3();
            return;
        }
        if (action instanceof AbstractC44426a.d) {
            m181279O3();
            return;
        }
        if (action instanceof AbstractC44426a.b) {
            m181295K3(onParametersChanged, searchCriteriaInput);
            return;
        }
        if (action instanceof AbstractC44426a.c) {
            m181297N3();
            return;
        }
        if (action instanceof AbstractC44426a.a) {
            m181309q3();
            m181314x3();
            return;
        }
        if (action instanceof AbstractC44426a.RemoveRoomClicked) {
            m181298P3(((AbstractC44426a.RemoveRoomClicked) action).getIndex());
            m181314x3();
            m181302T3();
        } else if (action instanceof AbstractC44426a.e) {
            AbstractC44426a.e eVar = (AbstractC44426a.e) action;
            m181303V3(eVar.getAdults(), eVar.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String());
            m181314x3();
        } else if (action instanceof AbstractC44426a.f) {
            AbstractC44426a.f fVar = (AbstractC44426a.f) action;
            m181305X3(fVar.getChildren(), fVar.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String());
            m181314x3();
        } else {
            if (!(action instanceof AbstractC44426a.i)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC5597e0<ProductTravelerSelectorUiState> interfaceC5597e0 = this._travelerSelectorUiState;
            interfaceC5597e0.setValue(ProductTravelerSelectorUiState.m139872b(interfaceC5597e0.getValue(), false, false, true, null, null, null, 59, null));
        }
    }

    /* renamed from: N3 */
    public final void m181297N3() {
        InterfaceC5597e0<ProductTravelerSelectorUiState> interfaceC5597e0 = this._travelerSelectorUiState;
        interfaceC5597e0.setValue(ProductTravelerSelectorUiState.m139872b(interfaceC5597e0.getValue(), false, false, false, null, null, null, 62, null));
    }

    /* renamed from: P3 */
    public final void m181298P3(int index) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(index, null), 3, null);
    }

    /* renamed from: Q3 */
    public final void m181299Q3(@NotNull EgdsSearchFormTravelersField data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC5597e0<ProductTravelerSelectorUiState> interfaceC5597e0 = this._travelerSelectorUiState;
        interfaceC5597e0.setValue(ProductTravelerSelectorUiState.m139872b(interfaceC5597e0.getValue(), false, false, false, null, C52638a.m165378f(data), data, 15, null));
    }

    /* renamed from: R3 */
    public final PropertySearchCriteriaInput m181300R3(EgdsSearchFormTravelersField egdsSearchFormTravelersField, PropertySearchCriteriaInput propertySearchCriteriaInput) {
        PropertySearchCriteriaInput propertySearchCriteriaInputM161534b;
        List listM123527n;
        List<EGDSRoomsTravelerSelectorFragment.Room> listM192848h;
        if (propertySearchCriteriaInput != null) {
            PrimaryPropertyCriteriaInput primary = propertySearchCriteriaInput.getPrimary();
            EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragmentM165378f = C52638a.m165378f(egdsSearchFormTravelersField);
            if (eGDSRoomsTravelerSelectorFragmentM165378f == null || (listM192848h = eGDSRoomsTravelerSelectorFragmentM165378f.m192848h()) == null) {
                listM123527n = C41063f.m123527n();
            } else {
                List<EGDSRoomsTravelerSelectorFragment.Room> list = listM192848h;
                listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                for (EGDSRoomsTravelerSelectorFragment.Room room : list) {
                    EGDSTravelerStepInputFragment eGDSTravelerStepInputFragmentM165373a = C52638a.m165373a(room);
                    int value = eGDSTravelerStepInputFragmentM165373a != null ? eGDSTravelerStepInputFragmentM165373a.getValue() : 2;
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM165374b = C52638a.m165374b(room);
                    listM123527n.add(new RoomInput(value, companion.m146519c(eGDSTravelerChildrenFragmentM165374b != null ? m181311s3(eGDSTravelerChildrenFragmentM165374b) : null)));
                }
            }
            propertySearchCriteriaInputM161534b = PropertySearchCriteriaInput.m161534b(propertySearchCriteriaInput, PrimaryPropertyCriteriaInput.m153513b(primary, null, null, null, listM123527n, 7, null), null, 2, null);
        } else {
            propertySearchCriteriaInputM161534b = null;
        }
        return propertySearchCriteriaInputM161534b == null ? new PropertySearchCriteriaInput(new PrimaryPropertyCriteriaInput(null, new DestinationInput(null, null, null, null, null, null, null, 127, null), null, C41063f.m123527n(), 5, null), null, 2, null) : propertySearchCriteriaInputM161534b;
    }

    /* renamed from: S3 */
    public final void m181301S3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(null), 3, null);
    }

    /* renamed from: T3 */
    public final void m181302T3() {
        InterfaceC5597e0<ProductTravelerSelectorUiState> interfaceC5597e0 = this._travelerSelectorUiState;
        interfaceC5597e0.setValue(ProductTravelerSelectorUiState.m139872b(interfaceC5597e0.getValue(), true, false, false, null, null, null, 62, null));
    }

    /* renamed from: V3 */
    public final void m181303V3(@NotNull EGDSTravelerStepInputFragment adults, int index) {
        List<EGDSRoomsTravelerSelectorFragment.Room> listM192848h;
        EGDSRoomsTravelerSelectorFragment.Room room;
        Intrinsics.checkNotNullParameter(adults, "adults");
        EGDSRoomsTravelerSelectorFragment roomSelectorState = this._travelerSelectorUiState.getValue().getRoomSelectorState();
        if (roomSelectorState == null || (listM192848h = roomSelectorState.m192848h()) == null || (room = (EGDSRoomsTravelerSelectorFragment.Room) CollectionsKt.m123365x0(listM192848h, index)) == null) {
            return;
        }
        m181308a4(adults, C52638a.m165374b(room), index);
    }

    /* renamed from: W3 */
    public final boolean m181304W3() {
        EGDSRoomsTravelerSelectorFragment roomSelectorState;
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragmentM181310r3;
        if (m181285A3() == 0 || (roomSelectorState = this._travelerSelectorUiState.getValue().getRoomSelectorState()) == null || (eGDSTravelersInputValidationFragmentM181310r3 = m181310r3(roomSelectorState)) == null) {
            return false;
        }
        List listT1 = CollectionsKt.m123358t1(roomSelectorState.m192848h());
        ListIterator listIterator = listT1.listIterator();
        while (listIterator.hasNext()) {
            EGDSRoomsTravelerSelectorFragment.Room room = (EGDSRoomsTravelerSelectorFragment.Room) listIterator.next();
            EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM165374b = C52638a.m165374b(room);
            listIterator.set(m181313w3(room, m181287C3(eGDSTravelerChildrenFragmentM165374b != null ? eGDSTravelerChildrenFragmentM165374b.m192645d() : null, eGDSTravelersInputValidationFragmentM181310r3)));
        }
        InterfaceC5597e0<ProductTravelerSelectorUiState> interfaceC5597e0 = this._travelerSelectorUiState;
        interfaceC5597e0.setValue(ProductTravelerSelectorUiState.m139872b(interfaceC5597e0.getValue(), false, false, false, null, EGDSRoomsTravelerSelectorFragment.m192841b(roomSelectorState, null, null, null, null, null, null, listT1, null, 191, null), null, 47, null));
        return true;
    }

    /* renamed from: X3 */
    public final void m181305X3(@NotNull EGDSTravelerChildrenFragment children, int index) {
        List<EGDSRoomsTravelerSelectorFragment.Room> listM192848h;
        EGDSRoomsTravelerSelectorFragment.Room room;
        Intrinsics.checkNotNullParameter(children, "children");
        if (m181285A3() == 0) {
            this.isButtonClicked = false;
        }
        EGDSRoomsTravelerSelectorFragment roomSelectorState = this._travelerSelectorUiState.getValue().getRoomSelectorState();
        if (roomSelectorState == null || (listM192848h = roomSelectorState.m192848h()) == null || (room = (EGDSRoomsTravelerSelectorFragment.Room) CollectionsKt.m123365x0(listM192848h, index)) == null) {
            return;
        }
        m181308a4(C52638a.m165373a(room), children, index);
    }

    /* renamed from: Y3 */
    public final String m181306Y3() {
        Object next;
        Object next2;
        SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText;
        EGDSRoomsTravelerSelectorFragment roomSelectorState = this._travelerSelectorUiState.getValue().getRoomSelectorState();
        EgdsSearchFormTravelersField travelerSelectorState = this._travelerSelectorUiState.getValue().getTravelerSelectorState();
        EgdsSearchFormTravelersField.LabelTemplate labelTemplate = travelerSelectorState != null ? travelerSelectorState.getLabelTemplate() : null;
        SearchToolsEgdsCompositeLocalizedText searchToolsEgdsCompositeLocalizedText = (labelTemplate == null || (searchToolsEgdsLocalizedText = labelTemplate.getSearchToolsEgdsLocalizedText()) == null) ? null : searchToolsEgdsLocalizedText.getSearchToolsEgdsCompositeLocalizedText();
        if (roomSelectorState != null && labelTemplate != null && searchToolsEgdsCompositeLocalizedText != null) {
            int size = roomSelectorState.m192848h().size();
            Iterator<T> it = searchToolsEgdsCompositeLocalizedText.m134350b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((SearchToolsEgdsCompositeLocalizedText.Model) next).getSearchToolsCompositeLocalizedTextModel().getKey(), ShareLogConstants.ROOMS)) {
                    break;
                }
            }
            SearchToolsEgdsCompositeLocalizedText.Model model = (SearchToolsEgdsCompositeLocalizedText.Model) next;
            SearchToolsCompositeLocalizedTextModel searchToolsCompositeLocalizedTextModel = model != null ? model.getSearchToolsCompositeLocalizedTextModel() : null;
            Iterator<T> it4 = searchToolsEgdsCompositeLocalizedText.m134350b().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                if (Intrinsics.m123810e(((SearchToolsEgdsCompositeLocalizedText.Model) next2).getSearchToolsCompositeLocalizedTextModel().getKey(), "travelers")) {
                    break;
                }
            }
            SearchToolsEgdsCompositeLocalizedText.Model model2 = (SearchToolsEgdsCompositeLocalizedText.Model) next2;
            SearchToolsCompositeLocalizedTextModel searchToolsCompositeLocalizedTextModel2 = model2 != null ? model2.getSearchToolsCompositeLocalizedTextModel() : null;
            if (searchToolsCompositeLocalizedTextModel != null && searchToolsCompositeLocalizedTextModel2 != null) {
                String strM181312v3 = m181312v3(searchToolsCompositeLocalizedTextModel, size);
                String str = strM181312v3 == null ? "" : strM181312v3;
                String strM181312v32 = m181312v3(searchToolsCompositeLocalizedTextModel2, m181292H3(roomSelectorState));
                String str2 = strM181312v32 == null ? "" : strM181312v32;
                return C41405k.m130407J(C41405k.m130407J(searchToolsEgdsCompositeLocalizedText.getTemplate(), "${" + searchToolsCompositeLocalizedTextModel2.getKey() + "}", str2, false, 4, null), "${" + searchToolsCompositeLocalizedTextModel.getKey() + "}", str, false, 4, null);
            }
        }
        return null;
    }

    /* renamed from: Z3 */
    public final void m181307Z3(EGDSRoomsTravelerSelectorFragment.Room newRoom, int index) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(newRoom, index, null), 3, null);
    }

    /* renamed from: a4 */
    public final void m181308a4(EGDSTravelerStepInputFragment adults, EGDSTravelerChildrenFragment children, int position) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(position, adults, children, null), 3, null);
    }

    /* renamed from: q3 */
    public final void m181309q3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    /* renamed from: r3 */
    public final EGDSTravelersInputValidationFragment m181310r3(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment) {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        List<EGDSRoomsTravelerSelectorFragment.Validation> listM192850j = eGDSRoomsTravelerSelectorFragment.m192850j();
        if (listM192850j != null) {
            Iterator<T> it = listM192850j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment = ((EGDSRoomsTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                if ((eGDSTravelersInputValidationFragment != null ? eGDSTravelersInputValidationFragment.getType() : null) == nr0.f196547g) {
                    break;
                }
            }
            EGDSRoomsTravelerSelectorFragment.Validation validation = (EGDSRoomsTravelerSelectorFragment.Validation) next;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                return eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment();
            }
        }
        return null;
    }

    /* renamed from: s3 */
    public final List<ChildInput> m181311s3(EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment) {
        String label;
        String value;
        Integer intOrNull;
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        EGDSTravelerChildAgeSelectFragment.Option option;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = eGDSTravelerChildrenFragment.getCount().getEGDSTravelerStepInputFragment();
        List listI1 = CollectionsKt.m123336i1(eGDSTravelerChildrenFragment.m192645d(), eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.getValue() : eGDSTravelerChildrenFragment.m192645d().size());
        ArrayList arrayList = new ArrayList();
        Iterator it = listI1.iterator();
        while (true) {
            Integer intOrNull2 = null;
            if (!it.hasNext()) {
                break;
            }
            EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = ((EGDSTravelerChildrenFragment.Age) it.next()).getEGDSTravelerChildAgeSelectFragment();
            EGDSBasicOptionFragment eGDSBasicOptionFragment = (eGDSTravelerChildAgeSelectFragment == null || (listM192924e = eGDSTravelerChildAgeSelectFragment.m192924e()) == null || (option = (EGDSTravelerChildAgeSelectFragment.Option) CollectionsKt.firstOrNull(listM192924e)) == null) ? null : option.getEGDSBasicOptionFragment();
            if (eGDSBasicOptionFragment != null && (value = eGDSBasicOptionFragment.getValue()) != null && (intOrNull = StringsKt.toIntOrNull(value)) != null) {
                intOrNull2 = intOrNull;
            } else if (eGDSBasicOptionFragment != null && (label = eGDSBasicOptionFragment.getLabel()) != null) {
                intOrNull2 = StringsKt.toIntOrNull(label);
            }
            if (intOrNull2 != null) {
                arrayList.add(intOrNull2);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(new ChildInput(((Number) it4.next()).intValue()));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    /* renamed from: v3 */
    public final String m181312v3(@NotNull SearchToolsCompositeLocalizedTextModel model, int num) {
        TemplateModel templateModel;
        Intrinsics.checkNotNullParameter(model, "model");
        EgdsCardinalLocalizedText egdsCardinalLocalizedText = model.getModels().getEgdsCardinalLocalizedText();
        String key = null;
        if (egdsCardinalLocalizedText == null) {
            return null;
        }
        String strM181316z3 = m181316z3(egdsCardinalLocalizedText.m88236e(), kr2.f194518h);
        if (strM181316z3 == null) {
            strM181316z3 = "";
        }
        String strM181316z32 = m181316z3(egdsCardinalLocalizedText.m88236e(), C52638a.m165379g(num));
        String str = strM181316z32 == null ? strM181316z3 : strM181316z32;
        EgdsCardinalLocalizedText.Model model2 = (EgdsCardinalLocalizedText.Model) CollectionsKt.firstOrNull(egdsCardinalLocalizedText.m88234c());
        if (model2 != null && (templateModel = model2.getTemplateModel()) != null) {
            key = templateModel.getKey();
        }
        return C41405k.m130407J(str, "${" + key + "}", String.valueOf(num), false, 4, null);
    }

    @NotNull
    /* renamed from: w3 */
    public final EGDSRoomsTravelerSelectorFragment.Room m181313w3(@NotNull EGDSRoomsTravelerSelectorFragment.Room room, @NotNull Pair<? extends List<Option>, ? extends List<String>> childrenErrors) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(childrenErrors, "childrenErrors");
        EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment = room.getEGDSTravelerSelectorRoomFragment();
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM165374b = C52638a.m165374b(room);
        if (eGDSTravelerChildrenFragmentM165374b == null) {
            return room;
        }
        return EGDSRoomsTravelerSelectorFragment.Room.m192857b(room, null, EGDSTravelerSelectorRoomFragment.m192772b(eGDSTravelerSelectorRoomFragment, null, EGDSTravelerSelectorRoomFragment.Children.m192785b(eGDSTravelerSelectorRoomFragment.getChildren(), null, C55655k.m173595p(eGDSTravelerChildrenFragmentM165374b, C52638a.m165377e(C52638a.m165376d(eGDSTravelerChildrenFragmentM165374b)), childrenErrors.m122971f(), childrenErrors.m122970e()), 1, null), null, null, room.getEGDSTravelerSelectorRoomFragment().getLabel(), room.getEGDSTravelerSelectorRoomFragment().getRemoveRoomButton(), room.getEGDSTravelerSelectorRoomFragment().getTravelerNote(), 13, null), 1, null);
    }

    /* renamed from: x3 */
    public final boolean m181314x3() {
        TravelerValidationError travelerValidationErrorM181293I3 = m181293I3();
        TravelerValidationError travelerValidationErrorM181286B3 = this.isButtonClicked ? m181286B3() : new TravelerValidationError(false, null, null, 7, null);
        boolean z14 = (travelerValidationErrorM181293I3.getShowValidationError() || travelerValidationErrorM181286B3.getShowValidationError()) ? false : true;
        if (z14) {
            InterfaceC5597e0<ProductTravelerSelectorUiState> interfaceC5597e0 = this._travelerSelectorUiState;
            interfaceC5597e0.setValue(ProductTravelerSelectorUiState.m139872b(interfaceC5597e0.getValue(), false, false, false, new TravelerValidationError(false, null, null, 7, null), null, null, 55, null));
            return z14;
        }
        if (!this._travelerSelectorUiState.getValue().getValidationErrorSummary().getShowValidationError()) {
            m181301S3();
        }
        if (travelerValidationErrorM181286B3.getShowValidationError()) {
            m181304W3();
            InterfaceC5597e0<ProductTravelerSelectorUiState> interfaceC5597e02 = this._travelerSelectorUiState;
            interfaceC5597e02.setValue(ProductTravelerSelectorUiState.m139872b(interfaceC5597e02.getValue(), false, false, false, travelerValidationErrorM181286B3, null, null, 55, null));
            return z14;
        }
        if (travelerValidationErrorM181293I3.getShowValidationError()) {
            InterfaceC5597e0<ProductTravelerSelectorUiState> interfaceC5597e03 = this._travelerSelectorUiState;
            interfaceC5597e03.setValue(ProductTravelerSelectorUiState.m139872b(interfaceC5597e03.getValue(), false, false, false, travelerValidationErrorM181293I3, null, null, 55, null));
        }
        return z14;
    }

    @NotNull
    /* renamed from: y3 */
    public final TravelerValidationError m181315y3(@NotNull EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment, int errorCount) {
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
        EGDSErrorSummaryFragment.HeadingTemplate headingTemplate;
        EgdsLocalizedText egdsLocalizedText;
        EgdsCardinalLocalizedText egdsCardinalLocalizedText;
        List<EgdsCardinalLocalizedText.Template> listM88236e;
        String strM130407J;
        Object next;
        CardinalTemplate cardinalTemplate;
        String template;
        Intrinsics.checkNotNullParameter(eGDSTravelersInputValidationFragment, "eGDSTravelersInputValidationFragment");
        TravelerValidationError travelerValidationError = new TravelerValidationError(false, null, null, 7, null);
        EGDSTravelersInputValidationFragment.ErrorSummary errorSummary = eGDSTravelersInputValidationFragment.getErrorSummary();
        if (errorSummary == null || (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) == null || (headingTemplate = eGDSErrorSummaryFragment.getHeadingTemplate()) == null || (egdsLocalizedText = headingTemplate.getEgdsLocalizedText()) == null || (egdsCardinalLocalizedText = egdsLocalizedText.getEgdsCardinalLocalizedText()) == null || (listM88236e = egdsCardinalLocalizedText.m88236e()) == null) {
            return travelerValidationError;
        }
        kr2 kr2VarM165379g = C52638a.m165379g(errorCount);
        Iterator<T> it = listM88236e.iterator();
        while (true) {
            strM130407J = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EgdsCardinalLocalizedText.Template) next).getCardinalTemplate().getCategory() == kr2VarM165379g) {
                break;
            }
        }
        EgdsCardinalLocalizedText.Template template2 = (EgdsCardinalLocalizedText.Template) next;
        if (template2 != null && (cardinalTemplate = template2.getCardinalTemplate()) != null && (template = cardinalTemplate.getTemplate()) != null) {
            strM130407J = C41405k.m130407J(template, "${errorCount}", String.valueOf(errorCount), false, 4, null);
        }
        return new TravelerValidationError(true, strM130407J, nr0.f196547g);
    }

    /* renamed from: z3 */
    public final String m181316z3(List<EgdsCardinalLocalizedText.Template> list, kr2 kr2Var) {
        Object next;
        CardinalTemplate cardinalTemplate;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EgdsCardinalLocalizedText.Template) next).getCardinalTemplate().getCategory() == kr2Var) {
                break;
            }
        }
        EgdsCardinalLocalizedText.Template template = (EgdsCardinalLocalizedText.Template) next;
        if (template == null || (cardinalTemplate = template.getCardinalTemplate()) == null) {
            return null;
        }
        return cardinalTemplate.getTemplate();
    }
}

package zf2;

import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ChildInput;
import md0.ContextInput;
import md0.CoordinatesInput;
import md0.DateTimeInput;
import md0.DestinationInput;
import md0.GroundTransfersJourneyCriteriaInput;
import md0.GroundTransfersLocationInput;
import md0.GroundTransfersNaturalKeyInput;
import md0.GroundTransfersTravelerDetailsInput;
import md0.OptionalDateTimeRangeInput;
import md0.PrimaryGroundTransfersCriteriaInput;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductIdentifierInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import md0.RoomInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.TravelSearchCriteriaInput;
import md0.gf1;
import md0.mf1;
import md0.we1;
import mk.ProductShoppingCrossSellDetailsQuery;
import ob2.C57257g;
import org.jetbrains.annotations.NotNull;
import p357js.LodgingCarouselContainer;
import p556qy.LocationQuery;
import sy.LocationSectionFragment;
import sy.PlacesSectionFragment;
import sy.RatePlan;
import sy.ShoppingProductContentFragment;
import sy.ShoppingProductContentGraphicsItemFragment;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import w12.EnumC78671a;
import xv3.C84061e2;
import xv3.C84063f;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: GTProductViewModel.kt */
@Metadata(m122959d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010!\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c2\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001cH\u0002¢\u0006\u0004\b!\u0010\"J+\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160$2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u001cH\u0002¢\u0006\u0004\b/\u00100J1\u00102\u001a\u0002012\b\u0010\u001b\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c2\u0006\u0010*\u001a\u00020\u0010H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b4\u00105J=\u00106\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00102\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c2\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001c2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b6\u00107J\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0012¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0012¢\u0006\u0004\b?\u0010>J\u0015\u0010A\u001a\u00020\u00122\u0006\u0010@\u001a\u000208¢\u0006\u0004\bA\u0010BJ\u001d\u0010D\u001a\u00020\u00122\u0006\u0010C\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u00122\u0006\u0010C\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\bF\u0010EJ\r\u0010G\u001a\u00020\u0012¢\u0006\u0004\bG\u0010>R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u001e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010YR(\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00100[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001c\u0010g\u001a\b\u0012\u0004\u0012\u00020d0c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR \u0010m\u001a\b\u0012\u0004\u0012\u00020d0h8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR0\u0010v\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0006\u0012\u0004\u0018\u00010o0n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001c\u0010x\u001a\b\u0012\u0004\u0012\u0002080c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010fR(\u0010}\u001a\b\u0012\u0004\u0012\u0002080h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010j\u001a\u0004\bz\u0010l\"\u0004\b{\u0010|¨\u0006~"}, m122960d2 = {"Lzf2/r;", "Landroidx/lifecycle/d1;", "Luz2/n;", "sharedUIRepo", "La03/n;", "Lqy/e$b;", "productLocationViewModel", "Ltz2/o;", "evaluator", "Ltz2/v;", "tracking", "<init>", "(Luz2/n;La03/n;Ltz2/o;Ltz2/v;)V", "Lmd0/u40;", "context", "", "", "airportList", "", "G3", "(Lmd0/u40;Ljava/util/List;)V", PlaceTypes.AIRPORT, "Luz2/d;", "Lmk/b$b;", "state", "Q3", "(Ljava/lang/String;Luz2/d;)V", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lmd0/jx2;", "productIdentifier", "J3", "(Ljava/lang/String;Lma/w0;Lma/w0;)V", "airportName", "Law3/i;", "x3", "(Lmd0/u40;Ljava/lang/String;)Law3/i;", "Lqy/e;", "z3", "(Lmd0/jx2;Lmd0/u40;)Lqy/e;", "selectedAirport", "Lmk/b;", "v3", "(Lmd0/u40;Ljava/lang/String;)Lmk/b;", "Lmd0/ge3;", "w3", "()Lma/w0;", "Lmd0/hw2;", "u3", "(Ljava/lang/String;Lma/w0;Ljava/lang/String;)Lmd0/hw2;", "H3", "(Lmd0/u40;)V", "F3", "(Ljava/lang/String;Lma/w0;Lma/w0;Lmd0/u40;)V", "", "M3", "()Z", "K3", "(Ljava/lang/String;)V", "P3", "()V", "O3", "hasProductsState", "N3", "(Z)V", "offerToken", "s3", "(Ljava/lang/String;Lmd0/u40;)V", "I3", "t3", "d", "Luz2/n;", "D3", "()Luz2/n;", "e", "La03/n;", "A3", "()La03/n;", PhoneLaunchActivity.TAG, "Ltz2/o;", "g", "Ltz2/v;", "getTracking", "()Ltz2/v;", "h", "Ljava/lang/String;", "i", "Lma/w0;", "j", "", "k", "Ljava/util/List;", "B3", "()Ljava/util/List;", "setSelectedGTProducts", "(Ljava/util/List;)V", "selectedGTProducts", "Law3/e0;", "Lzf2/q;", "l", "Law3/e0;", "_uiState", "Law3/s0;", "m", "Law3/s0;", "E3", "()Law3/s0;", "uiState", "Lkotlin/Pair;", "Lsy/qt;", "n", "Lkotlin/Pair;", "C3", "()Lkotlin/Pair;", "L3", "(Lkotlin/Pair;)V", PackageUnrealDealsConstantsKt.CARD_LINK_RATE_PLAN_ID, "o", "_hasGTProducts", "p", "y3", "setHasGTProducts", "(Law3/s0;)V", "hasGTProducts", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zf2.r */
/* loaded from: classes19.dex */
public final class C87203r extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<LocationQuery.Data> productLocationViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o evaluator;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: h, reason: from kotlin metadata */
    public String propertyId;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public AbstractC46506w0<ProductIdentifierInput> productIdentifier;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public List<String> selectedGTProducts;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<GTInterceptUiState> _uiState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<GTInterceptUiState> uiState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public Pair<Boolean, RatePlan> selectedRatePlan;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<Boolean> _hasGTProducts;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<Boolean> hasGTProducts;

    /* compiled from: GTProductViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lmk/b$b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTProductViewModel$getGTProductsForAirport$1", m123675f = "GTProductViewModel.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, 213, 216}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zf2.r$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends ProductShoppingCrossSellDetailsQuery.Data>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f360977d;

        /* renamed from: e */
        public /* synthetic */ Object f360978e;

        /* renamed from: g */
        public final /* synthetic */ ProductShoppingCrossSellDetailsQuery f360980g;

        /* compiled from: GTProductViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zf2.r$a$a, reason: collision with other inner class name */
        public static final class C90371a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data>> f360981d;

            /* JADX WARN: Multi-variable type inference failed */
            public C90371a(InterfaceC5606j<? super AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data>> interfaceC5606j) {
                this.f360981d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f360981d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: zf2.r$a$b */
        public static final class b implements InterfaceC5604i<AbstractC76863d<? extends ProductShoppingCrossSellDetailsQuery.Data>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f360982d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: zf2.r$a$b$a, reason: collision with other inner class name */
            public static final class C90372a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f360983d;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTProductViewModel$getGTProductsForAirport$1$invokeSuspend$$inlined$filter$1$2", m123675f = "GTProductViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: zf2.r$a$b$a$a, reason: collision with other inner class name */
                public static final class C90373a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f360984d;

                    /* renamed from: e */
                    public int f360985e;

                    public C90373a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f360984d = obj;
                        this.f360985e |= Integer.MIN_VALUE;
                        return C90372a.this.emit(null, this);
                    }
                }

                public C90372a(InterfaceC5606j interfaceC5606j) {
                    this.f360983d = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof zf2.C87203r.a.b.C90372a.C90373a
                        if (r0 == 0) goto L13
                        r0 = r6
                        zf2.r$a$b$a$a r0 = (zf2.C87203r.a.b.C90372a.C90373a) r0
                        int r1 = r0.f360985e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f360985e = r1
                        goto L18
                    L13:
                        zf2.r$a$b$a$a r0 = new zf2.r$a$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f360984d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f360985e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L46
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f360983d
                        r6 = r5
                        uz2.d r6 = (uz2.AbstractC76863d) r6
                        boolean r6 = r6 instanceof uz2.AbstractC76863d.Loading
                        if (r6 != 0) goto L46
                        r0.f360985e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L46
                        return r1
                    L46:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: zf2.C87203r.a.b.C90372a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(InterfaceC5604i interfaceC5604i) {
                this.f360982d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends ProductShoppingCrossSellDetailsQuery.Data>> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f360982d.collect(new C90372a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ProductShoppingCrossSellDetailsQuery productShoppingCrossSellDetailsQuery, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f360980g = productShoppingCrossSellDetailsQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C87203r.this.new a(this.f360980g, continuation);
            aVar.f360978e = obj;
            return aVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x007f, code lost:
        
            if (r0.collect(r1, r15) != r10) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r16) {
            /*
                r15 = this;
                java.lang.Object r10 = du3.C23268a.m68194g()
                int r0 = r15.f360977d
                r11 = 3
                r1 = 2
                r12 = 1
                r13 = 0
                if (r0 == 0) goto L33
                if (r0 == r12) goto L2a
                if (r0 == r1) goto L1f
                if (r0 != r11) goto L17
                kotlin.ResultKt.m122984b(r16)
                goto L82
            L17:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1f:
                java.lang.Object r0 = r15.f360978e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r16)
                r14 = r0
                r0 = r16
                goto L67
            L2a:
                java.lang.Object r0 = r15.f360978e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r16)
            L31:
                r14 = r0
                goto L4a
            L33:
                kotlin.ResultKt.m122984b(r16)
                java.lang.Object r0 = r15.f360978e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                uz2.d$b r2 = new uz2.d$b
                r2.<init>(r13, r13, r1, r13)
                r15.f360978e = r0
                r15.f360977d = r12
                java.lang.Object r2 = r0.emit(r2, r15)
                if (r2 != r10) goto L31
                goto L81
            L4a:
                zf2.r r0 = zf2.C87203r.this
                uz2.n r0 = r0.getSharedUIRepo()
                mk.b r2 = r15.f360980g
                r15.f360978e = r14
                r15.f360977d = r1
                r1 = r2
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 1
                r8 = 30
                r9 = 0
                r7 = r15
                java.lang.Object r0 = uz2.InterfaceC76873n.a.m240799a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto L67
                goto L81
            L67:
                aw3.i r0 = (aw3.InterfaceC5604i) r0
                zf2.r$a$b r1 = new zf2.r$a$b
                r1.<init>(r0)
                aw3.i r0 = aw3.C5608k.m25685e0(r1, r12)
                zf2.r$a$a r1 = new zf2.r$a$a
                r1.<init>(r14)
                r15.f360978e = r13
                r15.f360977d = r11
                java.lang.Object r0 = r0.collect(r1, r15)
                if (r0 != r10) goto L82
            L81:
                return r10
            L82:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: zf2.C87203r.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends ProductShoppingCrossSellDetailsQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: GTProductViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTProductViewModel$initGTProduct$1$1", m123675f = "GTProductViewModel.kt", m123676l = {88}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zf2.r$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f360987d;

        /* renamed from: e */
        public /* synthetic */ Object f360988e;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f360990g;

        /* compiled from: GTProductViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: zf2.r$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C87203r f360991d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f360992e;

            /* renamed from: f */
            public final /* synthetic */ ContextInput f360993f;

            public a(C87203r c87203r, InterfaceC84103o0 interfaceC84103o0, ContextInput contextInput) {
                this.f360991d = c87203r;
                this.f360992e = interfaceC84103o0;
                this.f360993f = contextInput;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<LocationQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object value;
                ArrayList arrayList;
                PlacesSectionFragment placesSectionFragment;
                PlacesSectionFragment.Items items;
                ShoppingProductContentFragment shoppingProductContentFragment;
                List<ShoppingProductContentFragment.Item> listM222297a;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    InterfaceC5597e0 interfaceC5597e0 = this.f360991d._uiState;
                    do {
                        value = interfaceC5597e0.getValue();
                    } while (!interfaceC5597e0.compareAndSet(value, new GTInterceptUiState(null, null, 3, null)));
                    LocationSectionFragment.PlacesSection placesSection = ((LocationQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getLocation().getLocationSectionFragment().getPlacesSection();
                    if (placesSection == null || (placesSectionFragment = placesSection.getPlacesSectionFragment()) == null || (items = placesSectionFragment.getItems()) == null || (shoppingProductContentFragment = items.getShoppingProductContentFragment()) == null || (listM222297a = shoppingProductContentFragment.m222297a()) == null) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                        Iterator<T> it = listM222297a.iterator();
                        while (it.hasNext()) {
                            ShoppingProductContentGraphicsItemFragment shoppingProductContentGraphicsItemFragment = ((ShoppingProductContentFragment.Item) it.next()).getShoppingProductContentItemFragment().getShoppingProductContentGraphicsItemFragment();
                            String text = shoppingProductContentGraphicsItemFragment != null ? shoppingProductContentGraphicsItemFragment.getText() : null;
                            if (text != null) {
                                arrayList.add(text);
                            }
                        }
                    }
                    if (arrayList != null) {
                        this.f360991d.m273969G3(this.f360993f, arrayList);
                    }
                }
                C84061e2.m264502e(this.f360992e.getCoroutineContext(), null, 1, null);
                return Unit.f159932a;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: zf2.r$b$b, reason: collision with other inner class name */
        public static final class C90374b implements InterfaceC5604i<AbstractC76863d<? extends LocationQuery.Data>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f360994d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: zf2.r$b$b$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f360995d;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTProductViewModel$initGTProduct$1$1$invokeSuspend$$inlined$filter$1$2", m123675f = "GTProductViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: zf2.r$b$b$a$a, reason: collision with other inner class name */
                public static final class C90375a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f360996d;

                    /* renamed from: e */
                    public int f360997e;

                    public C90375a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f360996d = obj;
                        this.f360997e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j) {
                    this.f360995d = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof zf2.C87203r.b.C90374b.a.C90375a
                        if (r0 == 0) goto L13
                        r0 = r6
                        zf2.r$b$b$a$a r0 = (zf2.C87203r.b.C90374b.a.C90375a) r0
                        int r1 = r0.f360997e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f360997e = r1
                        goto L18
                    L13:
                        zf2.r$b$b$a$a r0 = new zf2.r$b$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f360996d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f360997e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L46
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f360995d
                        r6 = r5
                        uz2.d r6 = (uz2.AbstractC76863d) r6
                        boolean r6 = r6 instanceof uz2.AbstractC76863d.Loading
                        if (r6 != 0) goto L46
                        r0.f360997e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L46
                        return r1
                    L46:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: zf2.C87203r.b.C90374b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C90374b(InterfaceC5604i interfaceC5604i) {
                this.f360994d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends LocationQuery.Data>> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f360994d.collect(new a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ContextInput contextInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f360990g = contextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C87203r.this.new b(this.f360990g, continuation);
            bVar.f360988e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f360987d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f360988e;
                C90374b c90374b = new C90374b(C87203r.this.m273963A3().getState());
                a aVar = new a(C87203r.this, interfaceC84103o0, this.f360990g);
                this.f360987d = 1;
                if (c90374b.collect(aVar, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GTProductViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTProductViewModel$populateAirportState$1", m123675f = "GTProductViewModel.kt", m123676l = {128}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zf2.r$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f360999d;

        /* renamed from: e */
        public /* synthetic */ Object f361000e;

        /* renamed from: f */
        public final /* synthetic */ List<String> f361001f;

        /* renamed from: g */
        public final /* synthetic */ C87203r f361002g;

        /* renamed from: h */
        public final /* synthetic */ ContextInput f361003h;

        /* compiled from: GTProductViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lxv3/o0;", "Lkotlin/Pair;", "", "Luz2/d;", "Lmk/b$b;", "<anonymous>", "(Lxv3/o0;)Lkotlin/Pair;"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTProductViewModel$populateAirportState$1$jobs$1$1", m123675f = "GTProductViewModel.kt", m123676l = {123}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: zf2.r$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Pair<? extends String, ? extends AbstractC76863d<? extends ProductShoppingCrossSellDetailsQuery.Data>>>, Object> {

            /* renamed from: d */
            public int f361004d;

            /* renamed from: e */
            public final /* synthetic */ C87203r f361005e;

            /* renamed from: f */
            public final /* synthetic */ ContextInput f361006f;

            /* renamed from: g */
            public final /* synthetic */ String f361007g;

            /* compiled from: SafeCollector.common.kt */
            @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: zf2.r$c$a$a, reason: collision with other inner class name */
            public static final class C90376a implements InterfaceC5604i<AbstractC76863d<? extends ProductShoppingCrossSellDetailsQuery.Data>> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5604i f361008d;

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: zf2.r$c$a$a$a, reason: collision with other inner class name */
                public static final class C90377a<T> implements InterfaceC5606j {

                    /* renamed from: d */
                    public final /* synthetic */ InterfaceC5606j f361009d;

                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTProductViewModel$populateAirportState$1$jobs$1$1$invokeSuspend$$inlined$filter$1$2", m123675f = "GTProductViewModel.kt", m123676l = {50}, m123677m = "emit")
                    /* renamed from: zf2.r$c$a$a$a$a, reason: collision with other inner class name */
                    public static final class C90378a extends ContinuationImpl {

                        /* renamed from: d */
                        public /* synthetic */ Object f361010d;

                        /* renamed from: e */
                        public int f361011e;

                        public C90378a(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.f361010d = obj;
                            this.f361011e |= Integer.MIN_VALUE;
                            return C90377a.this.emit(null, this);
                        }
                    }

                    public C90377a(InterfaceC5606j interfaceC5606j) {
                        this.f361009d = interfaceC5606j;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // aw3.InterfaceC5606j
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof zf2.C87203r.c.a.C90376a.C90377a.C90378a
                            if (r0 == 0) goto L13
                            r0 = r6
                            zf2.r$c$a$a$a$a r0 = (zf2.C87203r.c.a.C90376a.C90377a.C90378a) r0
                            int r1 = r0.f361011e
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.f361011e = r1
                            goto L18
                        L13:
                            zf2.r$c$a$a$a$a r0 = new zf2.r$c$a$a$a$a
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.f361010d
                            java.lang.Object r1 = du3.C23268a.m68194g()
                            int r2 = r0.f361011e
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.m122984b(r6)
                            goto L46
                        L29:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L31:
                            kotlin.ResultKt.m122984b(r6)
                            aw3.j r4 = r4.f361009d
                            r6 = r5
                            uz2.d r6 = (uz2.AbstractC76863d) r6
                            boolean r6 = r6 instanceof uz2.AbstractC76863d.Loading
                            if (r6 != 0) goto L46
                            r0.f361011e = r3
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L46
                            return r1
                        L46:
                            kotlin.Unit r4 = kotlin.Unit.f159932a
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: zf2.C87203r.c.a.C90376a.C90377a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                public C90376a(InterfaceC5604i interfaceC5604i) {
                    this.f361008d = interfaceC5604i;
                }

                @Override // aw3.InterfaceC5604i
                public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends ProductShoppingCrossSellDetailsQuery.Data>> interfaceC5606j, Continuation continuation) {
                    Object objCollect = this.f361008d.collect(new C90377a(interfaceC5606j), continuation);
                    return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C87203r c87203r, ContextInput contextInput, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f361005e = c87203r;
                this.f361006f = contextInput;
                this.f361007g = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f361005e, this.f361006f, this.f361007g, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Pair<? extends String, ? extends AbstractC76863d<? extends ProductShoppingCrossSellDetailsQuery.Data>>> continuation) {
                return invoke2(interfaceC84103o0, (Continuation<? super Pair<String, ? extends AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data>>>) continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f361004d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C90376a c90376a = new C90376a(this.f361005e.m273985x3(this.f361006f, this.f361007g));
                    this.f361004d = 1;
                    obj = C5608k.m25653D(c90376a, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return TuplesKt.m122991a(this.f361007g, (AbstractC76863d) obj);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Pair<String, ? extends AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data>>> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<String> list, C87203r c87203r, ContextInput contextInput, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f361001f = list;
            this.f361002g = c87203r;
            this.f361003h = contextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f361001f, this.f361002g, this.f361003h, continuation);
            cVar.f361000e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC84103o0 interfaceC84103o0;
            ProductShoppingCrossSellDetailsQuery.ProductShoppingCrossSellDetails productShoppingCrossSellDetails;
            LodgingCarouselContainer lodgingCarouselContainer;
            List<LodgingCarouselContainer.Item> listM113674d;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f360999d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o02 = (InterfaceC84103o0) this.f361000e;
                List<String> list = this.f361001f;
                C87203r c87203r = this.f361002g;
                ContextInput contextInput = this.f361003h;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(C84086k.m264623b(interfaceC84103o02, null, null, new a(c87203r, contextInput, (String) it.next(), null), 3, null));
                }
                this.f361000e = interfaceC84103o02;
                this.f360999d = 1;
                obj = C84063f.m264515a(arrayList, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
                interfaceC84103o0 = interfaceC84103o02;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC84103o0 = (InterfaceC84103o0) this.f361000e;
                ResultKt.m122984b(obj);
            }
            ArrayList<Pair> arrayList2 = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                ProductShoppingCrossSellDetailsQuery.Data data = (ProductShoppingCrossSellDetailsQuery.Data) ((AbstractC76863d) ((Pair) obj2).m122971f()).mo240752a();
                if (data != null && (productShoppingCrossSellDetails = data.getProductShoppingCrossSellDetails()) != null && (lodgingCarouselContainer = productShoppingCrossSellDetails.getLodgingCarouselContainer()) != null && (listM113674d = lodgingCarouselContainer.m113674d()) != null && (!listM113674d.isEmpty())) {
                    arrayList2.add(obj2);
                }
            }
            C87203r c87203r2 = this.f361002g;
            for (Pair pair : arrayList2) {
                c87203r2.m273979Q3((String) pair.m122967a(), (AbstractC76863d) pair.m122968b());
            }
            C84061e2.m264502e(interfaceC84103o0.getCoroutineContext(), null, 1, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GTProductViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTProductViewModel$refreshSelectedAirportQuery$1$1", m123675f = "GTProductViewModel.kt", m123676l = {397}, m123677m = "invokeSuspend")
    /* renamed from: zf2.r$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361013d;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f361015f;

        /* renamed from: g */
        public final /* synthetic */ AirportInformation f361016g;

        /* compiled from: GTProductViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: zf2.r$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C87203r f361017d;

            /* renamed from: e */
            public final /* synthetic */ AirportInformation f361018e;

            public a(C87203r c87203r, AirportInformation airportInformation) {
                this.f361017d = c87203r;
                this.f361018e = airportInformation;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object value;
                InterfaceC5597e0 interfaceC5597e0 = this.f361017d._uiState;
                AirportInformation airportInformation = this.f361018e;
                do {
                    value = interfaceC5597e0.getValue();
                } while (!interfaceC5597e0.compareAndSet(value, GTInterceptUiState.m273955b((GTInterceptUiState) value, null, AirportInformation.m273913b(airportInformation, null, abstractC76863d, 1, null), 1, null)));
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ContextInput contextInput, AirportInformation airportInformation, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f361015f = contextInput;
            this.f361016g = airportInformation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C87203r.this.new d(this.f361015f, this.f361016g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f361013d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM273985x3 = C87203r.this.m273985x3(this.f361015f, this.f361016g.getLabel());
                a aVar = new a(C87203r.this, this.f361016g);
                this.f361013d = 1;
                if (interfaceC5604iM273985x3.collect(aVar, this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C87203r(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC0087n<LocationQuery.Data> productLocationViewModel, @NotNull AbstractC74583o evaluator, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(productLocationViewModel, "productLocationViewModel");
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.sharedUIRepo = sharedUIRepo;
        this.productLocationViewModel = productLocationViewModel;
        this.evaluator = evaluator;
        this.tracking = tracking;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        this.searchCriteria = companion.m146517a();
        this.productIdentifier = companion.m146517a();
        this.selectedGTProducts = new ArrayList();
        InterfaceC5597e0<GTInterceptUiState> interfaceC5597e0M25784a = C5629u0.m25784a(new GTInterceptUiState(null, null, 3, null));
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
        Boolean bool = Boolean.FALSE;
        this.selectedRatePlan = new Pair<>(bool, null);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(bool);
        this._hasGTProducts = interfaceC5597e0M25784a2;
        this.hasGTProducts = C5608k.m25678b(interfaceC5597e0M25784a2);
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC0087n<LocationQuery.Data> m273963A3() {
        return this.productLocationViewModel;
    }

    @NotNull
    /* renamed from: B3 */
    public final List<String> m273964B3() {
        return this.selectedGTProducts;
    }

    @NotNull
    /* renamed from: C3 */
    public final Pair<Boolean, RatePlan> m273965C3() {
        return this.selectedRatePlan;
    }

    @NotNull
    /* renamed from: D3, reason: from getter */
    public final InterfaceC76873n getSharedUIRepo() {
        return this.sharedUIRepo;
    }

    @NotNull
    /* renamed from: E3 */
    public final InterfaceC5625s0<GTInterceptUiState> m273967E3() {
        return this.uiState;
    }

    /* renamed from: F3 */
    public final void m273968F3(@NotNull String propertyId, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull AbstractC46506w0<ProductIdentifierInput> productIdentifier, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        Intrinsics.checkNotNullParameter(context, "context");
        m273972J3(propertyId, searchCriteria, productIdentifier);
        ProductIdentifierInput productIdentifierInputM146515a = productIdentifier.m146515a();
        if (productIdentifierInputM146515a != null) {
            InterfaceC0087n.a.m243a(this.productLocationViewModel, m273987z3(productIdentifierInputM146515a, context), null, null, false, 14, null);
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(context, null), 3, null);
        }
    }

    /* renamed from: G3 */
    public final void m273969G3(ContextInput context, List<String> airportList) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(airportList, this, context, null), 3, null);
    }

    /* renamed from: H3 */
    public final void m273970H3(ContextInput context) {
        AirportInformation selectedAirport = this._uiState.getValue().getSelectedAirport();
        if (selectedAirport != null) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(context, selectedAirport, null), 3, null);
        }
    }

    /* renamed from: I3 */
    public final void m273971I3(@NotNull String offerToken, @NotNull ContextInput context) {
        Boolean value;
        Intrinsics.checkNotNullParameter(offerToken, "offerToken");
        Intrinsics.checkNotNullParameter(context, "context");
        this.selectedGTProducts.remove(offerToken);
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this._hasGTProducts;
        do {
            value = interfaceC5597e0.getValue();
            value.getClass();
        } while (!interfaceC5597e0.compareAndSet(value, Boolean.valueOf(!this.selectedGTProducts.isEmpty())));
        m273970H3(context);
    }

    /* renamed from: J3 */
    public final void m273972J3(String propertyId, AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, AbstractC46506w0<ProductIdentifierInput> productIdentifier) {
        this.propertyId = propertyId;
        this.searchCriteria = searchCriteria;
        this.productIdentifier = productIdentifier;
    }

    /* renamed from: K3 */
    public final void m273973K3(@NotNull String airport) {
        Object next;
        GTInterceptUiState value;
        Boolean value2;
        Intrinsics.checkNotNullParameter(airport, "airport");
        InterfaceC74590v.a.m234668b(this.tracking, C57257g.f227246a.m178517d(), null, 2, null);
        AirportInformation selectedAirport = this._uiState.getValue().getSelectedAirport();
        if (Intrinsics.m123810e(selectedAirport != null ? selectedAirport.getLabel() : null, airport)) {
            return;
        }
        Iterator<T> it = this._uiState.getValue().m273957c().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((AirportInformation) next).getLabel(), airport)) {
                    break;
                }
            }
        }
        AirportInformation airportInformation = (AirportInformation) next;
        InterfaceC5597e0<GTInterceptUiState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, GTInterceptUiState.m273955b(value, null, airportInformation, 1, null)));
        InterfaceC5597e0<Boolean> interfaceC5597e02 = this._hasGTProducts;
        do {
            value2 = interfaceC5597e02.getValue();
            value2.getClass();
        } while (!interfaceC5597e02.compareAndSet(value2, Boolean.FALSE));
        this.selectedGTProducts.clear();
    }

    /* renamed from: L3 */
    public final void m273974L3(@NotNull Pair<Boolean, RatePlan> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.selectedRatePlan = pair;
    }

    /* renamed from: M3 */
    public final boolean m273975M3() {
        return !this._uiState.getValue().m273957c().isEmpty() && this.evaluator.resolveExperimentAndLog(EnumC78671a.f322540l3.getId()).isVariant1();
    }

    /* renamed from: N3 */
    public final void m273976N3(boolean hasProductsState) {
        if (hasProductsState) {
            InterfaceC74590v.a.m234668b(this.tracking, C57257g.f227246a.m178515b(), null, 2, null);
        } else {
            InterfaceC74590v.a.m234668b(this.tracking, C57257g.f227246a.m178518e(), null, 2, null);
        }
    }

    /* renamed from: O3 */
    public final void m273977O3() {
        InterfaceC74590v.a.m234668b(this.tracking, C57257g.f227246a.m178516c(), null, 2, null);
    }

    /* renamed from: P3 */
    public final void m273978P3() {
        InterfaceC74590v.a.m234668b(this.tracking, C57257g.f227246a.m178514a(), null, 2, null);
    }

    /* renamed from: Q3 */
    public final void m273979Q3(String airport, AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data> state) {
        GTInterceptUiState value;
        GTInterceptUiState gTInterceptUiState;
        GTInterceptUiState value2;
        AirportInformation airportInformation = new AirportInformation(airport, state);
        InterfaceC5597e0<GTInterceptUiState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
            gTInterceptUiState = value;
        } while (!interfaceC5597e0.compareAndSet(value, GTInterceptUiState.m273955b(gTInterceptUiState, C87205t.m273993c(gTInterceptUiState.m273957c(), airportInformation), null, 2, null)));
        if (this._uiState.getValue().getSelectedAirport() == null) {
            InterfaceC5597e0<GTInterceptUiState> interfaceC5597e02 = this._uiState;
            do {
                value2 = interfaceC5597e02.getValue();
            } while (!interfaceC5597e02.compareAndSet(value2, GTInterceptUiState.m273955b(value2, null, airportInformation, 1, null)));
        }
    }

    /* renamed from: s3 */
    public final void m273980s3(@NotNull String offerToken, @NotNull ContextInput context) {
        Boolean value;
        Intrinsics.checkNotNullParameter(offerToken, "offerToken");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.selectedGTProducts.contains(offerToken)) {
            return;
        }
        this.selectedGTProducts.add(offerToken);
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this._hasGTProducts;
        do {
            value = interfaceC5597e0.getValue();
            value.getClass();
        } while (!interfaceC5597e0.compareAndSet(value, Boolean.valueOf(!this.selectedGTProducts.isEmpty())));
        m273970H3(context);
    }

    /* renamed from: t3 */
    public final void m273981t3() {
        Boolean value;
        this.selectedGTProducts.clear();
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this._hasGTProducts;
        do {
            value = interfaceC5597e0.getValue();
            value.getClass();
        } while (!interfaceC5597e0.compareAndSet(value, Boolean.FALSE));
        InterfaceC5597e0<GTInterceptUiState> interfaceC5597e02 = this._uiState;
        while (!interfaceC5597e02.compareAndSet(interfaceC5597e02.getValue(), new GTInterceptUiState(null, null, 3, null))) {
        }
    }

    /* renamed from: u3 */
    public final PrimaryGroundTransfersCriteriaInput m273982u3(String propertyId, AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, String selectedAirport) {
        AbstractC46506w0<CoordinatesInput> abstractC46506w0M146517a;
        AbstractC46506w0<String> abstractC46506w0M146517a2;
        int i14;
        int i15;
        PrimaryPropertyCriteriaInput primary;
        List<RoomInput> listM153518f;
        PrimaryPropertyCriteriaInput primary2;
        DestinationInput destination;
        PrimaryPropertyCriteriaInput primary3;
        DestinationInput destination2;
        PrimaryPropertyCriteriaInput primary4;
        AbstractC46506w0<PropertyDateRangeInput> abstractC46506w0M153515c;
        PropertyDateRangeInput propertyDateRangeInputM146515a;
        PrimaryPropertyCriteriaInput primary5;
        AbstractC46506w0<PropertyDateRangeInput> abstractC46506w0M153515c2;
        PropertyDateRangeInput propertyDateRangeInputM146515a2;
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = searchCriteria.m146515a();
        DateTimeInput dateTimeInput = (propertySearchCriteriaInputM146515a == null || (primary5 = propertySearchCriteriaInputM146515a.getPrimary()) == null || (abstractC46506w0M153515c2 = primary5.m153515c()) == null || (propertyDateRangeInputM146515a2 = abstractC46506w0M153515c2.m146515a()) == null) ? null : new DateTimeInput(propertyDateRangeInputM146515a2.getCheckInDate().getDay(), 0, 0, propertyDateRangeInputM146515a2.getCheckInDate().getMonth(), 0, propertyDateRangeInputM146515a2.getCheckInDate().getYear());
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a2 = searchCriteria.m146515a();
        DateTimeInput dateTimeInput2 = (propertySearchCriteriaInputM146515a2 == null || (primary4 = propertySearchCriteriaInputM146515a2.getPrimary()) == null || (abstractC46506w0M153515c = primary4.m153515c()) == null || (propertyDateRangeInputM146515a = abstractC46506w0M153515c.m146515a()) == null) ? null : new DateTimeInput(propertyDateRangeInputM146515a.getCheckOutDate().getDay(), 0, 0, propertyDateRangeInputM146515a.getCheckOutDate().getMonth(), 0, propertyDateRangeInputM146515a.getCheckOutDate().getYear());
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        GroundTransfersLocationInput groundTransfersLocationInput = new GroundTransfersLocationInput(companion.m146519c(null), companion.m146519c(null), companion.m146519c(selectedAirport), we1.f205388h);
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a3 = searchCriteria.m146515a();
        if (propertySearchCriteriaInputM146515a3 == null || (primary3 = propertySearchCriteriaInputM146515a3.getPrimary()) == null || (destination2 = primary3.getDestination()) == null || (abstractC46506w0M146517a = destination2.m147215c()) == null) {
            abstractC46506w0M146517a = companion.m146517a();
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(propertyId);
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a4 = searchCriteria.m146515a();
        if (propertySearchCriteriaInputM146515a4 == null || (primary2 = propertySearchCriteriaInputM146515a4.getPrimary()) == null || (destination = primary2.getDestination()) == null || (abstractC46506w0M146517a2 = destination.m147221i()) == null) {
            abstractC46506w0M146517a2 = companion.m146517a();
        }
        GroundTransfersLocationInput groundTransfersLocationInput2 = new GroundTransfersLocationInput(abstractC46506w0M146517a, abstractC46506w0M146519c, abstractC46506w0M146517a2, we1.f205389i);
        ArrayList arrayList = new ArrayList();
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a5 = searchCriteria.m146515a();
        int i16 = 0;
        if (propertySearchCriteriaInputM146515a5 == null || (primary = propertySearchCriteriaInputM146515a5.getPrimary()) == null || (listM153518f = primary.m153518f()) == null) {
            i14 = 0;
            i15 = 0;
        } else {
            i15 = 0;
            int adults = 0;
            for (RoomInput roomInput : listM153518f) {
                adults += roomInput.getAdults();
                List<ChildInput> listM146515a = roomInput.m162682b().m146515a();
                if (listM146515a != null) {
                    Iterator<T> it = listM146515a.iterator();
                    while (it.hasNext()) {
                        if (((ChildInput) it.next()).getAge() < 1) {
                            i15++;
                        } else {
                            i16++;
                        }
                    }
                }
            }
            i14 = i16;
            i16 = adults;
        }
        arrayList.add(new GroundTransfersTravelerDetailsInput(i16, mf1.f195706g));
        arrayList.add(new GroundTransfersTravelerDetailsInput(i14, mf1.f195707h));
        arrayList.add(new GroundTransfersTravelerDetailsInput(i15, mf1.f195708i));
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        OptionalDateTimeRangeInput optionalDateTimeRangeInput = new OptionalDateTimeRangeInput(companion2.m146519c(dateTimeInput2), companion2.m146519c(dateTimeInput));
        gf1 gf1Var = gf1.f191665g;
        AbstractC46506w0 abstractC46506w0M146517a3 = dateTimeInput == null ? companion2.m146517a() : companion2.m146519c(C41062e.m123518e(new GroundTransfersJourneyCriteriaInput(dateTimeInput, groundTransfersLocationInput2, groundTransfersLocationInput)));
        List listM123527n = C41063f.m123527n();
        List<String> list = this.selectedGTProducts;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList2.add(new GroundTransfersNaturalKeyInput((String) it4.next()));
        }
        return new PrimaryGroundTransfersCriteriaInput(optionalDateTimeRangeInput, gf1Var, abstractC46506w0M146517a3, listM123527n, null, null, companion2.m146519c(arrayList2), null, arrayList, 176, null);
    }

    /* renamed from: v3 */
    public final ProductShoppingCrossSellDetailsQuery m273983v3(ContextInput context, String selectedAirport) {
        return new ProductShoppingCrossSellDetailsQuery(context, new ProductShoppingCriteriaInput(new PrimaryProductShoppingCriteriaInput(null, null, null, AbstractC46506w0.INSTANCE.m146519c(m273982u3(this.propertyId, this.searchCriteria, selectedAirport)), null, 23, null), m273984w3()));
    }

    /* renamed from: w3 */
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> m273984w3() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return companion.m146518b(new ShoppingSearchCriteriaInput(null, null, null, null, companion.m146518b(C41062e.m123518e(new SelectedValueInput("pageId", "App.Hotels.Infosite.Information"))), 15, null));
    }

    /* renamed from: x3 */
    public final InterfaceC5604i<AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data>> m273985x3(ContextInput context, String airportName) {
        return C5608k.m25686f(C5608k.m25659J(new a(m273983v3(context, airportName), null)));
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC5625s0<Boolean> m273986y3() {
        return this.hasGTProducts;
    }

    /* renamed from: z3 */
    public final LocationQuery m273987z3(ProductIdentifierInput productIdentifier, ContextInput context) {
        AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0M153959f;
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM150476b;
        AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0M153959f2;
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a2;
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M161537d;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a;
        AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0M153959f3;
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a3;
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M161537d2;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a2;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        TravelSearchCriteriaInput travelSearchCriteriaInputM146515a = productIdentifier.m152396g().m146515a();
        Object objM153954b = null;
        if (travelSearchCriteriaInputM146515a != null) {
            TravelSearchCriteriaInput travelSearchCriteriaInputM146515a2 = productIdentifier.m152396g().m146515a();
            if (travelSearchCriteriaInputM146515a2 != null && (abstractC46506w0M153959f = travelSearchCriteriaInputM146515a2.m153959f()) != null && (propertySearchCriteriaInputM146515a = abstractC46506w0M153959f.m146515a()) != null) {
                TravelSearchCriteriaInput travelSearchCriteriaInputM146515a3 = productIdentifier.m152396g().m146515a();
                if (travelSearchCriteriaInputM146515a3 == null || (abstractC46506w0M153959f2 = travelSearchCriteriaInputM146515a3.m153959f()) == null || (propertySearchCriteriaInputM146515a2 = abstractC46506w0M153959f2.m146515a()) == null || (abstractC46506w0M161537d = propertySearchCriteriaInputM146515a2.m161537d()) == null || (shoppingSearchCriteriaInputM146515a = abstractC46506w0M161537d.m146515a()) == null) {
                    shoppingSearchCriteriaInputM150476b = null;
                } else {
                    TravelSearchCriteriaInput travelSearchCriteriaInputM146515a4 = productIdentifier.m152396g().m146515a();
                    shoppingSearchCriteriaInputM150476b = ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInputM146515a, null, null, null, null, companion.m146519c((travelSearchCriteriaInputM146515a4 == null || (abstractC46506w0M153959f3 = travelSearchCriteriaInputM146515a4.m153959f()) == null || (propertySearchCriteriaInputM146515a3 = abstractC46506w0M153959f3.m146515a()) == null || (abstractC46506w0M161537d2 = propertySearchCriteriaInputM146515a3.m161537d()) == null || (shoppingSearchCriteriaInputM146515a2 = abstractC46506w0M161537d2.m146515a()) == null || (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a2.m150482g()) == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null) ? null : CollectionsKt.m123320W0(listM146515a, new SelectedValueInput("requestFrom", "gtmodule"))), 15, null);
                }
                objM153954b = PropertySearchCriteriaInput.m161534b(propertySearchCriteriaInputM146515a, null, companion.m146519c(shoppingSearchCriteriaInputM150476b), 1, null);
            }
            objM153954b = TravelSearchCriteriaInput.m153954b(travelSearchCriteriaInputM146515a, null, null, null, companion.m146519c(objM153954b), 7, null);
        }
        return new LocationQuery(context, ProductIdentifierInput.m152390b(productIdentifier, null, null, null, null, companion.m146519c(objM153954b), null, 47, null));
    }
}

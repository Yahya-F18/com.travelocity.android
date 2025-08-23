package oe2;

import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import cd2.AbstractC7918j1;
import cd2.C7963u;
import cd2.LodgingCardData;
import cd2.SponsoredAnalytics;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import du3.C23268a;
import hq2.C32728g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeUISPrimeAnalytics;
import ke.Image;
import kotlin.C90423g0;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ls.ProductGalleryQuery;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DestinationInput;
import md0.NumberValueInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md0.RoomInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.TravelSearchCriteriaInput;
import md0.UserSelectedFiltersInput;
import md0.xh1;
import ne2.C54989a;
import ns2.TravelAdVideo;
import ns2.TravelAdsVideoContainer;
import oe2.C57401h;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingProductContent;
import p453ns.ProductCategorizedImages;
import p453ns.ProductImage;
import p453ns.ProductImageGallery;
import p681vt.ProductHighlight;
import p685vy.SponsoredListingsClickBeaconMutation;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66892f0;
import rz2.C66903q;
import s30.ClientSideImpressionAnalytics;
import s30.TripsToast;
import s72.C68042r;
import td2.LodgingPropertiesInputState;
import tt.ProductHighlightsQuery;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import w12.EnumC78671a;
import xv3.C84061e2;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: QuickPreviewViewModel.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 j2\u00020\u0001:\u0001kBK\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\"\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010\"\u001a\u00020\u0019H\u0002¢\u0006\u0004\b(\u0010)J1\u0010-\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0&2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0014¢\u0006\u0004\b2\u00103J)\u00106\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0014¢\u0006\u0004\b8\u00103J\r\u00109\u001a\u00020\u0014¢\u0006\u0004\b9\u00103J\u0015\u0010<\u001a\u00020\u00142\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\u0015\u0010@\u001a\u00020\u00142\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010C\u001a\u0004\bO\u0010E\"\u0004\bP\u0010GR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020X0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020X0_8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020>8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010h¨\u0006l"}, m122960d2 = {"Loe2/h;", "Landroidx/lifecycle/d1;", "La03/n;", "Lls/a$b;", "productGalleryViewModel", "La03/e;", "Lvy/c$b;", "sponsoredContentMutationVM", "Ltt/a$b;", "productHighlightsVM", "Ltz2/v;", "tracking", "", "pageName", "Ltz2/o;", "experimentProvider", "<init>", "(La03/n;La03/e;La03/n;Ltz2/v;Ljava/lang/String;Ltz2/o;)V", "Ltd2/b;", "inputState", "", "K3", "(Ltd2/b;)V", "Lmd0/u40;", "context", "Lcd2/k;", "lodgingCardData", "M3", "(Lmd0/u40;Lcd2/k;)V", "Lmd0/y63;", PlaceTypes.ROOM, "Lmd0/jx2;", "y3", "(Lcd2/k;Lmd0/y63;)Lmd0/jx2;", "card", "Loe2/b;", "B3", "(Lcd2/k;)Loe2/b;", "", "Loe2/a;", "A3", "(Lcd2/k;)Ljava/util/List;", "Lns/m$d;", "images", "previousImages", "z3", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "productIdentifierInput", "v3", "(Lmd0/jx2;Lmd0/u40;)V", "u3", "()V", "", "searchResultsIndex", "I3", "(Lcd2/k;Lmd0/u40;Ljava/lang/Integer;)V", "E3", "H3", "Lcd2/j1$l0;", ReqResponseLog.KEY_RESPONSE, "G3", "(Lcd2/j1$l0;)V", "", "isLoading", "F3", "(Z)V", "d", "La03/n;", "w3", "()La03/n;", "L3", "(La03/n;)V", "e", "La03/e;", "getSponsoredContentMutationVM", "()La03/e;", "setSponsoredContentMutationVM", "(La03/e;)V", PhoneLaunchActivity.TAG, "x3", "setProductHighlightsVM", "g", "Ltz2/v;", "h", "Ljava/lang/String;", "i", "Ltz2/o;", "Law3/e0;", "Loe2/c;", "j", "Law3/e0;", "_uiState", "k", "Ltd2/b;", "_inputState", "Law3/s0;", "l", "Law3/s0;", "getUiState", "()Law3/s0;", "uiState", "m", "Lkotlin/Lazy;", "C3", "()Z", "isQuickPreviewUgcExperienceActive", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oe2.h */
/* loaded from: classes19.dex */
public final class C57401h extends AbstractC4086d1 {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: o */
    public static final int f228073o = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC0087n<ProductGalleryQuery.Data> productGalleryViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC0078e<SponsoredListingsClickBeaconMutation.Data> sponsoredContentMutationVM;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public InterfaceC0087n<ProductHighlightsQuery.Data> productHighlightsVM;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String pageName;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<QuickPreviewUiState> _uiState;

    /* renamed from: k, reason: from kotlin metadata */
    public LodgingPropertiesInputState _inputState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<QuickPreviewUiState> uiState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy isQuickPreviewUgcExperienceActive;

    /* compiled from: QuickPreviewViewModel.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ji\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Loe2/h$a;", "", "<init>", "()V", "La03/n;", "Lls/a$b;", "productGalleryViewModel", "La03/e;", "Lvy/c$b;", "trackSponsoredListingBeaconClickMutation", "Ltt/a$b;", "productHighlightsVM", "Ltd2/b;", "inputState", "Ltz2/v;", "tracking", "", "pageName", "Ltz2/o;", "experimentProvider", "Loe2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(La03/n;La03/e;La03/n;Ltd2/b;Ltz2/v;Ljava/lang/String;Ltz2/o;Landroidx/compose/runtime/a;II)Loe2/h;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oe2.h$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: QuickPreviewViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.data.QuickPreviewViewModel$Companion$quickPreviewViewModel$3$1", m123675f = "QuickPreviewViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: oe2.h$a$a, reason: collision with other inner class name */
        public static final class C90028a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f228084d;

            /* renamed from: e */
            public final /* synthetic */ LodgingPropertiesInputState f228085e;

            /* renamed from: f */
            public final /* synthetic */ C57401h f228086f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90028a(LodgingPropertiesInputState lodgingPropertiesInputState, C57401h c57401h, Continuation<? super C90028a> continuation) {
                super(2, continuation);
                this.f228085e = lodgingPropertiesInputState;
                this.f228086f = c57401h;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90028a(this.f228085e, this.f228086f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f228084d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                LodgingPropertiesInputState lodgingPropertiesInputState = this.f228085e;
                if (lodgingPropertiesInputState != null) {
                    this.f228086f.m179263K3(lodgingPropertiesInputState);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90028a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: QuickPreviewViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"oe2/h$a$b", "Landroidx/lifecycle/g1$c;", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: oe2.h$a$b */
        public static final class b implements C4095g1.c {

            /* renamed from: b */
            public final /* synthetic */ InterfaceC0087n<ProductGalleryQuery.Data> f228087b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC0078e<SponsoredListingsClickBeaconMutation.Data> f228088c;

            /* renamed from: d */
            public final /* synthetic */ InterfaceC0087n<ProductHighlightsQuery.Data> f228089d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f228090e;

            /* renamed from: f */
            public final /* synthetic */ String f228091f;

            /* renamed from: g */
            public final /* synthetic */ AbstractC74583o f228092g;

            public b(InterfaceC0087n<ProductGalleryQuery.Data> interfaceC0087n, InterfaceC0078e<SponsoredListingsClickBeaconMutation.Data> interfaceC0078e, InterfaceC0087n<ProductHighlightsQuery.Data> interfaceC0087n2, InterfaceC74590v interfaceC74590v, String str, AbstractC74583o abstractC74583o) {
                this.f228087b = interfaceC0087n;
                this.f228088c = interfaceC0078e;
                this.f228089d = interfaceC0087n2;
                this.f228090e = interfaceC74590v;
                this.f228091f = str;
                this.f228092g = abstractC74583o;
            }

            @Override // androidx.view.C4095g1.c
            public <T extends AbstractC4086d1> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new C57401h(this.f228087b, this.f228088c, this.f228089d, this.f228090e, this.f228091f, this.f228092g, null);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static final String m179274d() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        /* renamed from: e */
        public static final String m179275e() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @NotNull
        /* renamed from: c */
        public final C57401h m179276c(InterfaceC0087n<ProductGalleryQuery.Data> interfaceC0087n, InterfaceC0078e<SponsoredListingsClickBeaconMutation.Data> interfaceC0078e, InterfaceC0087n<ProductHighlightsQuery.Data> interfaceC0087n2, LodgingPropertiesInputState lodgingPropertiesInputState, InterfaceC74590v interfaceC74590v, String str, AbstractC74583o abstractC74583o, InterfaceC3048a interfaceC3048a, int i14, int i15) {
            InterfaceC0087n<ProductHighlightsQuery.Data> interfaceC0087nM209701z;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12271u(-1843715076);
            if ((i15 & 1) != 0) {
                Object[] objArr = new Object[0];
                interfaceC3048a2.mo12271u(1661720896);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: oe2.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57401h.Companion.m179274d();
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                String str2 = (String) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a2, 3072, 6);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC0087n = C66892f0.m209701z(null, false, false, str2, interfaceC3048a2, 0, 7);
            }
            if ((i15 & 2) != 0) {
                interfaceC0078e = C66892f0.m209693r(interfaceC3048a2, 0);
            }
            if ((i15 & 4) != 0) {
                Object[] objArr2 = new Object[0];
                interfaceC3048a2.mo12271u(1661732224);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: oe2.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57401h.Companion.m179275e();
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                String str3 = (String) C81225c.m256795d(objArr2, null, null, (Function0) objMo12199O2, interfaceC3048a2, 3072, 6);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC0087nM209701z = C66892f0.m209701z(null, false, false, str3, interfaceC3048a2, 0, 7);
            } else {
                interfaceC0087nM209701z = interfaceC0087n2;
            }
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
            LodgingPropertiesInputState lodgingPropertiesInputState2 = (i15 & 8) != 0 ? null : lodgingPropertiesInputState;
            InterfaceC74590v interfaceC74590vM234673a = (i15 & 16) != 0 ? C74592x.m234673a((InterfaceC74591w) interfaceC3048a3.mo12231e(C66903q.m209722U())) : interfaceC74590v;
            String str4 = (i15 & 32) != 0 ? ClickstreamConstants.SEARCH_RESULTS_PAGE : str;
            AbstractC74583o abstractC74583o2 = (i15 & 64) != 0 ? (AbstractC74583o) interfaceC3048a3.mo12231e(C66903q.m209714M()) : abstractC74583o;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1843715076, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.data.QuickPreviewViewModel.Companion.quickPreviewViewModel (QuickPreviewViewModel.kt:87)");
            }
            String strMo123794y = Reflection.m123839c(C57401h.class).mo123794y();
            b bVar = new b(interfaceC0087n, interfaceC0078e, interfaceC0087nM209701z, interfaceC74590vM234673a, str4, abstractC74583o2);
            interfaceC3048a3.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a3, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C57401h.class), interfaceC4101i1M258235a, strMo123794y, bVar, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a3, 0, 0);
            interfaceC3048a3.mo12221Z();
            C57401h c57401h = (C57401h) abstractC4086d1M258242e;
            interfaceC3048a3.mo12271u(1661773010);
            boolean zMo12203Q = interfaceC3048a3.mo12203Q(lodgingPropertiesInputState2) | interfaceC3048a3.mo12203Q(c57401h);
            Object objMo12199O3 = interfaceC3048a3.mo12199O();
            if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new C90028a(lodgingPropertiesInputState2, c57401h, null);
                interfaceC3048a3.mo12187I(objMo12199O3);
            }
            interfaceC3048a3.mo12262r();
            C90423g0.m167427g(lodgingPropertiesInputState2, (Function2) objMo12199O3, interfaceC3048a3, (i14 >> 9) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a3.mo12262r();
            return c57401h;
        }

        public Companion() {
        }
    }

    /* compiled from: QuickPreviewViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.data.QuickPreviewViewModel$fetchSentimentBadgesData$2", m123675f = "QuickPreviewViewModel.kt", m123676l = {351}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: oe2.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f228093d;

        /* renamed from: e */
        public /* synthetic */ Object f228094e;

        /* compiled from: QuickPreviewViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: oe2.h$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f228096d;

            /* renamed from: e */
            public final /* synthetic */ C57401h f228097e;

            public a(InterfaceC84103o0 interfaceC84103o0, C57401h c57401h) {
                this.f228096d = interfaceC84103o0;
                this.f228097e = c57401h;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ProductHighlightsQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                ProductHighlightsQuery.ProductHighlights productHighlights;
                ProductHighlight productHighlight;
                ProductHighlight.OnProductHighlightsSection onProductHighlightsSection;
                ProductHighlight.Content content;
                ShoppingProductContent shoppingProductContent;
                Object value;
                ProductHighlightsQuery.Data dataMo240752a = abstractC76863d.mo240752a();
                if (dataMo240752a != null && (productHighlights = dataMo240752a.getProductHighlights()) != null && (productHighlight = productHighlights.getProductHighlight()) != null && (onProductHighlightsSection = productHighlight.getOnProductHighlightsSection()) != null && (content = onProductHighlightsSection.getContent()) != null && (shoppingProductContent = content.getShoppingProductContent()) != null) {
                    InterfaceC5597e0 interfaceC5597e0 = this.f228097e._uiState;
                    do {
                        value = interfaceC5597e0.getValue();
                    } while (!interfaceC5597e0.compareAndSet(value, QuickPreviewUiState.m179233b((QuickPreviewUiState) value, null, null, null, new AbstractC76863d.Success(shoppingProductContent, false, null, null, 14, null), null, null, false, null, null, 503, null)));
                }
                C84061e2.m264502e(this.f228096d.getCoroutineContext(), null, 1, null);
                return Unit.f159932a;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: oe2.h$b$b, reason: collision with other inner class name */
        public static final class C90029b implements InterfaceC5604i<AbstractC76863d<? extends ProductHighlightsQuery.Data>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f228098d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: oe2.h$b$b$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f228099d;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.data.QuickPreviewViewModel$fetchSentimentBadgesData$2$invokeSuspend$$inlined$filter$1$2", m123675f = "QuickPreviewViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: oe2.h$b$b$a$a, reason: collision with other inner class name */
                public static final class C90030a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f228100d;

                    /* renamed from: e */
                    public int f228101e;

                    public C90030a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f228100d = obj;
                        this.f228101e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j) {
                    this.f228099d = interfaceC5606j;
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
                        boolean r0 = r6 instanceof oe2.C57401h.b.C90029b.a.C90030a
                        if (r0 == 0) goto L13
                        r0 = r6
                        oe2.h$b$b$a$a r0 = (oe2.C57401h.b.C90029b.a.C90030a) r0
                        int r1 = r0.f228101e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f228101e = r1
                        goto L18
                    L13:
                        oe2.h$b$b$a$a r0 = new oe2.h$b$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f228100d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f228101e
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
                        aw3.j r4 = r4.f228099d
                        r6 = r5
                        uz2.d r6 = (uz2.AbstractC76863d) r6
                        boolean r6 = r6 instanceof uz2.AbstractC76863d.Loading
                        if (r6 != 0) goto L46
                        r0.f228101e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L46
                        return r1
                    L46:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: oe2.C57401h.b.C90029b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C90029b(InterfaceC5604i interfaceC5604i) {
                this.f228098d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends ProductHighlightsQuery.Data>> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f228098d.collect(new a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C57401h.this.new b(continuation);
            bVar.f228094e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f228093d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f228094e;
                C90029b c90029b = new C90029b(C57401h.this.m179269x3().getState());
                a aVar = new a(interfaceC84103o0, C57401h.this);
                this.f228093d = 1;
                if (c90029b.collect(aVar, this) == objM68194g) {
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

    /* compiled from: QuickPreviewViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.data.QuickPreviewViewModel$openQuickPreview$2", m123675f = "QuickPreviewViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: oe2.h$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f228103d;

        /* renamed from: e */
        public /* synthetic */ Object f228104e;

        /* renamed from: g */
        public final /* synthetic */ LodgingCardData f228106g;

        /* compiled from: QuickPreviewViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: oe2.h$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C57401h f228107d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f228108e;

            /* renamed from: f */
            public final /* synthetic */ List<PropertyImage> f228109f;

            public a(C57401h c57401h, InterfaceC84103o0 interfaceC84103o0, List<PropertyImage> list) {
                this.f228107d = c57401h;
                this.f228108e = interfaceC84103o0;
                this.f228109f = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ProductGalleryQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                ProductGalleryQuery.ProductGallery productGallery;
                ProductImageGallery productImageGallery;
                T next;
                ProductCategorizedImages productCategorizedImages;
                List<ProductCategorizedImages.Image> listM174585i;
                Object value;
                ProductGalleryQuery.Data dataMo240752a = abstractC76863d.mo240752a();
                if (dataMo240752a != null && (productGallery = dataMo240752a.getProductGallery()) != null && (productImageGallery = productGallery.getProductImageGallery()) != null) {
                    C57401h c57401h = this.f228107d;
                    InterfaceC84103o0 interfaceC84103o0 = this.f228108e;
                    List<PropertyImage> list = this.f228109f;
                    Iterator<T> it = productImageGallery.m174598d().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = (T) null;
                            break;
                        }
                        next = it.next();
                        if (Intrinsics.m123810e(((ProductImageGallery.CategorizedImage) next).getProductCategorizedImages().getCategoryId(), productImageGallery.getCategoryIdAll())) {
                            break;
                        }
                    }
                    ProductImageGallery.CategorizedImage categorizedImage = next;
                    if (categorizedImage != null && (productCategorizedImages = categorizedImage.getProductCategorizedImages()) != null && (listM174585i = productCategorizedImages.m174585i()) != null) {
                        InterfaceC5597e0 interfaceC5597e0 = c57401h._uiState;
                        do {
                            value = interfaceC5597e0.getValue();
                        } while (!interfaceC5597e0.compareAndSet(value, QuickPreviewUiState.m179233b((QuickPreviewUiState) value, null, null, new AbstractC76863d.Success(c57401h.m179271z3(listM174585i, list), false, null, null, 14, null), null, null, null, false, null, null, 507, null)));
                        C84061e2.m264502e(interfaceC84103o0.getCoroutineContext(), null, 1, null);
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LodgingCardData lodgingCardData, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f228106g = lodgingCardData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = C57401h.this.new c(this.f228106g, continuation);
            cVar.f228104e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f228103d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f228104e;
                List listM179255A3 = C57401h.this.m179255A3(this.f228106g);
                PropertyVideo propertyVideoM179256B3 = C57401h.this.m179256B3(this.f228106g);
                if (propertyVideoM179256B3 != null) {
                    InterfaceC5597e0 interfaceC5597e0 = C57401h.this._uiState;
                    do {
                        value2 = interfaceC5597e0.getValue();
                    } while (!interfaceC5597e0.compareAndSet(value2, QuickPreviewUiState.m179233b((QuickPreviewUiState) value2, null, null, null, null, new AbstractC76863d.Success(propertyVideoM179256B3, false, null, null, 14, null), null, false, null, null, 495, null)));
                }
                InterfaceC5597e0 interfaceC5597e02 = C57401h.this._uiState;
                do {
                    value = interfaceC5597e02.getValue();
                } while (!interfaceC5597e02.compareAndSet(value, QuickPreviewUiState.m179233b((QuickPreviewUiState) value, null, null, new AbstractC76863d.Loading(listM179255A3, null, 2, null), null, null, null, false, null, null, 507, null)));
                InterfaceC5605i0 state = C57401h.this.m179268w3().getState();
                a aVar = new a(C57401h.this, interfaceC84103o0, listM179255A3);
                this.f228103d = 1;
                if (state.collect(aVar, this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C57401h(InterfaceC0087n interfaceC0087n, InterfaceC0078e interfaceC0078e, InterfaceC0087n interfaceC0087n2, InterfaceC74590v interfaceC74590v, String str, AbstractC74583o abstractC74583o, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0087n, interfaceC0078e, interfaceC0087n2, interfaceC74590v, str, abstractC74583o);
    }

    /* renamed from: D3 */
    public static final boolean m179247D3(C57401h c57401h) {
        return c57401h.experimentProvider.resolveExperiment(EnumC78671a.f322594y0.getId()).isVariant1();
    }

    /* renamed from: J3 */
    public static /* synthetic */ void m179248J3(C57401h c57401h, LodgingCardData lodgingCardData, ContextInput contextInput, Integer num, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            num = null;
        }
        c57401h.m179262I3(lodgingCardData, contextInput, num);
    }

    /* renamed from: A3 */
    public final List<PropertyImage> m179255A3(LodgingCardData card) {
        List<Image> listM32562s = card.m32562s();
        if (listM32562s == null) {
            return C41063f.m123527n();
        }
        List<Image> list = listM32562s;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (Image image : list) {
            arrayList.add(new PropertyImage(image.m120543g(), image.m120541e(), null, 4, null));
        }
        return arrayList;
    }

    /* renamed from: B3 */
    public final PropertyVideo m179256B3(LodgingCardData card) {
        TravelAdVideo travelAdVideo;
        TravelAdsVideoContainer travelAdsVideoContainer = card.getMediaSection().getTravelAdsVideoContainer();
        if (travelAdsVideoContainer == null || (travelAdVideo = travelAdsVideoContainer.getTravelAdVideo()) == null) {
            return null;
        }
        return new PropertyVideo(travelAdVideo.getUrl(), travelAdVideo.getDescription(), card.getMediaSection().getButton(), card.getMediaSection().getBadge());
    }

    /* renamed from: C3 */
    public final boolean m179257C3() {
        return ((Boolean) this.isQuickPreviewUgcExperienceActive.getValue()).booleanValue();
    }

    /* renamed from: E3 */
    public final void m179258E3() {
        String id4;
        LodgingCardData selectedCard = this._uiState.getValue().getSelectedCard();
        if (selectedCard != null && (id4 = selectedCard.getId()) != null) {
            InterfaceC74590v.a.m234668b(this.tracking, C54989a.f217533a.m171149b(id4, this.pageName), null, 2, null);
        }
        m179266u3();
    }

    /* renamed from: F3 */
    public final void m179259F3(boolean isLoading) {
        InterfaceC5597e0<QuickPreviewUiState> interfaceC5597e0 = this._uiState;
        while (true) {
            QuickPreviewUiState value = interfaceC5597e0.getValue();
            boolean z14 = isLoading;
            if (interfaceC5597e0.compareAndSet(value, QuickPreviewUiState.m179233b(value, null, null, null, null, null, null, z14, null, null, 447, null))) {
                return;
            } else {
                isLoading = z14;
            }
        }
    }

    /* renamed from: G3 */
    public final void m179260G3(@NotNull AbstractC7918j1.l0 response) {
        QuickPreviewUiState value;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        ClientSideImpressionAnalytics.UisPrimeAnalytics uisPrimeAnalytics;
        Intrinsics.checkNotNullParameter(response, "response");
        TripsToast toast = response.getTripsViewData().getToast();
        if (toast != null) {
            Function0<Unit> function0M116740c = response.getTripsViewData().m116740c();
            InterfaceC5597e0<QuickPreviewUiState> interfaceC5597e0 = this._uiState;
            do {
                value = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value, QuickPreviewUiState.m179233b(value, null, null, null, null, null, C57397d.m179246c(toast, function0M116740c), false, null, null, 479, null)));
            TripsToast.ImpressionTracking impressionTracking = toast.getImpressionTracking();
            ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics = (impressionTracking == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null || (uisPrimeAnalytics = clientSideImpressionAnalytics.getUisPrimeAnalytics()) == null) ? null : uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics();
            C68042r.m213549l(this.tracking, clientSideIncludeUISPrimeAnalytics != null ? new ClientSideAnalytics(clientSideIncludeUISPrimeAnalytics.getLinkName(), clientSideIncludeUISPrimeAnalytics.getReferrerId(), clientSideIncludeUISPrimeAnalytics.getEventType()) : null);
        }
    }

    /* renamed from: H3 */
    public final void m179261H3() {
        QuickPreviewUiState value;
        InterfaceC5597e0<QuickPreviewUiState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, QuickPreviewUiState.m179233b(value, null, null, null, null, null, null, false, null, null, 479, null)));
    }

    /* renamed from: I3 */
    public final void m179262I3(@NotNull LodgingCardData lodgingCardData, @NotNull ContextInput context, Integer searchResultsIndex) {
        QuickPreviewUiState value;
        QuickPreviewUiState quickPreviewUiState;
        List<UserSelectedFiltersInput> listM179244a;
        LodgingPropertiesInputState lodgingPropertiesInputState;
        PropertySearchCriteriaInput propertySearchCriteria;
        PropertySearchCriteriaInput propertySearchCriteria2;
        PrimaryPropertyCriteriaInput primary;
        List<RoomInput> listM153518f;
        Intrinsics.checkNotNullParameter(lodgingCardData, "lodgingCardData");
        Intrinsics.checkNotNullParameter(context, "context");
        m179265M3(context, lodgingCardData);
        InterfaceC74590v.a.m234668b(this.tracking, C54989a.f217533a.m171153f(lodgingCardData.getId(), this.pageName), null, 2, null);
        LodgingPropertiesInputState lodgingPropertiesInputState2 = this._inputState;
        ProductIdentifierInput productIdentifierInputM179270y3 = m179270y3(lodgingCardData, (lodgingPropertiesInputState2 == null || (propertySearchCriteria2 = lodgingPropertiesInputState2.getPropertySearchCriteria()) == null || (primary = propertySearchCriteria2.getPrimary()) == null || (listM153518f = primary.m153518f()) == null) ? null : (RoomInput) CollectionsKt.firstOrNull(listM153518f));
        InterfaceC0087n.a.m243a(this.productGalleryViewModel, new ProductGalleryQuery(context, productIdentifierInputM179270y3), null, null, false, 14, null);
        m179267v3(productIdentifierInputM179270y3, context);
        InterfaceC5597e0<QuickPreviewUiState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
            quickPreviewUiState = value;
            LodgingPropertiesInputState lodgingPropertiesInputState3 = this._inputState;
            listM179244a = lodgingPropertiesInputState3 != null ? C57397d.m179244a(lodgingPropertiesInputState3, lodgingCardData.getId()) : null;
            lodgingPropertiesInputState = this._inputState;
        } while (!interfaceC5597e0.compareAndSet(value, QuickPreviewUiState.m179233b(quickPreviewUiState, lodgingCardData, searchResultsIndex, null, null, null, null, false, (lodgingPropertiesInputState == null || (propertySearchCriteria = lodgingPropertiesInputState.getPropertySearchCriteria()) == null) ? null : C32728g.m96980a(propertySearchCriteria), listM179244a, 124, null)));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(lodgingCardData, null), 3, null);
    }

    /* renamed from: K3 */
    public final void m179263K3(LodgingPropertiesInputState inputState) {
        this._inputState = inputState;
    }

    /* renamed from: L3 */
    public final void m179264L3(@NotNull InterfaceC0087n<ProductGalleryQuery.Data> interfaceC0087n) {
        Intrinsics.checkNotNullParameter(interfaceC0087n, "<set-?>");
        this.productGalleryViewModel = interfaceC0087n;
    }

    /* renamed from: M3 */
    public final void m179265M3(ContextInput context, LodgingCardData lodgingCardData) {
        SponsoredAnalytics sponsoredAnalytics = lodgingCardData.getSponsoredAnalytics();
        if (sponsoredAnalytics != null) {
            InterfaceC0078e.a.m222a(this.sponsoredContentMutationVM, new SponsoredListingsClickBeaconMutation(context, C7963u.m32767L(sponsoredAnalytics)), null, 2, null);
        }
    }

    @NotNull
    public final InterfaceC5625s0<QuickPreviewUiState> getUiState() {
        return this.uiState;
    }

    /* renamed from: u3 */
    public final void m179266u3() {
        QuickPreviewUiState value;
        String id4;
        LodgingCardData selectedCard = this._uiState.getValue().getSelectedCard();
        if (selectedCard != null && (id4 = selectedCard.getId()) != null) {
            InterfaceC74590v.a.m234668b(this.tracking, C54989a.f217533a.m171150c(id4, this.pageName), null, 2, null);
        }
        InterfaceC5597e0<QuickPreviewUiState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, QuickPreviewUiState.m179233b(value, null, null, new AbstractC76863d.Loading(null, null, 2, null), new AbstractC76863d.Loading(null, null, 2, null), new AbstractC76863d.Loading(null, null, 2, null), null, false, null, null, 416, null)));
    }

    /* renamed from: v3 */
    public final void m179267v3(ProductIdentifierInput productIdentifierInput, ContextInput context) {
        QuickPreviewUiState value;
        if (m179257C3()) {
            InterfaceC5597e0<QuickPreviewUiState> interfaceC5597e0 = this._uiState;
            do {
                value = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value, QuickPreviewUiState.m179233b(value, null, null, null, new AbstractC76863d.Loading(null, null, 2, null), null, null, false, null, null, 503, null)));
            InterfaceC0087n.a.m243a(this.productHighlightsVM, new ProductHighlightsQuery(context, productIdentifierInput), null, null, false, 14, null);
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
        }
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC0087n<ProductGalleryQuery.Data> m179268w3() {
        return this.productGalleryViewModel;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC0087n<ProductHighlightsQuery.Data> m179269x3() {
        return this.productHighlightsVM;
    }

    /* renamed from: y3 */
    public final ProductIdentifierInput m179270y3(LodgingCardData lodgingCardData, RoomInput room) {
        String id4 = lodgingCardData.getId();
        xh1 xh1Var = xh1.f206133o;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ProductIdentifierInput(id4, null, null, null, companion.m146518b(new TravelSearchCriteriaInput(null, null, null, companion.m146518b(new PropertySearchCriteriaInput(new PrimaryPropertyCriteriaInput(null, new DestinationInput(null, null, null, null, null, null, null, 127, null), null, C41062e.m123518e(new RoomInput(room != null ? room.getAdults() : 0, null, 2, null)), 5, null), companion.m146518b(new ShoppingSearchCriteriaInput(null, companion.m146518b(C41062e.m123518e(new NumberValueInput("imagesCount", 21))), null, null, companion.m146518b(C41062e.m123518e(new SelectedValueInput("requestFrom", "quickPreview"))), 13, null)))), 7, null)), xh1Var, 14, null);
    }

    /* renamed from: z3 */
    public final List<PropertyImage> m179271z3(List<ProductCategorizedImages.Image> images, List<PropertyImage> previousImages) {
        List listI1 = CollectionsKt.m123336i1(images, 21);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listI1, 10));
        Iterator it = listI1.iterator();
        while (it.hasNext()) {
            arrayList.add(((ProductCategorizedImages.Image) it.next()).getProductImageInfo().getImage().getProductImage());
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        int i14 = 0;
        for (Object obj : arrayList) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            ProductImage productImage = (ProductImage) obj;
            String url = productImage.getUrl();
            if (url == null) {
                url = "";
            }
            String description = productImage.getDescription();
            PropertyImage propertyImage = (PropertyImage) CollectionsKt.m123365x0(previousImages, i14);
            arrayList2.add(new PropertyImage(url, description, propertyImage != null ? propertyImage.getUrl() : null));
            i14 = i15;
        }
        return arrayList2;
    }

    public C57401h(InterfaceC0087n<ProductGalleryQuery.Data> interfaceC0087n, InterfaceC0078e<SponsoredListingsClickBeaconMutation.Data> interfaceC0078e, InterfaceC0087n<ProductHighlightsQuery.Data> interfaceC0087n2, InterfaceC74590v interfaceC74590v, String str, AbstractC74583o abstractC74583o) {
        this.productGalleryViewModel = interfaceC0087n;
        this.sponsoredContentMutationVM = interfaceC0078e;
        this.productHighlightsVM = interfaceC0087n2;
        this.tracking = interfaceC74590v;
        this.pageName = str;
        this.experimentProvider = abstractC74583o;
        InterfaceC5597e0<QuickPreviewUiState> interfaceC5597e0M25784a = C5629u0.m25784a(new QuickPreviewUiState(null, null, null, null, null, null, false, null, null, 511, null));
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
        this.isQuickPreviewUgcExperienceActive = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: oe2.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C57401h.m179247D3(this.f228071d));
            }
        });
    }
}

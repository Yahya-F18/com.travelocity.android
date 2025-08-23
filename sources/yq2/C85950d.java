package yq2;

import android.content.Context;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import gm2.ProductGalleryFullSheetData;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import ke.ClientSideAnalytics;
import ke.UITertiaryButton;
import ke.UiLinkAction;
import ke.UiPrimaryButton;
import ke.Uri;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ProductIdentifierInput;
import md0.SearchCriteriaSelectionsInput;
import md0.vr0;
import md0.xh1;
import org.jetbrains.annotations.NotNull;
import p497oy.ShoppingProductCardSheet;
import p699wb.ShoppingCompareTableQuery;
import p760y0.SnapshotStateList;
import re.CompareRemoveRowFragment;
import re.CompareSectionFragment;
import re.CompareViewRowFragment;
import ri2.C65483a;
import tq2.EnumC74018y0;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import uq2.C76241a;
import vq2.C78250l;
import vq2.CompareDataSource;
import vq2.CompareDataSourceCollection;
import vq2.CompareTableError;
import vq2.DisclaimerDataSource;
import w12.EnumC78671a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yq2.AbstractC85947a;
import yq2.AbstractC85949c;

/* compiled from: CompareTableViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u0096\u00012\u00020\u0001:\u0002\u0097\u0001B5\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00042\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014H\u0000¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001c\u0010\u000fJ!\u0010!\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0004\b!\u0010\"J)\u0010'\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u0014H\u0000¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0004H\u0000¢\u0006\u0004\b)\u0010\u000fJ\u000f\u0010*\u001a\u00020\u0004H\u0000¢\u0006\u0004\b*\u0010\u000fJ\u000f\u0010+\u001a\u00020\u0004H\u0000¢\u0006\u0004\b+\u0010\u000fJ\u000f\u0010,\u001a\u00020\u0004H\u0000¢\u0006\u0004\b,\u0010\u000fJ\u0017\u0010/\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-H\u0000¢\u0006\u0004\b/\u00100J\u001f\u00105\u001a\u00020\u00042\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0000¢\u0006\u0004\b5\u00106J'\u0010;\u001a\u00020\u00042\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u0002092\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0015H\u0000¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u00152\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00042\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0004H\u0000¢\u0006\u0004\bE\u0010\u000fJ\u0015\u0010G\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0015¢\u0006\u0004\bG\u0010?J\u000f\u0010H\u001a\u00020\u0004H\u0000¢\u0006\u0004\bH\u0010\u000fJ\u000f\u0010I\u001a\u00020\nH\u0000¢\u0006\u0004\bI\u0010JR\"\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\"\u0010X\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010DR(\u0010^\u001a\u0004\u0018\u00010\u00102\b\u0010Y\u001a\u0004\u0018\u00010\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150_8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001c\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00190d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR/\u0010p\u001a\u0004\u0018\u00010h2\b\u0010i\u001a\u0004\u0018\u00010h8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR+\u0010u\u001a\u00020\n2\u0006\u0010i\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bq\u0010k\u001a\u0004\br\u0010J\"\u0004\bs\u0010tR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020w0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR!\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020w0{8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001e\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R#\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u0085\u00018\u0006¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008c\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010RR\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R \u0010\u0091\u0001\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010aR\u0018\u0010\u0095\u0001\u001a\u00030\u0092\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001¨\u0006\u0098\u0001"}, m122960d2 = {"Lyq2/d;", "Landroidx/lifecycle/d1;", "Lkotlin/Function1;", "Lyq2/a;", "", "tableInteraction", "Ltz2/v;", "tracking", "Ltz2/o;", "experimentProvider", "", "isDeepLinkForNavigationEnabled", "<init>", "(Lkotlin/jvm/functions/Function1;Ltz2/v;Ltz2/o;Z)V", "R3", "()V", "Lre/wi$c;", "card", "r3", "(Lre/wi$c;)V", "", "", "propertyIds", "s3", "(Ljava/util/List;)V", "Lvq2/a;", "source", "t3", "u3", "Ltq2/y0;", "state", "Lke/l;", "impressionAnalytics", "H3", "(Ltq2/y0;Lke/l;)V", "Lwb/g1$q;", "joinListContainer", "Lwb/g1$f;", "container", "q3", "(Lwb/g1$q;Ljava/util/List;)V", "P3", "J3", "w3", "v3", "Lyq2/c;", "action", "S3", "(Lyq2/c;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lre/ti;", "data", "K3", "(ILre/ti;)V", "Landroid/content/Context;", "context", "Lre/jj;", "viewRow", "U3", "(Landroid/content/Context;Lre/jj;I)V", "actionId", "O3", "(Ljava/lang/String;)V", "title", "T3", "(Ljava/lang/String;I)V", "G3", "(I)V", "I3", GrowthMobileProviderImpl.MESSAGE, "Q3", "F3", "E3", "()Z", "d", "Lkotlin/jvm/functions/Function1;", "e", "Ltz2/v;", PhoneLaunchActivity.TAG, "Ltz2/o;", "g", "Z", "h", "I", "x3", "()I", "L3", "compareCount", "value", "i", "Lre/wi$c;", "y3", "()Lre/wi$c;", "featuresCard", "", "j", "Ljava/util/List;", "getPropertyIds", "()Ljava/util/List;", "Ly0/v;", "k", "Ly0/v;", "_tableDataSource", "Lvq2/g;", "<set-?>", "l", "Ln0/i1;", "z3", "()Lvq2/g;", "M3", "(Lvq2/g;)V", "lodgingErrorResponse", "m", "A3", "N3", "(Z)V", "reloadTable", "Law3/e0;", "Lyq2/b;", "n", "Law3/e0;", "_uiState", "Law3/s0;", "o", "Law3/s0;", "D3", "()Law3/s0;", "uiState", "Law3/d0;", "p", "Law3/d0;", "_message", "Law3/i0;", "q", "Law3/i0;", "B3", "()Law3/i0;", "saveMessage", "r", "isViewShown", "s", "Lwb/g1$q;", "shoppingJoinListContainer", "t", "viewContentContainers", "Lvq2/b;", "C3", "()Lvq2/b;", "tableDataSource", "u", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yq2.d */
/* loaded from: classes2.dex */
public final class C85950d extends AbstractC4086d1 {

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: v */
    public static final int f354454v = 8;

    /* renamed from: w */
    @NotNull
    public static final String f354455w = "HOT.SR.PRODUCT.COMPARISON.compare.table.viewbutton.impression";

    /* renamed from: x */
    @NotNull
    public static final String f354456x = "requestFrom";

    /* renamed from: y */
    @NotNull
    public static final String f354457y = "propertyCompare";

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super AbstractC85947a, Unit> tableInteraction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean isDeepLinkForNavigationEnabled;

    /* renamed from: h, reason: from kotlin metadata */
    public int compareCount;

    /* renamed from: i, reason: from kotlin metadata */
    public CompareSectionFragment.FeaturesCard featuresCard;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<String> propertyIds;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public SnapshotStateList<CompareDataSource> _tableDataSource;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 lodgingErrorResponse;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 reloadTable;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<CompareTableState> _uiState;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<CompareTableState> uiState;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<String> _message;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<String> saveMessage;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean isViewShown;

    /* renamed from: s, reason: from kotlin metadata */
    public ShoppingCompareTableQuery.ShoppingJoinListContainer shoppingJoinListContainer;

    /* renamed from: t, reason: from kotlin metadata */
    public List<ShoppingCompareTableQuery.Container> viewContentContainers;

    /* compiled from: CompareTableViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lyq2/d$a;", "", "<init>", "()V", "", "HOT_SR_PRODUCT_COMPARISON_COMPARE_TABLE_VIEWBUTTON_IMPRESSION", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yq2.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m269904a() {
            return C85950d.f354455w;
        }

        public Companion() {
        }
    }

    /* compiled from: CompareTableViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.shoppingcompare.m1.viewmodel.CompareTableViewModel$showSaveSnackBar$1", m123675f = "CompareTableViewModel.kt", m123676l = {367}, m123677m = "invokeSuspend")
    /* renamed from: yq2.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354475d;

        /* renamed from: f */
        public final /* synthetic */ String f354477f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f354477f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C85950d.this.new b(this.f354477f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f354475d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C85950d.this._message;
                String str = this.f354477f;
                this.f354475d = 1;
                if (interfaceC5595d0.emit(str, this) == objM68194g) {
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

    public /* synthetic */ C85950d(Function1 function1, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, interfaceC74590v, abstractC74583o, (i14 & 8) != 0 ? true : z14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A3 */
    public final boolean m269873A3() {
        return ((Boolean) this.reloadTable.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: B3 */
    public final InterfaceC5605i0<String> m269874B3() {
        return this.saveMessage;
    }

    @NotNull
    /* renamed from: C3 */
    public final CompareDataSourceCollection m269875C3() {
        return new CompareDataSourceCollection(this._tableDataSource);
    }

    @NotNull
    /* renamed from: D3 */
    public final InterfaceC5625s0<CompareTableState> m269876D3() {
        return this.uiState;
    }

    /* renamed from: E3 */
    public final boolean m269877E3() {
        return this.experimentProvider.resolveExperiment(EnumC78671a.f322583w.getId()).isVariant1();
    }

    /* renamed from: F3 */
    public final void m269878F3() {
        C76241a.m238848b(this.tracking, null, null, null, null, 15, null);
    }

    /* renamed from: G3 */
    public final void m269879G3(int index) {
        InterfaceC74590v.a.m234672f(this.tracking, "HOT.SR.PROPERTY.COMPARISON.property." + (index + 1) + ".impression", null, null, null, 14, null);
    }

    /* renamed from: H3 */
    public final void m269880H3(@NotNull EnumC74018y0 state, ClientSideAnalytics impressionAnalytics) {
        CompareTableState value;
        CompareTableState value2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == EnumC74018y0.f299055d) {
            InterfaceC5597e0<CompareTableState> interfaceC5597e0 = this._uiState;
            do {
                value2 = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value2, CompareTableState.m269863b(value2, false, true, false, false, null, 24, null)));
        } else {
            InterfaceC5597e0<CompareTableState> interfaceC5597e02 = this._uiState;
            do {
                value = interfaceC5597e02.getValue();
            } while (!interfaceC5597e02.compareAndSet(value, CompareTableState.m269863b(value, true, false, false, false, null, 24, null)));
            this.isViewShown = false;
        }
        if (impressionAnalytics != null) {
            InterfaceC74590v interfaceC74590v = this.tracking;
            String referrerId = impressionAnalytics.getReferrerId();
            String linkName = impressionAnalytics.getLinkName();
            vr0 eventType = impressionAnalytics.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
        }
    }

    /* renamed from: I3 */
    public final void m269881I3() {
        if (this.isViewShown) {
            return;
        }
        InterfaceC74590v.a.m234672f(this.tracking, f354455w, null, vr0.f205001h.getRawValue(), null, 10, null);
        this.isViewShown = true;
    }

    /* renamed from: J3 */
    public final void m269882J3() {
        CompareTableState value;
        UiPrimaryButton reloadButton;
        UiPrimaryButton.Analytics1 analytics;
        m269886N3(true);
        InterfaceC5597e0<CompareTableState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CompareTableState.m269863b(value, true, false, true, false, null, 24, null)));
        CompareTableError compareTableErrorM269903z3 = m269903z3();
        ClientSideAnalytics clientSideAnalytics = (compareTableErrorM269903z3 == null || (reloadButton = compareTableErrorM269903z3.getReloadButton()) == null || (analytics = reloadButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        if (clientSideAnalytics != null) {
            InterfaceC74590v interfaceC74590v = this.tracking;
            String referrerId = clientSideAnalytics.getReferrerId();
            String linkName = clientSideAnalytics.getLinkName();
            vr0 eventType = clientSideAnalytics.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
        }
    }

    /* renamed from: K3 */
    public final void m269883K3(int index, @NotNull CompareRemoveRowFragment data) {
        UITertiaryButton uITertiaryButton;
        UITertiaryButton.Analytics analytics;
        Intrinsics.checkNotNullParameter(data, "data");
        SnapshotStateList<CompareDataSource> snapshotStateListM245798b = C78250l.INSTANCE.m245798b(index, this._tableDataSource);
        this._tableDataSource.clear();
        this._tableDataSource.addAll(snapshotStateListM245798b);
        CompareRemoveRowFragment.Action action = data.getAction();
        ClientSideAnalytics clientSideAnalytics = (action == null || (uITertiaryButton = action.getUITertiaryButton()) == null || (analytics = uITertiaryButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        if (clientSideAnalytics != null) {
            InterfaceC74590v interfaceC74590v = this.tracking;
            String referrerId = clientSideAnalytics.getReferrerId();
            String linkName = clientSideAnalytics.getLinkName();
            vr0 eventType = clientSideAnalytics.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
        }
        this.compareCount--;
        this.tableInteraction.invoke(new AbstractC85947a.b(index));
        if (this.compareCount <= 1) {
            m269900w3();
        } else {
            m269890R3();
        }
    }

    /* renamed from: L3 */
    public final void m269884L3(int i14) {
        this.compareCount = i14;
    }

    /* renamed from: M3 */
    public final void m269885M3(CompareTableError compareTableError) {
        this.lodgingErrorResponse.setValue(compareTableError);
    }

    /* renamed from: N3 */
    public final void m269886N3(boolean z14) {
        this.reloadTable.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: O3 */
    public final void m269887O3(@NotNull String actionId) {
        List<ShoppingCompareTableQuery.Action> listM248451a;
        ShoppingCompareTableQuery.ShoppingJoinListContainer shoppingJoinListContainer;
        List<ShoppingCompareTableQuery.Overlay> listM248452b;
        List<ShoppingCompareTableQuery.Container> list;
        ShoppingCompareTableQuery.Analytics analytics;
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        ShoppingCompareTableQuery.ShoppingJoinListContainer shoppingJoinListContainer2 = this.shoppingJoinListContainer;
        if (shoppingJoinListContainer2 == null || (listM248451a = shoppingJoinListContainer2.m248451a()) == null) {
            return;
        }
        for (ShoppingCompareTableQuery.Action action : listM248451a) {
            ShoppingCompareTableQuery.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay = action.getOnShoppingNavigateToOverlay();
            if (Intrinsics.m123810e(onShoppingNavigateToOverlay != null ? onShoppingNavigateToOverlay.getActionId() : null, actionId)) {
                if (action == null || (shoppingJoinListContainer = this.shoppingJoinListContainer) == null || (listM248452b = shoppingJoinListContainer.m248452b()) == null) {
                    return;
                }
                for (ShoppingCompareTableQuery.Overlay overlay : listM248452b) {
                    String overlayId = overlay.getProductCardOverLay().getOverlayId();
                    ShoppingCompareTableQuery.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay2 = action.getOnShoppingNavigateToOverlay();
                    if (Intrinsics.m123810e(overlayId, onShoppingNavigateToOverlay2 != null ? onShoppingNavigateToOverlay2.getOverlayId() : null)) {
                        if (overlay == null || (list = this.viewContentContainers) == null) {
                            return;
                        }
                        for (ShoppingCompareTableQuery.Container container : list) {
                            if (Intrinsics.m123810e(container.getOnShoppingCompareSectionViewContentContainer().getContentId(), overlay.getProductCardOverLay().getContentId())) {
                                if (container == null) {
                                    return;
                                }
                                ShoppingCompareTableQuery.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay3 = action.getOnShoppingNavigateToOverlay();
                                if (onShoppingNavigateToOverlay3 != null && (analytics = onShoppingNavigateToOverlay3.getAnalytics()) != null) {
                                    InterfaceC74590v.a.m234672f(this.tracking, analytics.getReferrerId(), analytics.getLinkName(), vr0.f205000g.toString(), null, 8, null);
                                }
                                ShoppingCompareTableQuery.OnShoppingProductCardSheetListContent onShoppingProductCardSheetListContent = container.getOnShoppingCompareSectionViewContentContainer().getContent().getOnShoppingProductCardSheetListContent();
                                String title = onShoppingProductCardSheetListContent != null ? onShoppingProductCardSheetListContent.getTitle() : null;
                                ShoppingCompareTableQuery.OnShoppingProductCardSheetListContent onShoppingProductCardSheetListContent2 = container.getOnShoppingCompareSectionViewContentContainer().getContent().getOnShoppingProductCardSheetListContent();
                                List<ShoppingCompareTableQuery.Body> listM248444a = onShoppingProductCardSheetListContent2 != null ? onShoppingProductCardSheetListContent2.m248444a() : null;
                                ShoppingProductCardSheet shoppingProductCardSheet = overlay.getProductCardOverLay().getOverlay().getShoppingProductCardSheet();
                                m269891S3(new AbstractC85949c.ViewDisclaimerAction(new DisclaimerDataSource(title, shoppingProductCardSheet != null ? shoppingProductCardSheet.getCloseAnalytics() : null, listM248444a)));
                                return;
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* renamed from: P3 */
    public final void m269888P3() {
        CompareTableState value;
        InterfaceC5597e0<CompareTableState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CompareTableState.m269863b(value, false, false, true, false, null, 27, null)));
    }

    /* renamed from: Q3 */
    public final void m269889Q3(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(message, null), 3, null);
    }

    /* renamed from: R3 */
    public final void m269890R3() {
        CompareTableState value;
        InterfaceC5597e0<CompareTableState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CompareTableState.m269863b(value, true, false, false, false, null, 26, null)));
    }

    /* renamed from: S3 */
    public final void m269891S3(@NotNull AbstractC85949c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC5597e0<CompareTableState> interfaceC5597e0 = this._uiState;
        while (true) {
            CompareTableState value = interfaceC5597e0.getValue();
            AbstractC85949c abstractC85949c = action;
            if (interfaceC5597e0.compareAndSet(value, CompareTableState.m269863b(value, false, false, false, false, abstractC85949c, 15, null))) {
                return;
            } else {
                action = abstractC85949c;
            }
        }
    }

    /* renamed from: T3 */
    public final void m269892T3(@NotNull String title, int index) {
        Intrinsics.checkNotNullParameter(title, "title");
        String str = (String) CollectionsKt.m123365x0(this.propertyIds, index);
        if (str != null) {
            m269891S3(new AbstractC85949c.ViewImageGallery(new ProductGalleryFullSheetData(new ProductIdentifierInput(str, null, AbstractC46506w0.INSTANCE.m146519c(C41062e.m123518e(new SearchCriteriaSelectionsInput(f354456x, f354457y))), null, null, xh1.f206133o, 26, null), title)));
        }
    }

    /* renamed from: U3 */
    public final void m269893U3(@NotNull Context context, @NotNull CompareViewRowFragment viewRow, int index) {
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewRow, "viewRow");
        CompareViewRowFragment.Analytics analytics = viewRow.getAnalytics();
        String value = null;
        if (analytics != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            InterfaceC74590v interfaceC74590v = this.tracking;
            String referrerId = clientSideAnalytics.getReferrerId();
            String linkName = clientSideAnalytics.getLinkName();
            vr0 eventType = clientSideAnalytics.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
        }
        if (this.isDeepLinkForNavigationEnabled) {
            CompareViewRowFragment.Action action = viewRow.getAction();
            if (action != null && (uiLinkAction = action.getUiLinkAction()) != null && (resource = uiLinkAction.getResource()) != null && (uri = resource.getUri()) != null) {
                value = uri.getValue();
            }
            String str = value;
            if (str != null) {
                C65483a.m204830c(C65483a.f262433a, context, str, false, false, false, false, false, 124, null);
            }
        }
        this.tableInteraction.invoke(new AbstractC85947a.c(index));
    }

    /* renamed from: q3 */
    public final void m269894q3(ShoppingCompareTableQuery.ShoppingJoinListContainer joinListContainer, List<ShoppingCompareTableQuery.Container> container) {
        this.shoppingJoinListContainer = joinListContainer;
        this.viewContentContainers = container;
    }

    /* renamed from: r3 */
    public final void m269895r3(CompareSectionFragment.FeaturesCard card) {
        this.featuresCard = card;
    }

    /* renamed from: s3 */
    public final void m269896s3(List<String> propertyIds) {
        if (propertyIds != null) {
            this.propertyIds.clear();
            this.propertyIds.addAll(propertyIds);
        }
    }

    /* renamed from: t3 */
    public final void m269897t3(@NotNull List<CompareDataSource> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this._tableDataSource.addAll(source);
    }

    /* renamed from: u3 */
    public final void m269898u3() {
        this._tableDataSource.clear();
    }

    /* renamed from: v3 */
    public final void m269899v3() {
        CompareTableState value;
        UITertiaryButton closeButton;
        UITertiaryButton.Analytics analytics;
        InterfaceC5597e0<CompareTableState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CompareTableState.m269863b(value, false, false, false, false, null, 29, null)));
        CompareTableError compareTableErrorM269903z3 = m269903z3();
        ClientSideAnalytics clientSideAnalytics = (compareTableErrorM269903z3 == null || (closeButton = compareTableErrorM269903z3.getCloseButton()) == null || (analytics = closeButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        if (clientSideAnalytics != null) {
            InterfaceC74590v interfaceC74590v = this.tracking;
            String referrerId = clientSideAnalytics.getReferrerId();
            String linkName = clientSideAnalytics.getLinkName();
            vr0 eventType = clientSideAnalytics.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
        }
        this.tableInteraction.invoke(new AbstractC85947a.a());
    }

    /* renamed from: w3 */
    public final void m269900w3() {
        CompareTableState value;
        InterfaceC5597e0<CompareTableState> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CompareTableState.m269863b(value, false, false, false, false, null, 30, null)));
        this.tableInteraction.invoke(new AbstractC85947a.a());
    }

    /* renamed from: x3, reason: from getter */
    public final int getCompareCount() {
        return this.compareCount;
    }

    /* renamed from: y3, reason: from getter */
    public final CompareSectionFragment.FeaturesCard getFeaturesCard() {
        return this.featuresCard;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z3 */
    public final CompareTableError m269903z3() {
        return (CompareTableError) this.lodgingErrorResponse.getValue();
    }

    public C85950d(@NotNull Function1<? super AbstractC85947a, Unit> tableInteraction, @NotNull InterfaceC74590v tracking, @NotNull AbstractC74583o experimentProvider, boolean z14) {
        Intrinsics.checkNotNullParameter(tableInteraction, "tableInteraction");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        this.tableInteraction = tableInteraction;
        this.tracking = tracking;
        this.experimentProvider = experimentProvider;
        this.isDeepLinkForNavigationEnabled = z14;
        this.propertyIds = new ArrayList();
        this._tableDataSource = C53493s2.m167619f();
        this.lodgingErrorResponse = C53513x2.m167685f(null, null, 2, null);
        this.reloadTable = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        InterfaceC5597e0<CompareTableState> interfaceC5597e0M25784a = C5629u0.m25784a(new CompareTableState(false, false, false, false, null, 31, null));
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._message = interfaceC5595d0M25715b;
        this.saveMessage = C5608k.m25676a(interfaceC5595d0M25715b);
    }
}

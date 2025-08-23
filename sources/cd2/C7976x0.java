package cd2;

import ae2.C0709j1;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import cd2.AbstractC7918j1;
import cd2.AbstractC7937n1;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookingservicing.search.reshop.tracking.TelemetryTags;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Extensions;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.CompareButtonState;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenu;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuActionsData;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuItem;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuItemType;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.UIPrimaryButton;
import ff2.C27085a;
import fo.DiscoveryRecommendationsModuleQuery;
import ge2.C29729c0;
import ge2.IndexedProperty;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jc2.C36490a;
import kb2.TripsSaveItemVM;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.CoordinatesInput;
import md0.DestinationInput;
import md0.EnumC49272mm;
import md0.IdentityInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import md0.cm3;
import md0.xx1;
import md2.C52041b;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import p760y0.SnapshotStateList;
import p760y0.SnapshotStateMap;
import p813zj.ShoppingContext;
import pz2.InterfaceC61717d;
import s30.TripsChangeSaveItemState;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tv2.C74237f0;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EGError;
import uz2.InterfaceC76873n;
import vj0.InterfaceC77835d;
import w12.EnumC78671a;
import x20.MultiListingAdQuery;
import xe2.C82618n;
import xe2.C82639x0;
import xe2.EnumC82592a;
import xe2.SponsoredContentLazyFetchData;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import z20.BrandResultListing;
import z20.BrandResultsListingCarsAdFragment;
import z20.SponsoredContentImageGallery;

/* compiled from: LodgingPropertyViewModel.kt */
@Metadata(m122959d1 = {"\u0000î\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 Ó\u00032\u00020\u00012\u00020\u00022\u00020\u0003:\u0002Ô\u0003B\u007f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\u00020#2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J'\u0010-\u001a\u00020#2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\b\b\u0002\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020#2\u0006\u0010/\u001a\u00020)H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020#H\u0002¢\u0006\u0004\b2\u0010'J\u001f\u00107\u001a\u00020+2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u001d\u0010;\u001a\u00020#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020:09H\u0002¢\u0006\u0004\b;\u0010%J\u001d\u0010=\u001a\u00020#2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001f09H\u0002¢\u0006\u0004\b=\u0010%J\u001d\u0010>\u001a\u00020#2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b>\u0010%J\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00020?09H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020+H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020+H\u0002¢\u0006\u0004\bD\u0010CJ\u000f\u0010E\u001a\u00020+H\u0002¢\u0006\u0004\bE\u0010CJ\u000f\u0010F\u001a\u00020+H\u0002¢\u0006\u0004\bF\u0010CJ\u000f\u0010G\u001a\u00020+H\u0002¢\u0006\u0004\bG\u0010CJ\u000f\u0010H\u001a\u00020+H\u0002¢\u0006\u0004\bH\u0010CJ\u000f\u0010I\u001a\u00020+H\u0002¢\u0006\u0004\bI\u0010CJ\u000f\u0010J\u001a\u00020#H\u0002¢\u0006\u0004\bJ\u0010'J)\u0010N\u001a\u00020#2\u0006\u0010K\u001a\u00020\r2\b\u0010L\u001a\u0004\u0018\u00010\r2\u0006\u0010M\u001a\u00020\rH\u0016¢\u0006\u0004\bN\u0010OJ#\u0010Q\u001a\u00020#2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010P\u001a\u00020+¢\u0006\u0004\bQ\u0010.J\u0017\u0010T\u001a\u00020#2\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020#2\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\bV\u0010WJ#\u0010Y\u001a\u00020#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020:092\u0006\u0010X\u001a\u00020R¢\u0006\u0004\bY\u0010ZJ\u0015\u0010\\\u001a\u00020#2\u0006\u0010/\u001a\u00020[¢\u0006\u0004\b\\\u0010]J\u0015\u0010_\u001a\u00020#2\u0006\u0010^\u001a\u00020\r¢\u0006\u0004\b_\u0010`J\u0015\u0010b\u001a\u00020#2\u0006\u0010a\u001a\u00020+¢\u0006\u0004\bb\u0010cJ\u0015\u0010e\u001a\u00020#2\u0006\u0010/\u001a\u00020d¢\u0006\u0004\be\u0010fJ\u0015\u0010g\u001a\u00020#2\u0006\u0010a\u001a\u00020+¢\u0006\u0004\bg\u0010cJ\r\u0010h\u001a\u00020#¢\u0006\u0004\bh\u0010'J\r\u0010i\u001a\u00020+¢\u0006\u0004\bi\u0010CJ\r\u0010j\u001a\u00020+¢\u0006\u0004\bj\u0010CJ\r\u0010k\u001a\u00020+¢\u0006\u0004\bk\u0010CJ\r\u0010l\u001a\u00020+¢\u0006\u0004\bl\u0010CJ\r\u0010m\u001a\u00020+¢\u0006\u0004\bm\u0010CJ\r\u0010n\u001a\u00020+¢\u0006\u0004\bn\u0010CJ\u000f\u0010p\u001a\u0004\u0018\u00010o¢\u0006\u0004\bp\u0010qJ\u000f\u0010s\u001a\u0004\u0018\u00010r¢\u0006\u0004\bs\u0010tJ\r\u0010u\u001a\u00020+¢\u0006\u0004\bu\u0010CJ\r\u0010v\u001a\u00020+¢\u0006\u0004\bv\u0010CJQ\u0010\u007f\u001a\u00020#2\u0006\u0010w\u001a\u00020R2\n\b\u0002\u0010x\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010y\u001a\u0004\u0018\u00010R2!\u0010~\u001a\u001d\u0012\u0013\u0012\u00110{¢\u0006\f\b|\u0012\b\b}\u0012\u0004\b\b(~\u0012\u0004\u0012\u00020#0z¢\u0006\u0005\b\u007f\u0010\u0080\u0001J&\u0010\u0083\u0001\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0082\u0001\u001a\r\u0012\u0004\u0012\u00020\r\u0012\u0002\b\u00030\u0081\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0011\u0010\u0086\u0001\u001a\u00030\u0085\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0011\u0010\u0088\u0001\u001a\u00030\u0085\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0087\u0001J\u001a\u0010\u008a\u0001\u001a\u00020#2\u0007\u0010\u0089\u0001\u001a\u00020+H\u0000¢\u0006\u0005\b\u008a\u0001\u0010cJ+\u0010\u008e\u0001\u001a\u00020#2\u000b\b\u0002\u0010\u008b\u0001\u001a\u0004\u0018\u00010r2\f\b\u0002\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001JT\u0010\u0095\u0001\u001a\u00020+2\b\u0010\u0091\u0001\u001a\u00030\u0090\u00012\u0007\u0010\u0092\u0001\u001a\u00020R2\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00012!\u0010~\u001a\u001d\u0012\u0013\u0012\u00110{¢\u0006\f\b|\u0012\b\b}\u0012\u0004\b\b(~\u0012\u0004\u0012\u00020#0zH\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J$\u0010\u0099\u0001\u001a\u00020#2\u0006\u0010S\u001a\u00020R2\n\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J%\u0010\u009d\u0001\u001a\u00020#2\b\u0010\u0098\u0001\u001a\u00030\u009b\u00012\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\r¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001f\u0010 \u0001\u001a\u00020#2\r\u0010*\u001a\t\u0012\u0005\u0012\u00030\u009f\u00010(¢\u0006\u0006\b \u0001\u0010¡\u0001J$\u0010£\u0001\u001a\u00020#2\u0006\u0010S\u001a\u00020R2\n\u0010\u0098\u0001\u001a\u0005\u0018\u00010¢\u0001¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001a\u0010§\u0001\u001a\u00020#2\b\u0010¦\u0001\u001a\u00030¥\u0001¢\u0006\u0006\b§\u0001\u0010¨\u0001R\u001b\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R\u001b\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\u0010\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R\u001b\u0010\u0013\u001a\u00020\r8\u0006¢\u0006\u0010\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001R\u001b\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\u0010\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\u0010\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R1\u0010Ò\u0001\u001a\u00020+2\u0007\u0010Í\u0001\u001a\u00020+8F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0005\bÐ\u0001\u0010C\"\u0005\bÑ\u0001\u0010cR*\u0010Ú\u0001\u001a\u00030Ó\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R*\u0010â\u0001\u001a\u00030Û\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001\"\u0006\bà\u0001\u0010á\u0001R(\u0010è\u0001\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bã\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0005\bç\u0001\u0010UR!\u0010î\u0001\u001a\u00030é\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bê\u0001\u0010ë\u0001\u001a\u0006\bì\u0001\u0010í\u0001R*\u0010ô\u0001\u001a\u0004\u0018\u00010o8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bï\u0001\u0010ð\u0001\u001a\u0005\bñ\u0001\u0010q\"\u0006\bò\u0001\u0010ó\u0001R*\u0010ú\u0001\u001a\u0004\u0018\u00010r8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0005\b÷\u0001\u0010t\"\u0006\bø\u0001\u0010ù\u0001R,\u0010\u0081\u0002\u001a\u0005\u0018\u00010\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bû\u0001\u0010ü\u0001\u001a\u0006\bý\u0001\u0010þ\u0001\"\u0006\bÿ\u0001\u0010\u0080\u0002R*\u0010\u0085\u0002\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0082\u0002\u0010¾\u0001\u001a\u0006\b\u0083\u0002\u0010À\u0001\"\u0005\b\u0084\u0002\u0010`R,\u0010\u008d\u0002\u001a\u0005\u0018\u00010\u0086\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0087\u0002\u0010\u0088\u0002\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002\"\u0006\b\u008b\u0002\u0010\u008c\u0002R3\u0010\u0095\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008f\u00020\u008e\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0002\u0010Ï\u0001\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002\"\u0006\b\u0093\u0002\u0010\u0094\u0002R-\u0010\u009a\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u0096\u0002\u0010\u0097\u0002\u001a\u0005\b\u0098\u0002\u0010A\"\u0005\b\u0099\u0002\u0010%R$\u0010\u009d\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u001e8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u009b\u0002\u0010\u0097\u0002\u001a\u0005\b\u009c\u0002\u0010AR/\u0010£\u0002\u001a\u0012\u0012\u0005\u0012\u00030\u009b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\r0\u009e\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009f\u0002\u0010 \u0002\u001a\u0006\b¡\u0002\u0010¢\u0002R/\u0010©\u0002\u001a\u0012\u0012\u0004\u0012\u00020R\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00010¤\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¥\u0002\u0010¦\u0002\u001a\u0006\b§\u0002\u0010¨\u0002R/\u0010¬\u0002\u001a\u0012\u0012\u0004\u0012\u00020R\u0012\u0007\u0012\u0005\u0018\u00010¢\u00010¤\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bª\u0002\u0010¦\u0002\u001a\u0006\b«\u0002\u0010¨\u0002R/\u0010°\u0002\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u00ad\u0002\u0018\u00010(0\u008e\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b®\u0002\u0010Ï\u0001\u001a\u0006\b¯\u0002\u0010\u0092\u0002R/\u0010³\u0002\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u009f\u0001\u0018\u00010(0\u008e\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b±\u0002\u0010Ï\u0001\u001a\u0006\b²\u0002\u0010\u0092\u0002R/\u0010¶\u0002\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0007\u0012\u0005\u0018\u00010´\u00020¤\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0098\u0002\u0010¦\u0002\u001a\u0006\bµ\u0002\u0010¨\u0002R,\u0010½\u0002\u001a\u0005\u0018\u00010·\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bä\u0001\u0010¸\u0002\u001a\u0006\b¹\u0002\u0010º\u0002\"\u0006\b»\u0002\u0010¼\u0002R9\u0010Â\u0002\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u009e\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¾\u0002\u0010 \u0002\u001a\u0006\b¿\u0002\u0010¢\u0002\"\u0006\bÀ\u0002\u0010Á\u0002R!\u0010Ç\u0002\u001a\u00030Ã\u00028VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bÄ\u0002\u0010ë\u0001\u001a\u0006\bÅ\u0002\u0010Æ\u0002R\u001e\u0010Ë\u0002\u001a\u00020+8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\bÈ\u0002\u0010É\u0002\u001a\u0005\bÊ\u0002\u0010CR\u001e\u0010Î\u0002\u001a\u00020+8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\bÌ\u0002\u0010É\u0002\u001a\u0005\bÍ\u0002\u0010CR\u001e\u0010Ñ\u0002\u001a\u00020+8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\bÏ\u0002\u0010É\u0002\u001a\u0005\bÐ\u0002\u0010CR\u001e\u0010Ô\u0002\u001a\u00020+8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\bÒ\u0002\u0010É\u0002\u001a\u0005\bÓ\u0002\u0010CR\u001e\u0010Ö\u0002\u001a\u00020+8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\bÕ\u0002\u0010É\u0002\u001a\u0005\bÏ\u0002\u0010CR\u001e\u0010Ø\u0002\u001a\u00020+8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b×\u0002\u0010É\u0002\u001a\u0005\bÒ\u0002\u0010CR \u0010Þ\u0002\u001a\u00030Ù\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÚ\u0002\u0010Û\u0002\u001a\u0006\bÜ\u0002\u0010Ý\u0002R*\u0010å\u0002\u001a\u00030ß\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bà\u0002\u0010á\u0002\u001a\u0006\b\u0090\u0002\u0010â\u0002\"\u0006\bã\u0002\u0010ä\u0002R\u001e\u0010è\u0002\u001a\u00020+8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\bæ\u0002\u0010É\u0002\u001a\u0005\bç\u0002\u0010CR9\u0010ï\u0002\u001a\u0005\u0018\u00010é\u00022\n\u0010Í\u0001\u001a\u0005\u0018\u00010é\u00028F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bê\u0002\u0010Ï\u0001\u001a\u0006\bë\u0002\u0010ì\u0002\"\u0006\bí\u0002\u0010î\u0002R9\u0010ö\u0002\u001a\u0005\u0018\u00010ð\u00022\n\u0010Í\u0001\u001a\u0005\u0018\u00010ð\u00028F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bñ\u0002\u0010Ï\u0001\u001a\u0006\bò\u0002\u0010ó\u0002\"\u0006\bô\u0002\u0010õ\u0002R9\u0010ý\u0002\u001a\u0005\u0018\u00010÷\u00022\n\u0010Í\u0001\u001a\u0005\u0018\u00010÷\u00028F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bø\u0002\u0010Ï\u0001\u001a\u0006\bù\u0002\u0010ú\u0002\"\u0006\bû\u0002\u0010ü\u0002R?\u0010\u0082\u0003\u001a\t\u0012\u0005\u0012\u00030þ\u0002092\u000e\u0010Í\u0001\u001a\t\u0012\u0005\u0012\u00030þ\u0002098F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\bÿ\u0002\u0010Ï\u0001\u001a\u0005\b\u0080\u0003\u0010A\"\u0005\b\u0081\u0003\u0010%R6\u0010\u0087\u0003\u001a\u0004\u0018\u00010d2\t\u0010Í\u0001\u001a\u0004\u0018\u00010d8F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\b\u0083\u0003\u0010Ï\u0001\u001a\u0006\b\u0084\u0003\u0010\u0085\u0003\"\u0005\b\u0086\u0003\u0010fR6\u0010\u008b\u0003\u001a\u0004\u0018\u00010[2\t\u0010Í\u0001\u001a\u0004\u0018\u00010[8F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\bÉ\u0002\u0010Ï\u0001\u001a\u0006\b\u0088\u0003\u0010\u0089\u0003\"\u0005\b\u008a\u0003\u0010]R#\u0010\u0091\u0003\u001a\t\u0012\u0004\u0012\u00020\u001f0\u008c\u00038\u0006¢\u0006\u0010\n\u0006\b\u008d\u0003\u0010\u008e\u0003\u001a\u0006\b\u008f\u0003\u0010\u0090\u0003R\u001c\u0010\u0095\u0003\u001a\u0005\u0018\u00010\u0092\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0003\u0010\u0094\u0003R1\u0010\u0099\u0003\u001a\u00020+2\u0007\u0010Í\u0001\u001a\u00020+8F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\b\u0096\u0003\u0010Ï\u0001\u001a\u0005\b\u0097\u0003\u0010C\"\u0005\b\u0098\u0003\u0010cR1\u0010\u009d\u0003\u001a\u00020+2\u0007\u0010Í\u0001\u001a\u00020+8F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\b\u009a\u0003\u0010Ï\u0001\u001a\u0005\b\u009b\u0003\u0010C\"\u0005\b\u009c\u0003\u0010cR'\u0010¡\u0003\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u009e\u0003\u0010É\u0002\u001a\u0005\b\u009f\u0003\u0010C\"\u0005\b \u0003\u0010cR9\u0010¨\u0003\u001a\u0005\u0018\u00010¢\u00032\n\u0010Í\u0001\u001a\u0005\u0018\u00010¢\u00038F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b£\u0003\u0010Ï\u0001\u001a\u0006\b¤\u0003\u0010¥\u0003\"\u0006\b¦\u0003\u0010§\u0003R-\u0010¬\u0003\u001a\b\u0012\u0004\u0012\u00020:098\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b©\u0003\u0010\u0097\u0002\u001a\u0005\bª\u0003\u0010A\"\u0005\b«\u0003\u0010%R,\u0010´\u0003\u001a\u0005\u0018\u00010\u00ad\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b®\u0003\u0010¯\u0003\u001a\u0006\b°\u0003\u0010±\u0003\"\u0006\b²\u0003\u0010³\u0003R9\u0010»\u0003\u001a\u0005\u0018\u00010µ\u00032\n\u0010Í\u0001\u001a\u0005\u0018\u00010µ\u00038F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b¶\u0003\u0010Ï\u0001\u001a\u0006\b·\u0003\u0010¸\u0003\"\u0006\b¹\u0003\u0010º\u0003R'\u0010¿\u0003\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¼\u0003\u0010É\u0002\u001a\u0005\b½\u0003\u0010C\"\u0005\b¾\u0003\u0010cR*\u0010Æ\u0003\u001a\u00030À\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÁ\u0003\u0010Â\u0003\u001a\u0006\bª\u0002\u0010Ã\u0003\"\u0006\bÄ\u0003\u0010Å\u0003R\u0018\u0010X\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0003\u0010ä\u0001R2\u0010Ë\u0003\u001a\u00020R2\u0007\u0010Í\u0001\u001a\u00020R8F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\bÈ\u0003\u0010Ï\u0001\u001a\u0006\bÉ\u0003\u0010æ\u0001\"\u0005\bÊ\u0003\u0010UR?\u0010Ð\u0003\u001a\t\u0012\u0005\u0012\u00030Ì\u0003092\u000e\u0010Í\u0001\u001a\t\u0012\u0005\u0012\u00030Ì\u0003098F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\bÍ\u0003\u0010Ï\u0001\u001a\u0005\bÎ\u0003\u0010A\"\u0005\bÏ\u0003\u0010%R\u0016\u0010Ò\u0003\u001a\u00020+8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0003\u0010C¨\u0006Õ\u0003"}, m122960d2 = {"Lcd2/x0;", "Landroidx/lifecycle/d1;", "Lcd2/f1;", "Lcd2/l1;", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lae2/j1;", "mapViewModel", "Ltz2/o;", "experimentProvider", "Lmd0/ck1;", "identityInput", "", "", "cachedShortlist", "Lcd2/q;", "config", "Ltz2/v;", "tracking", "loadingMessage", "Lvj0/d;", "signalProvider", "Luz2/n;", "sharedUIRepo", "Ltj0/c0;", "rumTrackable", "Ltz2/u;", "telemetryProvider", "<init>", "(Lmd0/xx1;Lae2/j1;Ltz2/o;Lmd0/ck1;Ljava/util/Set;Lcd2/q;Ltz2/v;Ljava/lang/String;Lvj0/d;Luz2/n;Ltj0/c0;Ltz2/u;)V", "", "Lcd2/n1;", "properties", "w3", "(Ljava/util/List;)Ljava/util/List;", "", "n5", "(Ljava/util/List;)V", "h4", "()V", "Luz2/d;", "Liv/b$f;", "result", "", "isPaginationCall", "Y4", "(Luz2/d;Z)V", "data", "g4", "(Liv/b$f;)V", "clear", "Ls30/o4;", "externalUpdatedTrip", "Lcd2/k;", "cardData", "e4", "(Ls30/o4;Lcd2/k;)Z", "", "Liv/b$f0;", "t3", "newValues", "s3", "r3", "Luz2/b;", "I3", "()Ljava/util/List;", "p4", "()Z", "d5", "k4", "m4", "l4", "w4", "i4", "u3", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "f2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "isPagination", "f4", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "remove", "(I)V", "q3", "(Ls30/o4;)V", "previousLodgingListCount", "v3", "(Ljava/util/List;I)V", "Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuActionsData;", "t5", "(Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuActionsData;)V", "bannerName", "x4", "(Ljava/lang/String;)V", "show", "s5", "(Z)V", "Lcd2/r1;", "q5", "(Lcd2/r1;)V", "r5", "o5", "q4", "isAuthenticated", "a5", "e5", "b5", "Z4", "Lmd0/lw2;", "M3", "()Lmd0/lw2;", "Lmd0/ge3;", "getShoppingSearchCriteriaInput", "()Lmd0/ge3;", "r4", "c5", "idx", "lob", "listSize", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "h5", "(ILmd0/xx1;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "c4", "(Ljava/util/Map;)Ljava/lang/String;", "Lcd2/g3;", "K3", "()Lcd2/g3;", "y3", "value", "m5", "searchCriteriaInput", "Lmd0/ty2;", "productSearchCriteriaInput", "p5", "(Lmd0/ge3;Lmd0/ty2;)V", "Lmd0/u40;", "context", "lastVisibleIndexOfPropertyList", "Lmd0/cm3;", "sponsoredContentProductType", "k0", "(Lmd0/u40;ILmd0/cm3;Lkotlin/jvm/functions/Function1;)Z", "Lz20/k;", ReqResponseLog.KEY_RESPONSE, "j5", "(ILz20/k;)V", "", ReqResponseLog.KEY_TRACE_ID, "updateTraceIdsMap", "(Ljava/lang/Object;Ljava/lang/String;)V", "Lx20/f$d;", "l5", "(Luz2/d;)V", "Lz20/d2;", "k5", "(ILz20/d2;)V", "Ltj0/x;", "event", "g5", "(Ltj0/x;)V", "d", "Lmd0/xx1;", "F3", "()Lmd0/xx1;", "e", "Lae2/j1;", PhoneLaunchActivity.TAG, "Ltz2/o;", "g", "Lmd0/ck1;", "h", "Ljava/util/Set;", "i", "Lcd2/q;", "A3", "()Lcd2/q;", "j", "Ltz2/v;", "getTracking", "()Ltz2/v;", "k", "Ljava/lang/String;", "H3", "()Ljava/lang/String;", "l", "Lvj0/d;", "getSignalProvider", "()Lvj0/d;", "m", "Luz2/n;", "V3", "()Luz2/n;", "n", "Ltj0/c0;", "o", "Ltz2/u;", "<set-?>", "p", "Ln0/i1;", "s4", "L4", "isRegionBlocked", "Lge2/c0;", "q", "Lge2/c0;", "z3", "()Lge2/c0;", "z4", "(Lge2/c0;)V", "compareViewModel", "Lmd2/b;", "r", "Lmd2/b;", "C3", "()Lmd2/b;", "B4", "(Lmd2/b;)V", "exploreViewModel", "s", "I", "E3", "()I", "E4", "lastVisibleItem", "Lcd2/q1;", "t", "Lkotlin/Lazy;", "U3", "()Lcd2/q1;", "searchResultsLogger", "u", "Lmd0/lw2;", "N3", "H4", "(Lmd0/lw2;)V", "primaryPropertyCriteriaInput", Defaults.ABLY_VERSION_PARAM, "Lmd0/ge3;", "getSecondaryShoppingSearchCriteria", "P4", "(Lmd0/ge3;)V", "secondaryShoppingSearchCriteria", "w", "Lmd0/ty2;", "O3", "()Lmd0/ty2;", "I4", "(Lmd0/ty2;)V", "productShoppingCriteriaInput", "x", "getSessionId", "Q4", "sessionId", "Ltv2/f0$a;", "y", "Ltv2/f0$a;", "T3", "()Ltv2/f0$a;", "M4", "(Ltv2/f0$a;)V", "saveSheetData", "Ln0/i1;", "Lmd0/mm;", "z", "x3", "()Ln0/i1;", "setAuthenticationState", "(Ln0/i1;)V", "authenticationState", "A", "Ljava/util/List;", "H", "setImpressionURLs", "impressionURLs", "B", "R1", "referrerIds", "", "C", "Ljava/util/Map;", "getTraceIdsMap", "()Ljava/util/Map;", "traceIdsMap", "Ly0/x;", "D", "Ly0/x;", "A1", "()Ly0/x;", "lodgingBRLResponseMap", "E", "n0", "lodgingDEGResponseMap", "Lfo/d$b;", "F", "G1", "travelAdsCarouselData", "G", "o2", "fbcData", "Lz20/x;", "p0", "carBrlDataMap", "Lcd2/f3;", "Lcd2/f3;", "Z3", "()Lcd2/f3;", "U4", "(Lcd2/f3;)V", "sponsoredPropertiesCarouselData", "J", "S3", "setResultListingCarDataMap", "(Ljava/util/Map;)V", "resultListingCarDataMap", "Lxe2/n;", "K", "m3", "()Lxe2/n;", "sponsoredContentLazyFetchManager", "L", "Z", "v4", "isVrboVariantDRLEnabled", "M", "u4", "isVrboVariantDEGEnabled", "N", "X3", "shouldRefreshSponsoredContent", "O", "j4", "isCarsUniversalBrlVariantEnabled", "P", "isMeSoViewabilityCriteriaEnabled", "Q", "isFbcSrpClickRefactoringEnabled", "Lpz2/d;", "R", "Lpz2/d;", "r0", "()Lpz2/d;", "mesoCarsLazyLoadExperiment", "Lxe2/a;", "S", "Lxe2/a;", "()Lxe2/a;", "c1", "(Lxe2/a;)V", "travelAdsCarouselLoadingState", "T", "o4", "isFromPackages", "Lcd2/l3;", "U", "d4", "()Lcd2/l3;", "X4", "(Lcd2/l3;)V", "welcomeMessageData", "Lcd2/o;", "V", "L3", "()Lcd2/o;", "G4", "(Lcd2/o;)V", "paginationData", "Lcd2/m1;", "W", "Q3", "()Lcd2/m1;", "J4", "(Lcd2/m1;)V", "propertyResultsSummary", "Liv/b$o0;", "X", "getShoppingSearchListingHeader", "S4", "shoppingSearchListingHeader", "Y", "W3", "()Lcd2/r1;", "R4", "shoppingJoinListActionsData", "a4", "()Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuActionsData;", "V4", "threeDotsMenuActionsData", "Ly0/v;", "u0", "Ly0/v;", "P3", "()Ly0/v;", "propertiesList", "Lcd2/n1$d;", "v0", "Lcd2/n1$d;", "maxSavingsAttachBanner", "w0", "G3", "setLoading", IdentifiersLandingPage.TEST_TAG_LOADING, "x0", "n4", "C4", "isFirstSearch", "y0", "getScrolling", "O4", "scrolling", "Lcd2/j1$l;", "z0", "B3", "()Lcd2/j1$l;", "A4", "(Lcd2/j1$l;)V", TelemetryTags.FLIGHT_LISTINGS_ERROR_STATE_FIELD, "A0", "getPreFetchPropertiesFirstInstallment", "setPreFetchPropertiesFirstInstallment", "preFetchPropertiesFirstInstallment", "Lmd0/w23;", "B0", "Lmd0/w23;", "R3", "()Lmd0/w23;", "K4", "(Lmd0/w23;)V", "propertySearchCriteria", "Liv/b$y;", "C0", "J3", "()Liv/b$y;", "F4", "(Liv/b$y;)V", "packageProductCardData", "D0", "Y3", "T4", "shouldShowInterstitialAd", "Lcd2/u0;", "E0", "Lcd2/u0;", "()Lcd2/u0;", "N4", "(Lcd2/u0;)V", "scrollTracking", "F0", "G0", "D3", "D4", "indexOfFirstLodgingCard", "Liv/b$r0;", "H0", "b4", "W4", "tnlFields", "t4", "isSplitViewEnabled", "I0", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd2.x0 */
/* loaded from: classes19.dex */
public final class C7976x0 extends AbstractC4086d1 implements InterfaceC7898f1, InterfaceC7928l1 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public List<String> impressionURLs;

    /* renamed from: A0, reason: from kotlin metadata */
    @NotNull
    public List<PropertySearchQuery.PropertySearchListing> preFetchPropertiesFirstInstallment;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final List<String> referrerIds;

    /* renamed from: B0, reason: from kotlin metadata */
    public PropertySearchCriteriaInput propertySearchCriteria;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Map<Object, String> traceIdsMap;

    /* renamed from: C0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 packageProductCardData;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateMap<Integer, BrandResultListing> lodgingBRLResponseMap;

    /* renamed from: D0, reason: from kotlin metadata */
    public boolean shouldShowInterstitialAd;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateMap<Integer, SponsoredContentImageGallery> lodgingDEGResponseMap;

    /* renamed from: E0, reason: from kotlin metadata */
    @NotNull
    public LodgingPropertyListingScrollTracking scrollTracking;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data>> travelAdsCarouselData;

    /* renamed from: F0, reason: from kotlin metadata */
    public int previousLodgingListCount;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<AbstractC76863d<MultiListingAdQuery.Data>> fbcData;

    /* renamed from: G0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 indexOfFirstLodgingCard;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateMap<String, BrandResultsListingCarsAdFragment> carBrlDataMap;

    /* renamed from: H0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 tnlFields;

    /* renamed from: I, reason: from kotlin metadata */
    public SponsoredContentCarouselLodgingData sponsoredPropertiesCarouselData;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public Map<String, SponsoredContentLodgingData> resultListingCarDataMap;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public final Lazy sponsoredContentLazyFetchManager;

    /* renamed from: L, reason: from kotlin metadata */
    public final boolean isVrboVariantDRLEnabled;

    /* renamed from: M, reason: from kotlin metadata */
    public final boolean isVrboVariantDEGEnabled;

    /* renamed from: N, reason: from kotlin metadata */
    public final boolean shouldRefreshSponsoredContent;

    /* renamed from: O, reason: from kotlin metadata */
    public final boolean isCarsUniversalBrlVariantEnabled;

    /* renamed from: P, reason: from kotlin metadata */
    public final boolean isMeSoViewabilityCriteriaEnabled;

    /* renamed from: Q, reason: from kotlin metadata */
    public final boolean isFbcSrpClickRefactoringEnabled;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC61717d mesoCarsLazyLoadExperiment;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public EnumC82592a travelAdsCarouselLoadingState;

    /* renamed from: T, reason: from kotlin metadata */
    public final boolean isFromPackages;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 welcomeMessageData;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 paginationData;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 propertyResultsSummary;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 shoppingSearchListingHeader;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 shoppingJoinListActionsData;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 threeDotsMenuActionsData;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0709j1 mapViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: g, reason: from kotlin metadata */
    public final IdentityInput identityInput;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Set<String> cachedShortlist;

    /* renamed from: i, reason: from kotlin metadata */
    public final InterfaceC7947q config;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String loadingMessage;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: m, reason: from kotlin metadata */
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: n, reason: from kotlin metadata */
    public final InterfaceC72640c0 rumTrackable;

    /* renamed from: o, reason: from kotlin metadata */
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isRegionBlocked;

    /* renamed from: q, reason: from kotlin metadata */
    public C29729c0 compareViewModel;

    /* renamed from: r, reason: from kotlin metadata */
    public C52041b exploreViewModel;

    /* renamed from: s, reason: from kotlin metadata */
    public int lastVisibleItem;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy searchResultsLogger;

    /* renamed from: u, reason: from kotlin metadata */
    public PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput;

    /* renamed from: u0, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<AbstractC7937n1> propertiesList;

    /* renamed from: v, reason: from kotlin metadata */
    public ShoppingSearchCriteriaInput secondaryShoppingSearchCriteria;

    /* renamed from: v0, reason: from kotlin metadata */
    public AbstractC7937n1.d maxSavingsAttachBanner;

    /* renamed from: w, reason: from kotlin metadata */
    public ProductShoppingCriteriaInput productShoppingCriteriaInput;

    /* renamed from: w0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 loading;

    /* renamed from: x, reason: from kotlin metadata */
    public String sessionId;

    /* renamed from: x0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isFirstSearch;

    /* renamed from: y, reason: from kotlin metadata */
    public C74237f0.Payload saveSheetData;

    /* renamed from: y0, reason: from kotlin metadata */
    public boolean scrolling;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<EnumC49272mm> authenticationState;

    /* renamed from: z0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 errorState;

    /* compiled from: LodgingPropertyViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.x0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40963a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f40964b;

        static {
            int[] iArr = new int[cm3.values().length];
            try {
                iArr[cm3.f189274n.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[cm3.f189272l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[cm3.f189269i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[cm3.f189275o.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f40963a = iArr;
            int[] iArr2 = new int[xx1.values().length];
            try {
                iArr2[xx1.f206408l.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[xx1.f206404h.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f40964b = iArr2;
        }
    }

    /* compiled from: LodgingPropertyViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.LodgingPropertyViewModel$loadSponsoredAdsContent$1", m123675f = "LodgingPropertyViewModel.kt", m123676l = {881, 889, 897}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: cd2.x0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f40965d;

        /* renamed from: e */
        public Object f40966e;

        /* renamed from: f */
        public Object f40967f;

        /* renamed from: g */
        public Object f40968g;

        /* renamed from: h */
        public int f40969h;

        /* renamed from: i */
        public int f40970i;

        /* renamed from: j */
        public final /* synthetic */ cm3 f40971j;

        /* renamed from: k */
        public final /* synthetic */ C7976x0 f40972k;

        /* renamed from: l */
        public final /* synthetic */ ContextInput f40973l;

        /* renamed from: m */
        public final /* synthetic */ int f40974m;

        /* renamed from: n */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f40975n;

        /* compiled from: LodgingPropertyViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: cd2.x0$c$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f40976a;

            static {
                int[] iArr = new int[cm3.values().length];
                try {
                    iArr[cm3.f189272l.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[cm3.f189274n.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[cm3.f189275o.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f40976a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(cm3 cm3Var, C7976x0 c7976x0, ContextInput contextInput, int i14, Function1<? super AbstractC7918j1, Unit> function1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f40971j = cm3Var;
            this.f40972k = c7976x0;
            this.f40973l = contextInput;
            this.f40974m = i14;
            this.f40975n = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f40971j, this.f40972k, this.f40973l, this.f40974m, this.f40975n, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0096, code lost:
        
            if (r2.m260959w(r1, r2, r3, r4, r5, r12) == r7) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
        
            r0 = r4;
            r2 = r6;
            r4 = r3;
            r3 = r1;
            r1 = r11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00be, code lost:
        
            if (r0.m260958v(r1, r2, r3, r4, r12) == r7) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00db, code lost:
        
            if (r0.m260957u(r1, r2, r3, r4, r12) == r7) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00dd, code lost:
        
            return r7;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0099 -> B:27:0x009e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 225
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: cd2.C7976x0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C7976x0(@NotNull xx1 lineOfBusiness, @NotNull C0709j1 mapViewModel, @NotNull AbstractC74583o experimentProvider, IdentityInput identityInput, @NotNull Set<String> cachedShortlist, InterfaceC7947q interfaceC7947q, @NotNull InterfaceC74590v tracking, @NotNull String loadingMessage, @NotNull InterfaceC77835d signalProvider, InterfaceC76873n interfaceC76873n, InterfaceC72640c0 interfaceC72640c0, InterfaceC74589u interfaceC74589u) {
        AbstractC46506w0<EnumC49272mm> abstractC46506w0M148362a;
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(mapViewModel, "mapViewModel");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(cachedShortlist, "cachedShortlist");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(loadingMessage, "loadingMessage");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        this.lineOfBusiness = lineOfBusiness;
        this.mapViewModel = mapViewModel;
        this.experimentProvider = experimentProvider;
        this.identityInput = identityInput;
        this.cachedShortlist = cachedShortlist;
        this.config = interfaceC7947q;
        this.tracking = tracking;
        this.loadingMessage = loadingMessage;
        this.signalProvider = signalProvider;
        this.sharedUIRepo = interfaceC76873n;
        this.rumTrackable = interfaceC72640c0;
        this.telemetryProvider = interfaceC74589u;
        Boolean bool = Boolean.FALSE;
        this.isRegionBlocked = C53513x2.m167685f(bool, null, 2, null);
        this.searchResultsLogger = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: cd2.v0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7976x0.m32805y4(this.f40880d);
            }
        });
        this.authenticationState = C53513x2.m167685f((identityInput == null || (abstractC46506w0M148362a = identityInput.m148362a()) == null) ? null : abstractC46506w0M148362a.m146515a(), null, 2, null);
        this.impressionURLs = new ArrayList();
        this.referrerIds = new ArrayList();
        this.traceIdsMap = new LinkedHashMap();
        this.lodgingBRLResponseMap = C53493s2.m167621h();
        this.lodgingDEGResponseMap = C53493s2.m167621h();
        this.travelAdsCarouselData = C53513x2.m167685f(null, null, 2, null);
        this.fbcData = C53513x2.m167685f(null, null, 2, null);
        this.carBrlDataMap = C53493s2.m167621h();
        this.resultListingCarDataMap = new LinkedHashMap();
        this.sponsoredContentLazyFetchManager = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: cd2.w0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7976x0.m32801f5(this.f40896d);
            }
        });
        this.isVrboVariantDRLEnabled = !experimentProvider.resolveExperimentAndLog(EnumC78671a.f322519g2.getId()).isControl();
        this.isVrboVariantDEGEnabled = !experimentProvider.resolveExperimentAndLog(EnumC78671a.f322523h2.getId()).isControl();
        this.shouldRefreshSponsoredContent = experimentProvider.resolveExperimentAndLog(EnumC78671a.f322445Q3.getId()).isVariant1();
        this.isCarsUniversalBrlVariantEnabled = experimentProvider.resolveExperimentAndLog(EnumC78671a.f322455S3.getId()).isVariant1();
        this.isMeSoViewabilityCriteriaEnabled = !experimentProvider.resolveExperiment(EnumC78671a.f322475W3.getId()).isControl();
        this.isFbcSrpClickRefactoringEnabled = !experimentProvider.resolveExperiment(EnumC78671a.f322485Y3.getId()).isControl();
        this.mesoCarsLazyLoadExperiment = experimentProvider.resolveExperimentAndLog(EnumC78671a.f322450R3.getId());
        this.travelAdsCarouselLoadingState = EnumC82592a.f340905d;
        this.isFromPackages = m32892r4();
        this.welcomeMessageData = C53513x2.m167685f(null, null, 2, null);
        this.paginationData = C53513x2.m167685f(null, null, 2, null);
        this.propertyResultsSummary = C53513x2.m167685f(null, null, 2, null);
        this.shoppingSearchListingHeader = C53513x2.m167685f(C41063f.m123527n(), null, 2, null);
        this.shoppingJoinListActionsData = C53513x2.m167685f(null, null, 2, null);
        this.threeDotsMenuActionsData = C53513x2.m167685f(null, null, 2, null);
        this.propertiesList = C53493s2.m167619f();
        this.loading = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        this.isFirstSearch = C53513x2.m167685f(bool, null, 2, null);
        this.errorState = C53513x2.m167685f(null, null, 2, null);
        this.preFetchPropertiesFirstInstallment = C41063f.m123527n();
        this.packageProductCardData = C53513x2.m167685f(null, null, 2, null);
        this.scrollTracking = new LodgingPropertyListingScrollTracking(false, 0, 0, null, 15, null);
        this.indexOfFirstLodgingCard = C53513x2.m167685f(-1, null, 2, null);
        this.tnlFields = C53513x2.m167685f(C41063f.m123527n(), null, 2, null);
        boolean zIsVariant1 = false;
        if (this.compareViewModel == null) {
            m32910z4(new C29729c0(false, tracking, signalProvider, experimentProvider));
        }
        if (this.exploreViewModel == null) {
            m32809B4(new C52041b());
        }
        if (getIsFromPackages()) {
            zIsVariant1 = experimentProvider.resolveExperimentAndLog(EnumC78671a.f322480X3.getId()).isVariant1();
        } else if (lineOfBusiness == xx1.f206404h) {
            zIsVariant1 = experimentProvider.resolveExperimentAndLog(EnumC78671a.f322470V3.getId()).isVariant1();
        }
        this.shouldShowInterstitialAd = zIsVariant1;
    }

    private final void clear() {
        this.previousLodgingListCount = 0;
        this.propertiesList.clear();
        m32909z3().m88687v3();
        m32810C3().clear();
        m32846U3().m32679b();
        m32811C4(true);
        m32825J4(null);
        m32900u3();
    }

    /* renamed from: f5 */
    public static final C82618n m32801f5(C7976x0 c7976x0) {
        return new C82618n(c7976x0.experimentProvider);
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m32802i5(C7976x0 c7976x0, int i14, xx1 xx1Var, Integer num, Function1 function1, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            xx1Var = null;
        }
        if ((i15 & 4) != 0) {
            num = null;
        }
        c7976x0.m32872h5(i14, xx1Var, num, function1);
    }

    /* renamed from: y4 */
    public static final C7949q1 m32805y4(C7976x0 c7976x0) {
        return new C7949q1(c7976x0.experimentProvider, c7976x0.telemetryProvider);
    }

    @Override // cd2.InterfaceC7898f1
    @NotNull
    /* renamed from: A1 */
    public SnapshotStateMap<Integer, BrandResultListing> mo32434A1() {
        return this.lodgingBRLResponseMap;
    }

    /* renamed from: A3, reason: from getter */
    public final InterfaceC7947q getConfig() {
        return this.config;
    }

    /* renamed from: A4 */
    public final void m32807A4(AbstractC7918j1.l lVar) {
        this.errorState.setValue(lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B3 */
    public final AbstractC7918j1.l m32808B3() {
        return (AbstractC7918j1.l) this.errorState.getValue();
    }

    /* renamed from: B4 */
    public final void m32809B4(@NotNull C52041b c52041b) {
        Intrinsics.checkNotNullParameter(c52041b, "<set-?>");
        this.exploreViewModel = c52041b;
    }

    @NotNull
    /* renamed from: C3 */
    public final C52041b m32810C3() {
        C52041b c52041b = this.exploreViewModel;
        if (c52041b != null) {
            return c52041b;
        }
        Intrinsics.m123828w("exploreViewModel");
        return null;
    }

    /* renamed from: C4 */
    public final void m32811C4(boolean z14) {
        this.isFirstSearch.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D3 */
    public final int m32812D3() {
        return ((Number) this.indexOfFirstLodgingCard.getValue()).intValue();
    }

    /* renamed from: D4 */
    public final void m32813D4(int i14) {
        this.indexOfFirstLodgingCard.setValue(Integer.valueOf(i14));
    }

    @Override // cd2.InterfaceC7898f1
    @NotNull
    /* renamed from: E, reason: from getter */
    public LodgingPropertyListingScrollTracking getScrollTracking() {
        return this.scrollTracking;
    }

    /* renamed from: E3, reason: from getter */
    public final int getLastVisibleItem() {
        return this.lastVisibleItem;
    }

    /* renamed from: E4 */
    public final void m32815E4(int i14) {
        this.lastVisibleItem = i14;
    }

    @NotNull
    /* renamed from: F3, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    /* renamed from: F4 */
    public final void m32817F4(PropertySearchQuery.PackageProductCard packageProductCard) {
        this.packageProductCardData.setValue(packageProductCard);
    }

    @Override // cd2.InterfaceC7898f1
    @NotNull
    /* renamed from: G1 */
    public InterfaceC53449i1<AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data>> mo32436G1() {
        return this.travelAdsCarouselData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: G3 */
    public final boolean m32818G3() {
        return ((Boolean) this.loading.getValue()).booleanValue();
    }

    /* renamed from: G4 */
    public final void m32819G4(LodgingPaginationData lodgingPaginationData) {
        this.paginationData.setValue(lodgingPaginationData);
    }

    @Override // cd2.InterfaceC7898f1
    @NotNull
    /* renamed from: H */
    public List<String> mo32437H() {
        return this.impressionURLs;
    }

    @NotNull
    /* renamed from: H3, reason: from getter */
    public final String getLoadingMessage() {
        return this.loadingMessage;
    }

    /* renamed from: H4 */
    public final void m32821H4(PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput) {
        this.primaryPropertyCriteriaInput = primaryPropertyCriteriaInput;
    }

    /* renamed from: I3 */
    public final List<EGError> m32822I3() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("name", "PropertySearchNoResultsEvent");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("event", linkedHashMap);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put(GraphQLAction.JSON_PROPERTY_EXTENSIONS, linkedHashMap2);
        return C41062e.m123518e(new EGError("", C41063f.m123527n(), linkedHashMap3));
    }

    /* renamed from: I4 */
    public final void m32823I4(ProductShoppingCriteriaInput productShoppingCriteriaInput) {
        this.productShoppingCriteriaInput = productShoppingCriteriaInput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J3 */
    public final PropertySearchQuery.PackageProductCard m32824J3() {
        return (PropertySearchQuery.PackageProductCard) this.packageProductCardData.getValue();
    }

    /* renamed from: J4 */
    public final void m32825J4(PropertyResultsSummaryData propertyResultsSummaryData) {
        this.propertyResultsSummary.setValue(propertyResultsSummaryData);
    }

    @NotNull
    /* renamed from: K3 */
    public final SponsoredContentLodgingData m32826K3() {
        return new SponsoredContentLodgingData(null, "INT", null, "App.Packages.FH.Hotels.Search", null, null, 0, 117, null);
    }

    /* renamed from: K4 */
    public final void m32827K4(PropertySearchCriteriaInput propertySearchCriteriaInput) {
        this.propertySearchCriteria = propertySearchCriteriaInput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L3 */
    public final LodgingPaginationData m32828L3() {
        return (LodgingPaginationData) this.paginationData.getValue();
    }

    /* renamed from: L4 */
    public final void m32829L4(boolean z14) {
        this.isRegionBlocked.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: M3, reason: from getter */
    public final PrimaryPropertyCriteriaInput getPrimaryPropertyCriteriaInput() {
        return this.primaryPropertyCriteriaInput;
    }

    /* renamed from: M4 */
    public final void m32831M4(C74237f0.Payload payload) {
        this.saveSheetData = payload;
    }

    @Override // cd2.InterfaceC7898f1
    /* renamed from: N, reason: from getter */
    public boolean getIsMeSoViewabilityCriteriaEnabled() {
        return this.isMeSoViewabilityCriteriaEnabled;
    }

    /* renamed from: N3 */
    public final PrimaryPropertyCriteriaInput m32832N3() {
        return this.primaryPropertyCriteriaInput;
    }

    /* renamed from: N4 */
    public void m32833N4(@NotNull LodgingPropertyListingScrollTracking lodgingPropertyListingScrollTracking) {
        Intrinsics.checkNotNullParameter(lodgingPropertyListingScrollTracking, "<set-?>");
        this.scrollTracking = lodgingPropertyListingScrollTracking;
    }

    @Override // cd2.InterfaceC7898f1
    /* renamed from: O, reason: from getter */
    public boolean getIsFbcSrpClickRefactoringEnabled() {
        return this.isFbcSrpClickRefactoringEnabled;
    }

    /* renamed from: O3, reason: from getter */
    public final ProductShoppingCriteriaInput getProductShoppingCriteriaInput() {
        return this.productShoppingCriteriaInput;
    }

    /* renamed from: O4 */
    public final void m32835O4(boolean z14) {
        this.scrolling = z14;
    }

    @NotNull
    /* renamed from: P3 */
    public final SnapshotStateList<AbstractC7937n1> m32836P3() {
        return this.propertiesList;
    }

    /* renamed from: P4 */
    public final void m32837P4(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        this.secondaryShoppingSearchCriteria = shoppingSearchCriteriaInput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q3 */
    public final PropertyResultsSummaryData m32838Q3() {
        return (PropertyResultsSummaryData) this.propertyResultsSummary.getValue();
    }

    /* renamed from: Q4 */
    public final void m32839Q4(String str) {
        this.sessionId = str;
    }

    @Override // cd2.InterfaceC7898f1
    @NotNull
    /* renamed from: R1 */
    public List<String> mo32440R1() {
        return this.referrerIds;
    }

    /* renamed from: R3, reason: from getter */
    public final PropertySearchCriteriaInput getPropertySearchCriteria() {
        return this.propertySearchCriteria;
    }

    /* renamed from: R4 */
    public final void m32841R4(ShoppingJoinListActionsData shoppingJoinListActionsData) {
        this.shoppingJoinListActionsData.setValue(shoppingJoinListActionsData);
    }

    @NotNull
    /* renamed from: S3 */
    public Map<String, SponsoredContentLodgingData> m32842S3() {
        return this.resultListingCarDataMap;
    }

    /* renamed from: S4 */
    public final void m32843S4(@NotNull List<PropertySearchQuery.ShoppingSearchListingHeader> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.shoppingSearchListingHeader.setValue(list);
    }

    /* renamed from: T3, reason: from getter */
    public final C74237f0.Payload getSaveSheetData() {
        return this.saveSheetData;
    }

    /* renamed from: T4 */
    public final void m32845T4(boolean z14) {
        this.shouldShowInterstitialAd = z14;
    }

    /* renamed from: U3 */
    public final C7949q1 m32846U3() {
        return (C7949q1) this.searchResultsLogger.getValue();
    }

    /* renamed from: U4 */
    public void m32847U4(SponsoredContentCarouselLodgingData sponsoredContentCarouselLodgingData) {
        this.sponsoredPropertiesCarouselData = sponsoredContentCarouselLodgingData;
    }

    /* renamed from: V3, reason: from getter */
    public final InterfaceC76873n getSharedUIRepo() {
        return this.sharedUIRepo;
    }

    /* renamed from: V4 */
    public final void m32849V4(ThreeDotsMenuActionsData threeDotsMenuActionsData) {
        this.threeDotsMenuActionsData.setValue(threeDotsMenuActionsData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: W3 */
    public final ShoppingJoinListActionsData m32850W3() {
        return (ShoppingJoinListActionsData) this.shoppingJoinListActionsData.getValue();
    }

    /* renamed from: W4 */
    public final void m32851W4(@NotNull List<PropertySearchQuery.TnlField> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tnlFields.setValue(list);
    }

    /* renamed from: X3, reason: from getter */
    public boolean getShouldRefreshSponsoredContent() {
        return this.shouldRefreshSponsoredContent;
    }

    /* renamed from: X4 */
    public final void m32853X4(WelcomeMessageData welcomeMessageData) {
        this.welcomeMessageData.setValue(welcomeMessageData);
    }

    /* renamed from: Y3, reason: from getter */
    public final boolean getShouldShowInterstitialAd() {
        return this.shouldShowInterstitialAd;
    }

    /* renamed from: Y4 */
    public final void m32855Y4(AbstractC76863d<PropertySearchQuery.Data> result, boolean isPaginationCall) {
        if (this.mapViewModel.getMapFetchesListingCards() || this.mapViewModel.m2280k4()) {
            return;
        }
        this.mapViewModel.m2226G4(result, isPaginationCall);
    }

    /* renamed from: Z3, reason: from getter */
    public SponsoredContentCarouselLodgingData getSponsoredPropertiesCarouselData() {
        return this.sponsoredPropertiesCarouselData;
    }

    /* renamed from: Z4 */
    public final boolean m32857Z4() {
        return this.experimentProvider.resolveExperiment(EnumC78671a.f322464U2.getId()).isVariant1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a4 */
    public final ThreeDotsMenuActionsData m32858a4() {
        return (ThreeDotsMenuActionsData) this.threeDotsMenuActionsData.getValue();
    }

    /* renamed from: a5 */
    public final boolean m32859a5() {
        if (!m32876k4() && isAuthenticated() && m32889q4() && !m32861b5()) {
            return (m32865d5() && m32905w4()) ? false : true;
        }
        return false;
    }

    @NotNull
    /* renamed from: b4 */
    public final List<PropertySearchQuery.TnlField> m32860b4() {
        return (List) this.tnlFields.getValue();
    }

    /* renamed from: b5 */
    public final boolean m32861b5() {
        return (m32876k4() || isAuthenticated() || !m32886p4()) ? false : true;
    }

    @Override // cd2.InterfaceC7898f1
    /* renamed from: c1 */
    public void mo32441c1(@NotNull EnumC82592a enumC82592a) {
        Intrinsics.checkNotNullParameter(enumC82592a, "<set-?>");
        this.travelAdsCarouselLoadingState = enumC82592a;
    }

    /* renamed from: c4 */
    public final String m32862c4(@NotNull Map<String, ?> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Object obj = extensions.get(Extensions.KEY_TRACE);
        if (obj != null) {
            Map map = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map != null ? map.get(Extensions.KEY_TRACE_ID) : null;
            if (obj2 instanceof String) {
                return (String) obj2;
            }
        }
        return null;
    }

    /* renamed from: c5 */
    public final boolean m32863c5() {
        InterfaceC7947q interfaceC7947q = this.config;
        if (interfaceC7947q != null) {
            return interfaceC7947q.shouldShowNewPackageLoading();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d4 */
    public final WelcomeMessageData m32864d4() {
        return (WelcomeMessageData) this.welcomeMessageData.getValue();
    }

    /* renamed from: d5 */
    public final boolean m32865d5() {
        return this.experimentProvider.resolveExperiment(EnumC78671a.f322403I1.getId()).isVariant1();
    }

    /* renamed from: e4 */
    public final boolean m32866e4(TripsChangeSaveItemState externalUpdatedTrip, LodgingCardData cardData) {
        TripsSaveItemVM saveTripItem = cardData.getMediaSection().getSaveTripItem();
        if (saveTripItem == null || !Intrinsics.m123810e(saveTripItem.getItemId(), externalUpdatedTrip.getSaveItemId())) {
            return false;
        }
        saveTripItem.m116839f().setValue(Boolean.valueOf(externalUpdatedTrip.getToggleState()));
        return true;
    }

    /* renamed from: e5 */
    public final boolean m32867e5() {
        return (m32876k4() || C7980y0.m32912b(this.experimentProvider)) ? false : true;
    }

    @Override // cd2.InterfaceC7898f1
    /* renamed from: f2 */
    public void mo32442f2(@NotNull String referrerId, String linkName, @NotNull String eventType) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        InterfaceC74590v.a.m234672f(this.tracking, referrerId, linkName, eventType, null, 8, null);
    }

    /* renamed from: f4 */
    public final void m32868f4(@NotNull AbstractC76863d<PropertySearchQuery.Data> result, boolean isPagination) {
        ShoppingContext shoppingContext;
        ShoppingContext.MultiItem multiItem;
        Intrinsics.checkNotNullParameter(result, "result");
        int i14 = 0;
        if (result instanceof AbstractC76863d.Loading) {
            setLoading(true);
            m32855Y4(result, false);
            if (isPagination) {
                return;
            }
            clear();
            return;
        }
        if (!(result instanceof AbstractC76863d.Success)) {
            if (!(result instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            setLoading(false);
            if (!isPagination) {
                AbstractC76863d.Error error = (AbstractC76863d.Error) result;
                m32807A4(new AbstractC7918j1.l(error.m240754c(), error.getThrowable()));
                clear();
            }
            m32855Y4(result, false);
            return;
        }
        setLoading(false);
        PropertySearchQuery.Data data = (PropertySearchQuery.Data) ((AbstractC76863d.Success) result).mo240752a();
        PropertySearchQuery.MessagingModule messagingModule = data.getPropertySearch().getSummary().getMessagingModule();
        m32853X4(messagingModule != null ? C7963u.m32769N(messagingModule) : null);
        m32817F4(data.getPropertySearch().getPackageProductCard());
        PropertySearchQuery.Pagination pagination = data.getPropertySearch().getPagination();
        m32819G4(pagination != null ? C7963u.m32789t(pagination) : null);
        m32825J4(C7963u.m32761F(data.getPropertySearch().getSummary()));
        PropertySearchQuery.ShoppingContext shoppingContext2 = data.getPropertySearch().getShoppingContext();
        this.sessionId = (shoppingContext2 == null || (shoppingContext = shoppingContext2.getShoppingContext()) == null || (multiItem = shoppingContext.getMultiItem()) == null) ? null : multiItem.getId();
        m32843S4(data.getPropertySearch().m106544k());
        m32851W4(data.getPropertySearch().m106546m());
        m32869g4(data);
        List<AbstractC7937n1> listM32904w3 = m32904w3(C7963u.m32758C(data, this.cachedShortlist, this.experimentProvider, Boolean.valueOf(m32873i4())));
        if (listM32904w3.isEmpty() && !isPagination) {
            m32807A4(new AbstractC7918j1.l(m32822I3(), new Exception()));
            return;
        }
        if (listM32904w3.isEmpty()) {
            return;
        }
        m32807A4(null);
        List<String> listM106521a = data.getPropertySearch().getClickstream().m106521a();
        boolean zM80402a = C27085a.m80402a(listM106521a);
        Pair<AbstractC7937n1.a, Integer> pairM32774e = C7963u.m32774e(listM32904w3);
        if (pairM32774e != null) {
            m32909z3().m88680m4(pairM32774e.m122967a(), zM80402a);
        }
        m32891r3(listM32904w3);
        m32894s3(listM32904w3);
        m32871h4();
        m32897t3(data.getPropertySearch().m106542i());
        m32902v3(data.getPropertySearch().m106542i(), this.previousLodgingListCount);
        this.previousLodgingListCount += data.getPropertySearch().m106542i().size();
        m32810C3().m163726o3(data.getPropertySearch().m106542i());
        int i15 = -1;
        if (m32812D3() == -1) {
            Iterator<AbstractC7937n1> it = this.propertiesList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next() instanceof AbstractC7937n1.a) {
                    i15 = i14;
                    break;
                }
                i14++;
            }
            m32813D4(i15);
        }
        C27085a.m80403b(this.tracking, listM106521a, ClickstreamConstants.SEARCH_RESULTS_PAGE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008d  */
    /* renamed from: g4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m32869g4(p325iv.PropertySearchQuery.Data r21) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd2.C7976x0.m32869g4(iv.b$f):void");
    }

    /* renamed from: g5 */
    public final void m32870g5(@NotNull InterfaceC72669x event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackable;
        if (interfaceC72640c0 != null) {
            interfaceC72640c0.trackEvent(event);
        }
    }

    /* renamed from: getShoppingSearchCriteriaInput, reason: from getter */
    public final ShoppingSearchCriteriaInput getSecondaryShoppingSearchCriteria() {
        return this.secondaryShoppingSearchCriteria;
    }

    @Override // cd2.InterfaceC7898f1
    @NotNull
    public Map<Object, String> getTraceIdsMap() {
        return this.traceIdsMap;
    }

    /* renamed from: h4 */
    public final void m32871h4() {
        AbstractC7937n1.d dVar;
        Integer numM32772c;
        if (!this.experimentProvider.resolveExperimentAndLog(EnumC78671a.f322564r3.getId()).isVariant1() || (dVar = this.maxSavingsAttachBanner) == null) {
            return;
        }
        String egdsElementId = dVar.getData().getEgdsElementId();
        int iIntValue = (egdsElementId == null || (numM32772c = C7963u.m32772c(egdsElementId)) == null) ? 0 : numM32772c.intValue();
        if (iIntValue >= this.propertiesList.size() || Intrinsics.m123810e(this.propertiesList.get(iIntValue), dVar)) {
            return;
        }
        this.propertiesList.set(iIntValue, dVar);
    }

    /* renamed from: h5 */
    public final void m32872h5(int idx, xx1 lob, Integer listSize, @NotNull Function1<? super AbstractC7918j1, Unit> interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        int i14 = lob == null ? -1 : b.f40964b[lob.ordinal()];
        if (i14 == 1) {
            if (idx == 5) {
                interaction.invoke(new AbstractC7918j1.d0(AbstractC7918j1.e0.f40590e));
            }
            if (idx == 25) {
                interaction.invoke(new AbstractC7918j1.d0(AbstractC7918j1.e0.f40589d));
                return;
            }
            return;
        }
        if (i14 == 2 && listSize != null && idx >= listSize.intValue() * 0.3d && idx >= 9) {
            interaction.invoke(new AbstractC7918j1.d0(AbstractC7918j1.e0.f40590e));
        }
    }

    /* renamed from: i4 */
    public final boolean m32873i4() {
        return this.lineOfBusiness == xx1.f206404h;
    }

    public final boolean isAuthenticated() {
        InterfaceC53449i1<EnumC49272mm> interfaceC53449i1 = this.authenticationState;
        return interfaceC53449i1.getValue() == EnumC49272mm.f195810h || interfaceC53449i1.getValue() == EnumC49272mm.f195811i;
    }

    /* renamed from: j4, reason: from getter */
    public boolean getIsCarsUniversalBrlVariantEnabled() {
        return this.isCarsUniversalBrlVariantEnabled;
    }

    /* renamed from: j5 */
    public final void m32875j5(int index, BrandResultListing response) {
        mo32434A1().put(Integer.valueOf(index), response);
    }

    @Override // cd2.InterfaceC7898f1
    /* renamed from: k0 */
    public boolean mo32443k0(@NotNull ContextInput context, int lastVisibleIndexOfPropertyList, cm3 sponsoredContentProductType, @NotNull Function1<? super AbstractC7918j1, Unit> interaction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (this.sharedUIRepo == null) {
            return false;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(sponsoredContentProductType, this, context, lastVisibleIndexOfPropertyList, interaction, null), 3, null);
        return true;
    }

    /* renamed from: k4 */
    public final boolean m32876k4() {
        if (m32873i4()) {
            return false;
        }
        return m32892r4() ? m32878l4() : m32880m4();
    }

    /* renamed from: k5 */
    public final void m32877k5(int index, SponsoredContentImageGallery response) {
        mo32445n0().put(Integer.valueOf(index), response);
    }

    /* renamed from: l4 */
    public final boolean m32878l4() {
        m32846U3().m32683f(xx1.f206409m, this.experimentProvider.resolveExperiment(EnumC78671a.f322413K1.getId()));
        return !r0.isControl();
    }

    /* renamed from: l5 */
    public final void m32879l5(@NotNull AbstractC76863d<MultiListingAdQuery.Data> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        mo32446o2().setValue(result);
    }

    @Override // cd2.InterfaceC7898f1
    @NotNull
    /* renamed from: m3 */
    public C82618n mo32444m3() {
        return (C82618n) this.sponsoredContentLazyFetchManager.getValue();
    }

    /* renamed from: m4 */
    public final boolean m32880m4() {
        m32846U3().m32683f(xx1.f206408l, this.experimentProvider.resolveExperiment(EnumC78671a.f322408J1.getId()));
        return !r0.isControl();
    }

    /* renamed from: m5 */
    public final void m32881m5(boolean value) {
        m32829L4(value);
    }

    @Override // cd2.InterfaceC7898f1
    @NotNull
    /* renamed from: n0 */
    public SnapshotStateMap<Integer, SponsoredContentImageGallery> mo32445n0() {
        return this.lodgingDEGResponseMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n4 */
    public final boolean m32882n4() {
        return ((Boolean) this.isFirstSearch.getValue()).booleanValue();
    }

    /* renamed from: n5 */
    public final void m32883n5(List<AbstractC7937n1> properties) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (Object obj : properties) {
            if (obj instanceof AbstractC7937n1.d) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            String egdsElementId = ((AbstractC7937n1.d) next2).getData().getEgdsElementId();
            if (egdsElementId != null && StringsKt.m130301U(egdsElementId, "attachBanner", false, 2, null)) {
                arrayList2.add(next2);
            }
        }
        Iterator it4 = arrayList2.iterator();
        if (it4.hasNext()) {
            next = it4.next();
            if (it4.hasNext()) {
                int iM32773d = C7963u.m32773d((AbstractC7937n1.d) next);
                do {
                    Object next3 = it4.next();
                    int iM32773d2 = C7963u.m32773d((AbstractC7937n1.d) next3);
                    if (iM32773d < iM32773d2) {
                        next = next3;
                        iM32773d = iM32773d2;
                    }
                } while (it4.hasNext());
            }
        }
        this.maxSavingsAttachBanner = (AbstractC7937n1.d) next;
    }

    @Override // cd2.InterfaceC7898f1
    @NotNull
    /* renamed from: o2 */
    public InterfaceC53449i1<AbstractC76863d<MultiListingAdQuery.Data>> mo32446o2() {
        return this.fbcData;
    }

    /* renamed from: o4, reason: from getter */
    public boolean getIsFromPackages() {
        return this.isFromPackages;
    }

    /* renamed from: o5 */
    public final void m32885o5() {
        if (this.lastVisibleItem > 0) {
            LodgingPropertyListingScrollTracking scrollTracking = getScrollTracking();
            int size = this.propertiesList.size();
            int i14 = this.lastVisibleItem;
            m32833N4(LodgingPropertyListingScrollTracking.m32796b(scrollTracking, i14 > 2 && !getScrollTracking().getHasUserScrolled(), size, i14, null, 8, null));
        }
    }

    @Override // cd2.InterfaceC7898f1
    @NotNull
    /* renamed from: p0 */
    public SnapshotStateMap<String, BrandResultsListingCarsAdFragment> mo32447p0() {
        return this.carBrlDataMap;
    }

    /* renamed from: p4 */
    public final boolean m32886p4() {
        return m32889q4() ? C36490a.m109016m(this.experimentProvider) : C36490a.m109019p(this.experimentProvider);
    }

    /* renamed from: p5 */
    public final void m32887p5(ShoppingSearchCriteriaInput searchCriteriaInput, ProductShoppingCriteriaInput productSearchCriteriaInput) {
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M158845d;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a;
        if (searchCriteriaInput != null) {
            this.secondaryShoppingSearchCriteria = searchCriteriaInput;
        } else {
            if (productSearchCriteriaInput == null || (abstractC46506w0M158845d = productSearchCriteriaInput.m158845d()) == null || (shoppingSearchCriteriaInputM146515a = abstractC46506w0M158845d.m146515a()) == null) {
                return;
            }
            this.secondaryShoppingSearchCriteria = shoppingSearchCriteriaInputM146515a;
        }
    }

    /* renamed from: q3 */
    public final void m32888q3(TripsChangeSaveItemState externalUpdatedTrip) {
        if (externalUpdatedTrip != null) {
            Iterator<AbstractC7937n1> it = this.propertiesList.iterator();
            while (it.hasNext()) {
                AbstractC7937n1 next = it.next();
                if ((next instanceof AbstractC7937n1.a) && m32866e4(externalUpdatedTrip, ((AbstractC7937n1.a) next).getData())) {
                    return;
                }
            }
        }
    }

    /* renamed from: q4 */
    public final boolean m32889q4() {
        return C36490a.m109021r(this.experimentProvider) || C36490a.m109020q(this.experimentProvider) || C36490a.m109022s(this.experimentProvider);
    }

    /* renamed from: q5 */
    public final void m32890q5(@NotNull ShoppingJoinListActionsData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        m32841R4(data);
    }

    @Override // cd2.InterfaceC7898f1
    @NotNull
    /* renamed from: r0, reason: from getter */
    public InterfaceC61717d getMesoCarsLazyLoadExperiment() {
        return this.mesoCarsLazyLoadExperiment;
    }

    /* renamed from: r3 */
    public final void m32891r3(List<AbstractC7937n1> properties) {
        InterfaceC7947q interfaceC7947q = this.config;
        if (!(interfaceC7947q != null ? interfaceC7947q.isPreBundleBannerActive() : false) || this.sessionId == null || properties.isEmpty() || properties.size() <= 3) {
            return;
        }
        String str = this.sessionId;
        Intrinsics.m123812g(str);
        properties.add(3, new AbstractC7937n1.h(str));
    }

    /* renamed from: r4 */
    public final boolean m32892r4() {
        InterfaceC7947q interfaceC7947q = this.config;
        if (interfaceC7947q != null) {
            return interfaceC7947q.fromPackages();
        }
        return false;
    }

    /* renamed from: r5 */
    public final void m32893r5(boolean show) {
        ShoppingJoinListActionsData shoppingJoinListActionsDataM32850W3 = m32850W3();
        m32841R4(shoppingJoinListActionsDataM32850W3 != null ? ShoppingJoinListActionsData.m32685b(shoppingJoinListActionsDataM32850W3, null, null, show, false, 11, null) : null);
    }

    @Override // cd2.InterfaceC7928l1
    public void remove(int index) {
        this.propertiesList.remove(index);
    }

    /* renamed from: s3 */
    public final void m32894s3(List<? extends AbstractC7937n1> newValues) {
        this.propertiesList.addAll(newValues);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s4 */
    public final boolean m32895s4() {
        return ((Boolean) this.isRegionBlocked.getValue()).booleanValue();
    }

    /* renamed from: s5 */
    public final void m32896s5(boolean show) {
        ThreeDotsMenuActionsData threeDotsMenuActionsDataM32858a4 = m32858a4();
        m32849V4(threeDotsMenuActionsDataM32858a4 != null ? ThreeDotsMenuActionsData.copy$default(threeDotsMenuActionsDataM32858a4, 0, null, null, show, null, null, 55, null) : null);
    }

    public final void setLoading(boolean z14) {
        this.loading.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t3 */
    public final void m32897t3(List<PropertySearchQuery.PropertySearchListing> data) {
        String sponsoredContentId;
        DestinationInput destination;
        AbstractC46506w0<List<CoordinatesInput>> abstractC46506w0M147217e;
        DestinationInput destination2;
        AbstractC46506w0<String> abstractC46506w0M147220h;
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((PropertySearchQuery.PropertySearchListing) obj).getOnSponsoredContentPlacement() != null) {
                arrayList.add(obj);
            }
        }
        PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput = getPrimaryPropertyCriteriaInput();
        PropertySearchCriteriaInput propertySearchCriteriaInput = primaryPropertyCriteriaInput != null ? new PropertySearchCriteriaInput(primaryPropertyCriteriaInput, AbstractC46506w0.INSTANCE.m146519c(getSecondaryShoppingSearchCriteria())) : null;
        SponsoredContentLodgingData sponsoredContentLodgingDataM260979E0 = C82639x0.m260979E0(cm3.f189276p, arrayList);
        if (sponsoredContentLodgingDataM260979E0 != null) {
            PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput2 = getPrimaryPropertyCriteriaInput();
            String strM146515a = (primaryPropertyCriteriaInput2 == null || (destination2 = primaryPropertyCriteriaInput2.getDestination()) == null || (abstractC46506w0M147220h = destination2.m147220h()) == null) ? null : abstractC46506w0M147220h.m146515a();
            PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput3 = getPrimaryPropertyCriteriaInput();
            m32847U4(propertySearchCriteriaInput != null ? new SponsoredContentCarouselLodgingData(sponsoredContentLodgingDataM260979E0, strM146515a, (primaryPropertyCriteriaInput3 == null || (destination = primaryPropertyCriteriaInput3.getDestination()) == null || (abstractC46506w0M147217e = destination.m147217e()) == null) ? null : abstractC46506w0M147217e.m146515a(), propertySearchCriteriaInput) : null);
            mo32436G1().setValue(null);
        }
        for (SponsoredContentLodgingData sponsoredContentLodgingData : C82639x0.m260983G0(cm3.f189269i, arrayList)) {
            if (sponsoredContentLodgingData != null && (sponsoredContentId = sponsoredContentLodgingData.getSponsoredContentId()) != null) {
                m32842S3().put(sponsoredContentId, SponsoredContentLodgingData.m32461b(sponsoredContentLodgingData, null, null, null, null, null, this.productShoppingCriteriaInput, 0, 95, null));
                mo32447p0().put(sponsoredContentId, null);
            }
        }
    }

    /* renamed from: t4 */
    public final boolean m32898t4() {
        return this.mapViewModel.m2284q4();
    }

    /* renamed from: t5 */
    public final void m32899t5(@NotNull ThreeDotsMenuActionsData data) {
        ThreeDotsMenuActionsData threeDotsMenuActionsDataCopy$default;
        Intrinsics.checkNotNullParameter(data, "data");
        List<IndexedProperty> listM88648G3 = m32909z3().m88648G3();
        boolean z14 = false;
        if (!(listM88648G3 instanceof Collection) || !listM88648G3.isEmpty()) {
            Iterator<T> it = listM88648G3.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((IndexedProperty) it.next()).getIndex() == data.getIndex()) {
                        z14 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        boolean zIsEmpty = m32909z3().m88648G3().isEmpty();
        boolean zM88665X3 = m32909z3().m88665X3();
        if (!m32909z3().getIsSwipeReveal()) {
            List<ThreeDotsMenuItem> items = data.getMenu().getItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (((ThreeDotsMenuItem) obj).getEventType() != ThreeDotsMenuItemType.COMPARE) {
                    arrayList.add(obj);
                }
            }
            threeDotsMenuActionsDataCopy$default = ThreeDotsMenuActionsData.copy$default(data, 0, null, ThreeDotsMenu.copy$default(data.getMenu(), null, null, null, null, arrayList, 15, null), false, null, null, 59, null);
        } else if (z14) {
            threeDotsMenuActionsDataCopy$default = ThreeDotsMenuActionsData.copy$default(data, 0, null, null, false, CompareButtonState.SELECTED, null, 47, null);
        } else if (zM88665X3) {
            List<ThreeDotsMenuItem> items2 = data.getMenu().getItems();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(items2, 10));
            for (ThreeDotsMenuItem threeDotsMenuItemCopy$default : items2) {
                if (threeDotsMenuItemCopy$default.getEventType() == ThreeDotsMenuItemType.COMPARE) {
                    threeDotsMenuItemCopy$default = ThreeDotsMenuItem.copy$default(threeDotsMenuItemCopy$default, UIPrimaryButton.copy$default(threeDotsMenuItemCopy$default.getItem(), null, null, true, null, 11, null), null, null, 6, null);
                }
                arrayList2.add(threeDotsMenuItemCopy$default);
            }
            threeDotsMenuActionsDataCopy$default = ThreeDotsMenuActionsData.copy$default(data, 0, null, ThreeDotsMenu.copy$default(data.getMenu(), null, null, null, null, arrayList2, 15, null), false, CompareButtonState.COMPARE, null, 43, null);
        } else {
            threeDotsMenuActionsDataCopy$default = zIsEmpty ? ThreeDotsMenuActionsData.copy$default(data, 0, null, null, false, CompareButtonState.COMPARE, null, 47, null) : ThreeDotsMenuActionsData.copy$default(data, 0, null, null, false, CompareButtonState.UNSELECTED, null, 47, null);
        }
        m32849V4(threeDotsMenuActionsDataCopy$default);
    }

    /* renamed from: u3 */
    public final void m32900u3() {
        if (getShouldRefreshSponsoredContent()) {
            mo32434A1().clear();
            mo32445n0().clear();
        }
        mo32446o2().setValue(null);
        mo32440R1().clear();
        mo32447p0().clear();
        mo32444m3().m260951o().clear();
        mo32444m3().m260952p().clear();
        mo32444m3().m260950n().clear();
        mo32444m3().m260949m().clear();
    }

    /* renamed from: u4, reason: from getter */
    public boolean getIsVrboVariantDEGEnabled() {
        return this.isVrboVariantDEGEnabled;
    }

    public final void updateTraceIdsMap(@NotNull Object response, String traceId) {
        Intrinsics.checkNotNullParameter(response, "response");
        getTraceIdsMap().put(response, traceId);
    }

    /* renamed from: v3 */
    public final void m32902v3(@NotNull List<PropertySearchQuery.PropertySearchListing> data, int previousLodgingListCount) {
        SponsoredContentLazyFetchData sponsoredContentLazyFetchDataM260963a;
        Intrinsics.checkNotNullParameter(data, "data");
        PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput = getPrimaryPropertyCriteriaInput();
        PropertySearchCriteriaInput propertySearchCriteriaInput = primaryPropertyCriteriaInput != null ? new PropertySearchCriteriaInput(primaryPropertyCriteriaInput, AbstractC46506w0.INSTANCE.m146519c(getSecondaryShoppingSearchCriteria())) : null;
        int i14 = 0;
        for (Object obj : data) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            PropertySearchQuery.PropertySearchListing propertySearchListing = (PropertySearchQuery.PropertySearchListing) obj;
            int i16 = i14 + previousLodgingListCount;
            PropertySearchQuery.OnSponsoredContentPlacement onSponsoredContentPlacement = propertySearchListing.getOnSponsoredContentPlacement();
            if (onSponsoredContentPlacement != null && (sponsoredContentLazyFetchDataM260963a = C82618n.INSTANCE.m260963a(i16, propertySearchListing, onSponsoredContentPlacement, propertySearchCriteriaInput, this.productShoppingCriteriaInput, getMesoCarsLazyLoadExperiment())) != null) {
                int i17 = b.f40963a[sponsoredContentLazyFetchDataM260963a.getSponsoredContentType().ordinal()];
                if (i17 == 1) {
                    mo32444m3().m260952p().put(Integer.valueOf(i16), sponsoredContentLazyFetchDataM260963a);
                } else if (i17 == 2) {
                    mo32444m3().m260951o().put(Integer.valueOf(i16), sponsoredContentLazyFetchDataM260963a);
                } else if (i17 != 3) {
                    if (i17 == 4) {
                        mo32444m3().m260960x(sponsoredContentLazyFetchDataM260963a);
                    }
                } else if (!getMesoCarsLazyLoadExperiment().isControl()) {
                    mo32444m3().m260950n().put(Integer.valueOf(i16), sponsoredContentLazyFetchDataM260963a);
                }
            }
            i14 = i15;
        }
    }

    /* renamed from: v4, reason: from getter */
    public boolean getIsVrboVariantDRLEnabled() {
        return this.isVrboVariantDRLEnabled;
    }

    /* renamed from: w3 */
    public final List<AbstractC7937n1> m32904w3(List<AbstractC7937n1> properties) {
        String egdsElementId;
        if (!this.experimentProvider.resolveExperimentAndLog(EnumC78671a.f322564r3.getId()).isVariant1()) {
            return CollectionsKt.m123358t1(properties);
        }
        m32883n5(properties);
        ArrayList arrayList = new ArrayList();
        for (Object obj : properties) {
            AbstractC7937n1 abstractC7937n1 = (AbstractC7937n1) obj;
            if (!(abstractC7937n1 instanceof AbstractC7937n1.d) || (egdsElementId = ((AbstractC7937n1.d) abstractC7937n1).getData().getEgdsElementId()) == null || !StringsKt.m130301U(egdsElementId, "attachBanner", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m123358t1(arrayList);
    }

    /* renamed from: w4 */
    public final boolean m32905w4() {
        DestinationInput destination;
        AbstractC46506w0<String> abstractC46506w0M147218f;
        PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput = getPrimaryPropertyCriteriaInput();
        return ((primaryPropertyCriteriaInput == null || (destination = primaryPropertyCriteriaInput.getDestination()) == null || (abstractC46506w0M147218f = destination.m147218f()) == null) ? null : abstractC46506w0M147218f.m146515a()) != null;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC53449i1<EnumC49272mm> m32906x3() {
        return this.authenticationState;
    }

    /* renamed from: x4 */
    public final void m32907x4(@NotNull String bannerName) {
        Intrinsics.checkNotNullParameter(bannerName, "bannerName");
        m32846U3().m32682e(bannerName);
    }

    @NotNull
    /* renamed from: y3 */
    public final SponsoredContentLodgingData m32908y3() {
        return new SponsoredContentLodgingData(null, "INT", null, "App.Car-Search.native", null, null, 0, 117, null);
    }

    @Override // cd2.InterfaceC7898f1
    @NotNull
    /* renamed from: z, reason: from getter */
    public EnumC82592a getTravelAdsCarouselLoadingState() {
        return this.travelAdsCarouselLoadingState;
    }

    @NotNull
    /* renamed from: z3 */
    public final C29729c0 m32909z3() {
        C29729c0 c29729c0 = this.compareViewModel;
        if (c29729c0 != null) {
            return c29729c0;
        }
        Intrinsics.m123828w("compareViewModel");
        return null;
    }

    /* renamed from: z4 */
    public final void m32910z4(@NotNull C29729c0 c29729c0) {
        Intrinsics.checkNotNullParameter(c29729c0, "<set-?>");
        this.compareViewModel = c29729c0;
    }
}

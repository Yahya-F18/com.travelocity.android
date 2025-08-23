package com.expedia.destination.viewmodel;

import android.app.Activity;
import android.content.Context;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.EnumC2754i3;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import bz1.TCEInputEstimatePayload;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.action.DisplayWishlistToastAction;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.deeplink.ChatGPTDeepLink;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.destination.DestinationTravelGuideQueryParams;
import com.expedia.bookings.services.destination.TripCostEstimatorQueryParams;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.storefront.signin.NavigateToSignInActionHandler;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.cars.utils.Navigation;
import com.expedia.destination.model.PropertyRecommendationsQueryParams;
import com.expedia.destination.model.TripViewDataSnackBar;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.destination.travelguide.BestTimeToGoComponent;
import com.expedia.destination.travelguide.DestinationGuidanceComponent;
import com.expedia.destination.travelguide.ExpertTipsComponent;
import com.expedia.destination.travelguide.HeadingComponent;
import com.expedia.destination.travelguide.NeighborhoodsComponent;
import com.expedia.destination.travelguide.PropertyRecommendationsComponent;
import com.expedia.destination.travelguide.ThingsToDoComponent;
import com.expedia.destination.travelguide.TipComponent;
import com.expedia.destination.travelguide.TravelGuideComponent;
import com.expedia.destination.travelguide.TravelGuideEntryPointComponent;
import com.expedia.destination.travelguide.TripCostEstimatorComponent;
import com.expedia.destination.tripcostestimator.TripCostEstimatorDataProvider;
import com.expedia.destination.utils.ConstantsKt;
import com.expedia.destination.utils.DestinationTrackingProviderFactory;
import com.expedia.destination.utils.PropertyRecommendationsHelper;
import com.expedia.destination.utils.TripCostEstimatorHelper;
import com.expedia.destination.wishlist.WishlistDataProvider;
import du3.C23268a;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.LoginResultHandler;
import md0.l45;
import md0.zy4;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationWishListResponse;
import p183dn.WishlistToast;
import p183dn.WishlistToastButton;
import p709wm.AddDestinationToWishlistMutation;
import p709wm.DestinationTravelGuideRecommendationQuery;
import p709wm.DestinationTripCostEstimatorQuery;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: DestinationViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ò\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BÉ\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0017\u0010\u000e\u001a\u0013\u0012\t\u0012\u00070\u000b¢\u0006\u0002\b\f\u0012\u0004\u0012\u00020\r0\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0017\u0010%\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\n¢\u0006\u0002\b\f\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\b\b\u0001\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J \u00103\u001a\u0002022\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0082@¢\u0006\u0004\b3\u00104J \u00106\u001a\u0002022\u0006\u00105\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0082@¢\u0006\u0004\b6\u00104J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u000202H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u0002022\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?JA\u0010I\u001a\u0002022\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\f\u0010E\u001a\b\u0012\u0004\u0012\u0002020D2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u0002020FH\u0002¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u0002022\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u0002022\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PJ\u0013\u0010S\u001a\b\u0012\u0004\u0012\u00020R0Q¢\u0006\u0004\bS\u0010TJ\u0013\u0010U\u001a\b\u0012\u0004\u0012\u00020R0Q¢\u0006\u0004\bU\u0010TJ%\u0010Z\u001a\u0002022\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020V2\u0006\u0010Y\u001a\u00020V¢\u0006\u0004\bZ\u0010[J\r\u0010\\\u001a\u000202¢\u0006\u0004\b\\\u0010;J\r\u0010]\u001a\u000202¢\u0006\u0004\b]\u0010;J\u0015\u0010^\u001a\u0002022\u0006\u0010W\u001a\u00020V¢\u0006\u0004\b^\u0010_J\u0015\u0010`\u001a\u0002022\u0006\u00101\u001a\u000200¢\u0006\u0004\b`\u0010aJ \u0010b\u001a\u0002022\u0006\u00105\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0086@¢\u0006\u0004\bb\u0010cJ\u001d\u0010g\u001a\u0002022\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020V¢\u0006\u0004\bg\u0010hJ\u001d\u0010k\u001a\u0002022\u0006\u0010=\u001a\u00020<2\u0006\u0010j\u001a\u00020i¢\u0006\u0004\bk\u0010lJ\r\u0010m\u001a\u00020V¢\u0006\u0004\bm\u0010nJ\u0019\u0010p\u001a\u0004\u0018\u00010o2\b\u0010W\u001a\u0004\u0018\u00010V¢\u0006\u0004\bp\u0010qJ\u0019\u0010t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0s0r¢\u0006\u0004\bt\u0010uJ\r\u0010v\u001a\u000207¢\u0006\u0004\bv\u00109J\u0015\u0010w\u001a\u0002022\u0006\u0010j\u001a\u00020i¢\u0006\u0004\bw\u0010xJ\u000f\u0010z\u001a\u000202H\u0000¢\u0006\u0004\by\u0010;J;\u0010}\u001a\u0002022\u0006\u0010A\u001a\u00020@2\u0006\u0010j\u001a\u00020i2\u0006\u0010C\u001a\u00020B2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u0002020FH\u0000¢\u0006\u0004\b{\u0010|JD\u0010\u0080\u0001\u001a\u0002022\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u000e\u0010~\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010D2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u0002020FH\u0000¢\u0006\u0004\b\u007f\u0010JJ\u0017\u0010\u0081\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020V¢\u0006\u0005\b\u0081\u0001\u0010_J\u001a\u0010\u0084\u0001\u001a\u0002022\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0086\u0001R\u001a\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000f\n\u0005\b\u0005\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u008a\u0001R\u001a\u0010\t\u001a\u00020\b8\u0006¢\u0006\u000f\n\u0005\b\t\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R&\u0010\u000e\u001a\u0013\u0012\t\u0012\u00070\u000b¢\u0006\u0002\b\f\u0012\u0004\u0012\u00020\r0\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u008e\u0001R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\u000f\n\u0005\b\u0010\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u0092\u0001R\u001a\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\u000f\n\u0005\b\u0014\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001a\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\u000f\n\u0005\b\u0016\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u0099\u0001R\u001a\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\u000f\n\u0005\b\u001a\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001a\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\u000f\n\u0005\b\u001c\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001a\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\u000f\n\u0005\b\u001e\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\u0015\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010£\u0001R\u0015\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010¤\u0001R&\u0010%\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\n¢\u0006\u0002\b\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010\u008e\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010¥\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010¦\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010§\u0001R\u0018\u0010©\u0001\u001a\u00030¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R(\u0010®\u0001\u001a\u0013\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010\u00ad\u00010¬\u00010«\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R-\u0010±\u0001\u001a\u0013\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010\u00ad\u00010¬\u00010°\u00018\u0006¢\u0006\u0010\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001R%\u0010·\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¶\u00010s0µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R*\u0010º\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¶\u00010s0¹\u00018\u0006¢\u0006\u0010\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001R\u001e\u0010¾\u0001\u001a\t\u0012\u0004\u0012\u0002000«\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¯\u0001R#\u0010¿\u0001\u001a\t\u0012\u0004\u0012\u0002000°\u00018\u0006¢\u0006\u0010\n\u0006\b¿\u0001\u0010²\u0001\u001a\u0006\bÀ\u0001\u0010´\u0001R\u001f\u0010Ã\u0001\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0005\bÃ\u0001\u00109R\u001f\u0010Æ\u0001\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÄ\u0001\u0010Â\u0001\u001a\u0005\bÅ\u0001\u00109R\u001f\u0010É\u0001\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÇ\u0001\u0010Â\u0001\u001a\u0005\bÈ\u0001\u00109R#\u0010Ê\u0001\u001a\t\u0012\u0004\u0012\u0002070µ\u00018\u0006¢\u0006\u0010\n\u0006\bÊ\u0001\u0010¸\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001R\u001f\u0010Î\u0001\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÍ\u0001\u0010Â\u0001\u001a\u0005\bÎ\u0001\u00109R\u001f\u0010Ð\u0001\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÏ\u0001\u0010Â\u0001\u001a\u0005\bÐ\u0001\u00109R\u001f\u0010Ò\u0001\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÑ\u0001\u0010Â\u0001\u001a\u0005\bÒ\u0001\u00109R\u001f\u0010Ô\u0001\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÓ\u0001\u0010Â\u0001\u001a\u0005\bÔ\u0001\u00109R\u001f\u0010Ö\u0001\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÕ\u0001\u0010Â\u0001\u001a\u0005\bÖ\u0001\u00109R\u001f\u0010Ø\u0001\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b×\u0001\u0010Â\u0001\u001a\u0005\bØ\u0001\u00109R+\u0010Û\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0s0r8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÙ\u0001\u0010Â\u0001\u001a\u0005\bÚ\u0001\u0010uR\u001d\u0010Ü\u0001\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001d\u0010Þ\u0001\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010Ý\u0001R\u001d\u0010ß\u0001\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010Ý\u0001R\u001e\u0010ã\u0001\u001a\u0005\u0018\u00010à\u0001*\u00020@8BX\u0082\u0004¢\u0006\b\u001a\u0006\bá\u0001\u0010â\u0001¨\u0006ä\u0001"}, m122960d2 = {"Lcom/expedia/destination/viewmodel/DestinationViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "growthViewModel", "Lcom/expedia/destination/wishlist/WishlistDataProvider;", "wishlistMutation", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lmd0/l45;", "Lkotlin/jvm/JvmSuppressWildcards;", "Ldn/v4;", "wishlistEntryPointRepo", "Lcom/expedia/destination/utils/DestinationTrackingProviderFactory;", "destinationTrackingProviderFactory", "Lcom/expedia/destination/utils/PropertyRecommendationsHelper;", "propertyRecsHelper", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "Lxv3/k0;", "ioDispatcher", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "deepLinkActionHandler", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "userLoginClosedListener", "Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandler;", "navigateToSignInActionHandler", "Lcom/expedia/bookings/services/destination/DestinationTravelGuideQueryParams;", "Lwm/i$j;", "destinationTravelGuideRepo", "Lcom/expedia/destination/tripcostestimator/TripCostEstimatorDataProvider;", "tceDataProvider", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/destination/utils/TripCostEstimatorHelper;", "tceHelper", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;Lcom/expedia/destination/wishlist/WishlistDataProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/destination/utils/DestinationTrackingProviderFactory;Lcom/expedia/destination/utils/PropertyRecommendationsHelper;Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;Lxv3/k0;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandler;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/destination/tripcostestimator/TripCostEstimatorDataProvider;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/destination/utils/TripCostEstimatorHelper;)V", "Landroidx/compose/material/h3;", "snackBarEraseTrip", "Lcom/expedia/destination/model/TripViewDataSnackBar;", "tripViewDataSnackBar", "", "showEraseSnackBar", "(Landroidx/compose/material/h3;Lcom/expedia/destination/model/TripViewDataSnackBar;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snackBarSaveTrip", "showSaveSnackBar", "", "isUserAuth", "()Z", "observeUserLoginClose", "()V", "Lly1/l0;", "loginHandler", "observeUserLoginState", "(Lly1/l0;)V", "Ldn/g9;", "toast", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "toastAction", "Lkotlin/Function1;", "", "onAction", "wishlistToastActionHandler", "(Ldn/g9;Ltz2/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "trackWishlistToastAnalytics", "(Ldn/g9;Ltz2/v;)V", "Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;", Navigation.CAR_SEARCH_PARAMS, "fetchTripCostEstimator", "(Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;)V", "", "Lcom/expedia/destination/travelguide/TravelGuideComponent;", "fetchTravelGuideComponents", "()Ljava/util/List;", "fetchWishListComponents", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "imageUrl", "destinationTitle", "setShareData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "refresh", "refreshFullSheet", "mutate", "(Ljava/lang/String;)V", "showSnackBar", "(Lcom/expedia/destination/model/TripViewDataSnackBar;)V", "collectSnackBar", "(Landroidx/compose/material/h3;Landroidx/compose/material/h3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/app/Activity;", "activity", "tripViewId", "navigateToTripsContainer", "(Landroid/app/Activity;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "wishlistToggleSignIn", "(Lly1/l0;Landroid/content/Context;)V", "getButtonString", "()Ljava/lang/String;", "Lcom/expedia/destination/model/PropertyRecommendationsQueryParams;", "generatePropertyRecommendationsQueryParams", "(Ljava/lang/String;)Lcom/expedia/destination/model/PropertyRecommendationsQueryParams;", "Law3/s0;", "Luz2/d;", "getWishlistExpandedList", "()Law3/s0;", "getPillsValidation", "navigateToVacChat", "(Landroid/content/Context;)V", "refreshTravelGuideCarousel$destination_release", "refreshTravelGuideCarousel", "handleWishlistToastSuccessAction$destination_release", "(Ldn/g9;Landroid/content/Context;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "handleWishlistToastSuccessAction", "retry", "handleWishlistToastErrorAction$destination_release", "handleWishlistToastErrorAction", "callTripCostEstimator", "Lbz1/z;", "payload", "refreshTripCostEstimator", "(Lbz1/z;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "getGrowthViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "Lcom/expedia/destination/wishlist/WishlistDataProvider;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/destination/utils/DestinationTrackingProviderFactory;", "getDestinationTrackingProviderFactory", "()Lcom/expedia/destination/utils/DestinationTrackingProviderFactory;", "Lcom/expedia/destination/utils/PropertyRecommendationsHelper;", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "Lxv3/k0;", "getIoDispatcher", "()Lxv3/k0;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "getDeepLinkActionHandler", "()Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "getUserStateManager", "()Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandler;", "Lcom/expedia/destination/tripcostestimator/TripCostEstimatorDataProvider;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/destination/utils/TripCostEstimatorHelper;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Law3/d0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lwm/a$c;", "_mutationFlow", "Law3/d0;", "Law3/i0;", "mutationFlow", "Law3/i0;", "getMutationFlow", "()Law3/i0;", "Ln0/i1;", "Lwm/j$d;", "_tceState", "Ln0/i1;", "Ln0/d3;", "tceState", "Ln0/d3;", "getTceState", "()Ln0/d3;", "_toastSnackBarData", "toastSnackBarData", "getToastSnackBarData", "isShareEnabled$delegate", "Lkotlin/Lazy;", "isShareEnabled", "shouldUseGrowthButton$delegate", "getShouldUseGrowthButton", "shouldUseGrowthButton", "shouldUseSocialShareButton$delegate", "getShouldUseSocialShareButton", "shouldUseSocialShareButton", "showLoadingState", "getShowLoadingState", "()Ln0/i1;", "isPropertyRecommendationsEnabled$delegate", "isPropertyRecommendationsEnabled", "isTripCostEstimatorEnabled$delegate", "isTripCostEstimatorEnabled", "isVrboArrangementEnabled$delegate", "isVrboArrangementEnabled", "isBexArrangementEnabled$delegate", "isBexArrangementEnabled", "isHcomArrangementEnabled$delegate", "isHcomArrangementEnabled", "isHighLevelLodgingEnabled$delegate", "isHighLevelLodgingEnabled", "flowExpandedList$delegate", "getFlowExpandedList", "flowExpandedList", "hcomBaseOrderComponents", "Ljava/util/List;", "vrboBaseOrderComponents", "bexBaseComponent", "Lke/l;", "getActionAnalytics", "(Ldn/g9;)Lke/l;", "actionAnalytics", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DestinationViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<EGResult<AddDestinationToWishlistMutation.Data>> _mutationFlow;

    @NotNull
    private final InterfaceC53449i1<AbstractC76863d<DestinationTripCostEstimatorQuery.Data>> _tceState;

    @NotNull
    private final InterfaceC5595d0<TripViewDataSnackBar> _toastSnackBarData;

    @NotNull
    private final List<TravelGuideComponent> bexBaseComponent;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final DeepLinkActionHandler deepLinkActionHandler;

    @NotNull
    private final DestinationTrackingProviderFactory destinationTrackingProviderFactory;

    @NotNull
    private final RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data> destinationTravelGuideRepo;

    /* renamed from: flowExpandedList$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flowExpandedList;

    @NotNull
    private final NewGrowthViewModel growthViewModel;

    @NotNull
    private final List<TravelGuideComponent> hcomBaseOrderComponents;

    @NotNull
    private final AbstractC84087k0 ioDispatcher;

    /* renamed from: isBexArrangementEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isBexArrangementEnabled;

    /* renamed from: isHcomArrangementEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isHcomArrangementEnabled;

    /* renamed from: isHighLevelLodgingEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isHighLevelLodgingEnabled;

    /* renamed from: isPropertyRecommendationsEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPropertyRecommendationsEnabled;

    /* renamed from: isShareEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isShareEnabled;

    /* renamed from: isTripCostEstimatorEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isTripCostEstimatorEnabled;

    /* renamed from: isVrboArrangementEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isVrboArrangementEnabled;

    @NotNull
    private final InterfaceC5605i0<EGResult<AddDestinationToWishlistMutation.Data>> mutationFlow;

    @NotNull
    private final INavUtilsWrapper navUtils;

    @NotNull
    private final NavigateToSignInActionHandler navigateToSignInActionHandler;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final PropertyRecommendationsHelper propertyRecsHelper;

    /* renamed from: shouldUseGrowthButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shouldUseGrowthButton;

    /* renamed from: shouldUseSocialShareButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shouldUseSocialShareButton;

    @NotNull
    private final InterfaceC53449i1<Boolean> showLoadingState;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripCostEstimatorDataProvider tceDataProvider;

    @NotNull
    private final TripCostEstimatorHelper tceHelper;

    @NotNull
    private final InterfaceC53426d3<AbstractC76863d<DestinationTripCostEstimatorQuery.Data>> tceState;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final InterfaceC5605i0<TripViewDataSnackBar> toastSnackBarData;

    @NotNull
    private final TripsNavUtils tripsNavUtils;

    @NotNull
    private final UserLoginClosedListener userLoginClosedListener;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    @NotNull
    private final List<TravelGuideComponent> vrboBaseOrderComponents;

    @NotNull
    private final RefreshableEGResultRepo<l45, DestinationWishListResponse> wishlistEntryPointRepo;

    @NotNull
    private final WishlistDataProvider wishlistMutation;

    /* compiled from: DestinationViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC2754i3.values().length];
            try {
                iArr[EnumC2754i3.Dismissed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2754i3.ActionPerformed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: DestinationViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.destination.viewmodel.DestinationViewModel", m123675f = "DestinationViewModel.kt", m123676l = {265}, m123677m = "collectSnackBar")
    /* renamed from: com.expedia.destination.viewmodel.DestinationViewModel$collectSnackBar$1 */
    public static final class C143941 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C143941(Continuation<? super C143941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DestinationViewModel.this.collectSnackBar(null, null, this);
        }
    }

    /* compiled from: DestinationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.destination.viewmodel.DestinationViewModel$fetchTripCostEstimator$1", m123675f = "DestinationViewModel.kt", m123676l = {447}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.destination.viewmodel.DestinationViewModel$fetchTripCostEstimator$1 */
    public static final class C143961 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TripCostEstimatorQueryParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C143961(TripCostEstimatorQueryParams tripCostEstimatorQueryParams, Continuation<? super C143961> continuation) {
            super(2, continuation);
            this.$params = tripCostEstimatorQueryParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DestinationViewModel.this.new C143961(this.$params, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<AbstractC76863d<DestinationTripCostEstimatorQuery.Data>> interfaceC5625s0FetchData = DestinationViewModel.this.tceDataProvider.fetchData(this.$params);
                final DestinationViewModel destinationViewModel = DestinationViewModel.this;
                InterfaceC5606j<? super AbstractC76863d<DestinationTripCostEstimatorQuery.Data>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.destination.viewmodel.DestinationViewModel.fetchTripCostEstimator.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AbstractC76863d<DestinationTripCostEstimatorQuery.Data>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(AbstractC76863d<DestinationTripCostEstimatorQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                        destinationViewModel._tceState.setValue(abstractC76863d);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5625s0FetchData.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C143961) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DestinationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.destination.viewmodel.DestinationViewModel$mutate$1", m123675f = "DestinationViewModel.kt", m123676l = {247, 247}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.destination.viewmodel.DestinationViewModel$mutate$1 */
    public static final class C143971 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $placeId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C143971(String str, Continuation<? super C143971> continuation) {
            super(2, continuation);
            this.$placeId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DestinationViewModel.this.new C143971(this.$placeId, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (((aw3.InterfaceC5604i) r5).collect(r1, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L44
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L32
            L1e:
                kotlin.ResultKt.m122984b(r5)
                com.expedia.destination.viewmodel.DestinationViewModel r5 = com.expedia.destination.viewmodel.DestinationViewModel.this
                com.expedia.destination.wishlist.WishlistDataProvider r5 = com.expedia.destination.viewmodel.DestinationViewModel.access$getWishlistMutation$p(r5)
                java.lang.String r1 = r4.$placeId
                r4.label = r3
                java.lang.Object r5 = r5.mutate(r1, r4)
                if (r5 != r0) goto L32
                goto L43
            L32:
                aw3.i r5 = (aw3.InterfaceC5604i) r5
                com.expedia.destination.viewmodel.DestinationViewModel$mutate$1$1 r1 = new com.expedia.destination.viewmodel.DestinationViewModel$mutate$1$1
                com.expedia.destination.viewmodel.DestinationViewModel r3 = com.expedia.destination.viewmodel.DestinationViewModel.this
                r1.<init>(r3)
                r4.label = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.viewmodel.DestinationViewModel.C143971.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C143971) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* compiled from: DestinationViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.destination.viewmodel.DestinationViewModel$mutate$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ DestinationViewModel this$0;

            public AnonymousClass1(DestinationViewModel destinationViewModel) {
                this.this$0 = destinationViewModel;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.expedia.bookings.platformfeatures.result.EGResult<p709wm.AddDestinationToWishlistMutation.Data> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof com.expedia.destination.viewmodel.DestinationViewModel$mutate$1$1$emit$1
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.expedia.destination.viewmodel.DestinationViewModel$mutate$1$1$emit$1 r0 = (com.expedia.destination.viewmodel.DestinationViewModel$mutate$1$1$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.expedia.destination.viewmodel.DestinationViewModel$mutate$1$1$emit$1 r0 = new com.expedia.destination.viewmodel.DestinationViewModel$mutate$1$1$emit$1
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.result
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.label
                    r3 = 1
                    if (r2 == 0) goto L35
                    if (r2 != r3) goto L2d
                    java.lang.Object r4 = r0.L$0
                    com.expedia.destination.viewmodel.DestinationViewModel$mutate$1$1 r4 = (com.expedia.destination.viewmodel.DestinationViewModel.C143971.AnonymousClass1) r4
                    kotlin.ResultKt.m122984b(r6)
                    goto L49
                L2d:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L35:
                    kotlin.ResultKt.m122984b(r6)
                    com.expedia.destination.viewmodel.DestinationViewModel r6 = r4.this$0
                    aw3.d0 r6 = com.expedia.destination.viewmodel.DestinationViewModel.access$get_mutationFlow$p(r6)
                    r0.L$0 = r4
                    r0.label = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L49
                    return r1
                L49:
                    com.expedia.destination.viewmodel.DestinationViewModel r4 = r4.this$0
                    r4.refresh()
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.viewmodel.DestinationViewModel.C143971.AnonymousClass1.emit(com.expedia.bookings.platformfeatures.result.EGResult, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((EGResult<AddDestinationToWishlistMutation.Data>) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    /* compiled from: DestinationViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.destination.viewmodel.DestinationViewModel", m123675f = "DestinationViewModel.kt", m123676l = {289}, m123677m = "showSaveSnackBar")
    /* renamed from: com.expedia.destination.viewmodel.DestinationViewModel$showSaveSnackBar$1 */
    public static final class C144001 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C144001(Continuation<? super C144001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DestinationViewModel.this.showSaveSnackBar(null, null, this);
        }
    }

    /* compiled from: DestinationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.destination.viewmodel.DestinationViewModel$showSnackBar$1", m123675f = "DestinationViewModel.kt", m123676l = {256}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.destination.viewmodel.DestinationViewModel$showSnackBar$1 */
    public static final class C144011 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TripViewDataSnackBar $tripViewDataSnackBar;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C144011(TripViewDataSnackBar tripViewDataSnackBar, Continuation<? super C144011> continuation) {
            super(2, continuation);
            this.$tripViewDataSnackBar = tripViewDataSnackBar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DestinationViewModel.this.new C144011(this.$tripViewDataSnackBar, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = DestinationViewModel.this._toastSnackBarData;
                TripViewDataSnackBar tripViewDataSnackBar = this.$tripViewDataSnackBar;
                this.label = 1;
                if (interfaceC5595d0.emit(tripViewDataSnackBar, this) == objM68194g) {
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
            return ((C144011) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public DestinationViewModel(@NotNull TnLEvaluator tnLEvaluator, @NotNull NewGrowthViewModel growthViewModel, @NotNull WishlistDataProvider wishlistMutation, @NotNull StringSource stringSource, @NotNull RefreshableEGResultRepo<l45, DestinationWishListResponse> wishlistEntryPointRepo, @NotNull DestinationTrackingProviderFactory destinationTrackingProviderFactory, @NotNull PropertyRecommendationsHelper propertyRecsHelper, @NotNull TripsNavUtils tripsNavUtils, @NotNull AbstractC84087k0 ioDispatcher, @NotNull INavUtilsWrapper navUtils, @NotNull DeepLinkActionHandler deepLinkActionHandler, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull IBaseUserStateManager userStateManager, @NotNull UserLoginClosedListener userLoginClosedListener, @NotNull NavigateToSignInActionHandler navigateToSignInActionHandler, @NotNull RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data> destinationTravelGuideRepo, @NotNull TripCostEstimatorDataProvider tceDataProvider, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull TripCostEstimatorHelper tceHelper) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(growthViewModel, "growthViewModel");
        Intrinsics.checkNotNullParameter(wishlistMutation, "wishlistMutation");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(wishlistEntryPointRepo, "wishlistEntryPointRepo");
        Intrinsics.checkNotNullParameter(destinationTrackingProviderFactory, "destinationTrackingProviderFactory");
        Intrinsics.checkNotNullParameter(propertyRecsHelper, "propertyRecsHelper");
        Intrinsics.checkNotNullParameter(tripsNavUtils, "tripsNavUtils");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        Intrinsics.checkNotNullParameter(deepLinkActionHandler, "deepLinkActionHandler");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(userLoginClosedListener, "userLoginClosedListener");
        Intrinsics.checkNotNullParameter(navigateToSignInActionHandler, "navigateToSignInActionHandler");
        Intrinsics.checkNotNullParameter(destinationTravelGuideRepo, "destinationTravelGuideRepo");
        Intrinsics.checkNotNullParameter(tceDataProvider, "tceDataProvider");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(tceHelper, "tceHelper");
        this.tnLEvaluator = tnLEvaluator;
        this.growthViewModel = growthViewModel;
        this.wishlistMutation = wishlistMutation;
        this.stringSource = stringSource;
        this.wishlistEntryPointRepo = wishlistEntryPointRepo;
        this.destinationTrackingProviderFactory = destinationTrackingProviderFactory;
        this.propertyRecsHelper = propertyRecsHelper;
        this.tripsNavUtils = tripsNavUtils;
        this.ioDispatcher = ioDispatcher;
        this.navUtils = navUtils;
        this.deepLinkActionHandler = deepLinkActionHandler;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.userStateManager = userStateManager;
        this.userLoginClosedListener = userLoginClosedListener;
        this.navigateToSignInActionHandler = navigateToSignInActionHandler;
        this.destinationTravelGuideRepo = destinationTravelGuideRepo;
        this.tceDataProvider = tceDataProvider;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.tceHelper = tceHelper;
        this.compositeDisposable = new C83961b();
        InterfaceC5595d0<EGResult<AddDestinationToWishlistMutation.Data>> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._mutationFlow = interfaceC5595d0M25715b;
        this.mutationFlow = C5608k.m25676a(interfaceC5595d0M25715b);
        InterfaceC53449i1<AbstractC76863d<DestinationTripCostEstimatorQuery.Data>> interfaceC53449i1M167685f = C53513x2.m167685f(new AbstractC76863d.Loading(null, null, 2, null), null, 2, null);
        this._tceState = interfaceC53449i1M167685f;
        this.tceState = interfaceC53449i1M167685f;
        InterfaceC5595d0<TripViewDataSnackBar> interfaceC5595d0M25715b2 = C5609k0.m25715b(0, 0, null, 7, null);
        this._toastSnackBarData = interfaceC5595d0M25715b2;
        this.toastSnackBarData = C5608k.m25676a(interfaceC5595d0M25715b2);
        this.isShareEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.destination.viewmodel.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DestinationViewModel.isShareEnabled_delegate$lambda$0(this.f51772d));
            }
        });
        this.shouldUseGrowthButton = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.destination.viewmodel.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DestinationViewModel.shouldUseGrowthButton_delegate$lambda$1(this.f51781d));
            }
        });
        this.shouldUseSocialShareButton = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.destination.viewmodel.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DestinationViewModel.shouldUseSocialShareButton_delegate$lambda$2(this.f51782d));
            }
        });
        this.showLoadingState = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.isPropertyRecommendationsEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.destination.viewmodel.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DestinationViewModel.isPropertyRecommendationsEnabled_delegate$lambda$3(this.f51783d));
            }
        });
        this.isTripCostEstimatorEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.destination.viewmodel.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DestinationViewModel.isTripCostEstimatorEnabled_delegate$lambda$4(this.f51784d));
            }
        });
        this.isVrboArrangementEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.destination.viewmodel.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DestinationViewModel.isVrboArrangementEnabled_delegate$lambda$5(this.f51785d));
            }
        });
        this.isBexArrangementEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.destination.viewmodel.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DestinationViewModel.isBexArrangementEnabled_delegate$lambda$6(this.f51786d));
            }
        });
        this.isHcomArrangementEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.destination.viewmodel.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DestinationViewModel.isHcomArrangementEnabled_delegate$lambda$7(this.f51787d));
            }
        });
        this.isHighLevelLodgingEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.destination.viewmodel.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DestinationViewModel.isHighLevelLodgingEnabled_delegate$lambda$8(this.f51788d));
            }
        });
        this.flowExpandedList = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.destination.viewmodel.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f51789d.getWishlistExpandedList();
            }
        });
        HeadingComponent headingComponent = HeadingComponent.INSTANCE;
        TipComponent tipComponent = TipComponent.INSTANCE;
        PropertyRecommendationsComponent propertyRecommendationsComponent = PropertyRecommendationsComponent.INSTANCE;
        ThingsToDoComponent thingsToDoComponent = ThingsToDoComponent.INSTANCE;
        TripCostEstimatorComponent tripCostEstimatorComponent = TripCostEstimatorComponent.INSTANCE;
        BestTimeToGoComponent bestTimeToGoComponent = BestTimeToGoComponent.INSTANCE;
        NeighborhoodsComponent neighborhoodsComponent = NeighborhoodsComponent.INSTANCE;
        ExpertTipsComponent expertTipsComponent = ExpertTipsComponent.INSTANCE;
        TravelGuideEntryPointComponent travelGuideEntryPointComponent = TravelGuideEntryPointComponent.INSTANCE;
        this.hcomBaseOrderComponents = C41063f.m123530q(headingComponent, tipComponent, propertyRecommendationsComponent, thingsToDoComponent, tripCostEstimatorComponent, bestTimeToGoComponent, neighborhoodsComponent, expertTipsComponent, travelGuideEntryPointComponent);
        this.vrboBaseOrderComponents = C41063f.m123530q(headingComponent, tipComponent, propertyRecommendationsComponent, thingsToDoComponent, bestTimeToGoComponent, neighborhoodsComponent, expertTipsComponent, travelGuideEntryPointComponent);
        this.bexBaseComponent = C41063f.m123530q(headingComponent, tipComponent, propertyRecommendationsComponent, DestinationGuidanceComponent.INSTANCE, thingsToDoComponent, tripCostEstimatorComponent, bestTimeToGoComponent, neighborhoodsComponent, expertTipsComponent, travelGuideEntryPointComponent);
    }

    private final void fetchTripCostEstimator(TripCostEstimatorQueryParams params) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C143961(params, null), 3, null);
    }

    private final ClientSideAnalytics getActionAnalytics(WishlistToast wishlistToast) {
        WishlistToastButton wishlistToastButton;
        WishlistToastButton.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        WishlistToast.Button button = wishlistToast.getButton();
        if (button == null || (wishlistToastButton = button.getWishlistToastButton()) == null || (action = wishlistToastButton.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleWishlistToastErrorAction$lambda$13(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleWishlistToastSuccessAction$lambda$12(DestinationViewModel destinationViewModel, WishlistToast wishlistToast, Context context) {
        WishlistToastButton wishlistToastButton;
        WishlistToastButton.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        DeepLinkActionHandler deepLinkActionHandler = destinationViewModel.deepLinkActionHandler;
        WishlistToast.Button button = wishlistToast.getButton();
        DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(deepLinkActionHandler, (button == null || (wishlistToastButton = button.getWishlistToastButton()) == null || (action = wishlistToastButton.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue(), context, false, 4, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isBexArrangementEnabled_delegate$lambda$6(DestinationViewModel destinationViewModel) {
        return TnLEvaluator.DefaultImpls.isVariant$default(destinationViewModel.tnLEvaluator, TnLMVTValue.SHARED_UI_HOME_SCREEN_TRAVEL_GUIDE_ENTRY_POINT, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isHcomArrangementEnabled_delegate$lambda$7(DestinationViewModel destinationViewModel) {
        return destinationViewModel.tnLEvaluator.isVariant(TnLMVTValue.SHARED_UI_TRAVEL_GUIDE_ARRANGEMENT_HCOM, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isHighLevelLodgingEnabled_delegate$lambda$8(DestinationViewModel destinationViewModel) {
        return TnLEvaluator.DefaultImpls.isVariant$default(destinationViewModel.tnLEvaluator, TnLMVTValue.BEST_TIME_TO_GO_LODGING_PRICING_AVERAGES, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPropertyRecommendationsEnabled_delegate$lambda$3(DestinationViewModel destinationViewModel) {
        return destinationViewModel.tnLEvaluator.isVariant(TnLMVTValue.PROPERTY_RECOMMENDATIONS_TRAVEL_GUIDE, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isShareEnabled_delegate$lambda$0(DestinationViewModel destinationViewModel) {
        return destinationViewModel.tnLEvaluator.isVariant(TnLMVTValue.SHARE_NATIVE_GUIDES, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isTripCostEstimatorEnabled_delegate$lambda$4(DestinationViewModel destinationViewModel) {
        return destinationViewModel.tnLEvaluator.isVariant(TnLMVTValue.TRIP_COST_ESTIMATOR, true);
    }

    private final boolean isUserAuth() {
        return this.userStateManager.isUserAuthenticated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isVrboArrangementEnabled_delegate$lambda$5(DestinationViewModel destinationViewModel) {
        return destinationViewModel.tnLEvaluator.isVariant(TnLMVTValue.NATIVE_TRAVEL_GUIDES_GALLERY_VRBO, true);
    }

    private final void observeUserLoginClose() {
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginClosedListener.getClosed().subscribe(new InterfaceC88517g() { // from class: com.expedia.destination.viewmodel.DestinationViewModel.observeUserLoginClose.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit it) {
                Intrinsics.checkNotNullParameter(it, "it");
                DestinationViewModel.this.compositeDisposable.dispose();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final void observeUserLoginState(final LoginResultHandler loginHandler) {
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginStateChangeListener.getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.destination.viewmodel.DestinationViewModel.observeUserLoginState.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.booleanValue()) {
                    loginHandler.m143811a().invoke();
                    this.compositeDisposable.dispose();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldUseGrowthButton_delegate$lambda$1(DestinationViewModel destinationViewModel) {
        return destinationViewModel.tnLEvaluator.isVariantOne(TnLMVTValue.SHARE_NATIVE_GUIDES, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldUseSocialShareButton_delegate$lambda$2(DestinationViewModel destinationViewModel) {
        return destinationViewModel.tnLEvaluator.isVariantTwo(TnLMVTValue.SHARE_NATIVE_GUIDES, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showEraseSnackBar(C2749h3 c2749h3, TripViewDataSnackBar tripViewDataSnackBar, Continuation<? super Unit> continuation) {
        String textToastLabel = tripViewDataSnackBar.getTextToastLabel();
        if (textToastLabel == null) {
            textToastLabel = "";
        }
        Object objM10862d = c2749h3.m10862d(textToastLabel, null, EnumC2739f3.Short, continuation);
        return objM10862d == C23268a.m68194g() ? objM10862d : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object showSaveSnackBar(androidx.compose.material.C2749h3 r5, com.expedia.destination.model.TripViewDataSnackBar r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.expedia.destination.viewmodel.DestinationViewModel.C144001
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.destination.viewmodel.DestinationViewModel$showSaveSnackBar$1 r0 = (com.expedia.destination.viewmodel.DestinationViewModel.C144001) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.destination.viewmodel.DestinationViewModel$showSaveSnackBar$1 r0 = new com.expedia.destination.viewmodel.DestinationViewModel$showSaveSnackBar$1
            r0.<init>(r7)
        L18:
            java.lang.Object r4 = r0.result
            java.lang.Object r7 = du3.C23268a.m68194g()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            java.lang.Object r5 = r0.L$0
            r6 = r5
            com.expedia.destination.model.TripViewDataSnackBar r6 = (com.expedia.destination.model.TripViewDataSnackBar) r6
            kotlin.ResultKt.m122984b(r4)
            goto L57
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.m122984b(r4)
            java.lang.String r4 = r6.getTextToastLabel()
            java.lang.String r1 = ""
            if (r4 != 0) goto L42
            r4 = r1
        L42:
            java.lang.String r3 = r6.getTextToastActionLabel()
            if (r3 != 0) goto L49
            goto L4a
        L49:
            r1 = r3
        L4a:
            androidx.compose.material.f3 r3 = androidx.compose.material.EnumC2739f3.Short
            r0.L$0 = r6
            r0.label = r2
            java.lang.Object r4 = r5.m10862d(r4, r1, r3, r0)
            if (r4 != r7) goto L57
            return r7
        L57:
            androidx.compose.material.i3 r4 = (androidx.compose.material.EnumC2754i3) r4
            int[] r5 = com.expedia.destination.viewmodel.DestinationViewModel.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r5[r4]
            if (r4 == r2) goto L74
            r5 = 2
            if (r4 != r5) goto L6e
            kotlin.jvm.functions.Function0 r4 = r6.getTextToastOnAction()
            r4.invoke()
            goto L74
        L6e:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L74:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.viewmodel.DestinationViewModel.showSaveSnackBar(androidx.compose.material.h3, com.expedia.destination.model.TripViewDataSnackBar, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void trackWishlistToastAnalytics(WishlistToast toast, InterfaceC74590v tracking) {
        ClientSideAnalytics actionAnalytics = getActionAnalytics(toast);
        if (actionAnalytics != null) {
            C68042r.m213549l(tracking, actionAnalytics);
        }
    }

    private final void wishlistToastActionHandler(final WishlistToast toast, final InterfaceC74590v tracking, final Function0<Unit> toastAction, Function1<Object, Unit> onAction) {
        onAction.invoke(new DisplayWishlistToastAction(toast, new Function0() { // from class: com.expedia.destination.viewmodel.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DestinationViewModel.wishlistToastActionHandler$lambda$14(this.f51774d, toast, tracking, toastAction);
            }
        }));
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wishlistToastActionHandler$lambda$14(DestinationViewModel destinationViewModel, WishlistToast wishlistToast, InterfaceC74590v interfaceC74590v, Function0 function0) {
        destinationViewModel.trackWishlistToastAnalytics(wishlistToast, interfaceC74590v);
        function0.invoke();
        return Unit.f159932a;
    }

    public final void callTripCostEstimator(@NotNull String placeId) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        fetchTripCostEstimator(this.tceHelper.generateTripCostEstimatorQueryParams(placeId));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collectSnackBar(@org.jetbrains.annotations.NotNull final androidx.compose.material.C2749h3 r5, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2749h3 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.expedia.destination.viewmodel.DestinationViewModel.C143941
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.destination.viewmodel.DestinationViewModel$collectSnackBar$1 r0 = (com.expedia.destination.viewmodel.DestinationViewModel.C143941) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.destination.viewmodel.DestinationViewModel$collectSnackBar$1 r0 = new com.expedia.destination.viewmodel.DestinationViewModel$collectSnackBar$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.m122984b(r7)
            goto L44
        L31:
            kotlin.ResultKt.m122984b(r7)
            aw3.i0<com.expedia.destination.model.TripViewDataSnackBar> r7 = r4.toastSnackBarData
            com.expedia.destination.viewmodel.DestinationViewModel$collectSnackBar$2 r2 = new com.expedia.destination.viewmodel.DestinationViewModel$collectSnackBar$2
            r2.<init>()
            r0.label = r3
            java.lang.Object r4 = r7.collect(r2, r0)
            if (r4 != r1) goto L44
            return r1
        L44:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.viewmodel.DestinationViewModel.collectSnackBar(androidx.compose.material.h3, androidx.compose.material.h3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public final List<TravelGuideComponent> fetchTravelGuideComponents() {
        return isHcomArrangementEnabled() ? this.hcomBaseOrderComponents : isBexArrangementEnabled() ? this.bexBaseComponent : isVrboArrangementEnabled() ? this.vrboBaseOrderComponents : C41063f.m123527n();
    }

    @NotNull
    public final List<TravelGuideComponent> fetchWishListComponents() {
        return C41063f.m123530q(HeadingComponent.INSTANCE, BestTimeToGoComponent.INSTANCE, PropertyRecommendationsComponent.INSTANCE, TravelGuideEntryPointComponent.INSTANCE);
    }

    public final PropertyRecommendationsQueryParams generatePropertyRecommendationsQueryParams(String placeId) {
        if (placeId != null) {
            return this.propertyRecsHelper.generatePropertyRecommendationsQueryParams(placeId);
        }
        return null;
    }

    @NotNull
    public final String getButtonString() {
        return this.stringSource.fetch(C10001R.string.accessibility_cont_desc_role_button);
    }

    @NotNull
    public final DeepLinkActionHandler getDeepLinkActionHandler() {
        return this.deepLinkActionHandler;
    }

    @NotNull
    public final DestinationTrackingProviderFactory getDestinationTrackingProviderFactory() {
        return this.destinationTrackingProviderFactory;
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<DestinationWishListResponse>> getFlowExpandedList() {
        return (InterfaceC5625s0) this.flowExpandedList.getValue();
    }

    @NotNull
    public final NewGrowthViewModel getGrowthViewModel() {
        return this.growthViewModel;
    }

    @NotNull
    public final AbstractC84087k0 getIoDispatcher() {
        return this.ioDispatcher;
    }

    @NotNull
    public final InterfaceC5605i0<EGResult<AddDestinationToWishlistMutation.Data>> getMutationFlow() {
        return this.mutationFlow;
    }

    public final boolean getPillsValidation() {
        return this.productFlavourFeatureConfig.shouldShowTravelGuidesFilters();
    }

    public final boolean getShouldUseGrowthButton() {
        return ((Boolean) this.shouldUseGrowthButton.getValue()).booleanValue();
    }

    public final boolean getShouldUseSocialShareButton() {
        return ((Boolean) this.shouldUseSocialShareButton.getValue()).booleanValue();
    }

    @NotNull
    public final InterfaceC53449i1<Boolean> getShowLoadingState() {
        return this.showLoadingState;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final InterfaceC53426d3<AbstractC76863d<DestinationTripCostEstimatorQuery.Data>> getTceState() {
        return this.tceState;
    }

    @NotNull
    public final InterfaceC5605i0<TripViewDataSnackBar> getToastSnackBarData() {
        return this.toastSnackBarData;
    }

    @NotNull
    public final TripsNavUtils getTripsNavUtils() {
        return this.tripsNavUtils;
    }

    @NotNull
    public final UserLoginStateChangeListener getUserLoginStateChangeListener() {
        return this.userLoginStateChangeListener;
    }

    @NotNull
    public final IBaseUserStateManager getUserStateManager() {
        return this.userStateManager;
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<DestinationWishListResponse>> getWishlistExpandedList() {
        final InterfaceC5604i<EGResult<DestinationWishListResponse>> interfaceC5604iLoad = this.wishlistEntryPointRepo.load(l45.f194820h);
        return C5608k.m25683d0(new InterfaceC5604i<AbstractC76863d<? extends DestinationWishListResponse>>() { // from class: com.expedia.destination.viewmodel.DestinationViewModel$getWishlistExpandedList$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.destination.viewmodel.DestinationViewModel$getWishlistExpandedList$$inlined$map$1$2 */
            public static final class C143932<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.destination.viewmodel.DestinationViewModel$getWishlistExpandedList$$inlined$map$1$2", m123675f = "DestinationViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.destination.viewmodel.DestinationViewModel$getWishlistExpandedList$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C143932.this.emit(null, this);
                    }
                }

                public C143932(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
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
                        boolean r0 = r6 instanceof com.expedia.destination.viewmodel.DestinationViewModel$getWishlistExpandedList$$inlined$map$1.C143932.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.destination.viewmodel.DestinationViewModel$getWishlistExpandedList$$inlined$map$1$2$1 r0 = (com.expedia.destination.viewmodel.DestinationViewModel$getWishlistExpandedList$$inlined$map$1.C143932.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.destination.viewmodel.DestinationViewModel$getWishlistExpandedList$$inlined$map$1$2$1 r0 = new com.expedia.destination.viewmodel.DestinationViewModel$getWishlistExpandedList$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L45
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                        uz2.d r5 = com.expedia.bookings.utils.EGResultExtensionsKt.toSharedUIEGResult(r5)
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L45
                        return r1
                    L45:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.viewmodel.DestinationViewModel$getWishlistExpandedList$$inlined$map$1.C143932.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends DestinationWishListResponse>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new C143932(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C84107p0.m264714a(this.ioDispatcher), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new AbstractC76863d.Loading(null, null, 2, null));
    }

    public final void handleWishlistToastErrorAction$destination_release(@NotNull WishlistToast toast, @NotNull InterfaceC74590v tracking, final Function0<Unit> retry, @NotNull Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        wishlistToastActionHandler(toast, tracking, new Function0() { // from class: com.expedia.destination.viewmodel.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DestinationViewModel.handleWishlistToastErrorAction$lambda$13(retry);
            }
        }, onAction);
    }

    public final void handleWishlistToastSuccessAction$destination_release(@NotNull final WishlistToast toast, @NotNull final Context context, @NotNull InterfaceC74590v tracking, @NotNull Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        wishlistToastActionHandler(toast, tracking, new Function0() { // from class: com.expedia.destination.viewmodel.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DestinationViewModel.handleWishlistToastSuccessAction$lambda$12(this.f51778d, toast, context);
            }
        }, onAction);
    }

    public final boolean isBexArrangementEnabled() {
        return ((Boolean) this.isBexArrangementEnabled.getValue()).booleanValue();
    }

    public final boolean isHcomArrangementEnabled() {
        return ((Boolean) this.isHcomArrangementEnabled.getValue()).booleanValue();
    }

    public final boolean isHighLevelLodgingEnabled() {
        return ((Boolean) this.isHighLevelLodgingEnabled.getValue()).booleanValue();
    }

    public final boolean isPropertyRecommendationsEnabled() {
        return ((Boolean) this.isPropertyRecommendationsEnabled.getValue()).booleanValue();
    }

    public final boolean isShareEnabled() {
        return ((Boolean) this.isShareEnabled.getValue()).booleanValue();
    }

    public final boolean isTripCostEstimatorEnabled() {
        return ((Boolean) this.isTripCostEstimatorEnabled.getValue()).booleanValue();
    }

    public final boolean isVrboArrangementEnabled() {
        return ((Boolean) this.isVrboArrangementEnabled.getValue()).booleanValue();
    }

    public final void mutate(@NotNull String placeId) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C143971(placeId, null), 3, null);
    }

    public final void navigateToTripsContainer(@NotNull Activity activity, @NotNull String tripViewId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        boolean z14 = true;
        this.tripsNavUtils.launchTripsInModalScreen(activity, new TripsAction.TripsViewAction(new TripsViewArgs.Overview(tripViewId, (String) null, (List) null, false, (Map) null, 30, (DefaultConstructorMarker) null), C41063f.m123527n(), z14, (zy4) null, 8, (DefaultConstructorMarker) null));
    }

    public final void navigateToVacChat(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.navUtils.goToChatGptVacActivity(context, new ChatGPTDeepLink(null, null, null, null, false, null, 63, null));
    }

    public final void refresh() {
        this.wishlistEntryPointRepo.refresh(l45.f194819g, true);
        this.wishlistEntryPointRepo.refresh(l45.f194821i, true);
    }

    public final void refreshFullSheet() {
        this.wishlistEntryPointRepo.refresh(l45.f194819g, true);
        this.wishlistEntryPointRepo.refresh(l45.f194820h, true);
        this.wishlistEntryPointRepo.refresh(l45.f194821i, true);
    }

    public final void refreshTravelGuideCarousel$destination_release() {
        this.destinationTravelGuideRepo.refresh(ConstantsKt.getTravelGuideHomeQueryParams(), true);
    }

    public final void refreshTripCostEstimator(@NotNull TCEInputEstimatePayload payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        fetchTripCostEstimator(this.tceHelper.generateTripCostEstimatorQueryParams(payload));
    }

    public final void setShareData(@NotNull String placeId, @NotNull String imageUrl, @NotNull String destinationTitle) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(destinationTitle, "destinationTitle");
        this.growthViewModel.shareData(new ShareData.ShareNativeGuides(destinationTitle, destinationTitle, imageUrl, placeId, null, 16, null));
    }

    public final void showSnackBar(@NotNull TripViewDataSnackBar tripViewDataSnackBar) {
        Intrinsics.checkNotNullParameter(tripViewDataSnackBar, "tripViewDataSnackBar");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C144011(tripViewDataSnackBar, null), 3, null);
    }

    public final void wishlistToggleSignIn(@NotNull LoginResultHandler loginHandler, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(loginHandler, "loginHandler");
        Intrinsics.checkNotNullParameter(context, "context");
        if (isUserAuth()) {
            loginHandler.m143812b().invoke();
            return;
        }
        observeUserLoginClose();
        observeUserLoginState(loginHandler);
        this.navigateToSignInActionHandler.handleNavigateToSignInAction(context);
    }
}

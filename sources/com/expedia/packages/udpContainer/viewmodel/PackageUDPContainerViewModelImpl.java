package com.expedia.packages.udpContainer.viewmodel;

import android.content.Context;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import ci1.CallBackMessage;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.extensions.CollectionsExtKt;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.hotels.utils.UriParameterExtractor;
import com.expedia.packages.C16389R;
import com.expedia.packages.common.BaseViewModel;
import com.expedia.packages.common.udp.handler.LodgingCardCallbackEvents;
import com.expedia.packages.common.udp.handler.flight.FlightCardCallbackEvents;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.network.extensions.PackagesGraphQLExtensions;
import com.expedia.packages.network.extensions.PackagesUdpExtensions;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.detailsPage.compose.lodging.LodgingChangeRoomInput;
import com.expedia.packages.psr.network.addProduct.PackagesAddProductRepository;
import com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductRepository;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepository;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.PkgScreen;
import com.expedia.packages.shared.data.FlightNaturalKey;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.SelectedProducts;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.udp.data.FlightCardInput;
import com.expedia.packages.udp.data.LodgingCardInput;
import com.expedia.packages.udp.performance.PackagesUDPKeyComponents;
import com.expedia.packages.udpContainer.handler.GTCarouselCallbackEvents;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerEffect;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerEvent;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPPrimersState;
import com.expedia.packages.utils.PackageSearchParamsUtilsKt;
import com.expedia.performance.tracker.model.ScreenId;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41081x;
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
import md0.ActivityNaturalKeyInput;
import md0.ActivityUpdateInput;
import md0.CarNaturalKeyInput;
import md0.FlightNaturalKeyInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.GroundTransfersNaturalKeyInput;
import md0.MultiItemContextInput;
import md0.MultiItemSearchContextInput;
import md0.PropertyNaturalKeyInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import md0.ak2;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p415lq.FlightsAction;
import p415lq.FlightsJourneySearchCriteria;
import p415lq.FlightsSelectionActionFragment;
import p43.EnumC59477f;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tz2.InterfaceC74591w;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: PackageUDPContainerViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000ò\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0083\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010%J\u0017\u0010)\u001a\u00020#2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020#2\u0006\u0010(\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020#2\u0006\u0010(\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020#2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ)\u0010K\u001a\u00020#2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020F2\b\u0010J\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0004\bK\u0010LJA\u0010S\u001a\u00020#2\u0006\u0010M\u001a\u00020F2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010F2\u0010\b\u0002\u0010P\u001a\n\u0012\u0004\u0012\u00020O\u0018\u00010N2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020#H\u0002¢\u0006\u0004\bU\u0010%J\u000f\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bW\u0010XJ\u0015\u0010Y\u001a\b\u0012\u0004\u0012\u00020F0NH\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020#2\u0006\u0010[\u001a\u00020BH\u0002¢\u0006\u0004\b\\\u0010EJ%\u0010_\u001a\u00020#2\b\u0010]\u001a\u0004\u0018\u00010B2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\b_\u0010`J\u0017\u0010c\u001a\u00020#2\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bc\u0010dJ\u0019\u0010f\u001a\u00020#2\b\b\u0002\u0010e\u001a\u00020FH\u0002¢\u0006\u0004\bf\u0010gJ(\u0010l\u001a\u00020#2\u0017\u0010k\u001a\u0013\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020i0h¢\u0006\u0002\bjH\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020#2\u0006\u0010(\u001a\u00020nH\u0002¢\u0006\u0004\bo\u0010pJY\u0010y\u001a\u00020#2\u0006\u0010G\u001a\u00020F2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010q2\u0010\b\u0002\u0010t\u001a\n\u0012\u0004\u0012\u00020s\u0018\u00010N2\u0010\b\u0002\u0010v\u001a\n\u0012\u0004\u0012\u00020u\u0018\u00010N2\u0010\b\u0002\u0010x\u001a\n\u0012\u0004\u0012\u00020w\u0018\u00010NH\u0002¢\u0006\u0004\by\u0010zJ)\u0010{\u001a\u00020#2\u0006\u0010G\u001a\u00020F2\u0010\b\u0002\u0010x\u001a\n\u0012\u0004\u0012\u00020w\u0018\u00010NH\u0002¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u00020#H\u0016¢\u0006\u0004\b}\u0010%J\u000f\u0010~\u001a\u00020#H\u0016¢\u0006\u0004\b~\u0010%J\"\u0010\u0082\u0001\u001a\u00020#2\u0006\u0010\u007f\u001a\u00020F2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020#H\u0014¢\u0006\u0005\b\u0084\u0001\u0010%J\u0013\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001d\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0004\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010\u008b\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010\u008c\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010\u008d\u0001R\u001a\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\u000f\n\u0005\b\f\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u0091\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u0092\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u0093\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u0094\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u0095\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u0096\u0001R\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u0097\u0001R\u0015\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010\u0098\u0001R\u0015\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010\u0099\u0001R\u001e\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020n0\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R#\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020n0\u009d\u00018\u0006¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R\u001e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020i0¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R&\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020i0¥\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u001e\u0010«\u0001\u001a\t\u0012\u0004\u0012\u00020a0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R$\u0010b\u001a\t\u0012\u0004\u0012\u00020a0\u00ad\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bb\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001R\u0018\u0010²\u0001\u001a\u00030±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001b\u0010´\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001a\u0010¸\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u001b\u0010º\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010·\u0001R \u0010¼\u0001\u001a\t\u0012\u0004\u0012\u00020F0»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001f\u0010¾\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¤\u0001R!\u0010Á\u0001\u001a\u00030\u0085\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010\u0087\u0001R#\u0010Ä\u0001\u001a\u000e\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020#0h8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÂ\u0001\u0010Ã\u0001¨\u0006Å\u0001"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModelImpl;", "Lcom/expedia/packages/common/BaseViewModel;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;", "Ltz2/w;", "packageUDPTracking", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "sharedViewModel", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "infoSiteWidgetManager", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "navigationSource", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "psrTelemetryLogger", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;", "updateProductRepository", "Lcom/expedia/packages/psr/network/addProduct/PackagesAddProductRepository;", "addProductRepository", "Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductRepository;", "removeProductRepository", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/packages/udp/performance/PackagesUDPKeyComponents;", "packagesUDPKeyComponents", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "<init>", "(Ltz2/w;Lcom/expedia/packages/shared/PackagesSharedViewModel;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Ltj0/c0;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/packages/shared/PackagesNavigationSource;Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;Lcom/expedia/packages/psr/network/addProduct/PackagesAddProductRepository;Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductRepository;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/packages/udp/performance/PackagesUDPKeyComponents;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "", "initViewState", "()V", "handleEvents", "Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents;", "event", "handleLodgingCardEvent", "(Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents;)V", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;", "handleFlightCardEvent", "(Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;)V", "Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents;", "handleGTCardInteraction", "(Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents;)V", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPToolbarData;", "getToolbarData", "()Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPToolbarData;", "Lmd0/nd2;", "multiItemSearchContextInput", "()Lmd0/nd2;", "Lcom/expedia/packages/psr/detailsPage/compose/lodging/LodgingChangeRoomInput;", "createLodgingChangeRoomInput", "()Lcom/expedia/packages/psr/detailsPage/compose/lodging/LodgingChangeRoomInput;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "Lcom/expedia/packages/udp/data/LodgingCardInput;", "getLodgingCardInput", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)Lcom/expedia/packages/udp/data/LodgingCardInput;", "Lcom/expedia/packages/udp/data/FlightCardInput;", "getFlightCardInput", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)Lcom/expedia/packages/udp/data/FlightCardInput;", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "newSession", "setUdpSessionCache", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "", "sessionId", "priceToken", "Lcom/expedia/packages/shared/data/SelectedProducts;", "selectedProducts", "invokeSelectProducts", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/packages/shared/data/SelectedProducts;)V", "sessionID", "", "Lmd0/py0;", "flightsInput", "Lmd0/k5;", "activityInput", "invokeUpdateProducts", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/k5;)V", "startUDPPerformanceTracker", "Lcom/expedia/performance/tracker/model/ScreenId;", "getScreenId", "()Lcom/expedia/performance/tracker/model/ScreenId;", "getKeyComponents", "()Ljava/util/List;", "sessionInfo", "updateCacheOnPrimersResponse", "misi", "mipt", "setupUDPCaches", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;Ljava/lang/String;)V", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEffect;", "effect", "showEffect", "(Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEffect;)V", GrowthMobileProviderImpl.MESSAGE, "showErrorToast", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewState;", "Lkotlin/ExtensionFunctionType;", "reducer", "setState", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent;", "sendEvent", "(Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent;)V", "Lci1/d;", "callBackMessage", "Lmd0/pw;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lmd0/t2;", "activities", "Lmd0/kf1;", "groundTransfers", "handleAddToPackage", "(Ljava/lang/String;Lci1/d;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "handleRemoveFromPackage", "(Ljava/lang/String;Ljava/util/List;)V", "showBackDialog", "onStartOver", "resource", "Landroid/content/Context;", "context", "handleOneKeyEvent", "(Ljava/lang/String;Landroid/content/Context;)V", "onCleared", "", "shouldShowPopupOnBackPress", "()Z", "Ltz2/w;", "getPackageUDPTracking", "()Ltz2/w;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Ltj0/c0;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "getCalendarRules", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;", "Lcom/expedia/packages/psr/network/addProduct/PackagesAddProductRepository;", "Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductRepository;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/packages/udp/performance/PackagesUDPKeyComponents;", "Law3/d0;", "_oneShotEvents", "Law3/d0;", "Law3/i0;", "oneShotEvents", "Law3/i0;", "getOneShotEvents", "()Law3/i0;", "Law3/e0;", "_viewState", "Law3/e0;", "Law3/s0;", "viewState", "Law3/s0;", "getViewState", "()Law3/s0;", "Lzv3/g;", "_effect", "Lzv3/g;", "Law3/i;", "Law3/i;", "getEffect", "()Law3/i;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "udpCachedSessionInfo", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "udpInitialSessionId", "Ljava/lang/String;", "isLoadingFirstTime", "Z", "udpCachedPriceToken", "", "udpCachedGTOfferToken", "Ljava/util/List;", "packagesLoaderState", "isUDPFlightDetailsLinkTnlEnabled$delegate", "Lkotlin/Lazy;", "isUDPFlightDetailsLinkTnlEnabled", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageUDPContainerViewModelImpl extends BaseViewModel implements PackageUDPContainerViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC88748g<PackageUDPContainerEffect> _effect;

    @NotNull
    private final InterfaceC5595d0<PackageUDPContainerEvent> _oneShotEvents;

    @NotNull
    private final InterfaceC5597e0<PackageUDPContainerViewState> _viewState;

    @NotNull
    private final PackagesAddProductRepository addProductRepository;

    @NotNull
    private final CalendarRules calendarRules;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final InterfaceC5604i<PackageUDPContainerEffect> effect;

    @NotNull
    private final InfoSiteWidgetManager infoSiteWidgetManager;
    private boolean isLoadingFirstTime;

    /* renamed from: isUDPFlightDetailsLinkTnlEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isUDPFlightDetailsLinkTnlEnabled;

    @NotNull
    private final PackagesNavigationSource navigationSource;

    @NotNull
    private final InterfaceC5605i0<PackageUDPContainerEvent> oneShotEvents;

    @NotNull
    private final InterfaceC74591w packageUDPTracking;

    @NotNull
    private final InterfaceC5597e0<Boolean> packagesLoaderState;

    @NotNull
    private final PackagesUDPKeyComponents packagesUDPKeyComponents;

    @NotNull
    private final PSRTelemetryLogger psrTelemetryLogger;

    @NotNull
    private final PackagesRemoveProductRepository removeProductRepository;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final PackagesSharedViewModel sharedViewModel;

    @NotNull
    private final SignInLauncher signInLauncher;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private List<String> udpCachedGTOfferToken;
    private String udpCachedPriceToken;
    private MultiItemSessionInfo udpCachedSessionInfo;
    private String udpInitialSessionId;

    @NotNull
    private final PSRMishopUIUpdateProductRepository updateProductRepository;

    @NotNull
    private final InterfaceC5625s0<PackageUDPContainerViewState> viewState;

    /* compiled from: PackageUDPContainerViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$handleEvents$1", m123675f = "PackageUDPContainerViewModelImpl.kt", m123676l = {186}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$handleEvents$1 */
    public static final class C170991 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: PackageUDPContainerViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$handleEvents$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ PackageUDPContainerViewModelImpl this$0;

            public AnonymousClass1(PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl) {
                this.this$0 = packageUDPContainerViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final PackageUDPContainerViewState emit$lambda$5$lambda$3(ShoppingPathPrimers shoppingPathPrimers, PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl, PackageUDPContainerViewState setState) {
                PropertyNaturalKey propertyNaturalKey;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                PackageUDPPrimersState.Success success = new PackageUDPPrimersState.Success(shoppingPathPrimers);
                LodgingCardInput lodgingCardInput = packageUDPContainerViewModelImpl.getLodgingCardInput(shoppingPathPrimers);
                PropertySearchCriteriaInput propertySearchCriteriaInput = lodgingCardInput.getPropertySearchCriteriaInput();
                PropertySearchCriteriaInput searchCriteriaWithUpdatedDate = null;
                propertyNaturalKeyInput = null;
                PropertyNaturalKeyInput propertyNaturalKeyInput = null;
                if (propertySearchCriteriaInput != null) {
                    PackagesGraphQLExtensions packagesGraphQLExtensions = PackagesGraphQLExtensions.INSTANCE;
                    ShoppingPathPrimers.PropertyPrimers propertyPrimers = shoppingPathPrimers.getPropertyPrimers();
                    if (propertyPrimers != null && (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) != null) {
                        propertyNaturalKeyInput = packagesGraphQLExtensions.toPropertyNaturalKeyInput(propertyNaturalKey);
                    }
                    searchCriteriaWithUpdatedDate = packagesGraphQLExtensions.toSearchCriteriaWithUpdatedDate(propertySearchCriteriaInput, propertyNaturalKeyInput);
                }
                return PackageUDPContainerViewState.copy$default(setState, success, LodgingCardInput.copy$default(lodgingCardInput, searchCriteriaWithUpdatedDate, null, null, null, 14, null), packageUDPContainerViewModelImpl.getFlightCardInput(shoppingPathPrimers), null, false, PackageUDPContainerEventKt.getGTData(shoppingPathPrimers, packageUDPContainerViewModelImpl.getCalendarRules(), packageUDPContainerViewModelImpl.sharedViewModel.getPackageSearchParams(), Util.toImmutableList(packageUDPContainerViewModelImpl.udpCachedGTOfferToken)), false, null, 200, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final PackageUDPContainerViewState emit$lambda$5$lambda$4(PackageUDPContainerViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return PackageUDPContainerViewState.copy$default(setState, new PackageUDPPrimersState.Error(new Throwable("Non-Empty Primer Error")), null, null, null, false, null, false, null, 254, null);
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((PackageUDPContainerEvent) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(PackageUDPContainerEvent packageUDPContainerEvent, Continuation<? super Unit> continuation) {
                if (Intrinsics.m123810e(packageUDPContainerEvent, PackageUDPContainerEvent.Refresh.INSTANCE)) {
                    MultiItemSessionInfo multiItemSessionInfo = this.this$0.udpCachedSessionInfo;
                    String str = this.this$0.udpCachedPriceToken;
                    PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl = this.this$0;
                    if (multiItemSessionInfo != null && str != null) {
                        packageUDPContainerViewModelImpl.sharedViewModel.primers(multiItemSessionInfo.getSessionId(), str);
                    }
                } else if (packageUDPContainerEvent instanceof PackageUDPContainerEvent.PackagePrimers) {
                    final ShoppingPathPrimers primers = ((PackageUDPContainerEvent.PackagePrimers) packageUDPContainerEvent).getPrimers();
                    final PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl2 = this.this$0;
                    if (primers.getPrimersError() == null) {
                        String sessionId = primers.getSessionId();
                        if (sessionId != null) {
                            if (packageUDPContainerViewModelImpl2.isLoadingFirstTime) {
                                packageUDPContainerViewModelImpl2.udpInitialSessionId = sessionId;
                            }
                            ak2 packageType = primers.getPackageType();
                            if (packageType == null) {
                                packageType = ak2.f187879h;
                            }
                            packageUDPContainerViewModelImpl2.updateCacheOnPrimersResponse(new MultiItemSessionInfo(sessionId, packageType.name()));
                        }
                        packageUDPContainerViewModelImpl2.startUDPPerformanceTracker();
                        packageUDPContainerViewModelImpl2.sharedViewModel.getSearchHandler().setUDPScreenShown(true);
                        packageUDPContainerViewModelImpl2.setState(new Function1() { // from class: com.expedia.packages.udpContainer.viewmodel.e
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackageUDPContainerViewModelImpl.C170991.AnonymousClass1.emit$lambda$5$lambda$3(primers, packageUDPContainerViewModelImpl2, (PackageUDPContainerViewState) obj);
                            }
                        });
                        packageUDPContainerViewModelImpl2.isLoadingFirstTime = false;
                    } else {
                        packageUDPContainerViewModelImpl2.setState(new Function1() { // from class: com.expedia.packages.udpContainer.viewmodel.f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackageUDPContainerViewModelImpl.C170991.AnonymousClass1.emit$lambda$5$lambda$4((PackageUDPContainerViewState) obj);
                            }
                        });
                    }
                } else if (packageUDPContainerEvent instanceof PackageUDPContainerEvent.LodgingCardInteractionEvents) {
                    this.this$0.handleLodgingCardEvent(((PackageUDPContainerEvent.LodgingCardInteractionEvents) packageUDPContainerEvent).getEvents());
                } else if (packageUDPContainerEvent instanceof PackageUDPContainerEvent.FlightCardInteractionEvents) {
                    this.this$0.handleFlightCardEvent(((PackageUDPContainerEvent.FlightCardInteractionEvents) packageUDPContainerEvent).getEvents());
                } else if (packageUDPContainerEvent instanceof PackageUDPContainerEvent.GTCarouselInteractionEvents) {
                    this.this$0.handleGTCardInteraction(((PackageUDPContainerEvent.GTCarouselInteractionEvents) packageUDPContainerEvent).getEvents());
                } else {
                    if (!(packageUDPContainerEvent instanceof PackageUDPContainerEvent.OneKeyLoyaltyBannerInteractionEvent)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    PackageUDPContainerEvent.OneKeyLoyaltyBannerInteractionEvent oneKeyLoyaltyBannerInteractionEvent = (PackageUDPContainerEvent.OneKeyLoyaltyBannerInteractionEvent) packageUDPContainerEvent;
                    this.this$0.handleOneKeyEvent(oneKeyLoyaltyBannerInteractionEvent.getResource(), oneKeyLoyaltyBannerInteractionEvent.getContext());
                }
                return Unit.f159932a;
            }
        }

        public C170991(Continuation<? super C170991> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackageUDPContainerViewModelImpl.this.new C170991(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<PackageUDPContainerEvent> oneShotEvents = PackageUDPContainerViewModelImpl.this.getOneShotEvents();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PackageUDPContainerViewModelImpl.this);
                this.label = 1;
                if (oneShotEvents.collect(anonymousClass1, this) == objM68194g) {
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
            return ((C170991) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackageUDPContainerViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$initViewState$1 */
    public static final class C171001<T> implements InterfaceC88517g {
        public C171001() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PackageUDPContainerViewState accept$lambda$0(PackageUDPContainerViewState setState) {
            Intrinsics.checkNotNullParameter(setState, "$this$setState");
            return PackageUDPContainerViewState.copy$default(setState, new PackageUDPPrimersState.Error(new Throwable("Primer Query Failed")), null, null, null, false, null, false, null, 254, null);
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(EGResult<ShoppingPathPrimers> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof EGResult.Success) {
                PackageUDPContainerViewModelImpl.this.getAction().invoke(new PackageUDPContainerEvent.PackagePrimers((ShoppingPathPrimers) ((EGResult.Success) it).getData()));
            } else {
                PackageUDPContainerViewModelImpl.this.setState(new Function1() { // from class: com.expedia.packages.udpContainer.viewmodel.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackageUDPContainerViewModelImpl.C171001.accept$lambda$0((PackageUDPContainerViewState) obj);
                    }
                });
            }
        }
    }

    /* compiled from: PackageUDPContainerViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$sendEvent$1", m123675f = "PackageUDPContainerViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$sendEvent$1 */
    public static final class C171021 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PackageUDPContainerEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C171021(PackageUDPContainerEvent packageUDPContainerEvent, Continuation<? super C171021> continuation) {
            super(2, continuation);
            this.$event = packageUDPContainerEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackageUDPContainerViewModelImpl.this.new C171021(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PackageUDPContainerViewModelImpl.this._oneShotEvents.mo25601h(this.$event);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C171021) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackageUDPContainerViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$showEffect$1", m123675f = "PackageUDPContainerViewModelImpl.kt", m123676l = {554}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$showEffect$1 */
    public static final class C171031 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PackageUDPContainerEffect $effect;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C171031(PackageUDPContainerEffect packageUDPContainerEffect, Continuation<? super C171031> continuation) {
            super(2, continuation);
            this.$effect = packageUDPContainerEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackageUDPContainerViewModelImpl.this.new C171031(this.$effect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g interfaceC88748g = PackageUDPContainerViewModelImpl.this._effect;
                PackageUDPContainerEffect packageUDPContainerEffect = this.$effect;
                this.label = 1;
                if (interfaceC88748g.mo136340t(packageUDPContainerEffect, this) == objM68194g) {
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
            return ((C171031) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PackageUDPContainerViewModelImpl(@NotNull InterfaceC74591w packageUDPTracking, @NotNull PackagesSharedViewModel sharedViewModel, @NotNull StringSource stringSource, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull CalendarRules calendarRules, @NotNull InfoSiteWidgetManager infoSiteWidgetManager, @NotNull TnLEvaluator tnLEvaluator, @NotNull PackagesNavigationSource navigationSource, @NotNull PSRTelemetryLogger psrTelemetryLogger, @NotNull PSRMishopUIUpdateProductRepository updateProductRepository, @NotNull PackagesAddProductRepository addProductRepository, @NotNull PackagesRemoveProductRepository removeProductRepository, @NotNull SignInLauncher signInLauncher, @NotNull PackagesUDPKeyComponents packagesUDPKeyComponents, @NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
        Intrinsics.checkNotNullParameter(packageUDPTracking, "packageUDPTracking");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(infoSiteWidgetManager, "infoSiteWidgetManager");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        Intrinsics.checkNotNullParameter(psrTelemetryLogger, "psrTelemetryLogger");
        Intrinsics.checkNotNullParameter(updateProductRepository, "updateProductRepository");
        Intrinsics.checkNotNullParameter(addProductRepository, "addProductRepository");
        Intrinsics.checkNotNullParameter(removeProductRepository, "removeProductRepository");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(packagesUDPKeyComponents, "packagesUDPKeyComponents");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        this.packageUDPTracking = packageUDPTracking;
        this.sharedViewModel = sharedViewModel;
        this.stringSource = stringSource;
        this.rumTrackerProvider = rumTrackerProvider;
        this.calendarRules = calendarRules;
        this.infoSiteWidgetManager = infoSiteWidgetManager;
        this.tnLEvaluator = tnLEvaluator;
        this.navigationSource = navigationSource;
        this.psrTelemetryLogger = psrTelemetryLogger;
        this.updateProductRepository = updateProductRepository;
        this.addProductRepository = addProductRepository;
        this.removeProductRepository = removeProductRepository;
        this.signInLauncher = signInLauncher;
        this.packagesUDPKeyComponents = packagesUDPKeyComponents;
        InterfaceC5595d0<PackageUDPContainerEvent> interfaceC5595d0M25715b = C5609k0.m25715b(1, 8, null, 4, null);
        this._oneShotEvents = interfaceC5595d0M25715b;
        this.oneShotEvents = interfaceC5595d0M25715b;
        InterfaceC5597e0<PackageUDPContainerViewState> interfaceC5597e0M25784a = C5629u0.m25784a(new PackageUDPContainerViewState(null, null, null, null, false, null, false, null, SuggestionResultType.REGION, null));
        this._viewState = interfaceC5597e0M25784a;
        this.viewState = interfaceC5597e0M25784a;
        InterfaceC88748g<PackageUDPContainerEffect> interfaceC88748gM278926b = C88751j.m278926b(0, null, null, 7, null);
        this._effect = interfaceC88748gM278926b;
        this.effect = C5608k.m25674Y(interfaceC88748gM278926b);
        this.compositeDisposable = new C83961b();
        this.isLoadingFirstTime = true;
        this.udpCachedGTOfferToken = new ArrayList();
        this.packagesLoaderState = C5629u0.m25784a(Boolean.FALSE);
        this.isUDPFlightDetailsLinkTnlEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udpContainer.viewmodel.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackageUDPContainerViewModelImpl.isUDPFlightDetailsLinkTnlEnabled_delegate$lambda$1(this.f54115d));
            }
        });
        initViewState();
        handleEvents();
        userLoginStateChangeListener.getUserLoginStateChanged().distinct().filter(new InterfaceC88527q() { // from class: com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackageUDPContainerViewModelImpl.this.getAction().invoke(PackageUDPContainerEvent.Refresh.INSTANCE);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_action_$lambda$0(PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl, PackageUDPContainerEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        packageUDPContainerViewModelImpl.sendEvent(it);
        return Unit.f159932a;
    }

    private final LodgingChangeRoomInput createLodgingChangeRoomInput() {
        return new LodgingChangeRoomInput(this.infoSiteWidgetManager.shouldShowPriceDetails(), false, true, null, true, false, TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null), true, true, true, TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.LEGACY_FALLBACK_DEPRECATED_ON_SUVR, false, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightCardInput getFlightCardInput(ShoppingPathPrimers shoppingPathPrimers) {
        FlightNaturalKey naturalKey;
        String sessionId = shoppingPathPrimers.getSessionId();
        if (sessionId == null) {
            sessionId = "";
        }
        ak2 packageType = shoppingPathPrimers.getPackageType();
        if (packageType == null) {
            packageType = ak2.f187879h;
        }
        ShoppingContextInput shoppingContextInput = new ShoppingContextInput(new AbstractC46506w0.Present(new MultiItemContextInput(sessionId, packageType, null, 4, null)));
        FlightsDetailComponentsCriteriaInput flightsDetailComponentCriteria = PackagesUdpExtensions.INSTANCE.getFlightsDetailComponentCriteria(shoppingPathPrimers);
        ShoppingPathPrimers.FlightPrimers flightPrimers = shoppingPathPrimers.getFlightPrimers();
        FlightNaturalKeyInput flightNaturalKeyInput = (flightPrimers == null || (naturalKey = flightPrimers.getNaturalKey()) == null) ? null : PackagesGraphQLExtensions.INSTANCE.toFlightNaturalKeyInput(naturalKey);
        MultiItemSessionInfo multiItemSessionInfo = this.udpCachedSessionInfo;
        String sessionId2 = multiItemSessionInfo != null ? multiItemSessionInfo.getSessionId() : null;
        return new FlightCardInput(flightsDetailComponentCriteria, shoppingContextInput, flightNaturalKeyInput, sessionId2 != null ? sessionId2 : "");
    }

    private final List<String> getKeyComponents() {
        return this.packagesUDPKeyComponents.getComponentsIds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LodgingCardInput getLodgingCardInput(ShoppingPathPrimers shoppingPathPrimers) {
        MultiItemSearchContextInput multiItemSearchContextInput = multiItemSearchContextInput();
        String sessionId = shoppingPathPrimers.getSessionId();
        if (sessionId == null) {
            sessionId = "";
        }
        ak2 packageType = shoppingPathPrimers.getPackageType();
        if (packageType == null) {
            packageType = ak2.f187879h;
        }
        ShoppingContextInput shoppingContextInput = new ShoppingContextInput(new AbstractC46506w0.Present(new MultiItemContextInput(sessionId, packageType, null, 4, null)));
        List<PropertySearchCriteriaInput> listM146515a = multiItemSearchContextInput.m154352c().m146515a();
        return new LodgingCardInput(listM146515a != null ? (PropertySearchCriteriaInput) CollectionsKt.firstOrNull(listM146515a) : null, shoppingContextInput, shoppingPathPrimers, createLodgingChangeRoomInput());
    }

    private final ScreenId getScreenId() {
        return ScreenId.PACKAGES_UDP;
    }

    private final PackageUDPToolbarData getToolbarData() {
        PackageSearchParams packageSearchParams = this.sharedViewModel.getPackageSearchParams();
        PackageUDPToolbarData packageUDPToolbarData = new PackageUDPToolbarData(this.stringSource.fetch(C16389R.string.packages_udp_header), null, 2, null);
        LocalDate startDate = packageSearchParams.getStartDate();
        LocalDate endDate = packageSearchParams.getEndDate();
        return (startDate == null || endDate == null) ? packageUDPToolbarData : new PackageUDPToolbarData(this.stringSource.fetch(C16389R.string.packages_udp_header), this.stringSource.template(C16389R.string.packages_udp_subheader_TEMPLATE).put(C20312i.a.f69505h, LocaleBasedDateFormatUtils.localDateToMMMdyyyy(startDate)).put(C20312i.a.f69506i, LocaleBasedDateFormatUtils.localDateToMMMdyyyy(endDate)).format().toString());
    }

    private final void handleAddToPackage(String sessionId, CallBackMessage callBackMessage, List<CarNaturalKeyInput> cars, List<ActivityNaturalKeyInput> activities, List<GroundTransfersNaturalKeyInput> groundTransfers) {
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C17094xc30808fa(null, this, sessionId, cars, activities, groundTransfers, this, callBackMessage), 3, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleAddToPackage$default(PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl, String str, CallBackMessage callBackMessage, List list, List list2, List list3, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            callBackMessage = null;
        }
        if ((i14 & 4) != 0) {
            list = null;
        }
        if ((i14 & 8) != 0) {
            list2 = null;
        }
        if ((i14 & 16) != 0) {
            list3 = null;
        }
        packageUDPContainerViewModelImpl.handleAddToPackage(str, callBackMessage, list, list2, list3);
    }

    private final void handleEvents() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C170991(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleFlightCardEvent(FlightCardCallbackEvents event) {
        FlightNaturalKeyInput fightNaturalKeyInput;
        String str;
        FlightsJourneySearchCriteria flightsJourneySearchCriteria;
        FlightsJourneySearchCriteria.FlightsSearchContext flightsSearchContext;
        String journeysContinuationId = null;
        if (!(event instanceof FlightCardCallbackEvents.ChangeFlightButtonClick)) {
            if (!(event instanceof FlightCardCallbackEvents.ChangeFareSheetAction)) {
                if (!(event instanceof FlightCardCallbackEvents.FlightDetailClick)) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            FlightCardInput flightCardInput = getViewState().getValue().getFlightCardInput();
            if (flightCardInput != null && (fightNaturalKeyInput = flightCardInput.getFightNaturalKeyInput()) != null) {
                FlightsSelectionActionFragment flightsSelectionAction = ((FlightCardCallbackEvents.ChangeFareSheetAction) event).getFlightsAction().getFlightsSelectionAction();
                FlightNaturalKeyInput flightNaturalKeyInputM155881b = FlightNaturalKeyInput.m155881b(fightNaturalKeyInput, null, null, String.valueOf(flightsSelectionAction != null ? flightsSelectionAction.getValue() : null), null, null, 27, null);
                if (flightNaturalKeyInputM155881b != null) {
                    MultiItemSessionInfo multiItemSessionInfo = this.udpCachedSessionInfo;
                    if (multiItemSessionInfo != null) {
                        invokeUpdateProducts$default(this, multiItemSessionInfo.getSessionId(), null, C41062e.m123518e(flightNaturalKeyInputM155881b), null, 10, null);
                        return;
                    }
                    return;
                }
            }
            showErrorToast$default(this, null, 1, null);
            return;
        }
        FlightCardCallbackEvents.ChangeFlightButtonClick changeFlightButtonClick = (FlightCardCallbackEvents.ChangeFlightButtonClick) event;
        FlightsAction.RelativeURI relativeURI = changeFlightButtonClick.getFlightAction().getRelativeURI();
        if (relativeURI != null) {
            String orDefault = new UriParameterExtractor(relativeURI.getRelativePath()).extractParameters().getOrDefault("misId", null);
            if (orDefault != null) {
                str = orDefault;
            } else {
                MultiItemSessionInfo multiItemSessionInfo2 = this.udpCachedSessionInfo;
                if (multiItemSessionInfo2 != null) {
                    orDefault = multiItemSessionInfo2.getSessionId();
                    str = orDefault;
                } else {
                    str = null;
                }
            }
            if (str == null) {
                showErrorToast$default(this, null, 1, null);
                return;
            }
            if (this.sharedViewModel.getIsPackageUDPBackButtonEnabled()) {
                this.sharedViewModel.getSearchHandler().getSearchResponseSubject().onNext(new Pair<>(0, Result.Loading.INSTANCE));
            }
            PackagesNavigationSource packagesNavigationSource = this.navigationSource;
            int i14 = !changeFlightButtonClick.getIsInbound() ? 1 : 0;
            FlightsAction.JourneySearchCriteria journeySearchCriteria = changeFlightButtonClick.getFlightAction().getJourneySearchCriteria();
            if (journeySearchCriteria != null && (flightsJourneySearchCriteria = journeySearchCriteria.getFlightsJourneySearchCriteria()) != null && (flightsSearchContext = flightsJourneySearchCriteria.getFlightsSearchContext()) != null) {
                journeysContinuationId = flightsSearchContext.getJourneysContinuationId();
            }
            packagesNavigationSource.handleChangeAction(new ResultsTemplateActions.PackagesStepIndicatorItemAction(i14, journeysContinuationId, str, null, EnumC59477f.f236303e, C41081x.m123629e()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleGTCardInteraction(GTCarouselCallbackEvents event) {
        String sessionId;
        MultiItemSessionInfo multiItemSessionInfo = this.udpCachedSessionInfo;
        if (multiItemSessionInfo == null || (sessionId = multiItemSessionInfo.getSessionId()) == null) {
            return;
        }
        List<String> list = this.udpCachedGTOfferToken;
        if (event instanceof GTCarouselCallbackEvents.AddGTtoPackage) {
            GTCarouselCallbackEvents.AddGTtoPackage addGTtoPackage = (GTCarouselCallbackEvents.AddGTtoPackage) event;
            CollectionsExtKt.addIfNonNull(list, addGTtoPackage.getInteraction().getPayLoad());
            handleAddToPackage$default(this, sessionId, null, null, null, C41062e.m123518e(new GroundTransfersNaturalKeyInput(addGTtoPackage.getInteraction().getPayLoad())), 14, null);
        } else {
            if (!(event instanceof GTCarouselCallbackEvents.RemoveGTFromPackage)) {
                throw new NoWhenBranchMatchedException();
            }
            GTCarouselCallbackEvents.RemoveGTFromPackage removeGTFromPackage = (GTCarouselCallbackEvents.RemoveGTFromPackage) event;
            list.remove(removeGTFromPackage.getInteraction().getPayLoad());
            handleRemoveFromPackage(sessionId, C41062e.m123518e(new GroundTransfersNaturalKeyInput(removeGTFromPackage.getInteraction().getPayLoad())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLodgingCardEvent(LodgingCardCallbackEvents event) {
        String orDefault;
        if (event instanceof LodgingCardCallbackEvents.ChangeRoomButtonClick) {
            MultiItemSessionInfo multiItemSessionInfo = this.udpCachedSessionInfo;
            if (multiItemSessionInfo != null) {
                String sessionId = multiItemSessionInfo.getSessionId();
                com.expedia.packages.udp.extensions.PackagesUdpExtensions packagesUdpExtensions = com.expedia.packages.udp.extensions.PackagesUdpExtensions.INSTANCE;
                LodgingCardCallbackEvents.ChangeRoomButtonClick changeRoomButtonClick = (LodgingCardCallbackEvents.ChangeRoomButtonClick) event;
                invokeSelectProducts(sessionId, packagesUdpExtensions.toPriceToken(changeRoomButtonClick.getRatePlan()), packagesUdpExtensions.toSelectedProducts(changeRoomButtonClick.getRatePlan()));
                return;
            }
            return;
        }
        if (event instanceof LodgingCardCallbackEvents.FooterButtonActionClick) {
            LodgingCardCallbackEvents.FooterButtonActionClick footerButtonActionClick = (LodgingCardCallbackEvents.FooterButtonActionClick) event;
            if (Intrinsics.m123810e(footerButtonActionClick.getActionId(), PackagesConstants.CHANGE_STAY_ACTION_ID)) {
                this.navigationSource.handleChangeAction(new ResultsTemplateActions.PackagesStepIndicatorItemAction(0, null, footerButtonActionClick.getMisId(), null, EnumC59477f.f236302d, C41081x.m123629e()));
                return;
            }
            return;
        }
        if (event instanceof LodgingCardCallbackEvents.RoomDetailsLinkClick) {
            MultiItemSessionInfo multiItemSessionInfo2 = this.udpCachedSessionInfo;
            if (multiItemSessionInfo2 != null) {
                String sessionId2 = multiItemSessionInfo2.getSessionId();
                com.expedia.packages.udp.extensions.PackagesUdpExtensions packagesUdpExtensions2 = com.expedia.packages.udp.extensions.PackagesUdpExtensions.INSTANCE;
                LodgingCardCallbackEvents.RoomDetailsLinkClick roomDetailsLinkClick = (LodgingCardCallbackEvents.RoomDetailsLinkClick) event;
                invokeSelectProducts(sessionId2, packagesUdpExtensions2.toPriceToken(roomDetailsLinkClick.getRatePlan()), packagesUdpExtensions2.toSelectedProducts(roomDetailsLinkClick.getRatePlan()));
                return;
            }
            return;
        }
        if (!(event instanceof LodgingCardCallbackEvents.StayDetailsLinkClick)) {
            throw new NoWhenBranchMatchedException();
        }
        LodgingCardCallbackEvents.StayDetailsLinkClick stayDetailsLinkClick = (LodgingCardCallbackEvents.StayDetailsLinkClick) event;
        if (!Intrinsics.m123810e(stayDetailsLinkClick.getLinkAction().getActionId(), "propertyDetailsId") || (orDefault = new UriParameterExtractor(stayDetailsLinkClick.getLinkAction().getResource().getValue()).extractParameters().getOrDefault("misId", null)) == null) {
            return;
        }
        this.navigationSource.navigateFromUdpToPdp(stayDetailsLinkClick.getPropertyId(), orDefault);
    }

    private final void handleRemoveFromPackage(String sessionId, List<GroundTransfersNaturalKeyInput> groundTransfers) {
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C17095xf7888d0c(null, this, sessionId, groundTransfers, this), 3, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleRemoveFromPackage$default(PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl, String str, List list, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = null;
        }
        packageUDPContainerViewModelImpl.handleRemoveFromPackage(str, list);
    }

    private final void initViewState() {
        InterfaceC83962c interfaceC83962cSubscribe = this.sharedViewModel.getPrimersResponseSubject().subscribe(new C171001());
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        setState(new Function1() { // from class: com.expedia.packages.udpContainer.viewmodel.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageUDPContainerViewModelImpl.initViewState$lambda$2(this.f54117d, (PackageUDPContainerViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageUDPContainerViewState initViewState$lambda$2(PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl, PackageUDPContainerViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return PackageUDPContainerViewState.copy$default(setState, null, null, null, packageUDPContainerViewModelImpl.getToolbarData(), false, null, packageUDPContainerViewModelImpl.sharedViewModel.getIsPackageUDPBackButtonEnabled(), null, 183, null);
    }

    private final void invokeSelectProducts(String sessionId, final String priceToken, SelectedProducts selectedProducts) {
        if (selectedProducts != null) {
            InterfaceC83962c interfaceC83962cSubscribe = this.sharedViewModel.selectProducts(null, sessionId, priceToken, selectedProducts).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl.invokeSelectProducts.1
                @Override // zs3.InterfaceC88517g
                public final void accept(EGResult<MultiItemSessionData> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response instanceof EGResult.Success) {
                        EGResult.Success success = (EGResult.Success) response;
                        if (((MultiItemSessionData) success.getData()).getErrorData() == null) {
                            MultiItemSessionInfo sessionInfo = ((MultiItemSessionData) success.getData()).getSessionInfo();
                            if (sessionInfo != null) {
                                PackageUDPContainerViewModelImpl.this.setupUDPCaches(sessionInfo, priceToken);
                            }
                            PackageUDPContainerViewModelImpl.this.getAction().invoke(PackageUDPContainerEvent.Refresh.INSTANCE);
                            return;
                        }
                    }
                    PackageUDPContainerViewModelImpl.showErrorToast$default(PackageUDPContainerViewModelImpl.this, null, 1, null);
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        }
    }

    private final void invokeUpdateProducts(String sessionID, String priceToken, List<FlightNaturalKeyInput> flightsInput, ActivityUpdateInput activityInput) {
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C17096xbcef5cad(null, this, sessionID, priceToken, flightsInput, activityInput, this), 3, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void invokeUpdateProducts$default(PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl, String str, String str2, List list, ActivityUpdateInput activityUpdateInput, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        if ((i14 & 4) != 0) {
            list = null;
        }
        if ((i14 & 8) != 0) {
            activityUpdateInput = null;
        }
        packageUDPContainerViewModelImpl.invokeUpdateProducts(str, str2, list, activityUpdateInput);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isUDPFlightDetailsLinkTnlEnabled_delegate$lambda$1(PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(packageUDPContainerViewModelImpl.tnLEvaluator, TnLMVTValue.PACKAGES_NEW_FLIGHTS_DETAILS_CARD_TEST, false, 2, null);
    }

    private final MultiItemSearchContextInput multiItemSearchContextInput() {
        return PackageSearchParamsUtilsKt.multiItemSearchContextInput(this.sharedViewModel.getPackageSearchParams(), this.calendarRules, this.psrTelemetryLogger, this.tnLEvaluator);
    }

    private final void sendEvent(PackageUDPContainerEvent event) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C171021(event, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(Function1<? super PackageUDPContainerViewState, PackageUDPContainerViewState> reducer) {
        this._viewState.setValue(reducer.invoke(getViewState().getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUdpSessionCache(MultiItemSessionInfo newSession) {
        this.udpCachedSessionInfo = newSession;
        PackagesSharedViewModel.setSession$default(this.sharedViewModel, newSession, PkgScreen.UDP, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupUDPCaches(MultiItemSessionInfo misi, String mipt) {
        if (misi != null) {
            this.udpCachedSessionInfo = misi;
        }
        if (mipt != null) {
            this.udpCachedPriceToken = mipt;
        }
    }

    public static /* synthetic */ void setupUDPCaches$default(PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl, MultiItemSessionInfo multiItemSessionInfo, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        packageUDPContainerViewModelImpl.setupUDPCaches(multiItemSessionInfo, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(PackageUDPContainerEffect effect) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C171031(effect, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorToast(String message) {
        showEffect(new PackageUDPContainerEffect.Toast(message));
    }

    public static /* synthetic */ void showErrorToast$default(PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = packageUDPContainerViewModelImpl.stringSource.fetch(C10001R.string.st_error_state_title_call_failure);
        }
        packageUDPContainerViewModelImpl.showErrorToast(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startUDPPerformanceTracker() {
        if (getViewState().getValue().isLoadingFirstTime()) {
            this.rumTrackerProvider.trackEvent(new ViewInit(getScreenId().getId(), getScreenId().getId(), getKeyComponents(), null, 8, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCacheOnPrimersResponse(final MultiItemSessionInfo sessionInfo) {
        if (!getViewState().getValue().isLoadingFirstTime()) {
            setupUDPCaches$default(this, sessionInfo, null, 2, null);
        } else {
            setState(new Function1() { // from class: com.expedia.packages.udpContainer.viewmodel.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackageUDPContainerViewModelImpl.updateCacheOnPrimersResponse$lambda$17(sessionInfo, (PackageUDPContainerViewState) obj);
                }
            });
            setupUDPCaches(sessionInfo, this.sharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightsPriceToken());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageUDPContainerViewState updateCacheOnPrimersResponse$lambda$17(MultiItemSessionInfo multiItemSessionInfo, PackageUDPContainerViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return PackageUDPContainerViewState.copy$default(setState, null, null, null, null, false, null, false, multiItemSessionInfo.getSessionId(), 127, null);
    }

    @Override // com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel
    @NotNull
    public Function1<PackageUDPContainerEvent, Unit> getAction() {
        return new Function1() { // from class: com.expedia.packages.udpContainer.viewmodel.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageUDPContainerViewModelImpl._get_action_$lambda$0(this.f54116d, (PackageUDPContainerEvent) obj);
            }
        };
    }

    @NotNull
    public final CalendarRules getCalendarRules() {
        return this.calendarRules;
    }

    @Override // com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel
    @NotNull
    public InterfaceC5604i<PackageUDPContainerEffect> getEffect() {
        return this.effect;
    }

    @NotNull
    public final InterfaceC5605i0<PackageUDPContainerEvent> getOneShotEvents() {
        return this.oneShotEvents;
    }

    @Override // com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel
    @NotNull
    public InterfaceC74591w getPackageUDPTracking() {
        return this.packageUDPTracking;
    }

    @Override // com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel
    @NotNull
    public InterfaceC5625s0<PackageUDPContainerViewState> getViewState() {
        return this.viewState;
    }

    public final void handleOneKeyEvent(@NotNull String resource, @NotNull Context context) {
        AccountTab accountTab;
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringsKt.m130301U(resource, "/createaccount", false, 2, null) || StringsKt.m130301U(resource, "/signup", false, 2, null)) {
            accountTab = AccountTab.CREATE_ACCOUNT;
        } else if (!StringsKt.m130301U(resource, "/login", false, 2, null) && !StringsKt.m130301U(resource, "/signin", false, 2, null)) {
            return;
        } else {
            accountTab = AccountTab.SIGN_IN;
        }
        this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, accountTab, false, null, null, 50, null));
    }

    @Override // com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel
    public boolean isUDPFlightDetailsLinkTnlEnabled() {
        return ((Boolean) this.isUDPFlightDetailsLinkTnlEnabled.getValue()).booleanValue();
    }

    @Override // com.expedia.packages.common.BaseViewModel, androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }

    @Override // com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel
    public void onStartOver() {
        if (this.sharedViewModel.getIsPackageUDPBackButtonEnabled()) {
            this.navigationSource.navigateUp();
        } else {
            this.navigationSource.navigateToSearch();
        }
    }

    @Override // com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel
    public boolean shouldShowPopupOnBackPress() {
        String str = this.udpInitialSessionId;
        if (str == null) {
            return false;
        }
        MultiItemSessionInfo multiItemSessionInfo = this.udpCachedSessionInfo;
        return !Intrinsics.m123810e(str, multiItemSessionInfo != null ? multiItemSessionInfo.getSessionId() : null);
    }

    @Override // com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel
    public void showBackDialog() {
        showEffect(new PackageUDPContainerEffect.BackDialog(!this.sharedViewModel.getIsPackageUDPBackButtonEnabled() ? this.stringSource.fetch(C16389R.string.package_checkout_close_dialog_title) : "", this.sharedViewModel.getIsPackageUDPBackButtonEnabled() ? this.stringSource.fetch(C16389R.string.package_checkout_back_button_dialog_message) : this.stringSource.fetch(C16389R.string.package_checkout_close_button_dialog_message)));
    }
}

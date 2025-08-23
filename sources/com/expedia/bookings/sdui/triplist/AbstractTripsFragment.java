package com.expedia.bookings.sdui.triplist;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.view.AbstractC4088e0;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4135s0;
import androidx.view.C4151y;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.egcomponents.C9494R;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.android.trips.C9867R;
import com.expedia.android.trips.databinding.TripsFragmentBinding;
import com.expedia.bookings.androidcommon.extensions.FragmentExtensionsKt;
import com.expedia.bookings.androidcommon.fragments.UserReviewRatingDialogFragmentFactory;
import com.expedia.bookings.androidcommon.inappreview.InAppReviewFactory;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgsKt;
import com.expedia.bookings.androidcommon.snackbar.SnackbarShower;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerComponentKt;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthConstants;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.util.ScreenDimensionSource;
import com.expedia.bookings.androidcommon.utils.DebugUtils;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIPageInfo;
import com.expedia.bookings.data.sdui.trips.SDUITripsAddToCalendarEventAttributes;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.MiscExtensionsKt;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.result.DisplayError;
import com.expedia.bookings.sdui.TripsEGCItemSpacer;
import com.expedia.bookings.sdui.TripsFabViewModel;
import com.expedia.bookings.sdui.TripsTopViewNavigationViewModel;
import com.expedia.bookings.sdui.TripsWishListSnackbarViewModel;
import com.expedia.bookings.sdui.dialog.OfflineDialogKt;
import com.expedia.bookings.sdui.factory.EGComponentsRecyclerViewAdapterFactory;
import com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModel;
import com.expedia.bookings.sdui.navigation.TripsNavButton;
import com.expedia.bookings.sdui.navigation.TripsRouter;
import com.expedia.bookings.sdui.qualtrics.SurveyAdapterProvider;
import com.expedia.bookings.sdui.triplist.AbstractTripsFragment;
import com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider;
import com.expedia.bookings.survey.SurveyAdapter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.PermissionsUtils;
import com.expedia.bookings.utils.SingleScrollDirectionEnforcerKt;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import com.expedia.offline.toast.TripsOfflineAppViewModel;
import com.expedia.performance.TripsPerformanceTracker;
import com.expedia.trips.common.navigation.TripsBottomNavigationBarVisibilityListener;
import com.expedia.trips.common.navigation.TripsViewArgsExtensionsKt;
import com.expedia.trips.legacy.AddToCalendarEventHandlerKt;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.play.core.review.InterfaceC19173a;
import com.google.android.play.core.review.ReviewInfo;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import db3.C21575f;
import du3.C23268a;
import j23.AbstractC36062d;
import j23.C36063e;
import j23.C36070l;
import j23.EnumC36065g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C7545j;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import md0.yd1;
import oq2.ShareBannerData;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import sw3.AbstractC70099b;
import x43.InterfaceC81566e;
import x43.InterfaceViewOnClickListenerC81572k;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: AbstractTripsFragment.kt */
@Metadata(m122959d1 = {"\u0000þ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J+\u00105\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u000304\u0018\u000103*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u000304\u0018\u000103H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00109\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J-\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010<\u001a\u00020;2\b\u0010>\u001a\u0004\u0018\u00010=2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b@\u0010AJ!\u0010C\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020?2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\bI\u0010JJ\u0015\u0010N\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u000bH\u0016¢\u0006\u0004\bP\u0010\u0004J\u000f\u0010Q\u001a\u00020\u000bH\u0016¢\u0006\u0004\bQ\u0010\u0004J\u000f\u0010R\u001a\u00020\u000bH\u0016¢\u0006\u0004\bR\u0010\u0004J\u000f\u0010S\u001a\u00020\u000bH\u0016¢\u0006\u0004\bS\u0010\u0004J\u0017\u0010V\u001a\u00020\u000b2\b\u0010U\u001a\u0004\u0018\u00010T¢\u0006\u0004\bV\u0010WJ\u0017\u0010Z\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020XH\u0004¢\u0006\u0004\bZ\u0010[J\r\u0010\\\u001a\u00020\u000b¢\u0006\u0004\b\\\u0010\u0004J\u0015\u0010]\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b]\u0010\u0018R(\u0010_\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b_\u0010`\u0012\u0004\be\u0010\u0004\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001b\u0010k\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001b\u0010p\u001a\u00020l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010h\u001a\u0004\bn\u0010oR\u001b\u0010u\u001a\u00020q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010h\u001a\u0004\bs\u0010tR\"\u0010w\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010~\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¨\u0001\u001a\u00030§\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R*\u0010¯\u0001\u001a\u00030®\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R*\u0010¶\u0001\u001a\u00030µ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R*\u0010½\u0001\u001a\u00030¼\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R*\u0010Ä\u0001\u001a\u00030Ã\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R*\u0010Ë\u0001\u001a\u00030Ê\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R*\u0010Ò\u0001\u001a\u00030Ñ\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R \u0010Ü\u0001\u001a\u00030Ø\u00018DX\u0084\u0084\u0002¢\u0006\u000f\n\u0005\bÙ\u0001\u0010h\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u001b\u0010Ý\u0001\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u001a\u0010à\u0001\u001a\u00030ß\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u001a\u0010â\u0001\u001a\u00030ß\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bâ\u0001\u0010á\u0001R\u001a\u0010ã\u0001\u001a\u00030ß\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bã\u0001\u0010á\u0001R\u001a\u0010ä\u0001\u001a\u00030ß\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bä\u0001\u0010á\u0001R\u001a\u0010å\u0001\u001a\u00030ß\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bå\u0001\u0010á\u0001R\u001a\u0010æ\u0001\u001a\u00030ß\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bæ\u0001\u0010á\u0001R\u001c\u0010è\u0001\u001a\u0005\u0018\u00010ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R3\u0010ë\u0001\u001a\u0005\u0018\u00010ê\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\bë\u0001\u0010ì\u0001\u0012\u0005\bñ\u0001\u0010\u0004\u001a\u0006\bí\u0001\u0010î\u0001\"\u0006\bï\u0001\u0010ð\u0001R3\u0010ó\u0001\u001a\u0005\u0018\u00010ò\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\bó\u0001\u0010ô\u0001\u0012\u0005\bù\u0001\u0010\u0004\u001a\u0006\bõ\u0001\u0010ö\u0001\"\u0006\b÷\u0001\u0010ø\u0001R*\u0010û\u0001\u001a\u00030ú\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bû\u0001\u0010ü\u0001\u001a\u0006\bý\u0001\u0010þ\u0001\"\u0006\bÿ\u0001\u0010\u0080\u0002R\u0016\u0010U\u001a\u00020T8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002R\u0018\u0010\u0085\u0002\u001a\u00030ç\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002R\u0018\u0010\u0089\u0002\u001a\u00030\u0086\u00028$X¤\u0004¢\u0006\b\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002R\u0017\u0010\u008a\u0002\u001a\u00020\b8$X¤\u0004¢\u0006\b\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002R\u001e\u0010\u008e\u0002\u001a\t\u0012\u0005\u0012\u00030\u0086\u0002038$X¤\u0004¢\u0006\b\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002¨\u0006\u0092\u0002²\u0006\u000e\u0010\u0090\u0002\u001a\u00030\u008f\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0091\u0002\u001a\u00030\u008f\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/AbstractTripsFragment;", "Landroidx/fragment/app/Fragment;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "Lj23/l;", "recyclerViewAdapter", "", "isTripListOrFiltered", "isLargeScreen", "", "setupItemDecoration", "(Landroidx/recyclerview/widget/RecyclerView;Lj23/l;ZZ)V", "Lcom/expedia/bookings/sdui/TripsFabViewModel;", "fab", "setupFab", "(Lcom/expedia/bookings/sdui/TripsFabViewModel;)V", "showRightCircleFloatingActionButton", "verifyIfShouldDetectScreenshot", "startScreenshotDetection", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "shareParams", "showShareBanner", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;)V", "Lx43/k;", "tripsToolbar", "Ln0/d3;", "toolBarElevationState", "setupToolbar", "(Lx43/k;Ln0/d3;)V", "swapNavIconAndRightAction", "(Lx43/k;)Lx43/k;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "", "position", "logViewTag", "(Landroidx/recyclerview/widget/LinearLayoutManager;I)V", "elementsSize", "logInnerElements", "(ILandroidx/recyclerview/widget/LinearLayoutManager;)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "animateTransition", "navigate", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;Z)V", "", "tokenUrl", "launchWalletToken", "(Ljava/lang/String;)V", "", "Lj23/d;", "filterMapIfMultiPaneEnabled", "(Ljava/util/List;)Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "ShowCenterFullWidthFloatingActionButton$trips_release", "(Lcom/expedia/bookings/sdui/TripsFabViewModel;Landroidx/compose/runtime/a;I)V", "ShowCenterFullWidthFloatingActionButton", "Lcom/expedia/bookings/data/sdui/SDUIPageInfo;", "sduiPageInfo", "showDuetSurvey", "(Lcom/expedia/bookings/data/sdui/SDUIPageInfo;)V", "onStart", "onResume", "onDestroyView", "onRefresh", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "snackbarShower", "setSnackbarShower", "(Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;)V", "", "exception", "logNonFatalError", "(Ljava/lang/Throwable;)V", "setupOfflineDialog", "launchShareSheet", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/sdui/multipane/TripsMultiPaneViewModel;", "parentViewModel$delegate", "Lkotlin/Lazy;", "getParentViewModel", "()Lcom/expedia/bookings/sdui/multipane/TripsMultiPaneViewModel;", "parentViewModel", "Lcom/expedia/offline/toast/TripsOfflineAppViewModel;", "offlineAppViewModel$delegate", "getOfflineAppViewModel", "()Lcom/expedia/offline/toast/TripsOfflineAppViewModel;", "offlineAppViewModel", "Lcom/expedia/bookings/sdui/TripsWishListSnackbarViewModel;", "tripsWishListSnackbarViewModelViewModel$delegate", "getTripsWishListSnackbarViewModelViewModel", "()Lcom/expedia/bookings/sdui/TripsWishListSnackbarViewModel;", "tripsWishListSnackbarViewModelViewModel", "Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;", "recyclerViewAdapterFactory", "Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;", "getRecyclerViewAdapterFactory", "()Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;", "setRecyclerViewAdapterFactory", "(Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;)V", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "router", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "getRouter", "()Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "setRouter", "(Lcom/expedia/bookings/sdui/navigation/TripsRouter;)V", "Lx43/e;", "toolbarRenderer", "Lx43/e;", "getToolbarRenderer", "()Lx43/e;", "setToolbarRenderer", "(Lx43/e;)V", "Lcom/expedia/bookings/androidcommon/fragments/UserReviewRatingDialogFragmentFactory;", "userReviewRatingDialogFragmentFactory", "Lcom/expedia/bookings/androidcommon/fragments/UserReviewRatingDialogFragmentFactory;", "getUserReviewRatingDialogFragmentFactory", "()Lcom/expedia/bookings/androidcommon/fragments/UserReviewRatingDialogFragmentFactory;", "setUserReviewRatingDialogFragmentFactory", "(Lcom/expedia/bookings/androidcommon/fragments/UserReviewRatingDialogFragmentFactory;)V", "Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;", "inAppReviewFactory", "Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;", "getInAppReviewFactory", "()Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;", "setInAppReviewFactory", "(Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/sdui/qualtrics/SurveyAdapterProvider;", "surveyAdapterProvider", "Lcom/expedia/bookings/sdui/qualtrics/SurveyAdapterProvider;", "getSurveyAdapterProvider", "()Lcom/expedia/bookings/sdui/qualtrics/SurveyAdapterProvider;", "setSurveyAdapterProvider", "(Lcom/expedia/bookings/sdui/qualtrics/SurveyAdapterProvider;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "setStringSource", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "logger", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "getLogger", "()Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "setLogger", "(Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)V", "Lcom/expedia/bookings/sdui/triplist/ScreenShotTripsProvider;", "screenShotTripsProvider", "Lcom/expedia/bookings/sdui/triplist/ScreenShotTripsProvider;", "getScreenShotTripsProvider", "()Lcom/expedia/bookings/sdui/triplist/ScreenShotTripsProvider;", "setScreenShotTripsProvider", "(Lcom/expedia/bookings/sdui/triplist/ScreenShotTripsProvider;)V", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "shareBannerProvider", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "getShareBannerProvider", "()Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "setShareBannerProvider", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;)V", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "screenDimensionSource", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "getScreenDimensionSource", "()Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "setScreenDimensionSource", "(Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;)V", "Lcom/expedia/performance/TripsPerformanceTracker;", "performanceTracker", "Lcom/expedia/performance/TripsPerformanceTracker;", "getPerformanceTracker", "()Lcom/expedia/performance/TripsPerformanceTracker;", "setPerformanceTracker", "(Lcom/expedia/performance/TripsPerformanceTracker;)V", "Lcom/expedia/bookings/survey/SurveyAdapter;", "surveyAdapter", "Lcom/expedia/bookings/survey/SurveyAdapter;", "getSurveyAdapter", "()Lcom/expedia/bookings/survey/SurveyAdapter;", "setSurveyAdapter", "(Lcom/expedia/bookings/survey/SurveyAdapter;)V", "Lcom/expedia/bookings/sdui/triplist/TripsFragmentViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/expedia/bookings/sdui/triplist/TripsFragmentViewModel;", "viewModel", "_snackbarShower", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "Lxv3/b2;", "snackbarJob", "Lxv3/b2;", "snackbarMessageJob", "snackbarOfflineMessageJob", "snackbarWishListMessageJob", "refreshJob", "appReviewJob", "Lcom/expedia/android/trips/databinding/TripsFragmentBinding;", "_binding", "Lcom/expedia/android/trips/databinding/TripsFragmentBinding;", "Lcom/expedia/trips/common/navigation/TripsBottomNavigationBarVisibilityListener;", "tripsBottomNavigationBarVisibilityListener", "Lcom/expedia/trips/common/navigation/TripsBottomNavigationBarVisibilityListener;", "getTripsBottomNavigationBarVisibilityListener", "()Lcom/expedia/trips/common/navigation/TripsBottomNavigationBarVisibilityListener;", "setTripsBottomNavigationBarVisibilityListener", "(Lcom/expedia/trips/common/navigation/TripsBottomNavigationBarVisibilityListener;)V", "getTripsBottomNavigationBarVisibilityListener$annotations", "Lcom/expedia/bookings/sdui/triplist/RecyclerViewChildViewManager;", "recyclerViewChildViewManager", "Lcom/expedia/bookings/sdui/triplist/RecyclerViewChildViewManager;", "getRecyclerViewChildViewManager", "()Lcom/expedia/bookings/sdui/triplist/RecyclerViewChildViewManager;", "setRecyclerViewChildViewManager", "(Lcom/expedia/bookings/sdui/triplist/RecyclerViewChildViewManager;)V", "getRecyclerViewChildViewManager$annotations", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "shareUtil", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "getShareUtil", "()Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "setShareUtil", "(Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;)V", "getSnackbarShower", "()Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "getBinding", "()Lcom/expedia/android/trips/databinding/TripsFragmentBinding;", "binding", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "getTripsViewArgs", "()Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "tripsViewArgs", "isInAModalActivity", "()Z", "getDeepLinkStack", "()Ljava/util/List;", "deepLinkStack", "Lj23/e;", "normalItemDecoration", "extendedSpacingItemDecoration", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public abstract class AbstractTripsFragment extends Fragment implements SwipeRefreshLayout.InterfaceC4786j {
    public static final int $stable = 8;
    private TripsFragmentBinding _binding;
    private SnackbarShower _snackbarShower;
    private InterfaceC84046b2 appReviewJob;
    public InAppReviewFactory inAppReviewFactory;
    public FirebaseCrashlyticsLogger logger;

    /* renamed from: offlineAppViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy offlineAppViewModel;

    /* renamed from: parentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentViewModel;
    public TripsPerformanceTracker performanceTracker;
    public EGComponentsRecyclerViewAdapterFactory recyclerViewAdapterFactory;
    private RecyclerViewChildViewManager recyclerViewChildViewManager;
    private InterfaceC84046b2 refreshJob;
    public TripsRouter router;
    public ScreenDimensionSource screenDimensionSource;
    public ScreenShotTripsProvider screenShotTripsProvider;
    public ShareBannerProvider shareBannerProvider;
    public IShareUtils shareUtil;
    private InterfaceC84046b2 snackbarJob;
    private InterfaceC84046b2 snackbarMessageJob;
    private InterfaceC84046b2 snackbarOfflineMessageJob;
    private InterfaceC84046b2 snackbarWishListMessageJob;
    public StringSource stringSource;
    public SurveyAdapter surveyAdapter;
    public SurveyAdapterProvider surveyAdapterProvider;
    public TnLEvaluator tnLEvaluator;
    public InterfaceC81566e toolbarRenderer;
    private TripsBottomNavigationBarVisibilityListener tripsBottomNavigationBarVisibilityListener;

    /* renamed from: tripsWishListSnackbarViewModelViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tripsWishListSnackbarViewModelViewModel;
    public UserReviewRatingDialogFragmentFactory userReviewRatingDialogFragmentFactory;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[yd1.values().length];
            try {
                iArr[yd1.f206689g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yd1.f206690h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$12 */
    public /* synthetic */ class C1242912 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public C1242912(Object obj) {
            super(1, obj, SwipeRefreshLayout.class, "setRefreshing", "setRefreshing(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.f159932a;
        }

        public final void invoke(boolean z14) {
            ((SwipeRefreshLayout) this.receiver).setRefreshing(z14);
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$14", m123675f = "AbstractTripsFragment.kt", m123676l = {358}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$14 */
    public static final class C1243014 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C1243014(Continuation<? super C1243014> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractTripsFragment.this.new C1243014(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Integer> displaySnackbar = AbstractTripsFragment.this.getViewModel().getDisplaySnackbar();
                final AbstractTripsFragment abstractTripsFragment = AbstractTripsFragment.this;
                InterfaceC5606j<? super Integer> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.onViewCreated.14.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(int i15, Continuation<? super Unit> continuation) {
                        if (abstractTripsFragment.getBinding().rightCircleFab.m50857p()) {
                            abstractTripsFragment.getSnackbarShower().showSnackbar(new SnackbarViewModel(null, Boxing.m123672d(i15), 0, abstractTripsFragment.getBinding().rightCircleFab, null, null, 53, null));
                        } else {
                            abstractTripsFragment.getSnackbarShower().showSnackbar(new SnackbarViewModel(null, Boxing.m123672d(i15), 0, null, null, null, 61, null));
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (displaySnackbar.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C1243014) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$15", m123675f = "AbstractTripsFragment.kt", m123676l = {373}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$15 */
    public static final class C1243115 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C1243115(Continuation<? super C1243115> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractTripsFragment.this.new C1243115(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<SnackbarViewModel> displaySnackbarMessage = AbstractTripsFragment.this.getViewModel().getDisplaySnackbarMessage();
                final AbstractTripsFragment abstractTripsFragment = AbstractTripsFragment.this;
                InterfaceC5606j<? super SnackbarViewModel> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.onViewCreated.15.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SnackbarViewModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(SnackbarViewModel snackbarViewModel, Continuation<? super Unit> continuation) {
                        abstractTripsFragment.getSnackbarShower().showSnackbar(snackbarViewModel);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (displaySnackbarMessage.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C1243115) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$16", m123675f = "AbstractTripsFragment.kt", m123676l = {381}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$16 */
    public static final class C1243216 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C1243216(Continuation<? super C1243216> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractTripsFragment.this.new C1243216(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<String> displayWishlistSnackbarMessage = AbstractTripsFragment.this.getTripsWishListSnackbarViewModelViewModel().getDisplayWishlistSnackbarMessage();
                final AbstractTripsFragment abstractTripsFragment = AbstractTripsFragment.this;
                InterfaceC5606j<? super String> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.onViewCreated.16.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        abstractTripsFragment.getSnackbarShower().showSnackbar(new SnackbarViewModel(str, null, 2000, null, null, null, 58, null));
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (displayWishlistSnackbarMessage.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C1243216) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$18", m123675f = "AbstractTripsFragment.kt", m123676l = {394}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$18 */
    public static final class C1243318 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C1243318(Continuation<? super C1243318> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractTripsFragment.this.new C1243318(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<String> displaySnackbarOfflineMessage = AbstractTripsFragment.this.getOfflineAppViewModel().getDisplaySnackbarOfflineMessage();
                final AbstractTripsFragment abstractTripsFragment = AbstractTripsFragment.this;
                InterfaceC5606j<? super String> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.onViewCreated.18.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        if (abstractTripsFragment.getBinding().rightCircleFab.m50857p()) {
                            abstractTripsFragment.getSnackbarShower().showSnackbar(new SnackbarViewModel(str, null, 0, abstractTripsFragment.getBinding().rightCircleFab, null, null, 54, null));
                        } else {
                            abstractTripsFragment.getSnackbarShower().showSnackbar(new SnackbarViewModel(str, null, 0, null, null, null, 62, null));
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (displaySnackbarOfflineMessage.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C1243318) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$19", m123675f = "AbstractTripsFragment.kt", m123676l = {411}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$19 */
    public static final class C1243419 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C1243419(Continuation<? super C1243419> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractTripsFragment.this.new C1243419(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Unit> onNetworkAvailable = AbstractTripsFragment.this.getViewModel().getOnNetworkAvailable();
                final AbstractTripsFragment abstractTripsFragment = AbstractTripsFragment.this;
                InterfaceC5606j<? super Unit> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.onViewCreated.19.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        TripsFragmentViewModel.refresh$default(abstractTripsFragment.getViewModel(), abstractTripsFragment.getTripsViewArgs(), false, 2, null);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (onNetworkAvailable.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C1243419) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$28", m123675f = "AbstractTripsFragment.kt", m123676l = {462}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$28 */
    public static final class C1243528 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C1243528(Continuation<? super C1243528> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractTripsFragment.this.new C1243528(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<SDUITripsAddToCalendarEventAttributes> addToCalendar = AbstractTripsFragment.this.getViewModel().getAddToCalendar();
                final AbstractTripsFragment abstractTripsFragment = AbstractTripsFragment.this;
                InterfaceC5606j<? super SDUITripsAddToCalendarEventAttributes> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.onViewCreated.28.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SDUITripsAddToCalendarEventAttributes) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(SDUITripsAddToCalendarEventAttributes sDUITripsAddToCalendarEventAttributes, Continuation<? super Unit> continuation) {
                        Context contextRequireContext = abstractTripsFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        if (AddToCalendarEventHandlerKt.addToCalendar(contextRequireContext, sDUITripsAddToCalendarEventAttributes) != null) {
                            abstractTripsFragment.getSnackbarShower().showSnackbar(new SnackbarViewModel(null, Boxing.m123672d(C9867R.string.added_to_calendar), 0, null, null, null, 61, null));
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (addToCalendar.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C1243528) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$30", m123675f = "AbstractTripsFragment.kt", m123676l = {475}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$30 */
    public static final class C1243630 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: AbstractTripsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$30$1", m123675f = "AbstractTripsFragment.kt", m123676l = {476}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$30$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AbstractTripsFragment this$0;

            /* compiled from: AbstractTripsFragment.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$30$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C894201<T> implements InterfaceC5606j {
                final /* synthetic */ AbstractTripsFragment this$0;

                /* compiled from: AbstractTripsFragment.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$30$1$1$2", m123675f = "AbstractTripsFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
                /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$30$1$1$2, reason: invalid class name */
                public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                    int label;
                    final /* synthetic */ AbstractTripsFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(AbstractTripsFragment abstractTripsFragment, Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                        this.this$0 = abstractTripsFragment;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass2(this.this$0, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        C23268a.m68194g();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                        this.this$0.getUserReviewRatingDialogFragmentFactory().create().show(this.this$0.requireActivity().getSupportFragmentManager(), "USER_REVIEW_DIALOG");
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                public C894201(AbstractTripsFragment abstractTripsFragment) {
                    this.this$0 = abstractTripsFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit emit$lambda$1$lambda$0(AbstractTripsFragment abstractTripsFragment, Activity activity, InterfaceC19173a reviewManager, ReviewInfo reviewInfo) {
                    Intrinsics.checkNotNullParameter(reviewManager, "reviewManager");
                    Intrinsics.checkNotNullParameter(reviewInfo, "reviewInfo");
                    abstractTripsFragment.getViewModel().inAppReviewTrackingTripBoardCreationImpression();
                    reviewManager.mo52212b(activity, reviewInfo);
                    return Unit.f159932a;
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return emit(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) continuation);
                }

                public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                    final Activity activity;
                    if (z14) {
                        if (TnLEvaluator.DefaultImpls.isVariant$default(this.this$0.getTnLEvaluator(), TnLMVTValue.IN_APP_REVIEW_PROMPT_FEATURE_GATE, false, 2, null)) {
                            FragmentActivity activity2 = this.this$0.getActivity();
                            if (activity2 != null && (activity = ContextExtensionsKt.activity(activity2)) != null) {
                                final AbstractTripsFragment abstractTripsFragment = this.this$0;
                                abstractTripsFragment.getInAppReviewFactory().create(new Function2() { // from class: com.expedia.bookings.sdui.triplist.y
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return AbstractTripsFragment.C1243630.AnonymousClass1.C894201.emit$lambda$1$lambda$0(abstractTripsFragment, activity, (InterfaceC19173a) obj, (ReviewInfo) obj2);
                                    }
                                });
                            }
                        } else {
                            C84086k.m264625d(C4151y.m18797a(this.this$0), null, null, new AnonymousClass2(this.this$0, null), 3, null);
                        }
                    }
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AbstractTripsFragment abstractTripsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = abstractTripsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5605i0<Boolean> displayAppReviewPrompt = this.this$0.getViewModel().getDisplayAppReviewPrompt();
                    C894201 c894201 = new C894201(this.this$0);
                    this.label = 1;
                    if (displayAppReviewPrompt.collect(c894201, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C1243630(Continuation<? super C1243630> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractTripsFragment.this.new C1243630(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = AbstractTripsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(AbstractTripsFragment.this, null);
                this.label = 1;
                if (C4124p0.m18742b(viewLifecycleOwner, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C1243630) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$31", m123675f = "AbstractTripsFragment.kt", m123676l = {497}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$31 */
    public static final class C1243731 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C1243731(Continuation<? super C1243731> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractTripsFragment.this.new C1243731(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<StateShareParams> inviteToTrip = AbstractTripsFragment.this.getViewModel().getInviteToTrip();
                final AbstractTripsFragment abstractTripsFragment = AbstractTripsFragment.this;
                InterfaceC5606j<? super StateShareParams> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.onViewCreated.31.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((StateShareParams) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(StateShareParams stateShareParams, Continuation<? super Unit> continuation) {
                        ShareParams shareParams = stateShareParams.getShareParams();
                        if (shareParams != null) {
                            abstractTripsFragment.launchShareSheet(shareParams);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (inviteToTrip.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C1243731) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$setupOfflineDialog$1", m123675f = "AbstractTripsFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$setupOfflineDialog$1 */
    public static final class C124391 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ComposeView $offlineDialog;
        final /* synthetic */ InterfaceC53449i1<Boolean> $showDialogState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C124391(ComposeView composeView, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super C124391> continuation) {
            super(2, continuation);
            this.$offlineDialog = composeView;
            this.$showDialogState = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C124391(this.$offlineDialog, this.$showDialogState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ComposeView composeView = this.$offlineDialog;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showDialogState;
            composeView.setContent(C76975c.m241306c(1868479771, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.setupOfflineDialog.1.1

                /* compiled from: AbstractTripsFragment.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$setupOfflineDialog$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C894211 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ InterfaceC53449i1<Boolean> $showDialogState;

                    public C894211(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                        this.$showDialogState = interfaceC53449i1;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1) {
                        interfaceC53449i1.setValue(Boolean.FALSE);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1095356171, i14, -1, "com.expedia.bookings.sdui.triplist.AbstractTripsFragment.setupOfflineDialog.<anonymous>.<anonymous>.<anonymous> (AbstractTripsFragment.kt:803)");
                        }
                        interfaceC3048a.mo12271u(1863386221);
                        boolean zMo12268t = interfaceC3048a.mo12268t(this.$showDialogState);
                        final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showDialogState;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: com.expedia.bookings.sdui.triplist.z
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AbstractTripsFragment.C124391.AnonymousClass1.C894211.invoke$lambda$1$lambda$0(interfaceC53449i1);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        OfflineDialogKt.OfflineDialog((Function0) objMo12199O, interfaceC3048a, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1868479771, i14, -1, "com.expedia.bookings.sdui.triplist.AbstractTripsFragment.setupOfflineDialog.<anonymous>.<anonymous> (AbstractTripsFragment.kt:801)");
                    }
                    if (interfaceC53449i1.getValue().booleanValue()) {
                        AppThemeKt.AppTheme(C76975c.m241308e(1095356171, true, new C894211(interfaceC53449i1), interfaceC3048a, 54), interfaceC3048a, 6);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C124391) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$startScreenshotDetection$1", m123675f = "AbstractTripsFragment.kt", m123676l = {628}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$startScreenshotDetection$1 */
    public static final class C124411 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $tripId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C124411(String str, Continuation<? super C124411> continuation) {
            super(2, continuation);
            this.$tripId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractTripsFragment.this.new C124411(this.$tripId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<Uri> uriScreenshot = AbstractTripsFragment.this.getScreenShotTripsProvider().getScreenshotDetector().getUriScreenshot();
                final AbstractTripsFragment abstractTripsFragment = AbstractTripsFragment.this;
                final String str = this.$tripId;
                InterfaceC5606j<? super Uri> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.startScreenshotDetection.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Uri) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Uri uri, Continuation<? super Unit> continuation) {
                        if (uri != null) {
                            AbstractTripsFragment abstractTripsFragment2 = abstractTripsFragment;
                            Object objCallCreateTripInviteService = abstractTripsFragment2.getScreenShotTripsProvider().callCreateTripInviteService(str, Constants.PAGE_NAME_TRIP_ITEM_DETAILS, GrowthConstants.PAGE_NAME_TRIPS_ITEM_DETAILS, continuation);
                            if (objCallCreateTripInviteService == C23268a.m68194g()) {
                                return objCallCreateTripInviteService;
                            }
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (uriScreenshot.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C124411) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$startScreenshotDetection$2", m123675f = "AbstractTripsFragment.kt", m123676l = {635}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$startScreenshotDetection$2 */
    public static final class C124422 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C124422(Continuation<? super C124422> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C124422 c124422 = AbstractTripsFragment.this.new C124422(continuation);
            c124422.L$0 = obj;
            return c124422;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                InterfaceC5605i0<StateShareParams> tripsShareData = AbstractTripsFragment.this.getScreenShotTripsProvider().getTripInviteProvider().getTripsShareData();
                final AbstractTripsFragment abstractTripsFragment = AbstractTripsFragment.this;
                InterfaceC5606j<? super StateShareParams> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.startScreenshotDetection.2.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((StateShareParams) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(StateShareParams stateShareParams, Continuation<? super Unit> continuation) {
                        String string;
                        ShareParams shareParams = stateShareParams.getShareParams();
                        if (shareParams != null) {
                            AbstractTripsFragment abstractTripsFragment2 = abstractTripsFragment;
                            if (abstractTripsFragment2.getScreenShotTripsProvider().isVariant1()) {
                                ScreenShotTripsProvider screenShotTripsProvider = abstractTripsFragment2.getScreenShotTripsProvider();
                                Context contextRequireContext = abstractTripsFragment2.requireContext();
                                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                                ScreenShotTripsProvider.DefaultImpls.showIntentWithText$default(screenShotTripsProvider, contextRequireContext, shareParams, null, 4, null);
                            } else if (abstractTripsFragment2.getScreenShotTripsProvider().isVariant2()) {
                                abstractTripsFragment2.showShareBanner(shareParams);
                            }
                        } else {
                            AbstractTripsFragment abstractTripsFragment3 = abstractTripsFragment;
                            Exception error = stateShareParams.getError();
                            if (error == null || (string = error.getMessage()) == null) {
                                Context context = abstractTripsFragment3.getContext();
                                string = context != null ? context.getString(C9867R.string.sdui_snackbar_error_default) : null;
                                if (string == null) {
                                    string = "";
                                }
                            }
                            ScreenShotTripsProvider screenShotTripsProvider2 = abstractTripsFragment3.getScreenShotTripsProvider();
                            Context contextRequireContext2 = abstractTripsFragment3.requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                            screenShotTripsProvider2.showInfoSnackBar(string, contextRequireContext2);
                            abstractTripsFragment3.getViewModel().trackInviteToYourTripError();
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (tripsShareData.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C124422) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$verifyIfShouldDetectScreenshot$1", m123675f = "AbstractTripsFragment.kt", m123676l = {610}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$verifyIfShouldDetectScreenshot$1 */
    public static final class C124431 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: AbstractTripsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.AbstractTripsFragment$verifyIfShouldDetectScreenshot$1$1", m123675f = "AbstractTripsFragment.kt", m123676l = {611}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$verifyIfShouldDetectScreenshot$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AbstractTripsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AbstractTripsFragment abstractTripsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = abstractTripsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5625s0<Boolean> shouldDetectScreenshot = this.this$0.getViewModel().getShouldDetectScreenshot();
                    final AbstractTripsFragment abstractTripsFragment = this.this$0;
                    InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.verifyIfShouldDetectScreenshot.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                            if (z14) {
                                abstractTripsFragment.startScreenshotDetection();
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (shouldDetectScreenshot.collect(interfaceC5606j, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C124431(Continuation<? super C124431> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractTripsFragment.this.new C124431(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractTripsFragment abstractTripsFragment = AbstractTripsFragment.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(abstractTripsFragment, null);
                this.label = 1;
                if (C4124p0.m18742b(abstractTripsFragment, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C124431) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AbstractTripsFragment() {
        final Function0 function0 = null;
        this.parentViewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsMultiPaneViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                if (function02 != null && (abstractC78835a = (AbstractC78835a) function02.invoke()) != null) {
                    return abstractC78835a;
                }
                AbstractC78835a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0() { // from class: com.expedia.bookings.sdui.triplist.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49078d.getViewModelFactory();
            }
        });
        this.offlineAppViewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsOfflineAppViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$special$$inlined$activityViewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                if (function02 != null && (abstractC78835a = (AbstractC78835a) function02.invoke()) != null) {
                    return abstractC78835a;
                }
                AbstractC78835a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0() { // from class: com.expedia.bookings.sdui.triplist.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49080d.getViewModelFactory();
            }
        });
        this.tripsWishListSnackbarViewModelViewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsWishListSnackbarViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$special$$inlined$activityViewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$special$$inlined$activityViewModels$default$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                if (function02 != null && (abstractC78835a = (AbstractC78835a) function02.invoke()) != null) {
                    return abstractC78835a;
                }
                AbstractC78835a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0() { // from class: com.expedia.bookings.sdui.triplist.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49081d.getViewModelFactory();
            }
        });
        Function0 function02 = new Function0() { // from class: com.expedia.bookings.sdui.triplist.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49083d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function03.invoke();
            }
        });
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = C4030r0.m18441c(lazyM122955a).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function0;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, function02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowCenterFullWidthFloatingActionButton$lambda$38(AbstractTripsFragment abstractTripsFragment, TripsFabViewModel tripsFabViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        abstractTripsFragment.ShowCenterFullWidthFloatingActionButton$trips_release(tripsFabViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<AbstractC36062d<?>> filterMapIfMultiPaneEnabled(List<? extends AbstractC36062d<?>> list) {
        if (!getParentViewModel().isMultiPaneEnabled().getValue().booleanValue()) {
            return list;
        }
        if (list == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC36062d abstractC36062d = (AbstractC36062d) obj;
            if (abstractC36062d.getId() != EnumC36065g.f138318k.ordinal() && abstractC36062d.getId() != EnumC36065g.f138326s.ordinal()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TripsFragmentBinding getBinding() {
        TripsFragmentBinding tripsFragmentBinding = this._binding;
        Intrinsics.m123812g(tripsFragmentBinding);
        return tripsFragmentBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TripsOfflineAppViewModel getOfflineAppViewModel() {
        return (TripsOfflineAppViewModel) this.offlineAppViewModel.getValue();
    }

    private final TripsMultiPaneViewModel getParentViewModel() {
        return (TripsMultiPaneViewModel) this.parentViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SnackbarShower getSnackbarShower() {
        SnackbarShower snackbarShower = this._snackbarShower;
        Intrinsics.m123812g(snackbarShower);
        return snackbarShower;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TripsWishListSnackbarViewModel getTripsWishListSnackbarViewModelViewModel() {
        return (TripsWishListSnackbarViewModel) this.tripsWishListSnackbarViewModelViewModel.getValue();
    }

    private final void launchWalletToken(String tokenUrl) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(tokenUrl)));
    }

    private final void logInnerElements(int elementsSize, LinearLayoutManager layoutManager) {
        Iterator<Integer> it = C41123b.m123966D(0, elementsSize).iterator();
        while (it.hasNext()) {
            Object tag = null;
            View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(((IntIterator) it).nextInt()) : null;
            TripsFragmentViewModel viewModel = getViewModel();
            int id4 = viewFindViewByPosition != null ? viewFindViewByPosition.getId() : -1;
            if (viewFindViewByPosition != null) {
                tag = viewFindViewByPosition.getTag();
            }
            viewModel.logTag(id4, tag);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logViewTag(LinearLayoutManager layoutManager, int position) {
        List<AbstractC36062d<?>> currentList;
        View viewFindViewByPosition = layoutManager.findViewByPosition(position);
        if (viewFindViewByPosition != null) {
            if (viewFindViewByPosition.getId() != C9494R.id.eg_carousel_container) {
                getViewModel().logTag(viewFindViewByPosition.getId(), viewFindViewByPosition.getTag());
                return;
            }
            RecyclerView recyclerView = (RecyclerView) viewFindViewByPosition.findViewById(C9494R.id.eg_carousel_recycler_view);
            RecyclerView.AbstractC4670h adapter = recyclerView.getAdapter();
            C36070l c36070l = adapter instanceof C36070l ? (C36070l) adapter : null;
            int size = (c36070l == null || (currentList = c36070l.getCurrentList()) == null) ? 0 : currentList.size();
            if (c36070l == null || !c36070l.getIsFirstLoad()) {
                return;
            }
            RecyclerView.AbstractC4678p layoutManager2 = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
            if (linearLayoutManager != null) {
                logInnerElements(size, linearLayoutManager);
                c36070l.m107946g(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigate(TripsAction action, boolean animateTransition) {
        TripsRouter router = getRouter();
        C33747p c33747pM115975a = C38792d.m115975a(this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        router.navigate(action, c33747pM115975a, contextRequireContext, animateTransition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10(AbstractTripsFragment abstractTripsFragment, InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k) {
        abstractTripsFragment.setupToolbar(interfaceViewOnClickListenerC81572k, abstractTripsFragment.getViewModel().getShowToolbarTitleState());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$12(AbstractTripsFragment abstractTripsFragment, SnackbarViewModel snackbarViewModel) {
        if (snackbarViewModel != null) {
            abstractTripsFragment.getSnackbarShower().showSnackbar(snackbarViewModel);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13(AbstractTripsFragment abstractTripsFragment, C36070l c36070l, List list) {
        Intrinsics.m123812g(list);
        if (!list.isEmpty()) {
            LinearLayout skeletonContainer = abstractTripsFragment.getBinding().skeleton.skeletonContainer;
            Intrinsics.checkNotNullExpressionValue(skeletonContainer, "skeletonContainer");
            skeletonContainer.setVisibility(8);
        }
        abstractTripsFragment.getBinding().recyclerView.clearFocus();
        if (abstractTripsFragment.getTripsViewArgs() instanceof TripsViewArgs.ItemDetails) {
            list = abstractTripsFragment.filterMapIfMultiPaneEnabled(list);
        }
        c36070l.submitList(list);
        ViewExtensionsKt.setFocusForView(abstractTripsFragment.getBinding().toolbar.getToolbarNavIcon());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14(AbstractTripsFragment abstractTripsFragment, Boolean bool) {
        List<AbstractC36062d<?>> listM18665f = abstractTripsFragment.getViewModel().getListItems().m18665f();
        if (listM18665f == null || listM18665f.isEmpty()) {
            UDSFloatingLoader loadingIndicator = abstractTripsFragment.getBinding().loadingIndicator;
            Intrinsics.checkNotNullExpressionValue(loadingIndicator, "loadingIndicator");
            loadingIndicator.setVisibility(8);
        } else {
            UDSFloatingLoader loadingIndicator2 = abstractTripsFragment.getBinding().loadingIndicator;
            Intrinsics.checkNotNullExpressionValue(loadingIndicator2, "loadingIndicator");
            loadingIndicator2.setVisibility(bool.booleanValue() ? 0 : 8);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$15(AbstractTripsFragment abstractTripsFragment, Boolean bool) {
        UDSFloatingLoader loadingIndicator = abstractTripsFragment.getBinding().loadingIndicator;
        Intrinsics.checkNotNullExpressionValue(loadingIndicator, "loadingIndicator");
        loadingIndicator.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$17(AbstractTripsFragment abstractTripsFragment, List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                abstractTripsFragment.setupFab((TripsFabViewModel) it.next());
                arrayList.add(Unit.f159932a);
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$18(AbstractTripsFragment abstractTripsFragment, View view) {
        TripsFragmentViewModel.refresh$default(abstractTripsFragment.getViewModel(), abstractTripsFragment.getTripsViewArgs(), false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$19(AbstractTripsFragment abstractTripsFragment, Boolean bool) {
        C33747p c33747pM115975a = C38792d.m115975a(abstractTripsFragment);
        abstractTripsFragment.getRouter().closeTripsDialogIfOpen(c33747pM115975a);
        if (Intrinsics.m123810e(bool, Boolean.TRUE)) {
            c33747pM115975a.m100267O(C9867R.id.loader_dialog);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$20(AbstractTripsFragment abstractTripsFragment, DisplayError displayError) {
        if (displayError instanceof DisplayError.Hidden) {
            ConstraintLayout errorContainer = abstractTripsFragment.getBinding().errorLayout.errorContainer;
            Intrinsics.checkNotNullExpressionValue(errorContainer, "errorContainer");
            errorContainer.setVisibility(8);
        } else {
            if (!(displayError instanceof DisplayError.Visible)) {
                throw new NoWhenBranchMatchedException();
            }
            abstractTripsFragment.getBinding().errorLayout.errorTitleTextview.setText(((DisplayError.Visible) displayError).getMessage());
            ConstraintLayout errorContainer2 = abstractTripsFragment.getBinding().errorLayout.errorContainer;
            Intrinsics.checkNotNullExpressionValue(errorContainer2, "errorContainer");
            errorContainer2.setVisibility(0);
            LinearLayout skeletonContainer = abstractTripsFragment.getBinding().skeleton.skeletonContainer;
            Intrinsics.checkNotNullExpressionValue(skeletonContainer, "skeletonContainer");
            skeletonContainer.setVisibility(8);
        }
        Unit unit = Unit.f159932a;
        MiscExtensionsKt.getExhaustive(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$22(AbstractTripsFragment abstractTripsFragment, Long l14) {
        TripsOfflineAppViewModel offlineAppViewModel = abstractTripsFragment.getOfflineAppViewModel();
        Intrinsics.m123812g(l14);
        offlineAppViewModel.setDateTime(l14.longValue());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$29(final AbstractTripsFragment abstractTripsFragment, final SDUIPageInfo sDUIPageInfo) {
        if ((abstractTripsFragment.getTripsViewArgs() instanceof TripsViewArgs.ItemDetails) && sDUIPageInfo != null) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.expedia.bookings.sdui.triplist.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f49103d.showDuetSurvey(sDUIPageInfo);
                }
            }, 5000L);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$30(AbstractTripsFragment abstractTripsFragment, String str) {
        Intrinsics.m123812g(str);
        abstractTripsFragment.launchWalletToken(str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$31(AbstractTripsFragment abstractTripsFragment, Boolean bool) {
        if (bool.booleanValue()) {
            PermissionsUtils permissionsUtils = PermissionsUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = abstractTripsFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            permissionsUtils.requestCalendarPermission(fragmentActivityRequireActivity);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onViewCreated$lambda$9$lambda$8(com.expedia.bookings.sdui.triplist.AbstractTripsFragment r0, androidx.recyclerview.widget.LinearLayoutManager r1, j23.C36070l r2, android.view.View r3, int r4, int r5, int r6, int r7) {
        /*
            com.expedia.bookings.sdui.triplist.TripsFragmentViewModel r3 = r0.getViewModel()
            r3.onScrollChanged(r5, r7)
            com.expedia.bookings.sdui.triplist.TripsFragmentViewModel r3 = r0.getViewModel()
            androidx.lifecycle.e0 r3 = r3.isInAModalActivity()
            java.lang.Object r3 = r3.m18665f()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r4)
            if (r3 != 0) goto L25
            com.expedia.bookings.androidcommon.navigation.TripsViewArgs r3 = r0.getTripsViewArgs()
            boolean r3 = r3 instanceof com.expedia.bookings.androidcommon.navigation.TripsViewArgs.Trips
            if (r3 != 0) goto L24
            goto L25
        L24:
            return
        L25:
            int r3 = r1.findFirstVisibleItemPosition()
            int r4 = r1.findLastVisibleItemPosition()
            int r1 = r1.getItemCount()
            r5 = 1
            if (r1 <= 0) goto L66
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            r1.<init>(r3, r4)
            boolean r3 = r1 instanceof java.util.Collection
            if (r3 == 0) goto L47
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L47
            goto L66
        L47:
            java.util.Iterator r1 = r1.iterator()
        L4b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L66
            r3 = r1
            kotlin.collections.IntIterator r3 = (kotlin.collections.IntIterator) r3
            int r3 = r3.nextInt()
            int r3 = r2.getItemViewType(r3)
            j23.g r4 = j23.EnumC36065g.f138290N0
            int r4 = r4.ordinal()
            if (r3 != r4) goto L4b
            r1 = r5
            goto L67
        L66:
            r1 = 0
        L67:
            com.expedia.bookings.sdui.triplist.TripsFragmentViewModel r0 = r0.getViewModel()
            r1 = r1 ^ r5
            r0.setToolbarTitleState(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.onViewCreated$lambda$9$lambda$8(com.expedia.bookings.sdui.triplist.AbstractTripsFragment, androidx.recyclerview.widget.LinearLayoutManager, j23.l, android.view.View, int, int, int, int):void");
    }

    private final void setupFab(final TripsFabViewModel fab) {
        yd1 floatingButtonType = fab != null ? fab.getFloatingButtonType() : null;
        int i14 = floatingButtonType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[floatingButtonType.ordinal()];
        if (i14 == 1) {
            showRightCircleFloatingActionButton(fab);
        } else if (i14 != 2) {
            getBinding().rightCircleFab.m50853l();
        } else {
            getBinding().centerFullWidthFab.setContent(C76975c.m241306c(1218459677, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.setupFab.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i15) {
                    if ((i15 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1218459677, i15, -1, "com.expedia.bookings.sdui.triplist.AbstractTripsFragment.setupFab.<anonymous> (AbstractTripsFragment.kt:557)");
                    }
                    AbstractTripsFragment.this.ShowCenterFullWidthFloatingActionButton$trips_release(fab, interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
    }

    private final void setupItemDecoration(final RecyclerView recyclerView, final C36070l c36070l, final boolean z14, final boolean z15) {
        final Lazy lazyM122956b = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.triplist.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractTripsFragment.setupItemDecoration$lambda$32(recyclerView, this, c36070l, z14, z15);
            }
        });
        final Lazy lazyM122956b2 = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.triplist.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractTripsFragment.setupItemDecoration$lambda$34(recyclerView, this, c36070l, z14, z15);
            }
        });
        getViewModel().getFab().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.setupItemDecoration$lambda$37(recyclerView, lazyM122956b2, lazyM122956b, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C36063e setupItemDecoration$lambda$32(RecyclerView recyclerView, AbstractTripsFragment abstractTripsFragment, C36070l c36070l, boolean z14, boolean z15) {
        Resources resources = recyclerView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return new C36063e(new TripsEGCItemSpacer(resources, abstractTripsFragment.getScreenDimensionSource(), null, c36070l, Boolean.valueOf(z14 && z15), abstractTripsFragment.getViewModel().getIsAdaptiveLayoutExperimentVariant()));
    }

    private static final C36063e setupItemDecoration$lambda$33(Lazy<C36063e> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C36063e setupItemDecoration$lambda$34(RecyclerView recyclerView, AbstractTripsFragment abstractTripsFragment, C36070l c36070l, boolean z14, boolean z15) {
        Resources resources = recyclerView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return new C36063e(new TripsEGCItemSpacer(resources, abstractTripsFragment.getScreenDimensionSource(), Integer.valueOf(recyclerView.getResources().getDimensionPixelSize(C18515R.dimen.spacing__16x)), c36070l, Boolean.valueOf(z14 && z15), abstractTripsFragment.getViewModel().getIsAdaptiveLayoutExperimentVariant()));
    }

    private static final C36063e setupItemDecoration$lambda$35(Lazy<C36063e> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupItemDecoration$lambda$37(RecyclerView recyclerView, Lazy lazy, Lazy lazy2, List list) {
        Intrinsics.m123812g(list);
        List<TripsFabViewModel> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            C7545j.m31529a(recyclerView);
            recyclerView.addItemDecoration(setupItemDecoration$lambda$33(lazy2));
        } else {
            for (TripsFabViewModel tripsFabViewModel : list2) {
                if ((tripsFabViewModel != null ? tripsFabViewModel.getFloatingButtonType() : null) == yd1.f206690h) {
                    C7545j.m31529a(recyclerView);
                    recyclerView.addItemDecoration(setupItemDecoration$lambda$35(lazy));
                    break;
                }
            }
            C7545j.m31529a(recyclerView);
            recyclerView.addItemDecoration(setupItemDecoration$lambda$33(lazy2));
        }
        return Unit.f159932a;
    }

    private final void setupToolbar(InterfaceViewOnClickListenerC81572k tripsToolbar, InterfaceC53426d3<Boolean> toolBarElevationState) {
        if (Intrinsics.m123810e(getViewModel().isInAModalActivity().m18665f(), Boolean.TRUE)) {
            tripsToolbar = swapNavIconAndRightAction(tripsToolbar);
        }
        InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k = tripsToolbar;
        getBinding().toolbar.setVisibility(8);
        if ((getTripsViewArgs() instanceof TripsViewArgs.Trips) && Intrinsics.m123810e(getViewModel().isInAModalActivity().m18665f(), Boolean.FALSE)) {
            getBinding().appBar.setLiftOnScroll(false);
            getBinding().recyclerView.setClipToPadding(false);
            getBinding().recyclerView.setPadding(getBinding().recyclerView.getPaddingLeft(), DeviceUtils.dpToPx(getContext(), 56), getBinding().recyclerView.getPaddingRight(), getBinding().recyclerView.getPaddingBottom());
        } else {
            InterfaceC81566e toolbarRenderer = getToolbarRenderer();
            ComposeView composeToolbarContainer = getBinding().composeToolbarContainer;
            Intrinsics.checkNotNullExpressionValue(composeToolbarContainer, "composeToolbarContainer");
            InterfaceC81566e.a.m258260a(toolbarRenderer, interfaceViewOnClickListenerC81572k, toolBarElevationState, composeToolbarContainer, null, true, 8, null);
        }
    }

    private final void showRightCircleFloatingActionButton(TripsFabViewModel fab) {
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        BuildConfigProvider buildConfigProvider = applicationContext instanceof BuildConfigProvider ? (BuildConfigProvider) applicationContext : null;
        boolean zIsLegacyBrand = buildConfigProvider != null ? DebugUtils.isLegacyBrand(buildConfigProvider) : false;
        FloatingActionButton floatingActionButton = getBinding().rightCircleFab;
        if (zIsLegacyBrand) {
            Context context2 = floatingActionButton.getContext();
            floatingActionButton.setBackgroundTintList(context2 != null ? context2.getColorStateList(C18515R.color.button__floating__default__background_color) : null);
            Context context3 = floatingActionButton.getContext();
            floatingActionButton.setImageTintList(context3 != null ? context3.getColorStateList(C18515R.color.button__floating__active__icon__fill_color) : null);
        } else {
            DrawableResource.ResIdHolder icon = fab.getIcon();
            if (icon != null) {
                floatingActionButton.setImageResource(icon.getId());
            }
        }
        DrawableResource.ResIdHolder icon2 = fab.getIcon();
        floatingActionButton.setContentDescription(icon2 != null ? icon2.getContentDescription() : null);
        floatingActionButton.m50860s();
        floatingActionButton.setOnClickListener(fab);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showShareBanner(final ShareParams shareParams) {
        View view = getView();
        ComposeView composeView = view != null ? (ComposeView) view.findViewById(C9867R.id.share_banner_container) : null;
        getShareBannerProvider().getShareBannerViewModel().setShowValue(true);
        ShareBannerViewModel.DefaultImpls.trackImpressionEvent$default(getShareBannerProvider().getShareBannerViewModel(), Constants.PAGE_NAME_TRIP_ITEM_DETAILS, null, null, 6, null);
        if (composeView != null) {
            composeView.setContent(C76975c.m241306c(760325097, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment.showShareBanner.1

                /* compiled from: AbstractTripsFragment.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$showShareBanner$1$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ ShareParams $shareParams;
                    final /* synthetic */ AbstractTripsFragment this$0;

                    public AnonymousClass1(AbstractTripsFragment abstractTripsFragment, ShareParams shareParams) {
                        this.this$0 = abstractTripsFragment;
                        this.$shareParams = shareParams;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(AbstractTripsFragment abstractTripsFragment, ShareParams shareParams) {
                        ScreenShotTripsProvider screenShotTripsProvider = abstractTripsFragment.getScreenShotTripsProvider();
                        Context contextRequireContext = abstractTripsFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        ScreenShotTripsProvider.DefaultImpls.showIntentWithText$default(screenShotTripsProvider, contextRequireContext, shareParams, null, 4, null);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1193639394, i14, -1, "com.expedia.bookings.sdui.triplist.AbstractTripsFragment.showShareBanner.<anonymous>.<anonymous> (AbstractTripsFragment.kt:656)");
                        }
                        ShareBannerData shareBannerData = this.this$0.getShareBannerProvider().getShareBannerData();
                        ShareBannerViewModel shareBannerViewModel = this.this$0.getShareBannerProvider().getShareBannerViewModel();
                        interfaceC3048a.mo12271u(-1682922180);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$shareParams);
                        final AbstractTripsFragment abstractTripsFragment = this.this$0;
                        final ShareParams shareParams = this.$shareParams;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: com.expedia.bookings.sdui.triplist.a0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AbstractTripsFragment.C124401.AnonymousClass1.invoke$lambda$1$lambda$0(abstractTripsFragment, shareParams);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        ShareBannerComponentKt.ShareBannerComponent(shareBannerData, shareBannerViewModel, Constants.PAGE_NAME_TRIP_ITEM_DETAILS, null, null, null, null, null, (Function0) objMo12199O, interfaceC3048a, ShareBannerData.f231588e | 384, 248);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(760325097, i14, -1, "com.expedia.bookings.sdui.triplist.AbstractTripsFragment.showShareBanner.<anonymous> (AbstractTripsFragment.kt:655)");
                    }
                    AppThemeKt.AppTheme(C76975c.m241308e(-1193639394, true, new AnonymousClass1(AbstractTripsFragment.this, shareParams), interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startScreenshotDetection() {
        TripsViewArgs tripsViewArgs = getTripsViewArgs();
        Intrinsics.m123813h(tripsViewArgs, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.navigation.TripsViewArgs.ItemDetails");
        String tripViewId = ((TripsViewArgs.ItemDetails) tripsViewArgs).getTripViewId();
        ScreenShotTripsProvider screenShotTripsProvider = getScreenShotTripsProvider();
        ContentResolver contentResolver = requireContext().getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        screenShotTripsProvider.startScreenshotDetector(contentResolver, contextRequireContext);
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C124411(tripViewId, null), 3, null);
        InterfaceC4149x viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner2), null, null, new C124422(null), 3, null);
    }

    private final InterfaceViewOnClickListenerC81572k swapNavIconAndRightAction(InterfaceViewOnClickListenerC81572k tripsToolbar) {
        if (!(tripsToolbar instanceof TripsTopViewNavigationViewModel)) {
            return tripsToolbar;
        }
        TripsTopViewNavigationViewModel tripsTopViewNavigationViewModel = (TripsTopViewNavigationViewModel) tripsToolbar;
        TripsNavButton navButton = tripsTopViewNavigationViewModel.getNavButton();
        return TripsTopViewNavigationViewModel.copy$default(tripsTopViewNavigationViewModel, null, null, null, new TripsNavButton(new DrawableResource.ResIdHolder(C18515R.drawable.icon__close, null, false, 6, null), navButton != null ? navButton.getAnalytics() : null), null, 19, null);
    }

    private final void verifyIfShouldDetectScreenshot() {
        if (getTripsViewArgs() instanceof TripsViewArgs.ItemDetails) {
            TripsFragmentViewModel viewModel = getViewModel();
            String strValueOf = String.valueOf(TripsViewArgsExtensionsKt.getTripId(getTripsViewArgs()));
            String strValueOf2 = String.valueOf(TripsViewArgsExtensionsKt.getTripItemId(getTripsViewArgs()));
            TripsViewArgs tripsViewArgs = getTripsViewArgs();
            Intrinsics.m123813h(tripsViewArgs, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.navigation.TripsViewArgs.ItemDetails");
            viewModel.consultBookingStatus(strValueOf, strValueOf2, ((TripsViewArgs.ItemDetails) tripsViewArgs).getSegments(), (getTripsViewArgs() instanceof TripsViewArgs.ItemDetails) && getScreenShotTripsProvider().isEnableScreenshotSharingTID());
            InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C124431(null), 3, null);
        }
    }

    public final void ShowCenterFullWidthFloatingActionButton$trips_release(@NotNull final TripsFabViewModel fab, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(fab, "fab");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(130891439);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(fab) : interfaceC3048aMo12172C.mo12203Q(fab) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(130891439, i15, -1, "com.expedia.bookings.sdui.triplist.AbstractTripsFragment.ShowCenterFullWidthFloatingActionButton (AbstractTripsFragment.kt:568)");
            }
            C21575f.m63405d(C21575f.m63406e(interfaceC3048aMo12172C, 0), C76975c.m241308e(682266235, true, new AbstractTripsFragment$ShowCenterFullWidthFloatingActionButton$1(fab, this), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.sdui.triplist.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AbstractTripsFragment.ShowCenterFullWidthFloatingActionButton$lambda$38(this.f49065d, fab, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public abstract List<TripsViewArgs> getDeepLinkStack();

    @NotNull
    public final InAppReviewFactory getInAppReviewFactory() {
        InAppReviewFactory inAppReviewFactory = this.inAppReviewFactory;
        if (inAppReviewFactory != null) {
            return inAppReviewFactory;
        }
        Intrinsics.m123828w("inAppReviewFactory");
        return null;
    }

    @NotNull
    public final FirebaseCrashlyticsLogger getLogger() {
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = this.logger;
        if (firebaseCrashlyticsLogger != null) {
            return firebaseCrashlyticsLogger;
        }
        Intrinsics.m123828w("logger");
        return null;
    }

    @NotNull
    public final TripsPerformanceTracker getPerformanceTracker() {
        TripsPerformanceTracker tripsPerformanceTracker = this.performanceTracker;
        if (tripsPerformanceTracker != null) {
            return tripsPerformanceTracker;
        }
        Intrinsics.m123828w("performanceTracker");
        return null;
    }

    @NotNull
    public final EGComponentsRecyclerViewAdapterFactory getRecyclerViewAdapterFactory() {
        EGComponentsRecyclerViewAdapterFactory eGComponentsRecyclerViewAdapterFactory = this.recyclerViewAdapterFactory;
        if (eGComponentsRecyclerViewAdapterFactory != null) {
            return eGComponentsRecyclerViewAdapterFactory;
        }
        Intrinsics.m123828w("recyclerViewAdapterFactory");
        return null;
    }

    public final RecyclerViewChildViewManager getRecyclerViewChildViewManager() {
        return this.recyclerViewChildViewManager;
    }

    @NotNull
    public final TripsRouter getRouter() {
        TripsRouter tripsRouter = this.router;
        if (tripsRouter != null) {
            return tripsRouter;
        }
        Intrinsics.m123828w("router");
        return null;
    }

    @NotNull
    public final ScreenDimensionSource getScreenDimensionSource() {
        ScreenDimensionSource screenDimensionSource = this.screenDimensionSource;
        if (screenDimensionSource != null) {
            return screenDimensionSource;
        }
        Intrinsics.m123828w("screenDimensionSource");
        return null;
    }

    @NotNull
    public final ScreenShotTripsProvider getScreenShotTripsProvider() {
        ScreenShotTripsProvider screenShotTripsProvider = this.screenShotTripsProvider;
        if (screenShotTripsProvider != null) {
            return screenShotTripsProvider;
        }
        Intrinsics.m123828w("screenShotTripsProvider");
        return null;
    }

    @NotNull
    public final ShareBannerProvider getShareBannerProvider() {
        ShareBannerProvider shareBannerProvider = this.shareBannerProvider;
        if (shareBannerProvider != null) {
            return shareBannerProvider;
        }
        Intrinsics.m123828w("shareBannerProvider");
        return null;
    }

    @NotNull
    public final IShareUtils getShareUtil() {
        IShareUtils iShareUtils = this.shareUtil;
        if (iShareUtils != null) {
            return iShareUtils;
        }
        Intrinsics.m123828w("shareUtil");
        return null;
    }

    @NotNull
    public final StringSource getStringSource() {
        StringSource stringSource = this.stringSource;
        if (stringSource != null) {
            return stringSource;
        }
        Intrinsics.m123828w("stringSource");
        return null;
    }

    @NotNull
    public final SurveyAdapter getSurveyAdapter() {
        SurveyAdapter surveyAdapter = this.surveyAdapter;
        if (surveyAdapter != null) {
            return surveyAdapter;
        }
        Intrinsics.m123828w("surveyAdapter");
        return null;
    }

    @NotNull
    public final SurveyAdapterProvider getSurveyAdapterProvider() {
        SurveyAdapterProvider surveyAdapterProvider = this.surveyAdapterProvider;
        if (surveyAdapterProvider != null) {
            return surveyAdapterProvider;
        }
        Intrinsics.m123828w("surveyAdapterProvider");
        return null;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @NotNull
    public final InterfaceC81566e getToolbarRenderer() {
        InterfaceC81566e interfaceC81566e = this.toolbarRenderer;
        if (interfaceC81566e != null) {
            return interfaceC81566e;
        }
        Intrinsics.m123828w("toolbarRenderer");
        return null;
    }

    public final TripsBottomNavigationBarVisibilityListener getTripsBottomNavigationBarVisibilityListener() {
        return this.tripsBottomNavigationBarVisibilityListener;
    }

    @NotNull
    public abstract TripsViewArgs getTripsViewArgs();

    @NotNull
    public final UserReviewRatingDialogFragmentFactory getUserReviewRatingDialogFragmentFactory() {
        UserReviewRatingDialogFragmentFactory userReviewRatingDialogFragmentFactory = this.userReviewRatingDialogFragmentFactory;
        if (userReviewRatingDialogFragmentFactory != null) {
            return userReviewRatingDialogFragmentFactory;
        }
        Intrinsics.m123828w("userReviewRatingDialogFragmentFactory");
        return null;
    }

    @NotNull
    public final TripsFragmentViewModel getViewModel() {
        return (TripsFragmentViewModel) this.viewModel.getValue();
    }

    @NotNull
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    public abstract boolean isInAModalActivity();

    public final void launchShareSheet(@NotNull ShareParams shareParams) {
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(GrowthConstants.TID_TRIP_SHARE_PREFIX);
        sb4.append(TypeaheadConstants.DOT_VALUE);
        sb4.append(getViewModel().getTripShareLobInfo());
        sb4.append(TypeaheadConstants.DOT_VALUE);
        sb4.append(StringsKt.m130301U(getViewModel().getTripShareRefIdInfo(), GrowthConstants.TID_TRIP_SHARE_MENU, false, 2, null) ? GrowthConstants.TID_TRIP_SHARE_MENU_POSTFIX : GrowthConstants.TID_TRIP_SHARE_POSTFIX);
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        IShareUtils shareUtil = getShareUtil();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intent growthShareIntent = shareUtil.getGrowthShareIntent(contextRequireContext, shareParams, string);
        if (growthShareIntent != null) {
            growthShareIntent.setFlags(268435456);
        }
        if (growthShareIntent != null) {
            startActivity(growthShareIntent);
        }
    }

    public final void logNonFatalError(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        getViewModel().logNonFatalError(exception);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof TripsBottomNavigationBarVisibilityListener) {
            this.tripsBottomNavigationBarVisibilityListener = (TripsBottomNavigationBarVisibilityListener) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getViewModel().setIsInAModalActivity(isInAModalActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = TripsFragmentBinding.inflate(inflater, container, false);
        if (TripsViewArgsKt.isMultipaneSupported(getTripsViewArgs())) {
            getParentViewModel().supportSecondaryPane();
        } else {
            getParentViewModel().closeSecondaryPane();
        }
        TripsViewArgs tripsViewArgs = getTripsViewArgs();
        TripsViewArgs.ItemDetails itemDetails = tripsViewArgs instanceof TripsViewArgs.ItemDetails ? (TripsViewArgs.ItemDetails) tripsViewArgs : null;
        if (itemDetails != null) {
            getParentViewModel().setTripsDataForMap(itemDetails.getTripViewId(), itemDetails.getItemId());
        }
        return getBinding().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
        InterfaceC84046b2 interfaceC84046b2 = this.snackbarJob;
        if (interfaceC84046b2 == null) {
            Intrinsics.m123828w("snackbarJob");
            interfaceC84046b2 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        InterfaceC84046b2 interfaceC84046b22 = this.snackbarMessageJob;
        if (interfaceC84046b22 == null) {
            Intrinsics.m123828w("snackbarMessageJob");
            interfaceC84046b22 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b22, null, 1, null);
        InterfaceC84046b2 interfaceC84046b23 = this.snackbarWishListMessageJob;
        if (interfaceC84046b23 == null) {
            Intrinsics.m123828w("snackbarWishListMessageJob");
            interfaceC84046b23 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b23, null, 1, null);
        InterfaceC84046b2 interfaceC84046b24 = this.snackbarOfflineMessageJob;
        if (interfaceC84046b24 == null) {
            Intrinsics.m123828w("snackbarOfflineMessageJob");
            interfaceC84046b24 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b24, null, 1, null);
        InterfaceC84046b2 interfaceC84046b25 = this.refreshJob;
        if (interfaceC84046b25 == null) {
            Intrinsics.m123828w("refreshJob");
            interfaceC84046b25 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b25, null, 1, null);
        InterfaceC84046b2 interfaceC84046b26 = this.appReviewJob;
        if (interfaceC84046b26 == null) {
            Intrinsics.m123828w("appReviewJob");
            interfaceC84046b26 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b26, null, 1, null);
        RecyclerViewChildViewManager recyclerViewChildViewManager = this.recyclerViewChildViewManager;
        if (recyclerViewChildViewManager != null) {
            recyclerViewChildViewManager.disableAdaptiveLayout();
        }
        this.recyclerViewChildViewManager = null;
        getViewModel().onDestroyView();
        if (getScreenShotTripsProvider().isEnableScreenshotSharingTID() && (getTripsViewArgs() instanceof TripsViewArgs.ItemDetails)) {
            getScreenShotTripsProvider().clearObservers();
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC4786j
    public void onRefresh() {
        getPerformanceTracker().track(getTripsViewArgs());
        getViewModel().refresh(getTripsViewArgs(), true);
        getOfflineAppViewModel().checkNetworkAndShowError();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentExtensionsKt.addNavigateUpOnBackPressedCallback(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        getPerformanceTracker().track(getTripsViewArgs());
        super.onStart();
        TripsFragmentViewModel.refresh$default(getViewModel(), getTripsViewArgs(), false, 2, null);
        getOfflineAppViewModel().checkNetworkAndShowError();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        final LinearLayoutManager linearLayoutManager;
        C4135s0 c4135s0M100218i;
        Intrinsics.checkNotNullParameter(view, "view");
        getViewModel().onViewCreated();
        TripsBottomNavigationBarVisibilityListener tripsBottomNavigationBarVisibilityListener = this.tripsBottomNavigationBarVisibilityListener;
        if (tripsBottomNavigationBarVisibilityListener != null) {
            tripsBottomNavigationBarVisibilityListener.showBottomNavigationBar(getTripsViewArgs() instanceof TripsViewArgs.Trips);
        }
        final C36070l c36070lCreate = getRecyclerViewAdapterFactory().create(getViewModel());
        c36070lCreate.setStateRestorationPolicy(RecyclerView.AbstractC4670h.a.PREVENT_WHEN_EMPTY);
        SwipeRefreshLayout swipeRefreshLayout = getBinding().swipeRefreshLayout;
        swipeRefreshLayout.setColorSchemeResources(C18515R.color.loading_spinner__border_color);
        swipeRefreshLayout.setProgressBackgroundColorSchemeResource(C18515R.color.loading_spinner__large__floating__background_color);
        swipeRefreshLayout.setOnRefreshListener(this);
        boolean z14 = (getTripsViewArgs() instanceof TripsViewArgs.Trips) || (getTripsViewArgs() instanceof TripsViewArgs.Filtered);
        boolean z15 = getScreenDimensionSource().getWidth() > 600;
        if (z14 && getViewModel().getIsAdaptiveLayoutExperimentVariant() && z15) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 2);
            gridLayoutManager.m22160D(new AdaptiveSpanSizeLookup(c36070lCreate));
            linearLayoutManager = gridLayoutManager;
        } else {
            linearLayoutManager = new LinearLayoutManager(requireContext());
        }
        RecyclerView recyclerView = getBinding().recyclerView;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        recyclerView.setAdapter(c36070lCreate);
        recyclerView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.expedia.bookings.sdui.triplist.l
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view2, int i14, int i15, int i16, int i17) {
                AbstractTripsFragment.onViewCreated$lambda$9$lambda$8(this.f49090a, linearLayoutManager, c36070lCreate, view2, i14, i15, i16, i17);
            }
        });
        Intrinsics.m123812g(recyclerView);
        SingleScrollDirectionEnforcerKt.enforceSingleScrollDirection(recyclerView);
        recyclerView.getRecycledViewPool().m22278m(EnumC36065g.f138335x0.ordinal(), 0);
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$2$2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (this.this$0._binding != null) {
                    AbstractTripsFragment abstractTripsFragment = this.this$0;
                    abstractTripsFragment.getBinding().recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    abstractTripsFragment.getOfflineAppViewModel().componentReadyForInteraction(abstractTripsFragment.getTripsViewArgs());
                }
            }
        });
        if (getViewModel().getIsAdaptiveLayoutExperimentVariant() && z14) {
            RecyclerViewChildViewManager recyclerViewChildViewManager = this.recyclerViewChildViewManager;
            if (recyclerViewChildViewManager == null) {
                RecyclerView recyclerView2 = getBinding().recyclerView;
                Intrinsics.checkNotNullExpressionValue(recyclerView2, "recyclerView");
                recyclerViewChildViewManager = new RecyclerViewChildViewManager(recyclerView2, c36070lCreate, z15);
            }
            this.recyclerViewChildViewManager = recyclerViewChildViewManager;
            recyclerViewChildViewManager.enableAdaptiveLayout();
        }
        setupItemDecoration(recyclerView, c36070lCreate, z14, z15);
        getViewModel().getToolbar().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.onViewCreated$lambda$10(this.f49109d, (InterfaceViewOnClickListenerC81572k) obj);
            }
        }));
        getViewModel().getToast().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.onViewCreated$lambda$12(this.f49110d, (SnackbarViewModel) obj);
            }
        }));
        getViewModel().getListItems().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.onViewCreated$lambda$13(this.f49111d, c36070lCreate, (List) obj);
            }
        }));
        getViewModel().getDisplayLoading().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.onViewCreated$lambda$14(this.f49113d, (Boolean) obj);
            }
        }));
        getViewModel().getDisplayMutationLoading().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.onViewCreated$lambda$15(this.f49070d, (Boolean) obj);
            }
        }));
        getViewModel().getFab().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.onViewCreated$lambda$17(this.f49072d, (List) obj);
            }
        }));
        getBinding().errorLayout.errorButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.sdui.triplist.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbstractTripsFragment.onViewCreated$lambda$18(this.f49075d, view2);
            }
        });
        getViewModel().getDisplayFullScreenLoading().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.onViewCreated$lambda$19(this.f49076d, (Boolean) obj);
            }
        }));
        getViewModel().getDisplayError().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.onViewCreated$lambda$20(this.f49077d, (DisplayError) obj);
            }
        }));
        getViewModel().getDisplaySwipeUpLoading().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new C1242912(getBinding().swipeRefreshLayout)));
        AbstractC4088e0<Event<Boolean>> loginStateChanged = getViewModel().getLoginStateChanged();
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        loginStateChanged.m18669j(viewLifecycleOwner, new InterfaceC4106k0() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$$inlined$observeEvent$1
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled == null || ((Boolean) contentIfNotHandled).booleanValue()) {
                    return;
                }
                C33747p c33747pM115975a = C38792d.m115975a(this.this$0);
                if (c33747pM115975a.m100262I() != null) {
                    c33747pM115975a.m100284g0(C9867R.id.trips_fragment, true);
                } else {
                    TripsFragmentViewModel.refresh$default(this.this$0.getViewModel(), this.this$0.getTripsViewArgs(), false, 2, null);
                    this.this$0.getOfflineAppViewModel().checkNetworkAndShowError();
                }
            }
        });
        InterfaceC4149x viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        this.snackbarJob = C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner2), null, null, new C1243014(null), 3, null);
        InterfaceC4149x viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        this.snackbarMessageJob = C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner3), null, null, new C1243115(null), 3, null);
        InterfaceC4149x viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        this.snackbarWishListMessageJob = C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner4), null, null, new C1243216(null), 3, null);
        getViewModel().getTimeStamp().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.onViewCreated$lambda$22(this.f49105d, (Long) obj);
            }
        }));
        InterfaceC4149x viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        this.snackbarOfflineMessageJob = C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner5), null, null, new C1243318(null), 3, null);
        InterfaceC4149x viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        this.refreshJob = C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner6), null, null, new C1243419(null), 3, null);
        AbstractC4088e0<Event<Integer>> collectViewTagAtPositionIfVisible = getViewModel().getCollectViewTagAtPositionIfVisible();
        InterfaceC4149x viewLifecycleOwner7 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        collectViewTagAtPositionIfVisible.m18669j(viewLifecycleOwner7, new InterfaceC4106k0() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$$inlined$observeEvent$2
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    int iIntValue = ((Number) contentIfNotHandled).intValue();
                    int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                    int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                    if (iFindFirstCompletelyVisibleItemPosition > iIntValue || iIntValue > iFindLastCompletelyVisibleItemPosition) {
                        return;
                    }
                    this.logViewTag(linearLayoutManager, iIntValue);
                }
            }
        });
        AbstractC4088e0<Event<Unit>> collectFirstVisibleViewTag = getViewModel().getCollectFirstVisibleViewTag();
        InterfaceC4149x viewLifecycleOwner8 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        collectFirstVisibleViewTag.m18669j(viewLifecycleOwner8, new InterfaceC4106k0() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$$inlined$observeEvent$3
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AbstractTripsFragment abstractTripsFragment = this.this$0;
                    LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                    abstractTripsFragment.logViewTag(linearLayoutManager2, linearLayoutManager2.findFirstCompletelyVisibleItemPosition());
                }
            }
        });
        AbstractC4088e0<Event<Unit>> collectLastVisibleViewTag = getViewModel().getCollectLastVisibleViewTag();
        InterfaceC4149x viewLifecycleOwner9 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        collectLastVisibleViewTag.m18669j(viewLifecycleOwner9, new InterfaceC4106k0() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$$inlined$observeEvent$4
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AbstractTripsFragment abstractTripsFragment = this.this$0;
                    LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                    abstractTripsFragment.logViewTag(linearLayoutManager2, linearLayoutManager2.findLastCompletelyVisibleItemPosition());
                }
            }
        });
        C33744n c33744nM100249A = C38792d.m115975a(this).m100249A();
        if (c33744nM100249A != null && (c4135s0M100218i = c33744nM100249A.m100218i()) != null) {
            AbstractC70099b.Companion aVar = AbstractC70099b.INSTANCE;
            TripsViewArgs tripsViewArgs = getTripsViewArgs();
            aVar.getSerializersModule();
            c4135s0M100218i.m18777l(AbstractTripsFragmentKt.KEY_SAVED_STATE_HANDLE_TRIPS_VIEW_ARGS, aVar.mo175549c(TripsViewArgs.INSTANCE.serializer(), tripsViewArgs));
        }
        getViewModel().handleDeepLinkStack(getDeepLinkStack());
        AbstractC4088e0<Event<TripsAction>> launchDeeplink = getViewModel().getLaunchDeeplink();
        InterfaceC4149x viewLifecycleOwner10 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner10, "getViewLifecycleOwner(...)");
        launchDeeplink.m18669j(viewLifecycleOwner10, new InterfaceC4106k0() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$$inlined$observeEvent$5
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    this.this$0.navigate((TripsAction) contentIfNotHandled, true);
                }
            }
        });
        AbstractC4088e0<Event<TripsAction>> navigate = getViewModel().getNavigate();
        InterfaceC4149x viewLifecycleOwner11 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner11, "getViewLifecycleOwner(...)");
        navigate.m18669j(viewLifecycleOwner11, new InterfaceC4106k0() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$$inlined$observeEvent$6
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    this.this$0.navigate((TripsAction) contentIfNotHandled, true);
                }
            }
        });
        AbstractC4088e0<Event<Integer>> smoothScrollToPosition = getViewModel().getSmoothScrollToPosition();
        InterfaceC4149x viewLifecycleOwner12 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner12, "getViewLifecycleOwner(...)");
        final RecyclerView recyclerView3 = getBinding().recyclerView;
        smoothScrollToPosition.m18669j(viewLifecycleOwner12, new InterfaceC4106k0() { // from class: com.expedia.bookings.sdui.triplist.AbstractTripsFragment$onViewCreated$$inlined$observeEvent$7
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    recyclerView3.smoothScrollToPosition(((Number) contentIfNotHandled).intValue());
                }
            }
        });
        getViewModel().getInvokeQualtrics().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.onViewCreated$lambda$29(this.f49106d, (SDUIPageInfo) obj);
            }
        }));
        getViewModel().getOpenWalletApp().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.onViewCreated$lambda$30(this.f49107d, (String) obj);
            }
        }));
        InterfaceC4149x viewLifecycleOwner13 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner13, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner13), null, null, new C1243528(null), 3, null);
        getViewModel().getRequestCalendarPermission().m18669j(getViewLifecycleOwner(), new AbstractTripsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractTripsFragment.onViewCreated$lambda$31(this.f49108d, (Boolean) obj);
            }
        }));
        InterfaceC4149x viewLifecycleOwner14 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner14, "getViewLifecycleOwner(...)");
        this.appReviewJob = C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner14), null, null, new C1243630(null), 3, null);
        verifyIfShouldDetectScreenshot();
        InterfaceC4149x viewLifecycleOwner15 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner15, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner15), null, null, new C1243731(null), 3, null);
    }

    public final void setInAppReviewFactory(@NotNull InAppReviewFactory inAppReviewFactory) {
        Intrinsics.checkNotNullParameter(inAppReviewFactory, "<set-?>");
        this.inAppReviewFactory = inAppReviewFactory;
    }

    public final void setLogger(@NotNull FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        Intrinsics.checkNotNullParameter(firebaseCrashlyticsLogger, "<set-?>");
        this.logger = firebaseCrashlyticsLogger;
    }

    public final void setPerformanceTracker(@NotNull TripsPerformanceTracker tripsPerformanceTracker) {
        Intrinsics.checkNotNullParameter(tripsPerformanceTracker, "<set-?>");
        this.performanceTracker = tripsPerformanceTracker;
    }

    public final void setRecyclerViewAdapterFactory(@NotNull EGComponentsRecyclerViewAdapterFactory eGComponentsRecyclerViewAdapterFactory) {
        Intrinsics.checkNotNullParameter(eGComponentsRecyclerViewAdapterFactory, "<set-?>");
        this.recyclerViewAdapterFactory = eGComponentsRecyclerViewAdapterFactory;
    }

    public final void setRecyclerViewChildViewManager(RecyclerViewChildViewManager recyclerViewChildViewManager) {
        this.recyclerViewChildViewManager = recyclerViewChildViewManager;
    }

    public final void setRouter(@NotNull TripsRouter tripsRouter) {
        Intrinsics.checkNotNullParameter(tripsRouter, "<set-?>");
        this.router = tripsRouter;
    }

    public final void setScreenDimensionSource(@NotNull ScreenDimensionSource screenDimensionSource) {
        Intrinsics.checkNotNullParameter(screenDimensionSource, "<set-?>");
        this.screenDimensionSource = screenDimensionSource;
    }

    public final void setScreenShotTripsProvider(@NotNull ScreenShotTripsProvider screenShotTripsProvider) {
        Intrinsics.checkNotNullParameter(screenShotTripsProvider, "<set-?>");
        this.screenShotTripsProvider = screenShotTripsProvider;
    }

    public final void setShareBannerProvider(@NotNull ShareBannerProvider shareBannerProvider) {
        Intrinsics.checkNotNullParameter(shareBannerProvider, "<set-?>");
        this.shareBannerProvider = shareBannerProvider;
    }

    public final void setShareUtil(@NotNull IShareUtils iShareUtils) {
        Intrinsics.checkNotNullParameter(iShareUtils, "<set-?>");
        this.shareUtil = iShareUtils;
    }

    public final void setSnackbarShower(SnackbarShower snackbarShower) {
        this._snackbarShower = snackbarShower;
    }

    public final void setStringSource(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "<set-?>");
        this.stringSource = stringSource;
    }

    public final void setSurveyAdapter(@NotNull SurveyAdapter surveyAdapter) {
        Intrinsics.checkNotNullParameter(surveyAdapter, "<set-?>");
        this.surveyAdapter = surveyAdapter;
    }

    public final void setSurveyAdapterProvider(@NotNull SurveyAdapterProvider surveyAdapterProvider) {
        Intrinsics.checkNotNullParameter(surveyAdapterProvider, "<set-?>");
        this.surveyAdapterProvider = surveyAdapterProvider;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setToolbarRenderer(@NotNull InterfaceC81566e interfaceC81566e) {
        Intrinsics.checkNotNullParameter(interfaceC81566e, "<set-?>");
        this.toolbarRenderer = interfaceC81566e;
    }

    public final void setTripsBottomNavigationBarVisibilityListener(TripsBottomNavigationBarVisibilityListener tripsBottomNavigationBarVisibilityListener) {
        this.tripsBottomNavigationBarVisibilityListener = tripsBottomNavigationBarVisibilityListener;
    }

    public final void setUserReviewRatingDialogFragmentFactory(@NotNull UserReviewRatingDialogFragmentFactory userReviewRatingDialogFragmentFactory) {
        Intrinsics.checkNotNullParameter(userReviewRatingDialogFragmentFactory, "<set-?>");
        this.userReviewRatingDialogFragmentFactory = userReviewRatingDialogFragmentFactory;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void setupOfflineDialog() {
        ComposeView offlineDialog = getBinding().offlineDialog;
        Intrinsics.checkNotNullExpressionValue(offlineDialog, "offlineDialog");
        InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        offlineDialog.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C124391(offlineDialog, interfaceC53449i1M167685f, null), 3, null);
    }

    public final void showDuetSurvey(@NotNull SDUIPageInfo sduiPageInfo) {
        Intrinsics.checkNotNullParameter(sduiPageInfo, "sduiPageInfo");
        if ((getTripsViewArgs() instanceof TripsViewArgs.ItemDetails) && isAdded() && getContext() != null) {
            SurveyAdapterProvider surveyAdapterProvider = getSurveyAdapterProvider();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            setSurveyAdapter(surveyAdapterProvider.create(contextRequireContext, sduiPageInfo));
            String str = null;
            if (Intrinsics.m123810e(sduiPageInfo.getBrand(), "expedia") && TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.TRIPS_DUET_INTEGRATION_EXPEDIA, false, 2, null)) {
                str = Constants.SURVEY_INTERCEPT_ID_TRIPS_EXPEDIA;
            } else if (Intrinsics.m123810e(sduiPageInfo.getBrand(), HotelErrorTrackingConstantsKt.HOTELV2_LOB) && TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.TRIPS_DUET_INTEGRATION_HCOM, false, 2, null)) {
                str = Constants.SURVEY_INTERCEPT_ID_TRIPS_HCOM;
            } else if (Intrinsics.m123810e(sduiPageInfo.getBrand(), "vrbo") && TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.TRIPS_DUET_INTEGRATION_VRBO, false, 2, null)) {
                str = Constants.SURVEY_INTERCEPT_ID_TRIPS_VRBO;
            }
            if (str != null) {
                SurveyAdapter surveyAdapter = getSurveyAdapter();
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                surveyAdapter.showSurvey(contextRequireContext2, str);
            }
        }
    }

    public static /* synthetic */ void getRecyclerViewChildViewManager$annotations() {
    }

    public static /* synthetic */ void getTripsBottomNavigationBarVisibilityListener$annotations() {
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
